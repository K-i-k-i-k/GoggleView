package org.opengoggleviewer;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;

/**
 * Reads H.264 over a TCP connection and reconnects when it drops. The stream is auto-detected from
 * its first bytes: the container format used by the USB path, or a plain Annex-B byte stream.
 */
final class TcpSource implements VideoSource {
    private final String host;
    private final int port;
    private final SourceListener listener;
    private volatile boolean running;
    private volatile Socket socket;
    private Thread thread;

    TcpSource(String host, int port, SourceListener listener) {
        this.host = host;
        this.port = port;
        this.listener = listener;
    }

    @Override public void start() {
        running = true;
        thread = new Thread(this::loop, "tcp-source");
        thread.start();
    }

    @Override public void stop() {
        running = false;
        closeSocket();
        if (thread != null) thread.interrupt();
    }

    private void loop() {
        while (running) {
            listener.onStatus("Connecting to " + host + ":" + port + " ...");
            try (Socket s = new Socket()) {
                socket = s;
                s.setTcpNoDelay(true);
                s.setReceiveBufferSize(1 << 20);
                s.connect(new InetSocketAddress(host, port), 3000);
                s.setSoTimeout(6000);
                listener.onStatus("Connected, waiting for video");
                readStream(s.getInputStream());
            } catch (IOException e) {
                if (running) listener.onStatus("Network: " + e.getMessage());
            } finally {
                socket = null;
            }
            if (!running) break;
            try { Thread.sleep(1000); } catch (InterruptedException e) { break; }
        }
        listener.onClosed();
    }

    private void readStream(InputStream in) throws IOException {
        byte[] buf = new byte[64 * 1024];
        FrameParser container = null;
        AccessUnitSplitter raw = null;
        int n;
        while (running && (n = in.read(buf)) >= 0) {
            if (container == null && raw == null) {
                if (n < 4) continue; // extremely unlikely; wait for a bigger first read
                boolean boxed = (buf[0] & 0xFF) == 0x55 && (buf[1] & 0xFF) == 0xCC && (buf[3] & 0xFF) == 0x57;
                if (boxed) {
                    container = new FrameParser(new FrameParser.Listener() {
                        @Override public void onVideo(byte[] b, int o, int l) { listener.onVideo(b, o, l); }
                        @Override public void onControl(byte[] b, int o, int l) { }
                    });
                } else {
                    raw = new AccessUnitSplitter(listener::onVideo);
                }
            }
            if (container != null) container.feed(buf, 0, n); else raw.feed(buf, 0, n);
        }
        if (raw != null) raw.flush();
    }

    private void closeSocket() {
        Socket s = socket;
        if (s != null) {
            try { s.close(); } catch (IOException ignored) { }
        }
    }
}
