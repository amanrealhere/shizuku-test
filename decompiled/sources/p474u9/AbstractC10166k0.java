package p474u9;

import com.google.protobuf.ByteString;
import com.google.protobuf.C1760a7;
import com.google.protobuf.C1788ca;
import com.google.protobuf.C1849i;
import com.google.protobuf.C1954q8;
import com.google.protobuf.C1976s6;
import com.google.protobuf.InterfaceC1835g9;
import com.google.protobuf.InterfaceC2036x6;

/* JADX INFO: renamed from: u9.k0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10166k0 {
    /* JADX INFO: renamed from: a */
    public static int m19419a(byte[] bArr, int i11, C1849i c1849i) {
        int iM19425g = m19425g(bArr, i11, c1849i);
        int i12 = c1849i.f7622a;
        if (i12 < 0) {
            throw C1760a7.m3916f();
        }
        if (i12 > bArr.length - iM19425g) {
            throw C1760a7.m3918h();
        }
        if (i12 == 0) {
            c1849i.f7624c = ByteString.f7388b;
            return iM19425g;
        }
        c1849i.f7624c = ByteString.m3832l(iM19425g, i12, bArr);
        return iM19425g + i12;
    }

    /* JADX INFO: renamed from: b */
    public static int m19420b(int i11, byte[] bArr) {
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: c */
    public static long m19421c(int i11, byte[] bArr) {
        return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: d */
    public static int m19422d(InterfaceC1835g9 interfaceC1835g9, int i11, byte[] bArr, int i12, int i13, InterfaceC2036x6 interfaceC2036x6, C1849i c1849i) {
        Object objMo4054d = interfaceC1835g9.mo4054d();
        InterfaceC1835g9 interfaceC1835g10 = interfaceC1835g9;
        byte[] bArr2 = bArr;
        int i14 = i13;
        C1849i c1849i2 = c1849i;
        int iM19429k = m19429k(objMo4054d, interfaceC1835g10, bArr2, i12, i14, c1849i2);
        interfaceC1835g10.mo4052b(objMo4054d);
        c1849i2.f7624c = objMo4054d;
        interfaceC2036x6.add(objMo4054d);
        while (iM19429k < i14) {
            C1849i c1849i3 = c1849i2;
            int i15 = i14;
            int iM19425g = m19425g(bArr2, iM19429k, c1849i3);
            if (i11 != c1849i3.f7622a) {
                break;
            }
            byte[] bArr3 = bArr2;
            InterfaceC1835g9 interfaceC1835g11 = interfaceC1835g10;
            Object objMo4054d2 = interfaceC1835g11.mo4054d();
            iM19429k = m19429k(objMo4054d2, interfaceC1835g11, bArr3, iM19425g, i15, c1849i3);
            interfaceC1835g10 = interfaceC1835g11;
            bArr2 = bArr3;
            i14 = i15;
            c1849i2 = c1849i3;
            interfaceC1835g10.mo4052b(objMo4054d2);
            c1849i2.f7624c = objMo4054d2;
            interfaceC2036x6.add(objMo4054d2);
        }
        return iM19429k;
    }

    /* JADX INFO: renamed from: e */
    public static int m19423e(int i11, byte[] bArr, int i12, int i13, C1788ca c1788ca, C1849i c1849i) {
        if ((i11 >>> 3) == 0) {
            throw C1760a7.m3912b();
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            int iM19427i = m19427i(bArr, i12, c1849i);
            c1788ca.m3976d(i11, Long.valueOf(c1849i.f7623b));
            return iM19427i;
        }
        if (i14 == 1) {
            c1788ca.m3976d(i11, Long.valueOf(m19421c(i12, bArr)));
            return i12 + 8;
        }
        if (i14 == 2) {
            int iM19425g = m19425g(bArr, i12, c1849i);
            int i15 = c1849i.f7622a;
            if (i15 < 0) {
                throw C1760a7.m3916f();
            }
            if (i15 > bArr.length - iM19425g) {
                throw C1760a7.m3918h();
            }
            if (i15 == 0) {
                c1788ca.m3976d(i11, ByteString.f7388b);
            } else {
                c1788ca.m3976d(i11, ByteString.m3832l(iM19425g, i15, bArr));
            }
            return iM19425g + i15;
        }
        if (i14 != 3) {
            if (i14 != 5) {
                throw C1760a7.m3912b();
            }
            c1788ca.m3976d(i11, Integer.valueOf(m19420b(i12, bArr)));
            return i12 + 4;
        }
        C1788ca c1788caM3973c = C1788ca.m3973c();
        int i16 = (i11 & (-8)) | 4;
        int i17 = c1849i.f7626e + 1;
        c1849i.f7626e = i17;
        if (i17 >= 100) {
            throw new C1760a7("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i18 = 0;
        while (i12 < i13) {
            int iM19425g2 = m19425g(bArr, i12, c1849i);
            i18 = c1849i.f7622a;
            if (i18 == i16) {
                i12 = iM19425g2;
                break;
            }
            i12 = m19423e(i18, bArr, iM19425g2, i13, c1788caM3973c, c1849i);
        }
        c1849i.f7626e--;
        if (i12 > i13 || i18 != i16) {
            throw C1760a7.m3917g();
        }
        c1788ca.m3976d(i11, c1788caM3973c);
        return i12;
    }

    /* JADX INFO: renamed from: f */
    public static int m19424f(int i11, byte[] bArr, int i12, C1849i c1849i) {
        int i13 = i11 & 127;
        int i14 = i12 + 1;
        byte b9 = bArr[i12];
        if (b9 >= 0) {
            c1849i.f7622a = i13 | (b9 << 7);
            return i14;
        }
        int i15 = i13 | ((b9 & 127) << 7);
        int i16 = i12 + 2;
        byte b11 = bArr[i14];
        if (b11 >= 0) {
            c1849i.f7622a = i15 | (b11 << 14);
            return i16;
        }
        int i17 = i15 | ((b11 & 127) << 14);
        int i18 = i12 + 3;
        byte b12 = bArr[i16];
        if (b12 >= 0) {
            c1849i.f7622a = i17 | (b12 << 21);
            return i18;
        }
        int i19 = i17 | ((b12 & 127) << 21);
        int i21 = i12 + 4;
        byte b13 = bArr[i18];
        if (b13 >= 0) {
            c1849i.f7622a = i19 | (b13 << 28);
            return i21;
        }
        int i22 = i19 | ((b13 & 127) << 28);
        while (true) {
            int i23 = i21 + 1;
            if (bArr[i21] >= 0) {
                c1849i.f7622a = i22;
                return i23;
            }
            i21 = i23;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m19425g(byte[] bArr, int i11, C1849i c1849i) {
        int i12 = i11 + 1;
        byte b9 = bArr[i11];
        if (b9 < 0) {
            return m19424f(b9, bArr, i12, c1849i);
        }
        c1849i.f7622a = b9;
        return i12;
    }

    /* JADX INFO: renamed from: h */
    public static int m19426h(int i11, byte[] bArr, int i12, int i13, InterfaceC2036x6 interfaceC2036x6, C1849i c1849i) {
        C1976s6 c1976s6 = (C1976s6) interfaceC2036x6;
        int iM19425g = m19425g(bArr, i12, c1849i);
        c1976s6.m4606h(c1849i.f7622a);
        while (iM19425g < i13) {
            int iM19425g2 = m19425g(bArr, iM19425g, c1849i);
            if (i11 != c1849i.f7622a) {
                break;
            }
            iM19425g = m19425g(bArr, iM19425g2, c1849i);
            c1976s6.m4606h(c1849i.f7622a);
        }
        return iM19425g;
    }

    /* JADX INFO: renamed from: i */
    public static int m19427i(byte[] bArr, int i11, C1849i c1849i) {
        int i12 = i11 + 1;
        long j11 = bArr[i11];
        if (j11 >= 0) {
            c1849i.f7623b = j11;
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
        c1849i.f7623b = j12;
        return i13;
    }

    /* JADX INFO: renamed from: j */
    public static int m19428j(Object obj, InterfaceC1835g9 interfaceC1835g9, byte[] bArr, int i11, int i12, int i13, C1849i c1849i) {
        C1954q8 c1954q8 = (C1954q8) interfaceC1835g9;
        int i14 = c1849i.f7626e + 1;
        c1849i.f7626e = i14;
        if (i14 >= 100) {
            throw new C1760a7("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iM4517F = c1954q8.m4517F(obj, bArr, i11, i12, i13, c1849i);
        c1849i.f7626e--;
        c1849i.f7624c = obj;
        return iM4517F;
    }

    /* JADX INFO: renamed from: k */
    public static int m19429k(Object obj, InterfaceC1835g9 interfaceC1835g9, byte[] bArr, int i11, int i12, C1849i c1849i) {
        int iM19424f = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            iM19424f = m19424f(i13, bArr, iM19424f, c1849i);
            i13 = c1849i.f7622a;
        }
        int i14 = iM19424f;
        if (i13 < 0 || i13 > i12 - i14) {
            throw C1760a7.m3918h();
        }
        int i15 = c1849i.f7626e + 1;
        c1849i.f7626e = i15;
        if (i15 >= 100) {
            throw new C1760a7("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i16 = i14 + i13;
        interfaceC1835g9.mo4056f(obj, bArr, i14, i16, c1849i);
        c1849i.f7626e--;
        c1849i.f7624c = obj;
        return i16;
    }
}
