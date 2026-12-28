package p342oc;

import p373pc.C8218c;

/* JADX INFO: renamed from: oc.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7860h extends AbstractC7868p {
    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: d */
    public final int mo16605d(AbstractC7853a abstractC7853a) {
        AbstractC7868p abstractC7868p = (AbstractC7868p) abstractC7853a;
        int iCompareTo = this.f32737a.compareTo(abstractC7868p.f32737a);
        C7870r c7870r = this.f32738b;
        if (iCompareTo == 0) {
            iCompareTo = c7870r.f32741a.compareTo(abstractC7868p.f32738b.f32741a);
        }
        return iCompareTo != 0 ? iCompareTo : c7870r.f32742b.compareTo(((C7860h) abstractC7853a).f32738b.f32742b);
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: e */
    public final String mo16606e() {
        return "field";
    }

    @Override // p373pc.InterfaceC8219d
    public final C8218c getType() {
        return C8218c.m17320g(this.f32738b.f32742b.f32744a);
    }
}
