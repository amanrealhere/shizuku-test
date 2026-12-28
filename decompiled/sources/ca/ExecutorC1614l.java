package ca;

import android.os.Handler;
import android.os.Looper;
import aq.C0726b0;
import java.util.concurrent.Executor;
import p367p5.RunnableC8139i;
import p419r9.HandlerC8928e;

/* JADX INFO: renamed from: ca.l */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC1614l implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6543a;

    /* JADX INFO: renamed from: b */
    public final Object f6544b;

    public /* synthetic */ ExecutorC1614l(int i11, Object obj) {
        this.f6543a = i11;
        this.f6544b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f6543a) {
            case 0:
                ((HandlerC8928e) this.f6544b).post(runnable);
                break;
            case 1:
                ((Handler) ((C0726b0) this.f6544b).f3521d).post(runnable);
                break;
            case 2:
                ((HandlerC8928e) this.f6544b).post(runnable);
                break;
            default:
                ((Executor) this.f6544b).execute(new RunnableC8139i(3, runnable));
                break;
        }
    }

    public ExecutorC1614l() {
        this.f6543a = 0;
        HandlerC8928e handlerC8928e = new HandlerC8928e(Looper.getMainLooper());
        Looper.getMainLooper();
        this.f6544b = handlerC8928e;
    }

    public ExecutorC1614l(Looper looper) {
        this.f6543a = 2;
        this.f6544b = new HandlerC8928e(looper, 1);
    }
}
