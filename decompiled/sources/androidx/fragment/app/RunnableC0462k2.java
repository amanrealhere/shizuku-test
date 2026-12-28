package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.fragment.app.k2 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0462k2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1947a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0479p f1948b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0470m2 f1949c;

    public /* synthetic */ RunnableC0462k2(C0479p c0479p, C0470m2 c0470m2, int i11) {
        this.f1947a = i11;
        this.f1948b = c0479p;
        this.f1949c = c0470m2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1947a) {
            case 0:
                C0479p c0479p = this.f1948b;
                ArrayList arrayList = c0479p.f2028b;
                C0470m2 c0470m2 = this.f1949c;
                if (arrayList.contains(c0470m2)) {
                    EnumC0486q2 enumC0486q2 = c0470m2.f1985a;
                    View mView = c0470m2.f1987c.mView;
                    AbstractC6405j.m14277e(mView, "mView");
                    enumC0486q2.m1429a(mView, c0479p.f2027a);
                }
                break;
            case 1:
                this.f1948b.m1409a(this.f1949c);
                break;
            default:
                C0479p c0479p2 = this.f1948b;
                ArrayList arrayList2 = c0479p2.f2028b;
                C0470m2 c0470m3 = this.f1949c;
                arrayList2.remove(c0470m3);
                c0479p2.f2029c.remove(c0470m3);
                break;
        }
    }
}
