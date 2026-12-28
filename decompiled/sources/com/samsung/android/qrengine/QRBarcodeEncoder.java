package com.samsung.android.qrengine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes2.dex */
public class QRBarcodeEncoder {

    public enum QRCodeErrorCorrectionLevel {
        L,
        M,
        Q,
        H
    }

    static {
        System.loadLibrary("QREngine.camera.samsung");
    }

    private static Bitmap createBitmap(Context context, Bitmap bitmap, Drawable drawable, Drawable drawable2, int i11) {
        int i12;
        int i13;
        RectF rectF;
        float f11;
        if (bitmap == null) {
            return null;
        }
        int pixel = getPixel(context, 6);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i14 = pixel * 2;
        int i15 = width + i14;
        int i16 = i14 + height;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i15, i16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#fcfcfc"));
        RectF rectF2 = new RectF(0.0f, 0.0f, i15, i16);
        float pixel2 = getPixel(context, 12);
        canvas.drawRoundRect(rectF2, pixel2, pixel2, paint);
        float f12 = pixel;
        canvas.drawBitmap(bitmap, f12, f12, (Paint) null);
        if (drawable != null) {
            float width2 = bitmap.getWidth() * (7.0f / i11);
            float f13 = width2 + f12;
            rectF = rectF2;
            f11 = pixel2;
            canvas.drawRect(f12, f12, f13, f13, paint);
            int i17 = width + pixel;
            i12 = width;
            canvas.drawRect((width - width2) + f12, f12, i17, f13, paint);
            int i18 = height + pixel;
            i13 = height;
            canvas.drawRect(f12, (height - width2) + f12, f13, i18, paint);
            int i19 = (int) width2;
            int i21 = i19 + pixel;
            drawable.setBounds(pixel, pixel, i21, i21);
            drawable.draw(canvas);
            drawable.setBounds((i12 - i19) + pixel, pixel, i17, i21);
            drawable.draw(canvas);
            drawable.setBounds(pixel, (i13 - i19) + pixel, i21, i18);
            drawable.draw(canvas);
        } else {
            i12 = width;
            i13 = height;
            rectF = rectF2;
            f11 = pixel2;
        }
        r16.setColor(Color.parseColor("#d0d0d0"));
        r16.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        r16.setStyle(style);
        rectF.set(1.0f, 1.0f, i15 - 1, i16 - 1);
        canvas.drawRoundRect(rectF, f11, f11, r16);
        r16.setStyle(style);
        r16.setColor(Color.parseColor("#fcfcfc"));
        Math.sqrt(i12 * i12 * 2);
        int i22 = pixel / 2;
        float f14 = i22;
        rectF.set(f14, f14, i12 + pixel + i22, i13 + pixel + i22);
        r16.setStrokeWidth(f14);
        if (drawable2 != null) {
            int height2 = bitmapCreateBitmap.getHeight();
            int width3 = bitmapCreateBitmap.getWidth();
            float pixel3 = getPixel(context, 3);
            int pixel4 = getPixel(context, 40);
            int i23 = (width3 - pixel4) / 2;
            int i24 = (height2 - pixel4) / 2;
            rectF.set(i23 - pixel3, i24 - pixel3, ((width3 + pixel4) / 2) + pixel3, ((height2 + pixel4) / 2) + pixel3);
            r16.setStyle(Paint.Style.FILL);
            r16.setColor(Color.parseColor("#fcfcfc"));
            float pixel5 = (getPixel(context, 12) * 3.0f) / 2.0f;
            canvas.drawRoundRect(rectF, pixel5, pixel5, paint);
            drawable2.setBounds(i23, i24, i23 + pixel4, pixel4 + i24);
            drawable2.draw(canvas);
        }
        canvas.save();
        canvas.restore();
        return bitmapCreateBitmap;
    }

