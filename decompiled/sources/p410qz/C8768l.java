package p410qz;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import p334o2.C7783n;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qz.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C8768l extends AbstractC8792t {

    /* JADX INFO: renamed from: c */
    public static final C8735a f36672c = new C8735a(9, C8768l.class);

    /* JADX INFO: renamed from: d */
    public static final C8768l[] f36673d = new C8768l[17];

    /* JADX INFO: renamed from: e */
    public static final C8768l f36674e;

    /* JADX INFO: renamed from: f */
    public static final C8768l f36675f;

    /* JADX INFO: renamed from: s */
    public static final C8768l f36676s;

    /* JADX INFO: renamed from: a */
    public final byte[] f36677a;

    /* JADX INFO: renamed from: b */
    public final int f36678b;

    static {
        int i11 = 0;
        while (true) {
            C8768l[] c8768lArr = f36673d;
            if (i11 >= 17) {
                f36674e = c8768lArr[0];
                f36675f = c8768lArr[1];
                f36676s = c8768lArr[3];
                return;
            }
            c8768lArr[i11] = new C8768l(i11);
            i11++;
        }
    }

    public C8768l(int i11) {
        this.f36677a = BigInteger.valueOf(i11).toByteArray();
        this.f36678b = 0;
    }

    /* JADX INFO: renamed from: B */
    public static C8768l m17994B(Object obj) {
        if (obj == null || (obj instanceof C8768l)) {
            return (C8768l) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
        }
        try {
            return (C8768l) f36672c.m2702L0((byte[]) obj);
        } catch (Exception e2) {
            throw new IllegalArgumentException(AbstractC8471a.m17548i(e2, new StringBuilder("encoding error in getInstance: ")));
        }
    }

    /* JADX INFO: renamed from: G */
    public static int m17995G(int i11, int i12, byte[] bArr) {
        int length = bArr.length;
        int iMax = Math.max(i11, length - 4);
        int i13 = i12 & bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length) {
                return i13;
            }
            i13 = (i13 << 8) | (bArr[iMax] & 255);
        }
    }

    /* JADX INFO: renamed from: I */
    public static boolean m17996I(byte[] bArr) {
        int length = bArr.length;
        if (length != 0) {
            return (length == 1 || bArr[0] != (bArr[1] >> 7) || AbstractC1068h.m2669c("org.bouncycastle.asn1.allow_unsafe_integer")) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: K */
    public static C8768l m17997K(int i11) {
        return (((long) i11) < 0 || i11 >= 17) ? new C8768l(i11) : f36673d[i11];
    }

    /* JADX INFO: renamed from: C */
    public final BigInteger m17998C() {
        return new BigInteger(1, this.f36677a);
    }

    /* JADX INFO: renamed from: D */
    public final BigInteger m17999D() {
        return new BigInteger(this.f36677a);
    }

    /* JADX INFO: renamed from: E */
    public final boolean m18000E(int i11) {
        byte[] bArr = this.f36677a;
        int length = bArr.length;
        int i12 = this.f36678b;
        return length - i12 <= 4 && m17995G(i12, -1, bArr) == i11;
    }

    /* JADX INFO: renamed from: F */
    public final int m18001F() {
        byte[] bArr = this.f36677a;
        int length = bArr.length;
        int i11 = this.f36678b;
        int i12 = length - i11;
        if (i12 > 4 || (i12 == 4 && (bArr[i11] & 128) != 0)) {
            throw new ArithmeticException("ASN.1 Integer out of positive int range");
        }
        return m17995G(i11, ScoverState.TYPE_NFC_SMART_COVER, bArr);
    }

    /* JADX INFO: renamed from: H */
    public final int m18002H() {
        byte[] bArr = this.f36677a;
        int length = bArr.length;
        int i11 = this.f36678b;
        if (length - i11 <= 4) {
            return m17995G(i11, -1, bArr);
        }
        throw new ArithmeticException("ASN.1 Integer out of int range");
    }

    /* JADX INFO: renamed from: J */
    public final long m18003J() {
        byte[] bArr = this.f36677a;
        int length = bArr.length;
        int i11 = this.f36678b;
        if (length - i11 > 8) {
            throw new ArithmeticException("ASN.1 Integer out of long range");
        }
        int length2 = bArr.length;
        int iMax = Math.max(i11, length2 - 8);
        long j11 = bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length2) {
                return j11;
            }
            j11 = (j11 << 8) | ((long) (bArr[iMax] & 255));
        }
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f36677a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (abstractC8792t instanceof C8768l) {
            return Arrays.equals(this.f36677a, ((C8768l) abstractC8792t).f36677a);
        }
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16465H(2, z9, this.f36677a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    public final String toString() {
        return m17999D().toString();
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(this.f36677a.length, z9);
    }

    public C8768l(long j11) {
        this.f36677a = BigInteger.valueOf(j11).toByteArray();
        this.f36678b = 0;
    }

    public C8768l(BigInteger bigInteger) {
        this.f36677a = bigInteger.toByteArray();
        this.f36678b = 0;
    }

    public C8768l(byte[] bArr) {
        if (m17996I(bArr)) {
            throw new IllegalArgumentException("malformed integer");
        }
        this.f36677a = bArr;
        int length = bArr.length - 1;
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            if (bArr[i11] != (bArr[i12] >> 7)) {
                break;
            } else {
                i11 = i12;
            }
        }
        this.f36678b = i11;
    }
}
