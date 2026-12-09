package mod.goggleview;
final class RepPop$St {
    boolean done;
    int dur;
    float dx;
    float dy;
    boolean err;
    android.os.Handler h;
    boolean moved;
    android.media.MediaPlayer mp;
    boolean seeking;
    int sh0;
    int sw0;
    int sx;
    int sy;
    Runnable tick;
    boolean was;

    RepPop$St()
    {
        this.h = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    static void seek(mod.goggleview.RepPop$St p4, android.widget.VideoView p5, int p6)
    {
        try {
            Throwable v0 = p4.mp;
        } catch (Throwable v0) {
            try {
                p5.seekTo(p6);
            } catch (Throwable) {
            }
            return;
        }
        if (v0 == null) {
            p5.seekTo(p6);
            return;
        } else {
            v0.seekTo(((long) p6), 3);
            return;
        }
    }
}
