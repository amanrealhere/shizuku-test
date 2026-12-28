package p474u9;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import p306m8.C7238b;
import p522w9.AbstractC11411yc;

/* JADX INFO: renamed from: u9.r8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10248r8 {
    /* JADX INFO: renamed from: a */
    public static ColorStateList m19518a(Context context, TypedArray typedArray, int i11) {
        int resourceId;
        ColorStateList colorStateListM20680a;
        return (!typedArray.hasValue(i11) || (resourceId = typedArray.getResourceId(i11, 0)) == 0 || (colorStateListM20680a = AbstractC11411yc.m20680a(context, resourceId)) == null) ? typedArray.getColorStateList(i11) : colorStateListM20680a;
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m19519b(Context context, C7238b c7238b, int i11) {
        int resourceId;
        ColorStateList colorStateListM20680a;
        TypedArray typedArray = (TypedArray) c7238b.f30698c;
        return (!typedArray.hasValue(i11) || (resourceId = typedArray.getResourceId(i11, 0)) == 0 || (colorStateListM20680a = AbstractC11411yc.m20680a(context, resourceId)) == null) ? c7238b.m15565r(i11) : colorStateListM20680a;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m19520c(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }
}
