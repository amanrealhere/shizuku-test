package p156fu;

import au.EnumC0781a;
import hu.AbstractC5471a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import p004a3.AbstractC0073a;
import p522w9.AbstractC10980bb;
import p530wt.InterfaceC11521g;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: fu.d */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC4890d extends AtomicReference implements InterfaceC11521g, Runnable, InterfaceC12092a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11521g f23322a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference f23323b;

    /* JADX INFO: renamed from: c */
    public final long f23324c;

    /* JADX INFO: renamed from: d */
    public final TimeUnit f23325d;

    public RunnableC4890d(InterfaceC11521g interfaceC11521g) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f23322a = interfaceC11521g;
        this.f23324c = 2L;
        this.f23325d = timeUnit;
        this.f23323b = new AtomicReference();
    }

    @Override // p530wt.InterfaceC11521g, p530wt.InterfaceC11515a, p530wt.InterfaceC11516b
    /* JADX INFO: renamed from: b */
    public final void mo10785b(InterfaceC12092a interfaceC12092a) {
        EnumC0781a.m2311c(this, interfaceC12092a);
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        EnumC0781a.m2309a(this);
        EnumC0781a.m2309a(this.f23323b);
    }

    @Override // p530wt.InterfaceC11521g, p530wt.InterfaceC11515a, p530wt.InterfaceC11516b
    public final void onError(Throwable th2) {
        InterfaceC12092a interfaceC12092a = (InterfaceC12092a) get();
        EnumC0781a enumC0781a = EnumC0781a.DISPOSED;
        if (interfaceC12092a == enumC0781a || !compareAndSet(interfaceC12092a, enumC0781a)) {
            AbstractC10980bb.m20340b(th2);
        } else {
            EnumC0781a.m2309a(this.f23323b);
            this.f23322a.onError(th2);
        }
    }

    @Override // p530wt.InterfaceC11521g, p530wt.InterfaceC11516b
    public final void onSuccess(Object obj) {
        InterfaceC12092a interfaceC12092a = (InterfaceC12092a) get();
        EnumC0781a enumC0781a = EnumC0781a.DISPOSED;
        if (interfaceC12092a == enumC0781a || !compareAndSet(interfaceC12092a, enumC0781a)) {
            return;
        }
        EnumC0781a.m2309a(this.f23323b);
        this.f23322a.onSuccess(obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC12092a interfaceC12092a = (InterfaceC12092a) get();
        EnumC0781a enumC0781a = EnumC0781a.DISPOSED;
        if (interfaceC12092a == enumC0781a || !compareAndSet(interfaceC12092a, enumC0781a)) {
            return;
        }
        if (interfaceC12092a != null) {
            interfaceC12092a.dispose();
        }
        int i11 = AbstractC5471a.f25212a;
        StringBuilder sbM169u = AbstractC0073a.m169u(this.f23324c, "The source did not signal an event for ", " ");
        sbM169u.append(this.f23325d.toString().toLowerCase());
        sbM169u.append(" and has been terminated.");
        this.f23322a.onError(new TimeoutException(sbM169u.toString()));
    }
}
