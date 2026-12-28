package p042c2;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.AbstractC0053r0;
import p081d2.C3790r;

/* JADX INFO: renamed from: c2.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1451n0 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1466s0 f5841b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC1464r1 f5842c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f5843d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1451n0(C1466s0 c1466s0, InterfaceC1464r1 interfaceC1464r1, long j11) {
        super(0);
        this.f5841b = c1466s0;
        this.f5842c = interfaceC1464r1;
        this.f5843d = j11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AbstractC1478w0 abstractC1478w0Mo3078z0;
        C1466s0 c1466s0 = this.f5841b;
        AbstractC0053r0 placementScope = null;
        if (AbstractC1426f.m3133r(c1466s0.f5909a)) {
            AbstractC1440j1 abstractC1440j1 = c1466s0.m3295a().f5814Z;
            if (abstractC1440j1 != null) {
                placementScope = abstractC1440j1.f5950L;
            }
        } else {
            AbstractC1440j1 abstractC1440j2 = c1466s0.m3295a().f5814Z;
            if (abstractC1440j2 != null && (abstractC1478w0Mo3078z0 = abstractC1440j2.mo3078z0()) != null) {
                placementScope = abstractC1478w0Mo3078z0.f5950L;
            }
        }
        if (placementScope == null) {
            placementScope = ((C3790r) this.f5842c).getPlacementScope();
        }
        AbstractC1478w0 abstractC1478w0Mo3078z1 = c1466s0.m3295a().mo3078z0();
        AbstractC6405j.m14275c(abstractC1478w0Mo3078z1);
        AbstractC0053r0.m128e(placementScope, abstractC1478w0Mo3078z1, this.f5843d);
        return Unit.f28134a;
    }
}
