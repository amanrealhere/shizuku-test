package f00;

import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;

/* JADX INFO: renamed from: f00.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C4483i extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public AbstractC8801w f22031a;

    /* JADX INFO: renamed from: b */
    public C4488k0 f22032b;

    /* JADX INFO: renamed from: c */
    public C4469b f22033c;

    /* JADX INFO: renamed from: d */
    public AbstractC8741c f22034d;

    /* JADX INFO: renamed from: q */
    public static C4483i m11900q(Object obj) {
        if (obj instanceof C4483i) {
            return (C4483i) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C4483i c4483i = new C4483i();
        c4483i.f22031a = abstractC8801wM18046D;
        if (abstractC8801wM18046D.size() != 3) {
            throw new IllegalArgumentException("sequence wrong size for a certificate");
        }
        c4483i.f22032b = C4488k0.m11904q(abstractC8801wM18046D.mo18042F(0));
        c4483i.f22033c = C4469b.m11870q(abstractC8801wM18046D.mo18042F(1));
        c4483i.f22034d = AbstractC8741c.m17953D(abstractC8801wM18046D.mo18042F(2));
        return c4483i;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f22031a;
    }
}
