package p522w9;

import android.content.Context;
import android.content.res.ColorStateList;
import android.hardware.display.DisplayManager;
import android.util.Log;
import android.view.Display;
import p276l3.AbstractC6559k;

/* JADX INFO: renamed from: w9.yc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11411yc {
    /* JADX INFO: renamed from: a */
    public static ColorStateList m20680a(Context context, int i11) {
        return AbstractC6559k.m14612a(context.getResources(), i11, context.getTheme());
    }

    /* JADX INFO: renamed from: b */
    public static Display m20681b(Context context) {
        try {
            return context.getDisplay();
        } catch (UnsupportedOperationException unused) {
            Log.w("ContextCompat", "The context:" + context + " is not associated with any display. Return a fallback display instead.");
            return ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0);
        }
    }
}
