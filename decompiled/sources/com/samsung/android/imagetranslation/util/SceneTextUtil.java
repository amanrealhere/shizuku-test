package com.samsung.android.imagetranslation.util;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.Size;
import com.samsung.android.imagetranslation.common.LTTLogger;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SceneTextUtil {
    private static final float ENLARGEMENT_RATIO = 1.0f;
    private static final int FONT_WEIGHT = 500;
    private static final String TAG = "SceneTextUtil";

    public static void addLangToMap(ArrayList<String> arrayList, LinkedHashMap<String, Integer> linkedHashMap) {
        for (String str : arrayList) {
            if (!"".equals(str)) {
                Integer num = linkedHashMap.get(str);
                linkedHashMap.put(str, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            }
        }
    }

    public static Matrix generateRotationMatrix(int i11, int i12, float f11, int i13) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        String str = TAG;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("generateRotationMatrix IN  : Width=", " Height=", " ResizeRatio=", i11, i12);
        sbM8502s.append(f11);
        sbM8502s.append(" Orientation=");
        sbM8502s.append(i13);
        LTTLogger.m8354d(str, sbM8502s.toString());
        float f12 = i11;
        int i14 = (int) ((f12 * 1.0f) / f11);
        float f13 = i12;
        int i15 = (int) ((1.0f * f13) / f11);
        StringBuilder sbM8502s2 = AbstractC2834b.m8502s("generateRotationMatrix OUT : Width=", " Height=", " ResizeRatio=", i14, i15);
        sbM8502s2.append(f11);
        sbM8502s2.append(" Orientation=");
        sbM8502s2.append(i13);
        LTTLogger.m8354d(str, sbM8502s2.toString());
        if (i13 == 0) {
            fArr = new float[]{0.0f, 0.0f, f12, 0.0f, f12, f13, 0.0f, f13};
            float f14 = i14;
            float f15 = i15;
            fArr2 = new float[]{0.0f, 0.0f, f14, 0.0f, f14, f15, 0.0f, f15};
        } else if (i13 == 90) {
            fArr = new float[]{f12, 0.0f, f12, f13, 0.0f, f13, 0.0f, 0.0f};
            float f16 = i15;
            float f17 = i14;
            fArr2 = new float[]{0.0f, 0.0f, f16, 0.0f, f16, f17, 0.0f, f17};
        } else {
            if (i13 != 180) {
                if (i13 != 270) {
                    fArr4 = null;
                    fArr3 = null;
                } else {
                    fArr = new float[]{0.0f, f13, 0.0f, 0.0f, f12, 0.0f, f12, f13};
                    float f18 = i15;
                    float f19 = i14;
                    fArr2 = new float[]{0.0f, 0.0f, f18, 0.0f, f18, f19, 0.0f, f19};
                }
                Matrix matrix = new Matrix();
                matrix.setPolyToPoly(fArr4, 0, fArr3, 0, 4);
                return matrix;
            }
            fArr = new float[]{f12, f13, 0.0f, f13, 0.0f, 0.0f, f12, 0.0f};
            float f21 = i14;
            float f22 = i15;
            fArr2 = new float[]{0.0f, 0.0f, f21, 0.0f, f21, f22, 0.0f, f22};
        }
        fArr3 = fArr2;
        fArr4 = fArr;
        Matrix matrix2 = new Matrix();
        matrix2.setPolyToPoly(fArr4, 0, fArr3, 0, 4);
        return matrix2;
    }

    public static Point getCeneterPoint(Point[] pointArr) {
        int i11 = 0;
        int i12 = 0;
        for (Point point : pointArr) {
            i11 += point.x;
            i12 += point.y;
        }
        return new Point(i11 / 4, i12 / 4);
    }

    public static int getLongestLine(ArrayList<String> arrayList, Paint paint) {
        int textWidth;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            if (arrayList.get(i13).length() >= ((double) arrayList.get(i11).length()) * 0.8d && (textWidth = getTextWidth(arrayList.get(i13), paint)) > i12) {
                i11 = i13;
                i12 = textWidth;
            }
        }
        return i11;
    }

    public static int getMaxTextSize(ArrayList<String> arrayList, Paint paint) {
        Iterator<String> it = arrayList.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, getTextHeight(it.next(), paint));
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    public static Size getOptimalLineMaskSize(Point[] pointArr, String str, int i11) {
        int i12;
        float f11;
        float f12;
        int i13;
        int[] iArr = new int[4];
        int[] iArr2 = new int[4];
        int[] iArr3 = {0, 1, 2, 3, 0};
        int i14 = 0;
        while (i14 < 4) {
            int i15 = i14 + 1;
            iArr[i14] = Math.abs(pointArr[iArr3[i14]].x - pointArr[iArr3[i15]].x) + 1;
            iArr2[i14] = Math.abs(pointArr[iArr3[i14]].y - pointArr[iArr3[i15]].y) + 1;
            i14 = i15;
        }
        float[] fArr = new float[4];
        float f13 = 1.0E20f;
        int i16 = 0;
        for (int i17 = 0; i17 < 4; i17++) {
            int i18 = iArr[i17];
            int i19 = iArr2[i17];
            float fSqrt = (float) Math.sqrt((i19 * i19) + (i18 * i18));
            fArr[i17] = fSqrt;
            if (fSqrt < f13) {
                i16 = i17;
                f13 = fSqrt;
            }
        }
        if (str.length() > 2) {
            i12 = (int) (((fArr[(i16 + 1) % 4] + fArr[(i16 + 3) % 4]) * 1.0f) / 2.0f);
            f11 = fArr[i16];
            f12 = fArr[(i16 + 2) % 4];
        } else {
            if (i11 != 0 && i11 != 180) {
                if (i11 == 90 || i11 == 270) {
                    i12 = (int) (((fArr[1] + fArr[3]) * 1.0f) / 2.0f);
                    f11 = fArr[0];
                    f12 = fArr[2];
                } else {
                    i12 = -1;
                    i13 = -1;
                }
                if (i12 >= i13) {
                    int i21 = i12;
                    i12 = i13;
                    i13 = i21;
                }
                return new Size(i13, i12);
            }
            i12 = (int) (((fArr[0] + fArr[2]) * 1.0f) / 2.0f);
            f11 = fArr[1];
            f12 = fArr[3];
        }
        i13 = (int) (((f11 + f12) * 1.0f) / 2.0f);
        if (i12 >= i13) {
            int i22 = i12;
            i12 = i13;
            i13 = i22;
        }
        return new Size(i13, i12);
    }

    public static Paint getTextAlignedPaint(int i11) {
        Paint paint = new Paint();
        if (i11 == 0) {
            paint.setTextAlign(Paint.Align.LEFT);
        } else if (i11 == 1) {
            paint.setTextAlign(Paint.Align.CENTER);
        } else if (i11 != 2) {
            LTTLogger.m8355e(TAG, "Align mode is not correct");
        } else {
            paint.setTextAlign(Paint.Align.RIGHT);
        }
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setTypeface(Typeface.create(Typeface.DEFAULT, 500, false));
        return paint;
    }

    public static int getTextBottom(String str, Paint paint) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.bottom;
    }

    public static int getTextHeight(String str, Paint paint) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height();
    }

    public static int getTextWidth(String str, Paint paint) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }

    public static Point[] getTrsTextMaskPoly(int i11, int i12, int i13, int i14) {
        Point[] pointArr = new Point[4];
        for (int i15 = 0; i15 < 4; i15++) {
            pointArr[i15] = new Point();
        }
        if (i11 == 0) {
            Point point = pointArr[0];
            point.x = 0;
            point.y = i12;
            Point point2 = pointArr[1];
            int i16 = i13 - 1;
            point2.x = i16;
            point2.y = i12;
            Point point3 = pointArr[2];
            point3.x = i16;
            int i17 = (i12 + i14) - 1;
            point3.y = i17;
            Point point4 = pointArr[3];
            point4.x = 0;
            point4.y = i17;
            return pointArr;
        }
        if (i11 == 90) {
            Point point5 = pointArr[0];
            int i18 = i13 - 1;
            point5.x = i18;
            point5.y = i12;
            Point point6 = pointArr[1];
            point6.x = i18;
            int i19 = (i14 + i12) - 1;
            point6.y = i19;
            Point point7 = pointArr[2];
            point7.x = 0;
            point7.y = i19;
            Point point8 = pointArr[3];
            point8.x = 0;
            point8.y = i12;
            return pointArr;
        }
        if (i11 == 180) {
            Point point9 = pointArr[0];
            int i21 = i13 - 1;
            point9.x = i21;
            int i22 = (i14 + i12) - 1;
            point9.y = i22;
            Point point10 = pointArr[1];
            point10.x = 0;
            point10.y = i22;
            Point point11 = pointArr[2];
            point11.x = 0;
            point11.y = i12;
            Point point12 = pointArr[3];
            point12.x = i21;
            point12.y = i12;
            return pointArr;
        }
        if (i11 != 270) {
            LTTLogger.m8355e(TAG, "Device orientation is not correct");
            return pointArr;
        }
        Point point13 = pointArr[0];
        point13.x = 0;
        int i23 = (i14 + i12) - 1;
        point13.y = i23;
        Point point14 = pointArr[1];
        point14.x = 0;
        point14.y = i12;
        Point point15 = pointArr[2];
        int i24 = i13 - 1;
        point15.x = i24;
        point15.y = i12;
        Point point16 = pointArr[3];
        point16.x = i24;
        point16.y = i23;
        return pointArr;
    }

    private static Point[] reArrangePoly(Point[] pointArr, int i11) {
        int i12;
        if (i11 == 0) {
            return pointArr;
        }
        if (i11 == 90) {
            i12 = -1;
        } else if (i11 != 180) {
            i12 = i11 != 270 ? 0 : 1;
        } else {
            i12 = 2;
        }
        List listAsList = Arrays.asList(pointArr);
        Collections.rotate(listAsList, i12);
        return (Point[]) listAsList.toArray(new Point[listAsList.size()]);
    }

    public static Point[] rotatePoly(Point[] pointArr, String str, Matrix matrix, int i11) {
        float[] fArr = new float[pointArr.length * 2];
        float[] fArr2 = new float[pointArr.length * 2];
        for (int i12 = 0; i12 < pointArr.length; i12++) {
            int i13 = i12 * 2;
            Point point = pointArr[i12];
            fArr[i13] = point.x;
            fArr[i13 + 1] = point.y;
        }
        matrix.mapPoints(fArr2, fArr);
        int length = pointArr.length;
        Point[] pointArr2 = new Point[length];
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = i14 * 2;
            pointArr2[i14] = new Point((int) fArr2[i15], (int) fArr2[i15 + 1]);
        }
        return reArrangePoly(pointArr2, i11);
    }

    public static int getLongestLine(String[] strArr, Paint paint) {
        int textWidth;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < strArr.length; i13++) {
            if (strArr[i13].length() >= ((double) strArr[i11].length()) * 0.8d && (textWidth = getTextWidth(strArr[i13], paint)) > i12) {
                i11 = i13;
                i12 = textWidth;
            }
        }
        return i11;
    }
}
