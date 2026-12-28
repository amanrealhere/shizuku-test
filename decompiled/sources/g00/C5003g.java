package g00;

import b50.AbstractC1064d;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8783q;
import p410qz.C8799v0;
import p410qz.InterfaceC8750f;

/* JADX INFO: renamed from: g00.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5003g extends AbstractC8774n implements InterfaceC8750f {

    /* JADX INFO: renamed from: a */
    public final AbstractC8792t f23585a;

    public C5003g() {
        this.f23585a = C8799v0.f36735b;
    }

    /* JADX INFO: renamed from: q */
    public static C5003g m12418q(Object obj) {
        if (obj == null || (obj instanceof C5003g)) {
            return (C5003g) obj;
        }
        if (obj instanceof AbstractC8792t) {
            return new C5003g((AbstractC8792t) obj);
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("unknown object in getInstance()");
        }
        try {
            return new C5003g(AbstractC8792t.m18030y((byte[]) obj));
        } catch (Exception e2) {
            throw AbstractC1064d.m2613A(e2, "unable to parse encoded data");
        }
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f23585a;
    }

    public C5003g(C5005i c5005i) {
        this.f23585a = null;
        this.f23585a = c5005i.mo2505f();
    }

    public C5003g(C8783q c8783q) {
        this.f23585a = c8783q;
    }

    public C5003g(AbstractC8792t abstractC8792t) {
        this.f23585a = abstractC8792t;
    }
}
