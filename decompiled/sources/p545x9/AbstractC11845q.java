package p545x9;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import p276l3.AbstractC6559k;
import p301m3.AbstractC7140c;
import p474u9.AbstractC10238q8;

/* JADX INFO: renamed from: x9.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11845q {
    /* JADX INFO: renamed from: a */
    public static int m21166a(View view, int i11) {
        Context context = view.getContext();
        Context context2 = view.getContext();
        String canonicalName = view.getClass().getCanonicalName();
        TypedValue typedValueM19507a = AbstractC10238q8.m19507a(context2, i11);
        if (typedValueM19507a == null) {
            throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", canonicalName, context2.getResources().getResourceName(i11)));
        }
        int i12 = typedValueM19507a.resourceId;
        return i12 != 0 ? context.getColor(i12) : typedValueM19507a.data;
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m21167b(Context context, int i11) {
        TypedValue typedValueM19507a = AbstractC10238q8.m19507a(context, i11);
        if (typedValueM19507a == null) {
            return null;
        }
        int i12 = typedValueM19507a.resourceId;
        if (i12 != 0) {
            return AbstractC6559k.m14612a(context.getResources(), i12, context.getTheme());
        }
        int i13 = typedValueM19507a.data;
        if (i13 != 0) {
            return ColorStateList.valueOf(i13);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static int m21168c(float f11, int i11, int i12) {
        return AbstractC7140c.m15473g(AbstractC7140c.m15475i(i12, Math.round(Color.alpha(i12) * f11)), i11);
    }
}
