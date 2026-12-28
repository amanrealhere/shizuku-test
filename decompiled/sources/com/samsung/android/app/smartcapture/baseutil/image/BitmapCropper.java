package com.samsung.android.app.smartcapture.baseutil.image;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/image/BitmapCropper;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BitmapCropper {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f13109a = 0;

    static {
        new BitmapCropper();
    }

    private BitmapCropper() {
    }

    /* JADX INFO: renamed from: a */
    public static final Bitmap m6440a(Bitmap screenshot, RectF boundaryRect) {
        AbstractC6405j.m14278f(screenshot, "screenshot");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        Rect rect = new Rect(AbstractC10177l0.m19436b(boundaryRect));
        rect.sort();
        rect.left = Math.max(rect.left, 0);
        rect.top = Math.max(rect.top, 0);
        rect.right = Math.min(rect.right, screenshot.getWidth());
        rect.bottom = Math.min(rect.bottom, screenshot.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(screenshot, rect.left, rect.top, rect.width(), rect.height());
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }
}
