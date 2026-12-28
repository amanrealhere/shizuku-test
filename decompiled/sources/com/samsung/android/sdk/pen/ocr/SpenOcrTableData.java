package com.samsung.android.sdk.pen.ocr;

import android.graphics.Point;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class SpenOcrTableData {
    private static final String TAG = "SpenOcrTableData";
    private Point[] mRect = new Point[4];
    private ArrayList<SpenOcrTableRowData> mRowDataList;

    public SpenOcrTableData() {
        this.mRowDataList = null;
        this.mRowDataList = new ArrayList<>();
    }

    public void add(SpenOcrTableRowData spenOcrTableRowData) {
        this.mRowDataList.add(spenOcrTableRowData);
    }

    public void clear() {
        this.mRowDataList.clear();
    }

    public final Point[] getRect() {
        return this.mRect;
    }

    public ArrayList<SpenOcrTableRowData> getRowDataList() {
        return this.mRowDataList;
    }

    public String getText() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<SpenOcrTableRowData> it = this.mRowDataList.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getText());
            sb2.append("\n");
        }
        return new String(sb2).trim();
    }

    public void setRect(Point[] pointArr) {
        this.mRect = pointArr;
        Log.d(TAG, String.format("SpenOcrTableData::setRect [LT(%d, %d), RT(%d, %d), RB(%d, %d), LB(%d, %d)]: %s", Integer.valueOf(pointArr[0].x), Integer.valueOf(this.mRect[0].y), Integer.valueOf(this.mRect[1].x), Integer.valueOf(this.mRect[1].y), Integer.valueOf(this.mRect[2].x), Integer.valueOf(this.mRect[2].y), Integer.valueOf(this.mRect[3].x), Integer.valueOf(this.mRect[3].y)));
    }

    public void setRect(int[] iArr, int i11) {
        if (i11 < 8) {
            Log.e(TAG, String.format(AbstractC8471a.m17545f(i11, "SpenOcrTableData::setRect rect(int array)'s length is "), new Object[0]));
            return;
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "SpenOcrTableData::setRect len : ", ", length : ");
        sbM19444j.append(iArr.length);
        Log.d(TAG, sbM19444j.toString());
        Point[] pointArr = {new Point(iArr[0], iArr[1]), new Point(iArr[2], iArr[3]), new Point(iArr[4], iArr[5]), new Point(iArr[6], iArr[7])};
        this.mRect = pointArr;
        Log.d(TAG, String.format("SpenOcrTableData::setRect [LT(%d, %d), RT(%d, %d), RB(%d, %d), LB(%d, %d)]", Integer.valueOf(pointArr[0].x), Integer.valueOf(this.mRect[0].y), Integer.valueOf(this.mRect[1].x), Integer.valueOf(this.mRect[1].y), Integer.valueOf(this.mRect[2].x), Integer.valueOf(this.mRect[2].y), Integer.valueOf(this.mRect[3].x), Integer.valueOf(this.mRect[3].y)));
    }
}
