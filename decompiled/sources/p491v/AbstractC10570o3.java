package p491v;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.view.View;
import p179h.AbstractC5200a;

/* JADX INFO: renamed from: v.o3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10570o3 {
    static {
        new ThreadLocal();
    }

    /* JADX INFO: renamed from: a */
    public static void m19855a(Context context, View view) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC5200a.f24266j);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(152)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
