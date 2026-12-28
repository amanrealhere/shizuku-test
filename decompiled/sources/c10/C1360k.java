package c10;

import java.math.BigInteger;

/* JADX INFO: renamed from: c10.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C1360k extends AbstractC1354i {

    /* JADX INFO: renamed from: c */
    public final BigInteger f5557c;

    public C1360k(BigInteger bigInteger, C1357j c1357j) {
        super(true, c1357j);
        this.f5557c = bigInteger;
    }

    @Override // c10.AbstractC1354i
    public final boolean equals(Object obj) {
        return (obj instanceof C1360k) && ((C1360k) obj).f5557c.equals(this.f5557c) && super.equals(obj);
    }

    @Override // c10.AbstractC1354i
    public final int hashCode() {
        C1357j c1357j = this.f5531b;
        return super.hashCode() ^ c1357j.f5534a.modPow(this.f5557c, c1357j.f5535b).hashCode();
    }
}
