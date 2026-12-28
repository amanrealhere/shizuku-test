package com.samsung.android.app.smartcapture.baseutil.aliveshot.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.logHelper.AliveShotDebugLog;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class AliveShotImageUtils {
    /* JADX INFO: renamed from: a */
    public static Bitmap m6190a(Context context) {
        HashMap map = DeviceUtils.f12964a;
        int iM6324l = 0;
        boolean z9 = Rune.f13075n && DeviceUtils.m6295T(context);
        if (z9) {
            Log.m6501a("AliveShotImageUtils", "Edge Device and Edge is Activated");
            iM6324l = DeviceUtils.m6324l(context);
            DeviceUtils.m6347w0(context, 100);
            try {
                Thread.sleep(10L);
            } catch (InterruptedException unused) {
                Log.m6502b("AliveShotImageUtils", "InterruptedException occurred");
            }
        }
        Bitmap bitmapM6724i = CaptureUtils.m6724i("AliveShotImageUtils", context, 1.0f, 1, true);
        if (z9) {
            Log.m6501a("AliveShotImageUtils", "Reset edge to previous value : " + iM6324l);
            DeviceUtils.m6347w0(context, iM6324l);
        }
        return bitmapM6724i;
    }

    /* JADX INFO: renamed from: b */
    public static void m6191b(Canvas canvas, Rect rect, int i11) {
        Paint paint = new Paint();
        if (i11 == 0) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(-16711681);
            paint.setStrokeWidth(10.0f);
        } else if (i11 == 1) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setAlpha(20);
            paint.setColor(-16776961);
            paint.setStrokeWidth(4.0f);
        } else if (i11 != 11) {
            AliveShotDebugLog.m6189a("AliveShotImageUtils", "onDraw: Invalid Draw Type");
        } else {
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(-65536);
            paint.setStrokeWidth(10.0f);
        }
        if (i11 == 1) {
            RectF rectF = new RectF(rect);
            new Path().addRect(rectF, Path.Direction.CW);
            paint.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{Color.parseColor("#7f9fff"), Color.parseColor("#a2ddf0"), Color.parseColor("#d86cc9")}, (float[]) null, Shader.TileMode.MIRROR));
        }
        canvas.drawRoundRect(new RectF(rect), 12.0f, 12.0f, paint);
    }

    /* JADX INFO: renamed from: c */
    public static Point m6192c(Context context) {
        if (context == null) {
            Log.m6502b("AliveShotImageUtils", "getScreenSize : context is NULL!!!");
            return new Point();
        }
        Rect rectM6336r = DeviceUtils.m6336r(context);
        Point point = new Point();
        point.x = rectM6336r.width();
        point.y = rectM6336r.height();
        Log.m6501a("AliveShotImageUtils", "getScreenSize : " + point);
        return point;
    }
}
