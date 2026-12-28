package com.samsung.android.app.sdk.deepsky.textextraction.util;

import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7327j;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0011\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u00020!2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\u0004\b\"\u0010#J\u001b\u0010$\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\u0004\b$\u0010%J1\u0010(\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00132\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004*\u00020\u001b¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\u0004\b,\u0010\u001dJ'\u00100\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004*\u00020\u001b2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u0013¢\u0006\u0004\b0\u00101J#\u00102\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\u0004\b2\u00103J=\u00109\u001a\u00020\f2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\b\b\u0002\u00107\u001a\u0002062\b\b\u0002\u00108\u001a\u00020\f¢\u0006\u0004\b9\u0010:J\u001b\u0010<\u001a\u0002062\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b<\u0010=¨\u0006>"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/PointUtil;", "", "<init>", "()V", "", "Landroid/graphics/PointF;", "subjectPolygon", "clipPolygon", "([Landroid/graphics/PointF;[Landroid/graphics/PointF;)[Landroid/graphics/PointF;", "clipVertex1", "clipVertex2", "point", "", "isInside", "(Landroid/graphics/PointF;Landroid/graphics/PointF;Landroid/graphics/PointF;)Z", "subjectVertex1", "subjectVertex2", "computeIntersection", "(Landroid/graphics/PointF;Landroid/graphics/PointF;Landroid/graphics/PointF;Landroid/graphics/PointF;)Landroid/graphics/PointF;", "Landroid/graphics/Point;", "points", "", "ratio", "offset", "getTransformedPoly", "([Landroid/graphics/Point;FLandroid/graphics/Point;)[Landroid/graphics/Point;", "poly", "Landroid/graphics/Rect;", "polyToRect", "([Landroid/graphics/Point;)Landroid/graphics/Rect;", "Landroid/graphics/Path;", "createPathFromPoly", "([Landroid/graphics/Point;)Landroid/graphics/Path;", "", "polyToString", "([Landroid/graphics/Point;)Ljava/lang/String;", "isVertical", "([Landroid/graphics/Point;)Z", "line1", "line2", "isPointBetweenLines", "(Landroid/graphics/Point;[Landroid/graphics/Point;[Landroid/graphics/Point;)Z", "toPoly", "(Landroid/graphics/Rect;)[Landroid/graphics/Point;", "getRectContainingPoly", "", "angle", "pivot", "getRotatedRect", "(Landroid/graphics/Rect;ILandroid/graphics/Point;)[Landroid/graphics/Point;", "isPointInsidePoly", "(Landroid/graphics/Point;[Landroid/graphics/Point;)Z", "sourcePoly", "targetPoly", "", "threshold", "forceTargetPolyAsBase", "isPolyOverlapsPoly", "([Landroid/graphics/Point;[Landroid/graphics/Point;DZ)Z", "polygon", "calculatePolygonArea", "([Landroid/graphics/PointF;)D", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class PointUtil {
    public static final PointUtil INSTANCE = new PointUtil();

    private PointUtil() {
    }

    private final PointF[] clipPolygon(PointF[] subjectPolygon, PointF[] clipPolygon) {
        AbstractC6405j.m14278f(subjectPolygon, "<this>");
        ArrayList arrayList = new ArrayList(new C7327j(subjectPolygon, false));
        if (clipPolygon.length < 3) {
            return new PointF[0];
        }
        PointF pointF = (PointF) AbstractC7329l.m15672F(clipPolygon);
        int length = clipPolygon.length;
        int i11 = 0;
        while (i11 < length) {
            PointF pointF2 = clipPolygon[i11];
            List listM15762v0 = AbstractC7332o.m15762v0(arrayList);
            ArrayList arrayList2 = new ArrayList();
            if (listM15762v0.isEmpty()) {
                arrayList = arrayList2;
                break;
            }
            PointF pointF3 = (PointF) AbstractC7332o.m15729Q(listM15762v0);
            int size = listM15762v0.size();
            int i12 = 0;
            while (i12 < size) {
                PointF pointF4 = (PointF) listM15762v0.get(i12);
                if (isInside(pointF, pointF2, pointF4)) {
                    if (!isInside(pointF, pointF2, pointF3)) {
                        arrayList2.add(computeIntersection(pointF, pointF2, pointF3, pointF4));
                    }
                    arrayList2.add(pointF4);
                } else if (isInside(pointF, pointF2, pointF3)) {
                    arrayList2.add(computeIntersection(pointF, pointF2, pointF3, pointF4));
                }
                i12++;
                pointF3 = pointF4;
            }
            i11++;
            pointF = pointF2;
            arrayList = arrayList2;
        }
        return (PointF[]) arrayList.toArray(new PointF[0]);
    }

    private final PointF computeIntersection(PointF clipVertex1, PointF clipVertex2, PointF subjectVertex1, PointF subjectVertex2) {
        PointF pointF = new PointF(clipVertex1.x - clipVertex2.x, clipVertex1.y - clipVertex2.y);
        PointF pointF2 = new PointF(subjectVertex1.x - subjectVertex2.x, subjectVertex1.y - subjectVertex2.y);
        float f11 = (clipVertex1.x * clipVertex2.y) - (clipVertex1.y * clipVertex2.x);
        float f12 = (subjectVertex1.x * subjectVertex2.y) - (subjectVertex1.y * subjectVertex2.x);
        float f13 = 1.0f / ((pointF.x * pointF2.y) - (pointF.y * pointF2.x));
        return new PointF(((pointF2.x * f11) - (pointF.x * f12)) * f13, ((f11 * pointF2.y) - (f12 * pointF.y)) * f13);
    }

    private final boolean isInside(PointF clipVertex1, PointF clipVertex2, PointF point) {
        float f11 = clipVertex2.x;
        float f12 = clipVertex1.x;
        float f13 = point.y;
        float f14 = clipVertex1.y;
        return (f13 - f14) * (f11 - f12) > (point.x - f12) * (clipVertex2.y - f14);
    }

    public static /* synthetic */ boolean isPolyOverlapsPoly$default(PointUtil pointUtil, Point[] pointArr, Point[] pointArr2, double d11, boolean z9, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            d11 = 0.8d;
        }
        double d12 = d11;
        if ((i11 & 8) != 0) {
            z9 = false;
        }
        return pointUtil.isPolyOverlapsPoly(pointArr, pointArr2, d12, z9);
    }

    public final double calculatePolygonArea(PointF[] polygon) {
        AbstractC6405j.m14278f(polygon, "polygon");
        if (polygon.length < 3) {
            return 0.0d;
        }
        int length = polygon.length - 1;
        int length2 = polygon.length;
        int i11 = length;
        double d11 = 0.0d;
        for (int i12 = 0; i12 < length2; i12++) {
            PointF pointF = polygon[i11];
            float f11 = pointF.x;
            PointF pointF2 = polygon[i12];
            d11 += (double) ((pointF.y - pointF2.y) * (f11 + pointF2.x));
            i11 = i12;
        }
        return Math.abs(d11) / 2.0d;
    }

    public final Path createPathFromPoly(Point[] poly) {
        AbstractC6405j.m14278f(poly, "poly");
        Path path = new Path();
        Point point = poly[0];
        path.moveTo(point.x, point.y);
        Point point2 = poly[1];
        path.lineTo(point2.x, point2.y);
        Point point3 = poly[2];
        path.lineTo(point3.x, point3.y);
        Point point4 = poly[3];
        path.lineTo(point4.x, point4.y);
        Point point5 = poly[0];
        path.lineTo(point5.x, point5.y);
        path.close();
        return path;
    }

    public final Rect getRectContainingPoly(Point[] poly) {
        AbstractC6405j.m14278f(poly, "poly");
        if (poly.length == 0) {
            throw new NoSuchElementException();
        }
        int i11 = poly[0].x;
        int i12 = 1;
        int length = poly.length - 1;
        if (1 <= length) {
            int i13 = 1;
            while (true) {
                int i14 = poly[i13].x;
                if (i11 > i14) {
                    i11 = i14;
                }
                if (i13 == length) {
                    break;
                }
                i13++;
            }
        }
        if (poly.length == 0) {
            throw new NoSuchElementException();
        }
        int i15 = poly[0].y;
        int length2 = poly.length - 1;
        if (1 <= length2) {
            int i16 = 1;
            while (true) {
                int i17 = poly[i16].y;
                if (i15 > i17) {
                    i15 = i17;
                }
                if (i16 == length2) {
                    break;
                }
                i16++;
            }
        }
        if (poly.length == 0) {
            throw new NoSuchElementException();
        }
        int i18 = poly[0].x;
        int length3 = poly.length - 1;
        if (1 <= length3) {
            int i19 = 1;
            while (true) {
                int i21 = poly[i19].x;
                if (i18 < i21) {
                    i18 = i21;
                }
                if (i19 == length3) {
                    break;
                }
                i19++;
            }
        }
        if (poly.length == 0) {
            throw new NoSuchElementException();
        }
        int i22 = poly[0].y;
        int length4 = poly.length - 1;
        if (1 <= length4) {
            while (true) {
                int i23 = poly[i12].y;
                if (i22 < i23) {
                    i22 = i23;
                }
                if (i12 == length4) {
                    break;
                }
                i12++;
            }
        }
        return new Rect(i11, i15, i18, i22);
    }

    public final Point[] getRotatedRect(Rect rect, int i11, Point pivot) {
        AbstractC6405j.m14278f(rect, "<this>");
        AbstractC6405j.m14278f(pivot, "pivot");
        Point[] poly = toPoly(rect);
        double d11 = ((double) (i11 / 180.0f)) * 3.141592653589793d;
        for (Point point : poly) {
            double d12 = point.x - pivot.x;
            double d13 = point.y - pivot.y;
            int iCos = (int) ((Math.cos(d11) * d12) - (Math.sin(d11) * d13));
            int iCos2 = (int) ((Math.cos(d11) * d13) + (Math.sin(d11) * d12));
            point.x = iCos + pivot.x;
            point.y = iCos2 + pivot.y;
        }
        return poly;
    }

    public final Point[] getTransformedPoly(Point[] points, float ratio, Point offset) {
        AbstractC6405j.m14278f(points, "points");
        AbstractC6405j.m14278f(offset, "offset");
        ArrayList arrayList = new ArrayList(points.length);
        for (Point point : points) {
            arrayList.add(new Point((int) ((point.x * ratio) + offset.x + 0.5f), (int) ((point.y * ratio) + offset.y + 0.5f)));
        }
        return (Point[]) arrayList.toArray(new Point[0]);
    }

    public final boolean isPointBetweenLines(Point point, Point[] line1, Point[] line2) {
        Point point2;
        int i11;
        Point point3;
        int i12;
        AbstractC6405j.m14278f(point, "point");
        AbstractC6405j.m14278f(line1, "line1");
        AbstractC6405j.m14278f(line2, "line2");
        Point point4 = line1[0];
        int i13 = point4.x;
        Point point5 = line1[1];
        int i14 = point5.x;
        if (i13 == i14 || (i11 = (point2 = line2[0]).x) == (i12 = (point3 = line2[1]).x)) {
            int i15 = line2[0].x;
            int i16 = point.x;
            return (i13 <= i16 && i16 <= i15) || (i15 <= i16 && i16 <= i13);
        }
        int i17 = point5.y;
        int i18 = point4.y;
        float f11 = (i17 - i18) / (i14 - i13);
        float f12 = ((-f11) * i13) + i18;
        int i19 = point3.y;
        int i21 = point2.y;
        float f13 = (i19 - i21) / (i12 - i11);
        float f14 = ((-f13) * i11) + i21;
        int i22 = point.x;
        float f15 = (f11 * i22) + f12;
        float f16 = (f13 * i22) + f14;
        int i23 = point.y;
        float f17 = i23;
        if (f15 > f17 || f17 > f16) {
            float f18 = i23;
            if (f16 > f18 || f18 > f15) {
                return false;
            }
        }
        return true;
    }

    public final boolean isPointInsidePoly(Point point, Point[] poly) {
        int i11;
        int i12;
        AbstractC6405j.m14278f(point, "point");
        AbstractC6405j.m14278f(poly, "poly");
        int iMin = EnumC1814f0.EDITION_MAX_VALUE;
        int iMax = Integer.MIN_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        for (Point point2 : poly) {
            iMin = Math.min(point2.x, iMin);
            iMax = Math.max(point2.x, iMax);
            iMin2 = Math.min(point2.y, iMin2);
            iMax2 = Math.max(point2.y, iMax2);
        }
        int i13 = point.x;
        if (i13 >= iMin && i13 <= iMax && (i11 = point.y) >= iMin2 && i11 <= iMax2) {
            ArrayList<Point[]> arrayList = new ArrayList();
            int length = poly.length;
            int i14 = 0;
            while (i14 < length) {
                Point point3 = poly[i14];
                i14++;
                arrayList.add(new Point[]{point3, poly[i14 % poly.length]});
            }
            if (arrayList.isEmpty()) {
                i12 = 0;
            } else {
                i12 = 0;
                for (Point[] pointArr : arrayList) {
                    Point point4 = pointArr[0];
                    int i15 = point4.y;
                    int i16 = point.y;
                    boolean z9 = i15 > i16;
                    Point point5 = pointArr[1];
                    int i17 = point5.y;
                    if (z9 != (i17 > i16)) {
                        double d11 = point.x;
                        int i18 = point4.x;
                        if (d11 <= (((double) ((i16 - i15) * (point5.x - i18))) / ((double) (i17 - i15))) + ((double) i18) && (i12 = i12 + 1) < 0) {
                            AbstractC7333p.m15784n();
                            throw null;
                        }
                    }
                }
            }
            if (i12 % 2 == 1) {
                return true;
            }
        }
        return false;
    }

    public final boolean isPolyOverlapsPoly(Point[] sourcePoly, Point[] targetPoly, double threshold, boolean forceTargetPolyAsBase) {
        AbstractC6405j.m14278f(sourcePoly, "sourcePoly");
        AbstractC6405j.m14278f(targetPoly, "targetPoly");
        ArrayList arrayList = new ArrayList(sourcePoly.length);
        for (Point point : sourcePoly) {
            arrayList.add(new PointF(point));
        }
        PointF[] pointFArr = (PointF[]) arrayList.toArray(new PointF[0]);
        ArrayList arrayList2 = new ArrayList(targetPoly.length);
        for (Point point2 : targetPoly) {
            arrayList2.add(new PointF(point2));
        }
        PointF[] pointFArr2 = (PointF[]) arrayList2.toArray(new PointF[0]);
        PointF[] pointFArrClipPolygon = clipPolygon(pointFArr, pointFArr2);
        double dCalculatePolygonArea = calculatePolygonArea(pointFArr);
        double dCalculatePolygonArea2 = calculatePolygonArea(pointFArr2);
        if (forceTargetPolyAsBase || dCalculatePolygonArea >= dCalculatePolygonArea2) {
            dCalculatePolygonArea = dCalculatePolygonArea2;
        }
        return calculatePolygonArea(pointFArrClipPolygon) / dCalculatePolygonArea > threshold;
    }

    public final boolean isVertical(Point[] poly) {
        float fAbs;
        AbstractC6405j.m14278f(poly, "poly");
        Point point = poly[0];
        Point point2 = poly[1];
        try {
            fAbs = Math.abs((float) Math.toDegrees(Math.atan2(point2.y - point.y, point2.x - point.x)));
        } catch (NumberFormatException unused) {
            LibLogger.m5342e("PointUtil", "Negative or Positive Infinity");
            fAbs = 90.0f;
        }
        double d11 = fAbs;
        return 45.0d <= d11 && d11 <= 135.0d;
    }

    public final Rect polyToRect(Point[] poly) {
        AbstractC6405j.m14278f(poly, "poly");
        if (poly.length == 0) {
            throw new NoSuchElementException();
        }
        int i11 = poly[0].x;
        int i12 = 1;
        int length = poly.length - 1;
        if (1 <= length) {
            int i13 = 1;
            while (true) {
                int i14 = poly[i13].x;
                if (i11 > i14) {
                    i11 = i14;
                }
                if (i13 == length) {
                    break;
                }
                i13++;
            }
        }
        if (poly.length == 0) {
            throw new NoSuchElementException();
        }
        int i15 = poly[0].y;
        int length2 = poly.length - 1;
        if (1 <= length2) {
            int i16 = 1;
            while (true) {
                int i17 = poly[i16].y;
                if (i15 > i17) {
                    i15 = i17;
                }
                if (i16 == length2) {
                    break;
                }
                i16++;
            }
        }
        if (poly.length == 0) {
            throw new NoSuchElementException();
        }
        int i18 = poly[0].x;
        int length3 = poly.length - 1;
        if (1 <= length3) {
            int i19 = 1;
            while (true) {
                int i21 = poly[i19].x;
                if (i18 < i21) {
                    i18 = i21;
                }
                if (i19 == length3) {
                    break;
                }
                i19++;
            }
        }
        if (poly.length == 0) {
            throw new NoSuchElementException();
        }
        int i22 = poly[0].y;
        int length4 = poly.length - 1;
        if (1 <= length4) {
            while (true) {
                int i23 = poly[i12].y;
                if (i22 < i23) {
                    i22 = i23;
                }
                if (i12 == length4) {
                    break;
                }
                i12++;
            }
        }
        return new Rect(i11, i15, i18, i22);
    }

    public final String polyToString(Point[] poly) {
        AbstractC6405j.m14278f(poly, "poly");
        StringBuilder sb2 = new StringBuilder();
        int length = poly.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            Point point = poly[i11];
            int i13 = i12 + 1;
            sb2.append(AbstractC6317a.m14167k("(", ArcCommonLog.TAG_COMMA, ")", point.x, point.y));
            if (i12 != poly.length - 1) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            i11++;
            i12 = i13;
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    public final Point[] toPoly(Rect rect) {
        AbstractC6405j.m14278f(rect, "<this>");
        return new Point[]{new Point(rect.left, rect.top), new Point(rect.right, rect.top), new Point(rect.right, rect.bottom), new Point(rect.left, rect.bottom)};
    }
}
