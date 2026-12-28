package p139f5;

import java.util.concurrent.Executor;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.p */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4598p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22599a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4567a0 f22600b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4604s f22601c;

    public /* synthetic */ RunnableC4598p(C4567a0 c4567a0, C4604s c4604s, int i11) {
        this.f22599a = i11;
        this.f22600b = c4567a0;
        this.f22601c = c4604s;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22599a) {
            case 0:
                final C4567a0 c4567a0 = this.f22600b;
                C4604s c4604s = this.f22601c;
                c4567a0.f22472b = c4604s;
                if (c4567a0.f22473c) {
                    c4567a0.set(c4604s);
                }
                c4567a0.addListener(new RunnableC4598p(c4567a0, c4604s, 1), new Executor() { // from class: f5.z
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        AbstractC3933g.m11369d(c4567a0.f22471a, runnable);
                    }
                });
                break;
            default:
                if (this.f22600b.isCancelled()) {
                    this.f22601c.m12056b();
                }
                break;
        }
    }
}
