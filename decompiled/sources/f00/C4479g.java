package f00;

import b50.AbstractC1062b;
import b50.AbstractC1064d;
import java.math.BigInteger;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;
import p568xz.C12176b;

/* JADX INFO: renamed from: f00.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4479g extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22024a = 2;

    /* JADX INFO: renamed from: b */
    public Object f22025b;

    public /* synthetic */ C4479g() {
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        switch (this.f22024a) {
            case 0:
                return new C8768l((BigInteger) this.f22025b);
            case 1:
                return new C8805x0(AbstractC1064d.m2647h((byte[]) this.f22025b));
            default:
                C8756h c8756h = new C8756h(2);
                c8756h.m17969a((C12176b) this.f22025b);
                C8737a1 c8737a1 = new C8737a1(c8756h);
                c8737a1.f36616c = -1;
                return c8737a1;
        }
    }

    public String toString() {
        switch (this.f22024a) {
            case 0:
                return "CRLNumber: " + ((BigInteger) this.f22025b);
            default:
                return super.toString();
        }
    }

    public C4479g(BigInteger bigInteger) {
        if (AbstractC1062b.f4799a.compareTo(bigInteger) > 0) {
            throw new IllegalArgumentException("Invalid CRL number : not in (0..MAX)");
        }
        this.f22025b = bigInteger;
    }

    public C4479g(byte[] bArr) {
        this.f22025b = AbstractC1064d.m2647h(bArr);
    }
}
