package mod.goggleview.util;
public final class HevcFix {
    private final mod.goggleview.util.HevcFix$Pps[] ppsTab;
    private final mod.goggleview.util.HevcFix$Sps[] spsTab;

    public HevcFix()
    {
        mod.goggleview.util.HevcFix$Pps[] v0_1 = new mod.goggleview.util.HevcFix$Sps[16];
        this.spsTab = v0_1;
        mod.goggleview.util.HevcFix$Pps[] v0_3 = new mod.goggleview.util.HevcFix$Pps[64];
        this.ppsTab = v0_3;
        return;
    }

    private static int ceilLog2(int p6)
    {
        int v0 = 0;
        while ((1 << v0) < ((long) p6)) {
            v0++;
        }
        return v0;
    }

    private static byte[] escape(byte[] p10, int p11, int p12, int p13)
    {
        byte[] v5 = new byte[(((p11 / 2) + p11) + 16)];
        v5[0] = 0;
        v5[1] = 0;
        v5[2] = 0;
        v5[3] = 1;
        v5[4] = ((byte) p12);
        int v3_1 = 6;
        v5[5] = ((byte) p13);
        int v4 = 0;
        int v0_2 = 0;
        while (v4 < p11) {
            int v2_3;
            int v6 = (p10[v4] & 255);
            if ((v0_2 < 2) || (v6 > 3)) {
                v2_3 = v3_1;
            } else {
                v2_3 = (v3_1 + 1);
                v5[v3_1] = 3;
                v0_2 = 0;
            }
            v3_1 = (v2_3 + 1);
            v5[v2_3] = ((byte) v6);
            if (v6 != 0) {
                v0_2 = 0;
            } else {
                v0_2++;
            }
            v4++;
        }
        if ((p11 > 0) && (p10[(p11 - 1)] == 0)) {
            int v0_5 = (v3_1 + 1);
            v5[v3_1] = 3;
            v3_1 = v0_5;
        }
        return java.util.Arrays.copyOf(v5, v3_1);
    }

