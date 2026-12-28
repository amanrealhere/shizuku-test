package c10;

import h00.InterfaceC5238g;
import java.math.BigInteger;

/* JADX INFO: renamed from: c10.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1370n0 implements InterfaceC5238g {

    /* JADX INFO: renamed from: a */
    public final BigInteger f5574a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f5575b;

    /* JADX INFO: renamed from: c */
    public final BigInteger f5576c;

    public C1370n0(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f5574a = bigInteger;
        this.f5575b = bigInteger2;
        this.f5576c = bigInteger3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1370n0)) {
            return false;
        }
        C1370n0 c1370n0 = (C1370n0) obj;
        return c1370n0.f5574a.equals(this.f5574a) && c1370n0.f5575b.equals(this.f5575b) && c1370n0.f5576c.equals(this.f5576c);
    }

    public final int hashCode() {
        return this.f5576c.hashCode() ^ (this.f5574a.hashCode() ^ this.f5575b.hashCode());
    }

    public C1370n0(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i11) {
        this.f5576c = bigInteger3;
        this.f5574a = bigInteger;
        this.f5575b = bigInteger2;
    }
}
