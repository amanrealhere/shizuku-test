package com.samsung.android.sdk.ocr;

import android.graphics.Bitmap;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class DataConverter {
    private static final String TAG = "DataConverter";
    private final int mMaxImageWidthOrHeight;
    private float mScale = 1.0f;

    public DataConverter(int i11) {
        this.mMaxImageWidthOrHeight = i11;
    }

    public boolean convertResultScale(OCRResult oCRResult) {
        float f11 = this.mScale;
        if (f11 != 1.0f) {
            return oCRResult.scale(1.0f / f11);
        }
        return true;
    }

    public Bitmap resizeBitmap(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int iMax = Math.max(width, height);
        int i11 = this.mMaxImageWidthOrHeight;
        if (iMax <= i11) {
            this.mScale = 1.0f;
            Log.i(TAG, String.format("Resizing: (%d, %d) => No need to resize", Integer.valueOf(width), Integer.valueOf(height)));
            return bitmap;
        }
        float f11 = i11 / iMax;
        this.mScale = f11;
        int i12 = (int) (width * f11);
        int i13 = (int) (height * f11);
        Log.i(TAG, String.format("Resizing: (%d, %d) => (%d, %d) (scale=%.1f)", Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(i12), Integer.valueOf(i13), Float.valueOf(this.mScale)));
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i12, i13, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }
}
