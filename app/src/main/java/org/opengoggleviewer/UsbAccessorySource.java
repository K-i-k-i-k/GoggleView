package org.opengoggleviewer;

import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbManager;
import android.os.ParcelFileDescriptor;

import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/** Reads the goggles' video stream from an already-permitted USB accessory on a background thread. */
final class UsbAccessorySource {
    interface Listener {
        void onStatus(String message);
        void onVideo(byte[] buf, int off, int len);
        void onClosed();
    }

    private static final int READ_SIZE = 16 * 1024;
    private static final long RETRIGGER_MS = 2000;

    private final UsbManager manager;
    private final UsbAccessory accessory;
    private final Listener listener;
    private final FrameParser parser;
    private volatile boolean running;
    private Thread thread;
    private ParcelFileDescriptor pfd;

    UsbAccessorySource(UsbManager manager, UsbAccessory accessory, Listener listener) {
        this.manager = manager;
        this.accessory = accessory;
        this.listener = listener;
        this.parser = new FrameParser(new FrameParser.Listener() {
            @Override public void onVideo(byte[] b, int o, int l) { UsbAccessorySource.this.listener.onVideo(b, o, l); }
            @Override public void onControl(byte[] b, int o, int l) { /* not used by the viewer */ }
        });
    }

    FrameParser parser() { return parser; }

    void start() {
        running = true;
        thread = new Thread(this::run, "usb-accessory-reader");
        thread.start();
    }

    void stop() {
        running = false;
        closeQuietly();
        if (thread != null) thread.interrupt();
    }

    private void run() {
        pfd = manager.openAccessory(accessory);
        if (pfd == null) {
            listener.onStatus("Unable to open USB accessory (permission missing?)");
            listener.onClosed();
            return;
        }
        FileDescriptor fd = pfd.getFileDescriptor();
        FileInputStream in = new FileInputStream(fd);
        FileOutputStream out = new FileOutputStream(fd);
        listener.onStatus("Accessory opened, requesting live view");

        // Re-send the start request until video flows (done from a helper thread, writes are blocking).
        Thread trigger = new Thread(() -> {
            long lastVideo = -1;
            while (running) {
                long frames = parser.videoFrames();
                if (frames == 0 || frames == lastVideo) {
                    if (frames > 0) listener.onStatus("Video stalled, re-requesting live view");
                    try {
                        for (byte[] pkt : Protocol.LIVEVIEW_START) out.write(pkt);
                    } catch (IOException e) {
                        return;
                    }
                }
                lastVideo = frames;
                try { Thread.sleep(RETRIGGER_MS); } catch (InterruptedException e) { return; }
            }
        }, "usb-accessory-trigger");
        trigger.start();

        byte[] buf = new byte[READ_SIZE];
        try {
            while (running) {
                int n = in.read(buf);
                if (n < 0) break;
                parser.feed(buf, 0, n);
            }
            if (running) listener.onStatus("USB stream ended");
        } catch (IOException e) {
            if (running) listener.onStatus("USB read failed: " + e.getMessage());
        } finally {
            running = false;
            trigger.interrupt();
            closeQuietly();
            listener.onClosed();
        }
    }

    private void closeQuietly() {
        ParcelFileDescriptor p = pfd;
        pfd = null;
        if (p != null) {
            try { p.close(); } catch (IOException ignored) { }
        }
    }
}
