package gu;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;
import p227iz.C5904e;
import p263kd.C6359a;

/* JADX INFO: renamed from: gu.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5181k extends Thread {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24208a = 0;

    public /* synthetic */ C5181k(Runnable runnable, String str) {
        super(runnable, str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        switch (this.f24208a) {
            case 1:
                break;
            case 2:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
                break;
            default:
                super.run();
                return;
        }
        while (true) {
            try {
                ReentrantLock reentrantLock = C5904e.f26501h;
                ReentrantLock reentrantLock2 = C5904e.f26501h;
                reentrantLock2.lock();
                try {
                    C5904e c5904eM14223e = C6359a.m14223e();
                    if (c5904eM14223e == C5904e.f26505l) {
                        C5904e.f26505l = null;
                        reentrantLock2.unlock();
                        return;
                    } else {
                        reentrantLock2.unlock();
                        if (c5904eM14223e != null) {
                            c5904eM14223e.mo10858j();
                        }
                    }
                } catch (Throwable th2) {
                    reentrantLock2.unlock();
                    throw th2;
                }
            } catch (InterruptedException unused2) {
            }
        }
    }

    public /* synthetic */ C5181k(String str) {
        super(str);
    }

    public /* synthetic */ C5181k(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
