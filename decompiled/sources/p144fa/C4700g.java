package p144fa;

import android.view.View;
import android.window.SurfaceSyncGroup;
import com.google.android.material.appbar.AppBarLayout;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow$attach$view$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p434ry.C9347x;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11756i6;
import py.C8358k;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: fa.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4700g implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22967a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22968b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f22969c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f22970d;

    public /* synthetic */ C4700g(int i11, String str, C9347x c9347x) {
        this.f22967a = 3;
        this.f22969c = i11;
        this.f22970d = str;
        this.f22968b = c9347x;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f22967a) {
            case 0:
                AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) this.f22968b;
                String str = (String) this.f22970d;
                StringBuilder sbM19444j = AbstractC10177l0.m19444j(this.f22969c, "animateOffsetTo target=", " current=");
                sbM19444j.append(baseBehavior.mo3655v());
                sbM19444j.append(" velocity=0.0 mVelocity=");
                sbM19444j.append(baseBehavior.f6918t2);
                sbM19444j.append(" caller=");
                sbM19444j.append(str);
                return sbM19444j.toString();
            case 1:
                AppBarLayout.BaseBehavior baseBehavior2 = (AppBarLayout.BaseBehavior) this.f22968b;
                AppBarLayout appBarLayout = (AppBarLayout) this.f22970d;
                baseBehavior2.getClass();
                StringBuilder sb2 = new StringBuilder("onLayoutChild pendingAction=0x");
                sb2.append(Integer.toHexString(this.f22969c));
                sb2.append(" savedState=");
                sb2.append(baseBehavior2.f6907i2 != null);
                sb2.append(" height=");
                sb2.append(appBarLayout.getHeight());
                sb2.append(" totalScrollRange=");
                sb2.append(appBarLayout.getTotalScrollRange());
                return sb2.toString();
            case 2:
                LiveScrollWindow liveScrollWindow = (LiveScrollWindow) this.f22968b;
                View view = (View) this.f22970d;
                if (liveScrollWindow.f11410B && liveScrollWindow.f11455z == this.f22969c && !liveScrollWindow.m5843m() && !liveScrollWindow.f11430a.isDestroyed()) {
                    LiveScrollWindow$attach$view$1 liveScrollWindow$attach$view$1 = liveScrollWindow.f11436g;
                    SurfaceSyncGroup surfaceSyncGroup = new SurfaceSyncGroup("LiveScrollIndicatorReturn");
                    boolean zAdd = surfaceSyncGroup.add(view.getRootSurfaceControl(), (Runnable) null);
                    boolean zAdd2 = surfaceSyncGroup.add(liveScrollWindow$attach$view$1 != null ? liveScrollWindow$attach$view$1.getRootSurfaceControl() : null, (Runnable) null);
                    liveScrollWindow.m5851u(false);
                    view.invalidate();
                    if (liveScrollWindow$attach$view$1 != null) {
                        liveScrollWindow$attach$view$1.invalidate();
                    }
                    surfaceSyncGroup.markSyncReady();
                    if (!zAdd || !zAdd2) {
                        liveScrollWindow.f11432c.mo6509a("Could not synchronize live-scroll indicator return", new Object[0]);
                    }
                    liveScrollWindow.f11410B = false;
                }
                return Unit.f28134a;
            default:
                String str2 = (String) this.f22970d;
                C9347x c9347x = (C9347x) this.f22968b;
                int i11 = this.f22969c;
                InterfaceC8354g[] interfaceC8354gArr = new InterfaceC8354g[i11];
                for (int i12 = 0; i12 < i11; i12++) {
                    interfaceC8354gArr[i12] = AbstractC11756i6.m21069c(str2 + '.' + c9347x.f38253e[i12], C8358k.f35410e, new InterfaceC8354g[0]);
                }
                return interfaceC8354gArr;
        }
    }

    public /* synthetic */ C4700g(Object obj, int i11, Object obj2, int i12) {
        this.f22967a = i12;
        this.f22968b = obj;
        this.f22969c = i11;
        this.f22970d = obj2;
    }
}
