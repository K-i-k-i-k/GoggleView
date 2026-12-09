package mod.goggleview;
final class WaitFeed$P implements android.media.MediaPlayer$OnPreparedListener, android.media.MediaPlayer$OnErrorListener {

    WaitFeed$P()
    {
        return;
    }

    public boolean onError(android.media.MediaPlayer p2, int p3, int p4)
    {
        return 1;
    }

    public void onPrepared(android.media.MediaPlayer p3)
    {
        p3.setLooping(1);
        p3.setVolume(0, 0);
        return;
    }
}
