package p434ry;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p224iv.InterfaceC5836d;
import p224iv.InterfaceC5857u;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: ry.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9309k0 implements InterfaceC5857u {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5857u f38303a;

    public C9309k0(InterfaceC5857u origin) {
        AbstractC6405j.m14278f(origin, "origin");
        this.f38303a = origin;
    }

    @Override // p224iv.InterfaceC5857u
    /* JADX INFO: renamed from: a */
    public final boolean mo13404a() {
        return this.f38303a.mo13404a();
    }

    @Override // p224iv.InterfaceC5857u
    /* JADX INFO: renamed from: d */
    public final List mo13405d() {
        return this.f38303a.mo13405d();
    }

    @Override // p224iv.InterfaceC5857u
    /* JADX INFO: renamed from: e */
    public final InterfaceC5836d mo13406e() {
        return this.f38303a.mo13406e();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        C9309k0 c9309k0 = obj instanceof C9309k0 ? (C9309k0) obj : null;
        InterfaceC5857u interfaceC5857u = c9309k0 != null ? c9309k0.f38303a : null;
        InterfaceC5857u interfaceC5857u2 = this.f38303a;
        if (!AbstractC6405j.m14274b(interfaceC5857u2, interfaceC5857u)) {
            return false;
        }
        InterfaceC5836d interfaceC5836dMo13406e = interfaceC5857u2.mo13406e();
        if (interfaceC5836dMo13406e instanceof KClass) {
            InterfaceC5857u interfaceC5857u3 = obj instanceof InterfaceC5857u ? (InterfaceC5857u) obj : null;
            InterfaceC5836d interfaceC5836dMo13406e2 = interfaceC5857u3 != null ? interfaceC5857u3.mo13406e() : null;
            if (interfaceC5836dMo13406e2 != null && (interfaceC5836dMo13406e2 instanceof KClass)) {
                return AbstractC12670uf.m22192b((KClass) interfaceC5836dMo13406e).equals(AbstractC12670uf.m22192b((KClass) interfaceC5836dMo13406e2));
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f38303a.hashCode();
    }

    public final String toString() {
        return "KTypeWrapper: " + this.f38303a;
    }
}
