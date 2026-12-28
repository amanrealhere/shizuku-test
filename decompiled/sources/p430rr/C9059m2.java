package p430rr;

import java.util.concurrent.ScheduledExecutorService;
import p306m8.C7238b;
import p367p5.RunnableC8139i;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8652o0;
import p403qr.EnumC8614c;
import p403qr.EnumC8645m;
import p403qr.ExecutorC8686z1;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.m2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9059m2 extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public AbstractC8618d f37591j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C9122v2 f37592k;

    public C9059m2(C9122v2 c9122v2) {
        this.f37592k = c9122v2;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: E */
    public final void mo17700E() {
        ExecutorC8686z1 executorC8686z1 = this.f37592k.f37865x;
        executorC8686z1.m17848d();
        executorC8686z1.execute(new RunnableC8139i(7, this));
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: N */
    public final void mo17706N(EnumC8645m enumC8645m, AbstractC8652o0 abstractC8652o0) {
        C9122v2 c9122v2 = this.f37592k;
        c9122v2.f37865x.m17848d();
        AbstractC12580pf.m22112i(enumC8645m, "newState");
        AbstractC12580pf.m22112i(abstractC8652o0, "newPicker");
        if (this != c9122v2.f37819I || c9122v2.f37820J) {
            return;
        }
        c9122v2.f37824N.m18393i(abstractC8652o0);
        if (enumC8645m != EnumC8645m.SHUTDOWN) {
            c9122v2.f37834X.mo17718v(EnumC8614c.INFO, "Entering {0} state with picker: {1}", enumC8645m, abstractC8652o0);
            c9122v2.f37813C.m11532a(enumC8645m);
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: i */
    public final AbstractC8618d mo17708i(C7238b c7238b) {
        C9122v2 c9122v2 = this.f37592k;
        c9122v2.f37865x.m17848d();
        AbstractC12580pf.m22117n("Channel is being terminated", !c9122v2.f37828R);
        return new C9115u2(c9122v2, c7238b);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: l */
    public final AbstractC8618d mo17711l() {
        return this.f37592k.f37834X;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: n */
    public final ScheduledExecutorService mo17713n() {
        return this.f37592k.f37859r;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: p */
    public final ExecutorC8686z1 mo17715p() {
        return this.f37592k.f37865x;
    }
}
