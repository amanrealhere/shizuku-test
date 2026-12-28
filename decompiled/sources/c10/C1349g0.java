package c10;

import java.math.BigInteger;

/* JADX INFO: renamed from: c10.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1349g0 extends AbstractC1343e0 {

    /* JADX INFO: renamed from: c */
    public final BigInteger f5524c;

    public C1349g0(BigInteger bigInteger, C1346f0 c1346f0) {
        super(true, c1346f0);
        this.f5524c = bigInteger;
    }

    @Override // c10.AbstractC1343e0
    public final boolean equals(Object obj) {
        if ((obj instanceof C1349g0) && ((C1349g0) obj).f5524c.equals(this.f5524c)) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // c10.AbstractC1343e0
    public final int hashCode() {
        C1346f0 c1346f0 = this.f5514b;
        return super.hashCode() ^ c1346f0.f5518a.modPow(this.f5524c, c1346f0.f5519b).hashCode();
    }
}
