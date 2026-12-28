package cu;

import au.C0784d;
import au.EnumC0781a;
import eu.C4304f;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import p004a3.AbstractC0073a;
import p234j5.C6099a;
import p522w9.AbstractC10980bb;
import p530wt.InterfaceC11515a;
import p530wt.InterfaceC11516b;
import p562xt.InterfaceC12092a;
import p578y9.AbstractC12471je;
import p621zt.InterfaceC13183a;
import p621zt.InterfaceC13184b;
import yt.C12891b;

/* JADX INFO: renamed from: cu.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3563b extends AtomicReference implements InterfaceC11515a, InterfaceC12092a, InterfaceC13184b, InterfaceC11516b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19397a;

    /* JADX INFO: renamed from: b */
    public final Object f19398b;

    /* JADX INFO: renamed from: c */
    public final Object f19399c;

    public C3563b(C6099a c6099a) {
        this.f19397a = 0;
        this.f19398b = this;
        this.f19399c = c6099a;
    }

    /* JADX INFO: renamed from: a */
    public void m10786a() {
        if (EnumC0781a.m2309a(this)) {
            ((InterfaceC11516b) this.f19398b).onError(new TimeoutException());
        }
    }

    @Override // p530wt.InterfaceC11515a, p530wt.InterfaceC11516b
    /* JADX INFO: renamed from: b */
    public final void mo10785b(InterfaceC12092a interfaceC12092a) {
        switch (this.f19397a) {
            case 0:
                EnumC0781a.m2311c(this, interfaceC12092a);
                break;
            case 1:
                EnumC0781a.m2311c(this, interfaceC12092a);
                break;
            default:
                EnumC0781a.m2311c(this, interfaceC12092a);
                break;
        }
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        switch (this.f19397a) {
            case 0:
                EnumC0781a.m2309a(this);
                break;
            case 1:
                EnumC0781a.m2309a(this);
                ((C0784d) this.f19398b).dispose();
                break;
            default:
                EnumC0781a.m2309a(this);
                EnumC0781a.m2309a((C4304f) this.f19399c);
                break;
        }
    }

    @Override // p621zt.InterfaceC13184b
    /* JADX INFO: renamed from: e */
    public void mo574e(Throwable th2) {
        AbstractC10980bb.m20340b(new C12891b(AbstractC0073a.m163o("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | ", th2), th2));
    }

    @Override // p530wt.InterfaceC11515a, p530wt.InterfaceC11516b
    public final void onComplete() {
        switch (this.f19397a) {
            case 0:
                try {
                    ((InterfaceC13183a) this.f19399c).run();
                } catch (Throwable th2) {
                    AbstractC12471je.m21986a(th2);
                    AbstractC10980bb.m20340b(th2);
                }
                lazySet(EnumC0781a.DISPOSED);
                break;
            case 1:
                ((InterfaceC11516b) this.f19399c).onComplete();
                break;
            default:
                EnumC0781a.m2309a((C4304f) this.f19399c);
                EnumC0781a enumC0781a = EnumC0781a.DISPOSED;
                if (getAndSet(enumC0781a) != enumC0781a) {
                    ((InterfaceC11516b) this.f19398b).onComplete();
                }
                break;
        }
    }

    @Override // p530wt.InterfaceC11515a, p530wt.InterfaceC11516b
    public final void onError(Throwable th2) {
        switch (this.f19397a) {
            case 0:
                try {
                    ((InterfaceC13184b) this.f19398b).mo574e(th2);
                } catch (Throwable th3) {
                    AbstractC12471je.m21986a(th3);
                    AbstractC10980bb.m20340b(th3);
                }
                lazySet(EnumC0781a.DISPOSED);
                break;
            case 1:
                ((InterfaceC11516b) this.f19399c).onError(th2);
                break;
            default:
                EnumC0781a.m2309a((C4304f) this.f19399c);
                EnumC0781a enumC0781a = EnumC0781a.DISPOSED;
                if (getAndSet(enumC0781a) == enumC0781a) {
                    AbstractC10980bb.m20340b(th2);
                } else {
                    ((InterfaceC11516b) this.f19398b).onError(th2);
                }
                break;
        }
    }

    @Override // p530wt.InterfaceC11516b
    public void onSuccess(Object obj) {
        switch (this.f19397a) {
            case 1:
                ((InterfaceC11516b) this.f19399c).onSuccess(obj);
                break;
            default:
                EnumC0781a.m2309a((C4304f) this.f19399c);
                EnumC0781a enumC0781a = EnumC0781a.DISPOSED;
                if (getAndSet(enumC0781a) != enumC0781a) {
                    ((InterfaceC11516b) this.f19398b).onSuccess(obj);
                }
                break;
        }
    }

    public C3563b(InterfaceC13184b interfaceC13184b, InterfaceC13183a interfaceC13183a) {
        this.f19397a = 0;
        this.f19398b = interfaceC13184b;
        this.f19399c = interfaceC13183a;
    }

    public C3563b(InterfaceC11516b interfaceC11516b, int i11) {
        this.f19397a = i11;
        switch (i11) {
            case 2:
                this.f19398b = interfaceC11516b;
                this.f19399c = new C4304f(this);
                break;
            default:
                this.f19399c = interfaceC11516b;
                this.f19398b = new C0784d();
                break;
        }
    }
}