    private static void drawPattern(Context context, Canvas canvas, int i11, int i12, float f11, int i13, int i14, int i15) {
        float f12 = i15;
        float f13 = (7.0f / i14) * f12;
        float f14 = f13 / 7.0f;
        float f15 = i13;
        float f16 = f13 + f15;
        RectF rectF = new RectF(f15, f15, f16, f16);
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#fcfcfc"));
        canvas.drawRect(f15, f15, f16, f16, paint);
        float f17 = (f12 - f13) + f15;
        float f18 = i15 + i13;
        canvas.drawRect(f17, f15, f18, f16, paint);
        canvas.drawRect(f15, f17, f16, f18, paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(i12);
        paint.setStrokeWidth(f14);
        float pixel = getPixel(context, 12);
        canvas.drawRoundRect(rectF, f11, f11, paint);
        canvas.drawRoundRect(f17, f15, f18, f16, pixel, pixel, paint);
        canvas.drawRoundRect(f15, f17, f16, f18, pixel, pixel, paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i11);
        float f19 = 2.0f * f14;
        float f21 = f15 + f19;
        float f22 = f14 * 5.0f;
        float f23 = f15 + f22;
        rectF.set(f21, f21, f23, f23);
        canvas.drawRoundRect(rectF, f11, f11, paint);
        float f24 = f17 + f19;
        float f25 = f17 + f22;
        rectF.set(f24, f19 + f18, f25, f18 + f22);
        canvas.drawRoundRect(rectF, f11, f11, paint);
        rectF.set(f21, f24, f23, f25);
        canvas.drawRoundRect(rectF, f11, f11, paint);
    }

    private static native Bitmap generateAppQR(String str, int i11, int i12, int[] iArr);

    private static native Bitmap generateQR(String str, int i11, int i12);

    public static Bitmap generateQRCode(String str, int i11, QRCodeErrorCorrectionLevel qRCodeErrorCorrectionLevel) {
        return generateQR(str, i11, qRCodeErrorCorrectionLevel.ordinal());
    }

    private static native Bitmap generateQRlogo(String str, int i11, int i12, int i13, Bitmap bitmap, int i14, int i15, int[] iArr);

    private static int getPixel(Context context, int i11) {
        if (context.getResources() == null) {
            return 0;
        }
        return (int) TypedValue.applyDimension(1, i11, context.getResources().getDisplayMetrics());
    }

    public static Bitmap generateQRCode(Context context, String str, int i11, int i12) {
        return generateAppQR(str, i12, i11, new int[2]);
    }

    public static Bitmap generateQRCode(Context context, String str, int i11, Bitmap bitmap, Bitmap bitmap2) {
        int[] iArr = new int[2];
        return createBitmap(context, generateAppQR(str, getPixel(context, 188), i11, iArr), bitmap, bitmap2, iArr[0]);
    }

    public static Bitmap generateQRCode(Context context, String str, int i11, Drawable drawable, Drawable drawable2) {
        int[] iArr = new int[2];
        return createBitmap(context, generateAppQR(str, getPixel(context, 188), i11, iArr), drawable, drawable2, iArr[0]);
    }

    private static Bitmap createBitmap(Context context, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, int i11) {
        int i12;
        float f11;
        RectF rectF;
        if (bitmap == null) {
            return null;
        }
        int pixel = getPixel(context, 6);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i13 = pixel * 2;
        int i14 = width + i13;
        int i15 = i13 + height;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i14, i15, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#fcfcfc"));
        RectF rectF2 = new RectF(0.0f, 0.0f, i14, i15);
        float pixel2 = getPixel(context, 12);
        canvas.drawRoundRect(rectF2, pixel2, pixel2, paint);
        float f12 = pixel;
        canvas.drawBitmap(bitmap, f12, f12, (Paint) null);
        if (bitmap2 != null) {
            int width2 = bitmap2.getWidth();
            int height2 = bitmap2.getHeight();
            float width3 = bitmap.getWidth() * (7.0f / i11);
            float width4 = width3 / bitmap2.getWidth();
            Matrix matrix = new Matrix();
            matrix.postScale(width4, width4);
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap2, 0, 0, width2, height2, matrix, true);
            float f13 = width3 + f12;
            i12 = pixel;
            f11 = pixel2;
            rectF = rectF2;
            canvas.drawRect(f12, f12, f13, f13, paint);
            float f14 = (width - width3) + f12;
            canvas.drawRect(f14, f12, width + i12, f13, paint);
            float f15 = (height - width3) + f12;
            canvas.drawRect(f12, f15, f13, height + i12, paint);
            canvas.drawBitmap(bitmapCreateBitmap2, f12, f12, (Paint) null);
            canvas.drawBitmap(bitmapCreateBitmap2, f14, f12, (Paint) null);
            canvas.drawBitmap(bitmapCreateBitmap2, f12, f15, (Paint) null);
        } else {
            i12 = pixel;
            f11 = pixel2;
            rectF = rectF2;
        }
        paint.setColor(Color.parseColor("#d0d0d0"));
        paint.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        rectF.set(1.0f, 1.0f, i14 - 1, i15 - 1);
        canvas.drawRoundRect(rectF, f11, f11, paint);
        paint.setStyle(style);
        paint.setColor(Color.parseColor("#fcfcfc"));
        Math.sqrt(width * width * 2);
        int i16 = i12 / 2;
        float f16 = i16;
        rectF.set(f16, f16, width + i12 + i16, height + i12 + i16);
        paint.setStrokeWidth(i16 + 1);
        if (bitmap3 != null) {
            int height3 = bitmapCreateBitmap.getHeight();
            int width5 = bitmapCreateBitmap.getWidth();
            float pixel3 = getPixel(context, 3);
            int pixel4 = getPixel(context, 40);
            float f17 = (width5 - pixel4) / 2;
            float f18 = (height3 - pixel4) / 2;
            rectF.set(f17 - pixel3, f18 - pixel3, ((width5 + pixel4) / 2) + pixel3, ((height3 + pixel4) / 2) + pixel3);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(Color.parseColor("#fcfcfc"));
            float pixel5 = (getPixel(context, 12) * 3.0f) / 2.0f;
            canvas.drawRoundRect(rectF, pixel5, pixel5, paint);
            int width6 = bitmap3.getWidth();
            int height4 = bitmap3.getHeight();
            float f19 = pixel4;
            Matrix matrix2 = new Matrix();
            matrix2.postScale(f19 / width6, f19 / height4);
            canvas.drawBitmap(Bitmap.createBitmap(bitmap3, 0, 0, width6, height4, matrix2, true), f17, f18, (Paint) null);
        }
        canvas.save();
        canvas.restore();
        return bitmapCreateBitmap;
    }
}
