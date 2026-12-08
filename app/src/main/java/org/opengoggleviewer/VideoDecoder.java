package org.opengoggleviewer;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/** Feeds H.264 Annex-B chunks into a hardware decoder that renders straight to a Surface. */
final class VideoDecoder {
    interface Callback {
        void onDecoderState(String message);
    }

    private final Callback callback;
    private Surface surface;
    private MediaCodec codec;
    private byte[] sps, pps;
    private int width, height;
    private long ptsUs;
    private long dropped;
    private final MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();

    VideoDecoder(Callback callback) {
        this.callback = callback;
    }

    synchronized void setSurface(Surface s) {
        if (surface != s) {
            releaseCodec();
            surface = s;
        }
    }

    synchronized long dropped() { return dropped; }

    synchronized void release() {
        releaseCodec();
        surface = null;
        sps = pps = null;
    }

    synchronized void onVideo(byte[] buf, int off, int len) {
        if (surface == null || !surface.isValid()) return;

        final byte[][] found = new byte[2][];
        H264.forEachNal(buf, off, len, (a, s, e, type) -> {
            if (type == H264.NAL_SPS) found[0] = Arrays.copyOfRange(a, s, e);
            else if (type == H264.NAL_PPS) found[1] = Arrays.copyOfRange(a, s, e);
        });
        if (found[0] != null && found[1] != null
                && (codec == null || !Arrays.equals(found[0], sps) || !Arrays.equals(found[1], pps))) {
            H264.SpsInfo si = H264.parseSps(found[0], 0, found[0].length);
            if (si != null) {
                boolean sizeChanged = si.width != width || si.height != height;
                sps = found[0];
                pps = found[1];
                if (codec == null || sizeChanged) startCodec(si.width, si.height);
            }
        }
        if (codec == null) return; // wait for the first SPS+PPS

        try {
            int idx = codec.dequeueInputBuffer(10_000);
            if (idx >= 0) {
                ByteBuffer in = codec.getInputBuffer(idx);
                if (in != null && in.capacity() >= len) {
                    in.clear();
                    in.put(buf, off, len);
                    codec.queueInputBuffer(idx, 0, len, ptsUs, 0);
                    ptsUs += 16_666;
                } else {
                    codec.queueInputBuffer(idx, 0, 0, ptsUs, 0);
                    dropped++;
                }
            } else {
                dropped++;
            }
            int out;
            while ((out = codec.dequeueOutputBuffer(info, 0)) >= 0) {
                codec.releaseOutputBuffer(out, true);
            }
        } catch (IllegalStateException | MediaCodec.CodecException e) {
            callback.onDecoderState("Decoder error: " + e.getMessage());
            releaseCodec();
        }
    }

    /** Tries, in order: hardware with low-latency hint, hardware plain, then a software decoder. */
    private void startCodec(int w, int h) {
        releaseCodec();
        String lastError = "no decoder available";
        for (int attempt = 0; attempt < 3; attempt++) {
            MediaCodec c = null;
            try {
                MediaFormat fmt = MediaFormat.createVideoFormat(MediaFormat.MIMETYPE_VIDEO_AVC, w, h);
                fmt.setByteBuffer("csd-0", withStartCode(sps));
                fmt.setByteBuffer("csd-1", withStartCode(pps));
                fmt.setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, 2 * 1024 * 1024);
                if (attempt == 0) {
                    fmt.setInteger(MediaFormat.KEY_LOW_LATENCY, 1);
                    fmt.setInteger(MediaFormat.KEY_PRIORITY, 0); // realtime
                }
                String name = null;
                if (attempt == 2) {
                    name = findSoftwareDecoder();
                    if (name == null) break;
                }
                c = name == null ? MediaCodec.createDecoderByType(MediaFormat.MIMETYPE_VIDEO_AVC)
                                 : MediaCodec.createByCodecName(name);
                c.configure(fmt, surface, null, 0);
                c.start();
                codec = c;
                width = w;
                height = h;
                String mode = attempt == 0 ? "hw low-latency" : attempt == 1 ? "hw" : "sw";
                callback.onDecoderState("Decoder ready " + w + "x" + h + " [" + mode + "]");
                return;
            } catch (IOException | RuntimeException e) {
                lastError = String.valueOf(e.getMessage());
                if (c != null) {
                    try { c.release(); } catch (RuntimeException ignored) { }
                }
            }
        }
        codec = null;
        callback.onDecoderState("Decoder init failed: " + lastError);
    }

    private static boolean isSoftware(MediaCodecInfo info) {
        if (Build.VERSION.SDK_INT >= 29) return info.isSoftwareOnly();
        String n = info.getName();
        return n.startsWith("OMX.google.") || n.startsWith("c2.android.");
    }

    private static String findSoftwareDecoder() {
        for (MediaCodecInfo info : new MediaCodecList(MediaCodecList.ALL_CODECS).getCodecInfos()) {
            if (info.isEncoder()) continue;
            for (String type : info.getSupportedTypes()) {
                if (MediaFormat.MIMETYPE_VIDEO_AVC.equalsIgnoreCase(type) && isSoftware(info)) {
                    return info.getName();
                }
            }
        }
        return null;
    }

    private static ByteBuffer withStartCode(byte[] nal) {
        ByteBuffer b = ByteBuffer.allocate(nal.length + 4);
        b.put((byte) 0).put((byte) 0).put((byte) 0).put((byte) 1).put(nal);
        b.flip();
        return b;
    }

    private void releaseCodec() {
        if (codec != null) {
            try { codec.stop(); } catch (RuntimeException ignored) { }
            try { codec.release(); } catch (RuntimeException ignored) { }
            codec = null;
        }
        width = height = 0;
    }
}
