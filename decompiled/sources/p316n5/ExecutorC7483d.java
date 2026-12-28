package p316n5;

import java.util.concurrent.Executor;
import p515w.C10889a;

/* JADX INFO: renamed from: n5.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC7483d implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31311a;

    public /* synthetic */ ExecutorC7483d(int i11) {
        this.f31311a = i11;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f31311a) {
            case 0:
                runnable.run();
                break;
            case 1:
                C10889a.m20283a().f43423a.f43426b.execute(runnable);
                break;
            default:
                new Thread(runnable).start();
                break;
        }
    }
}