    private void parsePps(mod.goggleview.util.HevcFix$BR p11)
    {
        int v0_1;
        int v2 = 0;
        int v1_0 = 1;
        mod.goggleview.util.HevcFix$Pps v7_1 = new mod.goggleview.util.HevcFix$Pps(0);
        int v8 = p11.ue();
        v7_1.spsId = p11.ue();
        if (p11.u1() != 1) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        int v0_7;
        v7_1.dependentSlices = v0_1;
        if (p11.u1() != 1) {
            v0_7 = 0;
        } else {
            v0_7 = 1;
        }
        int v0_19;
        v7_1.outputFlagPresent = v0_7;
        v7_1.extraBits = p11.u(3);
        p11.u1();
        if (p11.u1() != 1) {
            v0_19 = 0;
        } else {
            v0_19 = 1;
        }
        int v0_25;
        v7_1.cabacInitPresent = v0_19;
        v7_1.defL0 = (p11.ue() + 1);
        v7_1.defL1 = (p11.ue() + 1);
        p11.se();
        p11.u1();
        if (p11.u1() != 1) {
            v0_25 = 0;
        } else {
            v0_25 = 1;
        }
        if (p11.u1() == 1) {
            p11.ue();
        }
        int v3_22;
        p11.se();
        p11.se();
        if (p11.u1() != 1) {
            v3_22 = 0;
        } else {
            v3_22 = 1;
        }
        int v3_24;
        v7_1.chromaQpOffsetsPresent = v3_22;
        if (p11.u1() != 1) {
            v3_24 = 0;
        } else {
            v3_24 = 1;
        }
        int v3_26;
        v7_1.weightedPred = v3_24;
        if (p11.u1() != 1) {
            v3_26 = 0;
        } else {
            v3_26 = 1;
        }
        int v3_28;
        v7_1.weightedBipred = v3_26;
        p11.u1();
        if (p11.u1() != 1) {
            v3_28 = 0;
        } else {
            v3_28 = 1;
        }
        int v3_30;
        v7_1.tiles = v3_28;
        if (p11.u1() != 1) {
            v3_30 = 0;
        } else {
            v3_30 = 1;
        }
        v7_1.wpp = v3_30;
        if (v7_1.tiles) {
            int v4_2 = p11.ue();
            int v5_2 = p11.ue();
            if (p11.u1() == 0) {
                int v3_19 = 0;
                while (v3_19 < v4_2) {
                    p11.ue();
                    v3_19++;
                }
                int v3_18 = 0;
                while (v3_18 < v5_2) {
                    p11.ue();
                    v3_18++;
                }
            }
            p11.u1();
        }
        int v3_1;
        if (p11.u1() != 1) {
            v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        int v3_3;
        v7_1.lfAcrossSlices = v3_1;
        if (p11.u1() != 1) {
            v3_3 = 0;
        } else {
            v3_3 = 1;
        }
        v7_1.deblockCtrl = v3_3;
        if (v7_1.deblockCtrl) {
            int v3_6;
            if (p11.u1() != 1) {
                v3_6 = 0;
            } else {
                v3_6 = 1;
            }
            int v3_8;
            v7_1.deblockOverride = v3_6;
            if (p11.u1() != 1) {
                v3_8 = 0;
            } else {
                v3_8 = 1;
            }
            v7_1.deblockDisabled = v3_8;
            if (!v7_1.deblockDisabled) {
                p11.se();
                p11.se();
            }
        }
        if (p11.u1() == 1) {
            mod.goggleview.util.HevcFix.scalingList(p11);
        }
        int v3_12;
        if (p11.u1() != 1) {
            v3_12 = 0;
        } else {
            v3_12 = 1;
        }
        int v3_14;
        v7_1.listsMod = v3_12;
        p11.ue();
        if (p11.u1() != 1) {
            v3_14 = 0;
        } else {
            v3_14 = 1;
        }
        v7_1.sliceHdrExt = v3_14;
        if (p11.u1() == 1) {
            int v3_17;
            if (p11.u1() != 1) {
                v3_17 = 0;
            } else {
                v3_17 = 1;
            }
            int v4_1;
            if (p11.u1() != 1) {
                v4_1 = 0;
            } else {
                v4_1 = 1;
            }
            int v5_1;
            if (p11.u1() != 1) {
                v5_1 = 0;
            } else {
                v5_1 = 1;
            }
            int v6_1;
            if (p11.u1() != 1) {
                v6_1 = 0;
            } else {
                v6_1 = 1;
            }
            p11.u(4);
            if ((v4_1 == 0) && ((v5_1 == 0) && (v6_1 == 0))) {
                if (v3_17 != 0) {
                    if (v0_25 != 0) {
                        p11.ue();
                    }
                    p11.u1();
                    if (p11.u1() != 1) {
                        v1_0 = 0;
                    }
                    v7_1.chromaQpOffsetListEnabled = v1_0;
                    if (v7_1.chromaQpOffsetListEnabled) {
                        p11.ue();
                        int v0_6 = (p11.ue() + 1);
                        while (v2 < v0_6) {
                            p11.se();
                            p11.se();
                            v2++;
                        }
                    }
                    p11.ue();
                    p11.ue();
                }
            } else {
                throw new IllegalStateException("pps ext");
            }
        }
        if ((v8 >= 0) && (v8 < this.ppsTab.length)) {
            this.ppsTab[v8] = v7_1;
            return;
        } else {
            throw new IllegalStateException("pps id");
        }
    }

    private static mod.goggleview.util.HevcFix$Rps parseRps(mod.goggleview.util.HevcFix$BR p12, int p13, int p14, mod.goggleview.util.HevcFix$Rps[] p15)
    {
        if ((p13 == 0) || (p12.u1() != 1)) {
            int v0_47 = 0;
        } else {
            v0_47 = 1;
        }
        mod.goggleview.util.HevcFix$Rps v3_1 = new mod.goggleview.util.HevcFix$Rps(0);
        if (v0_47 == 0) {
            v3_1.numNeg = p12.ue();
            v3_1.numPos = p12.ue();
            if ((v3_1.numNeg <= 16) && (v3_1.numPos <= 16)) {
                int v0_38 = new int[v3_1.numNeg];
                v3_1.d0 = v0_38;
                int v0_40 = new boolean[v3_1.numNeg];
                v3_1.u0 = v0_40;
                int v0_42 = new int[v3_1.numPos];
                v3_1.d1 = v0_42;
                int v0_44 = new boolean[v3_1.numPos];
                v3_1.u1 = v0_44;
                int v1_7 = 0;
                int v0_45 = 0;
                while (v0_45 < v3_1.numNeg) {
                    int v2_27;
                    v1_7 -= (p12.ue() + 1);
                    v3_1.d0[v0_45] = v1_7;
                    if (p12.u1() != 1) {
                        v2_27 = 0;
                    } else {
                        v2_27 = 1;
                    }
                    v3_1.u0[v0_45] = v2_27;
                    v0_45++;
                }
                int v1_8 = 0;
                int v0_46 = 0;
                while (v0_46 < v3_1.numPos) {
                    int v2_22;
                    v1_8 += (p12.ue() + 1);
                    v3_1.d1[v0_46] = v1_8;
                    if (p12.u1() != 1) {
                        v2_22 = 0;
                    } else {
                        v2_22 = 1;
                    }
                    v3_1.u1[v0_46] = v2_22;
                    v0_46++;
                }
            } else {
                throw new IllegalStateException("rps size");
            }
        } else {
            int v0_50 = 1;
            if (p13 == p14) {
                v0_50 = (p12.ue() + 1);
            }
            boolean[] v4_2 = ((1 - (p12.u1() * 2)) * (p12.ue() + 1));
            if ((p13 - v0_50) >= 0) {
                int v5_2 = p15[(p13 - v0_50)];
                boolean v6_6 = v5_2.numDelta();
                boolean[] v7 = new boolean[(v6_6 + 1)];
                boolean[] v8 = new boolean[(v6_6 + 1)];
                int v1_0 = 0;
                while (v1_0 <= v6_6) {
                    int v0_29;
                    if (p12.u1() != 1) {
                        v0_29 = 0;
                    } else {
                        v0_29 = 1;
                    }
                    v7[v1_0] = v0_29;
                    v8[v1_0] = 1;
                    if (!v7[v1_0]) {
                        int v0_33;
                        if (p12.u1() != 1) {
                            v0_33 = 0;
                        } else {
                            v0_33 = 1;
                        }
                        v8[v1_0] = v0_33;
                    }
                    v1_0++;
                }
                int[] v9_0 = new int[(v6_6 + 1)];
                boolean[] v10_0 = new boolean[(v6_6 + 1)];
                int v1_1 = 0;
                int v2_0 = (v5_2.numPos - 1);
                while (v2_0 >= 0) {
                    int v0_25;
                    int v0_24 = (v5_2.d1[v2_0] + v4_2);
                    if ((v0_24 >= 0) || (!v8[(v5_2.numNeg + v2_0)])) {
                        v0_25 = v1_1;
                    } else {
                        v9_0[v1_1] = v0_24;
                        v0_25 = (v1_1 + 1);
                        v10_0[v1_1] = v7[(v5_2.numNeg + v2_0)];
                    }
                    v2_0--;
                    v1_1 = v0_25;
                }
                if ((v4_2 < null) && (v8[v6_6])) {
                    v9_0[v1_1] = v4_2;
                    int v0_6 = (v1_1 + 1);
                    v10_0[v1_1] = v7[v6_6];
                    v1_1 = v0_6;
                }
                int v0_8 = 0;
                while (v0_8 < v5_2.numNeg) {
                    int v2_12 = (v5_2.d0[v0_8] + v4_2);
                    if ((v2_12 < 0) && (v8[v0_8])) {
                        v9_0[v1_1] = v2_12;
                        int v2_13 = (v1_1 + 1);
                        v10_0[v1_1] = v7[v0_8];
                        v1_1 = v2_13;
                    }
                    v0_8++;
                }
                v3_1.numNeg = v1_1;
                v3_1.d0 = v9_0;
                v3_1.u0 = v10_0;
                int[] v9_1 = new int[(v6_6 + 1)];
                boolean[] v10_1 = new boolean[(v6_6 + 1)];
                int v1_2 = 0;
                int v2_3 = (v5_2.numNeg - 1);
                while (v2_3 >= 0) {
                    int v0_21;
                    int v0_19 = (v5_2.d0[v2_3] + v4_2);
                    if ((v0_19 <= 0) || (!v8[v2_3])) {
                        v0_21 = v1_2;
                    } else {
                        v9_1[v1_2] = v0_19;
                        v0_21 = (v1_2 + 1);
                        v10_1[v1_2] = v7[v2_3];
                    }
                    v2_3--;
                    v1_2 = v0_21;
                }
                if ((v4_2 > null) && (v8[v6_6])) {
                    v9_1[v1_2] = v4_2;
                    int v0_14 = (v1_2 + 1);
                    v10_1[v1_2] = v7[v6_6];
                    v1_2 = v0_14;
                }
                int v0_15 = 0;
                while (v0_15 < v5_2.numPos) {
                    int v2_8 = (v5_2.d1[v0_15] + v4_2);
                    if ((v2_8 > 0) && (v8[(v5_2.numNeg + v0_15)])) {
                        v9_1[v1_2] = v2_8;
                        int v2_9 = (v1_2 + 1);
                        v10_1[v1_2] = v7[(v5_2.numNeg + v0_15)];
                        v1_2 = v2_9;
                    }
                    v0_15++;
                }
                v3_1.numPos = v1_2;
                v3_1.d1 = v9_1;
                v3_1.u1 = v10_1;
            } else {
                throw new IllegalStateException("rps ref");
            }
        }
        return v3_1;
    }

    private void parseSps(mod.goggleview.util.HevcFix$BR p12)
    {
        String v1_0 = 0;
        mod.goggleview.util.HevcFix$Sps v4_1 = new mod.goggleview.util.HevcFix$Sps(0);
        p12.u(4);
        String v2_9 = p12.u(3);
        p12.u1();
        mod.goggleview.util.HevcFix.ptl(p12, v2_9);
        int v5 = p12.ue();
        v4_1.chromaFormatIdc = p12.ue();
        if (v4_1.chromaFormatIdc == 3) {
            v4_1.separateColourPlane = p12.u1();
        }
        int v0_23;
        if (v4_1.separateColourPlane != 1) {
            v0_23 = v4_1.chromaFormatIdc;
        } else {
            v0_23 = 0;
        }
        v4_1.chromaArrayType = v0_23;
        int v6_1 = p12.ue();
        int v7 = p12.ue();
        if (p12.u1() == 1) {
            p12.ue();
            p12.ue();
            p12.ue();
            p12.ue();
        }
        int v0_28;
        p12.ue();
        p12.ue();
        v4_1.log2MaxPocLsb = (p12.ue() + 4);
        if (p12.u1() != 1) {
            v0_28 = 0;
        } else {
            v0_28 = 1;
        }
        int v0_19;
        if (v0_28 == 0) {
            v0_19 = v2_9;
        } else {
            v0_19 = 0;
        }
        while (v0_19 <= v2_9) {
            p12.ue();
            p12.ue();
            p12.ue();
            v0_19++;
        }
        int v8 = ((p12.ue() + 3) + p12.ue());
        p12.ue();
        p12.ue();
        p12.ue();
        p12.ue();
        if ((p12.u1() == 1) && (p12.u1() == 1)) {
            mod.goggleview.util.HevcFix.scalingList(p12);
        }
        int v0_35;
        p12.u1();
        if (p12.u1() != 1) {
            v0_35 = 0;
        } else {
            v0_35 = 1;
        }
        v4_1.sao = v0_35;
        if (p12.u1() == 1) {
            p12.u(4);
            p12.u(4);
            p12.ue();
            p12.ue();
            p12.u1();
        }
        v4_1.numStRps = p12.ue();
        if (v4_1.numStRps <= 64) {
            int v0_40 = new mod.goggleview.util.HevcFix$Rps[v4_1.numStRps];
            v4_1.rps = v0_40;
            int v0_16 = 0;
            while (v0_16 < v4_1.numStRps) {
                v4_1.rps[v0_16] = mod.goggleview.util.HevcFix.parseRps(p12, v0_16, v4_1.numStRps, v4_1.rps);
                v0_16++;
            }
            int v0_0;
            if (p12.u1() != 1) {
                v0_0 = 0;
            } else {
                v0_0 = 1;
            }
            v4_1.ltPresent = v0_0;
            if (v4_1.ltPresent) {
                v4_1.numLtSps = p12.ue();
                int v0_4 = new boolean[v4_1.numLtSps];
                v4_1.ltUsedSps = v0_4;
                int v0_5 = 0;
                while (v0_5 < v4_1.numLtSps) {
                    String v2_5;
                    p12.u(v4_1.log2MaxPocLsb);
                    if (p12.u1() != 1) {
                        v2_5 = 0;
                    } else {
                        v2_5 = 1;
                    }
                    v4_1.ltUsedSps[v0_5] = v2_5;
                    v0_5++;
                }
            }
            if (p12.u1() == 1) {
                v1_0 = 1;
            }
            v4_1.temporalMvp = v1_0;
            int v0_7 = (1 << v8);
            v4_1.picSizeInCtbs = ((((v7 + v0_7) - 1) / v0_7) * (((v6_1 + v0_7) - 1) / v0_7));
            if ((v5 >= 0) && (v5 < this.spsTab.length)) {
                this.spsTab[v5] = v4_1;
                return;
            } else {
                throw new IllegalStateException("sps id");
            }
        } else {
            throw new IllegalStateException("num rps");
        }
    }

    private static void predWeight(mod.goggleview.util.HevcFix$BR p10, mod.goggleview.util.HevcFix$Sps p11, int p12, int p13, int p14)
    {
        int v6;
        p10.ue();
        if (p11.chromaArrayType == 0) {
            v6 = 0;
        } else {
            v6 = 1;
        }
        if (v6 != 0) {
            p10.se();
        }
        int v5 = 0;
        do {
            int v0_0;
            if (p12 != 0) {
                v0_0 = 0;
            } else {
                v0_0 = 1;
            }
            if (v5 > v0_0) {
                return;
            } else {
                int v0_1;
                if (v5 != 0) {
                    v0_1 = p14;
                } else {
                    v0_1 = p13;
                }
                boolean[] v7 = new boolean[v0_1];
                boolean[] v8 = new boolean[v0_1];
                int v4_0 = 0;
                while (v4_0 < v0_1) {
                    int v1_8;
                    if (p10.u1() != 1) {
                        v1_8 = 0;
                    } else {
                        v1_8 = 1;
                    }
                    v7[v4_0] = v1_8;
                    v4_0++;
                }
                if (v6 != 0) {
                    int v4_1 = 0;
                    while (v4_1 < v0_1) {
                        int v1_5;
                        if (p10.u1() != 1) {
                            v1_5 = 0;
                        } else {
                            v1_5 = 1;
                        }
                        v8[v4_1] = v1_5;
                        v4_1++;
                    }
                }
                int v4_2 = 0;
                while (v4_2 < v0_1) {
                    if (v7[v4_2]) {
                        p10.se();
                        p10.se();
                    }
                }
                v5++;
            }
        } while(!v8[v4_2]);
        v4_2++;
    }

    private static void ptl(mod.goggleview.util.HevcFix$BR p8, int p9)
    {
        int v2 = 0;
        p8.skip(88);
        p8.skip(8);
        boolean[] v4 = new boolean[8];
        boolean[] v5 = new boolean[8];
        int v3 = 0;
        while (v3 < p9) {
            int v0_4;
            if (p8.u1() != 1) {
                v0_4 = 0;
            } else {
                v0_4 = 1;
            }
            int v0_6;
            v4[v3] = v0_4;
            if (p8.u1() != 1) {
                v0_6 = 0;
            } else {
                v0_6 = 1;
            }
            v5[v3] = v0_6;
            v3++;
        }
        if (p9 > 0) {
            int v0_0 = p9;
            while (v0_0 < 8) {
                p8.skip(2);
                v0_0++;
            }
        }
        while (v2 < p9) {
            if (v4[v2]) {
                p8.skip(88);
            }
            if (v5[v2]) {
                p8.skip(8);
            }
            v2++;
        }
        return;
    }

    private static void scalingList(mod.goggleview.util.HevcFix$BR p7)
    {
        int v5 = 0;
        while (v5 < 4) {
            int v4 = 0;
            while (v4 < 6) {
                if (p7.u1() != 0) {
                    int v6_3 = Math.min(64, (1 << ((v5 << 1) + 4)));
                    if (v5 > 1) {
                        p7.se();
                    }
                    int v0_3 = 0;
                    while (v0_3 < v6_3) {
                        p7.se();
                        v0_3++;
                    }
                } else {
                    p7.ue();
                }
                int v0_4;
                if (v5 != 3) {
                    v0_4 = 1;
                } else {
                    v0_4 = 3;
                }
                v4 = (v0_4 + v4);
            }
            v5++;
        }
        return;
    }

    private static byte[] unescape(byte[] p7, int p8, int p9, int[] p10)
    {
        byte[] v5 = new byte[p9];
        int v4 = 0;
        int v0 = 0;
        int v2 = 0;
        while (v4 < p9) {
            byte v6 = p7[(p8 + v4)];
            if ((v0 < 2) || (v6 != 3)) {
                int v3_2 = (v2 + 1);
                v5[v2] = v6;
                if (v6 != 0) {
                    v0 = 0;
                } else {
                    v0++;
                }
                v2 = v3_2;
            } else {
                v0 = 0;
            }
            v4++;
        }
        p10[0] = v2;
        return v5;
    }

    public void param(byte[] p6, int p7)
    {
        try {
            Exception v0_3 = ((p6[4] >> 1) & 63);
            int v1_4 = new int[1];
            mod.goggleview.util.HevcFix$BR v3_1 = new mod.goggleview.util.HevcFix$BR(mod.goggleview.util.HevcFix.unescape(p6, 6, (p7 - 6), v1_4), v1_4[0]);
        } catch (Exception v0) {
            return;
        }
        if (v0_3 != 33) {
            if (v0_3 != 34) {
                return;
            } else {
                this.parsePps(v3_1);
                return;
            }
        } else {
            this.parseSps(v3_1);
            return;
        }
    }

    public byte[] toCra(byte[] p17, int p18)
    {
        try {
            int v1_54;
            if (((p17[4] >> 1) & 63) <= 9) {
                int v1_66 = new int[1];
                byte[] v8 = mod.goggleview.util.HevcFix.unescape(p17, 6, (p18 - 6), v1_66);
                int v9 = v1_66[0];
                mod.goggleview.util.HevcFix$BR v10_1 = new mod.goggleview.util.HevcFix$BR(v8, v9);
                int v11 = v10_1.u1();
                int v1_24 = v10_1.ue();
                if ((v1_24 < this.ppsTab.length) && (this.ppsTab[v1_24] != null)) {
                    mod.goggleview.util.HevcFix$Pps v12 = this.ppsTab[v1_24];
                    mod.goggleview.util.HevcFix$Sps v13 = this.spsTab[v12.spsId];
                    if (v13 != null) {
                        int v1_57 = 0;
                        if (v11 == 0) {
                            if (v12.dependentSlices) {
                                if (v10_1.u1() != 1) {
                                    v1_57 = 0;
                                } else {
                                    v1_57 = 1;
                                }
                            }
                            v10_1.skip(mod.goggleview.util.HevcFix.ceilLog2(v13.picSizeInCtbs));
                        }
                        if (v1_57 == 0) {
                            v10_1.skip(v12.extraBits);
                            int v14 = v10_1.ue();
                            if (v14 <= 2) {
                                if (v12.outputFlagPresent) {
                                    v10_1.u1();
                                }
                                if (v13.separateColourPlane == 1) {
                                    v10_1.u(2);
                                }
                                int v1_3;
                                v10_1.skip(v13.log2MaxPocLsb);
                                if (v10_1.u1() != 0) {
                                    int v1_68 = 0;
                                    if (v13.numStRps > 1) {
                                        v1_68 = v10_1.u(mod.goggleview.util.HevcFix.ceilLog2(v13.numStRps));
                                    }
                                    if (v1_68 < v13.numStRps) {
                                        v1_3 = (v13.rps[v1_68].numUsed() + 0);
                                    } else {
                                        v1_54 = 0;
                                    }
                                } else {
                                    v1_3 = (mod.goggleview.util.HevcFix.parseRps(v10_1, v13.numStRps, v13.numStRps, ((mod.goggleview.util.HevcFix$Rps[]) java.util.Arrays.copyOf(v13.rps, (v13.numStRps + 1)))).numUsed() + 0);
                                }
                                if (v13.ltPresent) {
                                    int v4_0;
                                    if (v13.numLtSps <= 0) {
                                        v4_0 = 0;
                                    } else {
                                        v4_0 = v10_1.ue();
                                    }
                                    boolean v5_0 = v10_1.ue();
                                    int v3_1 = 0;
                                    while (v3_1 < (v4_0 + v5_0)) {
                                        if (v3_1 >= v4_0) {
                                            v10_1.skip(v13.log2MaxPocLsb);
                                            if (v10_1.u1() == 1) {
                                                v1_3++;
                                            }
                                        } else {
                                            boolean v2_29 = 0;
                                            if (v13.numLtSps > 1) {
                                                v2_29 = v10_1.u(mod.goggleview.util.HevcFix.ceilLog2(v13.numLtSps));
                                            }
                                            if (v13.ltUsedSps[v2_29]) {
                                                v1_3++;
                                            }
                                        }
                                        if (v10_1.u1() == 1) {
                                            v10_1.ue();
                                        }
                                        v3_1++;
                                    }
                                }
                                int v6_0;
                                int v7_0 = v1_3;
                                if (!v13.temporalMvp) {
                                    v6_0 = 0;
                                } else {
                                    int v1_6;
                                    if (v10_1.u1() != 1) {
                                        v1_6 = 0;
                                    } else {
                                        v1_6 = 1;
                                    }
                                    v6_0 = v1_6;
                                }
                                int v4_1;
                                boolean v5_1;
                                boolean v2_7 = 0;
                                if (!v13.sao) {
                                    v4_1 = 0;
                                    v5_1 = v2_7;
                                } else {
                                    if (v10_1.u1() != 1) {
                                        v2_7 = 0;
                                    } else {
                                        v2_7 = 1;
                                    }
                                    if (v13.chromaArrayType == 0) {
                                    } else {
                                        int v1_9;
                                        if (v10_1.u1() != 1) {
                                            v1_9 = 0;
                                        } else {
                                            v1_9 = 1;
                                        }
                                        v4_1 = v1_9;
                                        v5_1 = v2_7;
                                    }
                                }
                                if (v14 != 2) {
                                    boolean v2_12;
                                    int v3_6 = v12.defL0;
                                    int v1_11 = v12.defL1;
                                    if (v10_1.u1() != 1) {
                                        v2_12 = v1_11;
                                    } else {
                                        v3_6 = (v10_1.ue() + 1);
                                        if (v14 != 0) {
                                        } else {
                                            v2_12 = (v10_1.ue() + 1);
                                        }
                                    }
                                    if ((v12.listsMod) && (v7_0 > 1)) {
                                        int v7_1 = mod.goggleview.util.HevcFix.ceilLog2(v7_0);
                                        if (v10_1.u1() == 1) {
                                            int v1_17 = 0;
                                            while (v1_17 < v3_6) {
                                                v10_1.skip(v7_1);
                                                v1_17++;
                                            }
                                        }
                                        if ((v14 == 0) && (v10_1.u1() == 1)) {
                                            int v1_19 = 0;
                                            while (v1_19 < v2_12) {
                                                v10_1.skip(v7_1);
                                                v1_19++;
                                            }
                                        }
                                    }
                                    if (v14 == 0) {
                                        v10_1.u1();
                                    }
                                    if (v12.cabacInitPresent) {
                                        v10_1.u1();
                                    }
                                    if (v6_0 != 0) {
                                        int v1_21 = 1;
                                        if (v14 == 0) {
                                            if (v10_1.u1() != 1) {
                                                v1_21 = 0;
                                            } else {
                                                v1_21 = 1;
                                            }
                                        }
                                        if (((v1_21 != 0) && (v3_6 > 1)) || ((v1_21 == 0) && (v2_12 > 1))) {
                                            v10_1.ue();
                                        }
                                    }
                                    if (((v12.weightedPred) && (v14 == 1)) || ((v12.weightedBipred) && (v14 == 0))) {
                                        mod.goggleview.util.HevcFix.predWeight(v10_1, v13, v14, v3_6, v2_12);
                                    }
                                    v10_1.ue();
                                }
                                v10_1.se();
                                if (v12.chromaQpOffsetsPresent) {
                                    v10_1.se();
                                    v10_1.se();
                                }
                                if (v12.chromaQpOffsetListEnabled) {
                                    v10_1.u1();
                                }
                                boolean v2_15;
                                if (!v12.deblockOverride) {
                                    v2_15 = 0;
                                } else {
                                    int v1_33;
                                    if (v10_1.u1() != 1) {
                                        v1_33 = 0;
                                    } else {
                                        v1_33 = 1;
                                    }
                                    v2_15 = v1_33;
                                }
                                int v1_34 = v12.deblockDisabled;
                                if (v2_15) {
                                    if (v10_1.u1() != 1) {
                                        v1_34 = 0;
                                    } else {
                                        v1_34 = 1;
                                    }
                                    if (v1_34 == 0) {
                                        v10_1.se();
                                        v10_1.se();
                                    }
                                }
                                if ((v12.lfAcrossSlices) && ((v5_1) || ((v4_1 != 0) || (v1_34 == 0)))) {
                                    v10_1.u1();
                                }
                            } else {
                                v1_54 = 0;
                            }
                        }
                        if ((v12.tiles) || (v12.wpp)) {
                            boolean v2_20 = v10_1.ue();
                            if (v2_20) {
                                int v1_38 = v10_1.ue();
                                int v1_39 = 0;
                                while (v1_39 < v2_20) {
                                    v10_1.skip((v1_38 + 1));
                                    v1_39++;
                                }
                            }
                        }
                        if (v12.sliceHdrExt) {
                            v10_1.skip((v10_1.ue() * 8));
                        }
                        boolean v2_23 = v10_1.pos;
                        if (v10_1.u1() != 1) {
                            v1_54 = 0;
                        }
                        while ((v10_1.pos & 7) != 0) {
                            if (v10_1.u1() != 0) {
                                v1_54 = 0;
                            }
                        }
                        int v3_9 = (v10_1.pos >> 3);
                        if (v3_9 < v9) {
                            int v4_3 = new mod.goggleview.util.HevcFix$BW(0);
                            v4_3.put(v11);
                            v4_3.put(0);
                            int v1_49 = 1;
                            while (v1_49 < v2_23) {
                                v4_3.put(((v8[(v1_49 >> 3)] >> (7 - (v1_49 & 7))) & 1));
                                v1_49++;
                            }
                            v4_3.put(1);
                            v4_3.align();
                            v4_3.bytes(v8, v3_9, (v9 - v3_9));
                            v1_54 = mod.goggleview.util.HevcFix.escape(v4_3.b, (v4_3.pos >> 3), ((p17[4] & 1) | 42), p17[5]);
                        } else {
                            v1_54 = 0;
                        }
                    } else {
                        v1_54 = 0;
                    }
                } else {
                    v1_54 = 0;
                }
            } else {
                v1_54 = 0;
            }
        } catch (int v1) {
            v1_54 = 0;
        }
        return v1_54;
    }
}
