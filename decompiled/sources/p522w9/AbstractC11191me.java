package p522w9;

import kotlin.jvm.internal.AbstractC6405j;
import lt.C6845c;
import lt.C6846d;
import mt.C7308b;
import p326nt.InterfaceC7650g;

/* JADX INFO: renamed from: w9.me */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11191me {
    /* JADX INFO: renamed from: a */
    public static final C6846d m20490a(C6845c c6845c) {
        AbstractC6405j.m14278f(c6845c, "<this>");
        C7308b c7308b = c6845c.f29803b;
        if (c7308b == null) {
            c7308b = C7308b.f30891l;
        }
        if (c7308b == C7308b.f30891l) {
            return C6846d.f29809H;
        }
        AbstractC6405j.m14278f(c7308b, "<this>");
        C7308b c7308bM15623h = c7308b.m15623h();
        C7308b c7308bM15624i = c7308b.m15624i();
        if (c7308bM15624i != null) {
            C7308b c7308b2 = c7308bM15623h;
            while (true) {
                C7308b c7308bM15623h2 = c7308bM15624i.m15623h();
                c7308b2.m15628m(c7308bM15623h2);
                c7308bM15624i = c7308bM15624i.m15624i();
                if (c7308bM15624i == null) {
                    break;
                }
                c7308b2 = c7308bM15623h2;
            }
        }
        InterfaceC7650g pool = c6845c.f29802a;
        AbstractC6405j.m14278f(pool, "pool");
        return new C6846d(c7308bM15623h, AbstractC11059fe.m20383a(c7308bM15623h), pool);
    }
}
