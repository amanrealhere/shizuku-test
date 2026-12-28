package com.sec.spac.shaded.google.protobuf;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.g2 */
/* JADX INFO: loaded from: classes2.dex */
public class C3453g2 {

    /* JADX INFO: renamed from: b */
    public static final C3439d0 f19206b = new C3439d0(4);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19207a;

    /* JADX INFO: renamed from: a */
    public static int m10546a(byte[] bArr, int i11, C3438d c3438d) {
        int iM10553i = m10553i(bArr, i11, c3438d);
        int i12 = c3438d.f19173a;
        if (i12 < 0) {
            throw C3499s0.m10735e();
        }
        if (i12 > bArr.length - iM10553i) {
            throw C3499s0.m10737g();
        }
        if (i12 == 0) {
            c3438d.f19175c = AbstractC3458i.f19210b;
            return iM10553i;
        }
        c3438d.f19175c = AbstractC3458i.m10582h(iM10553i, i12, bArr);
        return iM10553i + i12;
    }

    /* JADX INFO: renamed from: b */
    public static int m10547b(int i11, byte[] bArr) {
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: c */
    public static long m10548c(int i11, byte[] bArr) {
        return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: d */
    public static int m10549d(InterfaceC3480n1 interfaceC3480n1, int i11, byte[] bArr, int i12, int i13, InterfaceC3483o0 interfaceC3483o0, C3438d c3438d) {
        AbstractC3455h0 abstractC3455h0Mo10495d = interfaceC3480n1.mo10495d();
        InterfaceC3480n1 interfaceC3480n2 = interfaceC3480n1;
        byte[] bArr2 = bArr;
        int i14 = i13;
        C3438d c3438d2 = c3438d;
        int iM10561s = m10561s(abstractC3455h0Mo10495d, interfaceC3480n2, bArr2, i12, i14, c3438d2);
        interfaceC3480n2.mo10493b(abstractC3455h0Mo10495d);
        c3438d2.f19175c = abstractC3455h0Mo10495d;
        interfaceC3483o0.add(abstractC3455h0Mo10495d);
        while (iM10561s < i14) {
            C3438d c3438d3 = c3438d2;
            int i15 = i14;
            int iM10553i = m10553i(bArr2, iM10561s, c3438d3);
            if (i11 != c3438d3.f19173a) {
                break;
            }
            byte[] bArr3 = bArr2;
            InterfaceC3480n1 interfaceC3480n3 = interfaceC3480n2;
            AbstractC3455h0 abstractC3455h0Mo10495d2 = interfaceC3480n3.mo10495d();
            iM10561s = m10561s(abstractC3455h0Mo10495d2, interfaceC3480n3, bArr3, iM10553i, i15, c3438d3);
            interfaceC3480n2 = interfaceC3480n3;
            bArr2 = bArr3;
            i14 = i15;
            c3438d2 = c3438d3;
            interfaceC3480n2.mo10493b(abstractC3455h0Mo10495d2);
            c3438d2.f19175c = abstractC3455h0Mo10495d2;
            interfaceC3483o0.add(abstractC3455h0Mo10495d2);
        }
        return iM10561s;
    }

    /* JADX INFO: renamed from: e */
    public static int m10550e(byte[] bArr, int i11, InterfaceC3483o0 interfaceC3483o0, C3438d c3438d) {
        C3459i0 c3459i0 = (C3459i0) interfaceC3483o0;
        int iM10553i = m10553i(bArr, i11, c3438d);
        int i12 = c3438d.f19173a;
        if (i12 < 0) {
            throw C3499s0.m10735e();
        }
        if (i12 > bArr.length - iM10553i) {
            throw C3499s0.m10737g();
        }
        int i13 = i12 + iM10553i;
        while (iM10553i < i13) {
            iM10553i = m10553i(bArr, iM10553i, c3438d);
            c3459i0.m10586f(c3438d.f19173a);
        }
        if (iM10553i == i13) {
            return iM10553i;
        }
        throw C3499s0.m10737g();
    }

    /* JADX INFO: renamed from: f */
    public static int m10551f(int i11, byte[] bArr, int i12, int i13, C3429a2 c3429a2, C3438d c3438d) {
        if ((i11 >>> 3) == 0) {
            throw C3499s0.m10731a();
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            int iM10555k = m10555k(bArr, i12, c3438d);
            c3429a2.m10438d(i11, Long.valueOf(c3438d.f19174b));
            return iM10555k;
        }
        if (i14 == 1) {
            c3429a2.m10438d(i11, Long.valueOf(m10548c(i12, bArr)));
            return i12 + 8;
        }
        if (i14 == 2) {
            int iM10553i = m10553i(bArr, i12, c3438d);
            int i15 = c3438d.f19173a;
            if (i15 < 0) {
                throw C3499s0.m10735e();
            }
            if (i15 > bArr.length - iM10553i) {
                throw C3499s0.m10737g();
            }
            if (i15 == 0) {
                c3429a2.m10438d(i11, AbstractC3458i.f19210b);
            } else {
                c3429a2.m10438d(i11, AbstractC3458i.m10582h(iM10553i, i15, bArr));
            }
            return iM10553i + i15;
        }
        if (i14 != 3) {
            if (i14 != 5) {
                throw C3499s0.m10731a();
            }
            c3429a2.m10438d(i11, Integer.valueOf(m10547b(i12, bArr)));
            return i12 + 4;
        }
        C3429a2 c3429a2M10435c = C3429a2.m10435c();
        int i16 = (i11 & (-8)) | 4;
        int i17 = c3438d.f19176d + 1;
        c3438d.f19176d = i17;
        if (i17 >= 100) {
            throw new C3499s0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i18 = 0;
        while (i12 < i13) {
            int iM10553i2 = m10553i(bArr, i12, c3438d);
            i18 = c3438d.f19173a;
            if (i18 == i16) {
                i12 = iM10553i2;
                break;
            }
            i12 = m10551f(i18, bArr, iM10553i2, i13, c3429a2M10435c, c3438d);
        }
        c3438d.f19176d--;
        if (i12 > i13 || i18 != i16) {
            throw C3499s0.m10736f();
        }
        c3429a2.m10438d(i11, c3429a2M10435c);
        return i12;
    }

    /* JADX INFO: renamed from: h */
    public static int m10552h(int i11, byte[] bArr, int i12, C3438d c3438d) {
        int i13 = i11 & 127;
        int i14 = i12 + 1;
        byte b9 = bArr[i12];
        if (b9 >= 0) {
            c3438d.f19173a = i13 | (b9 << 7);
            return i14;
        }
        int i15 = i13 | ((b9 & 127) << 7);
        int i16 = i12 + 2;
        byte b11 = bArr[i14];
        if (b11 >= 0) {
            c3438d.f19173a = i15 | (b11 << 14);
            return i16;
        }
        int i17 = i15 | ((b11 & 127) << 14);
        int i18 = i12 + 3;
        byte b12 = bArr[i16];
        if (b12 >= 0) {
            c3438d.f19173a = i17 | (b12 << 21);
            return i18;
        }
        int i19 = i17 | ((b12 & 127) << 21);
        int i21 = i12 + 4;
        byte b13 = bArr[i18];
        if (b13 >= 0) {
            c3438d.f19173a = i19 | (b13 << 28);
            return i21;
        }
        int i22 = i19 | ((b13 & 127) << 28);
        while (true) {
            int i23 = i21 + 1;
            if (bArr[i21] >= 0) {
                c3438d.f19173a = i22;
                return i23;
            }
            i21 = i23;
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m10553i(byte[] bArr, int i11, C3438d c3438d) {
        int i12 = i11 + 1;
        byte b9 = bArr[i11];
        if (b9 < 0) {
            return m10552h(b9, bArr, i12, c3438d);
        }
        c3438d.f19173a = b9;
        return i12;
    }

    /* JADX INFO: renamed from: j */
    public static int m10554j(int i11, byte[] bArr, int i12, int i13, InterfaceC3483o0 interfaceC3483o0, C3438d c3438d) {
        C3459i0 c3459i0 = (C3459i0) interfaceC3483o0;
        int iM10553i = m10553i(bArr, i12, c3438d);
        c3459i0.m10586f(c3438d.f19173a);
        while (iM10553i < i13) {
            int iM10553i2 = m10553i(bArr, iM10553i, c3438d);
            if (i11 != c3438d.f19173a) {
                break;
            }
            iM10553i = m10553i(bArr, iM10553i2, c3438d);
            c3459i0.m10586f(c3438d.f19173a);
        }
        return iM10553i;
    }

    /* JADX INFO: renamed from: k */
    public static int m10555k(byte[] bArr, int i11, C3438d c3438d) {
        int i12 = i11 + 1;
        long j11 = bArr[i11];
        if (j11 >= 0) {
            c3438d.f19174b = j11;
            return i12;
        }
        int i13 = i11 + 2;
        byte b9 = bArr[i12];
        long j12 = (j11 & 127) | (((long) (b9 & 127)) << 7);
        int i14 = 7;
        while (b9 < 0) {
            int i15 = i13 + 1;
            byte b11 = bArr[i13];
            i14 += 7;
            j12 |= ((long) (b11 & 127)) << i14;
            b9 = b11;
            i13 = i15;
        }
        c3438d.f19174b = j12;
        return i13;
    }

    /* JADX INFO: renamed from: m */
    public static int m10556m(String str, byte[] bArr, int i11, int i12) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        if (bytes.length - i11 > i12) {
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        }
        System.arraycopy(bytes, 0, bArr, i11, bytes.length);
        return i11 + bytes.length;
    }

    /* JADX INFO: renamed from: o */
    public static String m10557o(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length);
        for (byte b9 : bArr) {
            if (b9 == 34) {
                sb2.append("\\\"");
            } else if (b9 == 39) {
                sb2.append("\\'");
            } else if (b9 != 92) {
                switch (b9) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (b9 < 32 || b9 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((b9 >>> 6) & 3) + 48));
                            sb2.append((char) (((b9 >>> 3) & 7) + 48));
                            sb2.append((char) ((b9 & 7) + 48));
                        } else {
                            sb2.append((char) b9);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: p */
    public static boolean m10558p(byte b9) {
        return b9 > -65;
    }

    /* JADX INFO: renamed from: q */
    public static C3432b1 m10559q(Object obj, Object obj2) {
        C3432b1 c3432b1M10444c = (C3432b1) obj;
        C3432b1 c3432b1 = (C3432b1) obj2;
        if (!c3432b1.isEmpty()) {
            if (!c3432b1M10444c.f19167a) {
                c3432b1M10444c = c3432b1M10444c.m10444c();
            }
            c3432b1M10444c.m10443b();
            if (!c3432b1.isEmpty()) {
                c3432b1M10444c.putAll(c3432b1);
            }
        }
        return c3432b1M10444c;
    }

    /* JADX INFO: renamed from: r */
    public static int m10560r(Object obj, InterfaceC3480n1 interfaceC3480n1, byte[] bArr, int i11, int i12, int i13, C3438d c3438d) {
        C3444e1 c3444e1 = (C3444e1) interfaceC3480n1;
        int i14 = c3438d.f19176d + 1;
        c3438d.f19176d = i14;
        if (i14 >= 100) {
            throw new C3499s0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iM10479F = c3444e1.m10479F(obj, bArr, i11, i12, i13, c3438d);
        c3438d.f19176d--;
        c3438d.f19175c = obj;
        return iM10479F;
    }

    /* JADX INFO: renamed from: s */
    public static int m10561s(Object obj, InterfaceC3480n1 interfaceC3480n1, byte[] bArr, int i11, int i12, C3438d c3438d) {
        int iM10552h = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            iM10552h = m10552h(i13, bArr, iM10552h, c3438d);
            i13 = c3438d.f19173a;
        }
        int i14 = iM10552h;
        if (i13 < 0 || i13 > i12 - i14) {
            throw C3499s0.m10737g();
        }
        int i15 = c3438d.f19176d + 1;
        c3438d.f19176d = i15;
        if (i15 >= 100) {
            throw new C3499s0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i16 = i14 + i13;
        interfaceC3480n1.mo10497f(obj, bArr, i14, i16, c3438d);
        c3438d.f19176d--;
        c3438d.f19175c = obj;
        return i16;
    }

    /* JADX INFO: renamed from: t */
    public static InterfaceC3483o0 m10562t(long j11, Object obj) {
        InterfaceC3483o0 interfaceC3483o0 = (InterfaceC3483o0) AbstractC3449f2.f19203c.m10519h(j11, obj);
        if (((AbstractC3430b) interfaceC3483o0).f19164a) {
            return interfaceC3483o0;
        }
        int size = interfaceC3483o0.size();
        InterfaceC3483o0 interfaceC3483o0Mo10585c = interfaceC3483o0.mo10585c(size == 0 ? 10 : size * 2);
        AbstractC3449f2.m10545n(j11, obj, interfaceC3483o0Mo10585c);
        return interfaceC3483o0Mo10585c;
    }

    /* JADX INFO: renamed from: u */
    public static int m10563u(int i11, byte[] bArr, int i12, int i13, C3438d c3438d) {
        if ((i11 >>> 3) == 0) {
            throw C3499s0.m10731a();
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            return m10555k(bArr, i12, c3438d);
        }
        if (i14 == 1) {
            return i12 + 8;
        }
        if (i14 == 2) {
            return m10553i(bArr, i12, c3438d) + c3438d.f19173a;
        }
        if (i14 != 3) {
            if (i14 == 5) {
                return i12 + 4;
            }
            throw C3499s0.m10731a();
        }
        int i15 = (i11 & (-8)) | 4;
        int i16 = c3438d.f19176d + 1;
        c3438d.f19176d = i16;
        if (i16 >= 100) {
            throw new C3499s0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i17 = 0;
        while (i12 < i13) {
            i12 = m10553i(bArr, i12, c3438d);
            i17 = c3438d.f19173a;
            if (i17 == i15) {
                break;
            }
            i12 = m10563u(i17, bArr, i12, i13, c3438d);
        }
        c3438d.f19176d--;
        if (i12 > i13 || i17 != i15) {
            throw C3499s0.m10736f();
        }
        return i12;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[LOOP:2: B:23:0x0055->B:26:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x012d A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public final String m10564g(int i11, int i12, byte[] bArr) {
        int i13;
        byte b9;
        int i14;
        byte b11;
        byte b12;
        byte b13;
        switch (this.f19207a) {
            case 0:
                if ((i11 | i12 | ((bArr.length - i11) - i12)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
                }
                int i15 = i11 + i12;
                char[] cArr = new char[i12];
                int i16 = 0;
                while (i11 < i15) {
                    byte b14 = bArr[i11];
                    if (b14 < 0) {
                        while (i11 < i15) {
                            i13 = i11 + 1;
                            b9 = bArr[i11];
                            if (b9 < 0) {
                                i14 = i16 + 1;
                                cArr[i16] = (char) b9;
                                while (i13 < i15) {
                                    b11 = bArr[i13];
                                    if (b11 >= 0) {
                                        i13++;
                                        cArr[i14] = (char) b11;
                                        i14++;
                                    } else {
                                        i16 = i14;
                                        i11 = i13;
                                    }
                                }
                                i16 = i14;
                                i11 = i13;
                            } else if (b9 < -32) {
                                if (i13 < i15) {
                                    throw C3499s0.m10732b();
                                }
                                i11 += 2;
                                byte b15 = bArr[i13];
                                int i17 = i16 + 1;
                                if (b9 >= -62 || m10558p(b15)) {
                                    throw C3499s0.m10732b();
                                }
                                cArr[i16] = (char) ((b15 & 63) | ((b9 & 31) << 6));
                                i16 = i17;
                            } else {
                                if (b9 >= -16) {
                                    if (i13 < i15 - 2) {
                                        throw C3499s0.m10732b();
                                    }
                                    b13 = bArr[i13];
                                    int i18 = i11 + 3;
                                    byte b16 = bArr[i11 + 2];
                                    i11 += 4;
                                    byte b17 = bArr[i18];
                                    int i19 = i16 + 1;
                                    if (!m10558p(b13)) {
                                        if ((((b13 + 112) + (b9 << 28)) >> 30) != 0 && !m10558p(b16) && !m10558p(b17)) {
                                            int i21 = ((b13 & 63) << 12) | ((b9 & 7) << 18) | ((b16 & 63) << 6) | (b17 & 63);
                                            cArr[i16] = (char) ((i21 >>> 10) + 55232);
                                            cArr[i19] = (char) ((i21 & 1023) + 56320);
                                            i16 += 2;
                                        }
                                    }
                                    throw C3499s0.m10732b();
                                }
                                if (i13 < i15 - 1) {
                                    throw C3499s0.m10732b();
                                }
                                int i22 = i11 + 2;
                                b12 = bArr[i13];
                                i11 += 3;
                                byte b18 = bArr[i22];
                                int i23 = i16 + 1;
                                if (!m10558p(b12) || ((b9 == -32 && b12 < -96) || ((b9 == -19 && b12 >= -96) || m10558p(b18)))) {
                                    throw C3499s0.m10732b();
                                }
                                cArr[i16] = (char) (((b12 & 63) << 6) | ((b9 & 15) << 12) | (b18 & 63));
                                i16 = i23;
                            }
                        }
                        return new String(cArr, 0, i16);
                    }
                    i11++;
                    cArr[i16] = (char) b14;
                    i16++;
                }
                while (i11 < i15) {
                    i13 = i11 + 1;
                    b9 = bArr[i11];
                    if (b9 < 0) {
                        if (b9 < -32) {
                            if (i13 < i15) {
                                throw C3499s0.m10732b();
                            }
                            i11 += 2;
                            byte b19 = bArr[i13];
                            int i110 = i16 + 1;
                            if (b9 >= -62) {
                            }
                            throw C3499s0.m10732b();
                        }
                        if (b9 >= -16) {
                            if (i13 < i15 - 1) {
                                throw C3499s0.m10732b();
                            }
                            int i24 = i11 + 2;
                            b12 = bArr[i13];
                            i11 += 3;
                            byte b110 = bArr[i24];
                            int i25 = i16 + 1;
                            if (m10558p(b12)) {
                            }
                            throw C3499s0.m10732b();
                        }
                        if (i13 < i15 - 2) {
                            throw C3499s0.m10732b();
                        }
                        b13 = bArr[i13];
                        int i111 = i11 + 3;
                        byte b111 = bArr[i11 + 2];
                        i11 += 4;
                        byte b112 = bArr[i111];
                        int i112 = i16 + 1;
                        if (!m10558p(b13)) {
                            if ((((b13 + 112) + (b9 << 28)) >> 30) != 0) {
                            }
                        }
                        throw C3499s0.m10732b();
                    }
                    i14 = i16 + 1;
                    cArr[i16] = (char) b9;
                    while (i13 < i15) {
                        b11 = bArr[i13];
                        if (b11 >= 0) {
                            i13++;
                            cArr[i14] = (char) b11;
                            i14++;
                        } else {
                            i16 = i14;
                            i11 = i13;
                        }
                    }
                    i16 = i14;
                    i11 = i13;
                }
                return new String(cArr, 0, i16);
            default:
                Charset charset = StandardCharsets.UTF_8;
                String str = new String(bArr, i11, i12, charset);
                if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i11, i12 + i11))) {
                    throw C3499s0.m10732b();
                }
                return str;
        }
    }

    /* JADX INFO: renamed from: l */
    public final int m10565l(String str, byte[] bArr, int i11, int i12) {
        int i13;
        int i14;
        char cCharAt;
        switch (this.f19207a) {
            case 0:
                int length = str.length();
                int i15 = i11 + i12;
                int i16 = 0;
                while (i16 < length && (i14 = i16 + i11) < i15 && (cCharAt = str.charAt(i16)) < 128) {
                    bArr[i14] = (byte) cCharAt;
                    i16++;
                }
                if (i16 == length) {
                    return i11 + length;
                }
                int i17 = i11 + i16;
                while (i16 < length) {
                    char cCharAt2 = str.charAt(i16);
                    if (cCharAt2 < 128 && i17 < i15) {
                        bArr[i17] = (byte) cCharAt2;
                        i17++;
                    } else if (cCharAt2 < 2048 && i17 <= i15 - 2) {
                        int i18 = i17 + 1;
                        bArr[i17] = (byte) ((cCharAt2 >>> 6) | 960);
                        i17 += 2;
                        bArr[i18] = (byte) ((cCharAt2 & '?') | 128);
                    } else {
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i17 > i15 - 3) {
                            if (i17 > i15 - 4) {
                                if (55296 > cCharAt2 || cCharAt2 > 57343 || ((i13 = i16 + 1) != str.length() && Character.isSurrogatePair(cCharAt2, str.charAt(i13)))) {
                                    throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                                }
                                return m10556m(str, bArr, i11, i12);
                            }
                            i16++;
                            if (i16 != str.length()) {
                                char cCharAt3 = str.charAt(i16);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    bArr[i17] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i17 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i19 = i17 + 3;
                                    bArr[i17 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i17 += 4;
                                    bArr[i19] = (byte) ((codePoint & 63) | 128);
                                }
                            }
                            return m10556m(str, bArr, i11, i12);
                        }
                        bArr[i17] = (byte) ((cCharAt2 >>> '\f') | 480);
                        int i21 = i17 + 2;
                        bArr[i17 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                        i17 += 3;
                        bArr[i21] = (byte) ((cCharAt2 & '?') | 128);
                    }
                    i16++;
                }
                return i17;
            default:
                return m10556m(str, bArr, i11, i12);
        }
    }

    /* JADX INFO: renamed from: n */
    public int mo10566n(String str) {
        int length = str.length();
        int i11 = 0;
        while (i11 < length && str.charAt(i11) < 128) {
            i11++;
        }
        int iM10623a = length;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= 2048) {
                try {
                    iM10623a += AbstractC3465j2.m10623a(i11, str);
                    break;
                } catch (C3461i2 unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
            iM10623a += (127 - cCharAt) >>> 31;
            i11++;
        }
        if (iM10623a >= length) {
            return iM10623a;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iM10623a) + 4294967296L));
    }
}
