package p410qz;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C8795u extends AbstractC8792t {

    /* JADX INFO: renamed from: c */
    public static final C8735a f36725c = new C8735a(16, C8795u.class);

    /* JADX INFO: renamed from: d */
    public static final ConcurrentHashMap f36726d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final byte[] f36727a;

    /* JADX INFO: renamed from: b */
    public String f36728b = null;

    public C8795u(byte[] bArr) {
        this.f36727a = bArr;
    }

    /* JADX INFO: renamed from: B */
    public static C8795u m18035B(int i11, boolean z9, byte[] bArr) {
        C8795u c8795u = (C8795u) f36726d.get(new C8780p(bArr, i11));
        if (c8795u != null) {
            return c8795u;
        }
        if (!m18036D(i11, bArr)) {
            throw new IllegalArgumentException("invalid relative OID contents");
        }
        if (z9) {
            bArr = AbstractC1064d.m2659t(0, i11, bArr);
        }
        return new C8795u(bArr);
    }

    /* JADX INFO: renamed from: D */
    public static boolean m18036D(int i11, byte[] bArr) {
        if (AbstractC1068h.m2669c("org.bouncycastle.asn1.allow_wrong_oid_enc")) {
            return true;
        }
        if (i11 < 1) {
            return false;
        }
        boolean z9 = true;
        for (int i12 = 0; i12 < i11; i12++) {
            if (z9 && (bArr[i12] & 255) == 128) {
                return false;
            }
            z9 = (bArr[i12] & 128) == 0;
        }
        return z9;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m18037E(int i11, String str) {
        int length = str.length();
        int i12 = 0;
        while (true) {
            int i13 = length - 1;
            if (i13 < i11) {
                if (i12 == 0 || (i12 > 1 && str.charAt(length) == '0')) {
                    break;
                }
                return true;
            }
            char cCharAt = str.charAt(i13);
            if (cCharAt == '.') {
                if (i12 == 0 || (i12 > 1 && str.charAt(length) == '0')) {
                    break;
                }
                i12 = 0;
                length = i13;
            } else {
                if ('0' > cCharAt || cCharAt > '9') {
                    break;
                }
                i12++;
                length = i13;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    public static void m18038F(ByteArrayOutputStream byteArrayOutputStream, long j11) {
        byte[] bArr = new byte[9];
        int i11 = 8;
        bArr[8] = (byte) (((int) j11) & 127);
        while (j11 >= 128) {
            j11 >>= 7;
            i11--;
            bArr[i11] = (byte) (((int) j11) | 128);
        }
        byteArrayOutputStream.write(bArr, i11, 9 - i11);
    }

    /* JADX INFO: renamed from: G */
    public static void m18039G(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 6) / 7;
        byte[] bArr = new byte[iBitLength];
        int i11 = iBitLength - 1;
        for (int i12 = i11; i12 >= 0; i12--) {
            bArr[i12] = (byte) (bigInteger.intValue() | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i11] = (byte) (bArr[i11] & 127);
        byteArrayOutputStream.write(bArr, 0, iBitLength);
    }

    /* JADX INFO: renamed from: C */
    public final synchronized String m18040C() {
        try {
            if (this.f36728b == null) {
                byte[] bArr = this.f36727a;
                StringBuilder sb2 = new StringBuilder();
                boolean z9 = true;
                BigInteger bigIntegerShiftLeft = null;
                long j11 = 0;
                for (int i11 = 0; i11 != bArr.length; i11++) {
                    byte b9 = bArr[i11];
                    if (j11 <= 72057594037927808L) {
                        long j12 = j11 + ((long) (b9 & 127));
                        if ((b9 & 128) == 0) {
                            if (z9) {
                                z9 = false;
                            } else {
                                sb2.append('.');
                            }
                            sb2.append(j12);
                            j11 = 0;
                        } else {
                            j11 = j12 << 7;
                        }
                    } else {
                        if (bigIntegerShiftLeft == null) {
                            bigIntegerShiftLeft = BigInteger.valueOf(j11);
                        }
                        BigInteger bigIntegerOr = bigIntegerShiftLeft.or(BigInteger.valueOf(b9 & 127));
                        if ((b9 & 128) == 0) {
                            if (z9) {
                                z9 = false;
                            } else {
                                sb2.append('.');
                            }
                            sb2.append(bigIntegerOr);
                            bigIntegerShiftLeft = null;
                            j11 = 0;
                        } else {
                            bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                        }
                    }
                }
                this.f36728b = sb2.toString();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f36728b;
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f36727a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (this == abstractC8792t) {
            return true;
        }
        if (abstractC8792t instanceof C8795u) {
            return Arrays.equals(this.f36727a, ((C8795u) abstractC8792t).f36727a);
        }
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16465H(13, z9, this.f36727a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    public final String toString() {
        return m18040C();
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(this.f36727a.length, z9);
    }
}
