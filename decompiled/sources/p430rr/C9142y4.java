package p430rr;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import mh.RunnableC7272e;
import p367p5.RunnableC8139i;
import p403qr.AbstractC8618d;
import p403qr.C8638j1;
import p403qr.C8668t1;
import p403qr.ExecutorC8686z1;
import p403qr.RunnableC8683y1;
import q00.C8473c;

/* JADX INFO: renamed from: rr.y4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9142y4 extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final AbstractC8618d f37989j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C9148z4 f37990k;

    public C9142y4(C9148z4 c9148z4, AbstractC8618d abstractC8618d) {
        this.f37990k = c9148z4;
        this.f37989j = abstractC8618d;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: C */
    public final C8668t1 mo17698C(C8638j1 c8638j1) {
        C9148z4 c9148z4 = this.f37990k;
        C9028i c9028i = c9148z4.f38007k;
        C8668t1 c8668t1Mo17698C = this.f37989j.mo17698C(c8638j1);
        if (c8668t1Mo17698C.m17839f()) {
            ExecutorC8686z1 executorC8686z1 = c9028i.f37469b;
            executorC8686z1.m17848d();
            executorC8686z1.execute(new RunnableC7272e(17, c9028i));
            return c8668t1Mo17698C;
        }
        RunnableC8139i runnableC8139i = new RunnableC8139i(12, c9148z4);
        c9028i.f37469b.m17848d();
        if (c9028i.f37470c == null) {
            c9028i.f37470c = C9035j.m18357d();
        }
        C8473c c8473c = c9028i.f37471d;
        if (c8473c != null) {
            RunnableC8683y1 runnableC8683y1 = (RunnableC8683y1) c8473c.f35952c;
            if (!runnableC8683y1.f36490c && !runnableC8683y1.f36489b) {
                return c8668t1Mo17698C;
            }
        }
        long jM18438a = c9028i.f37470c.m18438a();
        c9028i.f37471d = c9028i.f37469b.m17847c(runnableC8139i, jM18438a, TimeUnit.NANOSECONDS, c9028i.f37468a);
        C9028i.f37467e.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(jM18438a));
        return c8668t1Mo17698C;
    }
}
