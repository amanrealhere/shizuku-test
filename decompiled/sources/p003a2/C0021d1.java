package p003a2;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p042c2.C1433h0;
import p450t0.AbstractC9669q;

/* JADX INFO: renamed from: a2.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0021d1 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f51b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0024e1 f52c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0021d1(C0024e1 c0024e1, int i11) {
        super(2);
        this.f51b = i11;
        this.f52c = c0024e1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f51b) {
            case 0:
                this.f52c.m79a().f65b = (AbstractC9669q) obj2;
                break;
            case 1:
                C0023e0 c0023e0M79a = this.f52c.m79a();
                ((C1433h0) obj).m3166Y(new C0011a0(c0023e0M79a, (Function2) obj2, c0023e0M79a.f70h2));
                break;
            default:
                C1433h0 c1433h0 = (C1433h0) obj;
                C0024e1 c0024e1 = this.f52c;
                InterfaceC0033h1 interfaceC0033h1 = c0024e1.f72a;
                C0023e0 c0023e0 = c1433h0.f5765r2;
                if (c0023e0 == null) {
                    c0023e0 = new C0023e0(c1433h0, interfaceC0033h1);
                    c1433h0.f5765r2 = c0023e0;
                }
                c0024e1.f73b = c0023e0;
                c0024e1.m79a().m74e();
                C0023e0 c0023e0M79a2 = c0024e1.m79a();
                if (c0023e0M79a2.f66c != interfaceC0033h1) {
                    c0023e0M79a2.f66c = interfaceC0033h1;
                    c0023e0M79a2.m75f(false);
                    C1433h0.m3144T(c0023e0M79a2.f64a, false, 7);
                }
                break;
        }
        return Unit.f28134a;
    }
}
