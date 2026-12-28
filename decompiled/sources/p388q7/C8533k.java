package p388q7;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: renamed from: q7.k */
/* JADX INFO: loaded from: classes.dex */
public final class C8533k extends AbstractC8527e {

    /* JADX INFO: renamed from: c */
    public final BigInteger f36111c;

    public C8533k(EnumC8531i enumC8531i, BigInteger bigInteger) {
        super(enumC8531i);
        Objects.requireNonNull(bigInteger);
        this.f36111c = bigInteger;
    }

    @Override // p388q7.AbstractC8527e
    public final boolean equals(Object obj) {
        if (obj instanceof C8533k) {
            C8533k c8533k = (C8533k) obj;
            if (super.equals(obj) && this.f36111c.equals(c8533k.f36111c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p388q7.AbstractC8527e
    public final int hashCode() {
        return this.f36111c.hashCode() ^ super.hashCode();
    }

    public final String toString() {
        return this.f36111c.toString();
    }
}
