package com.samsung.android.sdk.ocr;

import android.graphics.Point;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class OCRResult implements Parcelable {
    public static final Parcelable.Creator<OCRResult> CREATOR = new Parcelable.Creator<OCRResult>() { // from class: com.samsung.android.sdk.ocr.OCRResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OCRResult createFromParcel(Parcel parcel) {
            return new OCRResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OCRResult[] newArray(int i11) {
            return new OCRResult[i11];
        }
    };
    private static final boolean SUPPORT_UNION_RECT = true;
    private static final String TAG = "OCRResult";
    private ArrayList<BlockData> mBlockDataList;
    private ProcessInfo mProcessInfo;
    private ArrayList<TableData> mTableDataList;

    public static class ProcessInfo implements Parcelable {
        public static final Parcelable.Creator<ProcessInfo> CREATOR = new Parcelable.Creator<ProcessInfo>() { // from class: com.samsung.android.sdk.ocr.OCRResult.ProcessInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ProcessInfo createFromParcel(Parcel parcel) {
                return new ProcessInfo(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ProcessInfo[] newArray(int i11) {
                return new ProcessInfo[i11];
            }
        };
        private boolean mHasText;
        private boolean mIsHandwrittenResult;
        private String mMOCREngineVersion;
        private String mSOCREngineVersion;

        public ProcessInfo() {
            this.mMOCREngineVersion = "";
            this.mSOCREngineVersion = "";
            this.mIsHandwrittenResult = false;
            this.mHasText = false;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getEngineVersion() {
            return this.mIsHandwrittenResult ? this.mSOCREngineVersion : this.mMOCREngineVersion;
        }

        public boolean hasText() {
            return this.mHasText;
        }

        public boolean isHandwrittenResult() {
            return this.mIsHandwrittenResult;
        }

        public void setEngineVersion(String str, boolean z9) {
            if (z9) {
                this.mSOCREngineVersion = str;
            } else {
                this.mMOCREngineVersion = str;
            }
        }

        public void setHandwrittenResult(boolean z9) {
            this.mIsHandwrittenResult = z9;
        }

        public void setHasText(boolean z9) {
            this.mHasText = z9;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeBoolean(this.mHasText);
            parcel.writeBoolean(this.mIsHandwrittenResult);
            parcel.writeString(this.mSOCREngineVersion);
            parcel.writeString(this.mMOCREngineVersion);
        }

        public String getEngineVersion(boolean z9) {
            return z9 ? this.mSOCREngineVersion : this.mMOCREngineVersion;
        }

        public ProcessInfo(Parcel parcel) {
            this.mMOCREngineVersion = "";
            this.mSOCREngineVersion = "";
            this.mHasText = parcel.readBoolean();
            this.mIsHandwrittenResult = parcel.readBoolean();
            this.mSOCREngineVersion = parcel.readString();
            this.mMOCREngineVersion = parcel.readString();
        }
    }

    public OCRResult() {
        this.mBlockDataList = null;
        this.mTableDataList = null;
        this.mProcessInfo = null;
        init();
    }

    public static Point[] getRotatedCorner(Point[] pointArr, float f11, PointF pointF) {
        if (pointArr.length != 4) {
            Log.e(TAG, "The number of corner points is not 4.");
            return null;
        }
        Point[] pointArr2 = new Point[4];
        int i11 = 0;
        for (Point point : pointArr) {
            Point point2 = new Point(point);
            pointArr2[i11] = point2;
            rotate(point2, f11, pointF);
            i11++;
        }
        return pointArr2;
    }

    private void init() {
        this.mBlockDataList = new ArrayList<>();
        this.mTableDataList = new ArrayList<>();
        this.mProcessInfo = new ProcessInfo();
    }

    public static void printRect(Point[] pointArr, String str, String str2) {
        if (str2 != null) {
            Log.i(TAG, String.format("%s [LT(%d, %d), RT(%d, %d), RB(%d, %d), LB(%d, %d)] %s", str, Integer.valueOf(pointArr[0].x), Integer.valueOf(pointArr[0].y), Integer.valueOf(pointArr[1].x), Integer.valueOf(pointArr[1].y), Integer.valueOf(pointArr[2].x), Integer.valueOf(pointArr[2].y), Integer.valueOf(pointArr[3].x), Integer.valueOf(pointArr[3].y), str2));
        } else {
            Log.i(TAG, String.format("%s [LT(%d, %d), RT(%d, %d), RB(%d, %d), LB(%d, %d)]", str, Integer.valueOf(pointArr[0].x), Integer.valueOf(pointArr[0].y), Integer.valueOf(pointArr[1].x), Integer.valueOf(pointArr[1].y), Integer.valueOf(pointArr[2].x), Integer.valueOf(pointArr[2].y), Integer.valueOf(pointArr[3].x), Integer.valueOf(pointArr[3].y)));
        }
    }

    public static void rotate(Point point, float f11, PointF pointF) {
        double d11 = (((double) f11) * 3.141592653589793d) / 180.0d;
        float f12 = point.x;
        float f13 = pointF.x;
        double d12 = f12 - f13;
        double d13 = point.y - pointF.y;
        point.x = (int) ((Math.sin(d11) * d13) + (Math.cos(d11) * d12) + ((double) f13));
        point.y = (int) ((Math.cos(d11) * d13) + (((double) pointF.y) - (Math.sin(d11) * d12)));
    }

    public void add(BlockData blockData) {
        this.mBlockDataList.add(blockData);
    }

    public void clear() {
        init();
    }

    public void clearResult() {
        this.mBlockDataList = new ArrayList<>();
        this.mTableDataList = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ArrayList<BlockData> getBlockDataList() {
        return this.mBlockDataList;
    }

    public ProcessInfo getProcessInfo() {
        return this.mProcessInfo;
    }

    public ArrayList<TableData> getTableDataList() {
        return this.mTableDataList;
    }

    public String getText() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<BlockData> it = this.mBlockDataList.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getText());
            sb2.append("\n\n");
        }
        return new String(sb2).trim();
    }

    public Point[] getTextRect() {
        Log.w(TAG, "OCRResult.getTextRect() was deprecated. Use getUnionRect() instead!");
        return getUnionRect();
    }

    public Point[] getUnionRect() {
        Point[] pointArrCreateInitialRect = OCRResultUtils.createInitialRect();
        Iterator<BlockData> it = this.mBlockDataList.iterator();
        while (it.hasNext()) {
            OCRResultUtils.unionRect(pointArrCreateInitialRect, it.next().getUnionRect());
        }
        return pointArrCreateInitialRect;
    }

    public boolean logInfo() {
        Log.i(TAG, "=====================================================================");
        Log.i(TAG, "Is Handwritten = " + this.mProcessInfo.isHandwrittenResult());
        Log.i(TAG, "Engine Version(SOCR) = " + this.mProcessInfo.getEngineVersion(true));
        Log.i(TAG, "Engine Version(MOCR) = " + this.mProcessInfo.getEngineVersion(false));
        Log.i(TAG, "---------------------------------------------------------------------");
        printRect(getUnionRect(), "OCRResult[mUnionRect]", String.format(" contains %d Blocks", Integer.valueOf(this.mBlockDataList.size())));
        Log.i(TAG, "OCRResult::Text:");
        Iterator<BlockData> it = this.mBlockDataList.iterator();
        while (it.hasNext()) {
            if (!it.next().logInfo()) {
                return false;
            }
        }
        return true;
    }

    public boolean offset(int i11, int i12) {
        Iterator<BlockData> it = this.mBlockDataList.iterator();
        while (it.hasNext()) {
            if (!it.next().offset(i11, i12)) {
                return false;
            }
        }
        return true;
    }

    public boolean scale(float f11) {
        Iterator<BlockData> it = this.mBlockDataList.iterator();
        while (it.hasNext()) {
            if (!it.next().scale(f11)) {
                return false;
            }
        }
        return true;
    }

    public void setBlockDataList(ArrayList<BlockData> arrayList) {
        this.mBlockDataList.addAll(arrayList);
    }

    public void setTableDataList(ArrayList<TableData> arrayList) {
        this.mTableDataList.addAll(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        ArrayList<BlockData> arrayList = this.mBlockDataList;
        if (arrayList != null) {
            parcel.writeTypedList(arrayList);
        }
        ArrayList<TableData> arrayList2 = this.mTableDataList;
        if (arrayList2 != null) {
            parcel.writeTypedList(arrayList2);
        }
        parcel.writeTypedObject(this.mProcessInfo, i11);
    }

    public static class CharData extends AbsData {
        public static final Parcelable.Creator<CharData> CREATOR = new Parcelable.Creator<CharData>() { // from class: com.samsung.android.sdk.ocr.OCRResult.CharData.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CharData createFromParcel(Parcel parcel) {
                return new CharData(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CharData[] newArray(int i11) {
                return new CharData[i11];
            }
        };
        private String mText;

        public CharData() {
            this.mText = "";
        }

        public void clear() {
            this.mText = "";
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ float getAngle() {
            return super.getAngle();
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ PointF getCenter() {
            return super.getCenter();
        }

        public final String getText() {
            return this.mText;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean offset(int i11, int i12) {
            return super.offset(i11, i12);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean rotate(float f11, PointF pointF) {
            return super.rotate(f11, pointF);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean scale(float f11) {
            return super.scale(f11);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setAngle(float f11) {
            super.setAngle(f11);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setRect(Point[] pointArr) {
            super.setRect(pointArr);
        }

        public void setText(String str) {
            this.mText = str;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            Log.i(OCRResult.TAG, "writeToParcel: CharData");
            super.writeToParcel(parcel, i11);
            parcel.writeString(this.mText);
        }

        public CharData(Parcel parcel) {
            super(parcel);
            this.mText = "";
            this.mText = parcel.readString();
        }
    }

    public static class TableCellData extends AbsData {
        public static final Parcelable.Creator<TableCellData> CREATOR = new Parcelable.Creator<TableCellData>() { // from class: com.samsung.android.sdk.ocr.OCRResult.TableCellData.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TableCellData createFromParcel(Parcel parcel) {
                return new TableCellData(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TableCellData[] newArray(int i11) {
                return new TableCellData[i11];
            }
        };
        private Point[] mCellRect;
        private String mCellText;

        public TableCellData() {
            this.mCellText = "";
        }

        public void clear() {
            this.mCellText = "";
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ float getAngle() {
            return super.getAngle();
        }

        public final Point[] getCellRect() {
            Point[] pointArr = this.mCellRect;
            if (pointArr != null) {
                return pointArr;
            }
            Log.e(OCRResult.TAG, "[getCellRect] mCellRect is null, so set zero-length array");
            return new Point[0];
        }

        public final String getCellText() {
            return this.mCellText;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ PointF getCenter() {
            return super.getCenter();
        }

        public boolean logInfo() {
            Point[] rect = getRect();
            Locale locale = Locale.ENGLISH;
            OCRResult.printRect(rect, "OCRResult::Cell[mRect]", AbstractC8471a.m17546g(this.mCellText.length(), " contains ", " Characters"));
            return true;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean offset(int i11, int i12) {
            return super.offset(i11, i12);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean rotate(float f11, PointF pointF) {
            return super.rotate(f11, pointF);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean scale(float f11) {
            return super.scale(f11);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setAngle(float f11) {
            super.setAngle(f11);
        }

        public void setCellRect(Point[] pointArr) {
            if (pointArr != null) {
                this.mCellRect = pointArr;
            } else {
                Log.e(OCRResult.TAG, "[setCellRect] rect is null.");
                this.mCellRect = null;
            }
        }

        public void setCellText(String str) {
            this.mCellText = str;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setRect(Point[] pointArr) {
            super.setRect(pointArr);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            Log.i(OCRResult.TAG, "writeToParcel: TableCellData");
            super.writeToParcel(parcel, i11);
            parcel.writeString(this.mCellText);
        }

        public TableCellData(Parcel parcel) {
            super(parcel);
            this.mCellText = "";
            this.mCellText = parcel.readString();
        }
    }

    public void add(TableData tableData) {
        this.mTableDataList.add(tableData);
    }

    public static class AbsData implements Parcelable {
        public static final Parcelable.Creator<AbsData> CREATOR = new Parcelable.Creator<AbsData>() { // from class: com.samsung.android.sdk.ocr.OCRResult.AbsData.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AbsData createFromParcel(Parcel parcel) {
                return new AbsData(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AbsData[] newArray(int i11) {
                return new AbsData[i11];
            }
        };
        protected float mAngle;
        protected Point[] mRect;

        public AbsData() {
            this.mRect = new Point[4];
            this.mAngle = 0.0f;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public float getAngle() {
            return this.mAngle;
        }

        public PointF getCenter() {
            Point[] pointArr = this.mRect;
            int length = pointArr.length;
            if (length <= 0) {
                throw new UnsupportedOperationException("mRect should not be defined to calculate center");
            }
            int i11 = 0;
            int i12 = 0;
            for (Point point : pointArr) {
                i11 += point.x;
                i12 += point.y;
            }
            float f11 = length;
            return new PointF(i11 / f11, i12 / f11);
        }

        public final float[] getLines() {
            Point[] pointArr = this.mRect;
            Point point = pointArr[0];
            int i11 = point.x;
            int i12 = point.y;
            Point point2 = pointArr[1];
            int i13 = point2.x;
            int i14 = point2.y;
            Point point3 = pointArr[2];
            int i15 = point3.x;
            int i16 = point3.y;
            Point point4 = pointArr[3];
            int i17 = point4.x;
            int i18 = point4.y;
            return new float[]{i11, i12, i13, i14, i13, i14, i15, i16, i15, i16, i17, i18, i17, i18, i11, i12};
        }

        public Point[] getRect() {
            return this.mRect;
        }

        public boolean offset(int i11, int i12) {
            Point[] pointArr = this.mRect;
            if (pointArr.length <= 0) {
                return false;
            }
            for (Point point : pointArr) {
                point.offset(i11, i12);
            }
            return true;
        }

        public boolean rotate(float f11, PointF pointF) {
            this.mAngle += f11;
            this.mRect = OCRResult.getRotatedCorner(this.mRect, f11, pointF);
            return true;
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

        public void setRect(Point[] pointArr) {
            this.mRect = pointArr;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            Log.i(OCRResult.TAG, "writeIntArray");
            Point[] pointArr = this.mRect;
            Point point = pointArr[0];
            int i12 = point.x;
            int i13 = point.y;
            Point point2 = pointArr[1];
            int i14 = point2.x;
            int i15 = point2.y;
            Point point3 = pointArr[2];
            int i16 = point3.x;
            int i17 = point3.y;
            Point point4 = pointArr[3];
            parcel.writeIntArray(new int[]{i12, i13, i14, i15, i16, i17, point4.x, point4.y});
            parcel.writeFloat(this.mAngle);
        }

        public AbsData(Parcel parcel) {
            this.mRect = new Point[4];
            this.mAngle = 0.0f;
            int[] iArr = new int[8];
            Log.i(OCRResult.TAG, "readIntArray");
            parcel.readIntArray(iArr);
            this.mRect[0] = new Point(iArr[0], iArr[1]);
            this.mRect[1] = new Point(iArr[2], iArr[3]);
            this.mRect[2] = new Point(iArr[4], iArr[5]);
            this.mRect[3] = new Point(iArr[6], iArr[7]);
            this.mAngle = parcel.readFloat();
        }
    }

    public static class LineData extends AbsData {
        public static final Parcelable.Creator<LineData> CREATOR = new Parcelable.Creator<LineData>() { // from class: com.samsung.android.sdk.ocr.OCRResult.LineData.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LineData createFromParcel(Parcel parcel) {
                return new LineData(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LineData[] newArray(int i11) {
                return new LineData[i11];
            }
        };
        private boolean mIsCurved;
        private final ArrayList<WordData> mWordDataList;

        public LineData() {
            this.mIsCurved = false;
            this.mWordDataList = new ArrayList<>();
        }

        public void add(WordData wordData) {
            this.mWordDataList.add(wordData);
        }

        public void clear() {
            this.mWordDataList.clear();
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ float getAngle() {
            return super.getAngle();
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ PointF getCenter() {
            return super.getCenter();
        }

        public final String getText() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<WordData> it = this.mWordDataList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getText());
                sb2.append(" ");
            }
            return sb2.toString().trim();
        }

        public ArrayList<WordData> getWordDataList() {
            return this.mWordDataList;
        }

        public boolean isCurved() {
            return this.mIsCurved;
        }

        public boolean logInfo() {
            Log.i(OCRResult.TAG, "------------------------------------------------------------------");
            OCRResult.printRect(super.getRect(), "OCRResult::Line[mRect]", String.format(" contains %d Words", Integer.valueOf(this.mWordDataList.size())));
            Iterator<WordData> it = this.mWordDataList.iterator();
            while (it.hasNext()) {
                if (!it.next().logInfo()) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public boolean offset(int i11, int i12) {
            super.offset(i11, i12);
            Iterator<WordData> it = this.mWordDataList.iterator();
            while (it.hasNext()) {
                if (!it.next().offset(i11, i12)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public boolean rotate(float f11, PointF pointF) {
            super.rotate(f11, pointF);
            Iterator<WordData> it = this.mWordDataList.iterator();
            while (it.hasNext()) {
                if (!it.next().rotate(f11, pointF)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public boolean scale(float f11) {
            super.scale(f11);
            Iterator<WordData> it = this.mWordDataList.iterator();
            while (it.hasNext()) {
                if (!it.next().scale(f11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setAngle(float f11) {
            super.setAngle(f11);
        }

        public void setCurved(boolean z9) {
            this.mIsCurved = z9;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setRect(Point[] pointArr) {
            super.setRect(pointArr);
        }

        public void setWordDataList(ArrayList<WordData> arrayList) {
            this.mWordDataList.addAll(arrayList);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            Log.i(OCRResult.TAG, "writeToParcel: LineData");
            super.writeToParcel(parcel, i11);
            ArrayList<WordData> arrayList = this.mWordDataList;
            if (arrayList != null) {
                parcel.writeTypedList(arrayList);
            }
        }

        public LineData(Parcel parcel) {
            super(parcel);
            this.mIsCurved = false;
            ArrayList<WordData> arrayList = new ArrayList<>();
            this.mWordDataList = arrayList;
            parcel.readTypedList(arrayList, WordData.CREATOR);
        }
    }

    public static class TableData extends AbsData {
        public static final Parcelable.Creator<TableData> CREATOR = new Parcelable.Creator<TableData>() { // from class: com.samsung.android.sdk.ocr.OCRResult.TableData.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TableData createFromParcel(Parcel parcel) {
                return new TableData(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TableData[] newArray(int i11) {
                return new TableData[i11];
            }
        };
        private final ArrayList<TableRowData> mRowDataList;
        private Point[] mTableRect;

        public TableData() {
            this.mTableRect = null;
            this.mRowDataList = new ArrayList<>();
        }

        public void add(TableRowData tableRowData) {
            this.mRowDataList.add(tableRowData);
        }

        public void clear() {
            this.mTableRect = null;
            this.mRowDataList.clear();
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ float getAngle() {
            return super.getAngle();
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ PointF getCenter() {
            return super.getCenter();
        }

        public ArrayList<TableRowData> getRowDataList() {
            return this.mRowDataList;
        }

        public Point[] getTableRect() {
            Point[] pointArr = this.mTableRect;
            if (pointArr != null) {
                return pointArr;
            }
            Log.e(OCRResult.TAG, "[getTableRect] mTableRect is null! Return zero-length array.");
            return new Point[0];
        }

        public String getText() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<TableRowData> it = this.mRowDataList.iterator();
            while (it.hasNext()) {
                Iterator<TableCellData> it2 = it.next().getCellDataList().iterator();
                while (it2.hasNext()) {
                    sb2.append(it2.next().getCellText());
                    sb2.append("\n");
                }
            }
            return new String(sb2).trim();
        }

        public boolean logInfo() {
            Log.i(OCRResult.TAG, "------------------------------------------------------------------");
            Point[] rect = getRect();
            Locale locale = Locale.ENGLISH;
            OCRResult.printRect(rect, "OCRResult::Table[mRect]", AbstractC8471a.m17546g(this.mRowDataList.size(), " contains ", " Rows"));
            Iterator<TableRowData> it = this.mRowDataList.iterator();
            while (it.hasNext()) {
                Iterator<TableCellData> it2 = it.next().getCellDataList().iterator();
                while (it2.hasNext()) {
                    if (!it2.next().logInfo()) {
                        return false;
                    }
                }
            }
            return true;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean offset(int i11, int i12) {
            return super.offset(i11, i12);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean rotate(float f11, PointF pointF) {
            return super.rotate(f11, pointF);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean scale(float f11) {
            return super.scale(f11);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setAngle(float f11) {
            super.setAngle(f11);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setRect(Point[] pointArr) {
            super.setRect(pointArr);
        }

        public void setRowDataList(ArrayList<TableRowData> arrayList) {
            this.mRowDataList.addAll(arrayList);
        }

        public void setTableRect(Point[] pointArr) {
            this.mTableRect = pointArr;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            Log.i(OCRResult.TAG, "writeToParcel: LineData");
            super.writeToParcel(parcel, i11);
            ArrayList<TableRowData> arrayList = this.mRowDataList;
            if (arrayList != null) {
                parcel.writeTypedList(arrayList);
            }
        }

        public TableData(Parcel parcel) {
            super(parcel);
            this.mTableRect = null;
            ArrayList<TableRowData> arrayList = new ArrayList<>();
            this.mRowDataList = arrayList;
            parcel.readTypedList(arrayList, TableRowData.CREATOR);
        }
    }

    public static class TableRowData extends AbsData {
        public static final Parcelable.Creator<TableRowData> CREATOR = new Parcelable.Creator<TableRowData>() { // from class: com.samsung.android.sdk.ocr.OCRResult.TableRowData.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TableRowData createFromParcel(Parcel parcel) {
                return new TableRowData(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TableRowData[] newArray(int i11) {
                return new TableRowData[i11];
            }
        };
        private ArrayList<TableCellData> mCellDataList;

        public TableRowData() {
            this.mCellDataList = null;
            this.mCellDataList = new ArrayList<>();
        }

        public void add(TableCellData tableCellData) {
            this.mCellDataList.add(tableCellData);
        }

        public void clear() {
            this.mCellDataList.clear();
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ float getAngle() {
            return super.getAngle();
        }

        public ArrayList<TableCellData> getCellDataList() {
            return this.mCellDataList;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ PointF getCenter() {
            return super.getCenter();
        }

        public String getText() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<TableCellData> it = this.mCellDataList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getCellText());
                sb2.append("\n");
            }
            return new String(sb2).trim();
        }

        public boolean logInfo() {
            Log.i(OCRResult.TAG, "------------------------------------------------------------------");
            Point[] rect = getRect();
            Locale locale = Locale.ENGLISH;
            OCRResult.printRect(rect, "OCRResult::TableRow[mRect]", AbstractC8471a.m17546g(this.mCellDataList.size(), " contains ", " Cells"));
            Iterator<TableCellData> it = this.mCellDataList.iterator();
            while (it.hasNext()) {
                if (!it.next().logInfo()) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean offset(int i11, int i12) {
            return super.offset(i11, i12);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean rotate(float f11, PointF pointF) {
            return super.rotate(f11, pointF);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean scale(float f11) {
            return super.scale(f11);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setAngle(float f11) {
            super.setAngle(f11);
        }

        public void setCellDataList(ArrayList<TableCellData> arrayList) {
            this.mCellDataList.addAll(arrayList);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setRect(Point[] pointArr) {
            super.setRect(pointArr);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            Log.i(OCRResult.TAG, "writeToParcel: LineData");
            super.writeToParcel(parcel, i11);
            ArrayList<TableCellData> arrayList = this.mCellDataList;
            if (arrayList != null) {
                parcel.writeTypedList(arrayList);
            }
        }

        public TableRowData(Parcel parcel) {
            super(parcel);
            this.mCellDataList = null;
            ArrayList<TableCellData> arrayList = new ArrayList<>();
            this.mCellDataList = arrayList;
            parcel.readTypedList(arrayList, TableCellData.CREATOR);
        }
    }

    public static class WordData extends AbsData {
        public static final Parcelable.Creator<WordData> CREATOR = new Parcelable.Creator<WordData>() { // from class: com.samsung.android.sdk.ocr.OCRResult.WordData.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public WordData createFromParcel(Parcel parcel) {
                return new WordData(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public WordData[] newArray(int i11) {
                return new WordData[i11];
            }
        };
        private final ArrayList<CharData> mCharDataList;
        private Point[] mPoly;

        public WordData() {
            this.mPoly = null;
            this.mCharDataList = new ArrayList<>();
        }

        private void setPolyWithRect() {
            Point[] pointArr = this.mRect;
            if (pointArr != null && pointArr.length > 0) {
                if (pointArr[0] != null) {
                    this.mPoly = new Point[pointArr.length];
                    for (int i11 = 0; i11 < this.mRect.length; i11++) {
                        Point[] pointArr2 = this.mPoly;
                        Point point = this.mRect[i11];
                        pointArr2[i11] = new Point(point.x, point.y);
                    }
                    return;
                }
            }
            Log.w(OCRResult.TAG, "mRect is null or zero-length or its elements are null!");
        }

        public void add(CharData charData) {
            this.mCharDataList.add(charData);
        }

        public void clear() {
            this.mCharDataList.clear();
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ float getAngle() {
            return super.getAngle();
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ PointF getCenter() {
            return super.getCenter();
        }

        public ArrayList<CharData> getCharDataList() {
            return this.mCharDataList;
        }

        public final Point[] getPoly() {
            if (this.mPoly == null) {
                Log.i(OCRResult.TAG, "mPoly is null, so set poly with rect");
                setPolyWithRect();
            }
            return this.mPoly;
        }

        public final String getText() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<CharData> it = this.mCharDataList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getText());
            }
            return sb2.toString().trim();
        }

        public boolean logInfo() {
            OCRResult.printRect(super.getRect(), "OCRResult::Word[mRect]", String.format(" contains %d Characters", Integer.valueOf(this.mCharDataList.size())));
            return true;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean offset(int i11, int i12) {
            return super.offset(i11, i12);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean rotate(float f11, PointF pointF) {
            return super.rotate(f11, pointF);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean scale(float f11) {
            return super.scale(f11);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setAngle(float f11) {
            super.setAngle(f11);
        }

        public void setCharDataList(ArrayList<CharData> arrayList) {
            this.mCharDataList.addAll(arrayList);
        }

        public void setPoly(Point[] pointArr) {
            if (pointArr == null || pointArr.length <= 0) {
                Log.w(OCRResult.TAG, "setPoly : poly is null or zero-length");
            } else {
                this.mPoly = pointArr;
            }
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setRect(Point[] pointArr) {
            super.setRect(pointArr);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            Log.i(OCRResult.TAG, "writeToParcel: WordData");
            super.writeToParcel(parcel, i11);
            ArrayList<CharData> arrayList = this.mCharDataList;
            if (arrayList != null) {
                parcel.writeTypedList(arrayList);
            }
        }

        public WordData(Parcel parcel) {
            super(parcel);
            this.mPoly = null;
            ArrayList<CharData> arrayList = new ArrayList<>();
            this.mCharDataList = arrayList;
            parcel.readTypedList(arrayList, CharData.CREATOR);
        }
    }

    public static class BlockData extends AbsData {
        public static final Parcelable.Creator<BlockData> CREATOR = new Parcelable.Creator<BlockData>() { // from class: com.samsung.android.sdk.ocr.OCRResult.BlockData.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BlockData createFromParcel(Parcel parcel) {
                return new BlockData(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BlockData[] newArray(int i11) {
                return new BlockData[i11];
            }
        };
        private int mIsTabular;
        private final ArrayList<LineData> mLineDataList;

        public BlockData(Parcel parcel) {
            super(parcel);
            this.mIsTabular = 0;
            ArrayList<LineData> arrayList = new ArrayList<>();
            this.mLineDataList = arrayList;
            parcel.readTypedList(arrayList, LineData.CREATOR);
        }

        public void add(LineData lineData) {
            this.mLineDataList.add(lineData);
        }

        public void clear() {
            this.mLineDataList.clear();
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ float getAngle() {
            return super.getAngle();
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ PointF getCenter() {
            return super.getCenter();
        }

        public ArrayList<LineData> getLineDataList() {
            return this.mLineDataList;
        }

        public String getText() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<LineData> it = this.mLineDataList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getText());
                sb2.append("\n");
            }
            return new String(sb2).trim();
        }

        public Point[] getTextRect() {
            Log.w(OCRResult.TAG, "BlockData.getTextRect() was deprecated. Use getUnionRect() instead!");
            return getUnionRect();
        }

        public Point[] getUnionRect() {
            Point[] pointArrCreateInitialRect = OCRResultUtils.createInitialRect();
            Iterator<LineData> it = this.mLineDataList.iterator();
            while (it.hasNext()) {
                OCRResultUtils.unionRect(pointArrCreateInitialRect, it.next().getRect());
            }
            return pointArrCreateInitialRect;
        }

        public int isTabular() {
            return this.mIsTabular;
        }

        public boolean logInfo() {
            Log.i(OCRResult.TAG, "=====================================================================");
            OCRResult.printRect(getUnionRect(), "OCRResult::Block[mUnionRect]", String.format(" contains %d Lines", Integer.valueOf(this.mLineDataList.size())));
            OCRResult.printRect(super.getRect(), "OCRResult::Block[mRect]", String.format(" contains %d Lines", Integer.valueOf(this.mLineDataList.size())));
            Log.i(OCRResult.TAG, "OCRResult::BlockData Text:");
            Iterator<LineData> it = this.mLineDataList.iterator();
            while (it.hasNext()) {
                if (!it.next().logInfo()) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public boolean offset(int i11, int i12) {
            super.offset(i11, i12);
            Iterator<LineData> it = this.mLineDataList.iterator();
            while (it.hasNext()) {
                if (!it.next().offset(i11, i12)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ boolean rotate(float f11, PointF pointF) {
            return super.rotate(f11, pointF);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public boolean scale(float f11) {
            super.scale(f11);
            Iterator<LineData> it = this.mLineDataList.iterator();
            while (it.hasNext()) {
                if (!it.next().scale(f11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setAngle(float f11) {
            super.setAngle(f11);
        }

        public void setLineDataList(ArrayList<LineData> arrayList) {
            this.mLineDataList.addAll(arrayList);
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData
        public /* bridge */ /* synthetic */ void setRect(Point[] pointArr) {
            super.setRect(pointArr);
        }

        public void setTabular(int i11) {
            this.mIsTabular = i11;
        }

        @Override // com.samsung.android.sdk.ocr.OCRResult.AbsData, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            Log.i(OCRResult.TAG, "writeToParcel: BlockData");
            super.writeToParcel(parcel, i11);
            ArrayList<LineData> arrayList = this.mLineDataList;
            if (arrayList != null) {
                parcel.writeTypedList(arrayList);
            }
        }

        public BlockData() {
            this.mIsTabular = 0;
            this.mLineDataList = new ArrayList<>();
        }
    }

    public OCRResult(Parcel parcel) {
        this.mBlockDataList = null;
        this.mTableDataList = null;
        this.mProcessInfo = null;
        ArrayList<BlockData> arrayList = new ArrayList<>();
        this.mBlockDataList = arrayList;
        parcel.readTypedList(arrayList, BlockData.CREATOR);
        ArrayList<TableData> arrayList2 = new ArrayList<>();
        this.mTableDataList = arrayList2;
        parcel.readTypedList(arrayList2, TableData.CREATOR);
        this.mProcessInfo = new ProcessInfo();
        this.mProcessInfo = (ProcessInfo) parcel.readTypedObject(ProcessInfo.CREATOR);
    }
}
