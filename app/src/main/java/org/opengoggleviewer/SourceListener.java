package org.opengoggleviewer;

/** Callbacks shared by every video source (USB accessory, network). */
interface SourceListener {
    void onStatus(String message);
    void onVideo(byte[] buf, int off, int len);
    void onClosed();
}
