package io.basco.djiaoa;
final class VideoDecoder$Companion$IntPair {
    private final int after;
    private final int at;

    public VideoDecoder$Companion$IntPair(int p1, int p2)
    {
        this.at = p1;
        this.after = p2;
        return;
    }

    public static synthetic io.basco.djiaoa.VideoDecoder$Companion$IntPair copy$default(io.basco.djiaoa.VideoDecoder$Companion$IntPair p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.at;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.after;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.at;
    }

    public final int component2()
    {
        return this.after;
    }

    public final io.basco.djiaoa.VideoDecoder$Companion$IntPair copy(int p2, int p3)
    {
        return new io.basco.djiaoa.VideoDecoder$Companion$IntPair(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof io.basco.djiaoa.VideoDecoder$Companion$IntPair)) {
                if (this.at == ((io.basco.djiaoa.VideoDecoder$Companion$IntPair) p5).at) {
                    if (this.after == ((io.basco.djiaoa.VideoDecoder$Companion$IntPair) p5).after) {
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getAfter()
    {
        return this.after;
    }

    public final int getAt()
    {
        return this.at;
    }

    public int hashCode()
    {
        return ((Integer.hashCode(this.at) * 31) + Integer.hashCode(this.after));
    }

    public String toString()
    {
        return new StringBuilder("IntPair(at=").append(this.at).append(", after=").append(this.after).append(")").toString();
    }
}
