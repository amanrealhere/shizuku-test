package p108e0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p079d0.EnumC3670s0;
import p305m7.C7224m;
import p382q0.C8418m2;
import ru.EnumC9174a;

/* JADX INFO: renamed from: e0.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4109f0 extends AbstractC4097b0 {

    /* JADX INFO: renamed from: p2 */
    public C8418m2 f21050p2;

    /* JADX INFO: renamed from: q2 */
    public EnumC4118i0 f21051q2;

    /* JADX INFO: renamed from: r2 */
    public boolean f21052r2;

    /* JADX INFO: renamed from: s2 */
    public Function3 f21053s2;

    /* JADX INFO: renamed from: t2 */
    public Function3 f21054t2;

    /* JADX INFO: renamed from: u2 */
    public boolean f21055u2;

    @Override // p108e0.AbstractC4097b0
    /* JADX INFO: renamed from: C0 */
    public final Object mo11537C0(C4094a0 c4094a0, C4094a0 c4094a1) {
        C8418m2 c8418m2 = this.f21050p2;
        EnumC3670s0 enumC3670s0 = EnumC3670s0.UserInput;
        C0154r0 c0154r0 = new C0154r0(c4094a0, this, (Continuation) null, 13);
        c8418m2.getClass();
        Object objM2372n = AbstractC0878d0.m2372n(new C7224m(c8418m2, enumC3670s0, c0154r0, null, 6), c4094a1);
        if (objM2372n != EnumC9174a.COROUTINE_SUSPENDED) {
            objM2372n = Unit.f28134a;
        }
        return objM2372n == EnumC9174a.COROUTINE_SUSPENDED ? objM2372n : Unit.f28134a;
    }

    @Override // p108e0.AbstractC4097b0
    /* JADX INFO: renamed from: D0 */
    public final void mo11538D0(long j11) {
        if (!this.f22173Y || AbstractC6405j.m14274b(this.f21053s2, AbstractC4103d0.f21023a)) {
            return;
        }
        AbstractC0878d0.m2345C(m11933j0(), null, null, new C4106e0(this, j11, null, 0), 3);
    }

    @Override // p108e0.AbstractC4097b0
    /* JADX INFO: renamed from: E0 */
    public final void mo11539E0(long j11) {
        if (!this.f22173Y || AbstractC6405j.m14274b(this.f21054t2, AbstractC4103d0.f21024b)) {
            return;
        }
        AbstractC0878d0.m2345C(m11933j0(), null, null, new C4106e0(this, j11, null, 1), 3);
    }

    @Override // p108e0.AbstractC4097b0
    /* JADX INFO: renamed from: F0 */
    public final boolean mo11540F0() {
        return this.f21052r2;
    }
}
