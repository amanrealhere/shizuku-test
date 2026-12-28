package p545x9;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import com.samsung.android.app.smartcapture.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: x9.k8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11782k8 {
    /* JADX INFO: renamed from: a */
    public static boolean m21089a(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.isLightTheme, typedValue, true);
        return typedValue.data != 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21090b(Context context) {
        return !TextUtils.isEmpty(Settings.System.getString(context.getContentResolver(), "current_sec_active_themepackage"));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m21091c(Context context) {
        Method methodM21105d;
        Resources resources = context.getResources();
        AbstractC6405j.m14278f(resources, "resources");
        AssetManager assets = resources.getAssets();
        AbstractC6405j.m14277e(assets, "getAssets(...)");
        ArrayList arrayList = null;
        try {
            methodM21105d = AssetManager.class.getMethod("getSamsungThemeOverlays", null);
        } catch (NoSuchMethodException unused) {
            methodM21105d = null;
        }
        if (methodM21105d == null) {
            methodM21105d = AbstractC11804m6.m21105d(AssetManager.class, "getSamsungThemeOverlays", new Class[0]);
        }
        if (methodM21105d != null) {
            Object objM21109h = AbstractC11804m6.m21109h(assets, methodM21105d, new Object[0]);
            if (objM21109h instanceof ArrayList) {
                ArrayList arrayList2 = (ArrayList) objM21109h;
                arrayList = new ArrayList(arrayList2.size());
                Iterator it = arrayList2.iterator();
                AbstractC6405j.m14277e(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof String) {
                        arrayList.add(next);
                    }
                }
            }
        }
        return (arrayList == null || !arrayList.isEmpty()) && m21090b(context);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m21092d(Context context) {
        return m21090b(context) || Settings.System.getInt(context.getContentResolver(), "wallpapertheme_state", 0) == 1;
    }
}
