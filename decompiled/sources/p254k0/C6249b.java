package p254k0;

import androidx.compose.foundation.AbstractC0285d;
import androidx.compose.foundation.selection.AbstractC0295b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p079d0.InterfaceC3656l0;
import p079d0.InterfaceC3668r0;
import p134f0.C4462i;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p208i2.C5609f;
import p382q0.C8372b2;
import p382q0.C8453v1;
import p450t0.C9654l;
import p450t0.C9663o;

/* JADX INFO: renamed from: k0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6249b extends AbstractC6406k implements Function3 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f27691b = 1;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f27692c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f27693d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f27694e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6249b(C4462i c4462i, C8453v1 c8453v1, boolean z9) {
        super(3);
        this.f27693d = c4462i;
        this.f27694e = c8453v1;
        this.f27692c = z9;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        C4462i c4462i;
        switch (this.f27691b) {
            case 0:
                C9663o c9663o = (C9663o) obj2;
                ((Number) obj3).intValue();
                c9663o.m18843Q(-2124609672);
                InterfaceC3656l0 interfaceC3656l0 = (InterfaceC3656l0) c9663o.m18866k(AbstractC0285d.f1247a);
                if (interfaceC3656l0 instanceof InterfaceC3668r0) {
                    c9663o.m18843Q(-1412264498);
                    c9663o.m18871p(false);
                    c4462i = null;
                } else {
                    c9663o.m18843Q(-1412156525);
                    Object objM18834G = c9663o.m18834G();
                    if (objM18834G == C9654l.f39858a) {
                        objM18834G = new C4462i();
                        c9663o.m18852Z(objM18834G);
                    }
                    c4462i = (C4462i) objM18834G;
                    c9663o.m18871p(false);
                }
                C4462i c4462i2 = c4462i;
                InterfaceC4519l interfaceC4519lM771a = AbstractC0295b.m771a(C4516i.f22167a, this.f27692c, c4462i2, interfaceC3656l0, true, (C5609f) this.f27693d, (Function0) this.f27694e);
                c9663o.m18871p(false);
                return interfaceC4519lM771a;
            default:
                ((Number) obj3).intValue();
                C8372b2.f35460a.m17489a((C4462i) this.f27693d, null, (C8453v1) this.f27694e, this.f27692c, 0L, (C9663o) obj2, 196608);
                return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6249b(boolean z9, C5609f c5609f, Function0 function0) {
        super(3);
        this.f27692c = z9;
        this.f27693d = c5609f;
        this.f27694e = function0;
    }
}
