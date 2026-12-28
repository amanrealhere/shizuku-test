package p530wt;

import gu.C5180j;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: wt.d */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC11518d implements InterfaceC12092a, Runnable {

    /* JADX INFO: renamed from: a */
    public final Runnable f44551a;

    /* JADX INFO: renamed from: b */
    public final AbstractC11519e f44552b;

    /* JADX INFO: renamed from: c */
    public Thread f44553c;

    public RunnableC11518d(Runnable runnable, AbstractC11519e abstractC11519e) {
        this.f44551a = runnable;
        this.f44552b = abstractC11519e;
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        if (this.f44553c == Thread.currentThread()) {
            AbstractC11519e abstractC11519e = this.f44552b;
            if (abstractC11519e instanceof C5180j) {
                C5180j c5180j = (C5180j) abstractC11519e;
                if (c5180j.f24207b) {
                    return;
                }
                c5180j.f24207b = true;
                c5180j.f24206a.shutdown();
                return;
            }
        }
        this.f44552b.dispose();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f44553c = Thread.currentThread();
        try {
            this.f44551a.run();
        } finally {
            dispose();
            this.f44553c = null;
        }
    }
}
