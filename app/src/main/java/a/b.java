package a;
public abstract synthetic class B {

    public static synthetic void a(java.util.concurrent.ExecutorService p5)
    {
        if (p5 != java.util.concurrent.ForkJoinPool.commonPool()) {
            boolean v0_1 = p5.isTerminated();
            if (!v0_1) {
                p5.shutdown();
                int v1 = 0;
                while (!v0_1) {
                    try {
                        v0_1 = p5.awaitTermination(1, java.util.concurrent.TimeUnit.DAYS);
                    } catch (InterruptedException) {
                        if (v1 == 0) {
                            p5.shutdownNow();
                            v1 = 1;
                        }
                    }
                }
                if (v1 != 0) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        return;
    }
}
