package p568xz;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8759i;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: xz.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C12179e extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C12180f f46133a;

    /* JADX INFO: renamed from: b */
    public C12182h f46134b;

    /* JADX INFO: renamed from: q */
    public static C12179e m21701q(Object obj) {
        if (obj instanceof C12179e) {
            return (C12179e) obj;
        }
        C12180f c12180f = null;
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12179e c12179e = new C12179e();
        InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(0);
        if (interfaceC8753gMo18042F instanceof C12180f) {
            c12180f = (C12180f) interfaceC8753gMo18042F;
        } else if (interfaceC8753gMo18042F != null) {
            C8759i c8759iM17974C = C8759i.m17974C(interfaceC8753gMo18042F);
            c12180f = new C12180f();
            c12180f.f46135a = c8759iM17974C;
        }
        c12179e.f46133a = c12180f;
        if (abstractC8801wM18046D.size() == 2) {
            c12179e.f46134b = C12182h.m21702q(AbstractC8801w.m18047E((AbstractC8808z) abstractC8801wM18046D.mo18042F(1), true));
        }
        return c12179e;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(2);
        c8756h.m17969a(this.f46133a);
        C12182h c12182h = this.f46134b;
        if (c12182h != null) {
            c8756h.m17969a(new C8746d1(true, 0, c12182h));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
