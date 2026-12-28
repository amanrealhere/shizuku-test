package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import mx.C7398f;

/* JADX INFO: renamed from: lx.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6973a extends AbstractC7002n {

    /* JADX INFO: renamed from: b */
    public final AbstractC6977b0 f30047b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6977b0 f30048c;

    public C6973a(AbstractC6977b0 delegate, AbstractC6977b0 abbreviation) {
        AbstractC6405j.m14278f(delegate, "delegate");
        AbstractC6405j.m14278f(abbreviation, "abbreviation");
        this.f30047b = delegate;
        this.f30048c = abbreviation;
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: E0 */
    public final AbstractC6977b0 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        return new C6973a(this.f30047b.mo14016A0(newAttributes), this.f30048c);
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: F0 */
    public final AbstractC6977b0 mo15119F0() {
        return this.f30047b;
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: H0 */
    public final AbstractC7002n mo15121H0(AbstractC6977b0 abstractC6977b0) {
        return new C6973a(abstractC6977b0, this.f30048c);
    }

    @Override // p295lx.AbstractC6977b0, p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public final C6973a mo14021u0(boolean z9) {
        return new C6973a(this.f30047b.mo14021u0(z9), this.f30048c.mo14021u0(z9));
    }

    @Override // p295lx.AbstractC7002n, p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C6973a mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC6977b0 type = this.f30047b;
        AbstractC6405j.m14278f(type, "type");
        AbstractC6977b0 type2 = this.f30048c;
        AbstractC6405j.m14278f(type2, "type");
        return new C6973a(type, type2);
    }
}
