package p003a2;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p494v2.C10646g;
import p494v2.EnumC10649j;
import p578y9.AbstractC12378ea;

/* JADX INFO: renamed from: a2.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0061v0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f123b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC0055s0 f124c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0061v0(AbstractC0055s0 abstractC0055s0, int i11) {
        super(1);
        this.f123b = i11;
        this.f124c = abstractC0055s0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f123b) {
            case 0:
                AbstractC0053r0.m130g((AbstractC0053r0) obj, this.f124c, 0, 0);
                break;
            case 1:
                AbstractC0053r0.m129f((AbstractC0053r0) obj, this.f124c, 0, 0);
                break;
            case 2:
                AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
                EnumC10649j enumC10649jMo80b = abstractC0053r0.mo80b();
                EnumC10649j enumC10649j = EnumC10649j.Ltr;
                AbstractC0055s0 abstractC0055s0 = this.f124c;
                if (enumC10649jMo80b == enumC10649j || abstractC0053r0.mo81c() == 0) {
                    AbstractC0053r0.m126a(abstractC0053r0, abstractC0055s0);
                    abstractC0055s0.mo108a0(C10646g.m19973c(0L, abstractC0055s0.f108e), 0.0f, null);
                } else {
                    int i11 = (int) 0;
                    long jM21897a = AbstractC12378ea.m21897a((abstractC0053r0.mo81c() - abstractC0055s0.f104a) - i11, i11);
                    AbstractC0053r0.m126a(abstractC0053r0, abstractC0055s0);
                    abstractC0055s0.mo108a0(C10646g.m19973c(jM21897a, abstractC0055s0.f108e), 0.0f, null);
                }
                break;
            case 3:
                AbstractC0053r0.m129f((AbstractC0053r0) obj, this.f124c, 0, 0);
                break;
            case 4:
                AbstractC0053r0.m129f((AbstractC0053r0) obj, this.f124c, 0, 0);
                break;
            case 5:
                AbstractC0053r0.m129f((AbstractC0053r0) obj, this.f124c, 0, 0);
                break;
            default:
                AbstractC0053r0.m127d((AbstractC0053r0) obj, this.f124c, 0, 0);
                break;
        }
        return Unit.f28134a;
    }
}
