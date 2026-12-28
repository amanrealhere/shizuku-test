package p443s8;

import p269ku.InterfaceC6439a;

/* JADX INFO: renamed from: s8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C9426a implements InterfaceC6439a {

    /* JADX INFO: renamed from: c */
    public static final Object f38821c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9427b f38822a;

    /* JADX INFO: renamed from: b */
    public volatile Object f38823b;

    /* JADX INFO: renamed from: a */
    public static InterfaceC6439a m18588a(InterfaceC9427b interfaceC9427b) {
        if (interfaceC9427b instanceof C9426a) {
            return interfaceC9427b;
        }
        C9426a c9426a = new C9426a();
        c9426a.f38823b = f38821c;
        c9426a.f38822a = interfaceC9427b;
        return c9426a;
    }

    @Override // p269ku.InterfaceC6439a
    public final Object get() {
        Object obj;
        Object obj2 = this.f38823b;
        Object obj3 = f38821c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f38823b;
                if (obj == obj3) {
                    obj = this.f38822a.get();
                    Object obj4 = this.f38823b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f38823b = obj;
                    this.f38822a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
