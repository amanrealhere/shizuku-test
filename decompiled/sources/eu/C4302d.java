package eu;

import au.EnumC0781a;
import ca.C1603a;
import io.reactivex.exceptions.CompositeException;
import p522w9.AbstractC10980bb;
import p530wt.InterfaceC11516b;
import p562xt.InterfaceC12092a;
import p578y9.AbstractC12471je;
import p621zt.InterfaceC13184b;

/* JADX INFO: renamed from: eu.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4302d implements InterfaceC11516b, InterfaceC12092a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11516b f21566a;

    /* JADX INFO: renamed from: b */
    public final C4303e f21567b;

    /* JADX INFO: renamed from: c */
    public InterfaceC12092a f21568c;

    public C4302d(InterfaceC11516b interfaceC11516b, C4303e c4303e) {
        this.f21566a = interfaceC11516b;
        this.f21567b = c4303e;
    }

    /* JADX INFO: renamed from: a */
    public final void m11766a() {
        try {
            this.f21567b.getClass();
        } catch (Throwable th2) {
            AbstractC12471je.m21986a(th2);
            AbstractC10980bb.m20340b(th2);
        }
    }

    @Override // p530wt.InterfaceC11516b
    /* JADX INFO: renamed from: b */
    public final void mo10785b(InterfaceC12092a interfaceC12092a) {
        InterfaceC12092a interfaceC12092a2 = this.f21568c;
        if (interfaceC12092a == null) {
            AbstractC10980bb.m20340b(new NullPointerException("next is null"));
        } else if (interfaceC12092a2 != null) {
            interfaceC12092a.dispose();
            AbstractC10980bb.m20340b(new C1603a("Disposable already set!", 8));
        } else {
            this.f21568c = interfaceC12092a;
            this.f21566a.mo10785b(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11767c(Throwable th2) {
        try {
            ((InterfaceC13184b) this.f21567b.f21571c).mo574e(th2);
        } catch (Throwable th3) {
            AbstractC12471je.m21986a(th3);
            th2 = new CompositeException(th2, th3);
        }
        this.f21568c = EnumC0781a.DISPOSED;
        this.f21566a.onError(th2);
        m11766a();
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        try {
            this.f21567b.getClass();
        } catch (Throwable th2) {
            AbstractC12471je.m21986a(th2);
            AbstractC10980bb.m20340b(th2);
        }
        this.f21568c.dispose();
        this.f21568c = EnumC0781a.DISPOSED;
    }

    @Override // p530wt.InterfaceC11516b
    public final void onComplete() {
        InterfaceC12092a interfaceC12092a = this.f21568c;
        EnumC0781a enumC0781a = EnumC0781a.DISPOSED;
        if (interfaceC12092a == enumC0781a) {
            return;
        }
        try {
            this.f21567b.getClass();
            this.f21568c = enumC0781a;
            this.f21566a.onComplete();
            m11766a();
        } catch (Throwable th2) {
            AbstractC12471je.m21986a(th2);
            m11767c(th2);
        }
    }

    @Override // p530wt.InterfaceC11516b
    public final void onError(Throwable th2) {
        if (this.f21568c == EnumC0781a.DISPOSED) {
            AbstractC10980bb.m20340b(th2);
        } else {
            m11767c(th2);
        }
    }

    @Override // p530wt.InterfaceC11516b
    public final void onSuccess(Object obj) {
        InterfaceC12092a interfaceC12092a = this.f21568c;
        EnumC0781a enumC0781a = EnumC0781a.DISPOSED;
        if (interfaceC12092a == enumC0781a) {
            return;
        }
        this.f21568c = enumC0781a;
        this.f21566a.onSuccess(obj);
        m11766a();
    }
}
