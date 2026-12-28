package p008a7;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0904m;
import p522w9.AbstractC11267qe;
import p602z2.AbstractC12971g;

/* JADX INFO: renamed from: a7.n */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0145n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f403a;

    /* JADX INFO: renamed from: b */
    public final ListenableFuture f404b;

    /* JADX INFO: renamed from: c */
    public final C0904m f405c;

    public /* synthetic */ RunnableC0145n(ListenableFuture listenableFuture, C0904m c0904m, int i11) {
        this.f403a = i11;
        this.f404b = listenableFuture;
        this.f405c = c0904m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f403a) {
            case 0:
                ListenableFuture listenableFuture = this.f404b;
                boolean zIsCancelled = listenableFuture.isCancelled();
                C0904m c0904m = this.f405c;
                if (zIsCancelled) {
                    c0904m.mo2443w(null);
                    return;
                }
                boolean z9 = false;
                while (true) {
                    try {
                        try {
                            Object obj = listenableFuture.get();
                            if (z9) {
                                Thread.currentThread().interrupt();
                            }
                            c0904m.resumeWith(obj);
                            return;
                        } catch (ExecutionException e2) {
                            Throwable cause = e2.getCause();
                            AbstractC6405j.m14275c(cause);
                            c0904m.resumeWith(AbstractC11267qe.m20541a(cause));
                            return;
                        }
                    } catch (InterruptedException unused) {
                        z9 = true;
                    } catch (Throwable th2) {
                        if (z9) {
                            Thread.currentThread().interrupt();
                        }
                        throw th2;
                    }
                }
                break;
            default:
                ListenableFuture listenableFuture2 = this.f404b;
                boolean zIsCancelled2 = listenableFuture2.isCancelled();
                C0904m c0904m2 = this.f405c;
                if (zIsCancelled2) {
                    c0904m2.mo2443w(null);
                    return;
                }
                try {
                    c0904m2.resumeWith(AbstractC12971g.m22509e(listenableFuture2));
                    return;
                } catch (ExecutionException e11) {
                    Throwable cause2 = e11.getCause();
                    AbstractC6405j.m14275c(cause2);
                    c0904m2.resumeWith(AbstractC11267qe.m20541a(cause2));
                    return;
                }
        }
    }
}
