package mod.goggleview;
final class RtmpIn$Conn extends java.lang.Thread {
    final java.util.HashMap chunks;
    volatile boolean closed;
    boolean gotKey;
    java.io.InputStream in;
    int inChunk;
    long lastAck;
    int nalLen;
    java.io.OutputStream out;
    long peerWindow;
    byte[] pps;
    boolean publishing;
    long rx;
    final java.net.Socket sock;
    byte[] sps;
    boolean warned;

    RtmpIn$Conn(java.net.Socket p2)
    {
        super("gv-rtmp-conn");
        super.inChunk = 128;
        super.chunks = new java.util.HashMap();
        super.nalLen = 4;
        super.sock = p2;
        super.setDaemon(1);
        return;
    }

    byte[] annexB(byte[] p5, int p6, int p7)
    {
        byte[] v0_1 = new byte[(p7 + 4)];
        System.arraycopy(mod.goggleview.RtmpIn.access$1200(), 0, v0_1, 0, 4);
        System.arraycopy(p5, p6, v0_1, 4, p7);
        return v0_1;
    }

    void avcc(byte[] p9, int p10)
    {
        byte[] v1_0 = 0;
        int v2_0 = 0;
        try {
            this.nalLen = ((p9[(p10 + 4)] & 3) + 1);
            int v5_4 = (p9[(p10 + 5)] & 31);
            int v4_0 = (p10 + 6);
            int v3_0 = 0;
            byte[] v0_0 = 0;
        } catch (byte[] v0_7) {
            android.util.Log.w("GvRtmp", new StringBuilder().append("bad avcC: ").append(v0_7).toString());
            return;
        }
        while (v3_0 < v5_4) {
            int v6_6 = (((p9[v4_0] & 255) << 8) | (p9[(v4_0 + 1)] & 255));
            int v4_3 = (v4_0 + 2);
            if (v0_0 == null) {
                v0_0 = this.annexB(p9, v4_3, v6_6);
            }
            v4_0 = (v4_3 + v6_6);
            v3_0++;
        }
        int v3_1 = (v4_0 + 1);
        int v4_2 = (p9[v4_0] & 255);
        while (v2_0 < v4_2) {
            int v5_3 = (((p9[v3_1] & 255) << 8) | (p9[(v3_1 + 1)] & 255));
            int v3_2 = (v3_1 + 2);
            if (v1_0 == null) {
                v1_0 = this.annexB(p9, v3_2, v5_3);
            }
            v3_1 = (v3_2 + v5_3);
            v2_0++;
        }
        if ((v0_0 == null) || (v1_0 == null)) {
            return;
        } else {
            this.sps = v0_0;
            this.pps = v1_0;
            mod.goggleview.RtmpIn.access$1100(this.sps);
            mod.goggleview.RtmpIn.access$1100(this.pps);
            return;
        }
    }

    void cam(byte[] p5)
    {
        try {
            boolean v0_3 = new mod.goggleview.RtmpIn$Amf(p5, 0);
            Object v1_1 = v0_3.read();
            String v2_0 = v0_3.read();
        } catch (boolean v0) {
            return;
        }
        if ((v2_0 instanceof String)) {
            String v2_1 = ((String) v2_0);
            if (!"onGvCam".equals(v1_1)) {
                if ("onGvGps".equals(v1_1)) {
                    mod.goggleview.DumlProbe.remote(v2_1);
                }
            } else {
                mod.goggleview.RtmpIn.gvCam(v2_1);
            }
        }
        return;
    }

    void close()
    {
        boolean v1 = this.closed;
        this.closed = 1;
        if (!v1) {
            mod.goggleview.RtmpIn.ended();
        }
        try {
            this.sock.close();
        } catch (java.io.IOException v0) {
        }
        return;
    }

