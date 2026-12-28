package p450t0;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: t0.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9622b0 implements InterfaceC9656l1 {

    /* JADX INFO: renamed from: a */
    public final Function1 f39749a;

    /* JADX INFO: renamed from: b */
    public InterfaceC9626c0 f39750b;

    public C9622b0(Function1 function1) {
        this.f39749a = function1;
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: b */
    public final void mo3034b() {
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: c */
    public final void mo3035c() {
        InterfaceC9626c0 interfaceC9626c0 = this.f39750b;
        if (interfaceC9626c0 != null) {
            interfaceC9626c0.dispose();
        }
        this.f39750b = null;
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: d */
    public final void mo3036d() {
        this.f39750b = (InterfaceC9626c0) this.f39749a.invoke(C9629d.f39771h);
    }
}
