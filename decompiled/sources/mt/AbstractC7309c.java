package mt;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;
import lt.AbstractC6850h;
import lt.C6845c;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: mt.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7309c {

    /* JADX INFO: renamed from: a */
    public static final byte[] f30894a = new byte[0];

    /* JADX INFO: renamed from: a */
    public static final void m15630a(AbstractC6850h abstractC6850h, C7308b c7308b) {
        AbstractC6405j.m14278f(abstractC6850h, "<this>");
        int i11 = c7308b.f29799f;
        if (c7308b == abstractC6850h) {
            return;
        }
        int i12 = c7308b.f29796c;
        int i13 = c7308b.f29795b;
        if (i12 <= i13) {
            abstractC6850h.m15042d(c7308b);
            return;
        }
        if (i11 - c7308b.f29798e >= 8) {
            abstractC6850h.f29817d = i13;
            return;
        }
        C7308b c7308bM15624i = c7308b.m15624i();
        if (c7308bM15624i == null) {
            abstractC6850h.m15043e(c7308b);
            return;
        }
        int i14 = c7308b.f29796c - c7308b.f29795b;
        int iMin = Math.min(i14, 8 - (i11 - c7308b.f29798e));
        if (c7308bM15624i.f29797d < iMin) {
            abstractC6850h.m15043e(c7308b);
            return;
        }
        c7308bM15624i.m15024e(c7308bM15624i.f29795b - iMin);
        if (i14 > iMin) {
            c7308b.f29798e = i11;
            abstractC6850h.f29818e = c7308b.f29796c;
            abstractC6850h.m15050x(abstractC6850h.f29819f + ((long) iMin));
        } else {
            abstractC6850h.m15051y(c7308bM15624i);
            abstractC6850h.m15050x(abstractC6850h.f29819f - ((long) ((c7308bM15624i.f29796c - c7308bM15624i.f29795b) - iMin)));
            c7308b.m15622g();
            c7308b.m15626k(abstractC6850h.f29814a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ec A[ADDED_TO_REGION, EDGE_INSN: B:101:0x01ec->B:86:0x01ec BREAK  A[LOOP:2: B:43:0x0115->B:83:0x01e2], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x01e8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x009f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:60:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0154 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x015b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0162 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x016b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0177 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0191 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x010f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final int m15631b(ByteBuffer encodeUTF8, CharSequence text, int i11, int i12, int i13, int i14) {
        short s5;
        int i15;
        int i16;
        int i17;
        int i18;
        int iCharAt;
        int i19;
        int iCharAt2;
        AbstractC6405j.m14278f(encodeUTF8, "$this$encodeUTF8");
        AbstractC6405j.m14278f(text, "text");
        short s6 = 65535;
        int iMin = Math.min(i12, i11 + 65535);
        int i21 = i14;
        if (i21 > 65535) {
            i21 = 65535;
        }
        int i22 = i11;
        int i23 = i13;
        while (i23 < i21 && i22 < iMin) {
            int i24 = i22 + 1;
            char cCharAt = text.charAt(i22);
            int i25 = cCharAt & 65535;
            if ((cCharAt & 65408) != 0) {
                int i26 = i21 - 3;
                while (true) {
                    i15 = 55232;
                    int i27 = 1;
                    s5 = s6;
                    if (i26 - i23 <= 0 || i22 >= iMin) {
                        break;
                    }
                    int i28 = i22 + 1;
                    char cCharAt2 = text.charAt(i22);
                    if (Character.isHighSurrogate(cCharAt2)) {
                        if (i28 == iMin || !Character.isLowSurrogate(text.charAt(i28))) {
                            i22 = i28;
                            i19 = 63;
                        } else {
                            i22 += 2;
                            iCharAt2 = ((cCharAt2 - 55232) << 10) | (text.charAt(i28) - 56320);
                        }
                        if (i19 < 0 && i19 < 128) {
                            encodeUTF8.put(i23, (byte) i19);
                        } else if (128 > i19 && i19 < 2048) {
                            encodeUTF8.put(i23, (byte) (((i19 >> 6) & 31) | 192));
                            encodeUTF8.put(i23 + 1, (byte) ((i19 & 63) | 128));
                            i27 = 2;
                        } else if (2048 > i19 && i19 < 65536) {
                            encodeUTF8.put(i23, (byte) (((i19 >> 12) & 15) | 224));
                            encodeUTF8.put(i23 + 1, (byte) (((i19 >> 6) & 63) | 128));
                            encodeUTF8.put(i23 + 2, (byte) ((i19 & 63) | 128));
                            i27 = 3;
                        } else {
                            if (65536 <= i19 || i19 >= 1114112) {
                                m15632c(i19);
                                throw null;
                            }
                            encodeUTF8.put(i23, (byte) (((i19 >> 18) & 7) | 240));
                            encodeUTF8.put(i23 + 1, (byte) (((i19 >> 12) & 63) | 128));
                            encodeUTF8.put(i23 + 2, (byte) (((i19 >> 6) & 63) | 128));
                            encodeUTF8.put(i23 + 3, (byte) ((i19 & 63) | 128));
                            i27 = 4;
                        }
                        i23 += i27;
                        s6 = s5;
                    } else {
                        i22 = i28;
                        iCharAt2 = cCharAt2;
                    }
                    i19 = iCharAt2;
                    if (i19 < 0) {
                        if (128 > i19) {
                            if (2048 > i19) {
                                if (65536 <= i19) {
                                }
                                m15632c(i19);
                                throw null;
                            }
                            if (65536 <= i19) {
                            }
                            m15632c(i19);
                            throw null;
                        }
                        if (2048 > i19) {
                            if (65536 <= i19) {
                            }
                            m15632c(i19);
                            throw null;
                        }
                        if (65536 <= i19) {
                        }
                        m15632c(i19);
                        throw null;
                    }
                    if (128 > i19) {
                        if (2048 > i19) {
                            if (65536 <= i19) {
                            }
                            m15632c(i19);
                            throw null;
                        }
                        if (65536 <= i19) {
                        }
                        m15632c(i19);
                        throw null;
                    }
                    if (2048 > i19) {
                        if (65536 <= i19) {
                        }
                        m15632c(i19);
                        throw null;
                    }
                    if (65536 <= i19) {
                    }
                    m15632c(i19);
                    throw null;
                    i23 += i27;
                    s6 = s5;
                }
                if (i23 == i26) {
                    while (true) {
                        int i29 = i21 - i23;
                        if (i29 > 0 && i22 < iMin) {
                            int i31 = i22 + 1;
                            char cCharAt3 = text.charAt(i22);
                            if (Character.isHighSurrogate(cCharAt3)) {
                                if (i31 == iMin || !Character.isLowSurrogate(text.charAt(i31))) {
                                    i22 = i31;
                                    i16 = 63;
                                } else {
                                    i22 += 2;
                                    iCharAt = ((cCharAt3 - i15) << 10) | (text.charAt(i31) - 56320);
                                }
                                if (1 <= i16 && i16 < 128) {
                                    i17 = 1;
                                } else if (128 > i16 && i16 < 2048) {
                                    i17 = 2;
                                } else if (2048 > i16 && i16 < 65536) {
                                    i17 = 3;
                                } else {
                                    if (65536 <= i16 || i16 >= 1114112) {
                                        break;
                                    }
                                    i17 = 4;
                                }
                                if (i17 > i29) {
                                    i22--;
                                } else {
                                    if (i16 < 0 && i16 < 128) {
                                        encodeUTF8.put(i23, (byte) i16);
                                        i18 = 1;
                                    } else if (128 > i16 && i16 < 2048) {
                                        encodeUTF8.put(i23, (byte) (((i16 >> 6) & 31) | 192));
                                        encodeUTF8.put(i23 + 1, (byte) ((i16 & 63) | 128));
                                        i18 = 2;
                                    } else if (2048 > i16 && i16 < 65536) {
                                        encodeUTF8.put(i23, (byte) (((i16 >> 12) & 15) | 224));
                                        encodeUTF8.put(i23 + 1, (byte) (((i16 >> 6) & 63) | 128));
                                        encodeUTF8.put(i23 + 2, (byte) ((i16 & 63) | 128));
                                        i18 = 3;
                                    } else {
                                        if (65536 <= i16 || i16 >= 1114112) {
                                            m15632c(i16);
                                            throw null;
                                        }
                                        encodeUTF8.put(i23, (byte) (((i16 >> 18) & 7) | 240));
                                        encodeUTF8.put(i23 + 1, (byte) (((i16 >> 12) & 63) | 128));
                                        encodeUTF8.put(i23 + 2, (byte) (((i16 >> 6) & 63) | 128));
                                        encodeUTF8.put(i23 + 3, (byte) ((i16 & 63) | 128));
                                        i18 = 4;
                                    }
                                    i23 += i18;
                                    i15 = 55232;
                                }
                            } else {
                                i22 = i31;
                                iCharAt = cCharAt3;
                            }
                            i16 = iCharAt;
                            if (1 <= i16) {
                                if (128 > i16) {
                                    if (2048 > i16) {
                                        if (65536 <= i16) {
                                            break;
                                            break;
                                        }
                                        break;
                                        break;
                                    }
                                    if (65536 <= i16) {
                                        break;
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                if (2048 > i16) {
                                    if (65536 <= i16) {
                                        break;
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                if (65536 <= i16) {
                                    break;
                                    break;
                                }
                                break;
                                break;
                            }
                            if (128 > i16) {
                                if (2048 > i16) {
                                    if (65536 <= i16) {
                                        break;
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                if (65536 <= i16) {
                                    break;
                                    break;
                                }
                                break;
                                break;
                            }
                            if (2048 > i16) {
                                if (65536 <= i16) {
                                    break;
                                    break;
                                }
                                break;
                                break;
                            }
                            if (65536 <= i16) {
                                break;
                            }
                            break;
                            break;
                            if (i17 > i29) {
                                i22--;
                            } else {
                                if (i16 < 0) {
                                    if (128 > i16) {
                                        if (2048 > i16) {
                                            if (65536 <= i16) {
                                            }
                                            m15632c(i16);
                                            throw null;
                                        }
                                        if (65536 <= i16) {
                                        }
                                        m15632c(i16);
                                        throw null;
                                    }
                                    if (2048 > i16) {
                                        if (65536 <= i16) {
                                        }
                                        m15632c(i16);
                                        throw null;
                                    }
                                    if (65536 <= i16) {
                                    }
                                    m15632c(i16);
                                    throw null;
                                }
                                if (128 > i16) {
                                    if (2048 > i16) {
                                        if (65536 <= i16) {
                                        }
                                        m15632c(i16);
                                        throw null;
                                    }
                                    if (65536 <= i16) {
                                    }
                                    m15632c(i16);
                                    throw null;
                                }
                                if (2048 > i16) {
                                    if (65536 <= i16) {
                                    }
                                    m15632c(i16);
                                    throw null;
                                }
                                if (65536 <= i16) {
                                }
                                m15632c(i16);
                                throw null;
                                i23 += i18;
                                i15 = 55232;
                            }
                        }
                    }
                    m15632c(i16);
                    throw null;
                }
                return ((((short) (i22 - i11)) & s5) << 16) | (((short) (i23 - i13)) & s5);
            }
            encodeUTF8.put(i23, (byte) i25);
            i23++;
            i22 = i24;
        }
        s5 = 65535;
        return ((((short) (i22 - i11)) & s5) << 16) | (((short) (i23 - i13)) & s5);
    }

    /* JADX INFO: renamed from: c */
    public static final void m15632c(int i11) {
        throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Malformed code-point ", " found"));
    }

    /* JADX INFO: renamed from: d */
    public static final C7308b m15633d(AbstractC6850h abstractC6850h, int i11) {
        AbstractC6405j.m14278f(abstractC6850h, "<this>");
        return abstractC6850h.m15047r(i11, abstractC6850h.m15045j());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static final C7308b m15634e(AbstractC6850h abstractC6850h, C7308b c7308b) {
        AbstractC6405j.m14278f(abstractC6850h, "<this>");
        if (c7308b != abstractC6850h) {
            return abstractC6850h.m15042d(c7308b);
        }
        if (abstractC6850h.f29817d == abstractC6850h.f29818e && abstractC6850h.f29819f == 0) {
            return null;
        }
        return (C7308b) abstractC6850h;
    }

    /* JADX INFO: renamed from: f */
    public static final C7308b m15635f(C6845c c6845c, int i11, C7308b c7308b) {
        AbstractC6405j.m14278f(c6845c, "<this>");
        if (c7308b != null) {
            c6845c.m15026a();
        }
        return c6845c.m15033s(i11);
    }
}
