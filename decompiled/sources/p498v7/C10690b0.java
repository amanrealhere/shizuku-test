package p498v7;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: v7.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10690b0 extends FutureTask {

    /* JADX INFO: renamed from: a */
    public C10692c0 f42674a;

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        try {
            if (isCancelled()) {
                this.f42674a = null;
                return;
            }
            try {
                this.f42674a.m20025d((C10688a0) get());
            } catch (InterruptedException | ExecutionException e2) {
                this.f42674a.m20025d(new C10688a0(e2));
            }
            this.f42674a = null;
        } catch (Throwable th2) {
            this.f42674a = null;
            throw th2;
        }
    }
}
