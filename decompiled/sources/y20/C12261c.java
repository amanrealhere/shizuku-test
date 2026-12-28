package y20;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: y20.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12261c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f46479c;

    /* JADX INFO: renamed from: d */
    public final byte[] f46480d;

    /* JADX INFO: renamed from: e */
    public final byte[] f46481e;

    /* JADX INFO: renamed from: f */
    public final byte[] f46482f;

    public C12261c(C12260b c12260b, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super((Object) c12260b, true);
        this.f46480d = AbstractC1064d.m2647h(bArr);
        this.f46481e = AbstractC1064d.m2647h(bArr2);
        this.f46482f = AbstractC1064d.m2647h(bArr3);
        this.f46479c = AbstractC1064d.m2647h(bArr4);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x017a  */
    /* JADX WARN: Code duplicated, block: B:62:0x017f  */
    /* JADX INFO: renamed from: a */
    public final byte[] m21794a() {
        int i11;
        byte[] bArr = this.f46479c;
        if (bArr != null && bArr.length != 0) {
            return AbstractC1064d.m2647h(bArr);
        }
        int i12 = ((C12260b) this.f220b).f46478b;
        int i13 = 1 << i12;
        byte b9 = AbstractC12259a.f46472a[i12];
        byte[] bArr2 = new byte[i13];
        byte[] bArr3 = new byte[i13];
        byte[] bArr4 = this.f46480d;
        if (AbstractC12259a.m21793c(bArr2, i12, b9, bArr4, bArr4.length) == 0) {
            throw new IllegalStateException("unable to decode f");
        }
        byte[] bArr5 = this.f46481e;
        if (AbstractC12259a.m21793c(bArr3, i12, b9, bArr5, bArr5.length) == 0) {
            throw new IllegalStateException("unable to decode g");
        }
        short[] sArr = new short[i13];
        short[] sArr2 = new short[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            byte b11 = bArr2[i14];
            sArr2[i14] = (short) (b11 + ((-(b11 >>> 31)) & 12289));
            byte b12 = bArr3[i14];
            sArr[i14] = (short) (b12 + (12289 & (-(b12 >>> 31))));
        }
        AbstractC12259a.m21791a(sArr, i12);
        AbstractC12259a.m21791a(sArr2, i12);
        for (int i15 = 0; i15 < i13; i15++) {
            short s5 = sArr2[i15];
            if (s5 == 0) {
                throw new IllegalStateException("unable to recover public key: f not invertible mod q");
            }
            short s6 = sArr[i15];
            int iM21792b = AbstractC12259a.m21792b(s5, 10952);
            int iM21792b2 = AbstractC12259a.m21792b(iM21792b, iM21792b);
            int iM21792b3 = AbstractC12259a.m21792b(iM21792b2, iM21792b);
            int iM21792b4 = AbstractC12259a.m21792b(iM21792b3, iM21792b2);
            int iM21792b5 = AbstractC12259a.m21792b(iM21792b4, iM21792b4);
            int iM21792b6 = AbstractC12259a.m21792b(iM21792b5, iM21792b5);
            int iM21792b7 = AbstractC12259a.m21792b(iM21792b6, iM21792b6);
            int iM21792b8 = AbstractC12259a.m21792b(iM21792b7, iM21792b7);
            int iM21792b9 = AbstractC12259a.m21792b(iM21792b8, iM21792b8);
            int iM21792b10 = AbstractC12259a.m21792b(iM21792b9, iM21792b3);
            int iM21792b11 = AbstractC12259a.m21792b(iM21792b10, iM21792b9);
            int iM21792b12 = AbstractC12259a.m21792b(iM21792b11, iM21792b11);
            int iM21792b13 = AbstractC12259a.m21792b(AbstractC12259a.m21792b(iM21792b12, iM21792b12), iM21792b10);
            int iM21792b14 = AbstractC12259a.m21792b(iM21792b13, iM21792b13);
            int iM21792b15 = AbstractC12259a.m21792b(AbstractC12259a.m21792b(iM21792b14, iM21792b14), iM21792b11);
            sArr[i15] = (short) AbstractC12259a.m21792b(AbstractC12259a.m21792b(AbstractC12259a.m21792b(iM21792b15, iM21792b15), iM21792b), s6);
        }
        int i16 = 1;
        int i17 = i13;
        while (true) {
            short s11 = 65535;
            if (i17 <= 1) {
                break;
            }
            i17 >>= 1;
            int i18 = i16 << 1;
            int i19 = 0;
            int i21 = 0;
            while (i19 < i17) {
                int i22 = i21 + i16;
                short s12 = AbstractC12259a.f46474c[i17 + i19];
                int i23 = i21;
                while (i23 < i22) {
                    int i24 = sArr[i23] & s11;
                    int i25 = i23 + i16;
                    int i26 = sArr[i25] & s11;
                    short s13 = s11;
                    int i27 = (i24 + i26) - 12289;
                    sArr[i23] = (short) (i27 + ((-(i27 >>> 31)) & 12289));
                    int i28 = i24 - i26;
                    sArr[i25] = (short) AbstractC12259a.m21792b(i28 + ((-(i28 >>> 31)) & 12289), s12);
                    i23++;
                    s11 = s13;
                }
                i19++;
                i21 += i18;
            }
            i16 = i18;
        }
        int i29 = 4091;
        for (int i31 = i13; i31 > 1; i31 >>= 1) {
            i29 = (i29 + ((-(i29 & 1)) & 12289)) >>> 1;
        }
        for (int i32 = 0; i32 < i13; i32++) {
            sArr[i32] = (short) AbstractC12259a.m21792b(sArr[i32], i29);
        }
        int i33 = i13 * 14;
        int i34 = i33 / 8;
        int i35 = i34 + 1;
        byte[] bArr6 = new byte[i35];
        int i36 = 0;
        while (true) {
            if (i36 >= i13) {
                int i37 = (i33 + 7) >> 3;
                if (i37 > i34) {
                    break;
                }
                int i38 = 1;
                int i39 = 0;
                int i41 = 0;
                int i42 = 0;
                while (i39 < i13) {
                    i41 = (i41 << 14) | (sArr[i39] & 65535);
                    int i43 = i42 + 14;
                    while (i43 >= 8) {
                        i43 -= 8;
                        bArr6[i38] = (byte) (i41 >> i43);
                        i38++;
                    }
                    i39++;
                    i42 = i43;
                }
                if (i42 > 0) {
                    bArr6[i38] = (byte) (i41 << (8 - i42));
                }
                i11 = i37;
                if (i11 == i34) {
                    return AbstractC1064d.m2659t(1, i35, bArr6);
                }
                throw new IllegalStateException("public key encoding failed");
            }
            if ((sArr[i36] & 65535) >= 12289) {
                break;
            }
            i36++;
        }
        i11 = 0;
        if (i11 == i34) {
            return AbstractC1064d.m2659t(1, i35, bArr6);
        }
        throw new IllegalStateException("public key encoding failed");
    }
}
