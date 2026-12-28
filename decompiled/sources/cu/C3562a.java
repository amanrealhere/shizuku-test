package cu;

import hu.AbstractC5471a;
import java.util.concurrent.CountDownLatch;
import p530wt.InterfaceC11515a;
import p530wt.InterfaceC11516b;
import p530wt.InterfaceC11521g;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: cu.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3562a extends CountDownLatch implements InterfaceC11521g, InterfaceC11515a, InterfaceC11516b {

    /* JADX INFO: renamed from: a */
    public Object f19393a;

    /* JADX INFO: renamed from: b */
    public Throwable f19394b;

    /* JADX INFO: renamed from: c */
    public InterfaceC12092a f19395c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f19396d;

    /* JADX INFO: renamed from: a */
    public final Object m10784a() {
        if (getCount() != 0) {
            try {
                await();
            } catch (InterruptedException e2) {
                this.f19396d = true;
                InterfaceC12092a interfaceC12092a = this.f19395c;
                if (interfaceC12092a != null) {
                    interfaceC12092a.dispose();
                }
                throw AbstractC5471a.m13014a(e2);
            }
        }
        Throwable th2 = this.f19394b;
        if (th2 == null) {
            return this.f19393a;
        }
        throw AbstractC5471a.m13014a(th2);
    }

    @Override // p530wt.InterfaceC11521g, p530wt.InterfaceC11515a, p530wt.InterfaceC11516b
    /* JADX INFO: renamed from: b */
    public final void mo10785b(InterfaceC12092a interfaceC12092a) {
        this.f19395c = interfaceC12092a;
        if (this.f19396d) {
            interfaceC12092a.dispose();
        }
    }

    @Override // p530wt.InterfaceC11515a, p530wt.InterfaceC11516b
    public final void onComplete() {
        countDown();
    }

    @Override // p530wt.InterfaceC11521g, p530wt.InterfaceC11515a, p530wt.InterfaceC11516b
    public final void onError(Throwable th2) {
        this.f19394b = th2;
        countDown();
    }

    @Override // p530wt.InterfaceC11521g, p530wt.InterfaceC11516b
    public final void onSuccess(Object obj) {
        this.f19393a = obj;
        countDown();
    }
}
