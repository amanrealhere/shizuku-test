package com.samsung.android.imagetranslation.util;

import android.graphics.Point;
import com.samsung.android.imagetranslation.common.LTTLogger;
import com.samsung.android.imagetranslation.jni.SceneText;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class TextAlignment {
    public static final int ALIGN_CENTER = 1;
    public static final int ALIGN_LEFT = 0;
    public static final int ALIGN_RIGHT = 2;
    private static final String TAG = "TextAlignment";

    private static boolean[] detectOutliers(SceneText sceneText) {
        boolean z9;
        boolean z11;
        int i11;
        char c11;
        boolean z12 = false;
        Point[] poly = sceneText.getComponents().get(0).getPoly();
        char c12 = 1;
        boolean z13 = Math.abs(poly[0].y - poly[1].y) >= Math.abs(poly[0].x - poly[1].x);
        int size = sceneText.getComponents().size();
        boolean[] zArr = new boolean[size];
        Arrays.fill(zArr, true);
        int i12 = 0;
        boolean z14 = z13;
        while (i12 < size) {
            if (zArr[i12]) {
                int i13 = z12 ? 1 : 0;
                z14 = z14;
                while (i13 < size) {
                    if (i12 != i13) {
                        SceneText sceneText2 = sceneText.getComponents().get(i12);
                        SceneText sceneText3 = sceneText.getComponents().get(i13);
                        Point[] poly2 = sceneText2.getPoly();
                        Point[] poly3 = sceneText3.getPoly();
                        Point point = poly3[z12 ? 1 : 0];
                        double d11 = point.x;
                        double d12 = point.y;
                        Point point2 = poly3[c12];
                        int i14 = point2.x;
                        z11 = z12 ? 1 : 0;
                        i11 = size;
                        double d13 = point2.y;
                        Point point3 = poly3[2];
                        c11 = c12;
                        z9 = z14;
                        double d14 = point3.x;
                        double d15 = point3.y;
                        Point point4 = poly3[3];
                        int[] rotatedRectangleCenter = getRotatedRectangleCenter(d11, d12, i14, d13, d14, d15, point4.x, point4.y);
                        int i15 = rotatedRectangleCenter[z11 ? 1 : 0];
                        int i16 = rotatedRectangleCenter[c11];
                        if (z9) {
                            int iMin = Math.min(poly2[c11].x, poly2[2].x);
                            int iMax = Math.max(poly2[c11].x, poly2[2].x);
                            if (i15 >= iMin && i15 <= iMax) {
                                zArr[i12] = z11;
                                zArr[i13] = z11;
                            }
                        } else {
                            int iMin2 = Math.min(poly2[c11].y, poly2[2].y);
                            int iMax2 = Math.max(poly2[c11].y, poly2[2].y);
                            if (i16 >= iMin2 && i16 <= iMax2) {
                                zArr[i12] = z11;
                                zArr[i13] = z11;
                            }
                        }
                    } else {
                        z9 = z14;
                        z11 = z12 ? 1 : 0;
                        i11 = size;
                        c11 = c12;
                    }
                    i13++;
                    z12 = z11;
                    size = i11;
                    c12 = c11;
                    z14 = z9;
                }
            }
            boolean z15 = z14;
            int i17 = size;
            char c13 = c12;
            i12++;
            z12 = z12 ? 1 : 0;
            size = i17;
            c12 = c13;
            z14 = z15;
        }
        return zArr;
    }

    public static double[] generateLineEquation(double d11, double d12, double d13, double d14) {
        if (d11 == d13) {
            return new double[]{1.0d, 0.0d, -d11};
        }
        double d15 = (d14 - d12) / (d13 - d11);
        return new double[]{-d15, 1.0d, -((-(d11 * d15)) + d12)};
    }

    public static int getAlignmentOfBlock(SceneText sceneText) {
        int iMax;
        int i11;
        int i12;
        int i13;
        boolean[] zArrDetectOutliers = detectOutliers(sceneText);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int i14 = 1;
        for (int i15 = 1; i15 <= sceneText.getComponents().size(); i15++) {
            int i16 = i15 - 1;
            if (zArrDetectOutliers[i16]) {
                copyOnWriteArrayList.add(sceneText.getComponents().get(i16));
            }
        }
        LTTLogger.m8354d(TAG, "detectOutliers: Lines to consider - " + copyOnWriteArrayList.size() + " out of " + sceneText.getComponents().size());
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i21 = 0;
        int i22 = 1;
        while (i22 <= copyOnWriteArrayList.size()) {
            if (i22 == i14) {
                i11 = i17;
                i12 = i14;
                i13 = i22;
            } else {
                Point[] poly = ((SceneText) copyOnWriteArrayList.get(i22 - 2)).getPoly();
                int i23 = i22 - 1;
                Point[] poly2 = ((SceneText) copyOnWriteArrayList.get(i23)).getPoly();
                Point point = poly2[i17];
                double d11 = point.x;
                double d12 = point.y;
                Point point2 = poly2[3];
                i11 = i17;
                i12 = i14;
                i13 = i22;
                double[] dArrGenerateLineEquation = generateLineEquation(d11, d12, point2.x, point2.y);
                Point point3 = poly2[i12];
                double d13 = point3.x;
                double d14 = point3.y;
                Point point4 = poly2[2];
                double[] dArrGenerateLineEquation2 = generateLineEquation(d13, d14, point4.x, point4.y);
                double d15 = dArrGenerateLineEquation[i11];
                double d16 = dArrGenerateLineEquation[i12];
                double d17 = dArrGenerateLineEquation[2];
                Point point5 = poly[i11];
                float perpendicularDistanceOfPointFromLine = (float) getPerpendicularDistanceOfPointFromLine(d15, d16, d17, point5.x, point5.y);
                double d18 = dArrGenerateLineEquation2[i11];
                double d19 = dArrGenerateLineEquation2[i12];
                double d21 = dArrGenerateLineEquation2[2];
                Point point6 = poly[i12];
                float perpendicularDistanceOfPointFromLine2 = (float) getPerpendicularDistanceOfPointFromLine(d18, d19, d21, point6.x, point6.y);
                float fAbs = Math.abs(perpendicularDistanceOfPointFromLine - perpendicularDistanceOfPointFromLine2);
                int width = (int) (((double) sceneText.getWidth()) * 0.03d);
                String str = TAG;
                LTTLogger.m8356h(str, "MIN_VARIATION" + width);
                LTTLogger.m8356h(str, "Text : " + ((SceneText) copyOnWriteArrayList.get(i23)).getValue());
                LTTLogger.m8356h(str, "LeftVariation - " + perpendicularDistanceOfPointFromLine + " RightVariation - " + perpendicularDistanceOfPointFromLine2 + " CenterVariation - " + fAbs);
                float f11 = (float) width;
                if (perpendicularDistanceOfPointFromLine > f11 || perpendicularDistanceOfPointFromLine2 > f11) {
                    if (perpendicularDistanceOfPointFromLine < perpendicularDistanceOfPointFromLine2 && perpendicularDistanceOfPointFromLine < fAbs) {
                        i18++;
                    } else if (perpendicularDistanceOfPointFromLine2 >= perpendicularDistanceOfPointFromLine || perpendicularDistanceOfPointFromLine2 >= fAbs) {
                        i21++;
                    } else {
                        i19++;
                    }
                }
            }
            i22 = i13 + 1;
            i17 = i11;
            i14 = i12;
        }
        int i24 = i17;
        int i25 = i14;
        if (i18 + i19 + i21 < ((int) Math.ceil(((double) sceneText.getComponents().size()) * 0.3d)) || (iMax = Math.max(i18, Math.max(i19, i21))) == i18) {
            return i24;
        }
        if (iMax == i19) {
            return 2;
        }
        return i25;
    }

    public static double getPerpendicularDistanceOfPointFromLine(double d11, double d12, double d13, double d14, double d15) {
        return Math.abs(((d15 * d12) + (d14 * d11)) + d13) / Math.sqrt((d12 * d12) + (d11 * d11));
    }

    private static int[] getRotatedRectangleCenter(double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18) {
        double d19 = (((d11 + d13) + d15) + d17) / 4.0d;
        double d21 = (((d12 + d14) + d16) + d18) / 4.0d;
        double dAtan2 = Math.atan2(d14 - d12, d13 - d11);
        return new int[]{(int) ((Math.cos(dAtan2) * d19) - (Math.sin(dAtan2) * d21)), (int) ((Math.cos(dAtan2) * d21) + (Math.sin(dAtan2) * d19))};
    }
}
