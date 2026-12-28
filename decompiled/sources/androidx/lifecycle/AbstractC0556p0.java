package androidx.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.lifecycle.p0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0556p0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m1510a(Activity activity, EnumC0553o event) {
        AbstractC6405j.m14278f(event, "event");
        if (activity instanceof LifecycleOwner) {
            AbstractC0557q lifecycle = ((LifecycleOwner) activity).getLifecycle();
            if (lifecycle instanceof C0573y) {
                ((C0573y) lifecycle).m1531e(event);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m1511b(Activity activity) {
        FragmentC0560r0.a.Companion.getClass();
        activity.registerActivityLifecycleCallbacks(new FragmentC0560r0.a());
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new FragmentC0560r0(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
