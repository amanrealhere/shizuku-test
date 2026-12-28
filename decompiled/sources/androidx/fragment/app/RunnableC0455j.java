package androidx.fragment.app;

import android.util.Log;

/* JADX INFO: renamed from: androidx.fragment.app.j */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0455j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1923a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0470m2 f1924b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0471n f1925c;

    public /* synthetic */ RunnableC0455j(C0470m2 c0470m2, C0471n c0471n, int i11) {
        this.f1923a = i11;
        this.f1924b = c0470m2;
        this.f1925c = c0471n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1923a) {
            case 0:
                boolean zM1276J = AbstractC0441f1.m1276J(2);
                C0470m2 c0470m2 = this.f1924b;
                if (zM1276J) {
                    Log.v("FragmentManager", "Transition for operation " + c0470m2 + " has completed");
                }
                c0470m2.m1381c(this.f1925c);
                break;
            default:
                boolean zM1276J2 = AbstractC0441f1.m1276J(2);
                C0470m2 c0470m3 = this.f1924b;
                if (zM1276J2) {
                    Log.v("FragmentManager", "Transition for operation " + c0470m3 + " has completed");
                }
                c0470m3.m1381c(this.f1925c);
                break;
        }
    }
}
