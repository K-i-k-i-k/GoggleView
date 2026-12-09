package fi.iki.elonen;
public class NanoWSD$WebSocketFrame {
    public static final java.nio.charset.Charset TEXT_CHARSET;
    private transient int _payloadLength;
    private transient String _payloadString;
    private boolean fin;
    private byte[] maskingKey;
    private fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode opCode;
    private byte[] payload;

    static NanoWSD$WebSocketFrame()
    {
        fi.iki.elonen.NanoWSD$WebSocketFrame.TEXT_CHARSET = java.nio.charset.Charset.forName("UTF-8");
        return;
    }

    public NanoWSD$WebSocketFrame(fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode p7, java.util.List p8)
    {
        this.setOpCode(p7);
        this.setFin(1);
        byte[] v7_8 = p8.iterator();
        int v2_5 = 0;
        while (v7_8.hasNext()) {
            v2_5 += ((long) ((fi.iki.elonen.NanoWSD$WebSocketFrame) v7_8.next()).getBinaryPayload().length);
        }
        if ((v2_5 < 0) || (v2_5 > 2147483647)) {
            throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.MessageTooBig, "Max frame length has been exceeded.");
        } else {
            byte[] v7_6 = ((int) v2_5);
            this._payloadLength = v7_6;
            byte[] v7_7 = new byte[v7_6];
            java.util.Iterator v8_2 = p8.iterator();
            int v1 = 0;
            while (v8_2.hasNext()) {
                int v2_2 = ((fi.iki.elonen.NanoWSD$WebSocketFrame) v8_2.next());
                System.arraycopy(v2_2.getBinaryPayload(), 0, v7_7, v1, v2_2.getBinaryPayload().length);
                v1 += v2_2.getBinaryPayload().length;
            }
            this.setBinaryPayload(v7_7);
            return;
        }
    }

    private NanoWSD$WebSocketFrame(fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode p1, boolean p2)
    {
        this.setOpCode(p1);
        this.setFin(p2);
        return;
    }

    public NanoWSD$WebSocketFrame(fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode p2, boolean p3, String p4)
    {
        this(p2, p3, p4, 0);
        return;
    }

    public NanoWSD$WebSocketFrame(fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode p1, boolean p2, String p3, byte[] p4)
    {
        this(p1, p2);
        this.setMaskingKey(p4);
        this.setTextPayload(p3);
        return;
    }

    public NanoWSD$WebSocketFrame(fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode p2, boolean p3, byte[] p4)
    {
        this(p2, p3, p4, 0);
        return;
    }

    public NanoWSD$WebSocketFrame(fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode p1, boolean p2, byte[] p3, byte[] p4)
    {
        this(p1, p2);
        this.setMaskingKey(p4);
        this.setBinaryPayload(p3);
        return;
    }

    public NanoWSD$WebSocketFrame(fi.iki.elonen.NanoWSD$WebSocketFrame p2)
    {
        this.setOpCode(p2.getOpCode());
        this.setFin(p2.isFin());
        this.setBinaryPayload(p2.getBinaryPayload());
        this.setMaskingKey(p2.getMaskingKey());
        return;
    }

    public static String binary2Text(byte[] p2)
    {
        return new String(p2, fi.iki.elonen.NanoWSD$WebSocketFrame.TEXT_CHARSET);
    }

    public static String binary2Text(byte[] p2, int p3, int p4)
    {
        return new String(p2, p3, p4, fi.iki.elonen.NanoWSD$WebSocketFrame.TEXT_CHARSET);
    }

    private static int checkedRead(int p0)
    {
        if (p0 < null) {
            throw new java.io.EOFException();
        } else {
            return p0;
        }
    }

    private String payloadToString()
    {
        if (this.payload != null) {
            String v0_2 = new StringBuilder("[");
            v0_2.append(this.payload.length).append("b] ");
            int v4 = 0;
            if (this.getOpCode() != fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Text) {
                v0_2.append("0x");
                while (v4 < Math.min(this.payload.length, 50)) {
                    v0_2.append(Integer.toHexString((this.payload[v4] & 255)));
                    v4++;
                }
                if (this.payload.length > 50) {
                    v0_2.append("...");
                }
            } else {
                int v1_12 = this.getTextPayload();
                if (v1_12.length() <= 100) {
                    v0_2.append(v1_12);
                } else {
                    v0_2.append(v1_12.substring(0, 100)).append("...");
                }
            }
            return v0_2.toString();
        } else {
            return "null";
        }
    }

    public static fi.iki.elonen.NanoWSD$WebSocketFrame read(java.io.InputStream p4)
    {
        int v1_10;
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode v0_8 = ((byte) fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p4.read()));
        if ((v0_8 & 128) == 0) {
            v1_10 = 0;
        } else {
            v1_10 = 1;
        }
        String v2_4 = (v0_8 & 15);
        String v3_1 = fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.find(((byte) v2_4));
        fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode v0_1 = (v0_8 & 112);
        if (v0_1 != null) {
            throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.ProtocolError, new StringBuilder("The reserved bits (").append(Integer.toBinaryString(v0_1)).append(") must be 0.").toString());
        } else {
            if (v3_1 == null) {
                throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.ProtocolError, new StringBuilder("Received frame with reserved/unknown opcode ").append(v2_4).append(".").toString());
            } else {
                if ((v3_1.isControlFrame()) && (v1_10 == 0)) {
                    throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.ProtocolError, "Fragmented control frame.");
                } else {
                    fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode v0_14 = new fi.iki.elonen.NanoWSD$WebSocketFrame(v3_1, v1_10).readPayloadInfo(p4).readPayload(p4);
                    if (v0_14.getOpCode() != fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Close) {
                        return v0_14;
                    } else {
                        return new fi.iki.elonen.NanoWSD$WebSocketFrame$CloseFrame(v0_14, 0);
                    }
                }
            }
        }
    }

    private void readPayload(java.io.InputStream p5)
    {
        int v0_1 = new byte[this._payloadLength];
        this.payload = v0_1;
        int v0_3 = 0;
        byte v1_4 = 0;
        while(true) {
            byte v2_5 = this._payloadLength;
            if (v1_4 >= v2_5) {
                break;
            }
            v1_4 += fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p5.read(this.payload, v1_4, (v2_5 - v1_4)));
        }
        if (this.isMasked()) {
            while(true) {
                String v5_1 = this.payload;
                if (v0_3 >= v5_1.length) {
                    break;
                }
                v5_1[v0_3] = ((byte) (v5_1[v0_3] ^ this.maskingKey[(v0_3 % 4)]));
                v0_3++;
            }
        }
        if (this.getOpCode() == fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Text) {
            this._payloadString = fi.iki.elonen.NanoWSD$WebSocketFrame.binary2Text(this.getBinaryPayload());
        }
        return;
    }

    private void readPayloadInfo(java.io.InputStream p9)
    {
        int v1_0;
        int v0_30 = ((byte) fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p9.read()));
        int v3 = 0;
        if ((v0_30 & 128) == 0) {
            v1_0 = 0;
        } else {
            v1_0 = 1;
        }
        int v0_12 = ((byte) (v0_30 & 127));
        this._payloadLength = v0_12;
        if (v0_12 != 126) {
            if (v0_12 == 127) {
                fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode v4_14 = ((((((((((long) fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p9.read())) << 56) | (((long) fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p9.read())) << 48)) | (((long) fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p9.read())) << 40)) | (((long) fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p9.read())) << 32)) | ((long) (fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p9.read()) << 24))) | ((long) (fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p9.read()) << 16))) | ((long) (fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p9.read()) << 8))) | ((long) fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p9.read())));
                if (v4_14 < 65536) {
                    throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.ProtocolError, "Invalid data frame 4byte length. (not using minimal length encoding)");
                } else {
                    if ((v4_14 < 0) || (v4_14 > 2147483647)) {
                        throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.MessageTooBig, "Max frame length has been exceeded.");
                    } else {
                        this._payloadLength = ((int) v4_14);
                    }
                }
            }
        } else {
            int v0_4 = (((fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p9.read()) << 8) | fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p9.read())) & 65535);
            this._payloadLength = v0_4;
            if (v0_4 < 126) {
                throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.ProtocolError, "Invalid data frame 2byte length. (not using minimal length encoding)");
            }
        }
        if (this.opCode.isControlFrame()) {
            if (this._payloadLength > 125) {
                throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.ProtocolError, "Control frame with payload length > 125 bytes.");
            } else {
                if ((this.opCode == fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode.Close) && (this._payloadLength == 1)) {
                    throw new fi.iki.elonen.NanoWSD$WebSocketException(fi.iki.elonen.NanoWSD$WebSocketFrame$CloseCode.ProtocolError, "Received close frame with payload len 1.");
                }
            }
        }
        if (v1_0 != 0) {
            int v0_16 = new byte[4];
            this.maskingKey = v0_16;
            while(true) {
                int v0_17 = this.maskingKey;
                if (v3 >= v0_17.length) {
                    break;
                }
                v3 += fi.iki.elonen.NanoWSD$WebSocketFrame.checkedRead(p9.read(v0_17, v3, (v0_17.length - v3)));
            }
        }
        return;
    }

    public static byte[] text2Binary(String p1)
    {
        return p1.getBytes(fi.iki.elonen.NanoWSD$WebSocketFrame.TEXT_CHARSET);
    }

    public byte[] getBinaryPayload()
    {
        return this.payload;
    }

    public byte[] getMaskingKey()
    {
        return this.maskingKey;
    }

    public fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode getOpCode()
    {
        return this.opCode;
    }

    public String getTextPayload()
    {
        if (this._payloadString == null) {
            try {
                this._payloadString = fi.iki.elonen.NanoWSD$WebSocketFrame.binary2Text(this.getBinaryPayload());
            } catch (java.nio.charset.CharacterCodingException v0_4) {
                throw new RuntimeException("Undetected CharacterCodingException", v0_4);
            }
        }
        return this._payloadString;
    }

    public boolean isFin()
    {
        return this.fin;
    }

    public boolean isMasked()
    {
        int v0_0 = this.maskingKey;
        if ((v0_0 == 0) || (v0_0.length != 4)) {
            return 0;
        } else {
            return 1;
        }
    }

    public void setBinaryPayload(byte[] p1)
    {
        this.payload = p1;
        this._payloadLength = p1.length;
        this._payloadString = 0;
        return;
    }

    public void setFin(boolean p1)
    {
        this.fin = p1;
        return;
    }

    public void setMaskingKey(byte[] p4)
    {
        if ((p4 != null) && (p4.length != 4)) {
            throw new IllegalArgumentException(new StringBuilder("MaskingKey ").append(java.util.Arrays.toString(p4)).append(" hasn\'t length 4").toString());
        } else {
            this.maskingKey = p4;
            return;
        }
    }

    public void setOpCode(fi.iki.elonen.NanoWSD$WebSocketFrame$OpCode p1)
    {
        this.opCode = p1;
        return;
    }

    public void setTextPayload(String p2)
    {
        this.payload = fi.iki.elonen.NanoWSD$WebSocketFrame.text2Binary(p2);
        this._payloadLength = p2.length();
        this._payloadString = p2;
        return;
    }

    public void setUnmasked()
    {
        this.setMaskingKey(0);
        return;
    }

    public String toString()
    {
        String v3_1;
        String v0_1 = new StringBuilder("WS[");
        v0_1.append(this.getOpCode());
        String v2_2 = v0_1.append(", ");
        if (!this.isFin()) {
            v3_1 = "inter";
        } else {
            v3_1 = "fin";
        }
        String v3_3;
        v2_2.append(v3_1);
        String v2_0 = v0_1.append(", ");
        if (!this.isMasked()) {
            v3_3 = "unmasked";
        } else {
            v3_3 = "masked";
        }
        v2_0.append(v3_3);
        v0_1.append(", ").append(this.payloadToString());
        v0_1.append(93);
        return v0_1.toString();
    }

    public void write(java.io.OutputStream p5)
    {
        int v0_13;
        int v2 = 0;
        if (!this.fin) {
            v0_13 = 0;
        } else {
            v0_13 = ((byte) 128);
        }
        p5.write(((byte) (v0_13 | (this.opCode.getValue() & 15))));
        int v0_4 = this.getBinaryPayload().length;
        this._payloadLength = v0_4;
        if (v0_4 > 125) {
            if (v0_4 > 65535) {
                int v0_6;
                if (!this.isMasked()) {
                    v0_6 = 127;
                } else {
                    v0_6 = 255;
                }
                p5.write(v0_6);
                p5.write(0);
                p5.write(0);
                p5.write(0);
                p5.write(0);
                p5.write((this._payloadLength >> 24));
                p5.write((this._payloadLength >> 16));
                p5.write((this._payloadLength >> 8));
                p5.write(this._payloadLength);
            } else {
                int v0_16;
                if (!this.isMasked()) {
                    v0_16 = 126;
                } else {
                    v0_16 = 254;
                }
                p5.write(v0_16);
                p5.write((this._payloadLength >> 8));
                p5.write(this._payloadLength);
            }
        } else {
            int v0_22;
            if (!this.isMasked()) {
                v0_22 = ((byte) this._payloadLength);
            } else {
                v0_22 = (((byte) this._payloadLength) | 128);
            }
            p5.write(v0_22);
        }
        if (!this.isMasked()) {
            p5.write(this.getBinaryPayload());
        } else {
            p5.write(this.maskingKey);
            while (v2 < this._payloadLength) {
                p5.write((this.getBinaryPayload()[v2] ^ this.maskingKey[(v2 % 4)]));
                v2++;
            }
        }
        p5.flush();
        return;
    }
}
