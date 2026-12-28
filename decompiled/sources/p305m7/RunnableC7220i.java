package p305m7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p318n7.C7502h;
import p522w9.AbstractC11061fg;
import p602z2.C12978n;
import p606z6.AbstractC13064w;
import p606z6.C13066y;

/* JADX INFO: renamed from: m7.i */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7220i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12978n f30642a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC7218g f30643b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f30644c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ BinderC7221j f30645d;

    public RunnableC7220i(BinderC7221j binderC7221j, C12978n c12978n, InterfaceC7218g interfaceC7218g, String str) {
        this.f30645d = binderC7221j;
        this.f30642a = c12978n;
        this.f30643b = interfaceC7218g;
        this.f30644c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                RunnableC7219h.m15531b(this.f30643b, AbstractC11061fg.m20385a(new C7502h((AbstractC13064w) this.f30642a.f47981b.get())));
                synchronized (BinderC7221j.f30648p) {
                    this.f30645d.f30653l.remove(this.f30644c);
                    this.f30645d.f30654m.remove(this.f30644c);
                }
            } catch (InterruptedException | ExecutionException e2) {
                RunnableC7219h.m15530a(this.f30643b, e2);
                synchronized (BinderC7221j.f30648p) {
                    this.f30645d.f30653l.remove(this.f30644c);
                    this.f30645d.f30654m.remove(this.f30644c);
                }
            } catch (CancellationException e11) {
                C13066y.m22547e().m22549a(BinderC7221j.f30646n, "Worker (" + this.f30644c + ") was cancelled");
                RunnableC7219h.m15530a(this.f30643b, e11);
                synchronized (BinderC7221j.f30648p) {
                    this.f30645d.f30653l.remove(this.f30644c);
                    this.f30645d.f30654m.remove(this.f30644c);
                }
            }
        } catch (Throwable th2) {
            synchronized (BinderC7221j.f30648p) {
                this.f30645d.f30653l.remove(this.f30644c);
                this.f30645d.f30654m.remove(this.f30644c);
                throw th2;
            }
        }
    }
}
