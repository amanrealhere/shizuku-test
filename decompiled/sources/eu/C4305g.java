package eu;

import au.EnumC0781a;
import java.util.concurrent.TimeUnit;
import p103du.RunnableC4039b;
import p530wt.AbstractC11520f;
import p530wt.InterfaceC11516b;
import p578y9.AbstractC12469jc;

/* JADX INFO: renamed from: eu.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4305g extends AbstractC12469jc {

    /* JADX INFO: renamed from: a */
    public final long f21573a;

    /* JADX INFO: renamed from: b */
    public final AbstractC11520f f21574b;

    public C4305g(long j11, AbstractC11520f abstractC11520f) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f21573a = j11;
        this.f21574b = abstractC11520f;
    }

    @Override // p578y9.AbstractC12469jc
    /* JADX INFO: renamed from: b */
    public final void mo11765b(InterfaceC11516b interfaceC11516b) {
        RunnableC4039b runnableC4039b = new RunnableC4039b(interfaceC11516b);
        interfaceC11516b.mo10785b(runnableC4039b);
        EnumC0781a.m2310b(runnableC4039b, this.f21574b.mo12634c(runnableC4039b, this.f21573a, TimeUnit.SECONDS));
    }
}
