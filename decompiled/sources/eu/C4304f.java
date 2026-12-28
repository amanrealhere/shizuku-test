package eu;

import au.EnumC0781a;
import cu.C3563b;
import java.util.concurrent.atomic.AtomicReference;
import p522w9.AbstractC10980bb;
import p530wt.InterfaceC11516b;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: eu.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4304f extends AtomicReference implements InterfaceC11516b {

    /* JADX INFO: renamed from: a */
    public final C3563b f21572a;

    public C4304f(C3563b c3563b) {
        this.f21572a = c3563b;
    }

    @Override // p530wt.InterfaceC11516b
    /* JADX INFO: renamed from: b */
    public final void mo10785b(InterfaceC12092a interfaceC12092a) {
        EnumC0781a.m2311c(this, interfaceC12092a);
    }

    @Override // p530wt.InterfaceC11516b
    public final void onComplete() {
        this.f21572a.m10786a();
    }

    @Override // p530wt.InterfaceC11516b
    public final void onError(Throwable th2) {
        C3563b c3563b = this.f21572a;
        c3563b.getClass();
        if (EnumC0781a.m2309a(c3563b)) {
            ((InterfaceC11516b) c3563b.f19398b).onError(th2);
        } else {
            AbstractC10980bb.m20340b(th2);
        }
    }

    @Override // p530wt.InterfaceC11516b
    public final void onSuccess(Object obj) {
        this.f21572a.m10786a();
    }
}
