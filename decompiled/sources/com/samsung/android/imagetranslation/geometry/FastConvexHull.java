package com.samsung.android.imagetranslation.geometry;

import android.graphics.Point;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class FastConvexHull {

    public static class XCompare implements Comparator<Point>, Serializable {
        public /* synthetic */ XCompare(int i11) {
            this();
        }

        private XCompare() {
        }

        @Override // java.util.Comparator
        public int compare(Point point, Point point2) {
            return Integer.compare(point.x, point2.x);
        }
    }

    public static ArrayList<Point> execute(ArrayList<Point> arrayList) {
        ArrayList arrayList2 = (ArrayList) arrayList.clone();
        int i11 = 0;
        Collections.sort(arrayList2, new XCompare(i11));
        int size = arrayList2.size();
        Point[] pointArr = new Point[size];
        pointArr[0] = (Point) arrayList2.get(0);
        pointArr[1] = (Point) arrayList2.get(1);
        int i12 = 2;
        for (int i13 = 2; i13 < size; i13++) {
            pointArr[i12] = (Point) arrayList2.get(i13);
            i12++;
            while (i12 > 2) {
                int i14 = i12 - 2;
                int i15 = i12 - 1;
                if (rightTurn(pointArr[i12 - 3], pointArr[i14], pointArr[i15])) {
                    break;
                }
                pointArr[i14] = pointArr[i15];
                i12--;
            }
        }
        Point[] pointArr2 = new Point[size];
        pointArr2[0] = (Point) arrayList2.get(size - 1);
        pointArr2[1] = (Point) arrayList2.get(size - 2);
        int i16 = 2;
        for (int i17 = size - 3; i17 >= 0; i17--) {
            pointArr2[i16] = (Point) arrayList2.get(i17);
            i16++;
            while (i16 > 2) {
                int i18 = i16 - 2;
                int i19 = i16 - 1;
                if (rightTurn(pointArr2[i16 - 3], pointArr2[i18], pointArr2[i19])) {
                    break;
                }
                pointArr2[i18] = pointArr2[i19];
                i16--;
            }
        }
        ArrayList<Point> arrayList3 = new ArrayList<>();
        while (i11 < i12) {
            arrayList3.add(pointArr[i11]);
            i11++;
        }
        for (int i21 = 1; i21 < i16 - 1; i21++) {
            arrayList3.add(pointArr2[i21]);
        }
        return arrayList3;
    }

    private static boolean rightTurn(Point point, Point point2, Point point3) {
        int i11 = point2.x;
        int i12 = point.x;
        int i13 = point3.y;
        int i14 = point.y;
        return ((i13 - i14) * (i11 - i12)) - ((point3.x - i12) * (point2.y - i14)) > 0;
    }
}
