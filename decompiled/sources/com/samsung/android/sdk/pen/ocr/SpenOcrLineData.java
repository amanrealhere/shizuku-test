package com.samsung.android.sdk.pen.ocr;

import android.graphics.Point;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class SpenOcrLineData {
    private static final String TAG = "SpenOcrLineData";
    private Point[] mRect;
    private ArrayList<SpenOcrWordData> mWordDataList;
    private float mAngle = 0.0f;
    private long mUID = 0;

    public SpenOcrLineData() {
        this.mWordDataList = null;
        this.mWordDataList = new ArrayList<>();
    }

    public void add(SpenOcrWordData spenOcrWordData) {
        this.mWordDataList.add(spenOcrWordData);
    }

    public void clear() {
        this.mWordDataList.clear();
    }

    public final float getAngle() {
        return this.mAngle;
    }

    public final Point[] getRect() {
        return this.mRect;
    }

    public final String getText() {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < this.mWordDataList.size()) {
            sb2.append(this.mWordDataList.get(i11).getText());
            i11++;
            if (i11 < this.mWordDataList.size()) {
                sb2.append(" ");
            }
        }
        return sb2.toString();
    }

    public final long getUID() {
        return this.mUID;
    }

    public ArrayList<SpenOcrWordData> getWordDataList() {
        return this.mWordDataList;
    }

    public boolean scale(float f11) {
        for (Point point : this.mRect) {
            point.x = (int) (point.x * f11);
            point.y = (int) (point.y * f11);
        }
        Iterator<SpenOcrWordData> it = this.mWordDataList.iterator();
        while (it.hasNext()) {
            if (!it.next().scale(f11)) {
                return false;
            }
        }
        return true;
    }

    public void setAngle(float f11) {
        this.mAngle = f11;
    }

    public void setRect(Point[] pointArr) {
        this.mRect = pointArr;
        Log.d(TAG, String.format("SpenOcrLineData::setRect [LT(%d, %d), RT(%d, %d), RB(%d, %d), LB(%d, %d)]", Integer.valueOf(pointArr[0].x), Integer.valueOf(this.mRect[0].y), Integer.valueOf(this.mRect[1].x), Integer.valueOf(this.mRect[1].y), Integer.valueOf(this.mRect[2].x), Integer.valueOf(this.mRect[2].y), Integer.valueOf(this.mRect[3].x), Integer.valueOf(this.mRect[3].y)));
    }

    public void setUID(long j11) {
        this.mUID = j11;
    }

    public void setWordDataList(ArrayList<SpenOcrWordData> arrayList) {
        this.mWordDataList.addAll(arrayList);
    }

    public void setRect(int[] iArr, int i11) {
        if (i11 < 8) {
            Log.e(TAG, String.format(AbstractC8471a.m17545f(i11, "SpenOcrLineData::setRect rect(int array)'s length is "), new Object[0]));
            return;
        }
        Point[] pointArr = {new Point(iArr[0], iArr[1]), new Point(iArr[2], iArr[3]), new Point(iArr[4], iArr[5]), new Point(iArr[6], iArr[7])};
        this.mRect = pointArr;
        Log.d(TAG, String.format("SpenOcrLineData::setRect [LT(%d, %d), RT(%d, %d), RB(%d, %d), LB(%d, %d)]", Integer.valueOf(pointArr[0].x), Integer.valueOf(this.mRect[0].y), Integer.valueOf(this.mRect[1].x), Integer.valueOf(this.mRect[1].y), Integer.valueOf(this.mRect[2].x), Integer.valueOf(this.mRect[2].y), Integer.valueOf(this.mRect[3].x), Integer.valueOf(this.mRect[3].y)));
    }
}
