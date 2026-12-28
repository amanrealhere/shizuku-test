package c10;

import h00.InterfaceC5238g;
import java.math.BigInteger;

/* JADX INFO: renamed from: c10.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1346f0 implements InterfaceC5238g {

    /* JADX INFO: renamed from: a */
    public final BigInteger f5518a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f5519b;

    /* JADX INFO: renamed from: c */
    public final int f5520c;

    public C1346f0(int i11, BigInteger bigInteger, BigInteger bigInteger2) {
        this.f5518a = bigInteger2;
        this.f5519b = bigInteger;
        this.f5520c = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1346f0)) {
            return false;
        }
        C1346f0 c1346f0 = (C1346f0) obj;
        return c1346f0.f5519b.equals(this.f5519b) && c1346f0.f5518a.equals(this.f5518a) && c1346f0.f5520c == this.f5520c;
    }

    public final int hashCode() {
        return (this.f5519b.hashCode() ^ this.f5518a.hashCode()) + this.f5520c;
    }
}
