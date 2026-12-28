package lc;

import p342oc.AbstractC7868p;
import p342oc.C7860h;

/* JADX INFO: renamed from: lc.k */
/* JADX INFO: loaded from: classes.dex */
public final class C6712k extends AbstractC6720s {
    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
        c6703f.f29278f.m14837p(this.f29298b);
        C6696b0 c6696b0 = c6703f.f29277e;
        AbstractC7868p abstractC7868p = this.f29304c;
        c6696b0.m14836o(abstractC7868p.f32738b.f32741a);
        c6703f.f29278f.m14838q(((C7860h) abstractC7868p).getType());
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return EnumC6718q.TYPE_FIELD_ID_ITEM;
    }

    @Override // lc.AbstractC6720s
    /* JADX INFO: renamed from: h */
    public final int mo14853h(C6703f c6703f) {
        return c6703f.f29278f.m14835n(((C7860h) this.f29304c).getType());
    }

    @Override // lc.AbstractC6720s
    /* JADX INFO: renamed from: i */
    public final String mo14854i() {
        return "type_idx";
    }
}
