package j20;

import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import p279l6.AbstractC6651u;

/* JADX INFO: renamed from: j20.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C6010m implements InterfaceC6018u {

    /* JADX INFO: renamed from: a */
    public boolean f26905a;

    /* JADX INFO: renamed from: b */
    public boolean f26906b;

    /* JADX INFO: renamed from: c */
    public Object f26907c;

    /* JADX INFO: renamed from: a */
    public void m13776a() {
        synchronized (this) {
            try {
                if (this.f26905a) {
                    return;
                }
                this.f26905a = true;
                this.f26906b = true;
                C3058g c3058g = (C3058g) this.f26907c;
                if (c3058g != null) {
                    try {
                        Runnable runnable = (Runnable) c3058g.f18460b;
                        AbstractC6651u abstractC6651u = (AbstractC6651u) c3058g.f18461c;
                        Runnable runnable2 = (Runnable) c3058g.f18462d;
                        if (runnable == null) {
                            abstractC6651u.cancel();
                            runnable2.run();
                        } else {
                            runnable.run();
                        }
                    } catch (Throwable th2) {
                        synchronized (this) {
                            this.f26906b = false;
                            notifyAll();
                            throw th2;
                        }
                    }
                }
                synchronized (this) {
                    this.f26906b = false;
                    notifyAll();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // j20.InterfaceC6018u
    /* JADX INFO: renamed from: k */
    public InterfaceC6019v mo538k(InterfaceC6019v interfaceC6019v) {
        AbstractC6013p abstractC6013p = (AbstractC6013p) this.f26907c;
        C6022y c6022y = interfaceC6019v instanceof C6022y ? (C6022y) interfaceC6019v : null;
        if (c6022y == null) {
            c6022y = new C6022y();
            c6022y.f26932a = false;
            c6022y.f26933b = false;
            c6022y.f26934c = false;
        }
        if (!c6022y.f26932a) {
            if (!c6022y.f26933b) {
                if (!this.f26905a && !abstractC6013p.mo13788r()) {
                    c6022y.f26932a = true;
                    return c6022y;
                }
                c6022y.f26933b = true;
            }
            if (this.f26906b && !c6022y.f26934c) {
                if (!abstractC6013p.mo13789s()) {
                    c6022y.f26932a = true;
                    return c6022y;
                }
                c6022y.f26934c = true;
            }
        }
        return c6022y;
    }
}
