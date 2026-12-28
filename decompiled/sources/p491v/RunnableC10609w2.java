package p491v;

import androidx.appcompat.widget.SeslProgressBar;

/* JADX INFO: renamed from: v.w2 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC10609w2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42360a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SeslProgressBar f42361b;

    public /* synthetic */ RunnableC10609w2(SeslProgressBar seslProgressBar, int i11) {
        this.f42360a = i11;
        this.f42361b = seslProgressBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42360a) {
            case 0:
                this.f42361b.sendAccessibilityEvent(4);
                return;
            default:
                synchronized (this.f42361b) {
                    try {
                        int size = this.f42361b.f1066Y2.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            C10508c3 c10508c3 = (C10508c3) this.f42361b.f1066Y2.get(i11);
                            this.f42361b.m675g(c10508c3.f42027a, c10508c3.f42028b, c10508c3.f42029c, true, c10508c3.f42030d);
                            C10508c3.f42026e.mo254c(c10508c3);
                        }
                        this.f42361b.f1066Y2.clear();
                        this.f42361b.f1060T2 = false;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }
}
