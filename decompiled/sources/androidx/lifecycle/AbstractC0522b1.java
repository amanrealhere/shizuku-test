package androidx.lifecycle;

import java.util.Iterator;
import p574y4.C12267b;

/* JADX INFO: renamed from: androidx.lifecycle.b1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0522b1 {

    /* JADX INFO: renamed from: a */
    public final C12267b f2121a = new C12267b();

    /* JADX INFO: renamed from: a */
    public final void m1488a(AutoCloseable autoCloseable, String str) {
        AutoCloseable autoCloseable2;
        C12267b c12267b = this.f2121a;
        if (c12267b != null) {
            if (c12267b.f46491d) {
                C12267b.m21802a(autoCloseable);
                return;
            }
            synchronized (c12267b.f46488a) {
                autoCloseable2 = (AutoCloseable) c12267b.f46489b.put(str, autoCloseable);
            }
            C12267b.m21802a(autoCloseable2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1489b() {
        C12267b c12267b = this.f2121a;
        if (c12267b != null && !c12267b.f46491d) {
            c12267b.f46491d = true;
            synchronized (c12267b.f46488a) {
                try {
                    Iterator it = c12267b.f46489b.values().iterator();
                    while (it.hasNext()) {
                        C12267b.m21802a((AutoCloseable) it.next());
                    }
                    Iterator it2 = c12267b.f46490c.iterator();
                    while (it2.hasNext()) {
                        C12267b.m21802a((AutoCloseable) it2.next());
                    }
                    c12267b.f46490c.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        mo1339d();
    }

    /* JADX INFO: renamed from: c */
    public final AutoCloseable m1490c(String str) {
        AutoCloseable autoCloseable;
        C12267b c12267b = this.f2121a;
        if (c12267b == null) {
            return null;
        }
        synchronized (c12267b.f46488a) {
            autoCloseable = (AutoCloseable) c12267b.f46489b.get(str);
        }
        return autoCloseable;
    }

    /* JADX INFO: renamed from: d */
    public void mo1339d() {
    }
}
