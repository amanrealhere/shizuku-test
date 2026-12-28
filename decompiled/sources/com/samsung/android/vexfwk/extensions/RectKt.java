package com.samsung.android.vexfwk.extensions;

import android.graphics.Point;
import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"toArrayOfPoints", "", "Landroid/graphics/Point;", "Landroid/graphics/Rect;", "(Landroid/graphics/Rect;)[Landroid/graphics/Point;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 2, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class RectKt {
    public static final Point[] toArrayOfPoints(Rect rect) {
        AbstractC6405j.m14278f(rect, "<this>");
        return new Point[]{new Point(rect.left, rect.top), new Point(rect.right, rect.top), new Point(rect.right, rect.bottom), new Point(rect.left, rect.bottom)};
    }
}
