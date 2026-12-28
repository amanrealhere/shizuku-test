package com.samsung.android.ocr;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class MOCRImage {
    private static final int MAX_AREA = 16777216;
    private static final int MAX_HEIGHT = 16384;
    private static final int MAX_WIDTH = 16384;
    private static final String TAG = "MOCRImage";
    private byte[] mByteArr;
    private int mHeight;
    private int mImageFormat;
    private float mScale = 1.0f;
    private int mWidth;

    private MOCRImage(Bitmap bitmap) throws Exception {
        if (bitmap == null || bitmap.isRecycled()) {
            MOCRLog.m8465e(TAG, "Error reading bitmap.");
            throw new Exception("Error reading bitmap. Null or recycled already.");
        }
        this.mHeight = bitmap.getHeight();
        this.mWidth = bitmap.getWidth();
        this.mImageFormat = MOCRConstants.MOCRPxlFmt.RGBA8888.getValue();
        Bitmap bitmapResizeBmp = resizeBmp(bitmap);
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapResizeBmp.getRowBytes() * this.mHeight);
            if (!bitmap.isRecycled()) {
                bitmapResizeBmp.copyPixelsToBuffer(byteBufferAllocate);
            }
            this.mByteArr = byteBufferAllocate.array();
        } catch (Error | Exception e2) {
            MOCRLog.m8465e(TAG, "Error reading bitmap. Could be recycled already.");
            throw new Exception("Error reading bitmap. Could be recycled already.", e2);
        }
    }

    public static MOCRImage fromBitmap(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            MOCRLog.m8465e(TAG, "Skipping recycled bitmap");
            return null;
        }
        if (bitmap.getConfig() == Bitmap.Config.RGBA_F16 || bitmap.getConfig() == Bitmap.Config.RGB_565) {
            try {
                return new MOCRImage(bitmap.copy(Bitmap.Config.ARGB_8888, false));
            } catch (Exception unused) {
                return null;
            }
        }
        if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            try {
                return new MOCRImage(bitmap);
            } catch (Exception unused2) {
                return null;
            }
        }
        MOCRLog.m8465e(TAG, "Bitmap format not supported " + bitmap.getConfig().toString());
        return null;
    }

    public static MOCRImage fromByteArray(byte[] bArr, int i11, int i12, int i13) {
        return new MOCRImage(bArr, i11, i12, i13);
    }

    private Bitmap resizeBmp(Bitmap bitmap) {
        boolean z9;
        int i11 = this.mHeight;
        int i12 = this.mWidth;
        if (i11 * i12 > 16777216) {
            this.mScale = (float) Math.sqrt((i12 * i11) / 1.6777216E7f);
            String str = TAG;
            MOCRLog.m8466i(str, "Area Scale : " + this.mScale);
            float f11 = (float) this.mHeight;
            float f12 = this.mScale;
            this.mHeight = (int) (f11 / f12);
            this.mWidth = (int) (this.mWidth / f12);
            MOCRLog.m8466i(str, "Updated ht / wd max area : " + this.mHeight + "  " + this.mWidth);
            z9 = true;
        } else {
            z9 = false;
        }
        int i13 = this.mWidth;
        if (i13 > 16384) {
            float f13 = i13 / 16384.0f;
            this.mHeight = (int) (this.mHeight / f13);
            this.mWidth = 16384;
            this.mScale *= f13;
            MOCRLog.m8466i(TAG, "Updated ht / wd max wd : " + this.mHeight + "  " + this.mWidth);
            z9 = true;
        }
        int i14 = this.mHeight;
        if (i14 > 16384) {
            float f14 = i14 / 16384.0f;
            this.mWidth = (int) (this.mWidth / f14);
            this.mHeight = 16384;
            this.mScale *= f14;
            MOCRLog.m8466i(TAG, "Updated ht / wd max ht : " + this.mHeight + "  " + this.mWidth);
            z9 = true;
        }
        return z9 ? Bitmap.createScaledBitmap(bitmap, this.mWidth, this.mHeight, true) : bitmap;
    }

    public byte[] getByte() {
        return this.mByteArr;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getImageFormat() {
        return this.mImageFormat;
    }

    public float getScale() {
        return this.mScale;
    }

    public int getWidth() {
        return this.mWidth;
    }

    private MOCRImage(byte[] bArr, int i11, int i12, int i13) {
        this.mByteArr = bArr;
        this.mHeight = i11;
        this.mWidth = i12;
        this.mImageFormat = i13;
    }
}
