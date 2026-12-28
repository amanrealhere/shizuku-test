package eu;

import p522w9.AbstractC10980bb;
import p530wt.InterfaceC11516b;
import p530wt.InterfaceC11517c;
import p578y9.AbstractC12469jc;
import p578y9.AbstractC12471je;

/* JADX INFO: renamed from: eu.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4300b extends AbstractC12469jc {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11517c f21563a;

    public C4300b(InterfaceC11517c interfaceC11517c) {
        this.f21563a = interfaceC11517c;
    }

    @Override // p578y9.AbstractC12469jc
    /* JADX INFO: renamed from: b */
    public final void mo11765b(InterfaceC11516b interfaceC11516b) {
        C4299a c4299a = new C4299a(interfaceC11516b);
        interfaceC11516b.mo10785b(c4299a);
        try {
            this.f21563a.mo2798a(c4299a);
        } catch (Throwable th2) {
            AbstractC12471je.m21986a(th2);
            if (c4299a.m11764c(th2)) {
                return;
            }
            AbstractC10980bb.m20340b(th2);
        }
    }
}
