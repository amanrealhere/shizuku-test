package pr;

import dagger.internal.Provider;

/* JADX INFO: renamed from: pr.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8252a implements Provider {

    /* JADX INFO: renamed from: c */
    public static final Object f34776c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile Provider f34777a;

    /* JADX INFO: renamed from: b */
    public volatile Object f34778b;

    /* JADX INFO: renamed from: a */
    public static Provider m17351a(Provider provider) {
        if (provider instanceof C8252a) {
            return provider;
        }
        C8252a c8252a = new C8252a();
        c8252a.f34778b = f34776c;
        c8252a.f34777a = provider;
        return c8252a;
    }

    @Override // p269ku.InterfaceC6439a
    public final Object get() {
        Object obj;
        Object obj2 = this.f34778b;
        Object obj3 = f34776c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.f34778b;
            if (obj == obj3) {
                obj = this.f34777a.get();
                Object obj4 = this.f34778b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.f34778b = obj;
                this.f34777a = null;
            }
        }
        return obj;
    }
}
