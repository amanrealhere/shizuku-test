package p599yz;

import f00.C4469b;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8799v0;
import p410qz.C8805x0;
import w10.InterfaceC10920b;

/* JADX INFO: renamed from: yz.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C12920s extends AbstractC8774n {

    /* JADX INFO: renamed from: d */
    public static final C4469b f47796d;

    /* JADX INFO: renamed from: e */
    public static final C4469b f47797e;

    /* JADX INFO: renamed from: f */
    public static final C4469b f47798f;

    /* JADX INFO: renamed from: a */
    public C4469b f47799a;

    /* JADX INFO: renamed from: b */
    public C4469b f47800b;

    /* JADX INFO: renamed from: c */
    public C4469b f47801c;

    static {
        C4469b c4469b = new C4469b(InterfaceC10920b.f43526f, C8799v0.f36735b);
        f47796d = c4469b;
        f47797e = new C4469b(InterfaceC12916o.f47741T0, c4469b);
        f47798f = new C4469b(InterfaceC12916o.f47743U0, new C8805x0(new byte[0]));
    }

    public C12920s(C4469b c4469b, C4469b c4469b2, C4469b c4469b3) {
        this.f47799a = c4469b;
        this.f47800b = c4469b2;
        this.f47801c = c4469b3;
    }

    /* JADX INFO: renamed from: q */
    public static C12920s m22412q(Object obj) {
        if (obj instanceof C12920s) {
            return (C12920s) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12920s c12920s = new C12920s();
        c12920s.f47799a = f47796d;
        c12920s.f47800b = f47797e;
        c12920s.f47801c = f47798f;
        for (int i11 = 0; i11 != abstractC8801wM18046D.size(); i11++) {
            AbstractC8808z abstractC8808z = (AbstractC8808z) abstractC8801wM18046D.mo18042F(i11);
            int i12 = abstractC8808z.f36750c;
            if (i12 == 0) {
                c12920s.f47799a = new C4469b(AbstractC8801w.m18047E(abstractC8808z, true));
            } else if (i12 == 1) {
                c12920s.f47800b = new C4469b(AbstractC8801w.m18047E(abstractC8808z, true));
            } else {
                if (i12 != 2) {
                    throw new IllegalArgumentException("unknown tag");
                }
                c12920s.f47801c = new C4469b(AbstractC8801w.m18047E(abstractC8808z, true));
            }
        }
        return c12920s;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C4469b c4469b = this.f47801c;
        C4469b c4469b2 = this.f47800b;
        C8756h c8756h = new C8756h(3);
        C4469b c4469b3 = this.f47799a;
        if (!c4469b3.equals(f47796d)) {
            c8756h.m17969a(new C8746d1(true, 0, c4469b3));
        }
        if (!c4469b2.equals(f47797e)) {
            c8756h.m17969a(new C8746d1(true, 1, c4469b2));
        }
        if (!c4469b.equals(f47798f)) {
            c8756h.m17969a(new C8746d1(true, 2, c4469b));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
