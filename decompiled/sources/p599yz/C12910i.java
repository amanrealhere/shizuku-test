package p599yz;

import b50.AbstractC1064d;
import f00.C4489l;
import java.math.BigInteger;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;

/* JADX INFO: renamed from: yz.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C12910i extends AbstractC8774n {

    /* JADX INFO: renamed from: d */
    public static final BigInteger f47699d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a */
    public C4489l f47700a;

    /* JADX INFO: renamed from: b */
    public byte[] f47701b;

    /* JADX INFO: renamed from: c */
    public BigInteger f47702c;

    public C12910i(C4489l c4489l, byte[] bArr, int i11) {
        this.f47700a = c4489l;
        this.f47701b = AbstractC1064d.m2647h(bArr);
        this.f47702c = BigInteger.valueOf(i11);
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        c8756h.m17969a(this.f47700a);
        c8756h.m17969a(new C8805x0(this.f47701b));
        BigInteger bigInteger = this.f47702c;
        if (!bigInteger.equals(f47699d)) {
            c8756h.m17969a(new C8768l(bigInteger));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
