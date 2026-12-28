package p021ay;

import cy.C3583d;
import kotlinx.coroutines.RunnableC6423b;
import p203hy.AbstractC5528m;
import p203hy.AbstractC5534s;
import p252jy.C6237f;

/* JADX INFO: renamed from: ay.e0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0881e0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC0887g0 f3919a;

    static {
        String property;
        InterfaceC0887g0 interfaceC0887g0;
        int i11 = AbstractC5534s.f25398a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            C6237f c6237f = AbstractC0899k0.f3948a;
            C3583d c3583d = AbstractC5528m.f25392a;
            C3583d c3583d2 = c3583d.f19415f;
            interfaceC0887g0 = c3583d;
            if (c3583d == null) {
                interfaceC0887g0 = RunnableC6423b.f28161M;
            }
        } else {
            interfaceC0887g0 = RunnableC6423b.f28161M;
        }
        f3919a = interfaceC0887g0;
    }
}
