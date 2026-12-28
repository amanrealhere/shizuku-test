package c10;

import h00.InterfaceC5238g;
import java.math.BigInteger;

/* JADX INFO: renamed from: c10.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C1372o implements InterfaceC5238g {

    /* JADX INFO: renamed from: a */
    public final BigInteger f5583a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f5584b;

    /* JADX INFO: renamed from: c */
    public final BigInteger f5585c;

    /* JADX INFO: renamed from: d */
    public final C1381r f5586d;

    public C1372o(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f5583a = bigInteger3;
        this.f5585c = bigInteger;
        this.f5584b = bigInteger2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1372o)) {
            return false;
        }
        C1372o c1372o = (C1372o) obj;
        return c1372o.f5585c.equals(this.f5585c) && c1372o.f5584b.equals(this.f5584b) && c1372o.f5583a.equals(this.f5583a);
    }

    public final int hashCode() {
        return this.f5583a.hashCode() ^ (this.f5585c.hashCode() ^ this.f5584b.hashCode());
    }

    public C1372o(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, C1381r c1381r) {
        this.f5583a = bigInteger3;
        this.f5585c = bigInteger;
        this.f5584b = bigInteger2;
        this.f5586d = c1381r;
    }
}
