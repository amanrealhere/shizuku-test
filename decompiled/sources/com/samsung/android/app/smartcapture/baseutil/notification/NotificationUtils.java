package com.samsung.android.app.smartcapture.baseutil.notification;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/notification/NotificationUtils;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class NotificationUtils {
    static {
        new NotificationUtils();
    }

    private NotificationUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static final Bitmap m6550a(Context context, Bitmap bitmap) {
        AbstractC6405j.m14278f(context, "context");
        Matrix matrix = new Matrix();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean z9 = height > width;
        if (DeviceUtils.m6339s0(context) || !z9) {
            return bitmap;
        }
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, width, config);
        matrix.setTranslate(0.0f, (width - height) / 2.0f);
        Canvas canvas = new Canvas();
        canvas.setBitmap(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, matrix, null);
        return bitmapCreateBitmap;
    }
}
