package com.samsung.android.aidrawing.imagen.data.factory;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.imagen.utils.BitmapProcessingUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/factory/ScribbleControlNetFactory;", "Lcom/samsung/android/aidrawing/imagen/data/factory/ControlNetFactory;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScribbleControlNetFactory extends ControlNetFactory {
    @Override // com.samsung.android.aidrawing.imagen.data.factory.ControlNetFactory
    /* JADX INFO: renamed from: a */
    public final Bitmap mo4951a(Bitmap originalBitmap) {
        AbstractC6405j.m14278f(originalBitmap, "originalBitmap");
        BitmapProcessingUtil.f9315a.getClass();
        DrawingActivity drawingActivity = this.f9172a;
        Bitmap bitmapM4979f = BitmapProcessingUtil.m4979f(drawingActivity, originalBitmap);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        float f11 = 512;
        float width = f11 / bitmapM4979f.getWidth();
        float height = f11 / bitmapM4979f.getHeight();
        Matrix matrix = new Matrix();
        matrix.setScale(width, height);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.setMatrix(matrix);
        canvas.drawBitmap(bitmapM4979f, 0.0f, 0.0f, new Paint(3));
        DeviceUtils.f8709a.getClass();
        return DeviceUtils.m4886e(drawingActivity) ? bitmapCreateBitmap : BitmapProcessingUtil.m4978e(bitmapCreateBitmap);
    }
}
