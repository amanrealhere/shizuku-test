package p156fu;

import p139f5.C4583h0;
import p530wt.InterfaceC11521g;
import p578y9.AbstractC12471je;
import p578y9.AbstractC12487kc;

/* JADX INFO: renamed from: fu.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4888b extends AbstractC12487kc {

    /* JADX INFO: renamed from: a */
    public final C4583h0 f23318a;

    public C4888b(C4583h0 c4583h0) {
        this.f23318a = c4583h0;
    }

    @Override // p578y9.AbstractC12487kc
    /* JADX INFO: renamed from: b */
    public final void mo12346b(InterfaceC11521g interfaceC11521g) {
        C4887a c4887a = new C4887a(interfaceC11521g);
        interfaceC11521g.mo10785b(c4887a);
        try {
            this.f23318a.m12022a(c4887a);
        } catch (Throwable th2) {
            AbstractC12471je.m21986a(th2);
            c4887a.m12344b(th2);
        }
    }
}
