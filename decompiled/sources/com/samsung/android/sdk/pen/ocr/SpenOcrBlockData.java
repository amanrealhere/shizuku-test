package com.samsung.android.sdk.pen.ocr;

import android.graphics.Point;
import android.util.Log;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.ArrayList;
import java.util.Iterator;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class SpenOcrBlockData {
    private static final String TAG = "SpenOcrBlockData";
    private ArrayList<SpenOcrLineData> mLineDataList;
    private long mUID = 0;
    private Point[] mRect = new Point[4];

    public SpenOcrBlockData() {
        this.mLineDataList = null;
        this.mLineDataList = new ArrayList<>();
    }

    public void add(SpenOcrLineData spenOcrLineData) {
        this.mLineDataList.add(spenOcrLineData);
    }

    public void clear() {
        this.mLineDataList.clear();
    }

    public ArrayList<SpenOcrLineData> getLineDataList() {
        return this.mLineDataList;
    }

    public final Point[] getRect() {
        return this.mRect;
    }

    public String getRectInfo() {
        StringBuilder sb2 = new StringBuilder();
        for (Point point : this.mRect) {
            if (point != null) {
                sb2.append("(");
                sb2.append(point.x);
                sb2.append(ArcCommonLog.TAG_COMMA);
                sb2.append(point.y);
                sb2.append(") ");
            }
        }
        return sb2.toString();
    }

    public String getText() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<SpenOcrLineData> it = this.mLineDataList.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getText());
            sb2.append("\n");
        }
        return new String(sb2).trim();
    }

    public final long getUID() {
        return this.mUID;
    }

    public boolean scale(float f11) {
        for (Point point : this.mRect) {
            point.x = (int) (point.x * f11);
            point.y = (int) (point.y * f11);
        }
        Iterator<SpenOcrLineData> it = this.mLineDataList.iterator();
        while (it.hasNext()) {
            if (!it.next().scale(f11)) {
                return false;
            }
        }
        return true;
    }

    public void setLineDataList(ArrayList<SpenOcrLineData> arrayList) {
        this.mLineDataList.addAll(arrayList);
    }

    public void setRect(Point[] pointArr) {
        this.mRect = pointArr;
        Log.d(TAG, String.format("SpenOcrTextBlock::setRect [LT(%d, %d), RT(%d, %d), RB(%d, %d), LB(%d, %d)]: %s", Integer.valueOf(pointArr[0].x), Integer.valueOf(this.mRect[0].y), Integer.valueOf(this.mRect[1].x), Integer.valueOf(this.mRect[1].y), Integer.valueOf(this.mRect[2].x), Integer.valueOf(this.mRect[2].y), Integer.valueOf(this.mRect[3].x), Integer.valueOf(this.mRect[3].y)));
    }

    public void setUID(long j11) {
        this.mUID = j11;
    }

    public void setRect(int[] iArr, int i11) {
        if (i11 < 8) {
            Log.e(TAG, String.format(AbstractC8471a.m17545f(i11, "SpenOcrTextBlock::setRect rect(int array)'s length is "), new Object[0]));
            return;
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "SpenOcrTextBlock::setRect len : ", ", length : ");
        sbM19444j.append(iArr.length);
        Log.d(TAG, sbM19444j.toString());
        Point[] pointArr = {new Point(iArr[0], iArr[1]), new Point(iArr[2], iArr[3]), new Point(iArr[4], iArr[5]), new Point(iArr[6], iArr[7])};
        this.mRect = pointArr;
        Log.d(TAG, String.format("SpenOcrTextBlock::setRect [LT(%d, %d), RT(%d, %d), RB(%d, %d), LB(%d, %d)]", Integer.valueOf(pointArr[0].x), Integer.valueOf(this.mRect[0].y), Integer.valueOf(this.mRect[1].x), Integer.valueOf(this.mRect[1].y), Integer.valueOf(this.mRect[2].x), Integer.valueOf(this.mRect[2].y), Integer.valueOf(this.mRect[3].x), Integer.valueOf(this.mRect[3].y)));
    }
}
