package mod.goggleview;
public class IntegrityGuard {
    private static final String a = "04560401030f025656060702510e03040455000202030f545555035256060503";
    private static final String b = "550e040651005502555256510255530e5254070e5402060e0201025600040e0f";

    private static String digest(android.content.Context p10)
    {
        try {
            android.content.pm.Signature v7_0;
            int v0_0 = p10.getPackageManager();
            String v1 = p10.getPackageName();
        } catch (int v0) {
            return 0;
        }
        if (android.os.Build$VERSION.SDK_INT < 28) {
            v7_0 = v0_0.getPackageInfo(v1, 64).signatures;
        } else {
            v7_0 = v0_0.getPackageInfo(v1, 134217728).signingInfo.getApkContentsSigners();
        }
        return mod.goggleview.IntegrityGuard.toHex(java.security.MessageDigest.getInstance("SHA-256").digest(v7_0[0].toByteArray()));
    }

    private static String expected()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(mod.goggleview.IntegrityGuard.a);
        v0_1.append(mod.goggleview.IntegrityGuard.b);
        String v0_2 = v0_1.toString();
        int v1_2 = v0_2.length();
        String v2_1 = new StringBuilder();
        int v3 = 0;
        while (v3 < v1_2) {
            v2_1.append(((char) (Integer.parseInt(v0_2.substring(v3, (v3 + 2)), 16) ^ 55)));
            v3 += 2;
        }
        return v2_1.toString();
    }

    private static String toHex(byte[] p6)
    {
        String v0_1 = new StringBuilder();
        int v1 = 0;
        int v2 = p6.length;
        while (v1 < v2) {
            v0_1.append(Integer.toHexString(((p6[v1] & 255) | 256)).substring(1));
            v1++;
        }
        return v0_1.toString();
    }

    public static boolean valid(android.content.Context p3)
    {
        try {
            int v0_0 = mod.goggleview.IntegrityGuard.expected();
            String v1 = mod.goggleview.IntegrityGuard.digest(p3);
        } catch (int v0) {
            return 0;
        }
        if (v1 == null) {
            return 0;
        } else {
            return v0_0.equals(v1);
        }
    }
}
