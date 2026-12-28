package p545x9;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Path;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import p257k3.AbstractC6317a;
import p301m3.C7143f;
import p474u9.AbstractC10238q8;
import p522w9.AbstractC11041ef;

/* JADX INFO: renamed from: x9.u8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11902u8 {
    /* JADX INFO: renamed from: a */
    public static float m21294a(String[] strArr, int i11) {
        float f11 = Float.parseFloat(strArr[i11]);
        if (f11 >= 0.0f && f11 <= 1.0f) {
            return f11;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f11);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21295b(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    /* JADX INFO: renamed from: c */
    public static int m21296c(Context context, int i11, int i12) {
        TypedValue typedValueM19507a = AbstractC10238q8.m19507a(context, i11);
        return (typedValueM19507a == null || typedValueM19507a.type != 16) ? i12 : typedValueM19507a.data;
    }

    /* JADX INFO: renamed from: d */
    public static TimeInterpolator m21297d(Context context, int i11, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i11, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!m21295b(strValueOf, "cubic-bezier") && !m21295b(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (m21295b(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return new PathInterpolator(m21294a(strArrSplit, 0), m21294a(strArrSplit, 1), m21294a(strArrSplit, 2), m21294a(strArrSplit, 3));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
        }
        if (!m21295b(strValueOf, "path")) {
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String strM14162f = AbstractC6317a.m14162f(1, 5, strValueOf);
        Path path = new Path();
        try {
            C7143f.m15481b(AbstractC11041ef.m20372b(strM14162f), path);
            return new PathInterpolator(path);
        } catch (RuntimeException e2) {
            throw new RuntimeException("Error in parsing ".concat(strM14162f), e2);
        }
    }
}
