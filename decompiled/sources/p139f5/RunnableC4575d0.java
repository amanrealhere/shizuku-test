package p139f5;

import android.util.Log;
import androidx.media3.session.legacy.C0578a;
import p168g5.C5067n;

/* JADX INFO: renamed from: f5.d0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4575d0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22522a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4614x f22523b;

    public /* synthetic */ RunnableC4575d0(C4614x c4614x, int i11) {
        this.f22522a = i11;
        this.f22523b = c4614x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22522a) {
            case 0:
                C4614x c4614x = this.f22523b;
                if (((C5067n) c4614x.f22756g.f22897b).f2290e.m1542a() == null) {
                    c4614x.m12075j();
                    break;
                }
                break;
            default:
                C4614x c4614x2 = this.f22523b;
                C0578a c0578a = new C0578a(c4614x2.f22750a, c4614x2.f22752c.f22775a.mo12002c(), new C4577e0(c4614x2), c4614x2.f22751b.f22674b.mo12067d());
                c4614x2.f22757h = c0578a;
                Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
                c0578a.f2285a.f23793b.connect();
                break;
        }
    }
}
