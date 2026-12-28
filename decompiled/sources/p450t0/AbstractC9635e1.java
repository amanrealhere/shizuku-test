package p450t0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: t0.e1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9635e1 {

    /* JADX INFO: renamed from: a */
    public final C9661n0 f39773a;

    public AbstractC9635e1(Function0 function0) {
        this.f39773a = new C9661n0(function0);
    }

    /* JADX INFO: renamed from: a */
    public abstract C9638f1 mo18739a(Object obj);

    /* JADX INFO: renamed from: b */
    public InterfaceC9628c2 mo18786b() {
        return this.f39773a;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC9628c2 m18787c(C9638f1 c9638f1, InterfaceC9628c2 interfaceC9628c2) {
        InterfaceC9628c2 interfaceC9628c3;
        Object obj;
        Object obj2 = null;
        if (!(interfaceC9628c2 instanceof C9634e0)) {
            if (interfaceC9628c2 instanceof C9624b2) {
                boolean z9 = c9638f1.f39780b;
                Object obj3 = c9638f1.f39783e;
                if ((z9 || obj3 != null) && !c9638f1.f39782d) {
                    if (z9) {
                        obj3 = null;
                    } else if (obj3 == null) {
                        C9629d.m18779t("Unexpected form of a provided value");
                        throw null;
                    }
                    C9624b2 c9624b2 = (C9624b2) interfaceC9628c2;
                    boolean zM14274b = AbstractC6405j.m14274b(obj3, c9624b2.f39756a);
                    interfaceC9628c3 = c9624b2;
                    if (!zM14274b) {
                    }
                }
            } else if (interfaceC9628c2 instanceof C9690x) {
                c9638f1.getClass();
            }
            interfaceC9628c3 = null;
        } else if (c9638f1.f39782d) {
            C9634e0 c9634e0 = (C9634e0) interfaceC9628c2;
            C9619a1 c9619a1 = c9634e0.f39772a;
            if (c9638f1.f39780b) {
                obj = null;
            } else {
                obj = c9638f1.f39783e;
                if (obj == null) {
                    C9629d.m18779t("Unexpected form of a provided value");
                    throw null;
                }
            }
            c9619a1.setValue(obj);
            interfaceC9628c3 = c9634e0;
        } else {
            interfaceC9628c3 = null;
        }
        if (interfaceC9628c3 != null) {
            return interfaceC9628c3;
        }
        boolean z11 = c9638f1.f39782d;
        Object obj4 = c9638f1.f39783e;
        if (z11) {
            InterfaceC9689w1 interfaceC9689w1 = c9638f1.f39781c;
            if (interfaceC9689w1 == null) {
                interfaceC9689w1 = C9664o0.f39924f;
            }
            return new C9634e0(C9629d.m18748F(obj4, interfaceC9689w1));
        }
        if (!c9638f1.f39780b) {
            if (obj4 == null) {
                C9629d.m18779t("Unexpected form of a provided value");
                throw null;
            }
            obj2 = obj4;
        }
        return new C9624b2(obj2);
    }
}