    void command(byte[] p11, int p12)
    {
        int v0_19 = new mod.goggleview.RtmpIn$Amf(p11, p12);
        String v4_3 = new java.util.ArrayList();
        try {
            while (v0_19.more()) {
                v4_3.add(v0_19.read());
            }
        } catch (int v0) {
        }
        if ((v4_3.size() >= 2) && ((v4_3.get(0) instanceof String))) {
            long v2_14;
            int v0_14 = ((String) v4_3.get(0));
            if (!(v4_3.get(1) instanceof Double)) {
                v2_14 = 0;
            } else {
                v2_14 = ((Double) v4_3.get(1)).doubleValue();
            }
            if (!"connect".equals(v0_14)) {
                if (!"createStream".equals(v0_14)) {
                    if (!"publish".equals(v0_14)) {
                        if ((!"FCUnpublish".equals(v0_14)) && ((!"deleteStream".equals(v0_14)) && (!"closeStream".equals(v0_14)))) {
                            if (v2_14 > 0) {
                                this.send(3, 20, 0, new mod.goggleview.RtmpIn$AmfOut(0).str("_result").num(v2_14).nul().nul().bytes());
                            }
                        } else {
                            this.publishing = 0;
                        }
                    } else {
                        if ((v4_3.size() <= 3) || (!(v4_3.get(3) instanceof String))) {
                            int v0_24 = "";
                        } else {
                            v0_24 = ((String) v4_3.get(3));
                        }
                        this.startPublish(v0_24);
                    }
                } else {
                    this.send(3, 20, 0, new mod.goggleview.RtmpIn$AmfOut(0).str("_result").num(v2_14).nul().num(4607182418800017408).bytes());
                }
            } else {
                int v0_0 = new byte[4];
                mod.goggleview.RtmpIn.access$700(v0_0, 0, mod.goggleview.RtmpTune.winBytes());
                this.send(2, 5, 0, v0_0);
                int v0_2 = new byte[5];
                mod.goggleview.RtmpIn.access$700(v0_2, 0, mod.goggleview.RtmpTune.winBytes());
                v0_2[4] = 2;
                this.send(2, 6, 0, v0_2);
                this.userControl(0, 0);
                int v0_6 = new mod.goggleview.RtmpIn$AmfOut(0).str("_result").num(v2_14);
                byte[] v1_9 = new Object[4];
                v1_9[0] = "fmsVer";
                v1_9[1] = "FMS/3,0,1,123";
                v1_9[2] = "capabilities";
                v1_9[3] = Integer.valueOf(31);
                int v0_8 = v0_6.obj(v1_9);
                byte[] v1_11 = new Object[8];
                v1_11[0] = "level";
                v1_11[1] = "status";
                v1_11[2] = "code";
                v1_11[3] = "NetConnection.Connect.Success";
                v1_11[4] = "description";
                v1_11[5] = "Connection succeeded.";
                v1_11[6] = "objectEncoding";
                v1_11[7] = Integer.valueOf(0);
                this.send(3, 20, 0, v0_8.obj(v1_11).bytes());
            }
        }
        return;
    }

    void dispatch(int p7, int p8, byte[] p9)
    {
        switch (p7) {
            case 1:
                if (p9.length < 4) {
                } else {
                    this.inChunk = ((((((p9[0] & 255) << 24) | ((p9[1] & 255) << 16)) | ((p9[2] & 255) << 8)) | (p9[3] & 255)) & 2147483647);
                    if (this.inChunk >= 1) {
                    } else {
                        this.inChunk = 128;
                    }
                }
                break;
            case 5:
                if (p9.length < 4) {
                } else {
                    this.peerWindow = (((long) (((((p9[0] & 255) << 24) | ((p9[1] & 255) << 16)) | ((p9[2] & 255) << 8)) | (p9[3] & 255))) & 4294967295);
                }
                break;
            case 9:
                this.video(p9);
                break;
            case 17:
                if (p9.length <= 1) {
                } else {
                    this.command(p9, 1);
                }
                break;
            case 18:
                this.cam(p9);
                break;
            case 20:
                this.command(p9, 0);
                break;
        }
        return;
    }

    void handshake()
    {
        Throwable v0_5 = this.rd();
        if (v0_5 == 3) {
            Throwable v0_6 = new byte[1536];
            this.rdFully(v0_6, 0, 1536);
            java.io.OutputStream v1_4 = new byte[1536];
            java.io.OutputStream v2_0 = new byte[1528];
            new java.security.SecureRandom().nextBytes(v2_0);
            System.arraycopy(v2_0, 0, v1_4, 8, 1528);
            this.out.write(3);
            this.out.write(v1_4);
            this.out.write(v0_6);
            this.out.flush();
            Throwable v0_1 = new byte[1536];
            this.rdFully(v0_1, 0, 1536);
            return;
        } else {
            throw new java.io.IOException(new StringBuilder().append("bad C0 ").append(v0_5).toString());
        }
    }

