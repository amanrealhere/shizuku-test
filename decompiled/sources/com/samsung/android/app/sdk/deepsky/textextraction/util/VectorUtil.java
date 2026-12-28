package com.samsung.android.app.sdk.deepsky.textextraction.util;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010\nJ!\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010\nJ#\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0002¢\u0006\u0002\u0010\nJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J\u0018\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J \u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J!\u0010!\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010\nJ#\u0010\"\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0002¢\u0006\u0002\u0010\nJ)\u0010#\u001a\u0004\u0018\u00010\u00072\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010&J'\u0010'\u001a\u00020\u000f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010(J!\u0010)\u001a\u00020*2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010+\u001a\u00020\u0005¢\u0006\u0002\u0010,J\u001a\u0010-\u001a\u00020.2\u0012\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t00J\u0016\u00101\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00102\u001a\u00020.J\u0016\u00103\u001a\u00020.2\u0006\u00104\u001a\u00020.2\u0006\u00105\u001a\u00020\u000fJ\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¨\u00066"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/VectorUtil;", "", "<init>", "()V", "calcVerticalDistanceFromPointToPoly", "", "point", "Landroid/graphics/Point;", "poly", "", "(Landroid/graphics/Point;[Landroid/graphics/Point;)F", "calcHorizontalDistanceFromPointToPoly", "calcDistanceFromPointToLine", "line", "calcDistanceFromPointToPoint", "", "point1", "point2", "dotOperation", "u", "Landroid/graphics/PointF;", "v", "calcMinAreaPoly", "from", "to", "([Landroid/graphics/Point;[Landroid/graphics/Point;)[Landroid/graphics/Point;", "getRotationDegree", "calcUnitVector", "calcVector", "calcLocation", "o", "mag", "calcVectorMag", "calcDistanceFromPointToPoly", "calcDistanceFromPointToLineSegment", "calcIntersectionOfLines", "line0", "line1", "([Landroid/graphics/Point;[Landroid/graphics/Point;)Landroid/graphics/Point;", "calcAngleBetweenLines", "([Landroid/graphics/Point;[Landroid/graphics/Point;)I", "isTilted", "", "threshold", "([Landroid/graphics/Point;F)Z", "calcBoundingRect", "Landroid/graphics/Rect;", "polyList", "", "calcBoundedPoint", "boundingRect", "calcRectWithMargin", ImageConst.KEY_RECT, "margin", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class VectorUtil {
    public static final VectorUtil INSTANCE = new VectorUtil();

    private VectorUtil() {
    }

    private final float calcDistanceFromPointToLine(Point point, Point[] line) {
        Point point2 = line[0];
        Point point3 = line[1];
        int i11 = point2.y;
        int i12 = point3.y;
        float f11 = i11 - i12;
        int i13 = point3.x;
        int i14 = point2.x;
        float f12 = i13 - i14;
        return Math.abs(((point.y * f12) + (point.x * f11)) + ((i14 * i12) - (i13 * i11))) / ((float) Math.sqrt((f12 * f12) + (f11 * f11)));
    }

    private final float calcDistanceFromPointToLineSegment(Point point, Point[] line) {
        Point point2 = line[0];
        Point point3 = line[1];
        Point pointCalcVector = calcVector(point2, point3);
        Point pointCalcVector2 = calcVector(point2, point);
        Point pointCalcVector3 = calcVector(point3, point);
        double d11 = 2;
        float fDotOperation = dotOperation(pointCalcVector, pointCalcVector2) / ((float) Math.pow(calcVectorMag(pointCalcVector), d11));
        if (fDotOperation < 0.0f) {
            return calcVectorMag(pointCalcVector2);
        }
        return fDotOperation > 1.0f ? calcVectorMag(pointCalcVector3) : (float) Math.sqrt(((float) Math.pow(calcVectorMag(pointCalcVector2), d11)) - ((float) Math.pow(fDotOperation * calcVectorMag(pointCalcVector), d11)));
    }

    private final Point calcLocation(Point o6, PointF u11, float mag) {
        return new Point(o6.x + ((int) ((u11.x * mag) + 0.5f)), o6.y + ((int) ((mag * u11.y) + 0.5f)));
    }

    private final PointF calcUnitVector(Point v5) {
        float fCalcVectorMag = calcVectorMag(v5);
        return new PointF(v5.x / fCalcVectorMag, v5.y / fCalcVectorMag);
    }

    private final Point calcVector(Point from, Point to) {
        return new Point(to.x - from.x, to.y - from.y);
    }

    private final float calcVectorMag(Point v5) {
        int i11 = v5.x;
        int i12 = v5.y;
        return (float) Math.sqrt((i12 * i12) + (i11 * i11));
    }

    private final float dotOperation(PointF u11, Point v5) {
        return (u11.y * v5.y) + (u11.x * v5.x);
    }

    public final int calcAngleBetweenLines(Point[] line0, Point[] line1) {
        AbstractC6405j.m14278f(line0, "line0");
        AbstractC6405j.m14278f(line1, "line1");
        Point pointCalcVector = calcVector(line0[0], line0[1]);
        Point pointCalcVector2 = calcVector(line1[0], line1[1]);
        return (int) Math.toDegrees(Math.acos(dotOperation(pointCalcVector, pointCalcVector2) / (calcVectorMag(pointCalcVector) * calcVectorMag(pointCalcVector2))));
    }

    public final Point calcBoundedPoint(Point point, Rect boundingRect) {
        AbstractC6405j.m14278f(point, "point");
        AbstractC6405j.m14278f(boundingRect, "boundingRect");
        return new Point(Math.min(boundingRect.right, Math.max(boundingRect.left, point.x)), Math.min(boundingRect.bottom, Math.max(boundingRect.top, point.y)));
    }

    public final Rect calcBoundingRect(List<Point[]> polyList) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer numValueOf5;
        Integer numValueOf6;
        Integer numValueOf7;
        Integer numValueOf8;
        Integer numValueOf9;
        Integer numValueOf10;
        Integer numValueOf11;
        AbstractC6405j.m14278f(polyList, "polyList");
        Iterator<T> it = polyList.iterator();
        Integer num = null;
        if (it.hasNext()) {
            Point[] pointArr = (Point[]) it.next();
            if (pointArr.length != 0) {
                numValueOf = Integer.valueOf(pointArr[0].x);
                int length = pointArr.length - 1;
                if (1 <= length) {
                    int i11 = 1;
                    while (true) {
                        Integer numValueOf12 = Integer.valueOf(pointArr[i11].x);
                        if (numValueOf.compareTo(numValueOf12) > 0) {
                            numValueOf = numValueOf12;
                        }
                        if (i11 == length) {
                            break;
                        }
                        i11++;
                    }
                }
            } else {
                numValueOf = null;
            }
            numValueOf2 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0);
            while (it.hasNext()) {
                Point[] pointArr2 = (Point[]) it.next();
                if (pointArr2.length != 0) {
                    numValueOf3 = Integer.valueOf(pointArr2[0].x);
                    int length2 = pointArr2.length - 1;
                    if (1 <= length2) {
                        int i12 = 1;
                        while (true) {
                            Integer numValueOf13 = Integer.valueOf(pointArr2[i12].x);
                            if (numValueOf3.compareTo(numValueOf13) > 0) {
                                numValueOf3 = numValueOf13;
                            }
                            if (i12 == length2) {
                                break;
                            }
                            i12++;
                        }
                    }
                } else {
                    numValueOf3 = null;
                }
                Integer numValueOf14 = Integer.valueOf(numValueOf3 != null ? numValueOf3.intValue() : 0);
                if (numValueOf2.compareTo(numValueOf14) > 0) {
                    numValueOf2 = numValueOf14;
                }
            }
        } else {
            numValueOf2 = null;
        }
        int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : 0;
        Iterator<T> it2 = polyList.iterator();
        if (it2.hasNext()) {
            Point[] pointArr3 = (Point[]) it2.next();
            if (pointArr3.length != 0) {
                numValueOf4 = Integer.valueOf(pointArr3[0].y);
                int length3 = pointArr3.length - 1;
                if (1 <= length3) {
                    int i13 = 1;
                    while (true) {
                        Integer numValueOf15 = Integer.valueOf(pointArr3[i13].y);
                        if (numValueOf4.compareTo(numValueOf15) > 0) {
                            numValueOf4 = numValueOf15;
                        }
                        if (i13 == length3) {
                            break;
                        }
                        i13++;
                    }
                }
            } else {
                numValueOf4 = null;
            }
            numValueOf5 = Integer.valueOf(numValueOf4 != null ? numValueOf4.intValue() : 0);
            while (it2.hasNext()) {
                Point[] pointArr4 = (Point[]) it2.next();
                if (pointArr4.length != 0) {
                    numValueOf6 = Integer.valueOf(pointArr4[0].y);
                    int length4 = pointArr4.length - 1;
                    if (1 <= length4) {
                        int i14 = 1;
                        while (true) {
                            Integer numValueOf16 = Integer.valueOf(pointArr4[i14].y);
                            if (numValueOf6.compareTo(numValueOf16) > 0) {
                                numValueOf6 = numValueOf16;
                            }
                            if (i14 == length4) {
                                break;
                            }
                            i14++;
                        }
                    }
                } else {
                    numValueOf6 = null;
                }
                Integer numValueOf17 = Integer.valueOf(numValueOf6 != null ? numValueOf6.intValue() : 0);
                if (numValueOf5.compareTo(numValueOf17) > 0) {
                    numValueOf5 = numValueOf17;
                }
            }
        } else {
            numValueOf5 = null;
        }
        int iIntValue2 = numValueOf5 != null ? numValueOf5.intValue() : 0;
        Iterator<T> it3 = polyList.iterator();
        if (it3.hasNext()) {
            Point[] pointArr5 = (Point[]) it3.next();
            if (pointArr5.length != 0) {
                numValueOf7 = Integer.valueOf(pointArr5[0].x);
                int length5 = pointArr5.length - 1;
                if (1 <= length5) {
                    int i15 = 1;
                    while (true) {
                        Integer numValueOf18 = Integer.valueOf(pointArr5[i15].x);
                        if (numValueOf7.compareTo(numValueOf18) < 0) {
                            numValueOf7 = numValueOf18;
                        }
                        if (i15 == length5) {
                            break;
                        }
                        i15++;
                    }
                }
            } else {
                numValueOf7 = null;
            }
            numValueOf8 = Integer.valueOf(numValueOf7 != null ? numValueOf7.intValue() : 0);
            while (it3.hasNext()) {
                Point[] pointArr6 = (Point[]) it3.next();
                if (pointArr6.length != 0) {
                    numValueOf9 = Integer.valueOf(pointArr6[0].x);
                    int length6 = pointArr6.length - 1;
                    if (1 <= length6) {
                        int i16 = 1;
                        while (true) {
                            Integer numValueOf19 = Integer.valueOf(pointArr6[i16].x);
                            if (numValueOf9.compareTo(numValueOf19) < 0) {
                                numValueOf9 = numValueOf19;
                            }
                            if (i16 == length6) {
                                break;
                            }
                            i16++;
                        }
                    }
                } else {
                    numValueOf9 = null;
                }
                Integer numValueOf20 = Integer.valueOf(numValueOf9 != null ? numValueOf9.intValue() : 0);
                if (numValueOf8.compareTo(numValueOf20) < 0) {
                    numValueOf8 = numValueOf20;
                }
            }
        } else {
            numValueOf8 = null;
        }
        int iIntValue3 = numValueOf8 != null ? numValueOf8.intValue() : 0;
        Iterator<T> it4 = polyList.iterator();
        if (it4.hasNext()) {
            Point[] pointArr7 = (Point[]) it4.next();
            if (pointArr7.length != 0) {
                numValueOf10 = Integer.valueOf(pointArr7[0].y);
                int length7 = pointArr7.length - 1;
                if (1 <= length7) {
                    int i17 = 1;
                    while (true) {
                        Integer numValueOf21 = Integer.valueOf(pointArr7[i17].y);
                        if (numValueOf10.compareTo(numValueOf21) < 0) {
                            numValueOf10 = numValueOf21;
                        }
                        if (i17 == length7) {
                            break;
                        }
                        i17++;
                    }
                }
            } else {
                numValueOf10 = null;
            }
            Integer numValueOf22 = Integer.valueOf(numValueOf10 != null ? numValueOf10.intValue() : 0);
            while (it4.hasNext()) {
                Point[] pointArr8 = (Point[]) it4.next();
                if (pointArr8.length != 0) {
                    numValueOf11 = Integer.valueOf(pointArr8[0].y);
                    int length8 = pointArr8.length - 1;
                    if (1 <= length8) {
                        int i18 = 1;
                        while (true) {
                            Integer numValueOf23 = Integer.valueOf(pointArr8[i18].y);
                            if (numValueOf11.compareTo(numValueOf23) < 0) {
                                numValueOf11 = numValueOf23;
                            }
                            if (i18 == length8) {
                                break;
                            }
                            i18++;
                        }
                    }
                } else {
                    numValueOf11 = null;
                }
                Integer numValueOf24 = Integer.valueOf(numValueOf11 != null ? numValueOf11.intValue() : 0);
                if (numValueOf22.compareTo(numValueOf24) < 0) {
                    numValueOf22 = numValueOf24;
                }
            }
            num = numValueOf22;
        }
        return new Rect(iIntValue, iIntValue2, iIntValue3, num != null ? num.intValue() : 0);
    }

    public final int calcDistanceFromPointToPoint(Point point1, Point point2) {
        AbstractC6405j.m14278f(point1, "point1");
        AbstractC6405j.m14278f(point2, "point2");
        return (int) calcVectorMag(new Point(point1.x - point2.x, point1.y - point2.y));
    }

    public final float calcDistanceFromPointToPoly(Point point, Point[] poly) {
        AbstractC6405j.m14278f(point, "point");
        AbstractC6405j.m14278f(poly, "poly");
        ArrayList arrayList = new ArrayList();
        if (PointUtil.INSTANCE.isPointInsidePoly(point, poly)) {
            return 0.0f;
        }
        int length = poly.length;
        int i11 = 0;
        while (i11 < length) {
            Point point2 = poly[i11];
            i11++;
            arrayList.add(new Point[]{point2, poly[i11 % poly.length]});
        }
        Iterator it = arrayList.iterator();
        AbstractC6405j.m14277e(it, "iterator(...)");
        float fMin = Float.MAX_VALUE;
        while (it.hasNext()) {
            Object next = it.next();
            AbstractC6405j.m14277e(next, "next(...)");
            fMin = Math.min(calcDistanceFromPointToLineSegment(point, (Point[]) next), fMin);
        }
        return fMin;
    }

    public final float calcHorizontalDistanceFromPointToPoly(Point point, Point[] poly) {
        AbstractC6405j.m14278f(point, "point");
        AbstractC6405j.m14278f(poly, "poly");
        Point[] pointArr = {poly[1], poly[2]};
        Point[] pointArr2 = {poly[3], poly[0]};
        if (PointUtil.INSTANCE.isPointBetweenLines(point, pointArr, pointArr2)) {
            return 0.0f;
        }
        return Math.min(calcDistanceFromPointToLine(point, pointArr), calcDistanceFromPointToLine(point, pointArr2));
    }

    public final Point calcIntersectionOfLines(Point[] line0, Point[] line1) {
        AbstractC6405j.m14278f(line0, "line0");
        AbstractC6405j.m14278f(line1, "line1");
        Point point = line0[0];
        int i11 = point.x;
        int i12 = point.y;
        Point point2 = line0[1];
        int i13 = point2.x;
        int i14 = point2.y;
        Point point3 = line1[0];
        int i15 = point3.x;
        int i16 = point3.y;
        Point point4 = line1[1];
        int i17 = point4.x;
        int i18 = i16 - point4.y;
        int i19 = i15 - i17;
        float f11 = ((i11 - i13) * i18) - ((i12 - i14) * i19);
        if (f11 == 0.0f) {
            return null;
        }
        float f12 = (((i11 - i15) * i18) - ((i12 - i16) * i19)) / f11;
        return new Point((int) (((double) (((i13 - i11) * f12) + i11)) + 0.5d), (int) (((double) ((f12 * (i14 - i12)) + i12)) + 0.5d));
    }

    public final Point[] calcMinAreaPoly(Point[] from, Point[] to) {
        AbstractC6405j.m14278f(from, "from");
        AbstractC6405j.m14278f(to, "to");
        ArrayList arrayList = new ArrayList();
        PointF pointFCalcUnitVector = calcUnitVector(calcVector(to[3], to[2]));
        PointF pointFCalcUnitVector2 = calcUnitVector(calcVector(to[0], to[1]));
        float fDotOperation = dotOperation(pointFCalcUnitVector, calcVector(to[3], from[3]));
        float fDotOperation2 = dotOperation(pointFCalcUnitVector, calcVector(to[3], from[2]));
        arrayList.add(calcLocation(to[0], pointFCalcUnitVector2, fDotOperation));
        arrayList.add(calcLocation(to[0], pointFCalcUnitVector2, fDotOperation2));
        arrayList.add(calcLocation(to[3], pointFCalcUnitVector, fDotOperation2));
        arrayList.add(calcLocation(to[3], pointFCalcUnitVector, fDotOperation));
        return (Point[]) arrayList.toArray(new Point[0]);
    }

    public final Rect calcRectWithMargin(Rect rect, int margin) {
        AbstractC6405j.m14278f(rect, "rect");
        return new Rect(rect.left - margin, rect.top - margin, rect.right + margin, rect.bottom + margin);
    }

    public final float calcVerticalDistanceFromPointToPoly(Point point, Point[] poly) {
        AbstractC6405j.m14278f(point, "point");
        AbstractC6405j.m14278f(poly, "poly");
        Point[] pointArr = {poly[0], poly[1]};
        Point[] pointArr2 = {poly[2], poly[3]};
        if (PointUtil.INSTANCE.isPointBetweenLines(point, pointArr, pointArr2)) {
            return 0.0f;
        }
        return Math.min(calcDistanceFromPointToLine(point, pointArr), calcDistanceFromPointToLine(point, pointArr2));
    }

    public final float getRotationDegree(Point from, Point to) {
        AbstractC6405j.m14278f(from, "from");
        AbstractC6405j.m14278f(to, "to");
        PointF pointF = new PointF(calcVector(from, to));
        return (((float) Math.atan2(pointF.y, pointF.x)) * 180.0f) / 3.1415927f;
    }

    public final boolean isTilted(Point[] poly, float threshold) {
        AbstractC6405j.m14278f(poly, "poly");
        return Math.abs(getRotationDegree(poly[3], poly[2])) > threshold && Math.abs(getRotationDegree(poly[2], poly[3])) > threshold;
    }

    private final int dotOperation(Point u11, Point v5) {
        return (u11.y * v5.y) + (u11.x * v5.x);
    }
}
