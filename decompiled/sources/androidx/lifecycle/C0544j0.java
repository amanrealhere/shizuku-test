package androidx.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.lifecycle.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0544j0 extends AbstractC0538h {
    final /* synthetic */ C0546k0 this$0;

    /* JADX INFO: renamed from: androidx.lifecycle.j0$a */
    public static final class a extends AbstractC0538h {
        final /* synthetic */ C0546k0 this$0;

        public a(C0546k0 c0546k0) {
            this.this$0 = c0546k0;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC6405j.m14278f(activity, "activity");
            C0546k0 c0546k0 = this.this$0;
            int i11 = c0546k0.f2158b + 1;
            c0546k0.f2158b = i11;
            if (i11 == 1) {
                if (c0546k0.f2159c) {
                    c0546k0.f2162f.m1531e(EnumC0553o.ON_RESUME);
                    c0546k0.f2159c = false;
                } else {
                    Handler handler = c0546k0.f2161e;
                    AbstractC6405j.m14275c(handler);
                    handler.removeCallbacks(c0546k0.f2163s);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC6405j.m14278f(activity, "activity");
            C0546k0 c0546k0 = this.this$0;
            int i11 = c0546k0.f2157a + 1;
            c0546k0.f2157a = i11;
            if (i11 == 1 && c0546k0.f2160d) {
                c0546k0.f2162f.m1531e(EnumC0553o.ON_START);
                c0546k0.f2160d = false;
            }
        }
    }

    public C0544j0(C0546k0 c0546k0) {
        this.this$0 = c0546k0;
    }

    @Override // androidx.lifecycle.AbstractC0538h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        AbstractC6405j.m14278f(activity, "activity");
    }

    @Override // androidx.lifecycle.AbstractC0538h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        AbstractC6405j.m14278f(activity, "activity");
        C0546k0 c0546k0 = this.this$0;
        int i11 = c0546k0.f2158b - 1;
        c0546k0.f2158b = i11;
        if (i11 == 0) {
            Handler handler = c0546k0.f2161e;
            AbstractC6405j.m14275c(handler);
            handler.postDelayed(c0546k0.f2163s, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        AbstractC6405j.m14278f(activity, "activity");
        AbstractC0542i0.m1504a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0538h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        AbstractC6405j.m14278f(activity, "activity");
        C0546k0 c0546k0 = this.this$0;
        int i11 = c0546k0.f2157a - 1;
        c0546k0.f2157a = i11;
        if (i11 == 0 && c0546k0.f2159c) {
            c0546k0.f2162f.m1531e(EnumC0553o.ON_STOP);
            c0546k0.f2160d = true;
        }
    }
}
