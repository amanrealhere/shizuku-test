package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import mx.C7398f;
import p533ww.C11539k;
import p533ww.C11544p;

/* JADX INFO: renamed from: lx.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C7014t extends AbstractC7010r implements InterfaceC6975a1 {

    /* JADX INFO: renamed from: d */
    public final AbstractC7010r f30106d;

    /* JADX INFO: renamed from: e */
    public final AbstractC7022x f30107e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7014t(AbstractC7010r origin, AbstractC7022x enhancement) {
        super(origin.f30101b, origin.f30102c);
        AbstractC6405j.m14278f(origin, "origin");
        AbstractC6405j.m14278f(enhancement, "enhancement");
        this.f30106d = origin;
        this.f30107e = enhancement;
    }

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: A0 */
    public final AbstractC6978b1 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        return AbstractC6979c.m15138H(this.f30106d.mo14016A0(newAttributes), this.f30107e);
    }

    @Override // p295lx.AbstractC7010r
    /* JADX INFO: renamed from: C0 */
    public final AbstractC6977b0 mo14017C0() {
        return this.f30106d.mo14017C0();
    }

    @Override // p295lx.AbstractC7010r
    /* JADX INFO: renamed from: E0 */
    public final String mo14018E0(C11539k c11539k, C11539k c11539k2) {
        C11544p c11544p = c11539k2.f44598a;
        return ((Boolean) c11544p.f44639m.mo11628g(c11544p, C11544p.f44602Y[11])).booleanValue() ? c11539k.m20766X(this.f30107e) : this.f30106d.mo14018E0(c11539k, c11539k2);
    }

    @Override // p295lx.InterfaceC6975a1
    /* JADX INFO: renamed from: P */
    public final AbstractC6978b1 mo15125P() {
        return this.f30106d;
    }

    @Override // p295lx.InterfaceC6975a1
    /* JADX INFO: renamed from: l */
    public final AbstractC7022x mo15126l() {
        return this.f30107e;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: n0 */
    public final AbstractC7022x mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC7010r type = this.f30106d;
        AbstractC6405j.m14278f(type, "type");
        AbstractC7022x type2 = this.f30107e;
        AbstractC6405j.m14278f(type2, "type");
        return new C7014t(type, type2);
    }

    @Override // p295lx.AbstractC7010r
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f30107e + ")] " + this.f30106d;
    }

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: u0 */
    public final AbstractC6978b1 mo14021u0(boolean z9) {
        return AbstractC6979c.m15138H(this.f30106d.mo14021u0(z9), this.f30107e.mo15131s0().mo14021u0(z9));
    }

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: z0 */
    public final AbstractC6978b1 mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC7010r type = this.f30106d;
        AbstractC6405j.m14278f(type, "type");
        AbstractC7022x type2 = this.f30107e;
        AbstractC6405j.m14278f(type2, "type");
        return new C7014t(type, type2);
    }
}
