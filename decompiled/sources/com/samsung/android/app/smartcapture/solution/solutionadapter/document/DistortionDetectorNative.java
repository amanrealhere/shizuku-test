package com.samsung.android.app.smartcapture.solution.solutionadapter.document;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class DistortionDetectorNative {

    public static class AnalysisResult {

        /* JADX INFO: renamed from: a */
        public final boolean f16992a;

        /* JADX INFO: renamed from: b */
        public final boolean f16993b;

        /* JADX INFO: renamed from: c */
        public final double f16994c;

        /* JADX INFO: renamed from: d */
        public final double f16995d;

        public AnalysisResult(boolean z9, boolean z11, double d11, double d12) {
            this.f16992a = z9;
            this.f16993b = z11;
            this.f16994c = d11;
            this.f16995d = d12;
        }
    }

    public static final class LineAnalysis {

        /* JADX INFO: renamed from: a */
        public final double f16996a;

        /* JADX INFO: renamed from: b */
        public final double f16997b;

        public LineAnalysis(double d11, double d12) {
            this.f16996a = d11;
            this.f16997b = d12;
        }
    }

    /* JADX INFO: renamed from: a */
    public static double m8071a(OpenCVNativeAPI openCVNativeAPI, long j11, int i11) throws Throwable {
        OpenCVNativeAPI openCVNativeAPI2;
        double d11;
        long jCreateMemStorage = openCVNativeAPI.createMemStorage();
        long j12 = 0;
        double d12 = 1.0d;
        if (jCreateMemStorage == 0) {
            Log.e("DistortionDetectorNative", "Failed to create contour memory storage");
            return 1.0d;
        }
        try {
            long[] jArr = new long[1000];
            openCVNativeAPI2 = openCVNativeAPI;
            try {
                int iFindContours = openCVNativeAPI2.findContours(j11, jCreateMemStorage, jArr);
                int iMin = Math.min(Math.max(iFindContours, 0), 1000);
                Log.i("DistortionDetectorNative", "Found " + iFindContours + " exposed contours");
                int i12 = 0;
                int i13 = 0;
                double dMax = 1.0d;
                while (i12 < iMin) {
                    long j13 = j12;
                    long j14 = jArr[i12];
                    if (j14 == j13) {
                        d11 = d12;
                    } else {
                        double[] contourPoints = openCVNativeAPI2.getContourPoints(j14);
                        d11 = d12;
                        double dM8074d = m8074d(i11, contourPoints);
                        if (m8076f(dM8074d) && dM8074d >= d11) {
                            i13++;
                            dMax = Math.max(dMax, dM8074d);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Curvature contour=");
                            sb2.append(i12);
                            sb2.append(", points=");
                            sb2.append(contourPoints != null ? contourPoints.length / 2 : 0);
                            sb2.append(", ratio=");
                            sb2.append(dM8074d);
                            Log.d("DistortionDetectorNative", sb2.toString());
                        }
                    }
                    i12++;
                    d12 = d11;
                    j12 = 0;
                }
                Log.i("DistortionDetectorNative", "Curvature: qualifiedContours=" + i13 + ", maxRatio=" + dMax);
                openCVNativeAPI2.releaseMemStorage(jCreateMemStorage);
                return dMax;
            } catch (Throwable th2) {
                th = th2;
                openCVNativeAPI2.releaseMemStorage(jCreateMemStorage);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            openCVNativeAPI2 = openCVNativeAPI;
        }
    }

    /* JADX INFO: renamed from: b */
    public static LineAnalysis m8072b(OpenCVNativeAPI openCVNativeAPI, long j11, int i11, int i12) {
        long jHoughLinesP = openCVNativeAPI.houghLinesP(j11, i11, i12, 1.0d, 0.017453292519943295d, 80, 40.0d, 10.0d);
        double dSqrt = 0.0d;
        if (jHoughLinesP == 0) {
            Log.i("DistortionDetectorNative", "No Hough lines detected");
            return new LineAnalysis(0.0d, 0.0d);
        }
        double[][] houghLineSegments = openCVNativeAPI.getHoughLineSegments(jHoughLinesP);
        if (houghLineSegments == null || houghLineSegments.length == 0) {
            Log.i("DistortionDetectorNative", "No Hough line segments extracted");
            return new LineAnalysis(0.0d, 0.0d);
        }
        Log.i("DistortionDetectorNative", "Extracted " + houghLineSegments.length + " Hough lines");
        ArrayList arrayList = new ArrayList();
        int length = houghLineSegments.length;
        double d11 = 0.0d;
        double dAbs = 0.0d;
        for (int i13 = 0; i13 < length; i13++) {
            double[] dArr = houghLineSegments[i13];
            if (dArr != null && dArr.length >= 4) {
                double d12 = dArr[0];
                double d13 = dArr[1];
                double d14 = dArr[2] - d12;
                double d15 = dArr[3] - d13;
                double dHypot = Math.hypot(d14, d15);
                if (dHypot >= 25.0d) {
                    double degrees = Math.toDegrees(Math.atan2(d15, d14));
                    if (degrees < 0.0d) {
                        degrees += 180.0d;
                    }
                    if (Math.min(degrees, 180.0d - degrees) <= 20.0d) {
                        if (degrees > 90.0d) {
                            degrees -= 180.0d;
                        }
                        arrayList.add(Double.valueOf(degrees));
                        dAbs += Math.abs(degrees) * dHypot;
                        d11 += dHypot;
                    }
                }
            }
        }
        double d16 = d11 > 0.0d ? dAbs / d11 : 0.0d;
        if (arrayList.size() >= 3) {
            Iterator it = arrayList.iterator();
            double dDoubleValue = 0.0d;
            while (it.hasNext()) {
                dDoubleValue += ((Double) it.next()).doubleValue();
            }
            double size = dDoubleValue / ((double) arrayList.size());
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                double dDoubleValue2 = ((Double) it2.next()).doubleValue() - size;
                dSqrt += dDoubleValue2 * dDoubleValue2;
            }
            dSqrt = Math.sqrt(dSqrt / ((double) arrayList.size()));
        }
        return new LineAnalysis(d16, dSqrt);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:114:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c6  */
    /* JADX INFO: renamed from: c */
    public static AnalysisResult m8073c(Bitmap bitmap) throws Throwable {
        long j11;
        long jCvtColorBGR2Gray;
        long jCanny;
        long jGaussianBlur;
        long jBitmapToMat;
        if (bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return m8078h();
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        OpenCVNativeAPI openCVNativeAPI = new OpenCVNativeAPI();
        try {
            jBitmapToMat = openCVNativeAPI.bitmapToMat(bitmap, width, height);
            if (jBitmapToMat == 0) {
                try {
                    Log.e("DistortionDetectorNative", "Failed to convert bitmap to native image");
                    AnalysisResult analysisResultM8078h = m8078h();
                    if (jBitmapToMat != 0) {
                        openCVNativeAPI.releaseImage(jBitmapToMat);
                    }
                    return analysisResultM8078h;
                } catch (Throwable th2) {
                    th = th2;
                    jCvtColorBGR2Gray = 0;
                    jCanny = 0;
                }
            } else {
                try {
                    jCvtColorBGR2Gray = openCVNativeAPI.cvtColorBGR2Gray(jBitmapToMat, width, height);
                    if (jCvtColorBGR2Gray != 0) {
                        try {
                            jGaussianBlur = openCVNativeAPI.gaussianBlur(jCvtColorBGR2Gray, width, height, 5, 0.0d);
                            if (jGaussianBlur == 0) {
                                try {
                                    Log.e("DistortionDetectorNative", "Failed to apply Gaussian blur");
                                    AnalysisResult analysisResultM8078h2 = m8078h();
                                    if (jBitmapToMat != 0) {
                                        openCVNativeAPI.releaseImage(jBitmapToMat);
                                    }
                                    if (jCvtColorBGR2Gray != 0) {
                                        openCVNativeAPI.releaseMat(jCvtColorBGR2Gray);
                                    }
                                    if (jGaussianBlur != 0) {
                                        openCVNativeAPI.releaseMat(jGaussianBlur);
                                    }
                                    return analysisResultM8078h2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    openCVNativeAPI = openCVNativeAPI;
                                    jCvtColorBGR2Gray = jCvtColorBGR2Gray;
                                    jCanny = 0;
                                    j11 = 0;
                                }
                            } else {
                                openCVNativeAPI = openCVNativeAPI;
                                long j12 = jGaussianBlur;
                                j11 = 0;
                                try {
                                    jCanny = openCVNativeAPI.canny(j12, width, height, 50.0d, 150.0d);
                                    try {
                                        if (jCanny == 0) {
                                            Log.e("DistortionDetectorNative", "Failed to apply Canny edge detection");
                                            AnalysisResult analysisResultM8078h3 = m8078h();
                                            if (jBitmapToMat != 0) {
                                                openCVNativeAPI.releaseImage(jBitmapToMat);
                                            }
                                            if (jCvtColorBGR2Gray != 0) {
                                                openCVNativeAPI.releaseMat(jCvtColorBGR2Gray);
                                            }
                                            if (jGaussianBlur != 0) {
                                                openCVNativeAPI.releaseMat(j12);
                                            }
                                            if (jCanny != 0) {
                                                openCVNativeAPI.releaseMat(jCanny);
                                            }
                                            return analysisResultM8078h3;
                                        }
                                        LineAnalysis lineAnalysisM8072b = m8072b(openCVNativeAPI, jCanny, width, height);
                                        double d11 = lineAnalysisM8072b.f16996a;
                                        try {
                                            double d12 = lineAnalysisM8072b.f16997b;
                                            boolean z9 = d11 > 2.8d;
                                            boolean z11 = d12 > 3.5d;
                                            double dM8071a = m8071a(openCVNativeAPI, jCanny, width);
                                            boolean z12 = dM8071a > 1.2d;
                                            boolean z13 = z11 || z12;
                                            try {
                                                Log.i("DistortionDetectorNative", "Analysis: skewed=" + z9 + " (angle=" + d11 + "), warped=" + z13 + " (perspective=" + z11 + ", curvature=" + z12 + ", ratio=" + dM8071a + ")");
                                                AnalysisResult analysisResult = new AnalysisResult(z9, z13, d11, d12);
                                                if (jBitmapToMat != 0) {
                                                    openCVNativeAPI.releaseImage(jBitmapToMat);
                                                }
                                                if (jCvtColorBGR2Gray != 0) {
                                                    openCVNativeAPI.releaseMat(jCvtColorBGR2Gray);
                                                }
                                                if (jGaussianBlur != 0) {
                                                    openCVNativeAPI.releaseMat(j12);
                                                }
                                                if (jCanny != 0) {
                                                    openCVNativeAPI.releaseMat(jCanny);
                                                }
                                                return analysisResult;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                j12 = j12;
                                                jGaussianBlur = j12;
                                                jCvtColorBGR2Gray = jCvtColorBGR2Gray;
                                                if (jBitmapToMat != j11) {
                                                    openCVNativeAPI.releaseImage(jBitmapToMat);
                                                }
                                                if (jCvtColorBGR2Gray != j11) {
                                                    openCVNativeAPI.releaseMat(jCvtColorBGR2Gray);
                                                }
                                                if (jGaussianBlur != j11) {
                                                    openCVNativeAPI.releaseMat(jGaussianBlur);
                                                }
                                                if (jCanny != j11) {
                                                    openCVNativeAPI.releaseMat(jCanny);
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            j12 = j12;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    jGaussianBlur = j12;
                                    jCvtColorBGR2Gray = jCvtColorBGR2Gray;
                                    jCanny = 0;
                                }
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            j11 = 0;
                            jCanny = 0;
                            jGaussianBlur = jCanny;
                        }
                        if (jBitmapToMat != j11) {
                            openCVNativeAPI.releaseImage(jBitmapToMat);
                        }
                        if (jCvtColorBGR2Gray != j11) {
                            openCVNativeAPI.releaseMat(jCvtColorBGR2Gray);
                        }
                        if (jGaussianBlur != j11) {
                            openCVNativeAPI.releaseMat(jGaussianBlur);
                        }
                        if (jCanny != j11) {
                            openCVNativeAPI.releaseMat(jCanny);
                        }
                        throw th;
                    }
                    try {
                        Log.e("DistortionDetectorNative", "Failed to convert image to grayscale");
                        AnalysisResult analysisResultM8078h4 = m8078h();
                        if (jBitmapToMat != 0) {
                            openCVNativeAPI.releaseImage(jBitmapToMat);
                        }
                        if (jCvtColorBGR2Gray != 0) {
                            openCVNativeAPI.releaseMat(jCvtColorBGR2Gray);
                        }
                        return analysisResultM8078h4;
                    } catch (Throwable th9) {
                        th = th9;
                        jCanny = 0;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    j11 = 0;
                    jCvtColorBGR2Gray = 0;
                    jCanny = 0;
                }
            }
            jGaussianBlur = jCanny;
            j11 = jGaussianBlur;
        } catch (Throwable th11) {
            th = th11;
            j11 = 0;
            jCvtColorBGR2Gray = 0;
            jCanny = 0;
            jGaussianBlur = 0;
            jBitmapToMat = 0;
        }
        if (jBitmapToMat != j11) {
            openCVNativeAPI.releaseImage(jBitmapToMat);
        }
        if (jCvtColorBGR2Gray != j11) {
            openCVNativeAPI.releaseMat(jCvtColorBGR2Gray);
        }
        if (jGaussianBlur != j11) {
            openCVNativeAPI.releaseMat(jGaussianBlur);
        }
        if (jCanny != j11) {
            openCVNativeAPI.releaseMat(jCanny);
        }
        throw th;
    }

    /* JADX INFO: renamed from: d */
    public static double m8074d(int i11, double[] dArr) {
        Iterator it;
        ArrayList arrayList;
        int i12;
        Iterator it2;
        double[] dArr2 = dArr;
        if (dArr2 == null || dArr2.length < 8) {
            return Double.NaN;
        }
        int i13 = 1;
        if ((dArr2.length & 1) != 0) {
            return Double.NaN;
        }
        int length = dArr2.length / 2;
        double d11 = Double.NEGATIVE_INFINITY;
        double dMax = Double.NEGATIVE_INFINITY;
        int i14 = 0;
        double dMin = Double.POSITIVE_INFINITY;
        double dMin2 = Double.POSITIVE_INFINITY;
        while (i14 < length) {
            int i15 = i14 * 2;
            double d12 = dArr2[i15];
            int i16 = i13;
            double d13 = d11;
            double d14 = dArr2[i15 + i13];
            if (!m8076f(d12) || !m8076f(d14)) {
                return Double.NaN;
            }
            dMin = Math.min(dMin, d12);
            double dMax2 = Math.max(d13, d12);
            dMin2 = Math.min(dMin2, d14);
            dMax = Math.max(dMax, d14);
            i14++;
            i13 = i16;
            d11 = dMax2;
        }
        double d15 = d11;
        int i17 = i13;
        double d16 = d15 - dMin;
        double d17 = dMax - dMin2;
        if (d16 < Math.max(40.0d, ((double) i11) * 0.2d) || d16 / Math.max(1.0d, d17) < 4.0d) {
            return Double.NaN;
        }
        double[] dArr3 = new double[length];
        double[] dArr4 = new double[length];
        int i18 = i17;
        while (i18 < length) {
            int i19 = i18 * 2;
            int i21 = i18 - 1;
            int i22 = i21 * 2;
            int i23 = i17;
            double[] dArr5 = dArr3;
            double d18 = dArr2[i19] - dArr2[i22];
            dArr5[i18] = Math.hypot(d18, dArr2[i19 + 1] - dArr2[i22 + 1]) + dArr5[i21];
            dArr4[i18] = Math.abs(d18) + dArr4[i21];
            i18++;
            dArr3 = dArr5;
            i17 = i23;
        }
        int i24 = i17;
        double[] dArr6 = dArr3;
        int i25 = length - 1;
        int i26 = i25 * 2;
        double d19 = dArr2[0] - dArr2[i26];
        double dHypot = Math.hypot(d19, dArr2[i24] - dArr2[i26 + 1]) + dArr6[i25];
        double dAbs = Math.abs(d19) + dArr4[i25];
        if (dHypot <= 0.0d) {
            return Double.NaN;
        }
        double dMax3 = Math.max(2.0d, Math.min(4.0d, d16 * 0.01d));
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i27 = 0;
        while (i27 < length) {
            double d21 = dArr2[i27 * 2];
            if (d21 <= dMin + dMax3) {
                arrayList2.add(Integer.valueOf(i27));
            }
            if (d21 >= d15 - dMax3) {
                arrayList3.add(Integer.valueOf(i27));
            }
            i27++;
            dArr2 = dArr;
        }
        List listM8077g = m8077g(arrayList2);
        List listM8077g2 = m8077g(arrayList3);
        ArrayList arrayList4 = (ArrayList) listM8077g;
        if (arrayList4.isEmpty()) {
            return Double.NaN;
        }
        ArrayList arrayList5 = (ArrayList) listM8077g2;
        if (arrayList5.isEmpty()) {
            return Double.NaN;
        }
        Iterator it3 = arrayList4.iterator();
        double d22 = Double.POSITIVE_INFINITY;
        while (it3.hasNext()) {
            int iIntValue = ((Integer) it3.next()).intValue();
            int i28 = iIntValue * 2;
            double d23 = dArr[i28];
            double d24 = dArr[i28 + 1];
            double dMin3 = d22;
            for (Iterator it4 = arrayList5.iterator(); it4.hasNext(); it4 = it2) {
                int iIntValue2 = ((Integer) it4.next()).intValue();
                if (iIntValue == iIntValue2) {
                    it = it3;
                    arrayList = arrayList5;
                    i12 = iIntValue;
                    it2 = it4;
                } else {
                    int i29 = iIntValue2 * 2;
                    double d25 = dArr[i29];
                    double d26 = dArr[i29 + 1];
                    it = it3;
                    arrayList = arrayList5;
                    double d27 = d25 - d23;
                    i12 = iIntValue;
                    it2 = it4;
                    double dHypot2 = Math.hypot(d27, d26 - d24);
                    double dAbs2 = Math.abs(d27);
                    double d28 = 0.9d * d16;
                    if (dHypot2 >= d28 && dAbs2 >= d28) {
                        double dAbs3 = Math.abs(dArr6[iIntValue2] - dArr6[i12]);
                        double d29 = dHypot - dAbs3;
                        double dAbs4 = Math.abs(dArr4[iIntValue2] - dArr4[i12]);
                        double d31 = dAbs - dAbs4;
                        if (dAbs3 > d29) {
                            dAbs3 = d29;
                            dAbs4 = d31;
                        }
                        if (dAbs3 > 0.0d && dHypot2 > 0.0d) {
                            if (dAbs4 / Math.max(1.0d, dAbs2) <= 1.35d) {
                                double d32 = dAbs3 / dHypot2;
                                double d33 = (d32 >= 1.0d || d32 <= 0.999d) ? d32 : 1.0d;
                                if (d33 >= 1.0d && m8076f(d33)) {
                                    dMin3 = Math.min(dMin3, d33);
                                }
                            }
                        }
                    }
                    arrayList5 = arrayList;
                    it3 = it;
                    iIntValue = i12;
                }
                arrayList5 = arrayList;
                it3 = it;
                iIntValue = i12;
            }
            d22 = dMin3;
        }
        if (m8076f(d22)) {
            return d22;
        }
        return Double.NaN;
    }

    /* JADX INFO: renamed from: e */
    public static Bitmap m8075e(Bitmap bitmap, Rect rect) {
        if (bitmap != null && rect != null && !bitmap.isRecycled()) {
            int iMax = Math.max(0, rect.left);
            int iMax2 = Math.max(0, rect.top);
            int iMin = Math.min(bitmap.getWidth(), rect.right) - iMax;
            int iMin2 = Math.min(bitmap.getHeight(), rect.bottom) - iMax2;
            if (iMin > 0 && iMin2 > 0) {
                int iMax3 = Math.max(iMin, iMin2);
                float f11 = iMax3 > 750 ? 750.0f / iMax3 : 1.0f;
                if (f11 == 1.0f) {
                    return Bitmap.createBitmap(bitmap, iMax, iMax2, iMin, iMin2);
                }
                Matrix matrix = new Matrix();
                matrix.setScale(f11, f11);
                return Bitmap.createBitmap(bitmap, iMax, iMax2, iMin, iMin2, matrix, true);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m8076f(double d11) {
        return (Double.isNaN(d11) || Double.isInfinite(d11)) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public static List m8077g(ArrayList arrayList) {
        if (arrayList.size() <= 16) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(16);
        for (int i11 = 0; i11 < 16; i11++) {
            arrayList2.add((Integer) arrayList.get((int) Math.round(((((double) arrayList.size()) - 1.0d) * ((double) i11)) / (((double) 16) - 1.0d))));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: h */
    public static AnalysisResult m8078h() {
        return new AnalysisResult(false, false, 0.0d, 0.0d);
    }
}
