package p594yr;

import java.util.HashMap;
import java.util.List;
import p306m8.C7238b;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8652o0;
import p403qr.C8672v;
import p403qr.EnumC8645m;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: yr.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12853d extends AbstractC12847a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f47561j = 2;

    /* JADX INFO: renamed from: k */
    public Object f47562k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f47563l;

    public C12853d(C12855f c12855f) {
        this.f47563l = c12855f;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: N */
    public final void mo17706N(EnumC8645m enumC8645m, AbstractC8652o0 abstractC8652o0) {
        switch (this.f47561j) {
            case 0:
                AbstractC8618d abstractC8618d = (AbstractC8618d) this.f47562k;
                C12855f c12855f = (C12855f) this.f47563l;
                AbstractC8618d abstractC8618d2 = c12855f.f47571o;
                if (abstractC8618d == abstractC8618d2) {
                    AbstractC12580pf.m22117n("there's pending lb while current lb has been out of READY", c12855f.f47574r);
                    c12855f.f47572p = enumC8645m;
                    c12855f.f47573q = abstractC8652o0;
                    if (enumC8645m != EnumC8645m.CONNECTING) {
                        c12855f.m22354P();
                    }
                } else if (abstractC8618d == c12855f.f47569m) {
                    boolean z9 = enumC8645m == EnumC8645m.READY;
                    c12855f.f47574r = z9;
                    if (z9 || abstractC8618d2 == c12855f.f47566j) {
                        c12855f.f47567k.mo17706N(enumC8645m, abstractC8652o0);
                    } else {
                        c12855f.m22354P();
                    }
                }
                break;
            case 1:
                ((C12858i) this.f47562k).mo17706N(enumC8645m, new C12856g(abstractC8652o0, 1));
                break;
            default:
                C12848a0 c12848a0 = (C12848a0) this.f47562k;
                if (c12848a0.f47550c != EnumC8645m.SHUTDOWN) {
                    c12848a0.f47550c = enumC8645m;
                    c12848a0.f47551d = abstractC8652o0;
                    C12852c0 c12852c0 = c12848a0.f47552e;
                    if (!c12852c0.f47586l) {
                        c12852c0.mo22350Q();
                    }
                }
                C12848a0 c12848a1 = (C12848a0) this.f47563l;
                if (!c12848a1.f47553f.f47586l && enumC8645m == EnumC8645m.IDLE) {
                    c12848a1.f47549b.mo17701G();
                    break;
                }
                break;
        }
    }

    @Override // p594yr.AbstractC12847a
    /* JADX INFO: renamed from: O */
    public final AbstractC8618d mo22348O() {
        switch (this.f47561j) {
            case 0:
                return ((C12855f) this.f47563l).f47567k;
            case 1:
                return (C12858i) this.f47562k;
            default:
                return ((C12848a0) this.f47562k).f47552e.f47585k;
        }
    }

    @Override // p594yr.AbstractC12847a, p403qr.AbstractC8618d
    /* JADX INFO: renamed from: i */
    public AbstractC8618d mo17708i(C7238b c7238b) {
        switch (this.f47561j) {
            case 1:
                C12871v c12871v = (C12871v) this.f47563l;
                HashMap map = c12871v.f47631k;
                C12870u c12870u = new C12870u(c12871v, c7238b, (C12858i) this.f47562k);
                List list = (List) c7238b.f30697b;
                if (C12871v.m22364O(list) && map.containsKey(((C8672v) list.get(0)).f36469a.get(0))) {
                    C12861l c12861l = (C12861l) map.get(((C8672v) list.get(0)).f36469a.get(0));
                    c12861l.m22357a(c12870u);
                    if (c12861l.f47592d != null) {
                        c12870u.m22363P();
                    }
                }
                return c12870u;
            default:
                return super.mo17708i(c7238b);
        }
    }

    public C12853d(C12871v c12871v, AbstractC8618d abstractC8618d) {
        this.f47563l = c12871v;
        this.f47562k = new C12858i(abstractC8618d);
    }

    public C12853d(C12848a0 c12848a0) {
        this.f47563l = c12848a0;
        this.f47562k = c12848a0;
    }
}
