package r50;

import java.lang.reflect.Method;
import p031b8.C1080c;
import p513vy.C10880s;

/* JADX INFO: renamed from: r50.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8855c0 extends AbstractC8887s0 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f36941d;

    /* JADX INFO: renamed from: e */
    public final Method f36942e;

    /* JADX INFO: renamed from: f */
    public final int f36943f;

    public /* synthetic */ C8855c0(Method method, int i11, int i12) {
        this.f36941d = i12;
        this.f36942e = method;
        this.f36943f = i11;
    }

    @Override // r50.AbstractC8887s0
    /* JADX INFO: renamed from: a */
    public final void mo18134a(C8873l0 c8873l0, Object obj) {
        switch (this.f36941d) {
            case 0:
                C10880s c10880s = (C10880s) obj;
                if (c10880s == null) {
                    throw AbstractC8887s0.m18167n(this.f36942e, this.f36943f, "Headers parameter must not be null.", new Object[0]);
                }
                C1080c c1080c = c8873l0.f36974f;
                c1080c.getClass();
                int size = c10880s.size();
                for (int i11 = 0; i11 < size; i11++) {
                    c1080c.m2689c(c10880s.m20261f(i11), c10880s.m20264k(i11));
                }
                return;
            default:
                if (obj == null) {
                    throw AbstractC8887s0.m18167n(this.f36942e, this.f36943f, "@Url parameter is null.", new Object[0]);
                }
                c8873l0.f36971c = obj.toString();
                return;
        }
    }
}
