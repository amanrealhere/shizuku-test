package p295lx;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: lx.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6983d0 extends AbstractC7004o {

    /* JADX INFO: renamed from: c */
    public final C6993i0 f30057c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6983d0(AbstractC6977b0 abstractC6977b0, C6993i0 attributes) {
        super(abstractC6977b0);
        AbstractC6405j.m14278f(attributes, "attributes");
        this.f30057c = attributes;
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: H0 */
    public final AbstractC7002n mo15121H0(AbstractC6977b0 abstractC6977b0) {
        return new C6983d0(abstractC6977b0, this.f30057c);
    }

    @Override // p295lx.AbstractC7002n, p295lx.AbstractC7022x
    /* JADX INFO: renamed from: a0 */
    public final C6993i0 mo15167a0() {
        return this.f30057c;
    }
}
