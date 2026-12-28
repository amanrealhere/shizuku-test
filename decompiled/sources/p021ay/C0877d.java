package p021ay;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ay.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C0877d implements InterfaceC0895j {

    /* JADX INFO: renamed from: a */
    public final C0874c[] f3905a;

    public C0877d(C0874c[] c0874cArr) {
        this.f3905a = c0874cArr;
    }

    @Override // p021ay.InterfaceC0895j
    /* JADX INFO: renamed from: a */
    public final void mo2341a(Throwable th2) {
        m2342b();
    }

    /* JADX INFO: renamed from: b */
    public final void m2342b() {
        for (C0874c c0874c : this.f3905a) {
            InterfaceC0905m0 interfaceC0905m0 = c0874c.f3902f;
            if (interfaceC0905m0 == null) {
                AbstractC6405j.m14283k("handle");
                throw null;
            }
            interfaceC0905m0.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f3905a + ']';
    }
}
