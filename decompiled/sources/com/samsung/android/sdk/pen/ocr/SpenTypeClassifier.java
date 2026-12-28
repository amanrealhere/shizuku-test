package com.samsung.android.sdk.pen.ocr;

import android.graphics.Bitmap;
import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class SpenTypeClassifier implements SpenITypeClassifier {
    private static final String TAG = "SpenTypeClassifier";
    private long mNativeHandle;

    public SpenTypeClassifier(long j11) {
        this.mNativeHandle = j11;
        Log.i(TAG, "SpenTypeClassifier is created! [mNativeHandle : " + Long.toHexString(this.mNativeHandle) + "]");
    }

    private native void Native_finalize(long j11);

    private native boolean Native_isHandwrittenImage(long j11, Bitmap bitmap);

    private native boolean Native_isPrintedImage(long j11, Bitmap bitmap);

    private boolean isDebugMode() {
        try {
            return new File("/data/local/tmp/isHandwritten.test").exists();
        } catch (Exception e2) {
            Log.e(TAG, "Fail to check debug file! : " + e2.getMessage());
            return false;
        }
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenITypeClassifier
    public void close() {
        long j11 = this.mNativeHandle;
        if (j11 != 0) {
            Native_finalize(j11);
        }
        this.mNativeHandle = 0L;
    }

    public void finalize() throws Throwable {
        super.finalize();
        close();
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenITypeClassifier
    public boolean isHandwrittenImage(Bitmap bitmap) {
        if (this.mNativeHandle == 0) {
            return false;
        }
        if (isDebugMode()) {
            return true;
        }
        return Native_isHandwrittenImage(this.mNativeHandle, bitmap);
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenITypeClassifier
    public boolean isPrintedImage(Bitmap bitmap) {
        long j11 = this.mNativeHandle;
        if (j11 != 0) {
            return Native_isPrintedImage(j11, bitmap);
        }
        return false;
    }
}
