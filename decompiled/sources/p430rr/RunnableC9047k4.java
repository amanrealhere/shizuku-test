package p430rr;

import aq.C0726b0;
import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.Future;
import p367p5.RunnableC8139i;
import p403qr.C8668t1;

/* JADX INFO: renamed from: rr.k4 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9047k4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Collection f37560a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9124v4 f37561b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f37562c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Future f37563d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f37564e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Future f37565f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C9038j2 f37566s;

    public RunnableC9047k4(C9038j2 c9038j2, Collection collection, C9124v4 c9124v4, boolean z9, Future future, boolean z11, Future future2) {
        this.f37566s = c9038j2;
        this.f37560a = collection;
        this.f37561b = c9124v4;
        this.f37562c = z9;
        this.f37563d = future;
        this.f37564e = z11;
        this.f37565f = future2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8668t1 c8668t1;
        for (C9124v4 c9124v4 : this.f37560a) {
            if (c9124v4 != this.f37561b) {
                c9124v4.f37884a.mo18275g(C9038j2.f37496G);
            }
        }
        if (this.f37562c) {
            Future future = this.f37563d;
            if (future != null) {
                future.cancel(false);
            }
            if (!this.f37564e && this.f37566s.f37520r.decrementAndGet() == Integer.MIN_VALUE) {
                this.f37566s.f37505c.execute(new RunnableC8139i(9, this));
            }
        }
        Future future2 = this.f37565f;
        if (future2 != null) {
            future2.cancel(false);
        }
        C9038j2 c9038j2 = this.f37566s;
        C0726b0 c0726b0 = ((C9122v2) c9038j2.f37502D.f20988a).f37825O;
        synchronized (c0726b0.f3519b) {
            try {
                ((HashSet) c0726b0.f3520c).remove(c9038j2);
                if (((HashSet) c0726b0.f3520c).isEmpty()) {
                    c8668t1 = (C8668t1) c0726b0.f3521d;
                    c0726b0.f3520c = new HashSet();
                } else {
                    c8668t1 = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c8668t1 != null) {
            ((C9122v2) c0726b0.f3522e).f37824N.mo18266a(c8668t1);
        }
    }
}
