package p430rr;

import java.util.concurrent.atomic.AtomicLong;
import p403qr.AbstractC8630h;

/* JADX INFO: renamed from: rr.r4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9096r4 extends AbstractC8630h {

    /* JADX INFO: renamed from: b */
    public final C9124v4 f37710b;

    /* JADX INFO: renamed from: c */
    public long f37711c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9038j2 f37712d;

    public C9096r4(C9038j2 c9038j2, C9124v4 c9124v4) {
        this.f37712d = c9038j2;
        this.f37710b = c9124v4;
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: m */
    public final void mo17760m(long j11) {
        if (this.f37712d.f37517o.f37741f != null) {
            return;
        }
        synchronized (this.f37712d.f37511i) {
            try {
                if (this.f37712d.f37517o.f37741f == null) {
                    C9124v4 c9124v4 = this.f37710b;
                    if (!c9124v4.f37885b) {
                        long j12 = this.f37711c + j11;
                        this.f37711c = j12;
                        C9038j2 c9038j2 = this.f37712d;
                        long j13 = c9038j2.f37522t;
                        if (j12 <= j13) {
                            return;
                        }
                        if (j12 > c9038j2.f37513k) {
                            c9124v4.f37886c = true;
                        } else {
                            long jAddAndGet = ((AtomicLong) c9038j2.f37512j.f34116b).addAndGet(j12 - j13);
                            C9038j2 c9038j3 = this.f37712d;
                            c9038j3.f37522t = this.f37711c;
                            if (jAddAndGet > c9038j3.f37514l) {
                                this.f37710b.f37886c = true;
                            }
                        }
                        C9124v4 c9124v5 = this.f37710b;
                        RunnableC9047k4 runnableC9047k4M18361o = c9124v5.f37886c ? this.f37712d.m18361o(c9124v5) : null;
                        if (runnableC9047k4M18361o != null) {
                            runnableC9047k4M18361o.run();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
