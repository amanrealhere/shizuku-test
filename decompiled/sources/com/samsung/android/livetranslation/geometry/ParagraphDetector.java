package com.samsung.android.livetranslation.geometry;

import android.graphics.Point;

/* JADX INFO: loaded from: classes.dex */
public class ParagraphDetector {
    private ParagraphAlgorithm mMode = ParagraphAlgorithm.RANDOM_FOREST;

    /* JADX INFO: renamed from: com.samsung.android.livetranslation.geometry.ParagraphDetector$1 */
    public static /* synthetic */ class C27861 {

        /* JADX INFO: renamed from: $SwitchMap$com$samsung$android$livetranslation$geometry$ParagraphDetector$ParagraphAlgorithm */
        static final /* synthetic */ int[] f17869xb79f61a2;

        static {
            int[] iArr = new int[ParagraphAlgorithm.values().length];
            f17869xb79f61a2 = iArr;
            try {
                iArr[ParagraphAlgorithm.RANDOM_FOREST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17869xb79f61a2[ParagraphAlgorithm.DATA_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum ParagraphAlgorithm {
        RANDOM_FOREST,
        DATA_SET
    }

    private boolean dataSet(Point[] pointArr, Point[] pointArr2, int i11, int i12) {
        return false;
    }

    private boolean randomForest(Point[] pointArr, Point[] pointArr2, int i11, int i12) {
        return false;
    }

    public boolean isSameParagraph(Point[] pointArr, Point[] pointArr2, int i11, int i12) {
        int i13 = C27861.f17869xb79f61a2[this.mMode.ordinal()];
        if (i13 == 1) {
            return randomForest(pointArr, pointArr2, i11, i12);
        }
        if (i13 != 2) {
            return false;
        }
        return dataSet(pointArr, pointArr2, i11, i12);
    }
}
