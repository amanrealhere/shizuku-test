package c10;

import j20.InterfaceC5995a;
import java.math.BigInteger;

/* JADX INFO: renamed from: c10.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C1399x extends AbstractC1393v {

    /* JADX INFO: renamed from: c */
    public final BigInteger f5673c;

    public C1399x(BigInteger bigInteger, C1384s c1384s) {
        super(true, c1384s);
        if (bigInteger == null) {
            throw new NullPointerException("Scalar cannot be null");
        }
        if (bigInteger.compareTo(InterfaceC5995a.f26860y0) < 0 || bigInteger.compareTo(c1384s.f5643d) >= 0) {
            throw new IllegalArgumentException("Scalar is not in the interval [1, n - 1]");
        }
        this.f5673c = bigInteger;
    }
}
