package com.samsung.android.app.smartcapture.solution.solutionadapter.document;

import android.graphics.Bitmap;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class OpenCVNativeAPI {
    static {
        try {
            System.loadLibrary("opencv_native");
            Log.i("OpenCVNativeAPI", "libopencv_native.so loaded successfully!!");
        } catch (UnsatisfiedLinkError e2) {
            Log.e("OpenCVNativeAPI", "Could not load libopencv_native.so ", e2);
        }
    }

    public native long bitmapToMat(Bitmap bitmap, int i11, int i12);

    public native long canny(long j11, int i11, int i12, double d11, double d12);

    public native long createMemStorage();

    public native long cvtColorBGR2Gray(long j11, int i11, int i12);

    public native int findContours(long j11, long j12, long[] jArr);

    public native long gaussianBlur(long j11, int i11, int i12, int i13, double d11);

    public native double[] getContourPoints(long j11);

    public native double[][] getHoughLineSegments(long j11);

    public native long houghLinesP(long j11, int i11, int i12, double d11, double d12, int i13, double d13, double d14);

    public native void releaseImage(long j11);

    public native void releaseMat(long j11);

    public native void releaseMemStorage(long j11);
}
