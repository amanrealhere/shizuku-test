package com.samsung.android.imagetranslation.geometry;

import android.graphics.Point;

/* JADX INFO: loaded from: classes.dex */
public class LineDetector {
    private LineAlgorithm mMode = LineAlgorithm.RANDOM_FOREST;

    /* JADX INFO: renamed from: com.samsung.android.imagetranslation.geometry.LineDetector$1 */
    public static /* synthetic */ class C27521 {

        /* JADX INFO: renamed from: $SwitchMap$com$samsung$android$imagetranslation$geometry$LineDetector$LineAlgorithm */
        static final /* synthetic */ int[] f17840x5045d777;

        static {
            int[] iArr = new int[LineAlgorithm.values().length];
            f17840x5045d777 = iArr;
            try {
                iArr[LineAlgorithm.LOGISTIC_REGRESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17840x5045d777[LineAlgorithm.RANDOM_FOREST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17840x5045d777[LineAlgorithm.DATA_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum LineAlgorithm {
        LOGISTIC_REGRESSION,
        RANDOM_FOREST,
        DATA_SET
    }

    private boolean dataSet(Point[] pointArr, Point[] pointArr2, int i11, int i12) {
        return false;
    }

    private boolean logisticRegression(Point[] pointArr, Point[] pointArr2, int i11, int i12) {
        double[] dArr = {-0.18471853157439835d, -0.0031349510660258475d, 0.1794453136803585d, 0.023158140659835905d, -0.18284697975598033d, -0.0235184793319766d, 0.18588336366154318d, 0.024228456284229025d, 0.18822890144735413d, -0.06543840936111293d, -0.024772544749421054d, 0.028730626449414248d, 0.02271880842351833d, -0.02351149065570263d, -0.18391774716961576d, 0.040871512378172645d, -0.006742633478447907d, -0.004890368716609771d};
        double d11 = 0.0d;
        for (int i13 = 0; i13 < 4; i13++) {
            int i14 = i13 * 2;
            double d12 = dArr[i14];
            Point point = pointArr[i13];
            d11 = (dArr[i14 + 1] * ((double) point.y)) + (d12 * ((double) point.x)) + d11;
        }
        for (int i15 = 0; i15 < 4; i15++) {
            int i16 = i15 * 2;
            double d13 = dArr[i16 + 8];
            Point point2 = pointArr2[i15];
            d11 = (dArr[i16 + 9] * ((double) point2.y)) + (d13 * ((double) point2.x)) + d11;
        }
        return 1.0d / (Math.exp(-(((dArr[17] * ((double) i12)) + (dArr[16] * ((double) i11))) + d11)) + 1.0d) > 0.5d;
    }

    private boolean randomForest(Point[] pointArr, Point[] pointArr2, int i11, int i12) {
        return false;
    }

    public boolean isSameLine(Point[] pointArr, Point[] pointArr2, int i11, int i12) {
        int i13 = C27521.f17840x5045d777[this.mMode.ordinal()];
        if (i13 == 1) {
            return logisticRegression(pointArr, pointArr2, i11, i12);
        }
        if (i13 == 2) {
            return randomForest(pointArr, pointArr2, i11, i12);
        }
        if (i13 != 3) {
            return false;
        }
        return dataSet(pointArr, pointArr2, i11, i12);
    }
}
