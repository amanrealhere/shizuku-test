package j10;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.math.BigInteger;

/* JADX INFO: renamed from: j10.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5990f {

    /* JADX INFO: renamed from: a */
    public int f26838a;

    /* JADX INFO: renamed from: b */
    public final byte[] f26839b;

    public C5990f(int i11, byte[] bArr) {
        this.f26838a = i11;
        this.f26839b = bArr;
    }

    /* JADX INFO: renamed from: a */
    public BigInteger m13701a() {
        int iM13704d = m13704d();
        if (iM13704d >= 0) {
            byte[] bArr = this.f26839b;
            int length = bArr.length;
            int i11 = this.f26838a;
            if (iM13704d <= length - i11) {
                int i12 = iM13704d + i11;
                this.f26838a = i12;
                return new BigInteger(1, AbstractC1064d.m2659t(i11, i12, bArr));
            }
        }
        throw new IllegalArgumentException("not enough data for big num");
    }

    /* JADX INFO: renamed from: b */
    public byte[] m13702b() {
        int iM13704d = m13704d();
        if (iM13704d == 0) {
            return new byte[0];
        }
        if (iM13704d >= 0) {
            byte[] bArr = this.f26839b;
            int length = bArr.length;
            int i11 = this.f26838a;
            if (iM13704d <= length - i11) {
                int i12 = iM13704d + i11;
                this.f26838a = i12;
                return AbstractC1064d.m2659t(i11, i12, bArr);
            }
        }
        throw new IllegalArgumentException("not enough data for block");
    }

    /* JADX INFO: renamed from: c */
    public String m13703c() {
        return AbstractC1071k.m2673a(m13702b());
    }

    /* JADX INFO: renamed from: d */
    public int m13704d() {
        int i11 = this.f26838a;
        byte[] bArr = this.f26839b;
        if (i11 > bArr.length - 4) {
            throw new IllegalArgumentException("4 bytes for U32 exceeds buffer.");
        }
        int iM2643d = AbstractC1064d.m2643d(i11, bArr);
        this.f26838a += 4;
        return iM2643d;
    }

    public C5990f(byte[] bArr, int i11) {
        switch (i11) {
            case 2:
                int length = bArr.length;
                if (length < 0) {
                    throw new IllegalArgumentException("end < start");
                }
                if (length > bArr.length) {
                    throw new IllegalArgumentException("end > bytes.length");
                }
                this.f26839b = bArr;
                this.f26838a = length;
                return;
            default:
                this.f26838a = 0;
                this.f26839b = bArr;
                return;
        }
    }

    public C5990f(byte[] bArr, byte[] bArr2) {
        this.f26838a = 0;
        this.f26839b = bArr2;
        for (int i11 = 0; i11 != bArr.length; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                throw new IllegalArgumentException("magic-number incorrect");
            }
        }
        this.f26838a += bArr.length;
    }
}
