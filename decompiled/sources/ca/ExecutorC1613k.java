package ca;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ca.k */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC1613k implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6542a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f6542a) {
            case 0:
                runnable.run();
                break;
            default:
                new Thread(runnable).start();
                break;
        }
    }
}
