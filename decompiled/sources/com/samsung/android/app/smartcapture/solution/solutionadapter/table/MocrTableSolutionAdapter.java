package com.samsung.android.app.smartcapture.solution.solutionadapter.table;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Log;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryType;
import com.samsung.android.app.smartcapture.solution.model.DocumentEntity;
import com.samsung.android.app.smartcapture.solution.model.TableCell;
import com.samsung.android.app.smartcapture.solution.model.TableEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.document.DewarpPolicy;
import com.samsung.android.app.smartcapture.solution.solutionadapter.document.DistortionDetectorNative;
import com.samsung.android.app.smartcapture.solution.solutionadapter.document.DocumentDewarper;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.pipeline.MocrTableDetector;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.pipeline.TableCellLayout;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.pipeline.TableRegion;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.pipeline.TableStructure;
import com.samsung.android.ocr.MOCR;
import im.C5685a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import lu.C6866o;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p127eq.C4291c;
import p200hv.C5478g;
import p200hv.C5479h;
import p257k3.AbstractC6317a;
import p357ou.C8030a;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/MocrTableSolutionAdapter;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MocrTableSolutionAdapter implements SolutionAdapter {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f17523e = 0;

    /* JADX INFO: renamed from: a */
    public final Configuration.ScreenAiEngineConfiguration f17524a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17525b;

    /* JADX INFO: renamed from: c */
    public final C6866o f17526c;

    /* JADX INFO: renamed from: d */
    public final C6866o f17527d;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/MocrTableSolutionAdapter$Companion;", "", "<init>", "()V", "TAG", "", "SOLUTION", "SAME_TABLE_OVERLAP_RATIO", "", "COVERED_TABLE_OVERLAP_RATIO", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17528a;

        static {
            int[] iArr = new int[Configuration.TableSolution.values().length];
            try {
                iArr[Configuration.TableSolution.TABLE_STRIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Configuration.TableSolution.TABLE_BOUNDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17528a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    public MocrTableSolutionAdapter(Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        this.f17524a = screenAiEngineConfiguration;
        Logger.f13199a.getClass();
        this.f17525b = Logger.Companion.m6513b("MocrTableSolutionAdapter");
        this.f17526c = AbstractC11248pe.m20529b(new C4291c(20));
        this.f17527d = AbstractC11248pe.m20529b(new C4291c(21));
    }

    /* JADX INFO: renamed from: c */
    public static final void m8239c(MocrTableSolutionAdapter mocrTableSolutionAdapter, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Bitmap bitmap, Rect rect, Matrix matrix, Rect rect2) {
        Object objM20541a;
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        try {
            objM20541a = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        Bitmap bitmap2 = (Bitmap) objM20541a;
        if (bitmap2 == null) {
            return;
        }
        Matrix matrix2 = new Matrix();
        if (matrix != null) {
            matrix2.set(matrix);
        }
        Matrix matrix3 = new Matrix();
        matrix3.setTranslate(rect.left, rect.top);
        matrix2.preConcat(matrix3);
        List<TableRegion> listM8251d = ((MocrTableDetector) mocrTableSolutionAdapter.f17526c.getValue()).m8251d(bitmap2);
        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(listM8251d, 10));
        for (TableRegion tableRegion : listM8251d) {
            DocumentDewarper.Companion companion = DocumentDewarper.f16998b;
            Rect rect3 = tableRegion.f17566a;
            companion.getClass();
            Rect rectM8082b = DocumentDewarper.Companion.m8082b(matrix2, rect3);
            TableStructure tableStructure = tableRegion.f17567b;
            ArrayList<TableCell> arrayList5 = tableStructure.f17570c;
            ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(arrayList5, 10));
            for (TableCell tableCell : arrayList5) {
                DocumentDewarper.Companion companion2 = DocumentDewarper.f16998b;
                Rect rect4 = tableCell.f16731a;
                companion2.getClass();
                Rect rectM8082b2 = DocumentDewarper.Companion.m8082b(matrix2, rect4);
                arrayList6.add(new TableCell(rectM8082b2, tableCell.f16732b, tableCell.f16733c, m8242f(rectM8082b2, arrayList2), tableCell.m7903c(), tableCell.f16736f, tableCell.f16737g));
            }
            arrayList4.add(new TableEntity(rectM8082b, 1.0f, tableStructure.f17568a, tableStructure.f17569b, arrayList6, "STRIDE"));
        }
        AbstractC7337t.m15788r(arrayList, arrayList4);
        int size = arrayList4.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList3.add(rect2);
        }
        try {
            bitmap2.recycle();
        } catch (Throwable th3) {
            AbstractC11267qe.m20541a(th3);
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m8240d(TableEntity tableEntity) {
        List list = tableEntity.f16742e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC12165o.m21648C(((TableCell) obj).m7903c())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((TableCell) it.next()).f16733c));
        }
        return AbstractC7332o.m15712B(arrayList2).size();
    }

    /* JADX INFO: renamed from: e */
    public static int m8241e(TableEntity tableEntity, Rect rect) {
        List list = tableEntity.f16742e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC12165o.m21648C(((TableCell) obj).m7903c())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            TableCell tableCell = (TableCell) obj2;
            if (rect == null || rect.contains(tableCell.f16731a.centerX(), tableCell.f16731a.centerY())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((TableCell) it.next()).f16732b));
        }
        return AbstractC7332o.m15712B(arrayList3).size();
    }

    /* JADX INFO: renamed from: f */
    public static ArrayList m8242f(Rect rect, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            OcrData.WordInfo wordInfo = (OcrData.WordInfo) obj;
            if (rect.contains(wordInfo.getRect().centerX(), wordInfo.getRect().centerY())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m8243g(Rect rect, Rect rect2) {
        Rect rect3 = new Rect();
        if (!rect3.setIntersect(rect, rect2)) {
            return false;
        }
        int iMin = Math.min(rect.height() * rect.width(), rect2.height() * rect2.width());
        if (iMin > 0) {
            return ((float) (rect3.height() * rect3.width())) >= ((float) iMin) * 0.5f;
        }
        return false;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: a */
    public final void mo8046a(Context context) {
        AbstractC6405j.m14278f(context, "context");
        try {
            MocrTableDetector mocrTableDetector = (MocrTableDetector) this.f17526c.getValue();
            mocrTableDetector.getClass();
            try {
                MOCR mocr = mocrTableDetector.f17546b;
                if (mocr != null) {
                    mocr.deinitialize();
                }
            } catch (Throwable th2) {
                AbstractC11267qe.m20541a(th2);
            }
            mocrTableDetector.f17546b = null;
        } catch (Throwable th3) {
            AbstractC11267qe.m20541a(th3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x049a A[PHI: r11
      0x049a: PHI (r11v10 android.graphics.Bitmap) = (r11v9 android.graphics.Bitmap), (r11v11 android.graphics.Bitmap), (r11v11 android.graphics.Bitmap) binds: [B:154:0x052d, B:124:0x0498, B:138:0x04d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:318:0x0986  */
    /* JADX WARN: Code duplicated, block: B:347:0x0a5c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v131 */
    /* JADX WARN: Type inference failed for: r0v14, types: [android.graphics.Rect] */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.samsung.android.app.smartcapture.solution.solutionadapter.document.DocumentDewarper$Result] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [android.graphics.Matrix] */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v12 */
    /* JADX WARN: Type inference failed for: r25v13 */
    /* JADX WARN: Type inference failed for: r25v14 */
    /* JADX WARN: Type inference failed for: r25v15 */
    /* JADX WARN: Type inference failed for: r25v16 */
    /* JADX WARN: Type inference failed for: r25v17 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r41v10 */
    /* JADX WARN: Type inference failed for: r41v12 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v44, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v47, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v48, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) throws Throwable {
        ?? M15779i;
        long j11;
        ArrayList arrayList;
        Rect rect;
        ?? r25;
        ArrayList arrayList2;
        Bitmap bitmap2;
        LoggerBase loggerBase;
        DewarpPolicy.Decision decision;
        ?? r11;
        Object objM8081a;
        ?? r12;
        TableEntity tableEntity;
        String str;
        String str2;
        boolean z9;
        int i11;
        LinkedHashSet linkedHashSet;
        String str3;
        Set set;
        String str4;
        ArrayList arrayList3;
        Object next;
        boolean z11;
        LoggerBase loggerBase2;
        ArrayList arrayList4;
        LoggerBase loggerBase3;
        int i12;
        DewarpPolicy.Decision decision2;
        Bitmap bitmap3;
        Bitmap bitmapM8075e;
        ?? r26;
        ?? r27;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int i13;
        boolean z12;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof DocumentEntity) {
                arrayList7.add(obj);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj2 : collectedOnScreenEntityList) {
            if (obj2 instanceof BoundaryEntity) {
                arrayList8.add(obj2);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj3 : arrayList8) {
            if (((BoundaryEntity) obj3).f16662c == BoundaryType.TABLE) {
                arrayList9.add(obj3);
            }
        }
        Rect rect2 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration = this.f17524a;
        Configuration.TableSolution tableSolutionM6896N0 = screenAiEngineConfiguration.m6896N0();
        int i14 = tableSolutionM6896N0 == null ? -1 : WhenMappings.f17528a[tableSolutionM6896N0.ordinal()];
        LoggerBase loggerBase4 = this.f17525b;
        if (i14 == 1) {
            loggerBase4.mo6511c("solution=STRIDE (whole-image MOCR)", new Object[0]);
            M15779i = AbstractC7333p.m15779i(rect2);
        } else if (i14 == 2) {
            M15779i = new ArrayList(AbstractC7333p.m15774d(arrayList9, 10));
            Iterator it = arrayList9.iterator();
            while (it.hasNext()) {
                M15779i.add(((BoundaryEntity) it.next()).f16660a);
            }
            loggerBase4.mo6511c(AbstractC8471a.m17545f(M15779i.size(), "solution=BOUNDARY (per-region MOCR), regions="), new Object[0]);
        } else if (arrayList9.isEmpty()) {
            loggerBase4.mo6511c("no boundary table regions; running whole-image MOCR", new Object[0]);
            M15779i = AbstractC7333p.m15779i(rect2);
        } else {
            M15779i = new ArrayList(AbstractC7333p.m15774d(arrayList9, 10));
            Iterator it2 = arrayList9.iterator();
            while (it2.hasNext()) {
                M15779i.add(((BoundaryEntity) it2.next()).f16660a);
            }
        }
        ?? r15 = M15779i;
        boolean zIsEmpty = r15.isEmpty();
        List list = C7339v.f30921a;
        if (zIsEmpty) {
            loggerBase4.mo6511c("no crop regions for solution=" + tableSolutionM6896N0 + "; nothing to detect", new Object[0]);
            return list;
        }
        if (screenAiEngineConfiguration.m6887E0()) {
            DewarpPolicy dewarpPolicy = DewarpPolicy.f16988a;
            DocumentEntity documentEntity = (DocumentEntity) AbstractC7332o.m15722J(arrayList7);
            ArrayList arrayList10 = documentEntity != null ? documentEntity.f16668b : null;
            dewarpPolicy.getClass();
            LoggerBase loggerBase5 = DewarpPolicy.f16989b;
            if (arrayList9.isEmpty()) {
                if (arrayList10 != null) {
                    DocumentDewarper.f16998b.getClass();
                    ArrayList arrayListM8083c = DocumentDewarper.Companion.m8083c(arrayList10);
                    if (arrayListM8083c != null) {
                        int i15 = 0;
                        boolean z13 = false;
                        boolean z14 = false;
                        while (true) {
                            arrayList5 = null;
                            if (i15 >= 4) {
                                PointF pointF = (PointF) arrayListM8083c.get(0);
                                PointF pointF2 = (PointF) arrayListM8083c.get(1);
                                PointF pointF3 = (PointF) arrayListM8083c.get(2);
                                PointF pointF4 = (PointF) arrayListM8083c.get(3);
                                float fM8069a = DewarpPolicy.m8069a(pointF, pointF4, pointF2);
                                j11 = jCurrentTimeMillis;
                                float fM8069a2 = DewarpPolicy.m8069a(pointF2, pointF, pointF3);
                                float fM8069a3 = DewarpPolicy.m8069a(pointF3, pointF2, pointF4);
                                arrayList = arrayList7;
                                float fM8069a4 = DewarpPolicy.m8069a(pointF4, pointF3, pointF);
                                ?? r28 = r15;
                                float f11 = fM8069a + fM8069a2 + fM8069a3 + fM8069a4;
                                rect = rect2;
                                float fAbs = Math.abs(90.0f - fM8069a);
                                float fAbs2 = Math.abs(90.0f - fM8069a2);
                                loggerBase3 = loggerBase4;
                                float fAbs3 = Math.abs(90.0f - fM8069a3);
                                float fAbs4 = Math.abs(90.0f - fM8069a4);
                                arrayList6 = arrayList10;
                                float fM8070b = DewarpPolicy.m8070b(pointF, pointF2);
                                float fM8070b2 = DewarpPolicy.m8070b(pointF4, pointF3);
                                float fM8070b3 = DewarpPolicy.m8070b(pointF, pointF4);
                                float fM8070b4 = DewarpPolicy.m8070b(pointF2, pointF3);
                                float fMin = Math.min(fM8070b, fM8070b2);
                                float fMax = fMin <= 0.0f ? Float.MAX_VALUE : (Math.max(fM8070b, fM8070b2) / fMin) - 1.0f;
                                float fMin2 = Math.min(fM8070b3, fM8070b4);
                                float fMax2 = fMin2 > 0.0f ? (Math.max(fM8070b3, fM8070b4) / fMin2) - 1.0f : Float.MAX_VALUE;
                                float fMax3 = Math.max(fMax, fMax2);
                                float f12 = fMax;
                                List listM15780j = AbstractC7333p.m15780j(Float.valueOf(fAbs), Float.valueOf(fAbs2), Float.valueOf(fAbs3), Float.valueOf(fAbs4));
                                if (listM15780j.isEmpty()) {
                                    i13 = 0;
                                } else {
                                    Iterator it3 = listM15780j.iterator();
                                    i13 = 0;
                                    while (it3.hasNext()) {
                                        if (((Number) it3.next()).floatValue() > 10.0f && (i13 = i13 + 1) < 0) {
                                            AbstractC7333p.m15784n();
                                            throw null;
                                        }
                                    }
                                }
                                z12 = fMax3 > 0.15f || i13 >= 2;
                                loggerBase5.mo6511c("tilt corners=" + arrayListM8083c, new Object[0]);
                                loggerBase5.mo6511c("tilt angles: tl=" + fM8069a + " tr=" + fM8069a2 + " br=" + fM8069a3 + " bl=" + fM8069a4 + " sum=" + f11 + ", tilt tl=" + fAbs + " tr=" + fAbs2 + " br=" + fAbs3 + " bl=" + fAbs4 + ", over threshold=" + i13, new Object[0]);
                                StringBuilder sb2 = new StringBuilder("tilt sides: top=");
                                sb2.append(fM8070b);
                                sb2.append(" bottom=");
                                sb2.append(fM8070b2);
                                sb2.append(" gap=");
                                sb2.append(f12);
                                sb2.append(", left=");
                                sb2.append(fM8070b3);
                                sb2.append(" right=");
                                sb2.append(fM8070b4);
                                sb2.append(" gap=");
                                sb2.append(fMax2);
                                sb2.append(", max=");
                                sb2.append(fMax3);
                                loggerBase5.mo6511c(sb2.toString(), new Object[0]);
                                if (Math.abs(f11 - 360.0f) <= 5.0f) {
                                    loggerBase5.mo6511c(AbstractC0073a.m164p("tilt result: tilted=", z12), new Object[0]);
                                    r27 = r28;
                                    break;
                                }
                                loggerBase5.mo6511c("tilt check skipped: corner angles sum to " + f11 + ", expected 360.0", new Object[0]);
                                z12 = false;
                                r27 = r28;
                                break;
                            }
                            PointF pointF5 = (PointF) arrayListM8083c.get(i15);
                            int i16 = i15 + 1;
                            PointF pointF6 = (PointF) arrayListM8083c.get(i16 % 4);
                            PointF pointF7 = (PointF) arrayListM8083c.get((i15 + 2) % 4);
                            float f13 = pointF6.x;
                            float f14 = f13 - pointF5.x;
                            float f15 = pointF7.y;
                            float f16 = pointF6.y;
                            float f17 = ((f15 - f16) * f14) - ((pointF7.x - f13) * (f16 - pointF5.y));
                            if (f17 > 0.0f) {
                                z13 = true;
                            }
                            if (f17 < 0.0f) {
                                z14 = true;
                            }
                            if (z13 && z14) {
                                z12 = false;
                                loggerBase5.mo6511c("tilt check skipped: corners have a dent " + arrayListM8083c, new Object[0]);
                                arrayList6 = arrayList10;
                                loggerBase3 = loggerBase4;
                                j11 = jCurrentTimeMillis;
                                arrayList = arrayList7;
                                rect = rect2;
                                r27 = r15;
                                break;
                            }
                            i15 = i16;
                        }
                    } else {
                        loggerBase5.mo6511c("tilt check skipped: degenerate corners " + arrayList10, new Object[0]);
                        arrayList6 = arrayList10;
                        loggerBase3 = loggerBase4;
                        j11 = jCurrentTimeMillis;
                        arrayList = arrayList7;
                        rect = rect2;
                        r27 = r15;
                        z12 = false;
                        arrayList5 = null;
                    }
                    if (z12) {
                        decision2 = new DewarpPolicy.Decision(arrayList6, "no boundary table to verify against, document is tilted");
                        bitmap2 = bitmap;
                        arrayList2 = arrayList5;
                        r26 = r27;
                    }
                } else {
                    loggerBase3 = loggerBase4;
                    j11 = jCurrentTimeMillis;
                    arrayList = arrayList7;
                    rect = rect2;
                    r27 = r15;
                    arrayList5 = null;
                }
                arrayList2 = arrayList5;
                decision2 = new DewarpPolicy.Decision(arrayList2, "no boundary table to verify against and document is not tilted");
                bitmap2 = bitmap;
                r26 = r27;
            } else {
                ArrayList arrayList11 = arrayList10;
                loggerBase3 = loggerBase4;
                j11 = jCurrentTimeMillis;
                arrayList = arrayList7;
                rect = rect2;
                ?? r29 = r15;
                int size = arrayList9.size();
                int i17 = 0;
                loop34: while (true) {
                    if (i17 >= size) {
                        bitmap2 = bitmap;
                        i12 = -1;
                        break;
                    }
                    List listM15779i = AbstractC7333p.m15779i(arrayList9.get(i17));
                    if (!listM15779i.isEmpty()) {
                        Log.i("DewarpSignalDetection", "Number of Tables detected from SER : " + listM15779i.size());
                        for (int i18 = 0; i18 < listM15779i.size(); i18++) {
                            Rect rect3 = ((BoundaryEntity) listM15779i.get(i18)).f16660a;
                            if (rect3 == null) {
                                Log.w("DistortionDetectorNative", "Skipping null table boundary at index " + i18);
                            } else {
                                bitmap2 = bitmap;
                                try {
                                    bitmapM8075e = DistortionDetectorNative.m8075e(bitmap2, rect3);
                                    if (bitmapM8075e == null) {
                                        try {
                                            try {
                                                Log.w("DistortionDetectorNative", "Skipping invalid table boundary at index " + i18 + ": " + rect3);
                                                if (bitmapM8075e != null && bitmapM8075e != bitmap2 && !bitmapM8075e.isRecycled()) {
                                                    bitmapM8075e.recycle();
                                                }
                                            } catch (RuntimeException e2) {
                                                e = e2;
                                                Log.e("DistortionDetectorNative", "Failed to analyze table " + (i18 + 1), e);
                                                if (bitmapM8075e != null && bitmapM8075e != bitmap2 && !bitmapM8075e.isRecycled()) {
                                                    bitmapM8075e.recycle();
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bitmap3 = bitmapM8075e;
                                            if (bitmap3 != null && bitmap3 != bitmap2 && !bitmap3.isRecycled()) {
                                                bitmap3.recycle();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        DistortionDetectorNative.AnalysisResult analysisResultM8073c = DistortionDetectorNative.m8073c(bitmapM8075e);
                                        if (analysisResultM8073c.f16992a || analysisResultM8073c.f16993b) {
                                            Log.i("DewarpSignalDetection", "Table " + (i18 + 1) + " -> Skewed : " + analysisResultM8073c.f16994c + " :: Dewarped : " + analysisResultM8073c.f16995d);
                                            if (bitmapM8075e != bitmap2 && !bitmapM8075e.isRecycled()) {
                                                bitmapM8075e.recycle();
                                            }
                                            i12 = i17;
                                            break loop34;
                                        }
                                        Log.i("DewarpSignalDetection", "Table " + (i18 + 1) + " is FLAT");
                                        if (bitmapM8075e != bitmap2 && !bitmapM8075e.isRecycled()) {
                                            bitmapM8075e.recycle();
                                        }
                                    }
                                } catch (RuntimeException e11) {
                                    e = e11;
                                    bitmapM8075e = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    bitmap3 = null;
                                }
                            }
                        }
                    }
                    i17++;
                }
                if (i12 < 0) {
                    arrayList2 = null;
                    decision2 = new DewarpPolicy.Decision(null, "no table has bent lines, ignoring document corners");
                    r26 = r29;
                } else {
                    arrayList2 = null;
                    if (arrayList11 != null) {
                        decision2 = new DewarpPolicy.Decision(arrayList11, AbstractC8471a.m17546g(i12 + 1, "table #", " has bent lines, de-warping with document corners"));
                        r26 = r29;
                    } else {
                        Rect r5 = ((BoundaryEntity) arrayList9.get(i12)).f16660a;
                        DocumentDewarper.f16998b.getClass();
                        AbstractC6405j.m14278f(r5, "r");
                        decision2 = new DewarpPolicy.Decision(AbstractC7333p.m15780j(new PointF(r5.left, r5.top), new PointF(r5.right, r5.top), new PointF(r5.right, r5.bottom), new PointF(r5.left, r5.bottom)), "table #" + (i12 + 1) + " has bent lines and document detection found nothing, synthesised corners from " + r5);
                        r26 = r29;
                    }
                }
            }
            loggerBase5.mo6511c("dewarp decision: shouldDewarp=" + (decision2.f16990a != null) + ", reason=" + decision2.f16991b, new Object[0]);
            decision = decision2;
            loggerBase = loggerBase3;
            r25 = r26;
        } else {
            j11 = jCurrentTimeMillis;
            arrayList = arrayList7;
            rect = rect2;
            r25 = r15;
            arrayList2 = null;
            bitmap2 = bitmap;
            loggerBase = loggerBase4;
            loggerBase.mo6511c("enableTableDewarp is off; skipping every dewarp signal and transform", new Object[0]);
            decision = null;
        }
        List list2 = decision != null ? decision.f16990a : arrayList2;
        if (list2 != null) {
            DocumentDewarper.Result resultM8080a = ((DocumentDewarper) this.f17527d.getValue()).m8080a(bitmap2, list2);
            if (resultM8080a == null) {
                loggerBase.mo6511c("dewarp requested but produced nothing; using original", new Object[0]);
            }
            r11 = resultM8080a;
        } else {
            r11 = arrayList2;
        }
        if (list2 != null) {
            DocumentDewarper.f16998b.getClass();
            objM8081a = DocumentDewarper.Companion.m8081a(list2);
        } else {
            objM8081a = arrayList2;
        }
        if (r11 != 0) {
            Matrix matrix = r11.f17003b;
            Matrix matrix2 = new Matrix();
            boolean zInvert = matrix.invert(matrix2);
            Object obj4 = matrix2;
            if (!zInvert) {
                obj4 = arrayList2;
            }
            r12 = obj4;
        } else {
            r12 = arrayList2;
        }
        ArrayList arrayList12 = new ArrayList();
        for (Object obj5 : collectedOnScreenEntityList) {
            if (obj5 instanceof TextEntity) {
                arrayList12.add(obj5);
            }
        }
        ArrayList arrayList13 = new ArrayList();
        for (Object obj6 : arrayList12) {
            if (AbstractC6405j.m14274b(((TextEntity) obj6).f16758e, "STRIDE")) {
                arrayList13.add(obj6);
            }
        }
        ArrayList arrayList14 = new ArrayList();
        Iterator it4 = arrayList13.iterator();
        while (it4.hasNext()) {
            AbstractC7337t.m15788r(arrayList14, ((TextEntity) it4.next()).f16756c.getLineList());
        }
        ArrayList arrayList15 = new ArrayList();
        Iterator it5 = arrayList14.iterator();
        while (it5.hasNext()) {
            AbstractC7337t.m15788r(arrayList15, ((OcrData.LineInfo) it5.next()).getWordList());
        }
        ArrayList arrayList16 = new ArrayList();
        for (Object obj7 : collectedOnScreenEntityList) {
            if (obj7 instanceof TextEntity) {
                arrayList16.add(obj7);
            }
        }
        ArrayList arrayList17 = new ArrayList();
        for (Object obj8 : arrayList16) {
            if (AbstractC6405j.m14274b(((TextEntity) obj8).f16758e, "STRIDE")) {
                arrayList17.add(obj8);
            }
        }
        ArrayList arrayList18 = new ArrayList(AbstractC7333p.m15774d(arrayList17, 10));
        Iterator it6 = arrayList17.iterator();
        while (it6.hasNext()) {
            arrayList18.add(((TextEntity) it6.next()).f16755b);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList19 = new ArrayList();
        for (Object obj9 : arrayList18) {
            if (hashSet.add(Integer.valueOf(System.identityHashCode((OcrData) obj9)))) {
                arrayList19.add(obj9);
            }
        }
        if (!arrayList19.isEmpty()) {
            ArrayList<OcrData.TableInfo> arrayList20 = new ArrayList();
            Iterator it7 = arrayList19.iterator();
            while (it7.hasNext()) {
                AbstractC7337t.m15788r(arrayList20, ((OcrData) it7.next()).getTableList());
            }
            ArrayList arrayList21 = new ArrayList();
            for (OcrData.TableInfo tableInfo : arrayList20) {
                TableCellLayout tableCellLayout = TableCellLayout.f17557a;
                List<OcrData.TableRowInfo> rowList = tableInfo.getRowList();
                ArrayList arrayList22 = new ArrayList(AbstractC7333p.m15774d(rowList, 10));
                Iterator it8 = rowList.iterator();
                while (it8.hasNext()) {
                    arrayList22.add(((OcrData.TableRowInfo) it8.next()).getCellList());
                }
                C5685a c5685a = new C5685a(16);
                tableCellLayout.getClass();
                TableCellLayout.Result resultM8253a = TableCellLayout.m8253a(arrayList22, c5685a);
                ArrayList<TableCellLayout.PlacedCell> arrayList23 = resultM8253a.f17563a;
                if (arrayList23.isEmpty()) {
                    tableEntity = null;
                } else {
                    ArrayList arrayList24 = new ArrayList(AbstractC7333p.m15774d(arrayList23, 10));
                    for (TableCellLayout.PlacedCell placedCell : arrayList23) {
                        OcrData.TableCellInfo tableCellInfo = (OcrData.TableCellInfo) placedCell.f17558a;
                        arrayList24.add(new TableCell(tableCellInfo.getRect(), placedCell.f17559b, placedCell.f17560c, m8242f(tableCellInfo.getRect(), arrayList15), tableCellInfo.getText(), placedCell.f17561d, placedCell.f17562e));
                    }
                    tableEntity = new TableEntity(tableInfo.getRect(), 1.0f, resultM8253a.f17564b, resultM8253a.f17565c, arrayList24, "STRIDE");
                }
                if (tableEntity != null) {
                    arrayList21.add(tableEntity);
                }
            }
            HashSet hashSet2 = new HashSet();
            arrayList2 = new ArrayList();
            for (Object obj10 : arrayList21) {
                if (hashSet2.add(((TableEntity) obj10).f16738a)) {
                    arrayList2.add(obj10);
                }
            }
        }
        List list3 = arrayList2;
        ArrayList arrayList25 = new ArrayList();
        ArrayList arrayList26 = new ArrayList();
        int i19 = 0;
        ?? r1 = objM8081a;
        for (Rect rect4 : r25) {
            if (r11 != 0) {
                LoggerBase loggerBase6 = loggerBase;
                arrayList4 = arrayList15;
                Bitmap bitmap4 = r11.f17002a;
                if (r12 == 0 || r1 == 0 || !Rect.intersects(r1, rect4)) {
                    loggerBase2 = loggerBase6;
                } else {
                    DocumentDewarper.f16998b.getClass();
                    Rect rectM8082b = DocumentDewarper.Companion.m8082b(r12, rect4);
                    int width = bitmap4.getWidth();
                    int height = bitmap4.getHeight();
                    r1 = r1;
                    ArrayList arrayList27 = arrayList25;
                    int iM20596c = AbstractC11346v1.m20596c(rectM8082b.left, 0, width);
                    int iM20596c2 = AbstractC11346v1.m20596c(rectM8082b.top, 0, height);
                    ArrayList arrayList28 = arrayList26;
                    int iM20596c3 = AbstractC11346v1.m20596c(rectM8082b.right, 0, width);
                    int iM20596c4 = AbstractC11346v1.m20596c(rectM8082b.bottom, 0, height);
                    Rect rect5 = (iM20596c3 - iM20596c < 1 || iM20596c4 - iM20596c2 < 1) ? null : new Rect(iM20596c, iM20596c2, iM20596c3, iM20596c4);
                    if (rect5 == null) {
                        arrayList25 = arrayList27;
                        arrayList4 = arrayList4;
                        arrayList26 = arrayList28;
                        loggerBase2 = loggerBase6;
                    } else {
                        arrayList4 = arrayList4;
                        arrayList26 = arrayList28;
                        loggerBase2 = loggerBase6;
                        Rect rect6 = rect5;
                        arrayList25 = arrayList27;
                        m8239c(this, arrayList25, arrayList4, arrayList26, bitmap4, rect6, r11.f17003b, rect4);
                        i19++;
                    }
                }
                r1 = r1;
                arrayList15 = arrayList4;
                loggerBase = loggerBase2;
            } else {
                loggerBase2 = loggerBase;
                arrayList4 = arrayList15;
            }
            Rect rect7 = rect;
            if (!AbstractC6405j.m14274b(rect4, rect7) || list3 == null) {
                rect = rect7;
                m8239c(this, arrayList25, arrayList4, arrayList26, bitmap, rect4, null, rect4);
            } else {
                rect = rect7;
            }
            r1 = r1;
            arrayList15 = arrayList4;
            loggerBase = loggerBase2;
        }
        LoggerBase loggerBase7 = loggerBase;
        if (list3 != null) {
            list = list3;
        }
        ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(list);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        int size2 = arrayList25.size();
        int i21 = 0;
        while (true) {
            str = "get(...)";
            if (i21 >= size2) {
                break;
            }
            if (linkedHashSet3.contains(Integer.valueOf(i21))) {
                arrayList3 = arrayListM15766x0;
            } else {
                Iterator it9 = arrayListM15766x0.iterator();
                do {
                    if (!it9.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it9.next();
                } while (!m8243g(((TableEntity) next).f16738a, ((TableEntity) arrayList25.get(i21)).f16738a));
                TableEntity tableEntity2 = (TableEntity) next;
                if (tableEntity2 == null) {
                    arrayList3 = arrayListM15766x0;
                } else {
                    Rect rect8 = tableEntity2.f16738a;
                    arrayListM15766x0.remove(tableEntity2);
                    Object obj11 = arrayList25.get(i21);
                    AbstractC6405j.m14277e(obj11, "get(...)");
                    int iM8241e = m8241e((TableEntity) obj11, null);
                    int iM8241e2 = m8241e(tableEntity2, (Rect) arrayList26.get(i21));
                    arrayList3 = arrayListM15766x0;
                    Object obj12 = arrayList25.get(i21);
                    AbstractC6405j.m14277e(obj12, "get(...)");
                    int iM8240d = m8240d((TableEntity) obj12);
                    int iM8240d2 = m8240d(tableEntity2);
                    if ((iM8241e2 > iM8241e && iM8240d2 >= iM8240d) || (iM8240d2 > iM8240d && iM8241e2 >= iM8241e)) {
                        arrayList25.set(i21, tableEntity2);
                        linkedHashSet2.add(Integer.valueOf(i21));
                        C5479h c5479hM15777g = AbstractC7333p.m15777g(arrayList25);
                        ArrayList arrayList29 = new ArrayList();
                        C5478g it10 = c5479hM15777g.iterator();
                        while (it10.f25227c) {
                            Object next2 = it10.next();
                            int iIntValue = ((Number) next2).intValue();
                            if ((linkedHashSet2.contains(Integer.valueOf(iIntValue)) || linkedHashSet3.contains(Integer.valueOf(iIntValue))) ? false : true) {
                                arrayList29.add(next2);
                            }
                        }
                        ArrayList arrayList30 = new ArrayList();
                        for (Object obj13 : arrayList29) {
                            Rect rect9 = ((TableEntity) arrayList25.get(((Number) obj13).intValue())).f16738a;
                            Rect rect10 = new Rect();
                            if (rect10.setIntersect(rect9, rect8)) {
                                int iHeight = rect9.height() * rect9.width();
                                if (iHeight <= 0) {
                                    z11 = false;
                                } else if (rect10.height() * rect10.width() >= iHeight * 0.9f) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                arrayList30.add(obj13);
                            }
                        }
                        Iterator it11 = arrayList30.iterator();
                        while (it11.hasNext()) {
                            int iIntValue2 = ((Number) it11.next()).intValue();
                            Rect rect11 = ((TableEntity) arrayList25.get(iIntValue2)).f16738a;
                            int i22 = ((TableEntity) arrayList25.get(iIntValue2)).f16740c;
                            int i23 = ((TableEntity) arrayList25.get(iIntValue2)).f16741d;
                            Iterator it12 = it11;
                            StringBuilder sb3 = new StringBuilder("MOCR table ");
                            sb3.append(rect11);
                            sb3.append(" ");
                            sb3.append(i22);
                            sb3.append("x");
                            sb3.append(i23);
                            sb3.append(" lies inside the OcrData table ");
                            sb3.append(rect8);
                            sb3.append(" that replaced table ");
                            loggerBase7.mo6511c(AbstractC6317a.m14169m(sb3, i21, " -> dropping it"), new Object[0]);
                            linkedHashSet3.add(Integer.valueOf(iIntValue2));
                            it11 = it12;
                            arrayList26 = arrayList26;
                        }
                    }
                }
            }
            i21++;
            arrayListM15766x0 = arrayList3;
            loggerBase7 = loggerBase7;
            arrayList26 = arrayList26;
        }
        ArrayList arrayList31 = arrayListM15766x0;
        LoggerBase loggerBase8 = loggerBase7;
        int size3 = arrayList25.size();
        int i24 = 0;
        while (i24 < size3) {
            if (linkedHashSet2.contains(Integer.valueOf(i24)) || linkedHashSet3.contains(Integer.valueOf(i24))) {
                i11 = size3;
                linkedHashSet = linkedHashSet2;
                str3 = str;
            } else {
                Object obj14 = arrayList25.get(i24);
                AbstractC6405j.m14277e(obj14, str);
                TableEntity tableEntityM7904e = (TableEntity) obj14;
                List<TableCell> list4 = tableEntityM7904e.f16742e;
                int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(list4, 10));
                if (iM15647a < 16) {
                    iM15647a = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
                for (Object obj15 : list4) {
                    linkedHashMap.put(obj15, ((TableCell) obj15).m7903c());
                    size3 = size3;
                }
                i11 = size3;
                ArrayList<TableCell> arrayList32 = new ArrayList();
                for (Object obj16 : list4) {
                    LinkedHashSet linkedHashSet4 = linkedHashSet2;
                    if (!AbstractC12165o.m21648C((CharSequence) AbstractC7313b0.m15637d((TableCell) obj16, linkedHashMap))) {
                        arrayList32.add(obj16);
                    }
                    linkedHashSet2 = linkedHashSet4;
                }
                linkedHashSet = linkedHashSet2;
                ArrayList arrayList33 = new ArrayList();
                for (TableCell tableCell : arrayList32) {
                    int i25 = tableCell.f16732b;
                    AbstractC7337t.m15788r(arrayList33, AbstractC11346v1.m20600g(i25, tableCell.f16736f + i25));
                }
                Set setM15711A0 = AbstractC7332o.m15711A0(arrayList33);
                ArrayList arrayList34 = new ArrayList(AbstractC7333p.m15774d(list4, 10));
                int i26 = 0;
                for (TableCell tableCellM7901a : list4) {
                    if (AbstractC12165o.m21648C((CharSequence) AbstractC7313b0.m15637d(tableCellM7901a, linkedHashMap))) {
                        str4 = str;
                        if (tableCellM7901a.f16734d.isEmpty() || !setM15711A0.contains(Integer.valueOf(tableCellM7901a.f16732b))) {
                            set = setM15711A0;
                        } else {
                            List list5 = tableCellM7901a.f16734d;
                            if (list5 == null || !list5.isEmpty()) {
                                Iterator it13 = list5.iterator();
                                while (true) {
                                    if (it13.hasNext()) {
                                        set = setM15711A0;
                                        Iterator it14 = it13;
                                        if (tableCellM7901a.f16731a.contains(((OcrData.WordInfo) it13.next()).getRect())) {
                                            setM15711A0 = set;
                                            it13 = it14;
                                        }
                                    }
                                }
                            }
                            set = setM15711A0;
                            i26++;
                            tableCellM7901a = TableCell.m7901a(tableCellM7901a, null);
                            arrayList34.add(tableCellM7901a);
                            str = str4;
                            setM15711A0 = set;
                        }
                    } else {
                        set = setM15711A0;
                        str4 = str;
                    }
                    arrayList34.add(tableCellM7901a);
                    str = str4;
                    setM15711A0 = set;
                }
                str3 = str;
                if (i26 != 0) {
                    loggerBase8.mo6511c("table " + tableEntityM7904e.f16738a + ": filled " + i26 + " blank cell(s) from OCR words", new Object[0]);
                    tableEntityM7904e = TableEntity.m7904e(tableEntityM7904e, arrayList34);
                }
                arrayList25.set(i24, tableEntityM7904e);
            }
            i24++;
            size3 = i11;
            linkedHashSet2 = linkedHashSet;
            str = str3;
        }
        LinkedHashSet linkedHashSet5 = linkedHashSet2;
        Iterator it15 = AbstractC7332o.m15754p0(linkedHashSet3, C8030a.f33999c).iterator();
        while (it15.hasNext()) {
            arrayList25.remove(((Number) it15.next()).intValue());
        }
        ArrayList arrayList35 = new ArrayList();
        for (Object obj17 : arrayList31) {
            TableEntity tableEntity3 = (TableEntity) obj17;
            if (arrayList25.isEmpty()) {
                z9 = true;
                break;
            }
            Iterator it16 = arrayList25.iterator();
            while (true) {
                if (!it16.hasNext()) {
                    z9 = true;
                    break;
                }
                if (m8243g(((TableEntity) it16.next()).getF16738a(), tableEntity3.getF16738a())) {
                    z9 = false;
                    break;
                }
            }
            if (z9) {
                arrayList35.add(obj17);
            }
        }
        AbstractC7337t.m15788r(arrayList25, arrayList35);
        if (r11 != 0) {
            try {
                r11.f17002a.recycle();
            } catch (Throwable th4) {
                AbstractC11267qe.m20541a(th4);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j11;
        int size4 = arrayList.size();
        int size5 = r25.size();
        Object objValueOf = list3 != null ? Integer.valueOf(list3.size()) : "unavailable";
        int size6 = arrayList35.size();
        int size7 = linkedHashSet5.size();
        int size8 = linkedHashSet3.size();
        int size9 = arrayList25.size();
        if (decision == null || (str2 = decision.f16991b) == null) {
            str2 = "enableTableDewarp is off";
        }
        loggerBase8.mo6511c("analyze done in " + jCurrentTimeMillis2 + " ms, documents=" + size4 + " crops=" + size5 + " dewarped=" + i19 + " ocrDataTables=" + objValueOf + " merged=" + size6 + " replaced=" + size7 + " covered=" + size8 + " detected=" + size9 + " dewarpReason=" + str2, new Object[0]);
        return arrayList25;
    }
}
