package p609zb;

import java.io.Serializable;
import p112e5.C4193a;

/* JADX INFO: renamed from: zb.l */
/* JADX INFO: loaded from: classes.dex */
public final class C13085l implements InterfaceC13084k, Serializable {

    /* JADX INFO: renamed from: a */
    public final transient Object f48264a = new Object();

    /* JADX INFO: renamed from: b */
    public final C4193a f48265b;

    /* JADX INFO: renamed from: c */
    public volatile transient boolean f48266c;

    /* JADX INFO: renamed from: d */
    public transient Object f48267d;

    public C13085l(C4193a c4193a) {
        this.f48265b = c4193a;
    }

    @Override // p609zb.InterfaceC13084k, androidx.core.util.Supplier
    public final Object get() {
        if (!this.f48266c) {
            synchronized (this.f48264a) {
                try {
                    if (!this.f48266c) {
                        Object obj = this.f48265b.get();
                        this.f48267d = obj;
                        this.f48266c = true;
                        return obj;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f48267d;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder("Suppliers.memoize(");
        if (this.f48266c) {
            obj = "<supplier that returned " + this.f48267d + ">";
        } else {
            obj = this.f48265b;
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }
}
