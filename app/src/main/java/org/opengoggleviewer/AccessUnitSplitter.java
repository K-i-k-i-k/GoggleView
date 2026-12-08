package org.opengoggleviewer;

import java.util.Arrays;

/**
 * Re-chunks a raw H.264 Annex-B byte stream (arbitrary read sizes) into access units, so the decoder
 * and the recorder always receive whole pictures. A unit is emitted when the first NAL of the next
 * picture arrives (adds at most one frame of delay) or on {@link #flush()}.
 */
public final class AccessUnitSplitter {
    public interface Listener {
        void onAccessUnit(byte[] buf, int off, int len);
    }

    private final Listener listener;
    private byte[] buf = new byte[256 * 1024];
    private int end;          // valid bytes
    private int auStart;      // start of the pending access unit
    private int nalStart = -1; // start code position of the NAL being collected (-1 = none seen)
    private boolean hasSlice; // pending unit already contains a picture slice

    public AccessUnitSplitter(Listener l) { this.listener = l; }

    public void feed(byte[] d, int off, int len) {
        if (end + len > buf.length) {
            if (auStart > 0) compact();
            if (end + len > buf.length) buf = Arrays.copyOf(buf, Math.max(buf.length * 2, end + len));
        }
        System.arraycopy(d, off, buf, end, len);
        end += len;
        scan();
    }

    /** Emit whatever is pending as the last access unit. */
    public void flush() {
        if (nalStart >= 0) emitIfComplete(end);
        auStart = 0; end = 0; nalStart = -1; hasSlice = false;
    }

    private void scan() {
        int i = nalStart < 0 ? auStart : nalStart + 3;
        while (i + 2 < end) {
            if (buf[i] == 0 && buf[i + 1] == 0 && buf[i + 2] == 1) {
                // a NAL starts at i+3; need its header (and one more byte) to classify it
                if (i + 4 >= end) break;
                int boundary = (i > auStart && buf[i - 1] == 0) ? i - 1 : i;
                int type = buf[i + 3] & 0x1F;
                boolean firstOfPicture = type == 6 || type == 7 || type == 8 || type == 9
                        || ((type == 1 || type == 5) && (buf[i + 4] & 0x80) != 0);
                if (firstOfPicture && hasSlice) {
                    listener.onAccessUnit(buf, auStart, boundary - auStart);
                    auStart = boundary;
                    hasSlice = false;
                }
                if (type == 1 || type == 5) hasSlice = true;
                nalStart = i;
                i += 3;
            } else {
                i++;
            }
        }
    }

    private void emitIfComplete(int to) {
        if (hasSlice && to > auStart) listener.onAccessUnit(buf, auStart, to - auStart);
    }

    private void compact() {
        int keep = end - auStart;
        System.arraycopy(buf, auStart, buf, 0, keep);
        if (nalStart >= 0) nalStart -= auStart;
        auStart = 0;
        end = keep;
    }
}
