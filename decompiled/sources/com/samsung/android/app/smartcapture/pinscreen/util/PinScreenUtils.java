package com.samsung.android.app.smartcapture.pinscreen.util;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/util/PinScreenUtils;", "", "<init>", "()V", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PinScreenUtils {

    /* JADX INFO: renamed from: a */
    public static final PinLoggerImpl f13830a;

    static {
        new PinScreenUtils();
        PinLogger.f13827a.getClass();
        f13830a = PinLogger.Companion.m6994a("PinScreenUtils");
    }

    private PinScreenUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m6995a(Context context, ThumbnailView thumbnailView, boolean z9) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(thumbnailView, "thumbnailView");
        View viewFindViewById = thumbnailView.findViewById(R.id.floating_menu_container);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.view_for_blur_background);
        Drawable background = viewFindViewById2.getBackground();
        if (background != null) {
            background.setTint(context.getResources().getColor(R.color.smart_select_gif_toolbar_background, null));
        }
        if (z9 && Rune.f13085s) {
            ViewHelper.m6760g(viewFindViewById2, context.getResources().getDimensionPixelSize(R.dimen.gif_toolbar_background_radius), 0);
        } else {
            ViewHelper.m6757d(viewFindViewById2);
            thumbnailView.findViewById(R.id.pin_ui_floating_menu_view).setBackgroundResource(R.drawable.pin_ui_toolbar_background_drawable);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6996b(Context context) {
        AbstractC6405j.m14278f(context, "context");
        f13830a.m6514d("closeTranslationWindow: Sending Translation Finish BR", new Object[0]);
        context.sendBroadcast(new Intent("com.samsung.android.app.interpreter.action.TRANSLATION_FINISH_NEEDED"));
    }

    /* JADX INFO: renamed from: c */
    public static final int m6997c(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return context.getResources().getDimensionPixelSize(Rune.f13098y0 ? R.dimen.multi_pin_ui_floating_mini_thumbnail_size : R.dimen.pin_ui_floating_mini_size);
    }

    /* JADX INFO: renamed from: d */
    public static final int m6998d(Context context, ThumbnailView thumbnailView, boolean z9, boolean z11, int i11) {
        Point point;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(thumbnailView, "thumbnailView");
        int iM6316h = DeviceUtils.m6316h(context);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.pin_ui_floating_top_padding);
        DisplayInfo.f13817g.getClass();
        DisplayInfo displayInfo = DisplayInfo.f13820j;
        int iM6993c = displayInfo != null ? displayInfo.m6993c() : 0;
        DisplayInfo displayInfo2 = DisplayInfo.f13820j;
        if (displayInfo2 == null || (point = displayInfo2.m6992b()) == null) {
            point = new Point();
        }
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_height);
        if (!z11) {
            if (thumbnailView.getThumbFrameView().getHeight() > point.y && (iM6316h == 0 || iM6316h == 8)) {
                return iM6993c - dimensionPixelSize2;
            }
            i11 = iM6993c + dimensionPixelSize;
        }
        return z9 ? i11 : i11 - dimensionPixelSize2;
    }

    /* JADX INFO: renamed from: e */
    public static final Point m6999e(float f11, Rect originalBitmapRect) {
        AbstractC6405j.m14278f(originalBitmapRect, "originalBitmapRect");
        return new Point((int) (originalBitmapRect.width() * f11), (int) (originalBitmapRect.height() * f11));
    }
}
