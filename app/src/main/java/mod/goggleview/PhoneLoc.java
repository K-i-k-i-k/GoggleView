package mod.goggleview;
public final class PhoneLoc implements android.location.LocationListener, android.hardware.SensorEventListener {
    private static float acc;
    private static boolean asked;
    private static android.content.Context ctx;
    private static float decl;
    private static float gpsBrg;
    private static long gpsBrgT;
    private static boolean hasFix;
    private static float hdg;
    private static mod.goggleview.PhoneLoc inst;
    private static long lastGps;
    private static double lat;
    private static double lon;
    private static int n;
    private static boolean started;
    private static boolean want;

    public PhoneLoc()
    {
        return;
    }

    public static void clear()
    {
        mod.goggleview.PhoneLoc.hasFix = 0;
        mod.goggleview.PhoneLoc.n = 0;
        mod.goggleview.PhoneLoc.lat = 0;
        mod.goggleview.PhoneLoc.lon = 0;
        return;
    }

    public static void fsChanged(android.content.Context p5, boolean p6)
    {
        if (!p6) {
            mod.goggleview.PhoneLoc.want = 0;
            return;
        } else {
            if (p5 != null) {
                mod.goggleview.PhoneLoc.ctx = p5;
                mod.goggleview.PhoneLoc.want = 1;
                mod.goggleview.PhoneLoc.hdg = -1082130432;
                mod.goggleview.PhoneLoc.gpsBrg = -1082130432;
                if (mod.goggleview.PhoneLoc.hasPerm(p5)) {
                    mod.goggleview.PhoneLoc.register();
                    return;
                } else {
                    try {
                        if ((!mod.goggleview.PhoneLoc.asked) && ((p5 instanceof android.app.Activity))) {
                            mod.goggleview.PhoneLoc.asked = 1;
                            String[] v1_1 = new String[2];
                            v1_1[0] = "android.permission.ACCESS_FINE_LOCATION";
                            v1_1[1] = "android.permission.ACCESS_COARSE_LOCATION";
                            ((android.app.Activity) p5).requestPermissions(v1_1, 4711);
                        }
                    } catch (Throwable) {
                    }
                    return;
                }
            } else {
                return;
            }
        }
    }

