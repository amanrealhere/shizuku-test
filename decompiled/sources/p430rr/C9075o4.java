package p430rr;

import p403qr.InterfaceC8620d1;

/* JADX INFO: renamed from: rr.o4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9075o4 implements InterfaceC9089q4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f37644a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9038j2 f37645b;

    public C9075o4(C9038j2 c9038j2, Object obj) {
        this.f37645b = c9038j2;
        this.f37644a = obj;
    }

    @Override // p430rr.InterfaceC9089q4
    /* JADX INFO: renamed from: a */
    public final void mo18380a(C9124v4 c9124v4) {
        c9124v4.f37884a.mo18304d(((InterfaceC8620d1) this.f37645b.f37503a.f31299f).mo12326b(this.f37644a));
        c9124v4.f37884a.flush();
    }
}
