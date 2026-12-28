package p163g0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0039k0;
import p494v2.C10646g;
import p494v2.C10648i;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: g0.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4951d1 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4954e1 f23470b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f23471c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC0055s0 f23472d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f23473e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC0039k0 f23474f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4951d1(C4954e1 c4954e1, int i11, AbstractC0055s0 abstractC0055s0, int i12, InterfaceC0039k0 interfaceC0039k0) {
        super(1);
        this.f23470b = c4954e1;
        this.f23471c = i11;
        this.f23472d = abstractC0055s0;
        this.f23473e = i12;
        this.f23474f = interfaceC0039k0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.k] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ?? r1 = this.f23470b.f23479V1;
        AbstractC0055s0 abstractC0055s0 = this.f23472d;
        AbstractC0053r0.m128e((AbstractC0053r0) obj, abstractC0055s0, ((C10646g) r1.invoke(new C10648i(AbstractC12396fa.m21909a(this.f23471c - abstractC0055s0.f104a, this.f23473e - abstractC0055s0.f105b)), this.f23474f.getLayoutDirection())).f42522a);
        return Unit.f28134a;
    }
}
