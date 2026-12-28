package p081d2;

import android.view.View;
import bv.InterfaceC1205a;
import bv.InterfaceC1210f;
import com.samsung.android.app.smartcapture.R;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.AbstractC0977g;
import p109e1.AbstractC4166b;
import p450t0.C9629d;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.C9668p1;
import p450t0.C9674r1;

/* JADX INFO: renamed from: d2.r2 */
/* JADX INFO: loaded from: classes.dex */
public final class C3793r2 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20249b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3797s2 f20250c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function2 f20251d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3793r2(C3797s2 c3797s2, Function2 function2, int i11) {
        super(2);
        this.f20249b = i11;
        this.f20250c = c3797s2;
        this.f20251d = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i11 = this.f20249b;
        Unit unit = Unit.f28134a;
        Function2 function2 = this.f20251d;
        C3797s2 c3797s2 = this.f20250c;
        int i12 = 0;
        switch (i11) {
            case 0:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    AbstractC3787q0.m11118a(c3797s2.f20260a, function2, c9663o, 0);
                }
                break;
            default:
                C9663o c9663o2 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                } else {
                    C3790r c3790r = c3797s2.f20260a;
                    Object tag = c3790r.getTag(R.id.inspection_slot_table_set);
                    Continuation continuation = null;
                    Set set = (!(tag instanceof Set) || ((tag instanceof InterfaceC1205a) && !(tag instanceof InterfaceC1210f))) ? null : (Set) tag;
                    if (set == null) {
                        Object parent = c3790r.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof InterfaceC1205a) && !(tag2 instanceof InterfaceC1210f))) ? null : (Set) tag2;
                    }
                    int i13 = 1;
                    if (set != null) {
                        set.add(c9663o2.f39896c);
                        c9663o2.f39909p = true;
                        c9663o2.f39879B = true;
                        c9663o2.f39896c.m18899f();
                        c9663o2.f39884G.m18899f();
                        C9674r1 c9674r1 = c9663o2.f39885H;
                        C9668p1 c9668p1 = c9674r1.f39954a;
                        c9674r1.f39958e = c9668p1.f39941L;
                        c9674r1.f39959f = c9668p1.f39942M;
                    }
                    boolean zM18863h = c9663o2.m18863h(c3797s2);
                    Object objM18834G = c9663o2.m18834G();
                    C9664o0 c9664o0 = C9654l.f39858a;
                    if (zM18863h || objM18834G == c9664o0) {
                        objM18834G = new C3789q2(c3797s2, continuation, i12);
                        c9663o2.m18852Z(objM18834G);
                    }
                    C9629d.m18763d(c3790r, (Function2) objM18834G, c9663o2);
                    boolean zM18863h2 = c9663o2.m18863h(c3797s2);
                    Object objM18834G2 = c9663o2.m18834G();
                    if (zM18863h2 || objM18834G2 == c9664o0) {
                        objM18834G2 = new C3789q2(c3797s2, continuation, i13);
                        c9663o2.m18852Z(objM18834G2);
                    }
                    C9629d.m18763d(c3790r, (Function2) objM18834G2, c9663o2);
                    C9629d.m18760a(AbstractC4166b.f21256a.mo18739a(set), AbstractC0977g.m2520b(-1193460702, new C3793r2(c3797s2, function2, i12), c9663o2), c9663o2, 56);
                }
                break;
        }
        return unit;
    }
}
