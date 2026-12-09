package mod.goggleview.util;
final class HevcFix$Rps {
    int[] d0;
    int[] d1;
    int numNeg;
    int numPos;
    boolean[] u0;
    boolean[] u1;

    private HevcFix$Rps()
    {
        boolean[] v0_0 = new int[0];
        this.d0 = v0_0;
        boolean[] v0_1 = new boolean[0];
        this.u0 = v0_1;
        boolean[] v0_2 = new int[0];
        this.d1 = v0_2;
        boolean[] v0_3 = new boolean[0];
        this.u1 = v0_3;
        return;
    }

    synthetic HevcFix$Rps(mod.goggleview.util.HevcFix$1 p1)
    {
        return;
    }

    int numDelta()
    {
        return (this.numNeg + this.numPos);
    }

    int numUsed()
    {
        int v1 = 0;
        boolean v0_0 = 0;
        int v2 = 0;
        while (v0_0 < this.numNeg) {
            if (this.u0[v0_0]) {
                v2++;
            }
            v0_0++;
        }
        while (v1 < this.numPos) {
            if (this.u1[v1]) {
                v2++;
            }
            v1++;
        }
        return v2;
    }
}