    void nalus(byte[] p12, int p13, boolean p14)
    {
        int v1 = 0;
        int[] v6 = new int[64];
        int[] v7 = new int[64];
        int v0_0 = 0;
        int v2 = 0;
        while (((this.nalLen + p13) <= p12.length) && (v2 < 64)) {
            int v3_0 = 0;
            int v4_0 = 0;
            while (v3_0 < this.nalLen) {
                v4_0 = ((v4_0 << 8) | (p12[(p13 + v3_0)] & 255));
                v3_0++;
            }
            int v3_2 = (this.nalLen + p13);
            if ((v4_0 <= 0) || ((v3_2 + v4_0) > p12.length)) {
                break;
            }
            int v8_3 = (p12[v3_2] & 31);
            if (v8_3 == 7) {
                v0_0 = 1;
            }
            if ((v8_3 != 9) && (v8_3 != 12)) {
                v6[v2] = v3_2;
                v7[v2] = v4_0;
                v2++;
            }
            p13 = (v3_2 + v4_0);
        }
        if (p14) {
            if ((v0_0 == 0) && ((this.sps != null) && (this.pps != null))) {
                mod.goggleview.RtmpIn.access$1100(this.sps);
                mod.goggleview.RtmpIn.access$1100(this.pps);
            }
            this.gotKey = 1;
        }
        if (this.gotKey) {
            while (v1 < v2) {
                mod.goggleview.RtmpIn.access$1100(this.annexB(p12, v6[v1], v7[v1]));
                v1++;
            }
        }
        return;
    }

    int rd()
    {
        java.io.EOFException v0_2 = this.in.read();
        if (v0_2 >= null) {
            this.rx = (this.rx + 1);
            return v0_2;
        } else {
            throw new java.io.EOFException();
        }
    }

    int rd24()
    {
        return (((this.rd() << 16) | (this.rd() << 8)) | this.rd());
    }

    int rd32()
    {
        return ((((this.rd() << 24) | (this.rd() << 16)) | (this.rd() << 8)) | this.rd());
    }

    void rdFully(byte[] p5, int p6, int p7)
    {
        while (p7 > 0) {
            long v0_4 = this.in.read(p5, p6, p7);
            if (v0_4 >= 0) {
                p6 += v0_4;
                p7 -= v0_4;
                this.rx = (((long) v0_4) + this.rx);
            } else {
                throw new java.io.EOFException();
            }
        }
        return;
    }

