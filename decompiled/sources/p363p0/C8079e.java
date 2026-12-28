package p363p0;

import android.view.View;
import android.view.ViewGroup;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import p004a3.AbstractC0073a;
import p079d0.InterfaceC3656l0;
import p079d0.InterfaceC3658m0;
import p081d2.AbstractC3787q0;
import p134f0.C4462i;
import p299m1.C7064p;
import p305m7.C7224m;
import p450t0.C9629d;
import p450t0.C9654l;
import p450t0.C9658m0;
import p450t0.C9663o;
import p450t0.InterfaceC9679t0;
import p494v2.C10644e;

/* JADX INFO: renamed from: p0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C8079e implements InterfaceC3656l0 {

    /* JADX INFO: renamed from: a */
    public final boolean f34160a;

    /* JADX INFO: renamed from: b */
    public final float f34161b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9679t0 f34162c;

    public C8079e(boolean z9, float f11, InterfaceC9679t0 interfaceC9679t0) {
        this.f34160a = z9;
        this.f34161b = f11;
        this.f34162c = interfaceC9679t0;
    }

    @Override // p079d0.InterfaceC3656l0
    /* JADX INFO: renamed from: b */
    public final InterfaceC3658m0 mo10887b(C4462i c4462i, C9663o c9663o) {
        long jMo17168b;
        c9663o.m18843Q(988743187);
        InterfaceC8091q interfaceC8091q = (InterfaceC8091q) c9663o.m18866k(AbstractC8093s.f34213a);
        InterfaceC9679t0 interfaceC9679t0 = this.f34162c;
        if (((C7064p) interfaceC9679t0.getValue()).f30212a != 16) {
            c9663o.m18843Q(-303571590);
            c9663o.m18871p(false);
            jMo17168b = ((C7064p) interfaceC9679t0.getValue()).f30212a;
        } else {
            c9663o.m18843Q(-303521246);
            jMo17168b = interfaceC8091q.mo17168b(c9663o);
            c9663o.m18871p(false);
        }
        InterfaceC9679t0 interfaceC9679t0M18751I = C9629d.m18751I(new C7064p(jMo17168b), c9663o);
        InterfaceC9679t0 interfaceC9679t0M18751I2 = C9629d.m18751I(interfaceC8091q.mo17167a(c9663o), c9663o);
        c9663o.m18843Q(331259447);
        ViewGroup viewGroupM17179b = AbstractC8094t.m17179b((View) c9663o.m18866k(AbstractC3787q0.f20156f));
        boolean zM18861f = c9663o.m18861f(c4462i) | c9663o.m18861f(this) | c9663o.m18861f(viewGroupM17179b);
        Object objM18834G = c9663o.m18834G();
        Object obj = C9654l.f39858a;
        if (zM18861f || objM18834G == obj) {
            Object c8075a = new C8075a(this.f34160a, this.f34161b, interfaceC9679t0M18751I, interfaceC9679t0M18751I2, viewGroupM17179b);
            c9663o.m18852Z(c8075a);
            objM18834G = c8075a;
        }
        C8075a c8075a2 = (C8075a) objM18834G;
        c9663o.m18871p(false);
        boolean zM18861f2 = c9663o.m18861f(c4462i) | c9663o.m18863h(c8075a2);
        Object objM18834G2 = c9663o.m18834G();
        if (zM18861f2 || objM18834G2 == obj) {
            objM18834G2 = new C7224m(c4462i, c8075a2, null, 5);
            c9663o.m18852Z(objM18834G2);
        }
        Function2 function2 = (Function2) objM18834G2;
        CoroutineContext coroutineContextMo18809h = c9663o.f39895b.mo18809h();
        boolean zM18861f3 = c9663o.m18861f(c4462i) | c9663o.m18861f(c8075a2);
        Object objM18834G3 = c9663o.m18834G();
        if (zM18861f3 || objM18834G3 == obj) {
            objM18834G3 = new C9658m0(coroutineContextMo18809h, function2);
            c9663o.m18852Z(objM18834G3);
        }
        c9663o.m18871p(false);
        return c8075a2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8079e)) {
            return false;
        }
        C8079e c8079e = (C8079e) obj;
        return this.f34160a == c8079e.f34160a && C10644e.m19969a(this.f34161b, c8079e.f34161b) && this.f34162c.equals(c8079e.f34162c);
    }

    public final int hashCode() {
        return this.f34162c.hashCode() + AbstractC0073a.m149a(this.f34161b, Boolean.hashCode(this.f34160a) * 31, 31);
    }
}
