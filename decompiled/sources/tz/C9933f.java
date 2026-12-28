package tz;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8783q;
import x10.InterfaceC11602a;

/* JADX INFO: renamed from: tz.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9933f extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8783q f40668a;

    /* JADX INFO: renamed from: b */
    public C8783q f40669b;

    /* JADX INFO: renamed from: c */
    public C8783q f40670c;

    public C9933f(C8783q c8783q, C8783q c8783q2) {
        this.f40668a = c8783q;
        this.f40669b = c8783q2;
        this.f40670c = null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX INFO: renamed from: q */
    public static C9933f m19189q(Object obj) {
        if (obj instanceof C9933f) {
            return (C9933f) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C9933f c9933f = new C9933f();
        C8783q c8783qM18012F = C8783q.m18012F(abstractC8801wM18046D.mo18042F(0));
        c9933f.f40668a = c8783qM18012F;
        if (c8783qM18012F.m18033x(InterfaceC11602a.f44928k)) {
            if (abstractC8801wM18046D.size() > 1) {
                c9933f.f40669b = C8783q.m18012F(abstractC8801wM18046D.mo18042F(1));
            }
        } else if (c8783qM18012F.m18033x(InterfaceC11602a.f44929l) || c8783qM18012F.m18033x(InterfaceC11602a.f44930m) || c8783qM18012F.m18033x(InterfaceC11602a.f44931n)) {
            if (abstractC8801wM18046D.size() > 1) {
                throw new IllegalArgumentException("digestParamSet expected to be absent");
            }
        } else if (abstractC8801wM18046D.size() > 1) {
            c9933f.f40669b = C8783q.m18012F(abstractC8801wM18046D.mo18042F(1));
        }
        if (abstractC8801wM18046D.size() > 2) {
            c9933f.f40670c = (C8783q) abstractC8801wM18046D.mo18042F(2);
        }
        return c9933f;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        c8756h.m17969a(this.f40668a);
        C8783q c8783q = this.f40669b;
        if (c8783q != null) {
            c8756h.m17969a(c8783q);
        }
        C8783q c8783q2 = this.f40670c;
        if (c8783q2 != null) {
            c8756h.m17969a(c8783q2);
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public C9933f(C8783q c8783q, C8783q c8783q2, C8783q c8783q3) {
        this.f40668a = c8783q;
        this.f40669b = c8783q2;
        this.f40670c = c8783q3;
    }
}
