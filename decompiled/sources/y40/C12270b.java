package y40;

import b50.AbstractC1064d;
import c10.C1388t0;
import java.security.SecureRandom;
import l00.AbstractC6502o;
import o00.C7716a;

/* JADX INFO: renamed from: y40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12270b extends SecureRandom {

    /* JADX INFO: renamed from: a */
    public final byte[] f46495a;

    /* JADX INFO: renamed from: b */
    public final byte[] f46496b;

    public C12270b(byte[] bArr, AbstractC6502o abstractC6502o) {
        if (bArr.length >= 48) {
            byte[] bArr2 = new byte[48];
            System.arraycopy(bArr, 0, bArr2, 0, 48);
            byte[] bArr3 = new byte[32];
            this.f46495a = bArr3;
            byte[] bArr4 = new byte[16];
            this.f46496b = bArr4;
            m21806a(bArr2, bArr3, bArr4);
            return;
        }
        int length = 48 - bArr.length;
        int iMo11228i = abstractC6502o.mo11228i();
        abstractC6502o.mo11227e(0, bArr.length, bArr);
        byte[] bArrM2658s = new byte[iMo11228i];
        abstractC6502o.mo11225c(0, bArrM2658s);
        if (length != iMo11228i) {
            if (length < iMo11228i) {
                bArrM2658s = AbstractC1064d.m2658s(length, bArrM2658s);
            } else {
                byte[] bArrM2658s2 = AbstractC1064d.m2658s(iMo11228i, bArrM2658s);
                while (true) {
                    length -= iMo11228i;
                    if (length < iMo11228i) {
                        break;
                    }
                    abstractC6502o.mo11227e(0, iMo11228i, bArrM2658s);
                    bArrM2658s = new byte[iMo11228i];
                    abstractC6502o.mo11225c(0, bArrM2658s);
                    bArrM2658s2 = AbstractC1064d.m2652m(bArrM2658s2, bArrM2658s);
                }
                if (length > 0) {
                    abstractC6502o.mo11227e(0, iMo11228i, bArrM2658s);
                    byte[] bArr5 = new byte[iMo11228i];
                    abstractC6502o.mo11225c(0, bArr5);
                    int length2 = bArrM2658s2.length;
                    bArrM2658s = AbstractC1064d.m2658s(length2 + length, bArrM2658s2);
                    System.arraycopy(bArr5, 0, bArrM2658s, length2, length);
                } else {
                    bArrM2658s = bArrM2658s2;
                }
            }
        }
        byte[] bArr6 = new byte[48];
        System.arraycopy(AbstractC1064d.m2652m(bArr, bArrM2658s), 0, bArr6, 0, 48);
        byte[] bArr7 = new byte[32];
        this.f46495a = bArr7;
        byte[] bArr8 = new byte[16];
        this.f46496b = bArr8;
        m21806a(bArr6, bArr7, bArr8);
    }

    /* JADX INFO: renamed from: a */
    public static void m21806a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[48];
        for (int i11 = 0; i11 < 3; i11++) {
            for (int i12 = 15; i12 >= 0; i12--) {
                byte b9 = bArr3[i12];
                if ((b9 & 255) != 255) {
                    bArr3[i12] = (byte) (b9 + 1);
                    break;
                }
                bArr3[i12] = 0;
            }
            m21807b(i11 * 16, bArr2, bArr3, bArr4);
        }
        if (bArr != null) {
            for (int i13 = 0; i13 < 48; i13++) {
                bArr4[i13] = (byte) (bArr4[i13] ^ bArr[i13]);
            }
        }
        System.arraycopy(bArr4, 0, bArr2, 0, bArr2.length);
        System.arraycopy(bArr4, 32, bArr3, 0, bArr3.length);
    }

    /* JADX INFO: renamed from: b */
    public static void m21807b(int i11, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            C7716a c7716aM16260e = C7716a.m16260e();
            c7716aM16260e.mo11668a(true, new C1388t0(bArr));
            for (int i12 = 0; i12 != bArr2.length; i12 += 16) {
                c7716aM16260e.mo11674q(bArr2, bArr3, i12, i11 + i12);
            }
        } catch (Throwable th2) {
            throw new IllegalStateException("drbg failure: " + th2.getMessage(), th2);
        }
    }

    @Override // java.security.SecureRandom, java.util.Random
    public final void nextBytes(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int length = bArr.length;
        int i11 = 0;
        while (length > 0) {
            for (int i12 = 15; i12 >= 0; i12--) {
                byte[] bArr3 = this.f46496b;
                byte b9 = bArr3[i12];
                if ((b9 & 255) != 255) {
                    bArr3[i12] = (byte) (b9 + 1);
                    break;
                }
                bArr3[i12] = 0;
            }
            m21807b(0, this.f46495a, this.f46496b, bArr2);
            if (length > 15) {
                System.arraycopy(bArr2, 0, bArr, i11, 16);
                i11 += 16;
                length -= 16;
            } else {
                System.arraycopy(bArr2, 0, bArr, i11, length);
                length = 0;
            }
        }
        m21806a(null, this.f46495a, this.f46496b);
    }
}
