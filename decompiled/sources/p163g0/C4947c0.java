package p163g0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p104dv.AbstractC4040a;

/* JADX INFO: renamed from: g0.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4947c0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f23461b = 1;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f23462c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC0055s0 f23463d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f23464e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4947c0(int i11, AbstractC0055s0 abstractC0055s0, int i12) {
        super(1);
        this.f23462c = i11;
        this.f23463d = abstractC0055s0;
        this.f23464e = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f23461b) {
            case 0:
                AbstractC0053r0.m127d((AbstractC0053r0) obj, this.f23463d, this.f23462c, this.f23464e);
                break;
            default:
                AbstractC0055s0 abstractC0055s0 = this.f23463d;
                AbstractC0053r0.m127d((AbstractC0053r0) obj, abstractC0055s0, AbstractC4040a.m11465b((this.f23462c - abstractC0055s0.f104a) / 2.0f), AbstractC4040a.m11465b((this.f23464e - abstractC0055s0.f105b) / 2.0f));
                break;
        }
        return Unit.f28134a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4947c0(AbstractC0055s0 abstractC0055s0, int i11, int i12) {
        super(1);
        this.f23463d = abstractC0055s0;
        this.f23462c = i11;
        this.f23464e = i12;
    }
}
