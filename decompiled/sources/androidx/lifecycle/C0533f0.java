package androidx.lifecycle;

import android.os.Handler;
import android.os.Looper;
import p012ab.RunnableC0209u;
import p515w.C10889a;
import p515w.C10891c;
import p578y9.AbstractC12401ff;

/* JADX INFO: renamed from: androidx.lifecycle.f0 */
/* JADX INFO: loaded from: classes.dex */
public class C0533f0 extends AbstractC0530e0 {
    @Override // androidx.lifecycle.AbstractC0530e0
    /* JADX INFO: renamed from: d */
    public final void mo1501d(Object obj) {
        AbstractC0530e0.m1498a("setValue");
        this.f2141g++;
        this.f2139e = obj;
        m1500c(null);
    }

    /* JADX INFO: renamed from: e */
    public final void m1502e(AbstractC12401ff abstractC12401ff) {
        boolean z9;
        synchronized (this.f2135a) {
            z9 = this.f2140f == AbstractC0530e0.f2134k;
            this.f2140f = abstractC12401ff;
        }
        if (z9) {
            C10889a c10889aM20283a = C10889a.m20283a();
            RunnableC0209u runnableC0209u = this.f2144j;
            C10891c c10891c = c10889aM20283a.f43423a;
            if (c10891c.f43427c == null) {
                synchronized (c10891c.f43425a) {
                    try {
                        if (c10891c.f43427c == null) {
                            c10891c.f43427c = Handler.createAsync(Looper.getMainLooper());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            c10891c.f43427c.post(runnableC0209u);
        }
    }
}
