package cc;

import java.math.RoundingMode;
import java.util.Arrays;
import p474u9.AbstractC10286v6;
import p578y9.AbstractC12598qf;

/* JADX INFO: renamed from: cc.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1619a {

    /* JADX INFO: renamed from: a */
    public final String f6559a;

    /* JADX INFO: renamed from: b */
    public final char[] f6560b;

    /* JADX INFO: renamed from: c */
    public final int f6561c;

    /* JADX INFO: renamed from: d */
    public final int f6562d;

    /* JADX INFO: renamed from: e */
    public final int f6563e;

    /* JADX INFO: renamed from: f */
    public final int f6564f;

    /* JADX INFO: renamed from: g */
    public final byte[] f6565g;

    /* JADX INFO: renamed from: h */
    public final boolean[] f6566h;

    /* JADX INFO: renamed from: i */
    public final boolean f6567i;

    public C1619a(String str, char[] cArr, byte[] bArr, boolean z9) {
        str.getClass();
        this.f6559a = str;
        cArr.getClass();
        this.f6560b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            int iM19549b = AbstractC10286v6.m19549b(length);
            this.f6562d = iM19549b;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iM19549b);
            int i11 = 1 << (3 - iNumberOfTrailingZeros);
            this.f6563e = i11;
            this.f6564f = iM19549b >> iNumberOfTrailingZeros;
            this.f6561c = cArr.length - 1;
            this.f6565g = bArr;
            boolean[] zArr = new boolean[i11];
            for (int i12 = 0; i12 < this.f6564f; i12++) {
                int i13 = this.f6562d;
                RoundingMode roundingMode2 = RoundingMode.CEILING;
                zArr[AbstractC10286v6.m19548a(i12 * 8, i13)] = true;
            }
            this.f6566h = zArr;
            this.f6567i = z9;
        } catch (ArithmeticException e2) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m3468a(char c11) throws C1622d {
        if (c11 > 127) {
            throw new C1622d("Unrecognized character: 0x" + Integer.toHexString(c11));
        }
        byte b9 = this.f6565g[c11];
        if (b9 != -1) {
            return b9;
        }
        if (c11 <= ' ' || c11 == 127) {
            throw new C1622d("Unrecognized character: 0x" + Integer.toHexString(c11));
        }
        throw new C1622d("Unrecognized character: " + c11);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1619a)) {
            return false;
        }
        C1619a c1619a = (C1619a) obj;
        return this.f6567i == c1619a.f6567i && Arrays.equals(this.f6560b, c1619a.f6560b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f6560b) + (this.f6567i ? 1231 : 1237);
    }

    public final String toString() {
        return this.f6559a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1619a(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i11 = 0; i11 < cArr.length; i11++) {
            char c11 = cArr[i11];
            if (c11 < 128) {
                if (bArr[c11] == -1) {
                    bArr[c11] = (byte) i11;
                } else {
                    throw new IllegalArgumentException(AbstractC12598qf.m22132a("Duplicate character: %s", Character.valueOf(c11)));
                }
            } else {
                throw new IllegalArgumentException(AbstractC12598qf.m22132a("Non-ASCII character: %s", Character.valueOf(c11)));
            }
        }
        this(str, cArr, bArr, false);
    }
}
