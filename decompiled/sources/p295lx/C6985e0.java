package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import mx.C7398f;

/* JADX INFO: renamed from: lx.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6985e0 extends AbstractC7002n implements InterfaceC6975a1 {

    /* JADX INFO: renamed from: b */
    public final AbstractC6977b0 f30059b;

    /* JADX INFO: renamed from: c */
    public final AbstractC7022x f30060c;

    public C6985e0(AbstractC6977b0 delegate, AbstractC7022x enhancement) {
        AbstractC6405j.m14278f(delegate, "delegate");
        AbstractC6405j.m14278f(enhancement, "enhancement");
        this.f30059b = delegate;
        this.f30060c = enhancement;
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: C0 */
    public final AbstractC6977b0 mo14021u0(boolean z9) {
        AbstractC6978b1 abstractC6978b1M15138H = AbstractC6979c.m15138H(this.f30059b.mo14021u0(z9), this.f30060c.mo15131s0().mo14021u0(z9));
        AbstractC6405j.m14276d(abstractC6978b1M15138H, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (AbstractC6977b0) abstractC6978b1M15138H;
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: E0 */
    public final AbstractC6977b0 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        AbstractC6978b1 abstractC6978b1M15138H = AbstractC6979c.m15138H(this.f30059b.mo14016A0(newAttributes), this.f30060c);
        AbstractC6405j.m14276d(abstractC6978b1M15138H, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (AbstractC6977b0) abstractC6978b1M15138H;
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: F0 */
    public final AbstractC6977b0 mo15119F0() {
        return this.f30059b;
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: H0 */
    public final AbstractC7002n mo15121H0(AbstractC6977b0 abstractC6977b0) {
        return new C6985e0(abstractC6977b0, this.f30060c);
    }

    @Override // p295lx.AbstractC7002n, p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public final C6985e0 mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC6977b0 type = this.f30059b;
        AbstractC6405j.m14278f(type, "type");
        AbstractC7022x type2 = this.f30060c;
        AbstractC6405j.m14278f(type2, "type");
        return new C6985e0(type, type2);
    }

    @Override // p295lx.InterfaceC6975a1
    /* JADX INFO: renamed from: P */
    public final AbstractC6978b1 mo15125P() {
        return this.f30059b;
    }

    @Override // p295lx.InterfaceC6975a1
    /* JADX INFO: renamed from: l */
    public final AbstractC7022x mo15126l() {
        return this.f30060c;
    }

    @Override // p295lx.AbstractC6977b0
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f30060c + ")] " + this.f30059b;
    }
}
