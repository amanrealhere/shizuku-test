package w00;

import b50.AbstractC1064d;
import c10.C1332a1;
import com.samsung.android.ocr.MOCRLang;
import l00.C6483e0;
import l00.C6489h0;
import p359ow.C8055d;
import p359ow.C8056e;
import q00.AbstractC8471a;
import r50.C8886s;

/* JADX INFO: renamed from: w00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10894a {

    /* JADX INFO: renamed from: k */
    public static final C10894a[] f43431k = {new C10894a(C1332a1.f5469c.f5473b), new C10894a(C1332a1.f5470d.f5473b), new C10894a(C1332a1.f5471e.f5473b)};

    /* JADX INFO: renamed from: a */
    public final C8886s f43432a;

    /* JADX INFO: renamed from: b */
    public final int f43433b;

    /* JADX INFO: renamed from: c */
    public final int f43434c;

    /* JADX INFO: renamed from: d */
    public final int f43435d;

    /* JADX INFO: renamed from: e */
    public final int f43436e;

    /* JADX INFO: renamed from: f */
    public final int f43437f;

    /* JADX INFO: renamed from: g */
    public final int f43438g;

    /* JADX INFO: renamed from: h */
    public final int f43439h;

    /* JADX INFO: renamed from: i */
    public final int f43440i;

    /* JADX INFO: renamed from: j */
    public final int f43441j;

    public C10894a(int i11) {
        this.f43433b = i11;
        if (i11 != 2) {
            if (i11 == 3) {
                this.f43437f = 2;
            } else {
                if (i11 != 4) {
                    throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "K: ", " is not supported for ML-KEM"));
                }
                this.f43437f = 2;
                this.f43435d = MOCRLang.GURMUKHI;
                this.f43436e = i11 * 352;
            }
            int i12 = i11 * 384;
            this.f43434c = i12;
            int i13 = i12 + 32;
            this.f43438g = i13;
            this.f43439h = i12;
            this.f43441j = this.f43436e + this.f43435d;
            this.f43440i = i12 + i13 + 64;
            this.f43432a = new C8886s(this);
        }
        this.f43437f = 3;
        this.f43435d = 128;
        this.f43436e = i11 * 320;
        int i14 = i11 * 384;
        this.f43434c = i14;
        int i15 = i14 + 32;
        this.f43438g = i15;
        this.f43439h = i14;
        this.f43441j = this.f43436e + this.f43435d;
        this.f43440i = i14 + i15 + 64;
        this.f43432a = new C8886s(this);
    }

    /* JADX INFO: renamed from: c */
    public static C10894a m20284c(C1332a1 c1332a1) {
        return f43431k[c1332a1.f5473b - 2];
    }

    /* JADX INFO: renamed from: d */
    public static void m20285d(byte[] bArr, byte[] bArr2) {
        C6483e0 c6483e0 = new C6483e0(512);
        c6483e0.m14448k(0, bArr.length, bArr);
        c6483e0.mo11225c(0, bArr2);
    }

    /* JADX INFO: renamed from: e */
    public static void m20286e(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        C6483e0 c6483e0 = new C6483e0(256);
        c6483e0.m14448k(i11, i12, bArr);
        c6483e0.mo11225c(i13, bArr2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m20287a(byte[] bArr) {
        int i11 = -1;
        for (int i12 = 0; i12 < this.f43433b; i12++) {
            int i13 = i12 * 384;
            int i14 = -1;
            for (int i15 = 0; i15 < 128; i15++) {
                int i16 = (i15 * 3) + i13;
                int i17 = bArr[i16] & 255;
                int i18 = bArr[i16 + 1] & 255;
                i14 = i14 & (((short) ((i17 | (i18 << 8)) & 4095)) - 3329) & (((short) ((((bArr[i16 + 2] & 255) << 4) | (i18 >> 4)) & 4095)) - 3329);
            }
            i11 &= i14;
        }
        return i11 < 0;
    }

    /* JADX INFO: renamed from: b */
    public final byte[][] m20288b(byte[] bArr, byte[] bArr2) {
        C8886s c8886s = this.f43432a;
        C10894a c10894a = (C10894a) c8886s.f37036a;
        int i11 = c10894a.f43433b;
        int i12 = c10894a.f43434c;
        C8056e c8056e = new C8056e(i11);
        C8055d[] c8055dArr = (C8055d[]) c8056e.f34116b;
        C8056e c8056e2 = new C8056e(i11);
        C8055d[] c8055dArr2 = (C8055d[]) c8056e2.f34116b;
        byte[] bArr3 = new byte[64];
        m20285d(AbstractC1064d.m2639a(bArr, (byte) i11), bArr3);
        C8056e[] c8056eArr = new C8056e[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            c8056eArr[i13] = new C8056e(i11);
        }
        c8886s.m18153c(c8056eArr, bArr3, false);
        C6489h0 c6489h0 = new C6489h0(256);
        if (c10894a.f43437f == 2) {
            int i14 = 0;
            byte b9 = 0;
            while (i14 < i11) {
                c8055dArr[i14].m17145r(b9, c6489h0, bArr3);
                i14++;
                b9 = (byte) (b9 + 1);
            }
            int i15 = 0;
            while (i15 < i11) {
                c8055dArr2[i15].m17145r(b9, c6489h0, bArr3);
                i15++;
                b9 = (byte) (b9 + 1);
            }
        } else {
            int i16 = 0;
            byte b11 = 0;
            while (i16 < i11) {
                c8055dArr[i16].m17148z(b11, c6489h0, bArr3);
                i16++;
                b11 = (byte) (b11 + 1);
            }
            int i17 = 0;
            while (i17 < i11) {
                c8055dArr2[i17].m17148z(b11, c6489h0, bArr3);
                i17++;
                b11 = (byte) (b11 + 1);
            }
        }
        c8056e.m17153R();
        c8056e2.m17153R();
        C8056e c8056e3 = new C8056e(i11);
        C8055d[] c8055dArr3 = (C8055d[]) c8056e3.f34116b;
        for (int i18 = 0; i18 < i11; i18++) {
            C8056e.m17149Q(c8055dArr3[i18], c8056eArr[i18], c8056e, c10894a);
            short[] sArr = (short[]) c8055dArr3[i18].f34114a;
            for (int i19 = 0; i19 < 256; i19++) {
                sArr[i19] = AbstractC10895b.m20290b(sArr[i19] * 1353);
            }
        }
        for (int i21 = 0; i21 < c8055dArr3.length; i21++) {
            c8055dArr3[i21].m17132a(c8055dArr2[i21]);
        }
        for (C8055d c8055d : c8055dArr3) {
            c8055d.m17124E();
        }
        byte[] bArr4 = new byte[c10894a.f43438g];
        c8056e3.m17154S(bArr4);
        System.arraycopy(bArr3, 0, bArr4, i12, 32);
        byte[] bArr5 = new byte[i12];
        c8056e.m17154S(bArr5);
        byte[][] bArr6 = {bArr4, bArr5};
        int i22 = this.f43439h;
        byte[] bArr7 = new byte[i22];
        System.arraycopy(bArr6[1], 0, bArr7, 0, i22);
        byte[] bArr8 = new byte[32];
        byte[] bArr9 = bArr6[0];
        m20286e(bArr9, 0, bArr9.length, bArr8, 0);
        int i23 = this.f43438g;
        byte[] bArr10 = new byte[i23];
        System.arraycopy(bArr6[0], 0, bArr10, 0, i23);
        int i24 = i23 - 32;
        return new byte[][]{AbstractC1064d.m2659t(0, i24, bArr10), AbstractC1064d.m2659t(i24, i23, bArr10), bArr7, bArr8, bArr2, AbstractC1064d.m2652m(bArr, bArr2)};
    }
}
