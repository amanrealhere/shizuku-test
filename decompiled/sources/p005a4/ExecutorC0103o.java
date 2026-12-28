package p005a4;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: a4.o */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0103o implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f277a;

    /* JADX INFO: renamed from: b */
    public final Handler f278b;

    public /* synthetic */ ExecutorC0103o(Handler handler, int i11) {
        this.f277a = i11;
        this.f278b = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f277a) {
            case 0:
                runnable.getClass();
                Handler handler = this.f278b;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 1:
                this.f278b.post(runnable);
                return;
            case 2:
                this.f278b.post(runnable);
                return;
            default:
                this.f278b.post(runnable);
                return;
        }
    }

    public ExecutorC0103o(int i11) {
        this.f277a = i11;
        switch (i11) {
            case 3:
                this.f278b = new Handler(Looper.getMainLooper());
                break;
            default:
                this.f278b = new Handler(Looper.getMainLooper());
                break;
        }
    }
}
