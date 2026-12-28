package p578y9;

import p602z2.C12972h;
import p602z2.C12975k;
import p602z2.C12977m;
import p602z2.InterfaceC12973i;

/* JADX INFO: renamed from: y9.xe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12723xe {
    /* JADX INFO: renamed from: a */
    public static C12975k m22240a(InterfaceC12973i interfaceC12973i) {
        C12972h c12972h = new C12972h();
        c12972h.f47975c = new C12977m();
        C12975k c12975k = new C12975k(c12972h);
        c12972h.f47974b = c12975k;
        c12972h.f47973a = interfaceC12973i.getClass();
        try {
            Object objMo2799c = interfaceC12973i.mo2799c(c12972h);
            if (objMo2799c == null) {
                return c12975k;
            }
            c12972h.f47973a = objMo2799c;
            return c12975k;
        } catch (Exception e2) {
            c12975k.f47979b.m22513h(e2);
            return c12975k;
        }
    }
}
