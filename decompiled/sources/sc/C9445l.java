package sc;

import p581yc.InterfaceC12799a;

/* JADX INFO: renamed from: sc.l */
/* JADX INFO: loaded from: classes.dex */
public final class C9445l implements InterfaceC12799a {

    /* JADX INFO: renamed from: c */
    public static final Object f38858c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile Object f38859a = f38858c;

    /* JADX INFO: renamed from: b */
    public volatile InterfaceC12799a f38860b;

    public C9445l(InterfaceC12799a interfaceC12799a) {
        this.f38860b = interfaceC12799a;
    }

    @Override // p581yc.InterfaceC12799a
    public final Object get() {
        Object obj;
        Object obj2 = this.f38859a;
        Object obj3 = f38858c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f38859a;
                if (obj == obj3) {
                    obj = this.f38860b.get();
                    this.f38859a = obj;
                    this.f38860b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
