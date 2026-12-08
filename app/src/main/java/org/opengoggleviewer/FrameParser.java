package org.opengoggleviewer;

import java.util.Arrays;

/**
 * Splits the byte stream arriving from the goggles into containers.
 *
 * <p>Container layout (observed):
 * <pre>
 *   [0] 0x55   [1] 0xCC   [2] type   [3] 0x57   [4..7] payload length (little endian)   [8..] payload
 * </pre>
 * Types: {@link #TYPE_VIDEO} (H.264 Annex-B data) and {@link #TYPE_CONTROL} (control packets).
 * Anything else is counted and skipped. The parser re-synchronises on the magic bytes after garbage.
 */
public final class FrameParser {
    public static final int TYPE_VIDEO = 0x4A;
    public static final int TYPE_CONTROL = 0x49;
    public static final int HEADER_SIZE = 8;
    public static final int MAX_PAYLOAD = 8 * 1024 * 1024;

    public interface Listener {
        void onVideo(byte[] buf, int off, int len);
        void onControl(byte[] buf, int off, int len);
    }

    private final Listener listener;
    private byte[] buf = new byte[64 * 1024];
    private int start = 0; // first unread byte
    private int end = 0;   // one past last valid byte

    private long videoFrames, controlFrames, skippedFrames, skippedBytes;

    public FrameParser(Listener listener) {
        this.listener = listener;
    }

    public synchronized void feed(byte[] data, int off, int len) {
        if (len <= 0) return;
        ensureCapacity(len);
        System.arraycopy(data, off, buf, end, len);
        end += len;
        drain();
    }

    public synchronized void reset() {
        start = end = 0;
    }

    public synchronized long videoFrames() { return videoFrames; }
    public synchronized long controlFrames() { return controlFrames; }
    public synchronized long skippedFrames() { return skippedFrames; }
    public synchronized long skippedBytes() { return skippedBytes; }

    private void ensureCapacity(int extra) {
        if (start > 0 && start == end) {
            start = end = 0;
        }
        if (end + extra <= buf.length) return;
        int pending = end - start;
        if (start > 0) {
            System.arraycopy(buf, start, buf, 0, pending);
            start = 0;
            end = pending;
        }
        if (end + extra > buf.length) {
            buf = Arrays.copyOf(buf, Math.max(buf.length * 2, end + extra));
        }
    }

    private void drain() {
        while (true) {
            int m = findMagic(start, end);
            if (m < 0) {
                // keep the last 3 bytes: they might be the start of a magic sequence
                int keepFrom = Math.max(start, end - 3);
                skippedBytes += keepFrom - start;
                start = keepFrom;
                return;
            }
            if (m > start) {
                skippedBytes += m - start;
                start = m;
            }
            if (end - start < HEADER_SIZE) return;
            int type = buf[start + 2] & 0xFF;
            long len = (buf[start + 4] & 0xFFL) | (buf[start + 5] & 0xFFL) << 8
                    | (buf[start + 6] & 0xFFL) << 16 | (buf[start + 7] & 0xFFL) << 24;
            if (len < 0 || len > MAX_PAYLOAD) {
                skippedFrames++;
                start++; // false positive magic, resync
                continue;
            }
            int total = HEADER_SIZE + (int) len;
            if (end - start < total) return; // wait for more data
            int p = start + HEADER_SIZE;
            if (type == TYPE_VIDEO) {
                videoFrames++;
                if (len > 0) listener.onVideo(buf, p, (int) len);
            } else if (type == TYPE_CONTROL) {
                controlFrames++;
                listener.onControl(buf, p, (int) len);
            } else {
                skippedFrames++;
            }
            start += total;
        }
    }

    private int findMagic(int from, int to) {
        for (int i = from; i + 3 < to; i++) {
            if (buf[i] == 0x55 && (buf[i + 1] & 0xFF) == 0xCC && buf[i + 3] == 0x57) return i;
        }
        return -1;
    }
}
