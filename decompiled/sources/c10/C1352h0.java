package c10;

import java.math.BigInteger;

/* JADX INFO: renamed from: c10.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1352h0 extends AbstractC1343e0 {

    /* JADX INFO: renamed from: c */
    public final BigInteger f5528c;

    public C1352h0(BigInteger bigInteger, C1346f0 c1346f0) {
        super(false, c1346f0);
        this.f5528c = bigInteger;
    }

    @Override // c10.AbstractC1343e0
    public final boolean equals(Object obj) {
        return (obj instanceof C1352h0) && ((C1352h0) obj).f5528c.equals(this.f5528c) && super.equals(obj);
    }

    @Override // c10.AbstractC1343e0
    public final int hashCode() {
        return super.hashCode() ^ this.f5528c.hashCode();
    }
}
