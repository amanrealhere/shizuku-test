package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0039k0;
import p450t0.C9663o;
import p450t0.C9691x0;
import p450t0.InterfaceC9698z1;
import p494v2.C10640a;

/* JADX INFO: renamed from: q0.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8425o1 extends AbstractC6406k implements Function3 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35744b = 1;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f35745c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f35746d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8425o1(C8453v1 c8453v1, boolean z9) {
        super(3);
        this.f35745c = z9;
        this.f35746d = c8453v1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        switch (this.f35744b) {
            case 0:
                AbstractC0055s0 abstractC0055s0Mo94z = ((InterfaceC0032h0) obj2).mo94z(((C10640a) obj3).f42514a);
                return ((InterfaceC0039k0) obj).mo109U(abstractC0055s0Mo94z.f104a, abstractC0055s0Mo94z.f105b, C7340w.f30922a, new C8421n1((InterfaceC9698z1) this.f35746d, this.f35745c, abstractC0055s0Mo94z));
            default:
                int iIntValue = ((Number) obj3).intValue();
                boolean z9 = this.f35745c;
                C8372b2.f35460a.m17490b((C8418m2) obj, null, z9, (C8453v1) this.f35746d, null, null, 0.0f, 0.0f, (C9663o) obj2, (iIntValue & 14) | 100663296);
                return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8425o1(C9691x0 c9691x0, boolean z9) {
        super(3);
        this.f35746d = c9691x0;
        this.f35745c = z9;
    }
}
