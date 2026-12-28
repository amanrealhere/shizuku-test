package p403qr;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: qr.q */
/* JADX INFO: loaded from: classes2.dex */
public class C8657q {

    /* JADX INFO: renamed from: c */
    public static final Logger f36422c = Logger.getLogger(C8657q.class.getName());

    /* JADX INFO: renamed from: d */
    public static final C8657q f36423d = new C8657q();

    /* JADX INFO: renamed from: a */
    public final InterfaceC8653o1 f36424a;

    /* JADX INFO: renamed from: b */
    public final int f36425b;

    public C8657q(C8657q c8657q, InterfaceC8653o1 interfaceC8653o1) {
        c8657q.getClass();
        this.f36424a = interfaceC8653o1;
        int i11 = c8657q.f36425b + 1;
        this.f36425b = i11;
        if (i11 == 1000) {
            f36422c.log(Level.SEVERE, "Context ancestry chain length is abnormally long. This suggests an error in application code. Length exceeded: 1000", (Throwable) new Exception());
        }
    }

    /* JADX INFO: renamed from: b */
    public static C8657q m17821b() {
        ((C8609a2) AbstractC8651o.f36421a).getClass();
        C8657q c8657q = (C8657q) C8609a2.f36303b.get();
        C8657q c8657q2 = f36423d;
        if (c8657q == null) {
            c8657q = c8657q2;
        }
        return c8657q == null ? c8657q2 : c8657q;
    }

    /* JADX INFO: renamed from: a */
    public final C8657q m17822a() {
        ((C8609a2) AbstractC8651o.f36421a).getClass();
        ThreadLocal threadLocal = C8609a2.f36303b;
        C8657q c8657q = (C8657q) threadLocal.get();
        C8657q c8657q2 = f36423d;
        if (c8657q == null) {
            c8657q = c8657q2;
        }
        threadLocal.set(this);
        return c8657q == null ? c8657q2 : c8657q;
    }

    /* JADX INFO: renamed from: c */
    public final void m17823c(C8657q c8657q) {
        if (c8657q == null) {
            throw new NullPointerException("toAttach");
        }
        C8609a2 c8609a2 = (C8609a2) AbstractC8651o.f36421a;
        ThreadLocal threadLocal = C8609a2.f36303b;
        c8609a2.getClass();
        C8657q c8657q2 = (C8657q) threadLocal.get();
        C8657q c8657q3 = f36423d;
        if (c8657q2 == null) {
            c8657q2 = c8657q3;
        }
        if (c8657q2 != this) {
            C8609a2.f36302a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (c8657q != c8657q3) {
            threadLocal.set(c8657q);
        } else {
            threadLocal.set(null);
        }
    }

    public C8657q() {
        this.f36424a = null;
        this.f36425b = 0;
    }
}
