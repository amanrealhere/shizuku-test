package p545x9;

import android.content.Context;
import android.util.TypedValue;
import android.view.accessibility.AccessibilityManager;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: x9.x5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11935x5 {
    /* JADX INFO: renamed from: a */
    public static final float m21318a(Context context, int i11, float f11) {
        AbstractC6405j.m14278f(context, "<this>");
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(i11, typedValue, true);
        return typedValue.type == 4 ? typedValue.getFloat() : f11;
    }

    /* JADX INFO: renamed from: b */
    public static final int m21319b(Context context) {
        AbstractC6405j.m14278f(context, "<this>");
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* JADX INFO: renamed from: c */
    public static final int m21320c(Context context) {
        AbstractC6405j.m14278f(context, "<this>");
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m21321d(Context context) {
        Object objM21109h;
        AbstractC6405j.m14278f(context, "<this>");
        Object systemService = context.getSystemService("accessibility");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        Method methodM21106e = AbstractC11804m6.m21106e("android.view.accessibility.AccessibilityManager", "semIsScreenReaderEnabled", new Class[0]);
        if (methodM21106e == null || (objM21109h = AbstractC11804m6.m21109h(accessibilityManager, methodM21106e, new Object[0])) == null) {
            return false;
        }
        return ((Boolean) objM21109h).booleanValue();
    }
}
