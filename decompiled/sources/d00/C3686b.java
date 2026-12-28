package d00;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8808z;
import p410qz.C8743c1;
import p410qz.C8749e1;
import p410qz.C8752f1;
import p410qz.C8775n0;
import p410qz.C8809z0;
import p410qz.InterfaceC8750f;
import p410qz.InterfaceC8806y;

/* JADX INFO: renamed from: d00.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3686b extends AbstractC8774n implements InterfaceC8750f, InterfaceC8806y {

    /* JADX INFO: renamed from: a */
    public AbstractC8792t f19782a;

    /* JADX INFO: renamed from: q */
    public static C3686b m10908q(AbstractC8808z abstractC8808z) {
        AbstractC8774n abstractC8774nM18059E = abstractC8808z.m18059E();
        if (abstractC8774nM18059E == null || (abstractC8774nM18059E instanceof C3686b)) {
            return (C3686b) abstractC8774nM18059E;
        }
        if (abstractC8774nM18059E instanceof C8743c1) {
            C3686b c3686b = new C3686b();
            c3686b.f19782a = (C8743c1) abstractC8774nM18059E;
            return c3686b;
        }
        if (abstractC8774nM18059E instanceof C8809z0) {
            C3686b c3686b2 = new C3686b();
            c3686b2.f19782a = (C8809z0) abstractC8774nM18059E;
            return c3686b2;
        }
        if (abstractC8774nM18059E instanceof C8752f1) {
            C3686b c3686b3 = new C3686b();
            c3686b3.f19782a = (C8752f1) abstractC8774nM18059E;
            return c3686b3;
        }
        if (abstractC8774nM18059E instanceof C8749e1) {
            C3686b c3686b4 = new C3686b();
            c3686b4.f19782a = (C8749e1) abstractC8774nM18059E;
            return c3686b4;
        }
        if (!(abstractC8774nM18059E instanceof C8775n0)) {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(abstractC8774nM18059E.getClass().getName()));
        }
        C3686b c3686b5 = new C3686b();
        c3686b5.f19782a = (C8775n0) abstractC8774nM18059E;
        return c3686b5;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f19782a.mo2505f();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [qz.t, qz.y] */
    @Override // p410qz.InterfaceC8806y
    /* JADX INFO: renamed from: h */
    public final String mo10909h() {
        return this.f19782a.mo10909h();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [qz.t, qz.y] */
    public final String toString() {
        return this.f19782a.mo10909h();
    }
}
