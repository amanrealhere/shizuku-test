package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;

/* JADX INFO: renamed from: q0.f2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8390f2 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC0055s0 f35566b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f35567c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f35568d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC0055s0 f35569e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f35570f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f35571s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8390f2(AbstractC0055s0 abstractC0055s0, int i11, int i12, AbstractC0055s0 abstractC0055s1, int i13, int i14) {
        super(1);
        this.f35566b = abstractC0055s0;
        this.f35567c = i11;
        this.f35568d = i12;
        this.f35569e = abstractC0055s1;
        this.f35570f = i13;
        this.f35571s = i14;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
        AbstractC0053r0.m129f(abstractC0053r0, this.f35566b, this.f35567c, this.f35568d);
        AbstractC0053r0.m129f(abstractC0053r0, this.f35569e, this.f35570f, this.f35571s);
        return Unit.f28134a;
    }
}
