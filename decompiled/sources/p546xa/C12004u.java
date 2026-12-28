package p546xa;

import android.os.Handler;
import android.widget.FrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import p495v3.AbstractC10659a;

/* JADX INFO: renamed from: xa.u */
/* JADX INFO: loaded from: classes.dex */
public final class C12004u {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45697a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FrameLayout f45698b;

    public /* synthetic */ C12004u(FrameLayout frameLayout, int i11) {
        this.f45697a = i11;
        this.f45698b = frameLayout;
    }

    /* JADX INFO: renamed from: a */
    public final void m21416a() {
        switch (this.f45697a) {
            case 0:
                ((C12006v) this.f45698b).m21442J(true, false);
                break;
            default:
                AbstractC12005u0 abstractC12005u0 = (AbstractC12005u0) this.f45698b;
                AbstractC10659a.m20000a(abstractC12005u0, "onFastScrollEnd");
                AbstractC11977g0.m21384t(abstractC12005u0, true, false, 30);
                abstractC12005u0.m21397u(true, false);
                abstractC12005u0.f45586t2 = false;
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m21417b() {
        switch (this.f45697a) {
            case 0:
                ((C12006v) this.f45698b).m21442J(false, false);
                break;
            default:
                AbstractC12005u0 abstractC12005u0 = (AbstractC12005u0) this.f45698b;
                if (!abstractC12005u0.f45586t2) {
                    abstractC12005u0.f45586t2 = true;
                    AppBarLayout appBarLayout$material_release = abstractC12005u0.getAppBarLayout$material_release();
                    AbstractC10659a.m20000a(abstractC12005u0, "onFastScrollStart appBarLayout=" + appBarLayout$material_release + " isBottomLayout=false");
                    if (appBarLayout$material_release != null && (appBarLayout$material_release.f6872Q2.f22831b & 4) == 0) {
                        abstractC12005u0.m21397u(false, false);
                    } else {
                        abstractC12005u0.f45548K2.removeCallbacks(abstractC12005u0.f45550L2);
                        AbstractC11977g0.m21384t(abstractC12005u0, false, true, 30);
                    }
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m21418c(int i11) {
        switch (this.f45697a) {
            case 0:
                C12006v c12006v = (C12006v) this.f45698b;
                if (i11 > 0) {
                    c12006v.m21442J(false, false);
                } else if (i11 < 0) {
                    c12006v.m21442J(true, false);
                }
                break;
            default:
                AbstractC12005u0 abstractC12005u0 = (AbstractC12005u0) this.f45698b;
                Handler handler = abstractC12005u0.f45546I2;
                RunnableC11965a0 runnableC11965a0 = abstractC12005u0.f45547J2;
                handler.removeCallbacks(runnableC11965a0);
                handler.postDelayed(runnableC11965a0, 50L);
                abstractC12005u0.m21391k();
                AppBarLayout appBarLayout$material_release = abstractC12005u0.getAppBarLayout$material_release();
                if (appBarLayout$material_release == null || appBarLayout$material_release.m3621l()) {
                    abstractC12005u0.m21388g(i11);
                }
                if (abstractC12005u0.getVisibleState() == EnumC11979h0.STATE_HIDE || abstractC12005u0.getVisibleState() == EnumC11979h0.STATE_ANIMATING_TO_HIDE || (!abstractC12005u0.f45583r2 && abstractC12005u0.f45585s2)) {
                    Handler handler2 = abstractC12005u0.f45548K2;
                    RunnableC11965a0 runnableC11965a1 = abstractC12005u0.f45550L2;
                    handler2.removeCallbacks(runnableC11965a1);
                    handler2.postDelayed(runnableC11965a1, 300L);
                }
                break;
        }
    }
}
