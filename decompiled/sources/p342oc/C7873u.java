package p342oc;

import java.util.HashMap;
import p373pc.C8218c;

/* JADX INFO: renamed from: oc.u */
/* JADX INFO: loaded from: classes.dex */
public final class C7873u extends AbstractC7874v {

    /* JADX INFO: renamed from: c */
    public static final HashMap f32746c = new HashMap(100);

    /* JADX INFO: renamed from: d */
    public static final C7873u f32747d = m16614f(C8218c.f34703k2);

    /* JADX INFO: renamed from: a */
    public final C8218c f32748a;

    /* JADX INFO: renamed from: b */
    public C7872t f32749b;

    static {
        m16614f(C8218c.f34706n2);
        m16614f(C8218c.f34707o2);
        m16614f(C8218c.f34708p2);
        m16614f(C8218c.f34709q2);
        m16614f(C8218c.f34710r2);
        m16614f(C8218c.f34713t2);
        m16614f(C8218c.f34712s2);
        m16614f(C8218c.f34714u2);
        m16614f(C8218c.f34715v2);
        m16614f(C8218c.f34716w2);
        m16614f(C8218c.f34717x2);
        m16614f(C8218c.f34718y2);
        m16614f(C8218c.f34719z2);
        m16614f(C8218c.f34686A2);
        m16614f(C8218c.f34688C2);
        m16614f(C8218c.f34687B2);
        m16614f(C8218c.f34690E2);
    }

    public C7873u(C8218c c8218c) {
        if (c8218c == null) {
            throw new NullPointerException("type == null");
        }
        if (c8218c == C8218c.f34700h2) {
            throw new UnsupportedOperationException("KNOWN_NULL is not representable");
        }
        this.f32748a = c8218c;
        this.f32749b = null;
    }

    /* JADX INFO: renamed from: f */
    public static C7873u m16614f(C8218c c8218c) {
        C7873u c7873u;
        HashMap map = f32746c;
        synchronized (map) {
            try {
                c7873u = (C7873u) map.get(c8218c);
                if (c7873u == null) {
                    c7873u = new C7873u(c8218c);
                    map.put(c8218c, c7873u);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c7873u;
    }

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        return this.f32748a.mo13896a();
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: d */
    public final int mo16605d(AbstractC7853a abstractC7853a) {
        return this.f32748a.f34720a.compareTo(((C7873u) abstractC7853a).f32748a.f34720a);
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: e */
    public final String mo16606e() {
        return "type";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7873u) {
            return this.f32748a == ((C7873u) obj).f32748a;
        }
        return false;
    }

    @Override // p373pc.InterfaceC8219d
    public final C8218c getType() {
        return C8218c.f34702j2;
    }

    public final int hashCode() {
        return this.f32748a.f34720a.hashCode();
    }

    public final String toString() {
        return "type{" + this.f32748a.mo13896a() + '}';
    }
}
