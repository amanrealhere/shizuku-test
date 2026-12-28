package p341ob;

import ac.AbstractC0220f;
import ac.C0231q;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import p431rt.AbstractC9163g;
import p431rt.AbstractC9173q;
import p431rt.C9157a;
import p431rt.C9160d;
import p431rt.C9167k;
import p431rt.C9171o;
import p431rt.EnumC9161e;
import p509vt.C10806c;
import p545x9.AbstractC11857r;
import p545x9.AbstractC11936x6;
import p578y9.AbstractC12580pf;
import pt.C8271a;
import st.C9526a;

/* JADX INFO: renamed from: ob.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7850n {

    /* JADX INFO: renamed from: a */
    public static final Logger f32716a = Logger.getLogger(AbstractC7850n.class.getName());

    /* JADX INFO: renamed from: b */
    public static final String f32717b = "Sent." + C7844h.class.getName() + ".execute";

    /* JADX INFO: renamed from: c */
    public static final C9171o f32718c;

    /* JADX INFO: renamed from: d */
    public static final AtomicLong f32719d;

    /* JADX INFO: renamed from: e */
    public static volatile C8271a f32720e;

    /* JADX INFO: renamed from: f */
    public static volatile C10806c f32721f;

    static {
        AbstractC9173q.f38042a.getClass();
        f32718c = C9171o.f38040a;
        f32719d = new AtomicLong();
        f32720e = null;
        f32721f = null;
        try {
            f32720e = new C8271a();
            f32721f = new C10806c((byte) 0, 13);
        } catch (Exception e2) {
            f32716a.log(Level.WARNING, "Cannot initialize default OpenCensus HTTP propagation text format.", (Throwable) e2);
        }
        try {
            C9526a c9526a = (C9526a) AbstractC9173q.f38042a.f38036a.f34116b;
            C0231q c0231qM523v = AbstractC0220f.m523v(f32717b);
            c9526a.getClass();
            AbstractC11936x6.m21322a(c0231qM523v, "spanNames");
            synchronized (c9526a.f39163a) {
                c9526a.f39163a.addAll(c0231qM523v);
            }
        } catch (Exception e11) {
            f32716a.log(Level.WARNING, "Cannot register default OpenCensus span names for collection.", (Throwable) e11);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C9157a m16600a(Integer num) {
        C9167k c9167k;
        if (num == null) {
            c9167k = C9167k.f38028d;
        } else if (AbstractC11857r.m21190a(num.intValue())) {
            c9167k = C9167k.f38027c;
        } else {
            int iIntValue = num.intValue();
            if (iIntValue == 400) {
                c9167k = C9167k.f38029e;
            } else if (iIntValue == 401) {
                c9167k = C9167k.f38032h;
            } else if (iIntValue == 403) {
                c9167k = C9167k.f38031g;
            } else if (iIntValue == 404) {
                c9167k = C9167k.f38030f;
            } else if (iIntValue != 412) {
                c9167k = iIntValue != 500 ? C9167k.f38028d : C9167k.f38034j;
            } else {
                c9167k = C9167k.f38033i;
            }
        }
        return new C9157a(false, c9167k);
    }

    /* JADX INFO: renamed from: b */
    public static void m16601b(AbstractC9163g abstractC9163g, EnumC9161e enumC9161e) {
        AbstractC12580pf.m22108e(abstractC9163g != null, "span should not be null.");
        f32719d.getAndIncrement();
        AbstractC11936x6.m21322a(enumC9161e, "type");
        ((C9160d) abstractC9163g).getClass();
    }
}
