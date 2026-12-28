package androidx.compose.foundation.lazy.layout;

import android.view.View;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.AbstractC0015b1;
import p003a2.C0020d0;
import p003a2.C0024e1;
import p041c1.InterfaceC1318c;
import p081d2.AbstractC3787q0;
import p108e0.C4123k;
import p135f1.InterfaceC4519l;
import p143f9.C4679l;
import p180h0.C5211k;
import p206i0.AbstractC5549c0;
import p206i0.AbstractC5573o0;
import p206i0.C5547b0;
import p206i0.C5577r;
import p206i0.InterfaceC5571n0;
import p206i0.RunnableC5546b;
import p450t0.C9622b0;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.InterfaceC9679t0;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0292b extends AbstractC6406k implements Function3 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5547b0 f1310b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4519l f1311c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function2 f1312d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC9679t0 f1313e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0292b(C5547b0 c5547b0, InterfaceC4519l interfaceC4519l, Function2 function2, InterfaceC9679t0 interfaceC9679t0) {
        super(3);
        this.f1310b = c5547b0;
        this.f1311c = interfaceC4519l;
        this.f1312d = function2;
        this.f1313e = interfaceC9679t0;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        InterfaceC4519l interfaceC4519lMo11932d;
        InterfaceC1318c interfaceC1318c = (InterfaceC1318c) obj;
        C9663o c9663o = (C9663o) obj2;
        ((Number) obj3).intValue();
        Object objM18834G = c9663o.m18834G();
        C9664o0 c9664o0 = C9654l.f39858a;
        if (objM18834G == c9664o0) {
            objM18834G = new C5577r(interfaceC1318c, new C5211k(this.f1313e, 1));
            c9663o.m18852Z(objM18834G);
        }
        C5577r c5577r = (C5577r) objM18834G;
        Object objM18834G2 = c9663o.m18834G();
        if (objM18834G2 == c9664o0) {
            objM18834G2 = new C0024e1(new C4679l(c5577r));
            c9663o.m18852Z(objM18834G2);
        }
        C0024e1 c0024e1 = (C0024e1) objM18834G2;
        C5547b0 c5547b0 = this.f1310b;
        if (c5547b0 != null) {
            c9663o.m18843Q(205264983);
            c9663o.m18843Q(6622915);
            InterfaceC5571n0 interfaceC5571n0 = AbstractC5573o0.f25499a;
            if (interfaceC5571n0 != null) {
                c9663o.m18843Q(1213893039);
                c9663o.m18871p(false);
            } else {
                c9663o.m18843Q(1213931944);
                View view = (View) c9663o.m18866k(AbstractC3787q0.f20156f);
                boolean zM18861f = c9663o.m18861f(view);
                Object objM18834G3 = c9663o.m18834G();
                if (zM18861f || objM18834G3 == c9664o0) {
                    objM18834G3 = new RunnableC5546b(view);
                    c9663o.m18852Z(objM18834G3);
                }
                interfaceC5571n0 = (RunnableC5546b) objM18834G3;
                c9663o.m18871p(false);
            }
            c9663o.m18871p(false);
            Object[] objArr = {c5547b0, c5577r, c0024e1, interfaceC5571n0};
            boolean zM18861f2 = c9663o.m18861f(c5547b0) | c9663o.m18863h(c5577r) | c9663o.m18863h(c0024e1) | c9663o.m18863h(interfaceC5571n0);
            Object objM18834G4 = c9663o.m18834G();
            if (zM18861f2 || objM18834G4 == c9664o0) {
                objM18834G4 = new C4123k(c5547b0, c5577r, c0024e1, interfaceC5571n0);
                c9663o.m18852Z(objM18834G4);
            }
            Function1 function1 = (Function1) objM18834G4;
            boolean zM18861f3 = false;
            for (Object obj4 : Arrays.copyOf(objArr, 4)) {
                zM18861f3 |= c9663o.m18861f(obj4);
            }
            Object objM18834G5 = c9663o.m18834G();
            if (zM18861f3 || objM18834G5 == c9664o0) {
                c9663o.m18852Z(new C9622b0(function1));
            }
            c9663o.m18871p(false);
        } else {
            c9663o.m18843Q(205858881);
            c9663o.m18871p(false);
        }
        int i11 = AbstractC5549c0.f25439b;
        InterfaceC4519l interfaceC4519l = this.f1311c;
        if (c5547b0 != null && (interfaceC4519lMo11932d = interfaceC4519l.mo11932d(new TraversablePrefetchStateModifierElement(c5547b0))) != null) {
            interfaceC4519l = interfaceC4519lMo11932d;
        }
        boolean zM18861f4 = c9663o.m18861f(c5577r);
        Function2 function2 = this.f1312d;
        boolean zM18861f5 = zM18861f4 | c9663o.m18861f(function2);
        Object objM18834G6 = c9663o.m18834G();
        if (zM18861f5 || objM18834G6 == c9664o0) {
            objM18834G6 = new C0020d0(6, c5577r, function2);
            c9663o.m18852Z(objM18834G6);
        }
        AbstractC0015b1.m58b(c0024e1, interfaceC4519l, (Function2) objM18834G6, c9663o, 8);
        return Unit.f28134a;
    }
}
