package com.samsung.android.sdk.pen.ocr;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
class SpenOcrRecognizer implements SpenIOcrRecognizer {
    private static final String TAG = "SpenOcrRecognizer";
    private long mNativeHandle;

    public SpenOcrRecognizer(long j11) {
        this.mNativeHandle = j11;
        Log.i(TAG, "SpenOcrRecognizer is created! [mNativeHandle : " + Long.toHexString(this.mNativeHandle) + "]");
        StringBuilder sb2 = new StringBuilder("Native Version : ");
        sb2.append(getVersion());
        Log.i(TAG, sb2.toString());
    }

    private native void Native_cancelRequest(long j11);

    private native int Native_detect(long j11, Bitmap bitmap);

    private native int Native_detect(long j11, Bitmap bitmap, SpenRecogConfig spenRecogConfig, SpenOcrRecognitionListener spenOcrRecognitionListener);

    private native void Native_finalize(long j11);

    private native String Native_getVersion(long j11);

    private native int Native_recognize(long j11, Bitmap bitmap, SpenRecogConfig spenRecogConfig, SpenOcrLineData spenOcrLineData);

    private native int Native_recognize(long j11, Bitmap bitmap, SpenRecogConfig spenRecogConfig, SpenOcrRecognitionListener spenOcrRecognitionListener);

    private native int Native_recognize_block_at(long j11, Bitmap bitmap, int i11, int i12, boolean z9, SpenRecogConfig spenRecogConfig, SpenOcrRecognitionListener spenOcrRecognitionListener);

    private native void Native_setConfiguration(long j11, String[] strArr, String[] strArr2);

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrRecognizer
    public void cancelRequest() {
        Log.i(TAG, "Native cancelRequest! mNativeHandle = " + this.mNativeHandle);
        long j11 = this.mNativeHandle;
        if (j11 != 0) {
            Native_cancelRequest(j11);
        }
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrRecognizer
    public void close() {
        long j11 = this.mNativeHandle;
        if (j11 != 0) {
            Native_finalize(j11);
        }
        this.mNativeHandle = 0L;
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrRecognizer
    public SpenOcrError detect(Bitmap bitmap) {
        Log.i(TAG, "Start detect(Bitmap) of SpenOcrRecognizer [mNativeHandle : " + Long.toHexString(this.mNativeHandle) + "]");
        if (this.mNativeHandle == 0) {
            return SpenOcrError.OE_RecogError;
        }
        SpenOcrError spenOcrError = SpenOcrError.values()[Native_detect(this.mNativeHandle, bitmap)];
        Log.i(TAG, "End of detect(Bitmap) of SpenOcrRecognizer [mNativeHandle : " + Long.toHexString(this.mNativeHandle) + "]");
        return spenOcrError;
    }

    public void finalize() throws Throwable {
        super.finalize();
        close();
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrRecognizer
    public String getVersion() {
        long j11 = this.mNativeHandle;
        if (j11 != 0) {
            return Native_getVersion(j11);
        }
        return null;
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrRecognizer
    public SpenOcrError recognize(Bitmap bitmap, SpenRecogConfig spenRecogConfig, SpenOcrRecognitionListener spenOcrRecognitionListener) {
        Log.i(TAG, "Start recognize() of SpenOcrRecognizer [mNativeHandle : " + Long.toHexString(this.mNativeHandle) + "]");
        if (this.mNativeHandle == 0) {
            return SpenOcrError.OE_RecogError;
        }
        SpenOcrError spenOcrError = SpenOcrError.values()[Native_recognize(this.mNativeHandle, bitmap, spenRecogConfig, spenOcrRecognitionListener)];
        Log.i(TAG, "End of SpenOcrRecognizer::recognize() of SpenOcrRecognizer [mNativeHandle : " + Long.toHexString(this.mNativeHandle) + "]");
        return spenOcrError;
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrRecognizer
    public SpenOcrError recognizeBlockAt(Bitmap bitmap, Point point, boolean z9, SpenRecogConfig spenRecogConfig, SpenOcrRecognitionListener spenOcrRecognitionListener) {
        Log.i(TAG, "Start recognizeBlockAt(" + point.x + "," + point.y + ") of SpenOcrRecognizer [mNativeHandle : " + Long.toHexString(this.mNativeHandle) + "]");
        if (this.mNativeHandle == 0) {
            return SpenOcrError.OE_RecogError;
        }
        SpenOcrError spenOcrError = SpenOcrError.values()[Native_recognize_block_at(this.mNativeHandle, bitmap, point.x, point.y, z9, spenRecogConfig, spenOcrRecognitionListener)];
        Log.i(TAG, "End of SpenOcrRecognizer::recognizeBlockAt() of SpenOcrRecognizer [mNativeHandle : " + Long.toHexString(this.mNativeHandle) + "]");
        return spenOcrError;
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrRecognizer
    public SpenOcrError recognize_line(Bitmap bitmap, SpenRecogConfig spenRecogConfig, SpenOcrLineData spenOcrLineData) {
        Log.i(TAG, "Start recognize_line() of SpenOcrRecognizer [mNativeHandle : " + Long.toHexString(this.mNativeHandle) + "]");
        if (this.mNativeHandle == 0) {
            return SpenOcrError.OE_RecogError;
        }
        SpenOcrError spenOcrError = SpenOcrError.values()[Native_recognize(this.mNativeHandle, bitmap, spenRecogConfig, spenOcrLineData)];
        Log.i(TAG, "End of recognize_line() of SpenOcrRecognizer [mNativeHandle : " + Long.toHexString(this.mNativeHandle) + "]");
        return spenOcrError;
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrRecognizer
    public void setConfiguration(String str, String str2) {
        long j11 = this.mNativeHandle;
        if (j11 != 0) {
            Native_setConfiguration(j11, new String[]{str}, new String[]{str2});
        }
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrRecognizer
    public void setConfiguration(String[] strArr, String[] strArr2) {
        long j11 = this.mNativeHandle;
        if (j11 != 0) {
            Native_setConfiguration(j11, strArr, strArr2);
        }
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrRecognizer
    public SpenOcrError detect(Bitmap bitmap, SpenRecogConfig spenRecogConfig, SpenOcrRecognitionListener spenOcrRecognitionListener) {
        Log.i(TAG, "Start detect() of SpenOcrRecognizer [mNativeHandle : " + Long.toHexString(this.mNativeHandle) + "]");
        if (this.mNativeHandle != 0) {
            SpenOcrError spenOcrError = SpenOcrError.values()[Native_detect(this.mNativeHandle, bitmap, spenRecogConfig, spenOcrRecognitionListener)];
            Log.i(TAG, "End of detect() of SpenOcrRecognizer [mNativeHandle : " + Long.toHexString(this.mNativeHandle) + "]");
            return spenOcrError;
        }
        return SpenOcrError.OE_RecogError;
    }
}
