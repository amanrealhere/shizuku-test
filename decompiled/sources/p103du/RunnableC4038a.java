package p103du;

import au.C0784d;
import au.EnumC0781a;
import java.util.concurrent.atomic.AtomicReference;
import p115e8.C4208e;
import p522w9.AbstractC10980bb;
import p530wt.InterfaceC11515a;
import p562xt.InterfaceC12092a;
import p578y9.AbstractC12471je;

/* JADX INFO: renamed from: du.a */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC4038a extends AtomicReference implements InterfaceC11515a, InterfaceC12092a, Runnable {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f20894a;

    /* JADX INFO: renamed from: b */
    public final C0784d f20895b = new C0784d();

    /* JADX INFO: renamed from: c */
    public final C4208e f20896c;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC4038a(InterfaceC11515a interfaceC11515a, C4208e c4208e) {
        this.f20894a = (AtomicReference) interfaceC11515a;
        this.f20896c = c4208e;
    }

    @Override // p530wt.InterfaceC11515a, p530wt.InterfaceC11516b
    /* JADX INFO: renamed from: b */
    public final void mo10785b(InterfaceC12092a interfaceC12092a) {
        EnumC0781a.m2311c(this, interfaceC12092a);
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        EnumC0781a.m2309a(this);
        this.f20895b.dispose();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.concurrent.atomic.AtomicReference, wt.a] */
    @Override // p530wt.InterfaceC11515a, p530wt.InterfaceC11516b
    public final void onComplete() {
        this.f20894a.onComplete();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.concurrent.atomic.AtomicReference, wt.a] */
    @Override // p530wt.InterfaceC11515a, p530wt.InterfaceC11516b
    public final void onError(Throwable th2) {
        this.f20894a.onError(th2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4208e c4208e = this.f20896c;
        c4208e.getClass();
        try {
            c4208e.m11670b0(this);
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th2) {
            AbstractC12471je.m21986a(th2);
            AbstractC10980bb.m20340b(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }
}
