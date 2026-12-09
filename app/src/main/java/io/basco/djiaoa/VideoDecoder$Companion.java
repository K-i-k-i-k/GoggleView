package io.basco.djiaoa;
public final class VideoDecoder$Companion {

    private VideoDecoder$Companion()
    {
        return;
    }

    public synthetic VideoDecoder$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic byte[] access$withStartCode(io.basco.djiaoa.VideoDecoder$Companion p0, byte[] p1)
    {
        return p0.withStartCode(p1);
    }

    private final byte[] withStartCode(byte[] p5)
    {
        byte[] v0_2 = new byte[(p5.length + 4)];
        v0_2[3] = 1;
        System.arraycopy(p5, 0, v0_2, 4, p5.length);
        return v0_2;
    }

    public final kotlin.Pair extractNalUnits$capacitor_dji_aoa_release(byte[] p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "data");
        java.util.List v0_3 = ((java.util.List) new java.util.ArrayList());
        kotlin.Pair v1_9 = ((java.util.List) new java.util.ArrayList());
        int v2_1 = 0;
        int v3_3 = 0;
        while (v3_3 < (p7.length - 2)) {
            if ((p7[v3_3] == 0) && (p7[(v3_3 + 1)] == 0)) {
                if ((v3_3 >= (p7.length - 3)) || ((p7[(v3_3 + 2)] != 0) || (p7[(v3_3 + 3)] != 1))) {
                    if (p7[(v3_3 + 2)] != 1) {
                        v3_3++;
                    } else {
                        int v5_4 = (v3_3 + 3);
                        v1_9.add(new io.basco.djiaoa.VideoDecoder$Companion$IntPair(v3_3, v5_4));
                    }
                } else {
                    v5_4 = (v3_3 + 4);
                    v1_9.add(new io.basco.djiaoa.VideoDecoder$Companion$IntPair(v3_3, v5_4));
                }
                v3_3 = v5_4;
            }
        }
        if (!v1_9.isEmpty()) {
            int v3_2 = (v1_9.size() - 1);
            while (v2_1 < v3_2) {
                io.basco.djiaoa.VideoDecoder$Companion$IntPair v4_4 = ((io.basco.djiaoa.VideoDecoder$Companion$IntPair) v1_9.get(v2_1)).getAfter();
                v2_1++;
                int v5_3 = ((io.basco.djiaoa.VideoDecoder$Companion$IntPair) v1_9.get(v2_1)).getAt();
                if (v5_3 > v4_4) {
                    v0_3.add(kotlin.collections.ArraysKt.copyOfRange(p7, v4_4, v5_3));
                }
            }
            return new kotlin.Pair(v0_3, kotlin.collections.ArraysKt.copyOfRange(p7, ((io.basco.djiaoa.VideoDecoder$Companion$IntPair) kotlin.collections.CollectionsKt.last(v1_9)).getAt(), p7.length));
        } else {
            return new kotlin.Pair(v0_3, p7);
        }
    }
}
