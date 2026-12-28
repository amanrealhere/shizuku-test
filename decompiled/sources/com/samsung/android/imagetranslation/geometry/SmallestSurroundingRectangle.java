package com.samsung.android.imagetranslation.geometry;

import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import com.samsung.android.imagetranslation.common.LTTLogger;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SmallestSurroundingRectangle {
    private static final String TAG = "SSR";

    private static RectF computeAlignedBounds(List<PointF> list, int i11) {
        return computeBounds(transform(list, createTransform(-computeEdgeAngleRad(list, i11), list.get(i11))));
    }

    private static int computeAlignmentPointIndex(List<PointF> list) {
        double d11 = Double.MAX_VALUE;
        int i11 = -1;
        for (int i12 = 0; i12 < list.size(); i12++) {
            RectF rectFComputeAlignedBounds = computeAlignedBounds(list, i12);
            double dHeight = rectFComputeAlignedBounds.height() * rectFComputeAlignedBounds.width();
            if (dHeight < d11) {
                i11 = i12;
                d11 = dHeight;
            }
        }
        return i11;
    }

    private static RectF computeBounds(List<PointF> list) {
        float fMin = Float.MAX_VALUE;
        float fMax = -3.4028235E38f;
        float fMax2 = -3.4028235E38f;
        float fMin2 = Float.MAX_VALUE;
        for (PointF pointF : list) {
            float f11 = pointF.x;
            float f12 = pointF.y;
            fMin = Math.min(fMin, f11);
            fMin2 = Math.min(fMin2, f12);
            fMax = Math.max(fMax, f11);
            fMax2 = Math.max(fMax2, f12);
        }
        return new RectF(fMin, fMin2, fMax - fMin, fMax2 - fMin2);
    }

    public static List<PointF> computeConvexHullPoints(List<PointF> list) {
        ArrayList arrayList = new ArrayList();
        for (PointF pointF : list) {
            arrayList.add(new Point((int) pointF.x, (int) pointF.y));
        }
        ArrayList<Point> arrayListExecute = FastConvexHull.execute(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Point point : arrayListExecute) {
            arrayList2.add(new PointF(point.x, point.y));
        }
        return arrayList2;
    }

    public static List<PointF> computeCorners(List<PointF> list) {
        List<PointF> listComputeConvexHullPoints = computeConvexHullPoints(list);
        int iComputeAlignmentPointIndex = computeAlignmentPointIndex(listComputeConvexHullPoints);
        RectF rectFComputeAlignedBounds = computeAlignedBounds(listComputeConvexHullPoints, iComputeAlignmentPointIndex);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PointF(rectFComputeAlignedBounds.left, rectFComputeAlignedBounds.bottom));
        arrayList.add(new PointF(rectFComputeAlignedBounds.right, rectFComputeAlignedBounds.bottom));
        arrayList.add(new PointF(rectFComputeAlignedBounds.right, rectFComputeAlignedBounds.top));
        arrayList.add(new PointF(rectFComputeAlignedBounds.left, rectFComputeAlignedBounds.top));
        double dComputeEdgeAngleRad = computeEdgeAngleRad(listComputeConvexHullPoints, iComputeAlignmentPointIndex);
        PointF pointF = listComputeConvexHullPoints.get(iComputeAlignmentPointIndex);
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.concatenate(AffineTransform.getTranslateInstance(pointF.x, pointF.y));
        affineTransform.concatenate(AffineTransform.getRotateInstance(dComputeEdgeAngleRad));
        List<PointF> listTransform = transform(arrayList, affineTransform);
        Collections.sort(listTransform, new Comparator<PointF>() { // from class: com.samsung.android.imagetranslation.geometry.SmallestSurroundingRectangle.1
            @Override // java.util.Comparator
            public int compare(PointF pointF2, PointF pointF3) {
                float f11 = pointF2.y;
                float f12 = pointF3.y;
                if (f11 < f12) {
                    return -1;
                }
                return (f11 != f12 || pointF2.x >= pointF3.x) ? 1 : -1;
            }
        });
        return listTransform;
    }

    private static double computeEdgeAngleRad(List<PointF> list, int i11) {
        int size = (i11 + 1) % list.size();
        PointF pointF = list.get(i11);
        PointF pointF2 = list.get(size);
        return Math.atan2(pointF2.y - pointF.y, pointF2.x - pointF.x);
    }

    public static Point[] computeMinAreaRect(List<Point> list) {
        Point[] pointArr = new Point[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            pointArr[i11] = new Point(list.get(i11).x, list.get(i11).y);
        }
        LTTLogger.m8354d(TAG, "points : " + list);
        return computeCorners(pointArr, pointArr);
    }

    public static Point[] computePolys(List<PointF> list) {
        List<PointF> listComputeConvexHullPoints = computeConvexHullPoints(list);
        int iComputeAlignmentPointIndex = computeAlignmentPointIndex(listComputeConvexHullPoints);
        RectF rectFComputeAlignedBounds = computeAlignedBounds(listComputeConvexHullPoints, iComputeAlignmentPointIndex);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PointF(rectFComputeAlignedBounds.left, rectFComputeAlignedBounds.bottom));
        arrayList.add(new PointF(rectFComputeAlignedBounds.right, rectFComputeAlignedBounds.bottom));
        arrayList.add(new PointF(rectFComputeAlignedBounds.right, rectFComputeAlignedBounds.top));
        arrayList.add(new PointF(rectFComputeAlignedBounds.left, rectFComputeAlignedBounds.top));
        PointF pointF = listComputeConvexHullPoints.get(iComputeAlignmentPointIndex);
        double dComputeEdgeAngleRad = computeEdgeAngleRad(listComputeConvexHullPoints, iComputeAlignmentPointIndex);
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.concatenate(AffineTransform.getTranslateInstance(pointF.x, pointF.y));
        affineTransform.concatenate(AffineTransform.getRotateInstance(dComputeEdgeAngleRad));
        return sortPoint(transform(arrayList, affineTransform));
    }

    public static Path createPath(List<PointF> list) {
        Path path = new Path();
        for (int i11 = 0; i11 < list.size(); i11++) {
            PointF pointF = list.get(i11);
            float f11 = pointF.x;
            float f12 = pointF.y;
            if (i11 == 0) {
                path.moveTo(f11, f12);
            } else {
                path.lineTo(f11, f12);
            }
        }
        path.close();
        return path;
    }

    private static AffineTransform createTransform(double d11, PointF pointF) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.concatenate(AffineTransform.getRotateInstance(d11));
        affineTransform.concatenate(AffineTransform.getTranslateInstance(-pointF.x, -pointF.y));
        return affineTransform;
    }

    private static float crossProduct(PointF pointF, PointF pointF2, PointF pointF3) {
        float f11 = pointF2.x;
        float f12 = pointF.x;
        float f13 = pointF3.y;
        float f14 = pointF.y;
        return ((f13 - f14) * (f11 - f12)) - ((pointF3.x - f12) * (pointF2.y - f14));
    }

    private static int getLeftUpPoint(List<PointF> list) {
        double d11 = -1.0d;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < 4) {
            int i14 = i11 + 1;
            for (int i15 = i14; i15 < 4; i15++) {
                double length = getLength(list.get(i11), list.get(i15));
                if (length > d11) {
                    i12 = i11;
                    i13 = i15;
                    d11 = length;
                }
            }
            i11 = i14;
        }
        if (getSlope(list.get(i12), list.get(i13)) > 0.0f) {
            return list.get(i12).x < list.get(i13).x ? i12 : i13;
        }
        int i16 = -1;
        int i17 = -1;
        for (int i18 = 0; i18 < 4; i18++) {
            if (i18 != i12 && i18 != i13 && i16 == -1) {
                i16 = i18;
            }
            if (i18 != i12 && i18 != i13 && i16 != -1) {
                i17 = i18;
            }
        }
        return (list.get(i12).x >= list.get(i13).x ? !isLeft(list.get(i13), list.get(i12), list.get(i16)) : !isLeft(list.get(i12), list.get(i13), list.get(i16))) ? i17 : i16;
    }

    private static double getLength(PointF pointF, PointF pointF2) {
        float f11 = pointF.x;
        float f12 = pointF2.x;
        float f13 = (f11 - f12) * (f11 - f12);
        float f14 = pointF.y;
        float f15 = pointF2.y;
        return Math.sqrt(AbstractC2834b.m8484a(f14, f15, f14 - f15, f13));
    }

    private static float getSlope(PointF pointF, PointF pointF2) {
        float f11 = pointF2.x;
        float f12 = pointF.x;
        return (pointF2.y - pointF.y) / (f11 == f12 ? 1.0E-4f : f11 - f12);
    }

    private static boolean isLeft(PointF pointF, PointF pointF2, PointF pointF3) {
        return crossProduct(pointF, pointF2, pointF3) < 0.0f;
    }

    public static Point[] sortPoint(List<PointF> list) {
        int leftUpPoint = getLeftUpPoint(list);
        PointF[] pointFArr = {new PointF(), new PointF(), new PointF()};
        int i11 = 3;
        int[] iArr = new int[3];
        int i12 = 0;
        for (int i13 = 0; i13 < 4; i13++) {
            if (i13 != leftUpPoint) {
                pointFArr[i12].x = list.get(i13).x - list.get(leftUpPoint).x;
                pointFArr[i12].y = list.get(i13).y - list.get(leftUpPoint).y;
                iArr[i12] = i13;
                i12++;
            }
        }
        int i14 = 0;
        int i15 = -1;
        int i16 = -1;
        int i17 = -1;
        while (i14 < i11) {
            int i18 = 0;
            int i19 = 0;
            while (i18 < i11) {
                if (i14 != i18) {
                    i19 += crossProduct(pointFArr[i14], pointFArr[i18]) > 0.0f ? 1 : -1;
                }
                i18++;
                i11 = i11;
            }
            int i21 = i11;
            if (i19 == 2) {
                i15 = iArr[i14];
            } else if (i19 == 0) {
                i17 = iArr[i14];
            } else {
                i16 = iArr[i14];
            }
            i14++;
            i11 = i21;
        }
        int i22 = i11;
        if (i15 == -1 || i16 == -1 || i17 == -1) {
            return sortPointSJ(list);
        }
        if (i15 == leftUpPoint || i16 == leftUpPoint || i17 == leftUpPoint) {
            return sortPointSJ(list);
        }
        Point[] pointArr = {new Point(), new Point(), new Point(), new Point()};
        pointArr[0].x = (int) list.get(leftUpPoint).x;
        pointArr[0].y = (int) list.get(leftUpPoint).y;
        pointArr[1].x = (int) list.get(i15).x;
        pointArr[1].y = (int) list.get(i15).y;
        pointArr[2].x = (int) list.get(i17).x;
        pointArr[2].y = (int) list.get(i17).y;
        pointArr[i22].x = (int) list.get(i16).x;
        pointArr[i22].y = (int) list.get(i16).y;
        return pointArr;
    }

    private static Point[] sortPointSJ(List<PointF> list) {
        Collections.sort(list, new Comparator<PointF>() { // from class: com.samsung.android.imagetranslation.geometry.SmallestSurroundingRectangle.2
            @Override // java.util.Comparator
            public int compare(PointF pointF, PointF pointF2) {
                return pointF.x < pointF2.x ? -1 : 1;
            }
        });
        Point[] pointArr = {new Point(), new Point(), new Point(), new Point()};
        if (list.get(0).y < list.get(1).y) {
            pointArr[0].x = (int) list.get(0).x;
            pointArr[3].x = (int) list.get(1).x;
            pointArr[0].y = (int) list.get(0).y;
            pointArr[3].y = (int) list.get(1).y;
        } else {
            pointArr[0].x = (int) list.get(1).x;
            pointArr[3].x = (int) list.get(0).x;
            pointArr[0].y = (int) list.get(1).y;
            pointArr[3].y = (int) list.get(0).y;
        }
        if (list.get(2).y < list.get(3).y) {
            pointArr[1].x = (int) list.get(2).x;
            pointArr[1].y = (int) list.get(2).y;
            pointArr[2].x = (int) list.get(3).x;
            pointArr[2].y = (int) list.get(3).y;
            return pointArr;
        }
        pointArr[1].x = (int) list.get(3).x;
        pointArr[1].y = (int) list.get(3).y;
        pointArr[2].x = (int) list.get(2).x;
        pointArr[2].y = (int) list.get(2).y;
        return pointArr;
    }

    private static List<PointF> transform(List<PointF> list, AffineTransform affineTransform) {
        ArrayList arrayList = new ArrayList();
        Iterator<PointF> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(affineTransform.transform(it.next(), null));
        }
        return arrayList;
    }

    private static float crossProduct(PointF pointF, PointF pointF2) {
        return (pointF.x * pointF2.y) - (pointF.y * pointF2.x);
    }

    public static Point[] computeCorners(Point[] pointArr, Point[] pointArr2) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 4; i11++) {
            Point point = pointArr[i11];
            arrayList.add(new PointF(point.x, point.y));
            Point point2 = pointArr2[i11];
            arrayList.add(new PointF(point2.x, point2.y));
        }
        return sortPoint(computeCorners(arrayList));
    }
}
