package p609zb;

import p112e5.C4193a;

/* JADX INFO: renamed from: zb.m */
/* JADX INFO: loaded from: classes.dex */
public final class C13086m implements InterfaceC13084k {

    /* JADX INFO: renamed from: a */
    public final Object f48268a = new Object();

    /* JADX INFO: renamed from: b */
    public volatile C4193a f48269b;

    /* JADX INFO: renamed from: c */
    public Object f48270c;

    public C13086m(C4193a c4193a) {
        this.f48269b = c4193a;
    }

    @Override // p609zb.InterfaceC13084k, androidx.core.util.Supplier
    public final Object get() {
        if (this.f48269b != null) {
            synchronized (this.f48268a) {
                try {
                    if (this.f48269b != null) {
                        Object obj = this.f48269b.get();
                        this.f48270c = obj;
                        this.f48269b = null;
                        return obj;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f48270c;
    }

    public final String toString() {
        Object obj = this.f48269b;
        StringBuilder sb2 = new StringBuilder("Suppliers.memoize(");
        if (obj == null) {
            obj = "<supplier that returned " + this.f48270c + ">";
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }
}
