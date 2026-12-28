package p578y9;

import java.util.concurrent.Executor;
import md.C7249d;
import md.C7253h;
import p525wd.InterfaceC11447g;
import p611zd.C13123a;
import p611zd.C13126d;
import p611zd.C13127e;

/* JADX INFO: renamed from: y9.bc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12326bc {
    /* JADX INFO: renamed from: a */
    public static C13126d m21857a(InterfaceC11447g interfaceC11447g) {
        C13127e c13127e = (C13127e) C7253h.m15604c().m15606a(C13127e.class);
        C13123a c13123a = (C13123a) c13127e.f48328a.m15600c(interfaceC11447g);
        C7249d c7249d = c13127e.f48329b;
        Executor executorMo561c = interfaceC11447g.mo561c();
        if (executorMo561c != null) {
            c7249d.getClass();
        } else {
            executorMo561c = (Executor) c7249d.f30711a.get();
        }
        return new C13126d(c13123a, executorMo561c, AbstractC12527mg.m22047a(interfaceC11447g.mo560b()), interfaceC11447g);
    }
}
