package com.samsung.android.app.smartcapture.solution.solutionadapter.table.pipeline;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.TableCell;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCR;
import com.samsung.android.ocr.MOCROptions;
import com.samsung.android.ocr.MOCRResult;
import im.C5685a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/pipeline/MocrTableDetector;", "", "<init>", "()V", "MocrCell", "MocrTable", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MocrTableDetector {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f17544c = 0;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f17545a;

    /* JADX INFO: renamed from: b */
    public volatile MOCR f17546b;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/pipeline/MocrTableDetector$Companion;", "", "<init>", "()V", "TAG", "", "MIN_INPUT_SIZE", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/pipeline/MocrTableDetector$MocrCell;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class MocrCell {

        /* JADX INFO: renamed from: a */
        public final Rect f17547a;

        /* JADX INFO: renamed from: b */
        public final int f17548b;

        /* JADX INFO: renamed from: c */
        public final int f17549c;

        /* JADX INFO: renamed from: d */
        public final int f17550d;

        /* JADX INFO: renamed from: e */
        public final int f17551e;

        /* JADX INFO: renamed from: f */
        public final String f17552f;

        public MocrCell(Rect rect, int i11, int i12, int i13, int i14, String str) {
            this.f17547a = rect;
            this.f17548b = i11;
            this.f17549c = i12;
            this.f17550d = i13;
            this.f17551e = i14;
            this.f17552f = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MocrCell)) {
                return false;
            }
            MocrCell mocrCell = (MocrCell) obj;
            return AbstractC6405j.m14274b(this.f17547a, mocrCell.f17547a) && this.f17548b == mocrCell.f17548b && this.f17549c == mocrCell.f17549c && this.f17550d == mocrCell.f17550d && this.f17551e == mocrCell.f17551e && AbstractC6405j.m14274b(this.f17552f, mocrCell.f17552f);
        }

        public final int hashCode() {
            return this.f17552f.hashCode() + AbstractC2834b.m8485b(this.f17551e, AbstractC2834b.m8485b(this.f17550d, AbstractC2834b.m8485b(this.f17549c, AbstractC2834b.m8485b(this.f17548b, this.f17547a.hashCode() * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MocrCell(rect=");
            sb2.append(this.f17547a);
            sb2.append(", rowIndex=");
            sb2.append(this.f17548b);
            sb2.append(", columnIndex=");
            AbstractC6317a.m14178v(sb2, this.f17549c, ", rowSpan=", this.f17550d, ", columnSpan=");
            sb2.append(this.f17551e);
            sb2.append(", engineText=");
            sb2.append(this.f17552f);
            sb2.append(")");
            return sb2.toString();
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/pipeline/MocrTableDetector$MocrTable;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class MocrTable {

        /* JADX INFO: renamed from: a */
        public final Rect f17553a;

        /* JADX INFO: renamed from: b */
        public final int f17554b;

        /* JADX INFO: renamed from: c */
        public final int f17555c;

        /* JADX INFO: renamed from: d */
        public final ArrayList f17556d;

        public MocrTable(Rect rect, int i11, int i12, ArrayList arrayList) {
            this.f17553a = rect;
            this.f17554b = i11;
            this.f17555c = i12;
            this.f17556d = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MocrTable)) {
                return false;
            }
            MocrTable mocrTable = (MocrTable) obj;
            return this.f17553a.equals(mocrTable.f17553a) && this.f17554b == mocrTable.f17554b && this.f17555c == mocrTable.f17555c && this.f17556d.equals(mocrTable.f17556d);
        }

        public final int hashCode() {
            return this.f17556d.hashCode() + AbstractC2834b.m8485b(this.f17555c, AbstractC2834b.m8485b(this.f17554b, this.f17553a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            return "MocrTable(rect=" + this.f17553a + ", rowCount=" + this.f17554b + ", columnCount=" + this.f17555c + ", cells=" + this.f17556d + ")";
        }
    }

    static {
        new Companion(0);
    }

    public MocrTableDetector() {
        Logger.f13199a.getClass();
        this.f17545a = Logger.Companion.m6513b("MocrTableDetector");
    }

    /* JADX INFO: renamed from: a */
    public static Rect m8248a(Point[] pointArr) {
        if (pointArr == null || pointArr.length == 0) {
            return new Rect();
        }
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        int i14 = Integer.MAX_VALUE;
        for (Point point : pointArr) {
            int i15 = point.x;
            if (i15 < i14) {
                i14 = i15;
            }
            int i16 = point.y;
            if (i16 < i12) {
                i12 = i16;
            }
            if (i15 > i11) {
                i11 = i15;
            }
            if (i16 > i13) {
                i13 = i16;
            }
        }
        return new Rect(i14, i12, i11, i13);
    }

    /* JADX INFO: renamed from: b */
    public static float m8249b(Point[] pointArr) {
        Rect rectM8248a = m8248a(pointArr);
        return (rectM8248a.left + rectM8248a.right) / 2.0f;
    }

    /* JADX INFO: renamed from: c */
    public static float m8250c(Point[] pointArr) {
        Rect rectM8248a = m8248a(pointArr);
        return (rectM8248a.top + rectM8248a.bottom) / 2.0f;
    }

    /* JADX INFO: renamed from: d */
    public final List m8251d(Bitmap bitmap) {
        Object objM20541a;
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        C7339v c7339v = C7339v.f30921a;
        LoggerBase loggerBase = this.f17545a;
        if (iMin < 10) {
            loggerBase.mo6511c(AbstractC6317a.m14167k("skip MOCR for bitmap ", "x", ": smaller than 10 px", bitmap.getWidth(), bitmap.getHeight()), new Object[0]);
            return c7339v;
        }
        try {
            objM20541a = m8252e(bitmap);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            loggerBase.mo6510b(AbstractC2834b.m8492i("MOCR table detection failed: ", thM14262a.getMessage()), new Object[0]);
        }
        Object obj = c7339v;
        if (!(objM20541a instanceof C6864m)) {
            obj = objM20541a;
        }
        List<MocrTable> list = (List) obj;
        int size = list.size();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        StringBuilder sbM8502s = AbstractC2834b.m8502s("MOCR returned ", " table(s) for bitmap ", "x", size, width);
        sbM8502s.append(height);
        loggerBase.mo6511c(sbM8502s.toString(), new Object[0]);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        for (MocrTable mocrTable : list) {
            ArrayList<MocrCell> arrayList2 = mocrTable.f17556d;
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
            for (MocrCell mocrCell : arrayList2) {
                arrayList3.add(new TableCell(mocrCell.f17547a, mocrCell.f17548b, mocrCell.f17549c, null, mocrCell.f17552f, mocrCell.f17550d, mocrCell.f17551e, 8));
            }
            arrayList.add(new TableRegion(mocrTable.f17553a, new TableStructure(arrayList3, mocrTable.f17554b, mocrTable.f17555c)));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:184:0x04b5 A[SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final List m8252e(Bitmap bitmap) {
        MOCR mocr;
        int i11;
        Object objM20541a;
        MocrTable mocrTable;
        MOCRResult.Table[] tableArr;
        int size;
        int i12;
        int i13;
        MOCRResult.Table[] tableArr2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i14;
        MocrTable mocrTable2;
        int i15;
        MOCRResult.TableCell[] tableCellArr;
        synchronized (this) {
            try {
                mocr = this.f17546b;
                i11 = 0;
                if (mocr == null) {
                    try {
                        MOCR mocr2 = MOCR.getInstance(new MOCROptions.Builder().setDetectTables(true).build());
                        mocr2.initialize(1001);
                        this.f17546b = mocr2;
                        objM20541a = mocr2;
                    } catch (Throwable th2) {
                        objM20541a = AbstractC11267qe.m20541a(th2);
                    }
                    Throwable thM14262a = Result.m14262a(objM20541a);
                    if (thM14262a != null) {
                        this.f17545a.mo6510b("MOCR init failed: " + thM14262a.getMessage(), new Object[0]);
                    }
                    boolean z9 = objM20541a instanceof C6864m;
                    Object obj = objM20541a;
                    if (z9) {
                        obj = null;
                    }
                    mocr = (MOCR) obj;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (mocr == null) {
            return C7339v.f30921a;
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCopy = config == config2 ? bitmap : bitmap.copy(config2, false);
        MOCRResult.Page page = new MOCRResult.Page();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iProcess_ARGB_bmp = mocr.process_ARGB_bmp(bitmapCopy, page);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        MOCRResult.Table[] tableArr3 = page.tables;
        this.f17545a.mo6511c("MOCR table detection took " + jCurrentTimeMillis2 + "ms, status=" + iProcess_ARGB_bmp + ", tables=" + (tableArr3 != null ? tableArr3.length : 0), new Object[0]);
        if (tableArr3 == null) {
            return C7339v.f30921a;
        }
        ArrayList arrayList3 = new ArrayList();
        int length = tableArr3.length;
        int i16 = 0;
        while (i16 < length) {
            MOCRResult.Table table = tableArr3[i16];
            AbstractC6405j.m14275c(table);
            List list = C7339v.f30921a;
            MOCRResult.TableRow[] tableRowArr = table.rows;
            ArrayList arrayList4 = new ArrayList();
            if (tableRowArr == null || tableRowArr.length == 0) {
                mocrTable = null;
                MOCRResult.TableCell[] tableCellArr2 = table.cells;
                ArrayList arrayListM15704u = tableCellArr2 != null ? AbstractC7329l.m15704u(tableCellArr2) : null;
                if (arrayListM15704u != null) {
                    list = arrayListM15704u;
                }
                if (list.isEmpty()) {
                    tableArr = tableArr3;
                } else {
                    ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList5.add(Integer.valueOf(m8248a(((MOCRResult.TableCell) it.next()).cellRect).height()));
                    }
                    List listM15753o0 = AbstractC7332o.m15753o0(arrayList5);
                    float fMax = Math.max(1.0f, ((Number) listM15753o0.get(listM15753o0.size() / 2)).floatValue() * 0.6f);
                    ArrayList arrayList6 = new ArrayList();
                    for (MOCRResult.TableCell tableCell : AbstractC7332o.m15754p0(list, new MocrTableDetector$clusterRows$$inlined$sortedBy$1())) {
                        List list2 = (List) AbstractC7332o.m15730R(arrayList6);
                        if (list2 != null) {
                            arrayList = arrayList6;
                            double dM8250c = m8250c(tableCell.cellRect);
                            tableArr2 = tableArr3;
                            ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(list2, 10));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList7.add(Float.valueOf(m8250c(((MOCRResult.TableCell) it2.next()).cellRect)));
                            }
                            if (dM8250c - AbstractC7332o.m15767y(arrayList7) <= fMax) {
                                list2.add(tableCell);
                                arrayList2 = arrayList;
                            }
                            arrayList6 = arrayList2;
                            tableArr3 = tableArr2;
                        } else {
                            tableArr2 = tableArr3;
                            arrayList = arrayList6;
                        }
                        arrayList2 = arrayList;
                        arrayList2.add(AbstractC7333p.m15782l(tableCell));
                        arrayList6 = arrayList2;
                        tableArr3 = tableArr2;
                    }
                    tableArr = tableArr3;
                    ArrayList arrayList8 = arrayList6;
                    ArrayList arrayList9 = new ArrayList(AbstractC7333p.m15774d(arrayList8, 10));
                    Iterator it3 = arrayList8.iterator();
                    while (it3.hasNext()) {
                        arrayList9.add(AbstractC7332o.m15754p0((List) it3.next(), new MocrTableDetector$clusterRows$lambda$3$$inlined$sortedBy$1()));
                    }
                    ArrayList arrayList10 = new ArrayList(AbstractC7333p.m15774d(list, 10));
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList10.add(Integer.valueOf(m8248a(((MOCRResult.TableCell) it4.next()).cellRect).width()));
                    }
                    List listM15753o1 = AbstractC7332o.m15753o0(arrayList10);
                    float fMax2 = Math.max(1.0f, ((Number) listM15753o1.get(listM15753o1.size() / 2)).floatValue() * 0.5f);
                    ArrayList arrayList11 = new ArrayList(AbstractC7333p.m15774d(list, 10));
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        arrayList11.add(Float.valueOf(m8249b(((MOCRResult.TableCell) it5.next()).cellRect)));
                    }
                    List listM15753o2 = AbstractC7332o.m15753o0(arrayList11);
                    ArrayList arrayList12 = new ArrayList();
                    Iterator it6 = listM15753o2.iterator();
                    while (it6.hasNext()) {
                        float fFloatValue = ((Number) it6.next()).floatValue();
                        List list3 = (List) AbstractC7332o.m15730R(arrayList12);
                        if (list3 == null || fFloatValue - ((Number) AbstractC7332o.m15729Q(list3)).floatValue() > fMax2) {
                            arrayList12.add(AbstractC7333p.m15782l(Float.valueOf(fFloatValue)));
                        } else {
                            list3.add(Float.valueOf(fFloatValue));
                        }
                    }
                    ArrayList arrayList13 = new ArrayList(AbstractC7333p.m15774d(arrayList12, 10));
                    Iterator it7 = arrayList12.iterator();
                    while (it7.hasNext()) {
                        arrayList13.add(Float.valueOf((float) AbstractC7332o.m15767y((List) it7.next())));
                    }
                    int size2 = arrayList13.size();
                    int i17 = 0;
                    for (Object obj2 : arrayList9) {
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            AbstractC7333p.m15785o();
                            throw null;
                        }
                        for (MOCRResult.TableCell tableCell2 : (List) obj2) {
                            int i19 = tableCell2.rowSpan;
                            int i21 = i19 < 1 ? 1 : i19;
                            int i22 = tableCell2.colSpan;
                            int i23 = i22 < 1 ? 1 : i22;
                            Rect rectM8248a = m8248a(tableCell2.cellRect);
                            ArrayList arrayList14 = arrayList9;
                            float fWidth = (rectM8248a.width() / (i23 * 2.0f)) + rectM8248a.left;
                            if (arrayList13.isEmpty()) {
                                i13 = 0;
                            } else {
                                int size3 = arrayList13.size();
                                float f11 = Float.MAX_VALUE;
                                int i24 = 0;
                                for (int i25 = 0; i25 < size3; i25++) {
                                    float fAbs = Math.abs(((Number) arrayList13.get(i25)).floatValue() - fWidth);
                                    if (fAbs < f11) {
                                        i24 = i25;
                                        f11 = fAbs;
                                    }
                                }
                                i13 = i24;
                            }
                            Rect rectM8248a2 = m8248a(tableCell2.cellRect);
                            String str = tableCell2.cellText;
                            if (str == null) {
                                str = "";
                            }
                            arrayList4.add(new MocrCell(rectM8248a2, i17, i13, i21, i23, str));
                            arrayList9 = arrayList14;
                            size2 = size2;
                        }
                        i17 = i18;
                    }
                    int i26 = size2;
                    size = arrayList9.size();
                    i12 = i26;
                }
                i14 = length;
                mocrTable2 = mocrTable;
                i15 = 0;
                if (mocrTable2 != null) {
                    arrayList3.add(mocrTable2);
                }
                i16++;
                i11 = i15;
                length = i14;
                tableArr3 = tableArr;
            } else {
                ArrayList arrayList15 = new ArrayList(tableRowArr.length);
                int length2 = tableRowArr.length;
                mocrTable = null;
                for (int i27 = i11; i27 < length2; i27++) {
                    MOCRResult.TableRow tableRow = tableRowArr[i27];
                    List listM15704u = (tableRow == null || (tableCellArr = tableRow.cells) == null) ? null : AbstractC7329l.m15704u(tableCellArr);
                    if (listM15704u == null) {
                        listM15704u = list;
                    }
                    arrayList15.add(listM15704u);
                }
                TableCellLayout tableCellLayout = TableCellLayout.f17557a;
                C5685a c5685a = new C5685a(26);
                tableCellLayout.getClass();
                TableCellLayout.Result resultM8253a = TableCellLayout.m8253a(arrayList15, c5685a);
                for (TableCellLayout.PlacedCell placedCell : resultM8253a.f17563a) {
                    MOCRResult.TableCell tableCell3 = (MOCRResult.TableCell) placedCell.f17558a;
                    int i28 = placedCell.f17559b;
                    int i29 = placedCell.f17560c;
                    int i31 = placedCell.f17561d;
                    int i32 = placedCell.f17562e;
                    Rect rectM8248a3 = m8248a(tableCell3.cellRect);
                    String str2 = tableCell3.cellText;
                    if (str2 == null) {
                        str2 = "";
                    }
                    arrayList4.add(new MocrCell(rectM8248a3, i28, i29, i31, i32, str2));
                }
                size = resultM8253a.f17564b;
                i12 = resultM8253a.f17565c;
                tableArr = tableArr3;
            }
            if (arrayList4.isEmpty()) {
                i14 = length;
                mocrTable2 = mocrTable;
                i15 = 0;
            } else {
                ArrayList arrayList16 = new ArrayList();
                for (Object obj3 : arrayList4) {
                    MocrCell mocrCell = (MocrCell) obj3;
                    if (mocrCell.f17550d > 1 || mocrCell.f17551e > 1) {
                        arrayList16.add(obj3);
                    }
                }
                ArrayList arrayList17 = new ArrayList(AbstractC7333p.m15774d(arrayList16, 10));
                Iterator it8 = arrayList16.iterator();
                while (it8.hasNext()) {
                    MocrCell mocrCell2 = (MocrCell) it8.next();
                    int i33 = mocrCell2.f17548b;
                    int i34 = mocrCell2.f17549c;
                    int i35 = mocrCell2.f17550d;
                    int i36 = mocrCell2.f17551e;
                    Iterator it9 = it8;
                    StringBuilder sbM8502s = AbstractC2834b.m8502s("r", "c", ":", i33, i34);
                    sbM8502s.append(i35);
                    sbM8502s.append("x");
                    sbM8502s.append(i36);
                    arrayList17.add(sbM8502s.toString());
                    it8 = it9;
                    length = length;
                }
                i14 = length;
                LoggerBase loggerBase = this.f17545a;
                int size4 = arrayList4.size();
                StringBuilder sbM8502s2 = AbstractC2834b.m8502s("MOCR table ", "x", " cells=", size, i12);
                sbM8502s2.append(size4);
                sbM8502s2.append(" merged=");
                sbM8502s2.append(arrayList17);
                i15 = 0;
                loggerBase.mo6511c(sbM8502s2.toString(), new Object[0]);
                mocrTable2 = new MocrTable(m8248a(table.tableRect), size, i12, arrayList4);
            }
            if (mocrTable2 != null) {
                arrayList3.add(mocrTable2);
            }
            i16++;
            i11 = i15;
            length = i14;
            tableArr3 = tableArr;
        }
        return arrayList3;
    }
}
