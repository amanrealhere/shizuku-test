package p156fu;

import au.EnumC0781a;
import java.util.concurrent.TimeUnit;
import p143f9.C4679l;
import p234j5.C6099a;
import p530wt.AbstractC11520f;
import p530wt.InterfaceC11521g;
import p578y9.AbstractC12487kc;

/* JADX INFO: renamed from: fu.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4889c extends AbstractC12487kc {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23319a = 1;

    /* JADX INFO: renamed from: b */
    public final AbstractC12487kc f23320b;

    /* JADX INFO: renamed from: c */
    public final Object f23321c;

    public C4889c(C4888b c4888b, AbstractC11520f abstractC11520f) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f23320b = c4888b;
        this.f23321c = abstractC11520f;
    }

    @Override // p578y9.AbstractC12487kc
    /* JADX INFO: renamed from: b */
    public final void mo12346b(InterfaceC11521g interfaceC11521g) {
        switch (this.f23319a) {
            case 0:
                ((C4889c) this.f23320b).m21997a(new C4679l(4, this, interfaceC11521g));
                break;
            default:
                TimeUnit timeUnit = TimeUnit.SECONDS;
                RunnableC4890d runnableC4890d = new RunnableC4890d(interfaceC11521g);
                interfaceC11521g.mo10785b(runnableC4890d);
                EnumC0781a.m2310b(runnableC4890d.f23323b, ((AbstractC11520f) this.f23321c).mo12634c(runnableC4890d, 2L, timeUnit));
                ((C4888b) this.f23320b).m21997a(runnableC4890d);
                break;
        }
    }

    public C4889c(C4889c c4889c, C6099a c6099a) {
        this.f23320b = c4889c;
        this.f23321c = c6099a;
    }
}
