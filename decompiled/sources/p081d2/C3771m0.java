package p081d2;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.C6412q;
import p042c2.InterfaceC1464r1;
import p108e0.C4098b1;
import p108e0.C4104d1;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: d2.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3771m0 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20113b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20114c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f20115d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f20116e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3771m0(InterfaceC1464r1 interfaceC1464r1, C3810w0 c3810w0, Function2 function2, int i11) {
        super(2);
        this.f20113b = 1;
        this.f20116e = interfaceC1464r1;
        this.f20114c = c3810w0;
        this.f20115d = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f20113b) {
            case 0:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    AbstractC3740e1.m11076a((C3790r) this.f20116e, (C3810w0) this.f20114c, (Function2) this.f20115d, c9663o, 0);
                }
                break;
            case 1:
                ((Number) obj2).intValue();
                AbstractC3740e1.m11076a((InterfaceC1464r1) this.f20116e, (C3810w0) this.f20114c, (Function2) this.f20115d, (C9663o) obj, C9629d.m18758P(1));
                break;
            default:
                float fFloatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                C6412q c6412q = (C6412q) this.f20116e;
                float f11 = fFloatValue - c6412q.f28152a;
                C4104d1 c4104d1 = (C4104d1) this.f20114c;
                C4098b1 c4098b1 = (C4098b1) this.f20115d;
                long jM11551g = c4104d1.m11551g(c4104d1.m11547c(f11));
                C4104d1 c4104d2 = c4098b1.f21013a;
                c6412q.f28152a += c4104d1.m11547c(c4104d1.m11550f(C4104d1.m11545a(c4104d2, c4104d2.f21032h, jM11551g, 1)));
                break;
        }
        return Unit.f28134a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3771m0(Object obj, Object obj2, Object obj3, int i11) {
        super(2);
        this.f20113b = i11;
        this.f20116e = obj;
        this.f20114c = obj2;
        this.f20115d = obj3;
    }
}
