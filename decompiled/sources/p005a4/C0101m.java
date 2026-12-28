package p005a4;

import android.os.Process;

/* JADX INFO: renamed from: a4.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0101m extends Thread {

    /* JADX INFO: renamed from: a */
    public final int f275a;

    public C0101m(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f275a = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f275a);
        super.run();
    }
}
