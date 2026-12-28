package pr;

import dagger.internal.Provider;

/* JADX INFO: renamed from: pr.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8254c implements Provider {

    /* JADX INFO: renamed from: c */
    public static final Object f34780c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile Provider f34781a;

    /* JADX INFO: renamed from: b */
    public volatile Object f34782b;

    @Override // p269ku.InterfaceC6439a
    public final Object get() {
        Object obj = this.f34782b;
        if (obj != f34780c) {
            return obj;
        }
        Provider provider = this.f34781a;
        if (provider == null) {
            return this.f34782b;
        }
        Object obj2 = provider.get();
        this.f34782b = obj2;
        this.f34781a = null;
        return obj2;
    }
}
