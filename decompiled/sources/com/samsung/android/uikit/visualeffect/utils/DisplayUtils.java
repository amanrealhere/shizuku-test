package com.samsung.android.uikit.visualeffect.utils;

import android.content.Context;
import android.util.TypedValue;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p104dv.AbstractC4040a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\b¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/utils/DisplayUtils;", "", "()V", "dpToPx", "", "context", "Landroid/content/Context;", "dp", "", "spToPx", "sp", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class DisplayUtils {
    public static final DisplayUtils INSTANCE = new DisplayUtils();

    private DisplayUtils() {
    }

    public final int dpToPx(Context context, float dp2) {
        AbstractC6405j.m14278f(context, "context");
        return AbstractC4040a.m11465b(dp2 * context.getResources().getDisplayMetrics().density);
    }

    public final int spToPx(Context context, float sp2) {
        AbstractC6405j.m14278f(context, "context");
        return (int) TypedValue.applyDimension(2, sp2, context.getResources().getDisplayMetrics());
    }
}
