package p599yz;

import b50.AbstractC1064d;
import f00.C4469b;
import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8805x0;

/* JADX INFO: renamed from: yz.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C12907f extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C4469b f47695a;

    /* JADX INFO: renamed from: b */
    public AbstractC8786r f47696b;

    public C12907f(C4469b c4469b, byte[] bArr) {
        this.f47695a = c4469b;
        this.f47696b = new C8805x0(AbstractC1064d.m2647h(bArr));
    }

    /* JADX INFO: renamed from: q */
    public static C12907f m22400q(Object obj) {
        if (obj instanceof C12907f) {
            return (C12907f) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12907f c12907f = new C12907f();
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        c12907f.f47695a = C4469b.m11870q(enumerationMo18043G.nextElement());
        c12907f.f47696b = AbstractC8786r.m18027B(enumerationMo18043G.nextElement());
        return c12907f;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f47695a, this.f47696b);
    }
}
