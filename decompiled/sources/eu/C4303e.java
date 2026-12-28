package eu;

import cu.C3563b;
import p530wt.InterfaceC11516b;
import p578y9.AbstractC12469jc;

/* JADX INFO: renamed from: eu.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4303e extends AbstractC12469jc {

    /* JADX INFO: renamed from: a */
    public final AbstractC12469jc f21569a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21570b;

    /* JADX INFO: renamed from: c */
    public final Object f21571c;

    public C4303e(AbstractC12469jc abstractC12469jc, Object obj, int i11) {
        this.f21570b = i11;
        this.f21569a = abstractC12469jc;
        this.f21571c = obj;
    }

    @Override // p578y9.AbstractC12469jc
    /* JADX INFO: renamed from: b */
    public final void mo11765b(InterfaceC11516b interfaceC11516b) {
        switch (this.f21570b) {
            case 0:
                this.f21569a.m21984a(new C4302d(interfaceC11516b, this));
                break;
            default:
                C3563b c3563b = new C3563b(interfaceC11516b, 2);
                interfaceC11516b.mo10785b(c3563b);
                ((C4305g) this.f21571c).m21984a((C4304f) c3563b.f19399c);
                this.f21569a.m21984a(c3563b);
                break;
        }
    }
}
