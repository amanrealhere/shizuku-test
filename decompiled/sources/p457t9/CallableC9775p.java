package p457t9;

import java.util.Map;
import java.util.concurrent.Callable;
import p172g9.C5103f;
import p474u9.C10076b9;
import p500v9.C10734f;
import p522w9.C11379wg;
import p545x9.C11796la;
import p578y9.C12491kg;
import p580yb.AbstractC12787o;
import p580yb.AbstractC12798z;
import p580yb.C12761a;
import p580yb.C12796x;

/* JADX INFO: renamed from: t9.p */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC9775p implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40167a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40168b;

    public /* synthetic */ CallableC9775p(int i11, Object obj) {
        this.f40167a = i11;
        this.f40168b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f40167a) {
            case 0:
                C9777r c9777r = (C9777r) this.f40168b;
                c9777r.getClass();
                return C5103f.f23991c.m12579a(c9777r.f40172a);
            case 1:
                C10076b9 c10076b9 = (C10076b9) this.f40168b;
                c10076b9.getClass();
                return C5103f.f23991c.m12579a(c10076b9.f41128g);
            case 2:
                C10734f c10734f = (C10734f) this.f40168b;
                c10734f.getClass();
                return C5103f.f23991c.m12579a(c10734f.f42861a);
            case 3:
                C11379wg c11379wg = (C11379wg) this.f40168b;
                c11379wg.getClass();
                return C5103f.f23991c.m12579a(c11379wg.f44249g);
            case 4:
                C11796la c11796la = (C11796la) this.f40168b;
                c11796la.getClass();
                return C5103f.f23991c.m12579a(c11796la.f45378g);
            case 5:
                C12491kg c12491kg = (C12491kg) this.f40168b;
                c12491kg.getClass();
                return C5103f.f23991c.m12579a(c12491kg.f46802g);
            default:
                AbstractC12798z abstractC12798z = (AbstractC12798z) this.f40168b;
                C12761a c12761aMo22275h = abstractC12798z.mo22275h();
                Map mapM22289j = AbstractC12798z.f47359H;
                String str = ((AbstractC12787o) abstractC12798z).f47322L;
                if (str != null) {
                    mapM22289j = AbstractC12787o.m22289j(str, mapM22289j);
                }
                return C12796x.m22293a(c12761aMo22275h, mapM22289j);
        }
    }
}
