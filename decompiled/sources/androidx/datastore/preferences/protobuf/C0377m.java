package androidx.datastore.preferences.protobuf;

import a20.C0072c;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p168g5.AbstractC5070q;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0377m extends AbstractC5070q {

    /* JADX INFO: renamed from: f */
    public static final Logger f1689f = Logger.getLogger(C0377m.class.getName());

    /* JADX INFO: renamed from: g */
    public static final boolean f1690g = AbstractC0391q1.f1715e;

    /* JADX INFO: renamed from: a */
    public C0375l0 f1691a;

    /* JADX INFO: renamed from: b */
    public final byte[] f1692b;

    /* JADX INFO: renamed from: c */
    public final int f1693c;

    /* JADX INFO: renamed from: d */
    public int f1694d;

    /* JADX INFO: renamed from: e */
    public final C0072c f1695e;

    public C0377m(C0072c c0072c, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i11, 20);
        this.f1692b = new byte[iMax];
        this.f1693c = iMax;
        this.f1695e = c0072c;
    }

    /* JADX INFO: renamed from: h */
    public static int m1116h(int i11, C0356f c0356f) {
        int iM1118j = m1118j(i11);
        int size = c0356f.size();
        return m1119k(size) + size + iM1118j;
    }

    /* JADX INFO: renamed from: i */
    public static int m1117i(String str) {
        int length;
        try {
            length = AbstractC0400t1.m1226a(str);
        } catch (C0397s1 unused) {
            length = str.getBytes(AbstractC0348c0.f1620a).length;
        }
        return m1119k(length) + length;
    }

    /* JADX INFO: renamed from: j */
    public static int m1118j(int i11) {
        return m1119k(i11 << 3);
    }

    /* JADX INFO: renamed from: k */
    public static int m1119k(int i11) {
        return (352 - (Integer.numberOfLeadingZeros(i11) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: l */
    public static int m1120l(long j11) {
        return (640 - (Long.numberOfLeadingZeros(j11) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: A */
    public final void m1121A(int i11, String str) throws IOException {
        m1123C(i11, 2);
        m1122B(str);
    }

    /* JADX INFO: renamed from: B */
    public final void m1122B(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iM1119k = m1119k(length);
            int i11 = iM1119k + length;
            int i12 = this.f1693c;
            if (i11 > i12) {
                byte[] bArr = new byte[length];
                int iM1188b = AbstractC0400t1.f1743a.m1188b(str, bArr, 0, length);
                m1125E(iM1188b);
                m1137p(bArr, 0, iM1188b);
                return;
            }
            if (i11 > i12 - this.f1694d) {
                m1134m();
            }
            int iM1119k2 = m1119k(str.length());
            int i13 = this.f1694d;
            byte[] bArr2 = this.f1692b;
            try {
                try {
                    if (iM1119k2 == iM1119k) {
                        int i14 = i13 + iM1119k2;
                        this.f1694d = i14;
                        int iM1188b2 = AbstractC0400t1.f1743a.m1188b(str, bArr2, i14, i12 - i14);
                        this.f1694d = i13;
                        m1132f((iM1188b2 - i13) - iM1119k2);
                        this.f1694d = iM1188b2;
                    } else {
                        int iM1226a = AbstractC0400t1.m1226a(str);
                        m1132f(iM1226a);
                        this.f1694d = AbstractC0400t1.f1743a.m1188b(str, bArr2, this.f1694d, iM1226a);
                    }
                } catch (C0397s1 e2) {
                    this.f1694d = i13;
                    throw e2;
                }
            } catch (ArrayIndexOutOfBoundsException e11) {
                throw new C0374l(e11);
            }
        } catch (C0397s1 e12) {
            f1689f.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e12);
            byte[] bytes = str.getBytes(AbstractC0348c0.f1620a);
            try {
                m1125E(bytes.length);
                mo1128b(0, bytes.length, bytes);
            } catch (IndexOutOfBoundsException e13) {
                throw new C0374l(e13);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m1123C(int i11, int i12) {
        m1125E((i11 << 3) | i12);
    }

    /* JADX INFO: renamed from: D */
    public final void m1124D(int i11, int i12) throws IOException {
        m1135n(20);
        m1131e(i11, 0);
        m1132f(i12);
    }

    /* JADX INFO: renamed from: E */
    public final void m1125E(int i11) throws IOException {
        m1135n(5);
        m1132f(i11);
    }

    /* JADX INFO: renamed from: F */
    public final void m1126F(int i11, long j11) throws IOException {
        m1135n(20);
        m1131e(i11, 0);
        m1133g(j11);
    }

    /* JADX INFO: renamed from: G */
    public final void m1127G(long j11) throws IOException {
        m1135n(10);
        m1133g(j11);
    }

    @Override // p168g5.AbstractC5070q
    /* JADX INFO: renamed from: b */
    public final void mo1128b(int i11, int i12, byte[] bArr) throws IOException {
        m1137p(bArr, i11, i12);
    }

    /* JADX INFO: renamed from: c */
    public final void m1129c(int i11) {
        int i12 = this.f1694d;
        int i13 = i12 + 1;
        this.f1694d = i13;
        byte b9 = (byte) (i11 & ScoverState.TYPE_NFC_SMART_COVER);
        byte[] bArr = this.f1692b;
        bArr[i12] = b9;
        int i14 = i12 + 2;
        this.f1694d = i14;
        bArr[i13] = (byte) ((i11 >> 8) & ScoverState.TYPE_NFC_SMART_COVER);
        int i15 = i12 + 3;
        this.f1694d = i15;
        bArr[i14] = (byte) ((i11 >> 16) & ScoverState.TYPE_NFC_SMART_COVER);
        this.f1694d = i12 + 4;
        bArr[i15] = (byte) ((i11 >> 24) & ScoverState.TYPE_NFC_SMART_COVER);
    }

    /* JADX INFO: renamed from: d */
    public final void m1130d(long j11) {
        int i11 = this.f1694d;
        int i12 = i11 + 1;
        this.f1694d = i12;
        byte[] bArr = this.f1692b;
        bArr[i11] = (byte) (j11 & 255);
        int i13 = i11 + 2;
        this.f1694d = i13;
        bArr[i12] = (byte) ((j11 >> 8) & 255);
        int i14 = i11 + 3;
        this.f1694d = i14;
        bArr[i13] = (byte) ((j11 >> 16) & 255);
        int i15 = i11 + 4;
        this.f1694d = i15;
        bArr[i14] = (byte) (255 & (j11 >> 24));
        int i16 = i11 + 5;
        this.f1694d = i16;
        bArr[i15] = (byte) (((int) (j11 >> 32)) & ScoverState.TYPE_NFC_SMART_COVER);
        int i17 = i11 + 6;
        this.f1694d = i17;
        bArr[i16] = (byte) (((int) (j11 >> 40)) & ScoverState.TYPE_NFC_SMART_COVER);
        int i18 = i11 + 7;
        this.f1694d = i18;
        bArr[i17] = (byte) (((int) (j11 >> 48)) & ScoverState.TYPE_NFC_SMART_COVER);
        this.f1694d = i11 + 8;
        bArr[i18] = (byte) (((int) (j11 >> 56)) & ScoverState.TYPE_NFC_SMART_COVER);
    }

    /* JADX INFO: renamed from: e */
    public final void m1131e(int i11, int i12) {
        m1132f((i11 << 3) | i12);
    }

    /* JADX INFO: renamed from: f */
    public final void m1132f(int i11) {
        boolean z9 = f1690g;
        byte[] bArr = this.f1692b;
        if (z9) {
            while ((i11 & (-128)) != 0) {
                int i12 = this.f1694d;
                this.f1694d = i12 + 1;
                AbstractC0391q1.m1181j(bArr, i12, (byte) ((i11 | 128) & ScoverState.TYPE_NFC_SMART_COVER));
                i11 >>>= 7;
            }
            int i13 = this.f1694d;
            this.f1694d = i13 + 1;
            AbstractC0391q1.m1181j(bArr, i13, (byte) i11);
            return;
        }
        while ((i11 & (-128)) != 0) {
            int i14 = this.f1694d;
            this.f1694d = i14 + 1;
            bArr[i14] = (byte) ((i11 | 128) & ScoverState.TYPE_NFC_SMART_COVER);
            i11 >>>= 7;
        }
        int i15 = this.f1694d;
        this.f1694d = i15 + 1;
        bArr[i15] = (byte) i11;
    }

    /* JADX INFO: renamed from: g */
    public final void m1133g(long j11) {
        boolean z9 = f1690g;
        byte[] bArr = this.f1692b;
        if (z9) {
            while ((j11 & (-128)) != 0) {
                int i11 = this.f1694d;
                this.f1694d = i11 + 1;
                AbstractC0391q1.m1181j(bArr, i11, (byte) ((((int) j11) | 128) & ScoverState.TYPE_NFC_SMART_COVER));
                j11 >>>= 7;
            }
            int i12 = this.f1694d;
            this.f1694d = i12 + 1;
            AbstractC0391q1.m1181j(bArr, i12, (byte) j11);
            return;
        }
        while ((j11 & (-128)) != 0) {
            int i13 = this.f1694d;
            this.f1694d = i13 + 1;
            bArr[i13] = (byte) ((((int) j11) | 128) & ScoverState.TYPE_NFC_SMART_COVER);
            j11 >>>= 7;
        }
        int i14 = this.f1694d;
        this.f1694d = i14 + 1;
        bArr[i14] = (byte) j11;
    }

    /* JADX INFO: renamed from: m */
    public final void m1134m() throws IOException {
        this.f1695e.write(this.f1692b, 0, this.f1694d);
        this.f1694d = 0;
    }

    /* JADX INFO: renamed from: n */
    public final void m1135n(int i11) throws IOException {
        if (this.f1693c - this.f1694d < i11) {
            m1134m();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m1136o(byte b9) throws IOException {
        if (this.f1694d == this.f1693c) {
            m1134m();
        }
        int i11 = this.f1694d;
        this.f1694d = i11 + 1;
        this.f1692b[i11] = b9;
    }

    /* JADX INFO: renamed from: p */
    public final void m1137p(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f1694d;
        int i14 = this.f1693c;
        int i15 = i14 - i13;
        byte[] bArr2 = this.f1692b;
        if (i15 >= i12) {
            System.arraycopy(bArr, i11, bArr2, i13, i12);
            this.f1694d += i12;
            return;
        }
        System.arraycopy(bArr, i11, bArr2, i13, i15);
        int i16 = i11 + i15;
        int i17 = i12 - i15;
        this.f1694d = i14;
        m1134m();
        if (i17 > i14) {
            this.f1695e.write(bArr, i16, i17);
        } else {
            System.arraycopy(bArr, i16, bArr2, 0, i17);
            this.f1694d = i17;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m1138q(int i11, boolean z9) throws IOException {
        m1135n(11);
        m1131e(i11, 0);
        byte b9 = z9 ? (byte) 1 : (byte) 0;
        int i12 = this.f1694d;
        this.f1694d = i12 + 1;
        this.f1692b[i12] = b9;
    }

    /* JADX INFO: renamed from: r */
    public final void m1139r(int i11, C0356f c0356f) {
        m1123C(i11, 2);
        m1140s(c0356f);
    }

    /* JADX INFO: renamed from: s */
    public final void m1140s(C0356f c0356f) throws IOException {
        m1125E(c0356f.size());
        mo1128b(c0356f.mo916k(), c0356f.size(), c0356f.f1636b);
    }

    /* JADX INFO: renamed from: t */
    public final void m1141t(int i11, int i12) throws IOException {
        m1135n(14);
        m1131e(i11, 5);
        m1129c(i12);
    }

    /* JADX INFO: renamed from: u */
    public final void m1142u(int i11) throws IOException {
        m1135n(4);
        m1129c(i11);
    }

    /* JADX INFO: renamed from: v */
    public final void m1143v(int i11, long j11) throws IOException {
        m1135n(18);
        m1131e(i11, 1);
        m1130d(j11);
    }

    /* JADX INFO: renamed from: w */
    public final void m1144w(long j11) throws IOException {
        m1135n(8);
        m1130d(j11);
    }

    /* JADX INFO: renamed from: x */
    public final void m1145x(int i11, int i12) throws IOException {
        m1135n(20);
        m1131e(i11, 0);
        if (i12 >= 0) {
            m1132f(i12);
        } else {
            m1133g(i12);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m1146y(int i11) throws IOException {
        if (i11 >= 0) {
            m1125E(i11);
        } else {
            m1127G(i11);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m1147z(int i11, AbstractC0340a abstractC0340a, InterfaceC0352d1 interfaceC0352d1) throws IOException {
        m1123C(i11, 2);
        m1125E(abstractC0340a.mo886a(interfaceC0352d1));
        interfaceC0352d1.mo909e(abstractC0340a, this.f1691a);
    }
}
