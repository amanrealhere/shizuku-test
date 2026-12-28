package g30;

import a10.C0009b;
import a30.AbstractC0084a;
import b50.AbstractC1064d;
import l00.C6483e0;
import l00.C6489h0;
import p115e8.C4208e;
import p403qr.C8642l;

/* JADX INFO: renamed from: g30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5045c extends AbstractC0084a {

    /* JADX INFO: renamed from: H */
    public final byte[] f23766H;

    /* JADX INFO: renamed from: L */
    public final int f23767L;

    /* JADX INFO: renamed from: c */
    public final byte[] f23768c;

    /* JADX INFO: renamed from: d */
    public final byte[] f23769d;

    /* JADX INFO: renamed from: e */
    public final byte[] f23770e;

    /* JADX INFO: renamed from: f */
    public final byte[] f23771f;

    /* JADX INFO: renamed from: s */
    public final byte[] f23772s;

    public C5045c(C5044b c5044b, byte[] bArr, C5046d c5046d) {
        C5045c c5045c;
        int i11;
        super((Object) c5044b, true);
        C5043a c5043a = c5044b.f23765b;
        if (bArr.length == 64) {
            byte[] bArrM2659t = AbstractC1064d.m2659t(0, 32, bArr);
            byte[] bArrM2659t2 = AbstractC1064d.m2659t(32, bArr.length, bArr);
            C5043a c5043a2 = (C5043a) c5043a.f23755a.f21324b;
            int i12 = c5043a2.f23756b;
            int i13 = c5043a2.f23757c;
            C8642l c8642l = new C8642l(i12);
            C0009b[] c0009bArr = (C0009b[]) c8642l.f36396b;
            C8642l c8642l2 = new C8642l(i12);
            C0009b[] c0009bArr2 = (C0009b[]) c8642l2.f36396b;
            byte[] bArr2 = new byte[64];
            byte[] bArrM2639a = AbstractC1064d.m2639a(bArrM2659t, (byte) i12);
            C6483e0 c6483e0 = new C6483e0(512);
            c6483e0.m14448k(0, bArrM2639a.length, bArrM2639a);
            c6483e0.mo11225c(0, bArr2);
            C8642l[] c8642lArr = new C8642l[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                c8642lArr[i14] = new C8642l(i12);
            }
            C6489h0 c6489h0 = new C6489h0(128);
            byte[] bArr3 = new byte[506];
            int i15 = 0;
            while (i15 < i12) {
                C8642l[] c8642lArr2 = c8642lArr;
                int i16 = 0;
                while (i16 < i12) {
                    c6489h0.reset();
                    C0009b[] c0009bArr3 = c0009bArr2;
                    C0009b[] c0009bArr4 = c0009bArr;
                    c6489h0.m14448k(0, 32, bArr2);
                    c6489h0.mo11226d((byte) i16);
                    c6489h0.mo11226d((byte) i15);
                    int i17 = 504;
                    c6489h0.mo14405r(0, 504, bArr3);
                    C0009b c0009b = ((C0009b[]) c8642lArr2[i15].f36396b)[i16];
                    int i18 = i16;
                    int i19 = i15;
                    int iM11647a0 = C4208e.m11647a0(c0009b, 0, 256, bArr3, 504);
                    for (int i21 = 256; iM11647a0 < i21; i21 = 256) {
                        int i22 = i17 % 3;
                        for (int i23 = 0; i23 < i22; i23++) {
                            bArr3[i23] = bArr3[(i17 - i22) + i23];
                        }
                        c6489h0.mo14405r(i22, 336, bArr3);
                        i17 = i22 + 168;
                        iM11647a0 += C4208e.m11647a0(((C0009b[]) c8642lArr2[i19].f36396b)[i18], iM11647a0, 256 - iM11647a0, bArr3, i17);
                    }
                    i16 = i18 + 1;
                    c0009bArr2 = c0009bArr3;
                    c0009bArr = c0009bArr4;
                    i15 = i19;
                }
                i15++;
                c8642lArr = c8642lArr2;
            }
            C8642l[] c8642lArr3 = c8642lArr;
            C0009b[] c0009bArr5 = c0009bArr2;
            C0009b[] c0009bArr6 = c0009bArr;
            C6489h0 c6489h1 = new C6489h0(256);
            if (c5043a2.f23758d == 2) {
                int i24 = 0;
                byte b9 = 0;
                while (i24 < i12) {
                    c0009bArr6[i24].m53x(b9, c6489h1, bArr2);
                    i24++;
                    b9 = (byte) (b9 + 1);
                }
                int i25 = 0;
                while (i25 < i12) {
                    c0009bArr5[i25].m53x(b9, c6489h1, bArr2);
                    i25++;
                    b9 = (byte) (b9 + 1);
                }
            } else {
                int i26 = 0;
                byte b11 = 0;
                while (i26 < i12) {
                    c0009bArr6[i26].m54y(b11, c6489h1, bArr2);
                    i26++;
                    b11 = (byte) (b11 + 1);
                }
                int i27 = 0;
                while (i27 < i12) {
                    c0009bArr5[i27].m54y(b11, c6489h1, bArr2);
                    i27++;
                    b11 = (byte) (b11 + 1);
                }
            }
            c8642l.m17797R();
            c8642l2.m17797R();
            C8642l c8642l3 = new C8642l(i12);
            C0009b[] c0009bArr7 = (C0009b[]) c8642l3.f36396b;
            int i28 = 0;
            while (i28 < i12) {
                C0009b c0009b2 = c0009bArr7[i28];
                C8642l c8642l4 = c8642lArr3[i28];
                int i29 = i28;
                short[] sArr = new short[256];
                C0009b c0009b3 = ((C0009b[]) c8642l4.f36396b)[0];
                C0009b c0009b4 = c0009bArr6[0];
                for (int i31 = 0; i31 < 64; i31++) {
                    short[] sArr2 = (short[]) c0009b2.f33b;
                    int i32 = i31 * 4;
                    short[] sArr3 = (short[]) c0009b3.f33b;
                    short s5 = sArr3[i32];
                    int i33 = i32 + 1;
                    short s6 = sArr3[i33];
                    short[] sArr4 = (short[]) c0009b4.f33b;
                    short s11 = sArr4[i32];
                    short s12 = sArr4[i33];
                    int i34 = i31 + 64;
                    short[] sArr5 = AbstractC5047e.f23775a;
                    AbstractC5047e.m12519a(sArr2, i32, s5, s6, s11, s12, sArr5[i34]);
                    short[] sArr6 = (short[]) c0009b2.f33b;
                    int i35 = i32 + 2;
                    short[] sArr7 = (short[]) c0009b3.f33b;
                    short s13 = sArr7[i35];
                    int i36 = i32 + 3;
                    short s14 = sArr7[i36];
                    short[] sArr8 = (short[]) c0009b4.f33b;
                    AbstractC5047e.m12519a(sArr6, i35, s13, s14, sArr8[i35], sArr8[i36], (short) (sArr5[i34] * (-1)));
                }
                int i37 = 1;
                while (i37 < i12) {
                    C0009b c0009b5 = ((C0009b[]) c8642l4.f36396b)[i37];
                    C0009b c0009b6 = c0009bArr6[i37];
                    int i38 = i37;
                    for (int i39 = 0; i39 < 64; i39++) {
                        int i41 = i39 * 4;
                        short[] sArr9 = (short[]) c0009b5.f33b;
                        short s15 = sArr9[i41];
                        int i42 = i41 + 1;
                        short s16 = sArr9[i42];
                        short[] sArr10 = (short[]) c0009b6.f33b;
                        short s17 = sArr10[i41];
                        short s18 = sArr10[i42];
                        int i43 = i39 + 64;
                        short[] sArr11 = AbstractC5047e.f23775a;
                        AbstractC5047e.m12519a(sArr, i41, s15, s16, s17, s18, sArr11[i43]);
                        int i44 = i41 + 2;
                        short[] sArr12 = (short[]) c0009b5.f33b;
                        short s19 = sArr12[i44];
                        int i45 = i41 + 3;
                        short s21 = sArr12[i45];
                        short[] sArr13 = (short[]) c0009b6.f33b;
                        AbstractC5047e.m12519a(sArr, i44, s19, s21, sArr13[i44], sArr13[i45], (short) (sArr11[i43] * (-1)));
                    }
                    for (int i46 = 0; i46 < 256; i46++) {
                        short[] sArr14 = (short[]) c0009b2.f33b;
                        sArr14[i46] = (short) (sArr14[i46] + sArr[i46]);
                    }
                    c0009b2.getClass();
                    i37 = i38 + 1;
                }
                c0009b2.m27L();
                short[] sArr15 = (short[]) c0009bArr7[i29].f33b;
                for (int i47 = 0; i47 < 256; i47++) {
                    sArr15[i47] = AbstractC5047e.m12520b(sArr15[i47] * 1353);
                }
                i28 = i29 + 1;
            }
            for (int i48 = 0; i48 < c0009bArr7.length; i48++) {
                C0009b c0009b7 = c0009bArr7[i48];
                C0009b c0009b8 = c0009bArr5[i48];
                for (int i49 = 0; i49 < 256; i49++) {
                    short[] sArr16 = (short[]) c0009b7.f33b;
                    sArr16[i49] = (short) (sArr16[i49] + ((short[]) c0009b8.f33b)[i49]);
                }
                c0009b7.getClass();
            }
            for (C0009b c0009b9 : c0009bArr7) {
                c0009b9.m27L();
            }
            byte[] bArr4 = new byte[c5043a2.f23759e];
            c8642l3.m17798S(bArr4);
            System.arraycopy(bArr2, 0, bArr4, i13, 32);
            byte[] bArr5 = new byte[i13];
            c8642l.m17798S(bArr5);
            byte[][] bArr6 = {bArr4, bArr5};
            int i51 = c5043a.f23760f;
            byte[] bArr7 = new byte[i51];
            System.arraycopy(bArr6[1], 0, bArr7, 0, i51);
            byte[] bArr8 = new byte[32];
            byte[] bArr9 = bArr6[0];
            int length = bArr9.length;
            C6483e0 c6483e1 = new C6483e0(256);
            c6483e1.m14448k(0, length, bArr9);
            c6483e1.mo11225c(0, bArr8);
            int i52 = c5043a.f23759e;
            byte[] bArr10 = new byte[i52];
            System.arraycopy(bArr6[0], 0, bArr10, 0, i52);
            int i53 = i52 - 32;
            byte[][] bArr11 = {AbstractC1064d.m2659t(0, i53, bArr10), AbstractC1064d.m2659t(i53, i52, bArr10), bArr7, bArr8, bArrM2659t2, AbstractC1064d.m2652m(bArrM2659t, bArrM2659t2)};
            i11 = 2;
            c5045c = this;
            c5045c.f23768c = bArr11[2];
            c5045c.f23769d = bArr11[3];
            c5045c.f23770e = bArr11[4];
            c5045c.f23771f = bArr11[0];
            c5045c.f23772s = bArr11[1];
            c5045c.f23766H = bArr11[5];
        } else {
            c5045c = this;
            i11 = 2;
            int i54 = c5043a.f23760f;
            int i55 = c5043a.f23759e;
            c5045c.f23768c = AbstractC1064d.m2659t(0, i54, bArr);
            int i56 = c5043a.f23760f;
            c5045c.f23771f = AbstractC1064d.m2659t(i56, (i56 + i55) - 32, bArr);
            int i57 = (i55 - 32) + i56;
            int i58 = i57 + 32;
            c5045c.f23772s = AbstractC1064d.m2659t(i57, i58, bArr);
            int i59 = i57 + 64;
            c5045c.f23769d = AbstractC1064d.m2659t(i58, i59, bArr);
            c5045c.f23770e = AbstractC1064d.m2659t(i59, i57 + 96, bArr);
            c5045c.f23766H = null;
        }
        C5043a c5043a3 = ((C5044b) c5045c.f220b).f23765b;
        byte[] encoded = c5045c.getEncoded();
        int i60 = c5043a3.f23756b;
        int i61 = i60 * 384;
        int i62 = i60 * 768;
        if (i62 + 96 != encoded.length) {
            throw new IllegalArgumentException("'encoding' has invalid length");
        }
        byte[] bArr12 = new byte[32];
        C6483e0 c6483e2 = new C6483e0(256);
        c6483e2.m14448k(i61, i61 + 32, encoded);
        c6483e2.mo11225c(0, bArr12);
        if (!AbstractC1064d.m2656q(bArr12, 32, 0, encoded, i62 + 32)) {
            throw new IllegalArgumentException("'encoding' fails hash check");
        }
        if (c5046d != null && (!AbstractC1064d.m2657r(c5045c.f23771f, c5046d.f23773c) || !AbstractC1064d.m2657r(c5045c.f23772s, c5046d.f23774d))) {
            throw new IllegalArgumentException("passed in public key does not match private values");
        }
        c5045c.f23767L = c5045c.f23766H == null ? i11 : 0;
    }

    public final byte[] getEncoded() {
        return AbstractC1064d.m2655p(new byte[][]{this.f23768c, this.f23771f, this.f23772s, this.f23769d, this.f23770e});
    }
}
