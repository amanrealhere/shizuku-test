package h20;

import java.math.BigInteger;

/* JADX INFO: renamed from: h20.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5294k {

    /* JADX INFO: renamed from: a */
    public final BigInteger f24538a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f24539b;

    /* JADX INFO: renamed from: c */
    public final BigInteger f24540c;

    public C5294k(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f24538a = bigInteger;
        this.f24539b = bigInteger2;
        this.f24540c = bigInteger3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5294k) {
            C5294k c5294k = (C5294k) obj;
            if (this.f24540c.equals(c5294k.f24540c) && this.f24538a.equals(c5294k.f24538a) && this.f24539b.equals(c5294k.f24539b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f24539b.hashCode() ^ (this.f24540c.hashCode() ^ this.f24538a.hashCode());
    }
}
