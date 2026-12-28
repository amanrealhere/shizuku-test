package p382q0;

import androidx.compose.foundation.layout.AbstractC0289b;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import mu.AbstractC7333p;
import p003a2.C0045n0;
import p003a2.C0056t;
import p003a2.InterfaceC0035i0;
import p004a3.AbstractC0073a;
import p024b1.AbstractC0977g;
import p024b1.C0972b;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p135f1.AbstractC4520m;
import p135f1.InterfaceC4519l;
import p163g0.EnumC4958g0;
import p203hy.C5518c;
import p450t0.C9629d;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.C9684v;
import p450t0.InterfaceC9631d1;

/* JADX INFO: renamed from: q0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C8387f extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35554b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function2 f35555c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0972b f35556d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8387f(Function2 function2, C0972b c0972b, int i11) {
        super(2);
        this.f35554b = i11;
        this.f35555c = function2;
        this.f35556d = c0972b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i11 = this.f35554b;
        Unit unit = Unit.f28134a;
        C0972b c0972b = this.f35556d;
        Function2 function2 = this.f35555c;
        int i12 = 0;
        switch (i11) {
            case 0:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    c9663o.m18843Q(1497073862);
                    if (function2 != null) {
                        function2.invoke(c9663o, 0);
                    }
                    c9663o.m18871p(false);
                    c0972b.invoke(c9663o, 0);
                }
                break;
            case 1:
                C9663o c9663o2 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                } else {
                    float f11 = AbstractC8399i.f35610a;
                    AbstractC8399i.m17502b(AbstractC0977g.m2520b(1887135077, new C8387f(function2, c0972b, i12), c9663o2), c9663o2, 438);
                }
                break;
            case 2:
                C9663o c9663o3 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o3.m18879x()) {
                    c9663o3.m18838L();
                } else {
                    AbstractC8429p1.m17519c(function2, c0972b, c9663o3, 0);
                }
                break;
            default:
                C9663o c9663o4 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o4.m18879x()) {
                    c9663o4.m18838L();
                } else {
                    Object objM18834G = c9663o4.m18834G();
                    C9664o0 c9664o0 = C9654l.f39858a;
                    if (objM18834G == c9664o0) {
                        C9684v c9684v = new C9684v(C9629d.m18780u(c9663o4));
                        c9663o4.m18852Z(c9684v);
                        objM18834G = c9684v;
                    }
                    C5518c c5518c = ((C9684v) objM18834G).f40004a;
                    Object objM18834G2 = c9663o4.m18834G();
                    if (objM18834G2 == c9664o0) {
                        objM18834G2 = new C8405j1(c5518c);
                        c9663o4.m18852Z(objM18834G2);
                    }
                    C8405j1 c8405j1 = (C8405j1) objM18834G2;
                    InterfaceC4519l interfaceC4519lM745c = AbstractC0289b.m745c(EnumC4958g0.Min);
                    C0972b c0972b2 = new C0972b(new C0056t(0, AbstractC7333p.m15780j(function2, c0972b)), -1953651383, true);
                    Object objM18834G3 = c9663o4.m18834G();
                    if (objM18834G3 == c9664o0) {
                        objM18834G3 = new C0045n0(c8405j1);
                        c9663o4.m18852Z(objM18834G3);
                    }
                    InterfaceC0035i0 interfaceC0035i0 = (InterfaceC0035i0) objM18834G3;
                    int i13 = c9663o4.f39893P;
                    InterfaceC9631d1 interfaceC9631d1M18868m = c9663o4.m18868m();
                    InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM745c, c9663o4);
                    InterfaceC1441k.f5830g.getClass();
                    C1435i c1435i = C1438j.f5799b;
                    c9663o4.m18846T();
                    if (c9663o4.f39892O) {
                        c9663o4.m18867l(c1435i);
                    } else {
                        c9663o4.m18858c0();
                    }
                    C9629d.m18755M(interfaceC0035i0, C1438j.f5803f, c9663o4);
                    C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o4);
                    C1432h c1432h = C1438j.f5804g;
                    if (c9663o4.f39892O || !AbstractC6405j.m14274b(c9663o4.m18834G(), Integer.valueOf(i13))) {
                        AbstractC0073a.m173y(i13, c9663o4, i13, c1432h);
                    }
                    C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o4);
                    c0972b2.invoke(c9663o4, 0);
                    c9663o4.m18871p(true);
                }
                break;
        }
        return unit;
    }
}
