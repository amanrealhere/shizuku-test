package p568xz;

import f00.C4469b;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8778o0;

/* JADX INFO: renamed from: xz.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12175a extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C12183i f46121a;

    /* JADX INFO: renamed from: b */
    public C4469b f46122b;

    /* JADX INFO: renamed from: c */
    public C8778o0 f46123c;

    /* JADX INFO: renamed from: d */
    public AbstractC8801w f46124d;

    /* JADX INFO: renamed from: q */
    public static C12175a m21699q(Object obj) {
        if (obj instanceof C12175a) {
            return (C12175a) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12175a c12175a = new C12175a();
        c12175a.f46121a = C12183i.m21703q(abstractC8801wM18046D.mo18042F(0));
        c12175a.f46122b = C4469b.m11870q(abstractC8801wM18046D.mo18042F(1));
        c12175a.f46123c = (C8778o0) abstractC8801wM18046D.mo18042F(2);
        if (abstractC8801wM18046D.size() > 3) {
            c12175a.f46124d = AbstractC8801w.m18047E((AbstractC8808z) abstractC8801wM18046D.mo18042F(3), true);
        }
        return c12175a;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(4);
        c8756h.m17969a(this.f46121a);
        c8756h.m17969a(this.f46122b);
        c8756h.m17969a(this.f46123c);
        AbstractC8801w abstractC8801w = this.f46124d;
        if (abstractC8801w != null) {
            c8756h.m17969a(new C8746d1(true, 0, abstractC8801w));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
