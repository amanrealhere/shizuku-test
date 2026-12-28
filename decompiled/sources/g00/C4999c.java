package g00;

import b50.AbstractC1064d;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8805x0;

/* JADX INFO: renamed from: g00.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4999c extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23576a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f23577b;

    /* JADX INFO: renamed from: c */
    public final Object f23578c;

    public C4999c(C8783q c8783q, C8805x0 c8805x0) {
        if (c8783q == null) {
            throw new NullPointerException("'algorithm' cannot be null");
        }
        if (c8805x0 == null) {
            throw new NullPointerException("'counter' cannot be null");
        }
        this.f23577b = c8783q;
        this.f23578c = c8805x0;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        switch (this.f23576a) {
            case 0:
                return new C8737a1((C8783q) this.f23577b, (AbstractC8786r) this.f23578c);
            default:
                C8756h c8756h = new C8756h(3);
                c8756h.m17969a(C8768l.f36674e);
                c8756h.m17969a(new C8805x0((byte[]) this.f23577b));
                c8756h.m17969a(new C8805x0((byte[]) this.f23578c));
                C8737a1 c8737a1 = new C8737a1(c8756h);
                c8737a1.f36616c = -1;
                return c8737a1;
        }
    }

    public C4999c(byte[] bArr, byte[] bArr2) {
        this.f23577b = AbstractC1064d.m2647h(bArr);
        this.f23578c = AbstractC1064d.m2647h(bArr2);
    }
}
