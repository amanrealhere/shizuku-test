package com.samsung.android.app.smartcapture.aiassist.controller.selectionrect;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropBoundaryRectUtils;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CropBoundaryRectUtils {

    /* JADX INFO: renamed from: a */
    public static final CropBoundaryRectUtils f11660a = new CropBoundaryRectUtils();

    private CropBoundaryRectUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static void m5892a(RectF rectF, Context context, Point point) {
        AbstractC6405j.m14278f(context, "context");
        CropBoundaryRectConstants.f11654a.getClass();
        float fM6136a = DimensionUtilsKt.m6136a(CropBoundaryRectConstants.f11655b);
        if (point == null) {
            point = DeviceUtils.m6332p(context, null);
        }
        float f11 = rectF.left - fM6136a;
        if (f11 >= 0.0f) {
            rectF.left = f11;
        }
        float f12 = rectF.top - fM6136a;
        if (f12 >= 0.0f) {
            rectF.top = f12;
        }
        float f13 = rectF.right + fM6136a;
        if (f13 <= point.x) {
            rectF.right = f13;
        }
        float f14 = rectF.bottom + fM6136a;
        if (f14 <= point.y) {
            rectF.bottom = f14;
        }
    }

    /* JADX INFO: renamed from: b */
    public static RectF m5893b(RectF boundaryRect, ScreenBoundaryInfo sizeBoundaryInfo) {
        boolean z9;
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AbstractC6405j.m14278f(sizeBoundaryInfo, "sizeBoundaryInfo");
        RectF rectF = new RectF(boundaryRect);
        if (sizeBoundaryInfo.f12003g == -1.0f) {
            sizeBoundaryInfo.f12003g = sizeBoundaryInfo.f11997a.getResources().getDimension(R.dimen.ai_select_selection_min_height_width_without_border);
        }
        float f11 = sizeBoundaryInfo.f12003g;
        Point pointM5977g = sizeBoundaryInfo.m5977g();
        int i11 = sizeBoundaryInfo.m5973c().bottom;
        if (rectF.height() <= f11) {
            float fHeight = ((int) (f11 - rectF.height())) / 2;
            rectF.top -= fHeight;
            rectF.bottom += fHeight;
            z9 = true;
        } else {
            z9 = false;
        }
        if (rectF.width() <= f11) {
            float fWidth = ((int) (f11 - rectF.width())) / 2;
            rectF.left -= fWidth;
            rectF.right += fWidth;
        }
        int i12 = pointM5977g.y;
        float f12 = i12;
        float f13 = i11;
        if (f12 - rectF.bottom <= f13) {
            rectF.bottom = f12 - f13;
            if (z9) {
                rectF.top = (i12 - i11) - f11;
            }
        }
        return rectF;
    }

    /* JADX INFO: renamed from: c */
    public static void m5894c(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        if (rect3.intersect(rect2)) {
            rect.right -= rect3.width() / 2;
            rect2.left = (rect3.width() / 2) + rect2.left;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m5895d(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        if (rect3.intersect(rect2)) {
            rect.bottom -= rect3.height() / 2;
            rect2.top = (rect3.height() / 2) + rect2.top;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m5896e(Rect rect, ScreenBoundaryInfo screenBoundaryInfo, int i11) {
        AbstractC6405j.m14278f(screenBoundaryInfo, "screenBoundaryInfo");
        float f11 = (i11 == 2 || i11 == 3) ? 0.5f : 1.0f;
        float fWidth = rect.width() * f11;
        float fHeight = rect.height() * f11;
        int i12 = (int) fWidth;
        rect.left = Math.max(rect.left - i12, 0);
        int i13 = (int) fHeight;
        rect.top = Math.max(rect.top - i13, 0);
        rect.right = Math.min(rect.right + i12, screenBoundaryInfo.m5977g().x);
        rect.bottom = Math.min(rect.bottom + i13, (int) screenBoundaryInfo.m5971a());
    }
}
