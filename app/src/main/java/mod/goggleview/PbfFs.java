package mod.goggleview;
public final class PbfFs {
    private static byte[] d;

    private PbfFs()
    {
        return;
    }

    private static byte[] data()
    {
        byte[] v0_0 = mod.goggleview.PbfFs.d;
        if (v0_0 == null) {
            try {
                byte[] v0_2 = mod.goggleview.GvMap.c;
            } catch (byte[] v0) {
                return 0;
            }
            if (v0_2 != null) {
                java.io.InputStream v1_1 = v0_2.getAssets().open("home_placeholder.osm.pbf");
                java.io.ByteArrayOutputStream v2_0 = new java.io.ByteArrayOutputStream();
                byte[] v3_1 = new byte[8192];
                while(true) {
                    int v4 = v1_1.read(v3_1);
                    if (v4 < 0) {
                        break;
                    }
                    v2_0.write(v3_1, 0, v4);
                }
                v1_1.close();
                byte[] v0_1 = v2_0.toByteArray();
                mod.goggleview.PbfFs.d = v0_1;
                return v0_1;
            } else {
                return 0;
            }
        } else {
            return v0_0;
        }
    }

    public static String read(String p4, long p5, int p7)
    {
        try {
            String v0_0 = mod.goggleview.PbfFs.data();
        } catch (String v0) {
            return "";
        }
        if ((v0_0 != null) && ((p7 > 0) && (((int) p5) >= 0))) {
            int v2_1 = v0_0.length;
            if (((int) p5) < v2_1) {
                int v2_0 = (v2_1 - ((int) p5));
                if (p7 < v2_0) {
                    v2_0 = p7;
                }
                return android.util.Base64.encodeToString(v0_0, ((int) p5), v2_0, 2);
            }
        }
        return "";
    }

    public static long size(String p2)
    {
        try {
            long v0_0 = mod.goggleview.PbfFs.data();
        } catch (long v0) {
            return 0;
        }
        if (v0_0 != 0) {
            return ((long) v0_0.length);
        } else {
            return 0;
        }
    }
}
