package c10;

import b50.AbstractC1068h;
import h00.InterfaceC5238g;
import java.math.BigInteger;

/* JADX INFO: renamed from: c10.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C1357j implements InterfaceC5238g {

    /* JADX INFO: renamed from: a */
    public final BigInteger f5534a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f5535b;

    /* JADX INFO: renamed from: c */
    public final BigInteger f5536c;

    /* JADX INFO: renamed from: d */
    public final BigInteger f5537d;

    /* JADX INFO: renamed from: e */
    public final int f5538e;

    /* JADX INFO: renamed from: f */
    public final int f5539f;

    /* JADX INFO: renamed from: s */
    public final C1366m f5540s;

    public C1357j(int i11, BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, null, (i11 != 0 && i11 < 160) ? i11 : 160, i11, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1357j)) {
            return false;
        }
        C1357j c1357j = (C1357j) obj;
        BigInteger bigInteger = c1357j.f5536c;
        BigInteger bigInteger2 = this.f5536c;
        if (bigInteger2 != null) {
            if (!bigInteger2.equals(bigInteger)) {
                return false;
            }
        } else if (bigInteger != null) {
            return false;
        }
        return c1357j.f5535b.equals(this.f5535b) && c1357j.f5534a.equals(this.f5534a);
    }

    public final int hashCode() {
        int iHashCode = this.f5535b.hashCode() ^ this.f5534a.hashCode();
        BigInteger bigInteger = this.f5536c;
        return (bigInteger != null ? bigInteger.hashCode() : 0) ^ iHashCode;
    }

    public C1357j(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i11, int i12, BigInteger bigInteger4, C1366m c1366m) {
        if (i12 != 0) {
            if (i12 >= bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must be less than bitlength(p)");
            }
            if (i12 < i11) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        if (i11 >= bigInteger.bitLength() && !AbstractC1068h.m2669c("org.bouncycastle.dh.allow_unsafe_p_value")) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
        this.f5534a = bigInteger2;
        this.f5535b = bigInteger;
        this.f5536c = bigInteger3;
        this.f5538e = i11;
        this.f5539f = i12;
        this.f5537d = bigInteger4;
        this.f5540s = c1366m;
    }
}
