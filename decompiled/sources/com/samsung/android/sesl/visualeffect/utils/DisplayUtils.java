package com.samsung.android.sesl.visualeffect.utils;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.util.TypedValue;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p104dv.AbstractC4040a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tJ\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\r\u001a\u00020\tJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/utils/DisplayUtils;", "", "<init>", "()V", "dpToPx", "", "context", "Landroid/content/Context;", "dp", "", "pxToDp", "px", "spToPx", "sp", "screenToViewNormal", "Landroid/graphics/PointF;", "view", "Landroid/view/View;", "screenPos", "Landroid/graphics/Point;", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class DisplayUtils {
    public static final DisplayUtils INSTANCE = new DisplayUtils();

    private DisplayUtils() {
    }

    public final int dpToPx(Context context, float dp2) {
        AbstractC6405j.m14278f(context, "context");
        return AbstractC4040a.m11465b(dp2 * context.getResources().getDisplayMetrics().density);
    }

    public final float pxToDp(Context context, float px2) {
        AbstractC6405j.m14278f(context, "context");
        return px2 / context.getResources().getDisplayMetrics().density;
    }

    public final PointF screenToViewNormal(View view, Point screenPos) {
        AbstractC6405j.m14278f(view, "view");
        AbstractC6405j.m14278f(screenPos, "screenPos");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Point point = new Point(screenPos.x - iArr[0], screenPos.y - iArr[1]);
        return new PointF(point.x / view.getWidth(), point.y / view.getHeight());
    }

    public final int spToPx(Context context, float sp2) {
        AbstractC6405j.m14278f(context, "context");
        return (int) TypedValue.applyDimension(2, sp2, context.getResources().getDisplayMetrics());
    }
}
