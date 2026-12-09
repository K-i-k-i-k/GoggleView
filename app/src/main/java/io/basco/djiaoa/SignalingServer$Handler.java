package io.basco.djiaoa;
public interface SignalingServer$Handler {

    public abstract void onViewerClosed(io.basco.djiaoa.SignalingServer$ViewerSocket p0);

    public abstract void onViewerMessage(io.basco.djiaoa.SignalingServer$ViewerSocket p0, String p1);

    public abstract boolean onViewerOpen(io.basco.djiaoa.SignalingServer$ViewerSocket p0);
}
