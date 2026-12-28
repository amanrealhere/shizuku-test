package q00;

import androidx.datastore.preferences.protobuf.C0371k;
import b50.AbstractC1062b;
import b50.AbstractC1064d;
import c10.C1372o;
import c10.C1381r;
import c50.AbstractC1559c;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import j10.AbstractC5985a;
import java.math.BigInteger;
import java.security.SecureRandom;
import l00.AbstractC6492j;
import l00.C6515z;

/* JADX INFO: renamed from: q00.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C8479i {

    /* JADX INFO: renamed from: h */
    public static final BigInteger f35960h;

    /* JADX INFO: renamed from: i */
    public static final BigInteger f35961i;

    /* JADX INFO: renamed from: a */
    public final AbstractC6492j f35962a;

    /* JADX INFO: renamed from: b */
    public int f35963b;

    /* JADX INFO: renamed from: c */
    public int f35964c;

    /* JADX INFO: renamed from: d */
    public int f35965d;

    /* JADX INFO: renamed from: e */
    public SecureRandom f35966e;

    /* JADX INFO: renamed from: f */
    public boolean f35967f;

    /* JADX INFO: renamed from: g */
    public int f35968g;

    static {
        BigInteger.valueOf(0L);
        f35960h = BigInteger.valueOf(1L);
        f35961i = BigInteger.valueOf(2L);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8479i() {
        this(new C6515z());
        int i11 = AbstractC5985a.f26833a;
    }

    /* JADX INFO: renamed from: b */
    public static void m17590b(byte[] bArr) {
        for (int length = bArr.length - 1; length >= 0; length--) {
            byte b9 = (byte) ((bArr[length] + 1) & ScoverState.TYPE_NFC_SMART_COVER);
            bArr[length] = b9;
            if (b9 != 0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C1372o m17591a() {
        BigInteger bigInteger;
        int i11;
        BigInteger bigIntegerSubtract;
        BigInteger bigIntegerModPow;
        BigInteger bit;
        int i12;
        BigInteger bigIntegerSubtract2;
        BigInteger bigIntegerModPow2;
        BigInteger bigIntegerModPow3;
        boolean z9 = this.f35967f;
        BigInteger bigInteger2 = f35961i;
        int i13 = 1;
        AbstractC6492j abstractC6492j = this.f35962a;
        int i14 = 0;
        BigInteger bigInteger3 = f35960h;
        if (!z9) {
            int i15 = 20;
            byte[] bArr = new byte[20];
            byte[] bArr2 = new byte[20];
            byte[] bArr3 = new byte[20];
            byte[] bArr4 = new byte[20];
            int i16 = this.f35963b;
            int i17 = (i16 - 1) / MOCRLang.GURMUKHI;
            int i18 = i16 / 8;
            byte[] bArr5 = new byte[i18];
            if (!(abstractC6492j instanceof C6515z)) {
                throw new IllegalStateException("can only use SHA-1 for generating FIPS 186-2 parameters");
            }
            loop5: while (true) {
                this.f35966e.nextBytes(bArr);
                abstractC6492j.mo11227e(0, i15, bArr);
                C6515z c6515z = (C6515z) abstractC6492j;
                c6515z.mo11225c(0, bArr2);
                System.arraycopy(bArr, 0, bArr3, 0, i15);
                m17590b(bArr3);
                abstractC6492j.mo11227e(0, i15, bArr3);
                c6515z.mo11225c(0, bArr3);
                for (int i19 = 0; i19 != i15; i19++) {
                    bArr4[i19] = (byte) (bArr2[i19] ^ bArr3[i19]);
                }
                bArr4[0] = (byte) (bArr4[0] | (-128));
                bArr4[19] = (byte) (bArr4[19] | 1);
                bigInteger = new BigInteger(1, bArr4);
                if (bigInteger.isProbablePrime(this.f35965d)) {
                    byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
                    m17590b(bArrM2647h);
                    i11 = 0;
                    while (i11 < 4096) {
                        int i21 = 1;
                        while (i21 <= i17) {
                            m17590b(bArrM2647h);
                            abstractC6492j.mo11227e(0, bArrM2647h.length, bArrM2647h);
                            c6515z.mo11225c(i18 - (i21 * 20), bArr5);
                            i21++;
                            bArr3 = bArr3;
                            bArr4 = bArr4;
                        }
                        byte[] bArr6 = bArr3;
                        byte[] bArr7 = bArr4;
                        int i22 = i18 - (i17 * 20);
                        m17590b(bArrM2647h);
                        abstractC6492j.mo11227e(0, bArrM2647h.length, bArrM2647h);
                        c6515z.mo11225c(0, bArr2);
                        System.arraycopy(bArr2, 20 - i22, bArr5, 0, i22);
                        bArr5[0] = (byte) (bArr5[0] | (-128));
                        BigInteger bigInteger4 = new BigInteger(1, bArr5);
                        bigIntegerSubtract = bigInteger4.subtract(bigInteger4.mod(bigInteger.shiftLeft(1)).subtract(bigInteger3));
                        if (bigIntegerSubtract.bitLength() == this.f35963b && bigIntegerSubtract.isProbablePrime(this.f35965d)) {
                            break loop5;
                        }
                        i11++;
                        bArr3 = bArr6;
                        bArr4 = bArr7;
                    }
                    i15 = 20;
                }
            }
            SecureRandom secureRandom = this.f35966e;
            BigInteger bigIntegerDivide = bigIntegerSubtract.subtract(bigInteger3).divide(bigInteger);
            BigInteger bigIntegerSubtract3 = bigIntegerSubtract.subtract(bigInteger2);
            do {
                bigIntegerModPow = AbstractC1062b.m2607e(bigInteger2, bigIntegerSubtract3, secureRandom).modPow(bigIntegerDivide, bigIntegerSubtract);
            } while (bigIntegerModPow.bitLength() <= 1);
            return new C1372o(bigIntegerSubtract, bigInteger, bigIntegerModPow, new C1381r(i11, 0, bArr));
        }
        int iMo11228i = abstractC6492j.mo11228i() * 8;
        int i23 = this.f35964c / 8;
        byte[] bArr8 = new byte[i23];
        int i24 = this.f35963b;
        int i25 = i24 - 1;
        int i26 = i25 / iMo11228i;
        int i27 = i25 % iMo11228i;
        int i28 = i24 / 8;
        byte[] bArr9 = new byte[i28];
        int iMo11228i2 = abstractC6492j.mo11228i();
        byte[] bArr10 = new byte[iMo11228i2];
        loop0: while (true) {
            this.f35966e.nextBytes(bArr8);
            abstractC6492j.mo11227e(i14, i23, bArr8);
            abstractC6492j.mo11225c(i14, bArr10);
            bit = new BigInteger(i13, bArr10).mod(bigInteger3.shiftLeft(this.f35964c - i13)).setBit(i14).setBit(this.f35964c - i13);
            if (bit.isProbablePrime(this.f35965d)) {
                byte[] bArrM2647h2 = AbstractC1064d.m2647h(bArr8);
                int i29 = this.f35963b * 4;
                i12 = i14;
                while (i12 < i29) {
                    int i31 = 1;
                    while (i31 <= i26) {
                        m17590b(bArrM2647h2);
                        abstractC6492j.mo11227e(0, bArrM2647h2.length, bArrM2647h2);
                        abstractC6492j.mo11225c(i28 - (i31 * iMo11228i2), bArr9);
                        i31++;
                        i28 = i28;
                        iMo11228i2 = iMo11228i2;
                    }
                    int i32 = i28;
                    int i33 = iMo11228i2;
                    int i34 = i32 - (i26 * i33);
                    m17590b(bArrM2647h2);
                    abstractC6492j.mo11227e(0, bArrM2647h2.length, bArrM2647h2);
                    abstractC6492j.mo11225c(0, bArr10);
                    System.arraycopy(bArr10, i33 - i34, bArr9, 0, i34);
                    bArr9[0] = (byte) (bArr9[0] | (-128));
                    BigInteger bigInteger5 = new BigInteger(1, bArr9);
                    bigIntegerSubtract2 = bigInteger5.subtract(bigInteger5.mod(bit.shiftLeft(1)).subtract(bigInteger3));
                    if (bigIntegerSubtract2.bitLength() == this.f35963b && bigIntegerSubtract2.isProbablePrime(this.f35965d)) {
                        break loop0;
                    }
                    i12++;
                    i28 = i32;
                    iMo11228i2 = i33;
                    i14 = 0;
                }
                i13 = 1;
            }
        }
        int i35 = this.f35968g;
        if (i35 >= 0) {
            BigInteger bigIntegerDivide2 = bigIntegerSubtract2.subtract(bigInteger3).divide(bit);
            byte[] bArrM3438c = AbstractC1559c.m3438c("6767656E");
            int length = bArrM3438c.length + i23;
            int i36 = length + 3;
            byte[] bArr11 = new byte[i36];
            int i37 = 0;
            System.arraycopy(bArr8, 0, bArr11, 0, i23);
            System.arraycopy(bArrM3438c, 0, bArr11, i23, bArrM3438c.length);
            bArr11[length] = (byte) i35;
            byte[] bArr12 = new byte[abstractC6492j.mo11228i()];
            int i38 = 1;
            while (true) {
                if (i38 >= 65536) {
                    bigIntegerModPow3 = null;
                    break;
                }
                m17590b(bArr11);
                abstractC6492j.mo11227e(i37, i36, bArr11);
                abstractC6492j.mo11225c(i37, bArr12);
                bigIntegerModPow3 = new BigInteger(1, bArr12).modPow(bigIntegerDivide2, bigIntegerSubtract2);
                if (bigIntegerModPow3.compareTo(bigInteger2) >= 0) {
                    break;
                }
                i38++;
                i37 = 0;
            }
            if (bigIntegerModPow3 != null) {
                return new C1372o(bigIntegerSubtract2, bit, bigIntegerModPow3, new C1381r(i12, 0, bArr8));
            }
        }
        SecureRandom secureRandom2 = this.f35966e;
        BigInteger bigIntegerDivide3 = bigIntegerSubtract2.subtract(bigInteger3).divide(bit);
        BigInteger bigIntegerSubtract4 = bigIntegerSubtract2.subtract(bigInteger2);
        do {
            bigIntegerModPow2 = AbstractC1062b.m2607e(bigInteger2, bigIntegerSubtract4, secureRandom2).modPow(bigIntegerDivide3, bigIntegerSubtract2);
        } while (bigIntegerModPow2.bitLength() <= 1);
        return new C1372o(bigIntegerSubtract2, bit, bigIntegerModPow2, new C1381r(i12, 0, bArr8));
    }

    /* JADX INFO: renamed from: c */
    public final void m17592c(int i11, int i12, SecureRandom secureRandom) {
        this.f35963b = i11;
        this.f35964c = i11 > 1024 ? 256 : MOCRLang.GURMUKHI;
        this.f35965d = i12;
        Math.max(i11 <= 1024 ? 40 : (((i11 - 1) / SpenSettingSelectionInfo.FIND_TYPE_FORMULA) * 8) + 48, (i12 + 1) / 2);
        this.f35966e = secureRandom;
        this.f35967f = false;
        this.f35968g = -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m17593d(C0371k c0371k) {
        int i11 = c0371k.f1675b;
        int i12 = c0371k.f1676c;
        if (i11 < 1024 || i11 > 3072 || i11 % SpenSettingSelectionInfo.FIND_TYPE_FORMULA != 0) {
            throw new IllegalArgumentException("L values must be between 1024 and 3072 and a multiple of 1024");
        }
        if (i11 == 1024 && i12 != 160) {
            throw new IllegalArgumentException("N must be 160 for L = 1024");
        }
        if (i11 == 2048 && i12 != 224 && i12 != 256) {
            throw new IllegalArgumentException("N must be 224 or 256 for L = 2048");
        }
        if (i11 == 3072 && i12 != 256) {
            throw new IllegalArgumentException("N must be 256 for L = 3072");
        }
        if (this.f35962a.mo11228i() * 8 < i12) {
            throw new IllegalStateException("Digest output size too small for value of N");
        }
        this.f35963b = i11;
        this.f35964c = i12;
        int i13 = c0371k.f1677d;
        this.f35965d = i13;
        Math.max(i11 <= 1024 ? 40 : (((i11 - 1) / SpenSettingSelectionInfo.FIND_TYPE_FORMULA) * 8) + 48, (i13 + 1) / 2);
        this.f35966e = (SecureRandom) c0371k.f1678e;
        this.f35967f = true;
        this.f35968g = -1;
    }

    public C8479i(AbstractC6492j abstractC6492j) {
        this.f35962a = abstractC6492j;
    }
}
