package eu;

import ca.C1603a;
import p522w9.AbstractC10980bb;
import p530wt.InterfaceC11516b;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: eu.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4301c implements InterfaceC11516b, InterfaceC12092a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11516b f21564a;

    /* JADX INFO: renamed from: b */
    public InterfaceC12092a f21565b;

    public C4301c(InterfaceC11516b interfaceC11516b) {
        this.f21564a = interfaceC11516b;
    }

    @Override // p530wt.InterfaceC11516b
    /* JADX INFO: renamed from: b */
    public final void mo10785b(InterfaceC12092a interfaceC12092a) {
        InterfaceC12092a interfaceC12092a2 = this.f21565b;
        if (interfaceC12092a == null) {
            AbstractC10980bb.m20340b(new NullPointerException("next is null"));
        } else if (interfaceC12092a2 != null) {
            interfaceC12092a.dispose();
            AbstractC10980bb.m20340b(new C1603a("Disposable already set!", 8));
        } else {
            this.f21565b = interfaceC12092a;
            this.f21564a.mo10785b(this);
        }
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        this.f21565b.dispose();
    }

    @Override // p530wt.InterfaceC11516b
    public final void onComplete() {
        this.f21564a.onComplete();
    }

    @Override // p530wt.InterfaceC11516b
    public final void onError(Throwable th2) {
        this.f21564a.onComplete();
    }

    @Override // p530wt.InterfaceC11516b
    public final void onSuccess(Object obj) {
        this.f21564a.onSuccess(obj);
    }
}
