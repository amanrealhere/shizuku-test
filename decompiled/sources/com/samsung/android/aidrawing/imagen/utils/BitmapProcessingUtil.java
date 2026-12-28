package com.samsung.android.aidrawing.imagen.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.aidrawing.view.size.WaterMarkParamsFactory;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.cover.ScoverState;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11227oc;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/utils/BitmapProcessingUtil;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BitmapProcessingUtil {

    /* JADX INFO: renamed from: a */
    public static final BitmapProcessingUtil f9315a = new BitmapProcessingUtil();

    private BitmapProcessingUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m4974a(DrawingActivity drawingActivity, Bitmap bitmap, Bitmap bitmap2) {
        float height;
        float fDescent;
        int width = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        AbstractC6405j.m14275c(config);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height2, config);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        DisplayUtils.f8715a.getClass();
        int iM4892d = DisplayUtils.m4892d(drawingActivity);
        int fraction = (int) drawingActivity.getResources().getFraction(R.fraction.ai_drawing_result_image_max_width, iM4892d, iM4892d);
        float fMax = Math.max(bitmap.getWidth(), bitmap.getHeight()) / fraction;
        WaterMarkParamsFactory.f9798a.getClass();
        float fraction2 = drawingActivity.getResources().getFraction(WaterMarkParamsFactory.m5125a().mo5122a(), fraction, fraction) * fMax;
        canvas.drawBitmap(bitmap2, fraction2, (bitmap.getHeight() - fraction2) - bitmap2.getHeight(), (Paint) null);
        float fraction3 = drawingActivity.getResources().getFraction(WaterMarkParamsFactory.m5125a().mo5124c(), fraction, fraction) * fMax;
        Paint paint = new Paint(65);
        paint.setStyle(Paint.Style.STROKE);
        paint.setTextSize(bitmap2.getWidth());
        paint.setStrokeWidth(drawingActivity.getResources().getDimensionPixelSize(R.dimen.ai_drawing_watermark_text_outline_width));
        AiDrawingRune.f8676a.getClass();
        boolean z9 = AiDrawingRune.f8678c;
        paint.setColor(z9 ? drawingActivity.getResources().getColor(R.color.ai_drawing_watermark_text_outline_color_chn, null) : drawingActivity.getResources().getColor(R.color.ai_drawing_watermark_text_outline_color, null));
        paint.setTextAlign(Paint.Align.LEFT);
        float width2 = fraction3 + fraction2 + bitmap2.getWidth();
        if (z9) {
            height = bitmap.getHeight() - (fraction2 / 2);
            fDescent = paint.descent();
        } else {
            height = bitmap.getHeight() - fraction2;
            fDescent = paint.descent();
        }
        float f11 = height - fDescent;
        String string = z9 ? drawingActivity.getResources().getString(R.string.ai_drawing_watermark_text_chn) : drawingActivity.getResources().getString(R.string.ai_drawing_watermark_text);
        AbstractC6405j.m14275c(string);
        canvas.drawText(string, width2, f11, paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(z9 ? drawingActivity.getResources().getColor(R.color.ai_drawing_watermark_text_color_chn, null) : drawingActivity.getResources().getColor(R.color.ai_drawing_watermark_text_color, null));
        canvas.drawText(string, width2, f11, paint);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m4975b(Bitmap bitmap, RectF rectF) {
        rectF.intersect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height());
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: c */
    public static Bitmap m4976c(DrawingActivity drawingActivity, Bitmap bitmap) {
        DeviceUtils.f8709a.getClass();
        return DeviceUtils.m4886e(drawingActivity) ? m4977d(m4978e(bitmap)) : m4977d(bitmap);
    }

    /* JADX INFO: renamed from: d */
    public static Bitmap m4977d(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: e */
    public static Bitmap m4978e(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        AbstractC6405j.m14275c(config);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        int height2 = bitmap.getHeight() * bitmap.getWidth();
        int[] iArr = new int[height2];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        for (int i11 = 0; i11 < height2; i11++) {
            int i12 = iArr[i11];
            if (i12 != 0) {
                iArr[i11] = Color.argb(ScoverState.TYPE_NFC_SMART_COVER, 255 - Color.red(i12), 255 - Color.green(iArr[i11]), 255 - Color.blue(iArr[i11]));
            }
        }
        bitmapCreateBitmap.setPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: f */
    public static Bitmap m4979f(DrawingActivity drawingActivity, Bitmap originalBitmap) {
        AbstractC6405j.m14278f(originalBitmap, "originalBitmap");
        int iMax = Math.max(originalBitmap.getWidth(), originalBitmap.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax, Bitmap.Config.ARGB_8888);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        DeviceUtils.f8709a.getClass();
        if (DeviceUtils.m4886e(drawingActivity)) {
            canvas.drawColor(-16777216);
        } else {
            canvas.drawColor(-1);
        }
        float f11 = 2;
        canvas.drawBitmap(originalBitmap, (iMax - originalBitmap.getWidth()) / f11, (iMax - originalBitmap.getHeight()) / f11, (Paint) null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: g */
    public static Bitmap m4980g(DrawingActivity drawingActivity, Bitmap bitmap) {
        Drawable drawableM20516a;
        DisplayUtils.f8715a.getClass();
        int iM4892d = DisplayUtils.m4892d(drawingActivity);
        int fraction = (int) drawingActivity.getResources().getFraction(R.fraction.ai_drawing_result_image_max_width, iM4892d, iM4892d);
        AiDrawingRune.f8676a.getClass();
        if (AiDrawingRune.f8678c) {
            drawableM20516a = AbstractC11227oc.m20516a(drawingActivity, R.drawable.ai_drawing_watermark_chn);
            AbstractC6405j.m14275c(drawableM20516a);
        } else {
            drawableM20516a = AbstractC11227oc.m20516a(drawingActivity, R.drawable.ai_drawing_watermark);
            AbstractC6405j.m14275c(drawableM20516a);
        }
        float f11 = fraction;
        int iMax = (int) ((Math.max(bitmap.getWidth(), bitmap.getHeight()) / f11) * f11);
        WaterMarkParamsFactory.f9798a.getClass();
        int fraction2 = (int) drawingActivity.getResources().getFraction(WaterMarkParamsFactory.m5125a().mo5123b(), iMax, iMax);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(fraction2, fraction2, Bitmap.Config.ARGB_8888);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableM20516a.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableM20516a.draw(canvas);
        return bitmapCreateBitmap;
    }
}
