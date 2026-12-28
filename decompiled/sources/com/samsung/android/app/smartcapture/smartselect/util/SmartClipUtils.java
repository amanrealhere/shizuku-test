package com.samsung.android.app.smartcapture.smartselect.util;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.WindowInsets;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class SmartClipUtils {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SelectMode {
        private static final /* synthetic */ SelectMode[] $VALUES;
        public static final SelectMode AGIF_MODE;
        public static final SelectMode LASSO_MODE;
        public static final SelectMode OVAL_MODE;
        public static final SelectMode PIN_MODE;
        public static final SelectMode RECTANGLE_MODE;
        public static final SelectMode SEGMENT_MODE;

        static {
            SelectMode selectMode = new SelectMode("RECTANGLE_MODE", 0);
            RECTANGLE_MODE = selectMode;
            SelectMode selectMode2 = new SelectMode("LASSO_MODE", 1);
            LASSO_MODE = selectMode2;
            SelectMode selectMode3 = new SelectMode("OVAL_MODE", 2);
            OVAL_MODE = selectMode3;
            SelectMode selectMode4 = new SelectMode("AGIF_MODE", 3);
            AGIF_MODE = selectMode4;
            SelectMode selectMode5 = new SelectMode("PIN_MODE", 4);
            PIN_MODE = selectMode5;
            SelectMode selectMode6 = new SelectMode("SEGMENT_MODE", 5);
            SEGMENT_MODE = selectMode6;
            $VALUES = new SelectMode[]{selectMode, selectMode2, selectMode3, selectMode4, selectMode5, selectMode6};
        }

        public static SelectMode valueOf(String str) {
            return (SelectMode) Enum.valueOf(SelectMode.class, str);
        }

        public static SelectMode[] values() {
            return (SelectMode[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SmartSelectLaunchMode {
        private static final /* synthetic */ SmartSelectLaunchMode[] $VALUES;
        public static final SmartSelectLaunchMode MODE_EDGE;
        public static final SmartSelectLaunchMode MODE_SPEN;

        static {
            SmartSelectLaunchMode smartSelectLaunchMode = new SmartSelectLaunchMode("MODE_SPEN", 0);
            MODE_SPEN = smartSelectLaunchMode;
            SmartSelectLaunchMode smartSelectLaunchMode2 = new SmartSelectLaunchMode("MODE_EDGE", 1);
            MODE_EDGE = smartSelectLaunchMode2;
            $VALUES = new SmartSelectLaunchMode[]{smartSelectLaunchMode, smartSelectLaunchMode2};
        }

        public static SmartSelectLaunchMode valueOf(String str) {
            return (SmartSelectLaunchMode) Enum.valueOf(SmartSelectLaunchMode.class, str);
        }

        public static SmartSelectLaunchMode[] values() {
            return (SmartSelectLaunchMode[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Rect m7746a(Point point, WindowInsets windowInsets, int i11) {
        Rect rect = new Rect(0, 0, point.x, point.y);
        if (windowInsets != null) {
            Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars());
            Log.m6504d("SmartClipUtils", "getAdjustedScreenRect insets = " + insetsIgnoringVisibility);
            rect.left = rect.left + insetsIgnoringVisibility.left;
            rect.right = rect.right - insetsIgnoringVisibility.right;
            rect.bottom -= insetsIgnoringVisibility.bottom - i11;
        }
        return rect;
    }

    /* JADX INFO: renamed from: b */
    public static float m7747b(Context context, Rect rect) {
        float f11;
        int iHeight;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.pin_ui_floating_mini_size) - (context.getResources().getDimensionPixelSize(R.dimen.pin_ui_thumbnail_frame_padding) * 2);
        float integer = context.getResources().getInteger(R.integer.pin_resize_scale_rate) / 100.0f;
        if (DeviceUtils.m6342u(context).y * 0.85f < rect.height()) {
            integer = context.getResources().getInteger(R.integer.pin_resize_scale_rate_big_height) / 100.0f;
        }
        float f12 = dimensionPixelSize;
        if (rect.width() * integer >= f12 && rect.height() * integer >= f12) {
            return integer;
        }
        Point pointM6342u = DeviceUtils.m6342u(context);
        if (rect.width() > pointM6342u.x || rect.height() > pointM6342u.y) {
            int i11 = pointM6342u.x;
            pointM6342u.x = pointM6342u.y;
            pointM6342u.y = i11;
        }
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.pin_ui_floating_right_margin);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.pin_ui_floating_top_margin);
        int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_height);
        int iM6735a = NavigationBarUtils.m6735a(context);
        pointM6342u.x -= dimensionPixelSize2 * 2;
        pointM6342u.y -= ((dimensionPixelSize4 * 2) + dimensionPixelSize3) + iM6735a;
        float fWidth = f12 / (rect.width() < rect.height() ? rect.width() : rect.height());
        if (rect.width() > rect.height()) {
            float fWidth2 = rect.width() * fWidth;
            int i12 = pointM6342u.x;
            if (fWidth2 > i12) {
                f11 = i12;
                iHeight = rect.width();
                return (f11 / (iHeight * fWidth)) * fWidth;
            }
            return fWidth;
        }
        float fHeight = rect.height() * fWidth;
        int i13 = pointM6342u.y;
        if (fHeight > i13) {
            f11 = i13;
            iHeight = rect.height();
            return (f11 / (iHeight * fWidth)) * fWidth;
        }
        return fWidth;
    }
}
