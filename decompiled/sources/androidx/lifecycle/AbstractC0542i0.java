package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.lifecycle.i0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0542i0 {
    /* JADX INFO: renamed from: a */
    public static final void m1504a(Activity activity, Application.ActivityLifecycleCallbacks callback) {
        AbstractC6405j.m14278f(activity, "activity");
        AbstractC6405j.m14278f(callback, "callback");
        activity.registerActivityLifecycleCallbacks(callback);
    }
}
