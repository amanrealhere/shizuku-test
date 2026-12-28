package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p450t0.InterfaceC9698z1;
import p494v2.C10646g;
import p578y9.AbstractC12378ea;

/* JADX INFO: renamed from: q0.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8421n1 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC9698z1 f35716b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f35717c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC0055s0 f35718d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8421n1(InterfaceC9698z1 interfaceC9698z1, boolean z9, AbstractC0055s0 abstractC0055s0) {
        super(1);
        this.f35716b = interfaceC9698z1;
        this.f35717c = z9;
        this.f35718d = abstractC0055s0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
        float fFloatValue = ((Number) this.f35716b.getValue()).floatValue() + (this.f35717c ? 5.0f : 0.0f);
        abstractC0053r0.getClass();
        long jM21897a = AbstractC12378ea.m21897a(0, 0);
        AbstractC0055s0 abstractC0055s0 = this.f35718d;
        AbstractC0053r0.m126a(abstractC0053r0, abstractC0055s0);
        abstractC0055s0.mo108a0(C10646g.m19973c(jM21897a, abstractC0055s0.f108e), fFloatValue, null);
        return Unit.f28134a;
    }
}
