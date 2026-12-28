package com.samsung.android.sdk.pen.ocr;

import android.graphics.Point;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class SpenOcrWordData {
    private static final String TAG = "SpenOcrWordData";
    private ArrayList<SpenOcrCharData> mCharDataList;
    private Point[] mPoly;
    private Point[] mRect;
    private String mLegacyText = "";
    private final ArrayList<Point[]> mCharRects = new ArrayList<>();
    private float mAngle = 0.0f;

    public SpenOcrWordData() {
        this.mCharDataList = null;
        this.mCharDataList = new ArrayList<>();
        clear();
    }

    public void add(SpenOcrCharData spenOcrCharData) {
        this.mCharDataList.add(spenOcrCharData);
    }

    public void clear() {
        this.mCharDataList.clear();
        this.mLegacyText = "";
    }

    public final float getAngle() {
        return this.mAngle;
    }

    public ArrayList<SpenOcrCharData> getCharDataList() {
        return this.mCharDataList;
    }

    public ArrayList<Point[]> getCharRects() {
        return this.mCharRects;
    }

    public String getLegacyText() {
        return this.mLegacyText;
    }

    public final Point[] getPoly() {
        return this.mPoly;
    }

    public final Point[] getRect() {
        return this.mRect;
    }

    public final String getText() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<SpenOcrCharData> it = this.mCharDataList.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getText());
        }
        return sb2.toString();
    }

    public Point[] getTextRect() {
        Log.w(TAG, "SpenOcrWordData.getTextRect() was deprecated. Use getRect() instead!");
        return this.mRect;
    }

    public boolean scale(float f11) {
        for (Point point : this.mRect) {
            point.x = (int) (point.x * f11);
            point.y = (int) (point.y * f11);
        }
        return true;
    }

    public void setAngle(float f11) {
        this.mAngle = f11;
    }

    public void setCharDataList(ArrayList<SpenOcrCharData> arrayList) {
        this.mCharDataList.addAll(arrayList);
    }

    public void setCharRects(int[] iArr) {
        if (iArr == null || iArr.length % 8 != 0) {
            Log.e(TAG, "SpenOcrWordData::setCharRects array either null or has size not multiple of 8");
            return;
        }
        this.mCharRects.clear();
        for (int i11 = 0; i11 < iArr.length; i11 += 8) {
            this.mCharRects.add(new Point[]{new Point(iArr[i11], iArr[i11 + 1]), new Point(iArr[i11 + 2], iArr[i11 + 3]), new Point(iArr[i11 + 4], iArr[i11 + 5]), new Point(iArr[i11 + 6], iArr[i11 + 7])});
        }
    }

    public void setPoly(int[] iArr, int i11) {
        if (iArr == null || i11 <= 0) {
            Log.e(TAG, String.format(AbstractC8471a.m17545f(i11, "SpenOcrWordData::setPoly poly is null or zero-length : len = "), new Object[0]));
            return;
        }
        int i12 = i11 / 2;
        Point[] pointArr = new Point[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i13 * 2;
            pointArr[i13] = new Point(iArr[i14], iArr[i14 + 1]);
        }
        this.mPoly = pointArr;
    }

    public void setRect(Point[] pointArr) {
        this.mRect = pointArr;
        Log.d(TAG, String.format("SpenOcrWordData::setRect [LT(%d, %d), RT(%d, %d), RB(%d, %d), LB(%d, %d)]", Integer.valueOf(pointArr[0].x), Integer.valueOf(this.mRect[0].y), Integer.valueOf(this.mRect[1].x), Integer.valueOf(this.mRect[1].y), Integer.valueOf(this.mRect[2].x), Integer.valueOf(this.mRect[2].y), Integer.valueOf(this.mRect[3].x), Integer.valueOf(this.mRect[3].y)));
    }

    public void setText(String str) {
        this.mLegacyText = str;
    }

    public void setRect(int[] iArr, int i11) {
        if (i11 < 8) {
            Log.e(TAG, String.format(AbstractC8471a.m17545f(i11, "SpenOcrWordData::setRect rect(int array)'s length is "), new Object[0]));
            return;
        }
        Point[] pointArr = {new Point(iArr[0], iArr[1]), new Point(iArr[2], iArr[3]), new Point(iArr[4], iArr[5]), new Point(iArr[6], iArr[7])};
        this.mRect = pointArr;
        Log.d(TAG, String.format("SpenOcrWordData::setRect [LT(%d, %d), RT(%d, %d), RB(%d, %d), LB(%d, %d)]", Integer.valueOf(pointArr[0].x), Integer.valueOf(this.mRect[0].y), Integer.valueOf(this.mRect[1].x), Integer.valueOf(this.mRect[1].y), Integer.valueOf(this.mRect[2].x), Integer.valueOf(this.mRect[2].y), Integer.valueOf(this.mRect[3].x), Integer.valueOf(this.mRect[3].y)));
    }
}
