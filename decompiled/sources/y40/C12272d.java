package y40;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import java.lang.reflect.Array;
import l00.AbstractC6502o;
import p578y9.AbstractC12650td;
import p578y9.AbstractC12668ud;

/* JADX INFO: renamed from: y40.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12272d extends AbstractC0084a {

    /* JADX INFO: renamed from: H */
    public final short[][][] f46510H;

    /* JADX INFO: renamed from: L */
    public final short[][][] f46511L;

    /* JADX INFO: renamed from: M */
    public final short[][][] f46512M;

    /* JADX INFO: renamed from: Q */
    public final short[][][] f46513Q;

    /* JADX INFO: renamed from: V1 */
    public final byte[] f46514V1;

    /* JADX INFO: renamed from: X */
    public final short[][][] f46515X;

    /* JADX INFO: renamed from: Y */
    public final short[][][] f46516Y;

    /* JADX INFO: renamed from: Z */
    public final short[][][] f46517Z;

    /* JADX INFO: renamed from: c */
    public final byte[] f46518c;

    /* JADX INFO: renamed from: d */
    public final short[][] f46519d;

    /* JADX INFO: renamed from: e */
    public final short[][] f46520e;

    /* JADX INFO: renamed from: f */
    public final short[][] f46521f;

    /* JADX INFO: renamed from: h2 */
    public final byte[] f46522h2;

    /* JADX INFO: renamed from: s */
    public final short[][] f46523s;

    public C12272d(C12271c c12271c, byte[] bArr) {
        super(true, c12271c);
        AbstractC6502o abstractC6502o = c12271c.f46508f;
        int i11 = c12271c.f46505c;
        int i12 = c12271c.f46504b;
        int i13 = c12271c.f46503a;
        EnumC12274f enumC12274f = c12271c.f46509s;
        EnumC12274f enumC12274f2 = EnumC12274f.COMPRESSED;
        Class cls = Short.TYPE;
        int i14 = 0;
        if (enumC12274f != enumC12274f2) {
            short[][] sArr = (short[][]) Array.newInstance((Class<?>) cls, i12, i11);
            this.f46519d = sArr;
            short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) cls, i13, i12);
            this.f46520e = sArr2;
            short[][] sArr3 = (short[][]) Array.newInstance((Class<?>) cls, i13, i11);
            this.f46523s = sArr3;
            short[][] sArr4 = (short[][]) Array.newInstance((Class<?>) cls, i12, i11);
            this.f46521f = sArr4;
            short[][][] sArr5 = (short[][][]) Array.newInstance((Class<?>) cls, i12, i13, i13);
            this.f46510H = sArr5;
            short[][][] sArr6 = (short[][][]) Array.newInstance((Class<?>) cls, i12, i13, i12);
            this.f46511L = sArr6;
            short[][][] sArr7 = (short[][][]) Array.newInstance((Class<?>) cls, i11, i13, i13);
            this.f46512M = sArr7;
            short[][][] sArr8 = (short[][][]) Array.newInstance((Class<?>) cls, i11, i13, i12);
            this.f46513Q = sArr8;
            short[][][] sArr9 = (short[][][]) Array.newInstance((Class<?>) cls, i11, i13, i11);
            this.f46515X = sArr9;
            short[][][] sArr10 = (short[][][]) Array.newInstance((Class<?>) cls, i11, i12, i12);
            this.f46516Y = sArr10;
            short[][][] sArr11 = (short[][][]) Array.newInstance((Class<?>) cls, i11, i12, i11);
            this.f46517Z = sArr11;
            this.f46514V1 = null;
            byte[] bArrM2659t = AbstractC1064d.m2659t(0, 32, bArr);
            this.f46518c = bArrM2659t;
            int length = bArrM2659t.length;
            int iM22189g = AbstractC12668ud.m22189g(sArr, bArr, length) + length;
            int iM22189g2 = AbstractC12668ud.m22189g(sArr2, bArr, iM22189g) + iM22189g;
            int iM22189g3 = AbstractC12668ud.m22189g(sArr3, bArr, iM22189g2) + iM22189g2;
            int iM22189g4 = AbstractC12668ud.m22189g(sArr4, bArr, iM22189g3) + iM22189g3;
            int iM22190h = AbstractC12668ud.m22190h(sArr5, bArr, iM22189g4, true) + iM22189g4;
            int iM22190h2 = AbstractC12668ud.m22190h(sArr6, bArr, iM22190h, false) + iM22190h;
            int iM22190h3 = AbstractC12668ud.m22190h(sArr7, bArr, iM22190h2, true) + iM22190h2;
            int iM22190h4 = AbstractC12668ud.m22190h(sArr8, bArr, iM22190h3, false) + iM22190h3;
            int iM22190h5 = AbstractC12668ud.m22190h(sArr9, bArr, iM22190h4, false) + iM22190h4;
            int iM22190h6 = AbstractC12668ud.m22190h(sArr10, bArr, iM22190h5, true) + iM22190h5;
            this.f46522h2 = AbstractC1064d.m2659t(AbstractC12668ud.m22190h(sArr11, bArr, iM22190h6, false) + iM22190h6, bArr.length, bArr);
            return;
        }
        byte[] bArrM2659t2 = AbstractC1064d.m2659t(0, 32, bArr);
        this.f46514V1 = bArrM2659t2;
        byte[] bArrM2659t3 = AbstractC1064d.m2659t(32, 64, bArr);
        this.f46518c = bArrM2659t3;
        byte[] bArrM2647h = AbstractC1064d.m2647h(bArrM2659t3);
        byte[] bArrM2647h2 = AbstractC1064d.m2647h(bArrM2659t2);
        C12270b c12270b = new C12270b(bArrM2647h, abstractC6502o);
        C12270b c12270b2 = new C12270b(bArrM2647h2, abstractC6502o);
        short[][] sArrM22186d = AbstractC12668ud.m22186d(c12270b, i12, i11);
        short[][] sArrM22186d2 = AbstractC12668ud.m22186d(c12270b, i13, i12);
        short[][] sArrM22186d3 = AbstractC12668ud.m22186d(c12270b, i13, i11);
        short[][] sArrM22186d4 = AbstractC12668ud.m22186d(c12270b, i12, i11);
        short[][] sArrM22169a = AbstractC12650td.m22169a(AbstractC12650td.m22171c(sArrM22186d2, sArrM22186d4), sArrM22186d3);
        short[][][] sArrM22185c = AbstractC12668ud.m22185c(c12270b2, i12, i13, i13, true);
        short[][][] sArrM22185c2 = AbstractC12668ud.m22185c(c12270b2, i12, i13, i12, false);
        short[][][] sArrM22185c3 = AbstractC12668ud.m22185c(c12270b2, i11, i13, i13, true);
        short[][][] sArrM22185c4 = AbstractC12668ud.m22185c(c12270b2, i11, i13, i12, false);
        short[][][] sArrM22185c5 = AbstractC12668ud.m22185c(c12270b2, i11, i13, i11, false);
        short[][][] sArrM22185c6 = AbstractC12668ud.m22185c(c12270b2, i11, i12, i12, true);
        short[][][] sArrM22185c7 = AbstractC12668ud.m22185c(c12270b2, i11, i12, i11, false);
        short[][][] sArrM22172d = AbstractC12650td.m22172d(sArrM22186d, sArrM22185c3, sArrM22185c);
        short[][][] sArrM22172d2 = AbstractC12650td.m22172d(sArrM22186d, sArrM22185c4, sArrM22185c2);
        short[][][] sArrM22184b = AbstractC12668ud.m22184b(sArrM22172d);
        short[][][] sArr12 = new short[i12][][];
        while (i14 < i12) {
            short[][][] sArr13 = sArrM22185c3;
            short[][] sArrM22170b = AbstractC12650td.m22170b(sArrM22172d[i14]);
            sArr12[i14] = sArrM22170b;
            short[][] sArrM22171c = AbstractC12650td.m22171c(sArrM22170b, sArrM22186d2);
            sArr12[i14] = sArrM22171c;
            sArr12[i14] = AbstractC12650td.m22169a(sArrM22171c, sArrM22172d2[i14]);
            i14++;
            sArrM22185c4 = sArrM22185c4;
            sArrM22185c3 = sArr13;
        }
        short[][][] sArr14 = sArrM22185c3;
        short[][][] sArr15 = sArrM22185c4;
        short[][][] sArr16 = new short[i11][][];
        short[][][] sArr17 = new short[i11][][];
        short[][][] sArr18 = new short[i11][][];
        short[][][] sArr19 = new short[i11][][];
        short[][][] sArrM22184b2 = AbstractC12668ud.m22184b(sArr14);
        int i15 = 0;
        while (i15 < i11) {
            short[][][] sArr20 = sArr16;
            short[][] sArrM22170b2 = AbstractC12650td.m22170b(sArr14[i15]);
            short[][][] sArr21 = sArr19;
            short[][] sArrM22171c2 = AbstractC12650td.m22171c(sArrM22170b2, sArrM22186d2);
            sArr20[i15] = sArrM22171c2;
            short[][][] sArr22 = sArr12;
            sArr20[i15] = AbstractC12650td.m22169a(sArrM22171c2, sArr15[i15]);
            sArr17[i15] = AbstractC12650td.m22171c(sArrM22170b2, sArrM22169a);
            short[][] sArrM22169a2 = AbstractC12650td.m22169a(sArr17[i15], AbstractC12650td.m22171c(sArr15[i15], sArrM22186d4));
            sArr17[i15] = sArrM22169a2;
            sArr17[i15] = AbstractC12650td.m22169a(sArrM22169a2, sArrM22185c5[i15]);
            short[][] sArrM22169a3 = AbstractC12650td.m22169a(AbstractC12650td.m22171c(sArr14[i15], sArrM22186d2), sArr15[i15]);
            short[][] sArrM22173e = AbstractC12650td.m22173e(sArrM22186d2);
            short[][] sArrM22171c3 = AbstractC12650td.m22171c(sArrM22173e, sArrM22169a3);
            sArr18[i15] = sArrM22171c3;
            short[][] sArrM22169a4 = AbstractC12650td.m22169a(sArrM22171c3, sArrM22185c6[i15]);
            sArr18[i15] = sArrM22169a4;
            short[][] sArr23 = sArrM22186d;
            if (sArrM22169a4.length != sArrM22169a4[0].length) {
                throw new RuntimeException("Computation to upper triangular matrix is not possible!");
            }
            short[][] sArr24 = (short[][]) Array.newInstance((Class<?>) cls, sArrM22169a4.length, sArrM22169a4.length);
            int i16 = 0;
            while (i16 < sArrM22169a4.length) {
                sArr24[i16][i16] = sArrM22169a4[i16][i16];
                short[][] sArr25 = sArrM22169a4;
                int i17 = i16 + 1;
                while (i17 < sArr25[0].length) {
                    short[] sArr26 = sArr24[i16];
                    short s5 = sArr25[i16][i17];
                    short s6 = sArr25[i17][i16];
                    byte[][] bArr2 = AbstractC12269a.f46493a;
                    int i18 = i17;
                    sArr26[i18] = (short) (s5 ^ s6);
                    i17 = i18 + 1;
                }
                sArrM22169a4 = sArr25;
                i16 = i17;
            }
            sArr18[i15] = sArr24;
            sArr21[i15] = AbstractC12650td.m22171c(sArrM22173e, sArr17[i15]);
            sArr21[i15] = AbstractC12650td.m22169a(sArr21[i15], AbstractC12650td.m22171c(AbstractC12650td.m22173e(sArr15[i15]), sArrM22169a));
            short[][] sArrM22169a5 = AbstractC12650td.m22169a(sArr21[i15], AbstractC12650td.m22171c(AbstractC12650td.m22170b(sArrM22185c6[i15]), sArrM22186d4));
            sArr21[i15] = sArrM22169a5;
            sArr21[i15] = AbstractC12650td.m22169a(sArrM22169a5, sArrM22185c7[i15]);
            i15++;
            sArr19 = sArr21;
            sArr16 = sArr20;
            sArr12 = sArr22;
            sArrM22186d = sArr23;
        }
        C12272d c12272d = new C12272d(c12271c, bArrM2647h, sArrM22186d, sArrM22186d2, sArrM22186d4, sArrM22169a, sArrM22184b, sArr12, sArrM22184b2, sArr16, sArr17, sArr18, sArr19);
        this.f46522h2 = null;
        this.f46519d = c12272d.f46519d;
        this.f46520e = c12272d.f46520e;
        this.f46521f = c12272d.f46521f;
        this.f46523s = c12272d.f46523s;
        this.f46510H = c12272d.f46510H;
        this.f46511L = c12272d.f46511L;
        this.f46512M = c12272d.f46512M;
        this.f46513Q = c12272d.f46513Q;
        this.f46515X = c12272d.f46515X;
        this.f46516Y = c12272d.f46516Y;
        this.f46517Z = c12272d.f46517Z;
    }

    public C12272d(C12271c c12271c, byte[] bArr, short[][] sArr, short[][] sArr2, short[][] sArr3, short[][] sArr4, short[][][] sArr5, short[][][] sArr6, short[][][] sArr7, short[][][] sArr8, short[][][] sArr9, short[][][] sArr10, short[][][] sArr11) {
        super(true, c12271c);
        this.f46514V1 = null;
        this.f46522h2 = null;
        this.f46518c = (byte[]) bArr.clone();
        this.f46519d = AbstractC12668ud.m22183a(sArr);
        this.f46520e = AbstractC12668ud.m22183a(sArr2);
        this.f46521f = AbstractC12668ud.m22183a(sArr3);
        this.f46523s = AbstractC12668ud.m22183a(sArr4);
        this.f46510H = AbstractC12668ud.m22184b(sArr5);
        this.f46511L = AbstractC12668ud.m22184b(sArr6);
        this.f46512M = AbstractC12668ud.m22184b(sArr7);
        this.f46513Q = AbstractC12668ud.m22184b(sArr8);
        this.f46515X = AbstractC12668ud.m22184b(sArr9);
        this.f46516Y = AbstractC12668ud.m22184b(sArr10);
        this.f46517Z = AbstractC12668ud.m22184b(sArr11);
    }
}
