package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.app.smartcapture.aiassist.model.RectOffset;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/TranslateBitmapProcessor;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TranslateBitmapProcessor {

    /* JADX INFO: renamed from: a */
    public static final TranslateBitmapProcessor f10971a = new TranslateBitmapProcessor();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f10972b;

    static {
        Logger.f13199a.getClass();
        f10972b = Logger.Companion.m6513b("TranslateBitmapProcessor");
    }

    private TranslateBitmapProcessor() {
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m5745a(Bitmap bitmap, RectOffset rectOffset, float f11, RectF rectF) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, height, config);
        AbstractC6405j.m14277e(bitmapCreateBitmap2, "createBitmap(...)");
        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
        canvas2.drawColor(0);
        Paint paint = new Paint();
        float fM6136a = DimensionUtilsKt.m6136a(3.0f);
        if (f11 == -1.0f) {
            OverlayConfigs.f12500a.getClass();
            f11 = OverlayConfigs.f12506g - fM6136a;
        }
        Rune.f13043a.getClass();
        if (!Rune.f12998D0) {
            rectF = new RectF(-rectOffset.f11989a, -rectOffset.f11990b, width - rectOffset.f11991c, height - rectOffset.f11992d);
        }
        canvas2.drawRoundRect(rectF, f11, f11, paint);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawBitmap(bitmapCreateBitmap2, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m5746b(Bitmap bitmap, Bitmap bitmap2, RectF boundaryRect, Context context) {
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        AbstractC6405j.m14275c(config);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (DexUtils.m6360i(context.getDisplay())) {
            Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
            canvas.drawBitmap(bitmap, rect, rect, (Paint) null);
        } else {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        Paint paint = new Paint();
        paint.setXfermode(porterDuffXfermode);
        canvas.drawBitmap(bitmap2, boundaryRect.left, boundaryRect.top, paint);
        paint.setXfermode(null);
        return bitmapCreateBitmap;
    }
}
