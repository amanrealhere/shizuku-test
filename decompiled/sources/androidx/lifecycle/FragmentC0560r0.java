package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Bundle;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.lifecycle.r0 */
/* JADX INFO: loaded from: classes.dex */
public class FragmentC0560r0 extends Fragment {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f2196a = 0;

    /* JADX INFO: renamed from: androidx.lifecycle.r0$a */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final C0558q0 Companion = new C0558q0();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            AbstractC6405j.m14278f(activity, "activity");
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            AbstractC6405j.m14278f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            AbstractC6405j.m14278f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            AbstractC6405j.m14278f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            AbstractC6405j.m14278f(activity, "activity");
            int i11 = FragmentC0560r0.f2196a;
            AbstractC0556p0.m1510a(activity, EnumC0553o.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC6405j.m14278f(activity, "activity");
            int i11 = FragmentC0560r0.f2196a;
            AbstractC0556p0.m1510a(activity, EnumC0553o.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC6405j.m14278f(activity, "activity");
            int i11 = FragmentC0560r0.f2196a;
            AbstractC0556p0.m1510a(activity, EnumC0553o.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            AbstractC6405j.m14278f(activity, "activity");
            int i11 = FragmentC0560r0.f2196a;
            AbstractC0556p0.m1510a(activity, EnumC0553o.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            AbstractC6405j.m14278f(activity, "activity");
            int i11 = FragmentC0560r0.f2196a;
            AbstractC0556p0.m1510a(activity, EnumC0553o.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            AbstractC6405j.m14278f(activity, "activity");
            int i11 = FragmentC0560r0.f2196a;
            AbstractC0556p0.m1510a(activity, EnumC0553o.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            AbstractC6405j.m14278f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            AbstractC6405j.m14278f(activity, "activity");
            AbstractC6405j.m14278f(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            AbstractC6405j.m14278f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            AbstractC6405j.m14278f(activity, "activity");
        }
    }
}
