package i10;

import b50.AbstractC1064d;
import c10.C1380q1;
import java.util.Arrays;
import java.util.LinkedList;
import p004a3.C0076d;
import p010a9.C0179d;
import p115e8.C4206c;
import p124en.C4275b;
import tm.C9809a;

/* JADX INFO: renamed from: i10.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5603e {

    /* JADX INFO: renamed from: a */
    public final int f25566a;

    /* JADX INFO: renamed from: b */
    public final int f25567b = 4;

    /* JADX INFO: renamed from: c */
    public final int f25568c;

    /* JADX INFO: renamed from: d */
    public final int f25569d;

    /* JADX INFO: renamed from: e */
    public final int f25570e;

    /* JADX INFO: renamed from: f */
    public final int f25571f;

    /* JADX INFO: renamed from: g */
    public final int f25572g;

    /* JADX INFO: renamed from: h */
    public final int f25573h;

    /* JADX INFO: renamed from: i */
    public final int f25574i;

    /* JADX INFO: renamed from: j */
    public final int f25575j;

    public AbstractC5603e(int i11, int i12, int i13, int i14, int i15) {
        int i16;
        this.f25566a = i11;
        int i17 = (i11 * 8) / 4;
        this.f25569d = i17;
        if (i11 > 8) {
            if (i11 <= 136) {
                i16 = 3;
            } else {
                if (i11 > 256) {
                    throw new IllegalArgumentException("cannot precompute SPX_WOTS_LEN2 for n outside {2, .., 256}");
                }
                this.f25570e = 4;
            }
            this.f25568c = i17 + this.f25570e;
            this.f25571f = i12;
            this.f25572g = i13;
            this.f25573h = i14;
            this.f25574i = i15;
            this.f25575j = i15 / i12;
        }
        i16 = 2;
        this.f25570e = i16;
        this.f25568c = i17 + this.f25570e;
        this.f25571f = i12;
        this.f25572g = i13;
        this.f25573h = i14;
        this.f25574i = i15;
        this.f25575j = i15 / i12;
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m13118h(C1380q1 c1380q1, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        C0179d c0179d;
        int i11;
        C9809a c9809a;
        int i12;
        byte[] bArr8;
        AbstractC5603e abstractC5603eM3052b = c1380q1.f5629b.m3052b();
        abstractC5603eM3052b.mo13117g(bArr3);
        int i13 = abstractC5603eM3052b.f25571f;
        C4206c c4206c = new C4206c(14, abstractC5603eM3052b);
        byte[] bArrMo13115e = abstractC5603eM3052b.mo13115e(bArr2, bArr7, bArr5, bArr6);
        C4275b c4275bMo13113c = abstractC5603eM3052b.mo13113c(bArrMo13115e, bArr3, bArr4, bArr5, bArr6);
        byte[] bArr9 = (byte[]) c4275bMo13113c.f21537c;
        long j11 = c4275bMo13113c.f21535a;
        int i14 = c4275bMo13113c.f21536b;
        C9809a c9809a2 = new C9809a(16);
        c9809a2.m19042I(3);
        c9809a2.m19039F(j11);
        c9809a2.m19037D(i14);
        C9809a c9809a3 = new C9809a(c9809a2);
        int i15 = abstractC5603eM3052b.f25572g;
        int i16 = abstractC5603eM3052b.f25573h;
        int[] iArrM11594J = C4206c.m11594J(i15, i16, bArr9);
        C5600b[] c5600bArr = new C5600b[i16];
        int i17 = 0;
        while (i17 < i16) {
            int i18 = iArrM11594J[i17];
            int i19 = 1;
            c9809a3.m19042I(6);
            c9809a3.m19037D(c9809a2.m19047z());
            c9809a3.m19040G(0);
            int i21 = i17 << i15;
            c9809a3.m19041H(i21 + i18);
            byte[] bArrMo13114d = abstractC5603eM3052b.mo13114d(c9809a3, bArr3, bArr);
            int i22 = i17;
            int i23 = i16;
            int[] iArr = iArrM11594J;
            AbstractC1064d.m2615C(3, 16, (byte[]) c9809a3.f40245b);
            byte[][] bArr10 = new byte[i15][];
            int i24 = 0;
            while (i24 < i15) {
                int i25 = i21 + (((i18 >>> i24) ^ 1) << i24);
                int i26 = i15;
                if (((i25 >>> i24) << i24) != i25) {
                    bArr8 = null;
                    i12 = i13;
                    c9809a = c9809a3;
                    i11 = i24;
                } else {
                    LinkedList linkedList = new LinkedList();
                    i11 = i24;
                    C9809a c9809a4 = new C9809a(c9809a3);
                    c9809a = c9809a3;
                    int i27 = 0;
                    while (i27 < (i19 << i11)) {
                        c9809a4.m19042I(6);
                        c9809a4.m19037D(c9809a.m19047z());
                        c9809a4.m19040G(0);
                        int i28 = i25 + i27;
                        c9809a4.m19041H(i28);
                        int i29 = i27;
                        byte[] bArrMo13114d2 = abstractC5603eM3052b.mo13114d(c9809a4, bArr3, bArr);
                        int i31 = i13;
                        AbstractC1064d.m2615C(3, 16, (byte[]) c9809a4.f40245b);
                        byte[] bArrMo13111a = abstractC5603eM3052b.mo13111a(c9809a4, bArr3, bArrMo13114d2);
                        int i32 = i19;
                        c9809a4.m19040G(i32);
                        int i33 = i32;
                        int i34 = i28;
                        while (true) {
                            if (linkedList.isEmpty()) {
                                i19 = i32;
                                break;
                            }
                            i19 = i32;
                            if (((C5599a) linkedList.get(0)).f25552b != i33) {
                                break;
                            }
                            i34 = (i34 - 1) / 2;
                            c9809a4.m19041H(i34);
                            bArrMo13111a = abstractC5603eM3052b.mo13112b(bArr3, c9809a4, ((C5599a) linkedList.remove(0)).f25551a, bArrMo13111a);
                            i33++;
                            c9809a4.m19040G(i33);
                            i32 = i19;
                        }
                        linkedList.add(0, new C5599a(bArrMo13111a, i33));
                        i27 = i29 + 1;
                        bArr = bArr;
                        i13 = i31;
                    }
                    i12 = i13;
                    bArr8 = ((C5599a) linkedList.get(0)).f25551a;
                }
                bArr10[i11] = bArr8;
                i24 = i11 + 1;
                bArr = bArr;
                i15 = i26;
                c9809a3 = c9809a;
                i13 = i12;
            }
            c5600bArr[i22] = new C5600b(bArrMo13114d, bArr10);
            i17 = i22 + 1;
            iArrM11594J = iArr;
            i16 = i23;
        }
        int i35 = i13;
        int i36 = i16;
        C9809a c9809a5 = new C9809a(16);
        c9809a5.m19042I(3);
        c9809a5.m19039F(j11);
        c9809a5.m19037D(i14);
        byte[] bArrM11615W = c4206c.m11615W(c5600bArr, bArr9, bArr3, c9809a5);
        byte[] bArr11 = new byte[32];
        AbstractC1064d.m2615C(2, 16, bArr11);
        Arrays.fill(bArr11, 20, 32, (byte) 0);
        C0179d c0179d2 = new C0179d(abstractC5603eM3052b, bArr, bArr3);
        C9809a c9809a6 = new C9809a(16);
        c9809a6.m19038E(0);
        c9809a6.m19039F(j11);
        C5600b c5600bM427R = c0179d2.m427R(bArrM11615W, bArr, i14, bArr3, c9809a6);
        C5600b[] c5600bArr2 = new C5600b[i35];
        c5600bArr2[0] = c5600bM427R;
        c9809a6.m19038E(0);
        c9809a6.m19039F(j11);
        byte[] bArrM426Q = c0179d2.m426Q(i14, c5600bM427R, bArrM11615W, bArr3, c9809a6);
        int i37 = 1;
        while (i37 < i35) {
            int i38 = abstractC5603eM3052b.f25575j;
            int i39 = (int) (((long) ((1 << i38) - 1)) & j11);
            j11 >>>= i38;
            c9809a6.m19038E(i37);
            c9809a6.m19039F(j11);
            C5600b c5600bM427R2 = c0179d2.m427R(bArrM426Q, (byte[]) c0179d2.f523b, i39, (byte[]) c0179d2.f524c, c9809a6);
            c5600bArr2[i37] = c5600bM427R2;
            if (i37 < i35 - 1) {
                c0179d = c0179d2;
                bArrM426Q = c0179d.m426Q(i39, c5600bM427R2, bArrM426Q, (byte[]) c0179d2.f524c, c9809a6);
            } else {
                c0179d = c0179d2;
            }
            i37++;
            c0179d2 = c0179d;
        }
        byte[][] bArr12 = new byte[i35][];
        for (int i41 = 0; i41 != i35; i41++) {
            C5600b c5600b = c5600bArr2[i41];
            bArr12[i41] = AbstractC1064d.m2652m(c5600b.f25553a, AbstractC1064d.m2655p(c5600b.f25554b));
        }
        byte[] bArrM2655p = AbstractC1064d.m2655p(bArr12);
        byte[][] bArr13 = new byte[i36 + 2][];
        bArr13[0] = bArrMo13115e;
        int i42 = 0;
        while (i42 != i36) {
            int i43 = i42 + 1;
            C5600b c5600b2 = c5600bArr[i42];
            bArr13[i43] = AbstractC1064d.m2652m(c5600b2.f25553a, AbstractC1064d.m2655p(c5600b2.f25554b));
            i42 = i43;
        }
        bArr13[i36 + 1] = bArrM2655p;
        return AbstractC1064d.m2655p(bArr13);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m13119i(C1380q1 c1380q1, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        AbstractC5603e abstractC5603eM3052b = c1380q1.f5629b.m3052b();
        abstractC5603eM3052b.mo13117g(bArr);
        C9809a c9809a = new C9809a(16);
        int i11 = abstractC5603eM3052b.f25573h;
        int i12 = abstractC5603eM3052b.f25572g;
        int i13 = ((i12 + 1) * i11) + 1 + abstractC5603eM3052b.f25574i;
        int i14 = abstractC5603eM3052b.f25571f;
        int i15 = abstractC5603eM3052b.f25568c;
        int i16 = abstractC5603eM3052b.f25566a;
        if (((i14 * i15) + i13) * i16 != bArr5.length) {
            return false;
        }
        C0076d c0076d = new C0076d(bArr5, i16, i11, i12, i14, abstractC5603eM3052b.f25575j, i15);
        byte[] bArr6 = (byte[]) c0076d.f178b;
        C5600b[] c5600bArr = (C5600b[]) c0076d.f179c;
        C5600b[] c5600bArr2 = (C5600b[]) c0076d.f180d;
        C4275b c4275bMo13113c = abstractC5603eM3052b.mo13113c(bArr6, bArr, bArr2, bArr3, bArr4);
        byte[] bArr7 = (byte[]) c4275bMo13113c.f21537c;
        long j11 = c4275bMo13113c.f21535a;
        int i17 = c4275bMo13113c.f21536b;
        c9809a.m19042I(3);
        c9809a.m19038E(0);
        c9809a.m19039F(j11);
        c9809a.m19037D(i17);
        byte[] bArrM11615W = new C4206c(14, abstractC5603eM3052b).m11615W(c5600bArr, bArr7, bArr, c9809a);
        c9809a.m19042I(2);
        c9809a.m19038E(0);
        c9809a.m19039F(j11);
        c9809a.m19037D(i17);
        C0179d c0179d = new C0179d(abstractC5603eM3052b, null, bArr);
        C9809a c9809a2 = new C9809a(16);
        C5600b c5600b = c5600bArr2[0];
        c9809a2.m19038E(0);
        c9809a2.m19039F(j11);
        byte[] bArrM426Q = c0179d.m426Q(i17, c5600b, bArrM11615W, bArr, c9809a2);
        int i18 = 1;
        while (true) {
            AbstractC5603e abstractC5603e = (AbstractC5603e) c0179d.f525d;
            if (i18 >= abstractC5603e.f25571f) {
                return Arrays.equals(bArr2, bArrM426Q);
            }
            int i19 = abstractC5603e.f25575j;
            int i21 = (int) (((long) ((1 << i19) - 1)) & j11);
            j11 >>>= i19;
            C5600b c5600b2 = c5600bArr2[i18];
            c9809a2.m19038E(i18);
            c9809a2.m19039F(j11);
            bArrM426Q = c0179d.m426Q(i21, c5600b2, bArrM426Q, bArr, c9809a2);
            i18++;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract byte[] mo13111a(C9809a c9809a, byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: b */
    public abstract byte[] mo13112b(byte[] bArr, C9809a c9809a, byte[] bArr2, byte[] bArr3);

    /* JADX INFO: renamed from: c */
    public abstract C4275b mo13113c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5);

    /* JADX INFO: renamed from: d */
    public abstract byte[] mo13114d(C9809a c9809a, byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: e */
    public abstract byte[] mo13115e(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4);

    /* JADX INFO: renamed from: f */
    public abstract byte[] mo13116f(C9809a c9809a, byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: g */
    public abstract void mo13117g(byte[] bArr);
}
