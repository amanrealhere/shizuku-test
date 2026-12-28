package com.samsung.android.sdk.pen.ocr;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class SpenOcrRecognitionListener {
    private static final String TAG = "SpenOcrRecognitionListener";
    private long mNativeHandle;

    public SpenOcrRecognitionListener() {
        this.mNativeHandle = 0L;
        this.mNativeHandle = Native_init(this);
        Log.i(TAG, "SpenOcrRecognitionListener is created! mNativeHandle : " + Long.toHexString(this.mNativeHandle));
    }

    private native void Native_finalize(long j11);

    private native long Native_init(SpenOcrRecognitionListener spenOcrRecognitionListener);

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

    public void onPageRecognitionCompleted(SpenOcrPageData spenOcrPageData) {
        Log.i(TAG, "SpenOcrRecognitionListener onPageRecognitionCompleted");
    }

    public void onPageRecognitionStarted() {
        Log.i(TAG, "SpenOcrRecognitionListener onPageRecognitionStarted");
    }

    public void onTextBlockDetected(SpenOcrBlockData spenOcrBlockData) {
        Log.i(TAG, "SpenOcrRecognitionListener onTextBlockDetected");
    }

    public void onTextLineDetected(SpenOcrLineData spenOcrLineData) {
        Log.i(TAG, "SpenOcrRecognitionListener onTextLineDetected");
    }

    public void onTextLineRecognized(SpenOcrLineData spenOcrLineData) {
        Log.i(TAG, "SpenOcrRecognitionListener onTextLineRecognized");
    }
}