    void readLoop()
    {
        while (!this.closed) {
            int v1_1;
            byte[] v0_39 = this.rd();
            long v4_0 = (v0_39 >> 6);
            byte[] v0_5 = (v0_39 & 63);
            if (v0_5 != null) {
                if (v0_5 != 1) {
                    v1_1 = v0_5;
                } else {
                    v1_1 = ((this.rd() + (this.rd() << 8)) + 64);
                }
            } else {
                v1_1 = (this.rd() + 64);
            }
            int v1_9;
            byte[] v0_27 = ((mod.goggleview.RtmpIn$Chunk) this.chunks.get(Integer.valueOf(v1_1)));
            if (v0_27 != null) {
                v1_9 = v0_27;
            } else {
                byte[] v0_29 = new mod.goggleview.RtmpIn$Chunk(0);
                this.chunks.put(Integer.valueOf(v1_1), v0_29);
                v1_9 = v0_29;
            }
            if (v4_0 != 0) {
                if (v4_0 != 1) {
                    if (v4_0 != 2) {
                        if (v1_9.ext) {
                            this.rd32();
                        }
                    } else {
                        byte[] v0_33;
                        if (this.rd24() != 16777215) {
                            v0_33 = 0;
                        } else {
                            v0_33 = 1;
                        }
                        v1_9.ext = v0_33;
                        if (v1_9.ext) {
                            this.rd32();
                        }
                        v1_9.got = 0;
                        v1_9.buf = 0;
                    }
                } else {
                    byte[] v0_36;
                    byte[] v0_35 = this.rd24();
                    v1_9.len = this.rd24();
                    v1_9.type = this.rd();
                    if (v0_35 != 16777215) {
                        v0_36 = 0;
                    } else {
                        v0_36 = 1;
                    }
                    v1_9.ext = v0_36;
                    if (v1_9.ext) {
                        this.rd32();
                    }
                    v1_9.got = 0;
                    v1_9.buf = 0;
                }
            } else {
                byte[] v0_40;
                byte[] v0_38 = this.rd24();
                v1_9.len = this.rd24();
                v1_9.type = this.rd();
                v1_9.sid = Integer.reverseBytes(this.rd32());
                if (v0_38 != 16777215) {
                    v0_40 = 0;
                } else {
                    v0_40 = 1;
                }
                v1_9.ext = v0_40;
                if (v1_9.ext) {
                    this.rd32();
                }
                v1_9.got = 0;
                v1_9.buf = 0;
            }
            if ((v1_9.len >= 0) && (v1_9.len <= 16777216)) {
                if (v1_9.buf == null) {
                    byte[] v0_3 = new byte[v1_9.len];
                    v1_9.buf = v0_3;
                    v1_9.got = 0;
                }
                byte[] v0_6 = Math.min(this.inChunk, (v1_9.len - v1_9.got));
                if (v0_6 > null) {
                    this.rdFully(v1_9.buf, v1_9.got, v0_6);
                    v1_9.got = (v0_6 + v1_9.got);
                }
                if (v1_9.got >= v1_9.len) {
                    byte[] v0_9 = v1_9.buf;
                    v1_9.buf = 0;
                    v1_9.got = 0;
                    this.dispatch(v1_9.type, v1_9.sid, v0_9);
                }
                if ((this.peerWindow > 0) && ((this.rx - this.lastAck) >= this.peerWindow)) {
                    this.lastAck = this.rx;
                    byte[] v0_17 = new byte[4];
                    mod.goggleview.RtmpIn.access$700(v0_17, 0, ((int) this.rx));
                    this.send(2, 3, 0, v0_17);
                }
            } else {
                throw new java.io.IOException(new StringBuilder().append("bad message length ").append(v1_9.len).toString());
            }
        }
        return;
    }

    public void run()
    {
        try {
            mod.goggleview.RtmpTune.prio();
            this.sock.setTcpNoDelay(1);
            this.sock.setSoTimeout(mod.goggleview.RtmpTune.tmoMs());
            this.in = new java.io.BufferedInputStream(this.sock.getInputStream(), mod.goggleview.RtmpTune.rcvBuf());
            this.out = this.sock.getOutputStream();
            this.handshake();
            this.readLoop();
            this.close();
            mod.goggleview.RtmpIn.access$400();
        } catch (int v0) {
            android.util.Log.i("GvRtmp", "timeout");
            this.close();
            mod.goggleview.RtmpIn.access$400();
            try {
                if (mod.goggleview.RtmpIn.access$500() == this) {
                    mod.goggleview.RtmpIn.access$502(0);
                }
            } catch (int v0_16) {
                throw v0_16;
            }
            return;
        } catch (int v0_4) {
            if (!this.closed) {
                android.util.Log.i("GvRtmp", new StringBuilder().append("closed: ").append(v0_4).toString());
            }
            this.close();
            mod.goggleview.RtmpIn.access$400();
            try {
                if (mod.goggleview.RtmpIn.access$500() == this) {
                    mod.goggleview.RtmpIn.access$502(0);
                }
            } catch (int v0_10) {
                throw v0_10;
            }
            return;
        } catch (int v0_12) {
            this.close();
            mod.goggleview.RtmpIn.access$400();
            if (mod.goggleview.RtmpIn.access$500() == this) {
                mod.goggleview.RtmpIn.access$502(0);
            }
            throw v0_12;
        } catch (int v0_20) {
            throw v0_20;
        }
        if (mod.goggleview.RtmpIn.access$500() == this) {
            mod.goggleview.RtmpIn.access$502(0);
        }
        return;
    }

