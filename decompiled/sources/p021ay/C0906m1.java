package p021ay;

import kotlinx.coroutines.Job;

/* JADX INFO: renamed from: ay.m1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0906m1 implements InterfaceC0905m0, InterfaceC0913p {

    /* JADX INFO: renamed from: a */
    public static final C0906m1 f3959a = new C0906m1();

    @Override // p021ay.InterfaceC0905m0
    public final void dispose() {
    }

    @Override // p021ay.InterfaceC0913p
    /* JADX INFO: renamed from: e */
    public final boolean mo2464e(Throwable th2) {
        return false;
    }

    @Override // p021ay.InterfaceC0913p
    public final Job getParent() {
        return null;
    }

    public final String toString() {
        return "NonDisposableHandle";
    }
}
