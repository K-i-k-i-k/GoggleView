package org.opengoggleviewer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;

import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/** Writes the incoming H.264 access units to an MP4 file without re-encoding. */
final class Mp4Recorder {
    private File file;
    private boolean recording;
    private MediaMuxer muxer;
    private int track = -1;
    private long startNs;
    private long lastPtsUs = -1;
    private byte[] sps, pps;
    private final MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();

    synchronized boolean isRecording() { return recording; }
    synchronized File file() { return file; }

    /** Arms the recorder; the file is created when the next keyframe (with SPS/PPS) arrives. */
    synchronized void start(File target) {
        file = target;
        recording = true;
        muxer = null;
        track = -1;
        lastPtsUs = -1;
    }

    /** Finishes the file. Returns it, or null if no keyframe was ever recorded. */
    synchronized File stop() {
        File result = null;
        recording = false;
        if (muxer != null) {
            try {
                muxer.stop();
                result = file;
            } catch (RuntimeException ignored) {
                if (file != null) file.delete();
            }
            try { muxer.release(); } catch (RuntimeException ignored) { }
        }
        muxer = null;
        track = -1;
        return result;
    }

    synchronized void onVideo(byte[] buf, int off, int len) {
        if (!recording) return;
        final boolean[] idr = new boolean[1];
        final byte[][] ps = new byte[2][];
        H264.forEachNal(buf, off, len, (a, s, e, t) -> {
            if (t == H264.NAL_SPS) ps[0] = Arrays.copyOfRange(a, s, e);
            else if (t == H264.NAL_PPS) ps[1] = Arrays.copyOfRange(a, s, e);
            else if (t == H264.NAL_SLICE_IDR) idr[0] = true;
        });
        if (ps[0] != null) sps = ps[0];
        if (ps[1] != null) pps = ps[1];

        if (muxer == null) {
            if (!idr[0] || sps == null || pps == null) return; // wait for a decodable start
            H264.SpsInfo si = H264.parseSps(sps, 0, sps.length);
            if (si == null) return;
            try {
                MediaFormat fmt = MediaFormat.createVideoFormat(MediaFormat.MIMETYPE_VIDEO_AVC, si.width, si.height);
                fmt.setByteBuffer("csd-0", withStartCode(sps));
                fmt.setByteBuffer("csd-1", withStartCode(pps));
                muxer = new MediaMuxer(file.getAbsolutePath(), MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4);
                track = muxer.addTrack(fmt);
                muxer.start();
                startNs = System.nanoTime();
            } catch (IOException | RuntimeException e) {
                recording = false;
                muxer = null;
                return;
            }
        }
        long pts = (System.nanoTime() - startNs) / 1000;
        if (pts <= lastPtsUs) pts = lastPtsUs + 1;
        lastPtsUs = pts;
        info.set(off, len, pts, idr[0] ? MediaCodec.BUFFER_FLAG_KEY_FRAME : 0);
        try {
            muxer.writeSampleData(track, ByteBuffer.wrap(buf), info);
        } catch (RuntimeException e) {
            recording = false;
        }
    }

    private static ByteBuffer withStartCode(byte[] nal) {
        ByteBuffer b = ByteBuffer.allocate(nal.length + 4);
        b.put((byte) 0).put((byte) 0).put((byte) 0).put((byte) 1).put(nal);
        b.flip();
        return b;
    }
}
