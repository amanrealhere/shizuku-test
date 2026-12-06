package com.aman.shizukutest;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/** Circular, locally blurred bitmap background for the floating camera icon. */
final class CircularBlurDrawable extends Drawable {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Paint tintPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint borderPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private Bitmap bitmap;

    CircularBlurDrawable() {
        tintPaint.setColor(0x70202630);
        borderPaint.setStyle(Paint.Style.STROKE);
        borderPaint.setStrokeWidth(1f);
        borderPaint.setColor(0x70FFFFFF);
    }

    void setBitmap(Bitmap next) {
        if (bitmap != null && bitmap != next && !bitmap.isRecycled()) bitmap.recycle();
        bitmap = next;
        invalidateSelf();
    }

    @Override public void draw(Canvas canvas) {
        RectF bounds = new RectF(getBounds());
        if (bounds.isEmpty()) return;
        Path circle = new Path();
        circle.addOval(bounds, Path.Direction.CW);
        int save = canvas.save();
        canvas.clipPath(circle);
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(bitmap, null, bounds, paint);
        } else {
            canvas.drawColor(0xB3262B33);
        }
        canvas.drawRect(bounds, tintPaint);
        canvas.restoreToCount(save);
        canvas.drawOval(bounds, borderPaint);
    }

    @Override public void setAlpha(int alpha) {
        paint.setAlpha(alpha);
        invalidateSelf();
    }

    @Override public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        paint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override public int getOpacity() { return android.graphics.PixelFormat.TRANSLUCENT; }
}
