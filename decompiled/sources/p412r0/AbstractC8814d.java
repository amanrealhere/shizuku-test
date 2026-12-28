package p412r0;

import android.view.View;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import p024b1.C0972b;
import p077ct.C3542c;
import p081d2.AbstractC3787q0;
import p163g0.C4940a;
import p163g0.C4942a1;
import p256k2.C6286c0;
import p256k2.C6301o;
import p256k2.C6302p;
import p299m1.C7064p;
import p382q0.AbstractC8416m0;
import p382q0.AbstractC8454v2;
import p450t0.C9629d;
import p450t0.C9638f1;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9687w;

/* JADX INFO: renamed from: r0.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8814d {

    /* JADX INFO: renamed from: a */
    public static final C6302p f36759a = new C6302p(new C6301o());

    /* JADX INFO: renamed from: a */
    public static final void m18061a(long j11, C6286c0 c6286c0, C0972b c0972b, C9663o c9663o, int i11) throws Throwable {
        int i12;
        c9663o.m18844R(-716124955);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18860e(j11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18861f(c6286c0) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c9663o.m18863h(c0972b) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            C9687w c9687w = AbstractC8454v2.f35872a;
            C9629d.m18761b(new C9638f1[]{AbstractC8416m0.f35693a.mo18739a(new C7064p(j11)), c9687w.mo18739a(((C6286c0) c9663o.m18866k(c9687w)).m14129c(c6286c0))}, c0972b, c9663o, ((i12 >> 3) & 112) | 8);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8817g(j11, c6286c0, c0972b, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C4940a m18062b(C9663o c9663o) {
        C4942a1 c4942a1;
        WeakHashMap weakHashMap = C4942a1.f23432u;
        View view = (View) c9663o.m18866k(AbstractC3787q0.f20156f);
        WeakHashMap weakHashMap2 = C4942a1.f23432u;
        synchronized (weakHashMap2) {
            try {
                Object c4942a2 = weakHashMap2.get(view);
                if (c4942a2 == null) {
                    c4942a2 = new C4942a1(view);
                    weakHashMap2.put(view, c4942a2);
                }
                c4942a1 = (C4942a1) c4942a2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        boolean zM18863h = c9663o.m18863h(c4942a1) | c9663o.m18863h(view);
        Object objM18834G = c9663o.m18834G();
        if (zM18863h || objM18834G == C9654l.f39858a) {
            objM18834G = new C3542c(15, c4942a1, view);
            c9663o.m18852Z(objM18834G);
        }
        C9629d.m18762c(c4942a1, (Function1) objM18834G, c9663o);
        return c4942a1.f23439g;
    }
}
