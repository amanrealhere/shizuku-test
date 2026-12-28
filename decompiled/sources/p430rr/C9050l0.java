package p430rr;

import io.grpc.Metadata;
import java.util.ArrayList;
import java.util.List;
import p005a4.RunnableC0089a;
import p005a4.RunnableC0104p;
import p367p5.RunnableC8139i;
import p403qr.AbstractC8618d;
import p403qr.C8668t1;

/* JADX INFO: renamed from: rr.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9050l0 extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final C9087q2 f37572j;

    /* JADX INFO: renamed from: k */
    public final AbstractC8618d f37573k;

    /* JADX INFO: renamed from: l */
    public volatile boolean f37574l;

    /* JADX INFO: renamed from: m */
    public volatile C8668t1 f37575m;

    /* JADX INFO: renamed from: n */
    public List f37576n = new ArrayList();

    public C9050l0(C9087q2 c9087q2, AbstractC8618d abstractC8618d) {
        this.f37572j = c9087q2;
        this.f37573k = abstractC8618d;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: A */
    public final void mo12318A(Object obj) {
        if (!this.f37574l) {
            m18376O(new RunnableC9043k0(0, this, obj));
            return;
        }
        if (this.f37575m != null) {
            return;
        }
        try {
            this.f37573k.mo12318A(obj);
        } catch (Throwable th2) {
            this.f37575m = C8668t1.f36450f.m17840g(th2).m17841h("Failed to read message.");
            this.f37572j.mo12614h("Failed to read message.", th2);
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: B */
    public final void mo12319B() {
        if (!this.f37574l) {
            m18376O(new RunnableC8139i(4, this));
            return;
        }
        if (this.f37575m != null) {
            return;
        }
        try {
            this.f37573k.mo12319B();
        } catch (Throwable th2) {
            this.f37575m = C8668t1.f36450f.m17840g(th2).m17841h("Failed to call onReady.");
            this.f37572j.mo12614h("Failed to call onReady.", th2);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m18376O(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f37574l) {
                    runnable.run();
                } else {
                    this.f37576n.add(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: y */
    public final void mo12320y(C8668t1 c8668t1, Metadata metadata) {
        m18376O(new RunnableC0104p(this, c8668t1, metadata, 5, false));
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: z */
    public final void mo12321z(Metadata metadata) {
        if (!this.f37574l) {
            m18376O(new RunnableC0089a(29, this, metadata, false));
            return;
        }
        if (this.f37575m != null) {
            return;
        }
        try {
            this.f37573k.mo12321z(metadata);
        } catch (Throwable th2) {
            this.f37575m = C8668t1.f36450f.m17840g(th2).m17841h("Failed to read headers");
            this.f37572j.mo12614h("Failed to read headers", th2);
        }
    }
}
