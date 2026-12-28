package p454t4;

import android.util.Log;
import androidx.fragment.app.AbstractC0441f1;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: t4.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9718d {

    /* JADX INFO: renamed from: a */
    public static final C9717c f40101a = C9717c.f40100a;

    /* JADX INFO: renamed from: a */
    public static C9717c m18996a(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                AbstractC6405j.m14277e(fragment.getParentFragmentManager(), "getParentFragmentManager(...)");
            }
            fragment = fragment.getParentFragment();
        }
        return f40101a;
    }

    /* JADX INFO: renamed from: b */
    public static void m18997b(AbstractC9721g abstractC9721g) {
        if (AbstractC0441f1.m1276J(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(abstractC9721g.f40103a.getClass().getName()), abstractC9721g);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m18998c(Fragment fragment, String previousFragmentId) {
        AbstractC6405j.m14278f(fragment, "fragment");
        AbstractC6405j.m14278f(previousFragmentId, "previousFragmentId");
        m18997b(new C9715a(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + previousFragmentId));
        m18996a(fragment).getClass();
        EnumC9716b enumC9716b = EnumC9716b.PENALTY_LOG;
    }
}
