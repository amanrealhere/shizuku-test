package com.samsung.android.sdk.pen.ocr;

import android.graphics.Point;
import android.util.Log;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.sdk.ocr.OCRResultUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes2.dex */
public class SpenOcrPageData {
    private static final String TAG = "SpenOcrPageData";
    private ArrayList<SpenOcrBlockData> mTextBlockList = new ArrayList<>();
    private ArrayList<SpenOcrTableData> mTextTableList = new ArrayList<>();

    private static boolean isPointInPolygon(Point point, Point[] pointArr) {
        int length = pointArr.length;
        int i11 = length - 1;
        boolean z9 = false;
        for (int i12 = 0; i12 < length; i12++) {
            Point point2 = pointArr[i12];
            int i13 = point2.y;
            int i14 = point.y;
            boolean z11 = i13 > i14;
            Point point3 = pointArr[i11];
            int i15 = point3.y;
            if (z11 != (i15 > i14)) {
                int i16 = point.x;
                int i17 = point3.x;
                int i18 = point2.x;
                if (i16 < (((i14 - i13) * (i17 - i18)) / (i15 - i13)) + i18) {
                    z9 = !z9;
                }
            }
            i11 = i12;
        }
        return z9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Point lambda$findNearestTextBlock$0(SpenOcrBlockData spenOcrBlockData) {
        return OCRResultUtils.getCenterPoint(spenOcrBlockData.getRect());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$findNearestTextBlock$1(Point point, Point point2) {
        return Double.valueOf(Math.pow(point2.y - point.y, 2.0d) + Math.pow(point2.x - point.x, 2.0d));
    }

    public void add(SpenOcrBlockData spenOcrBlockData) {
        this.mTextBlockList.add(spenOcrBlockData);
    }

    public void clear() {
        this.mTextBlockList.clear();
        this.mTextTableList.clear();
    }

    public int findNearestTextBlock(Point point) {
        if (getTextBlockList().size() <= 0) {
            Log.w(TAG, "There is no detected text block");
            return -1;
        }
        Log.d(TAG, "pivotPoint : " + point.toString());
        List list = (List) getTextBlockList().stream().map(new C2824b(4)).map(new C2885a(0, point)).collect(Collectors.toList());
        return list.indexOf(Collections.min(list));
    }

    public String getText() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<SpenOcrBlockData> it = this.mTextBlockList.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getText());
            sb2.append("\n\n");
        }
        return new String(sb2).trim();
    }

    public ArrayList<SpenOcrBlockData> getTextBlockList() {
        return this.mTextBlockList;
    }

    public ArrayList<SpenOcrTableData> getTextTableList() {
        return this.mTextTableList;
    }

    public boolean scale(float f11) {
        Iterator<SpenOcrBlockData> it = this.mTextBlockList.iterator();
        while (it.hasNext()) {
            if (!it.next().scale(f11)) {
                return false;
            }
        }
        return true;
    }

    public void setTextBlockList(ArrayList<SpenOcrBlockData> arrayList) {
        this.mTextBlockList.addAll(arrayList);
    }

    public void setTextTableList(ArrayList<SpenOcrTableData> arrayList) {
        this.mTextTableList.addAll(arrayList);
    }

    public void add(SpenOcrTableData spenOcrTableData) {
        this.mTextTableList.add(spenOcrTableData);
    }
}
