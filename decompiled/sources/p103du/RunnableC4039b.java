package p103du;

import au.EnumC0781a;
import java.util.concurrent.atomic.AtomicReference;
import p530wt.InterfaceC11515a;
import p530wt.InterfaceC11516b;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: du.b */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC4039b extends AtomicReference implements InterfaceC12092a, Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20897a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f20898b;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC4039b(InterfaceC11515a interfaceC11515a) {
        this.f20898b = (AtomicReference) interfaceC11515a;
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        switch (this.f20897a) {
            case 0:
                EnumC0781a.m2309a(this);
                break;
            default:
                EnumC0781a.m2309a(this);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.concurrent.atomic.AtomicReference, wt.a] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20897a) {
            case 0:
                ((AtomicReference) this.f20898b).onComplete();
                break;
            default:
                ((InterfaceC11516b) this.f20898b).onSuccess(0L);
                break;
        }
    }

    public RunnableC4039b(InterfaceC11516b interfaceC11516b) {
        this.f20898b = interfaceC11516b;
    }
}
