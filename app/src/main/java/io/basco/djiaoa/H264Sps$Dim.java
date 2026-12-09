package io.basco.djiaoa;
public final class H264Sps$Dim {
    private final int height;
    private final int width;

    public H264Sps$Dim(int p1, int p2)
    {
        this.width = p1;
        this.height = p2;
        return;
    }

    public static synthetic io.basco.djiaoa.H264Sps$Dim copy$default(io.basco.djiaoa.H264Sps$Dim p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.width;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.height;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.width;
    }

    public final int component2()
    {
        return this.height;
    }

    public final io.basco.djiaoa.H264Sps$Dim copy(int p2, int p3)
    {
        return new io.basco.djiaoa.H264Sps$Dim(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof io.basco.djiaoa.H264Sps$Dim)) {
                if (this.width == ((io.basco.djiaoa.H264Sps$Dim) p5).width) {
                    if (this.height == ((io.basco.djiaoa.H264Sps$Dim) p5).height) {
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

    public final int getHeight()
    {
        return this.height;
    }

    public final int getWidth()
    {
        return this.width;
    }

    public int hashCode()
    {
        return ((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height));
    }

    public String toString()
    {
        return new StringBuilder("Dim(width=").append(this.width).append(", height=").append(this.height).append(")").toString();
    }
}