    private static boolean hasPerm(android.content.Context p2)
    {
        if (p2.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
            if (p2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private static android.location.Location lk(android.location.LocationManager p1, String p2)
    {
        try {
            return p1.getLastKnownLocation(p2);
        } catch (Throwable) {
            return 0;
        }
    }

    public static void overlay(android.content.Context p1, boolean p2)
    {
        if (!p2) {
            mod.goggleview.PhoneLoc.stop();
            return;
        } else {
            if (p1 != null) {
                mod.goggleview.PhoneLoc.ctx = p1;
                if (mod.goggleview.PhoneLoc.hasPerm(p1)) {
                    mod.goggleview.PhoneLoc.register();
                }
            }
            return;
        }
    }

    private static void register()
    {
        if (!mod.goggleview.PhoneLoc.started) {
            android.content.Context v0_1 = mod.goggleview.PhoneLoc.ctx;
            if (v0_1 != null) {
                mod.goggleview.PhoneLoc v1_0 = mod.goggleview.PhoneLoc.inst;
                if (v1_0 == null) {
                    v1_0 = new mod.goggleview.PhoneLoc();
                    mod.goggleview.PhoneLoc.inst = v1_0;
                }
                mod.goggleview.PhoneLoc.started = 1;
                android.os.Looper v8 = android.os.Looper.getMainLooper();
                mod.goggleview.PhoneLoc v7 = v1_0;
                ((android.location.LocationManager) v0_1.getSystemService("location")).requestLocationUpdates("gps", 1000, 0, v7, v8);
                try {
                    ((android.location.LocationManager) v0_1.getSystemService("location")).requestLocationUpdates("network", 1000, 0, v7, v8);
                } catch (Throwable) {
                }
                mod.goggleview.PhoneLoc.req(v0_1, v1_0, "fused");
                mod.goggleview.PhoneLoc.req(v0_1, v1_0, "passive");
                android.hardware.SensorManager v2_10 = ((android.location.LocationManager) v0_1.getSystemService("location"));
                android.location.Location v3_3 = v2_10.getLastKnownLocation("gps");
            } else {
                return;
            }
        } else {
            return;
        }
    }

    private static void req(android.content.Context p7, mod.goggleview.PhoneLoc p8, String p9)
    {
        try {
            ((android.location.LocationManager) p7.getSystemService("location")).requestLocationUpdates(p9, 1000, 0, p8, android.os.Looper.getMainLooper());
        } catch (Throwable) {
        }
        return;
    }

    public static String snapshot()
    {
        if (mod.goggleview.PhoneLoc.want) {
            if (!mod.goggleview.PhoneLoc.started) {
                float v0_5 = mod.goggleview.PhoneLoc.ctx;
                if ((v0_5 == 0) || (!mod.goggleview.PhoneLoc.hasPerm(v0_5))) {
                    return "";
                } else {
                    mod.goggleview.PhoneLoc.register();
                }
            }
            if (mod.goggleview.PhoneLoc.hasFix) {
                float v0_3 = mod.goggleview.PhoneLoc.hdg;
                if ((v0_3 < 0) && ((System.currentTimeMillis() - mod.goggleview.PhoneLoc.gpsBrgT) <= 5000)) {
                    v0_3 = mod.goggleview.PhoneLoc.gpsBrg;
                }
                StringBuilder v1_6 = new StringBuilder();
                v1_6.append(mod.goggleview.PhoneLoc.lat);
                v1_6.append(",");
                v1_6.append(mod.goggleview.PhoneLoc.lon);
                v1_6.append(",");
                v1_6.append(mod.goggleview.PhoneLoc.acc);
                v1_6.append(",");
                v1_6.append(v0_3);
                v1_6.append(",");
                v1_6.append(mod.goggleview.PhoneLoc.n);
                return v1_6.toString();
            }
        }
        return "";
    }

    public static void stop()
    {
        mod.goggleview.PhoneLoc.want = 0;
        mod.goggleview.PhoneLoc.started = 0;
        mod.goggleview.PhoneLoc.hasFix = 0;
        mod.goggleview.PhoneLoc.hdg = -1082130432;
        mod.goggleview.PhoneLoc.gpsBrg = -1082130432;
        android.content.Context v0_1 = mod.goggleview.PhoneLoc.ctx;
        mod.goggleview.PhoneLoc v1_1 = mod.goggleview.PhoneLoc.inst;
        if ((v0_1 != null) && (v1_1 != null)) {
            ((android.location.LocationManager) v0_1.getSystemService("location")).removeUpdates(v1_1);
            try {
                ((android.hardware.SensorManager) v0_1.getSystemService("sensor")).unregisterListener(v1_1);
            } catch (Throwable) {
            }
            return;
        } else {
            return;
        }
    }

    private static void take(android.location.Location p12)
    {
        long v0 = System.currentTimeMillis();
        if (!"gps".equals(p12.getProvider())) {
            if ((v0 - mod.goggleview.PhoneLoc.lastGps) < 10000) {
                return;
            }
        } else {
            mod.goggleview.PhoneLoc.lastGps = v0;
        }
        double v2_1 = p12.getLatitude();
        mod.goggleview.PhoneLoc.lat = v2_1;
        double v4_1 = p12.getLongitude();
        mod.goggleview.PhoneLoc.lon = v4_1;
        mod.goggleview.PhoneLoc.acc = p12.getAccuracy();
        mod.goggleview.PhoneLoc.hasFix = 1;
        mod.goggleview.PhoneLoc.n = (mod.goggleview.PhoneLoc.n + 1);
        if ((p12.hasBearing()) && ((p12.hasSpeed()) && (p12.getSpeed() >= 1069547520))) {
            mod.goggleview.PhoneLoc.gpsBrg = p12.getBearing();
            mod.goggleview.PhoneLoc.gpsBrgT = v0;
        }
        try {
            mod.goggleview.PhoneLoc.decl = new android.hardware.GeomagneticField(((float) v2_1), ((float) v4_1), ((float) p12.getAltitude()), v0).getDeclination();
        } catch (Throwable) {
        }
        return;
    }

    public void onAccuracyChanged(android.hardware.Sensor p1, int p2)
    {
        return;
    }

    public void onLocationChanged(android.location.Location p1)
    {
        if (p1 != null) {
            mod.goggleview.PhoneLoc.take(p1);
        }
        return;
    }

    public void onProviderDisabled(String p1)
    {
        return;
    }

    public void onProviderEnabled(String p1)
    {
        return;
    }

    public void onSensorChanged(android.hardware.SensorEvent p10)
    {
        try {
            int v0_0 = p10.values;
            int v1 = v0_0.length;
        } catch (Throwable) {
            return;
        }
        if (v1 > 4) {
            v1 = 4;
        }
        float[] v3 = new float[v1];
        System.arraycopy(v0_0, 0, v3, 0, v1);
        float[] v5_1 = new float[9];
        android.hardware.SensorManager.getRotationMatrixFromVector(v5_1, v3);
        float[] v6_0 = 0;
        int v7_0 = mod.goggleview.PhoneLoc.ctx;
        if (v7_0 != 0) {
            v6_0 = ((android.view.WindowManager) v7_0.getSystemService("window")).getDefaultDisplay().getRotation();
        }
        int v7_7;
        int v8_1;
        if (v6_0 != 1) {
            if (v6_0 != 2) {
                if (v6_0 != 3) {
                    v7_7 = 1;
                    v8_1 = 2;
                } else {
                    v7_7 = 130;
                    v8_1 = 1;
                }
            } else {
                v7_7 = 129;
                v8_1 = 130;
            }
        } else {
            v7_7 = 2;
            v8_1 = 129;
        }
        float[] v6_2 = new float[9];
        android.hardware.SensorManager.remapCoordinateSystem(v5_1, v7_7, v8_1, v6_2);
        int v7_9 = new float[3];
        android.hardware.SensorManager.getOrientation(v6_2, v7_9);
        int v0_4 = 1135869952;
        mod.goggleview.PhoneLoc.hdg = (((((float) Math.toDegrees(((double) v7_9[0]))) + mod.goggleview.PhoneLoc.decl) + v0_4) % v0_4);
        return;
    }

    public void onStatusChanged(String p1, int p2, android.os.Bundle p3)
    {
        return;
    }
}
