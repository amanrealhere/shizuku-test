package com.samsung.android.imagetranslation.util;

import android.graphics.Point;
import android.graphics.PointF;
import com.samsung.android.imagetranslation.common.LTTLogger;
import com.samsung.android.imagetranslation.geometry.SmallestSurroundingRectangle;
import com.samsung.android.sdk.ocr.OCRResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class OCRResultUtils {
    private static final boolean DEBUGLOG_ENABLE = false;
    private static final String TAG = "OCRResultUtils";
    protected static final int THRESHOLD_HEIGHT = 200;
    protected static final int THRESHOLD_HEIGHT_SMALL = 170;
    protected static final int THRESHOLD_WIDTH = 30;
    protected static final int THRESHOLD_WIDTH_MAX = 5;

    public static Point[] calculateRotatedOrderedRect(ArrayList<OCRResult.LineData> arrayList) {
        if (arrayList.size() == 1) {
            return arrayList.get(0).getRect();
        }
        Point[] pointArrCalculateRotatedRect = calculateRotatedRect(arrayList);
        if (isDebugLTTLoggerEnable()) {
            LTTLogger.m8355e(TAG, "calculateRotatedOrderedRect : E " + arrayList.size());
            int length = pointArrCalculateRotatedRect.length;
            for (int i11 = 0; i11 < length; i11++) {
                LTTLogger.m8355e(TAG, "calculateRotatedOrderedRect result : " + pointArrCalculateRotatedRect[i11]);
            }
        }
        double[] dArr = new double[4];
        for (OCRResult.LineData lineData : arrayList) {
            for (int i12 = 0; i12 < 4; i12++) {
                dArr[i12] = getDistance(pointArrCalculateRotatedRect[i12], lineData.getRect()[0]) + dArr[i12];
            }
        }
        if (isDebugLTTLoggerEnable()) {
            for (int i13 = 0; i13 < 4; i13++) {
                LTTLogger.m8355e(TAG, "calculateRotatedOrderedRect distance : " + dArr[i13]);
            }
        }
        double d11 = dArr[0];
        int i14 = 0;
        for (int i15 = 1; i15 < 4; i15++) {
            double d12 = dArr[i15];
            if (d12 < d11) {
                i14 = i15;
                d11 = d12;
            }
        }
        Point[] pointArr = new Point[4];
        for (int i16 = 0; i16 < 4; i16++) {
            pointArr[i16] = pointArrCalculateRotatedRect[(i16 + i14) % 4];
        }
        if (isDebugLTTLoggerEnable()) {
            for (int i17 = 0; i17 < 4; i17++) {
                LTTLogger.m8354d(TAG, "calculateRotatedOrderedRect finalResultPoints : " + pointArr[i17]);
            }
        }
        return pointArr;
    }

    public static Point[] calculateRotatedRect(ArrayList<OCRResult.LineData> arrayList) {
        if (arrayList.size() == 1) {
            return arrayList.get(0).getRect();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<OCRResult.LineData> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.addAll(Arrays.asList((PointF[]) Arrays.stream(it.next().getRect()).map(new C2761a(3)).toArray(new C2775o())));
        }
        return SmallestSurroundingRectangle.computePolys(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0317 A[LOOP:2: B:19:0x00b0->B:63:0x0317, LOOP_END] */
    public static void convertOCRResult(OCRResult oCRResult) {
        ArrayList<OCRResult.BlockData> arrayList;
        Iterator<OCRResult.BlockData> it;
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        LTTLogger.m8357i(TAG, "convertOCRResult E");
        ArrayList<OCRResult.BlockData> blockDataList = oCRResult.getBlockDataList();
        if (blockDataList == null || blockDataList.isEmpty()) {
            return;
        }
        int size = blockDataList.size();
        ArrayList<OCRResult.BlockData> arrayList2 = new ArrayList<>();
        Iterator<OCRResult.BlockData> it2 = blockDataList.iterator();
        while (it2.hasNext()) {
            OCRResult.BlockData next = it2.next();
            String str2 = "]: ";
            if (isDebugLTTLoggerEnable()) {
                LTTLogger.m8355e(TAG, "block a[" + next.getAngle() + "]w[" + getWidthDistance(next.getRect()) + "]h[" + getHeightDistance(next.getRect()) + "]: " + next.getText());
                for (Point point : next.getRect()) {
                    LTTLogger.m8355e(TAG, "o blockPoint : " + point);
                }
            }
            int widthDistance = getWidthDistance(next.getRect());
            int i15 = (widthDistance * 30) / 100;
            int i16 = (widthDistance * 5) / 100;
            ArrayList<OCRResult.LineData> lineDataList = next.getLineDataList();
            if (lineDataList == null) {
                return;
            }
            int size2 = lineDataList.size();
            int i17 = 0;
            while (true) {
                ArrayList<OCRResult.LineData> arrayList3 = new ArrayList<>();
                arrayList = blockDataList;
                arrayList3.add(lineDataList.get(i17));
                it = it2;
                String str3 = "] : ";
                int i18 = widthDistance;
                if (isDebugLTTLoggerEnable()) {
                    LTTLogger.m8355e(TAG, "block.lines a[" + lineDataList.get(i17).getAngle() + "]w[" + getWidthDistance(lineDataList.get(i17).getRect()) + "]h[" + getHeightDistance(lineDataList.get(i17).getRect()) + "] : " + lineDataList.get(i17).getText());
                    Point[] rect = lineDataList.get(i17).getRect();
                    int i19 = 0;
                    for (int length = rect.length; i19 < length; length = length) {
                        int i21 = i19;
                        LTTLogger.m8355e(TAG, "linePoint : " + rect[i21]);
                        i19 = i21 + 1;
                    }
                }
                int i22 = i17 + 1;
                int i23 = i22;
                while (true) {
                    if (i22 >= size2) {
                        i11 = i23;
                        i12 = size2;
                        break;
                    }
                    int widthDistance2 = getWidthDistance(lineDataList.get(i22).getRect());
                    int i24 = i22 - 1;
                    int widthDistance3 = getWidthDistance(lineDataList.get(i24).getRect());
                    i11 = i23;
                    int heightDistance = getHeightDistance(lineDataList.get(i22).getRect());
                    int heightDistance2 = getHeightDistance(lineDataList.get(i24).getRect());
                    i12 = size2;
                    int iMax = Math.max(heightDistance, heightDistance2);
                    int iMin = Math.min(heightDistance, heightDistance2);
                    int i25 = i18 - widthDistance3;
                    if ((i25 > i16 && i18 - widthDistance2 > i15) || i25 > i15 || (i14 = (iMax * 100) / iMin) > 200 || (iMax < 100 && i14 > 170)) {
                        break;
                    }
                    arrayList3.add(lineDataList.get(i22));
                    int i26 = i11 + 1;
                    if (isDebugLTTLoggerEnable()) {
                        LTTLogger.m8355e(TAG, "block.lines a[" + lineDataList.get(i22).getAngle() + "] w[" + getWidthDistance(lineDataList.get(i22).getRect()) + "]h[" + getHeightDistance(lineDataList.get(i22).getRect()) + str3 + lineDataList.get(i22).getText());
                        Point[] rect2 = lineDataList.get(i22).getRect();
                        int length2 = rect2.length;
                        int i27 = 0;
                        while (i27 < length2) {
                            int i28 = i27;
                            LTTLogger.m8355e(TAG, "linePoint : " + rect2[i28]);
                            i27 = i28 + 1;
                            str3 = str3;
                        }
                    }
                    i22++;
                    i23 = i26;
                    size2 = i12;
                    str3 = str3;
                }
                if (next.getLineDataList().size() == arrayList3.size()) {
                    arrayList2.add(next);
                } else {
                    OCRResult.BlockData blockData = new OCRResult.BlockData();
                    blockData.setRect(calculateRotatedOrderedRect(arrayList3));
                    blockData.setAngle(next.getAngle());
                    blockData.setLineDataList(arrayList3);
                    arrayList2.add(blockData);
                    if (isDebugLTTLoggerEnable()) {
                        StringBuilder sb2 = new StringBuilder("newBlock a[");
                        sb2.append(blockData.getAngle());
                        sb2.append(" / ");
                        sb2.append(getOrientationWithPoly(blockData.getRect()));
                        sb2.append("]w[");
                        sb2.append(getWidthDistance(blockData.getRect()));
                        sb2.append("]h[");
                        sb2.append(getHeightDistance(blockData.getRect()));
                        str = str2;
                        sb2.append(str);
                        sb2.append(blockData.getText());
                        LTTLogger.m8355e(TAG, sb2.toString());
                        for (Point point2 : blockData.getRect()) {
                            LTTLogger.m8355e(TAG, "newBlock : " + point2);
                        }
                    }
                    i13 = i12;
                    i17 = i11;
                    if (i17 >= i13) {
                        break;
                    }
                    size2 = i13;
                    str2 = str;
                    size = size;
                    blockDataList = arrayList;
                    it2 = it;
                    widthDistance = i18;
                }
                str = str2;
                i13 = i12;
                i17 = i11;
                if (i17 >= i13) {
                    break;
                }
                size2 = i13;
                str2 = str;
                size = size;
                blockDataList = arrayList;
                it2 = it;
                widthDistance = i18;
            }
            size = size;
            blockDataList = arrayList;
            it2 = it;
        }
        blockDataList.clear();
        oCRResult.setBlockDataList(arrayList2);
        LTTLogger.m8357i(TAG, "convertOCRResult : X [" + size + "=>" + oCRResult.getBlockDataList().size() + "]");
    }

    public static double getDistance(Point point, Point point2) {
        return Math.sqrt(Math.pow(point2.y - point.y, 2.0d) + Math.pow(point2.x - point.x, 2.0d));
    }

    public static int getHeightDistance(Point[] pointArr) {
        if (pointArr.length == 0) {
            return 0;
        }
        return (int) Math.max(getDistance(pointArr[0], pointArr[3]), getDistance(pointArr[1], pointArr[2]));
    }

    private static double getOrientationWithPoly(Point[] pointArr) {
        if (pointArr.length != 4) {
            return 0.0d;
        }
        Point point = pointArr[0];
        Point point2 = pointArr[1];
        Point point3 = new Point();
        int i11 = point2.x - point.x;
        point3.x = i11;
        point3.y = point2.y - point.y;
        double degrees = Math.toDegrees(Math.acos(((double) point3.x) / Math.sqrt(Math.pow(point3.y, 2.0d) + Math.pow(i11, 2.0d))));
        if (point3.y < 0) {
            degrees = 360.0d - degrees;
        }
        return 360.0d - degrees;
    }

    public static int getWidthDistance(Point[] pointArr) {
        if (pointArr.length == 0) {
            return 0;
        }
        return (int) Math.max(getDistance(pointArr[0], pointArr[1]), getDistance(pointArr[2], pointArr[3]));
    }

    public static boolean isDebugLTTLoggerEnable() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PointF lambda$calculateRotatedRect$0(Point point) {
        return new PointF(point.x, point.y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PointF[] lambda$calculateRotatedRect$1(int i11) {
        return new PointF[i11];
    }
}