    void send(int p7, int p8, int p9, byte[] p10)
    {
        java.io.OutputStream v0_0 = 0;
        try {
            int v2 = p10.length;
            java.io.OutputStream v3_2 = new byte[12];
            v3_2[0] = ((byte) p7);
            v3_2[4] = ((byte) (v2 >> 16));
            v3_2[5] = ((byte) (v2 >> 8));
            v3_2[6] = ((byte) v2);
            v3_2[7] = ((byte) p8);
            v3_2[8] = ((byte) p9);
            v3_2[9] = ((byte) (p9 >> 8));
            v3_2[10] = ((byte) (p9 >> 16));
            v3_2[11] = ((byte) (p9 >> 24));
            this.out.write(v3_2);
        } catch (java.io.OutputStream v0_2) {
            throw v0_2;
        }
        while(true) {
            java.io.OutputStream v3_3 = Math.min(128, (v2 - v0_0));
            this.out.write(p10, v0_0, v3_3);
            v0_0 += v3_3;
            if (v0_0 >= v2) {
                break;
            }
            this.out.write((p7 | 192));
        }
        this.out.flush();
        return;
    }

    void startPublish(String p8)
    {
        mod.goggleview.RtmpIn.access$400();
        boolean v0_5 = mod.goggleview.RtmpIn.access$500();
        mod.goggleview.RtmpIn.access$502(this);
        if ((!v0_5) || ((v0_5 == this) || ((!v0_5.publishing) || (mod.goggleview.RtmpTune.replOn())))) {
            if ((v0_5) && (v0_5 != this)) {
                v0_5.close();
            }
            this.publishing = 1;
            this.gotKey = 0;
            this.userControl(0, 1);
            boolean v0_4 = new mod.goggleview.RtmpIn$AmfOut(0).str("onStatus").num(0).nul();
            String v1_5 = new Object[6];
            v1_5[0] = "level";
            v1_5[1] = "status";
            v1_5[2] = "code";
            v1_5[3] = "NetStream.Publish.Start";
            v1_5[4] = "description";
            v1_5[5] = new StringBuilder().append("Publishing ").append(p8).append(".").toString();
            this.send(5, 20, 1, v0_4.obj(v1_5).bytes());
            android.util.Log.i("GvRtmp", new StringBuilder().append("publish start: ").append(p8).toString());
            mod.goggleview.RtmpIn.access$900("RTMP stream connected", 0);
            mod.goggleview.RtmpTune.setPeer(this.sock);
            if (mod.goggleview.RtmpTune.openOn()) {
                mod.goggleview.RtmpIn.access$1000();
            }
            return;
        } else {
            mod.goggleview.RtmpIn.access$502(v0_5);
            android.util.Log.i("GvRtmp", "new publisher ignored (Replace current stream is off)");
            this.close();
            return;
        }
    }

    void userControl(int p6, int p7)
    {
        byte[] v0_1 = new byte[6];
        v0_1[0] = ((byte) (p6 >> 8));
        v0_1[1] = ((byte) p6);
        mod.goggleview.RtmpIn.access$700(v0_1, 2, p7);
        this.send(2, 4, 0, v0_1);
        return;
    }

    void video(byte[] p7)
    {
        int v0_0 = 1;
        if ((this.publishing) && (p7.length >= 5)) {
            String v2_7 = (p7[0] & 255);
            if (((v2_7 & 128) == 0) && ((v2_7 & 15) == 7)) {
                String v2_1 = ((v2_7 >> 4) & 15);
                int v3_2 = (p7[1] & 255);
                if (v3_2 != 0) {
                    if (v3_2 == 1) {
                        mod.goggleview.RtmpTune.frame(p7.length);
                        if (v2_1 != 1) {
                            v0_0 = 0;
                        }
                        this.nalus(p7, 5, v0_0);
                    }
                } else {
                    this.avcc(p7, 5);
                }
            } else {
                if (!this.warned) {
                    this.warned = 1;
                    android.util.Log.w("GvRtmp", "unsupported video codec (only H.264/AVC)");
                    mod.goggleview.RtmpIn.access$900("RTMP: only H.264 video is supported", 0);
                }
            }
        }
        return;
    }
}
