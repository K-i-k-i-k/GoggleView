package mod.goggleview;
public final class WifiTune {
    static int ack;
    static int boost;
    static int buf;
    static int exp;
    static int fw;

    static WifiTune()
    {
        mod.goggleview.WifiTune.defaults();
        return;
    }

    public static long ackMs()
    {
        return ((long) mod.goggleview.WifiTune.ack);
    }

    public static boolean boostOn()
    {
        if (mod.goggleview.WifiTune.boost == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public static int bufBytes()
    {
        return (mod.goggleview.WifiTune.buf << 20);
    }

    static void defaults()
    {
        mod.goggleview.WifiTune.exp = 250;
        mod.goggleview.WifiTune.ack = 10;
        mod.goggleview.WifiTune.buf = 8;
        mod.goggleview.WifiTune.boost = 1;
        mod.goggleview.WifiTune.fw = 60;
        return;
    }

    public static long expireMs()
    {
        return ((long) mod.goggleview.WifiTune.exp);
    }

    public static long frameWaitMs()
    {
        return ((long) mod.goggleview.WifiTune.fw);
    }

    static int get(int p1)
    {
        if (p1 != 4) {
            if (p1 != 0) {
                if (p1 != 1) {
                    if (p1 != 2) {
                        return mod.goggleview.WifiTune.boost;
                    } else {
                        return mod.goggleview.WifiTune.ack;
                    }
                } else {
                    return mod.goggleview.WifiTune.exp;
                }
            } else {
                return mod.goggleview.WifiTune.buf;
            }
        } else {
            return mod.goggleview.WifiTune.fw;
        }
    }

    static String label(int p4)
    {
        String v0_1 = new StringBuilder();
        if (p4 != 0) {
            if (p4 != 1) {
                if (p4 != 2) {
                    String v1_1;
                    v0_1.append("Wi-Fi performance mode: ");
                    if (mod.goggleview.WifiTune.boost == 0) {
                        v1_1 = "Off";
                    } else {
                        v1_1 = "On";
                    }
                    v0_1.append(v1_1);
                } else {
                    String v1_5;
                    v0_1.append("Resend speed: ");
                    String v1_3 = mod.goggleview.WifiTune.ack;
                    if (v1_3 > 10) {
                        if (v1_3 > 21) {
                            v1_5 = "Gentle";
                        } else {
                            v1_5 = "Normal";
                        }
                    } else {
                        v1_5 = "Fast";
                    }
                    v0_1.append(v1_5);
                }
            } else {
                v0_1.append("Loss wait: ");
                v0_1.append(mod.goggleview.WifiTune.exp);
                v0_1.append(" ms");
            }
        } else {
            v0_1.append("Receive buffer: ");
            v0_1.append(mod.goggleview.WifiTune.buf);
            v0_1.append(" MB");
        }
        return v0_1.toString();
    }

    public static void load(android.content.Context p3)
    {
        try {
            android.content.SharedPreferences v0 = mod.goggleview.WifiTune.prefs(p3);
            mod.goggleview.WifiTune.exp = v0.getInt("wl_exp", mod.goggleview.WifiTune.exp);
            mod.goggleview.WifiTune.ack = v0.getInt("wl_ack", mod.goggleview.WifiTune.ack);
            mod.goggleview.WifiTune.buf = v0.getInt("wl_buf", mod.goggleview.WifiTune.buf);
            mod.goggleview.WifiTune.boost = v0.getInt("wl_boost", mod.goggleview.WifiTune.boost);
            mod.goggleview.WifiTune.fw = v0.getInt("wl_fw", mod.goggleview.WifiTune.fw);
        } catch (Throwable) {
        }
        return;
    }

    static android.content.SharedPreferences prefs(android.content.Context p2)
    {
        return p2.getSharedPreferences("goggleview_prefs", 0);
    }

    static void put(int p1, int p2)
    {
        if (p1 != 4) {
            if (p1 != 0) {
                if (p1 != 1) {
                    if (p1 != 2) {
                        mod.goggleview.WifiTune.boost = p2;
                        return;
                    } else {
                        mod.goggleview.WifiTune.ack = p2;
                        return;
                    }
                } else {
                    mod.goggleview.WifiTune.exp = p2;
                    return;
                }
            } else {
                mod.goggleview.WifiTune.buf = p2;
                return;
            }
        } else {
            mod.goggleview.WifiTune.fw = p2;
            return;
        }
    }

    public static void save(android.content.Context p3)
    {
        try {
            mod.goggleview.WifiTune.prefs(p3).edit().putInt("wl_exp", mod.goggleview.WifiTune.exp).putInt("wl_ack", mod.goggleview.WifiTune.ack).putInt("wl_buf", mod.goggleview.WifiTune.buf).putInt("wl_boost", mod.goggleview.WifiTune.boost).putInt("wl_fw", mod.goggleview.WifiTune.fw).commit();
        } catch (Throwable) {
        }
        return;
    }

    static void step(int p2)
    {
        if (p2 != 0) {
            if (p2 != 1) {
                if (p2 != 2) {
                    mod.goggleview.WifiTune.boost = (mod.goggleview.WifiTune.boost ^ 1);
                    return;
                } else {
                    int v0_1 = mod.goggleview.WifiTune.ack;
                    if (v0_1 != 10) {
                        if (v0_1 != 21) {
                            if (v0_1 != 40) {
                                mod.goggleview.WifiTune.ack = 10;
                                return;
                            } else {
                                mod.goggleview.WifiTune.ack = 10;
                                return;
                            }
                        } else {
                            mod.goggleview.WifiTune.ack = 40;
                            return;
                        }
                    } else {
                        mod.goggleview.WifiTune.ack = 21;
                        return;
                    }
                }
            } else {
                int v0_7 = mod.goggleview.WifiTune.exp;
                if (v0_7 != 100) {
                    if (v0_7 != 150) {
                        if (v0_7 != 250) {
                            if (v0_7 != 400) {
                                if (v0_7 != 600) {
                                    mod.goggleview.WifiTune.exp = 100;
                                    return;
                                } else {
                                    mod.goggleview.WifiTune.exp = 100;
                                    return;
                                }
                            } else {
                                mod.goggleview.WifiTune.exp = 600;
                                return;
                            }
                        } else {
                            mod.goggleview.WifiTune.exp = 400;
                            return;
                        }
                    } else {
                        mod.goggleview.WifiTune.exp = 250;
                        return;
                    }
                } else {
                    mod.goggleview.WifiTune.exp = 150;
                    return;
                }
            }
        } else {
            int v0_15 = mod.goggleview.WifiTune.buf;
            if (v0_15 != 2) {
                if (v0_15 != 4) {
                    if (v0_15 != 8) {
                        if (v0_15 != 16) {
                            mod.goggleview.WifiTune.buf = 2;
                            return;
                        } else {
                            mod.goggleview.WifiTune.buf = 2;
                            return;
                        }
                    } else {
                        mod.goggleview.WifiTune.buf = 16;
                        return;
                    }
                } else {
                    mod.goggleview.WifiTune.buf = 8;
                    return;
                }
            } else {
                mod.goggleview.WifiTune.buf = 4;
                return;
            }
        }
    }
}
