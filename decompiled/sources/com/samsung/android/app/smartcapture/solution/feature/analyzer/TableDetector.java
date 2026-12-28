package com.samsung.android.app.smartcapture.solution.feature.analyzer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineState;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryType;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TableCell;
import com.samsung.android.app.smartcapture.solution.model.TableEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.MocrTableSolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.SerTableSolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.TableGridViewFilter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.TableIconColumnFilter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.TableListViewFilter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.TableThousandsSeparatorFixer;
import com.samsung.android.ocr.AbstractC2834b;
import im.C5685a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p021ay.C0934w;
import p200hv.C5478g;
import p200hv.C5479h;
import p257k3.AbstractC6317a;
import p344og.C7879b;
import p395qg.C8576e;
import p425rk.C8952a;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p566xx.C12163m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/TableDetector;", "Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/Analyzer;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TableDetector implements Analyzer {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f16465f = 0;

    /* JADX INFO: renamed from: a */
    public final Context f16466a;

    /* JADX INFO: renamed from: b */
    public final Configuration.ScreenAiEngineConfiguration f16467b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f16468c;

    /* JADX INFO: renamed from: d */
    public MocrTableSolutionAdapter f16469d;

    /* JADX INFO: renamed from: e */
    public final C6866o f16470e;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/TableDetector$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public TableDetector(Context context, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        AbstractC6405j.m14278f(context, "context");
        this.f16466a = context;
        this.f16467b = screenAiEngineConfiguration;
        Logger.f13199a.getClass();
        this.f16468c = Logger.Companion.m6513b("TableDetector");
        this.f16470e = AbstractC11248pe.m20529b(new C7879b(18));
    }

    /* JADX WARN: Code duplicated, block: B:372:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:374:0x0af3  */
    /* JADX WARN: Code duplicated, block: B:376:0x0afd  */
    /* JADX WARN: Code duplicated, block: B:379:0x0b1b  */
    /* JADX WARN: Code duplicated, block: B:385:0x0b48 A[LOOP:10: B:383:0x0b42->B:385:0x0b48, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:388:0x0b63  */
    /* JADX WARN: Code duplicated, block: B:389:0x0b8f  */
    /* JADX WARN: Code duplicated, block: B:392:0x0ba9  */
    /* JADX WARN: Code duplicated, block: B:394:0x0bb3  */
    /* JADX WARN: Code duplicated, block: B:396:0x0bb8  */
    /* JADX WARN: Code duplicated, block: B:399:0x0bc4  */
    /* JADX WARN: Code duplicated, block: B:411:0x0c01  */
    /* JADX WARN: Code duplicated, block: B:413:0x0c23  */
    /* JADX WARN: Code duplicated, block: B:418:0x0c32  */
    /* JADX WARN: Code duplicated, block: B:455:0x0d8f  */
    /* JADX WARN: Code duplicated, block: B:456:0x0d91  */
    /* JADX WARN: Code duplicated, block: B:459:0x0d9d  */
    /* JADX WARN: Code duplicated, block: B:461:0x0daa  */
    /* JADX WARN: Code duplicated, block: B:465:0x0dc9  */
    /* JADX WARN: Code duplicated, block: B:467:0x0dd3  */
    /* JADX WARN: Code duplicated, block: B:469:0x0dec  */
    /* JADX WARN: Code duplicated, block: B:473:0x0dfa A[LOOP:18: B:471:0x0df4->B:473:0x0dfa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:477:0x0e20  */
    /* JADX WARN: Code duplicated, block: B:479:0x0e33  */
    /* JADX WARN: Code duplicated, block: B:484:0x0e56  */
    /* JADX WARN: Code duplicated, block: B:487:0x0e75 A[LOOP:21: B:485:0x0e6f->B:487:0x0e75, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:491:0x0e94  */
    /* JADX WARN: Code duplicated, block: B:500:0x0eb8  */
    /* JADX WARN: Code duplicated, block: B:505:0x0ecd  */
    /* JADX WARN: Code duplicated, block: B:508:0x0ed7  */
    /* JADX WARN: Code duplicated, block: B:517:0x0f04  */
    /* JADX WARN: Code duplicated, block: B:520:0x0f19  */
    /* JADX WARN: Code duplicated, block: B:530:0x0f50  */
    /* JADX WARN: Code duplicated, block: B:563:0x0b2d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:565:0x0b15 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:0x0c26 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:585:0x0f7c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x0f7c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x0f7c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:591:0x0e3b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x0eae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x0ec6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x0eeb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x0eeb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x0e4e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x0ea3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x0e8e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:? A[LOOP:23: B:498:0x0eb2->B:608:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v37, types: [com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineErrorCode] */
    /* JADX WARN: Type inference failed for: r3v39, types: [com.samsung.android.app.smartcapture.solution.model.OnScreenEntity] */
    /* JADX WARN: Type inference failed for: r3v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v41, types: [com.samsung.android.app.smartcapture.solution.model.TableEntity] */
    /* JADX WARN: Type inference failed for: r3v42, types: [com.samsung.android.app.smartcapture.solution.model.TableEntity] */
    /* JADX WARN: Type inference failed for: r9v59, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v60, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v61, types: [java.util.List] */
    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: b */
    public final Object mo7831b(Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, C8952a c8952a, Continuation continuation) throws Throwable {
        MocrTableSolutionAdapter mocrTableSolutionAdapter;
        Throwable th2;
        List list2;
        String str;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i11;
        String str2;
        int i12;
        Object next;
        int i13;
        Iterator it2;
        String str3;
        ArrayList arrayList5;
        Iterator it3;
        Iterator it4;
        ArrayList arrayList6;
        int i14;
        ArrayList arrayList7;
        Object next2;
        Integer numValueOf;
        Object next3;
        ArrayList arrayList8;
        String str4;
        int i15;
        List list3;
        String str5;
        ArrayList<??> arrayList9;
        Iterator it5;
        ArrayList arrayList10;
        List<TableCell> list4;
        LinkedHashMap linkedHashMap;
        int iM15647a;
        LinkedHashMap linkedHashMap2;
        LinkedHashMap linkedHashMap3;
        Set setKeySet;
        ArrayList arrayList11;
        int i16;
        ArrayList arrayList12;
        Iterator it6;
        ArrayList arrayList13;
        Iterator it7;
        Iterator it8;
        String str6;
        Integer numValueOf2;
        Object arrayList14;
        Object next4;
        OnScreenEntity onScreenEntity;
        Iterator it9;
        ArrayList arrayList15;
        Object obj;
        boolean z9;
        boolean z11;
        TableEntity tableEntity;
        List list5;
        LoggerBase loggerBase;
        String str7;
        Rect rect;
        int i17;
        int i18;
        ArrayList arrayList16;
        ArrayList arrayList17;
        Iterator it10;
        int size;
        ArrayList arrayList18;
        C5478g it11;
        ArrayList arrayList19;
        C5478g it12;
        boolean z12;
        Object next5;
        int iNextInt;
        Iterator it13;
        int i19;
        TableCell tableCell;
        int i21;
        MocrTableSolutionAdapter mocrTableSolutionAdapter2 = this.f16469d;
        LoggerBase loggerBase2 = this.f16468c;
        if (mocrTableSolutionAdapter2 == null) {
            Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration = this.f16467b;
            loggerBase2.mo6511c(AbstractC0073a.m164p("build adapter dewarp=", screenAiEngineConfiguration.m6887E0()), new Object[0]);
            MocrTableSolutionAdapter mocrTableSolutionAdapter3 = new MocrTableSolutionAdapter(screenAiEngineConfiguration);
            this.f16469d = mocrTableSolutionAdapter3;
            mocrTableSolutionAdapter = mocrTableSolutionAdapter3;
        } else {
            mocrTableSolutionAdapter = mocrTableSolutionAdapter2;
        }
        List listMo8047b = mocrTableSolutionAdapter.mo8047b(this.f16466a, bitmap, list, screenAiOption, screenAiContext);
        if (listMo8047b.isEmpty()) {
            loggerBase2.mo6511c("no MOCR tables; falling back to SER-based table reconstruction", new Object[0]);
            listMo8047b = ((SerTableSolutionAdapter) this.f16470e.getValue()).mo8047b(this.f16466a, bitmap, list, screenAiOption, screenAiContext);
        }
        ArrayList arrayList20 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof BoundaryEntity) {
                arrayList20.add(obj2);
            }
        }
        ArrayList arrayList21 = new ArrayList();
        for (Object obj3 : arrayList20) {
            BoundaryType boundaryType = ((BoundaryEntity) obj3).f16662c;
            if (boundaryType == BoundaryType.ICON || boundaryType == BoundaryType.IMAGE) {
                arrayList21.add(obj3);
            }
        }
        ArrayList arrayList22 = new ArrayList(AbstractC7333p.m15774d(arrayList21, 10));
        Iterator it14 = arrayList21.iterator();
        while (it14.hasNext()) {
            arrayList22.add(((BoundaryEntity) it14.next()).f16660a);
        }
        ArrayList arrayList23 = new ArrayList();
        for (Object obj4 : list) {
            if (obj4 instanceof TextEntity) {
                arrayList23.add(obj4);
            }
        }
        ArrayList<OcrData.LineInfo> arrayList24 = new ArrayList();
        Iterator it15 = arrayList23.iterator();
        while (it15.hasNext()) {
            AbstractC7337t.m15788r(arrayList24, ((TextEntity) it15.next()).f16756c.getLineList());
        }
        ArrayList arrayList25 = new ArrayList(AbstractC7333p.m15774d(arrayList24, 10));
        Iterator it16 = arrayList24.iterator();
        while (it16.hasNext()) {
            arrayList25.add(((OcrData.LineInfo) it16.next()).getRect());
        }
        ArrayList arrayList26 = new ArrayList();
        for (OcrData.LineInfo lineInfo : arrayList24) {
            List<OcrData.WordInfo> wordList = lineInfo.getWordList();
            ?? arrayList27 = new ArrayList(AbstractC7333p.m15774d(wordList, 10));
            Iterator it17 = wordList.iterator();
            while (it17.hasNext()) {
                arrayList27.add(((OcrData.WordInfo) it17.next()).getRect());
            }
            if (arrayList27.isEmpty()) {
                arrayList27 = AbstractC7333p.m15779i(lineInfo.getRect());
            }
            AbstractC7337t.m15788r(arrayList26, arrayList27);
        }
        TableIconColumnFilter.f17535a.getClass();
        LoggerBase loggerBase3 = TableIconColumnFilter.f17536b;
        String str8 = "keeping the table";
        String str9 = ": ";
        if (!arrayList22.isEmpty()) {
            ArrayList arrayList28 = new ArrayList();
            th2 = null;
            ArrayList arrayList29 = new ArrayList();
            for (Object obj5 : arrayList22) {
                Rect rect2 = (Rect) obj5;
                int iCenterX = rect2.centerX();
                List list6 = listMo8047b;
                int iCenterY = rect2.centerY();
                if (arrayList25.isEmpty()) {
                    arrayList8 = arrayList25;
                    str4 = str8;
                    arrayList29.add(obj5);
                } else {
                    Iterator it18 = arrayList25.iterator();
                    while (true) {
                        if (it18.hasNext()) {
                            arrayList8 = arrayList25;
                            Rect rect3 = (Rect) it18.next();
                            str4 = str8;
                            float fHeight = rect3.height() * 0.3f;
                            if (rect3.contains(iCenterX, iCenterY)) {
                                i15 = iCenterY;
                                if (rect3.left < rect2.left - fHeight && rect3.right > rect2.right + fHeight) {
                                    arrayList28.add(obj5);
                                }
                            } else {
                                i15 = iCenterY;
                            }
                            iCenterY = i15;
                            arrayList25 = arrayList8;
                            str8 = str4;
                        } else {
                            arrayList8 = arrayList25;
                            str4 = str8;
                            arrayList29.add(obj5);
                        }
                    }
                }
                arrayList25 = arrayList8;
                listMo8047b = list6;
                str8 = str4;
            }
            list2 = listMo8047b;
            str = str8;
            String str10 = " of ";
            if (!arrayList28.isEmpty()) {
                loggerBase3.mo6511c(AbstractC6317a.m14167k("ignoring ", " of ", " icon/image boxes that lie inside a text line", arrayList28.size(), arrayList22.size()), new Object[0]);
                loggerBase3.m6514d(AbstractC2834b.m8492i("ignored boxes: ", AbstractC7332o.m15727O(arrayList28, null, null, null, new C5685a(17), 31)), new Object[0]);
            }
            if (!arrayList29.isEmpty()) {
                ArrayList arrayList30 = new ArrayList();
                Iterator it19 = list2.iterator();
                ArrayList arrayList31 = arrayList30;
                while (it19.hasNext()) {
                    Object next6 = it19.next();
                    OnScreenEntity onScreenEntity2 = (OnScreenEntity) next6;
                    if (onScreenEntity2 instanceof TableEntity) {
                        TableEntity tableEntity2 = (TableEntity) onScreenEntity2;
                        int i22 = tableEntity2.f16740c;
                        String str11 = tableEntity2.f16743f;
                        it = it19;
                        Rect rect4 = tableEntity2.f16738a;
                        arrayList2 = arrayList29;
                        int i23 = tableEntity2.f16741d;
                        List list7 = tableEntity2.f16742e;
                        if (!list7.isEmpty()) {
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = arrayList31;
                            for (Object obj6 : list7) {
                                ArrayList arrayList34 = arrayList22;
                                ArrayList arrayList35 = arrayList26;
                                ArrayList arrayList36 = arrayList33;
                                if (((TableCell) obj6).f16737g == 1) {
                                    arrayList32.add(obj6);
                                }
                                arrayList22 = arrayList34;
                                arrayList26 = arrayList35;
                                arrayList33 = arrayList36;
                            }
                            arrayList22 = arrayList22;
                            ArrayList arrayList37 = arrayList33;
                            arrayList26 = arrayList26;
                            C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, i23);
                            ArrayList arrayList38 = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g, 10));
                            C5478g it20 = c5479hM20600g.iterator();
                            while (it20.f25227c) {
                                int iNextInt2 = it20.nextInt();
                                ArrayList arrayList39 = new ArrayList();
                                for (Object obj7 : arrayList32) {
                                    C5478g c5478g = it20;
                                    Object obj8 = next6;
                                    TableCell tableCell2 = (TableCell) obj7;
                                    String str12 = str10;
                                    if (tableCell2.f16733c == iNextInt2 && !tableCell2.f16731a.isEmpty()) {
                                        arrayList39.add(obj7);
                                    }
                                    it20 = c5478g;
                                    next6 = obj8;
                                    str10 = str12;
                                }
                                C5478g c5478g2 = it20;
                                String str13 = str10;
                                Object obj9 = next6;
                                ArrayList arrayList40 = new ArrayList(AbstractC7333p.m15774d(arrayList39, 10));
                                for (Iterator it21 = arrayList39.iterator(); it21.hasNext(); it21 = it21) {
                                    Rect rect5 = ((TableCell) it21.next()).f16731a;
                                    arrayList40.add(new C5479h(rect5.left, rect5.right, 1));
                                }
                                Iterator it22 = arrayList40.iterator();
                                if (it22.hasNext()) {
                                    next3 = it22.next();
                                    while (it22.hasNext()) {
                                        C5479h c5479h = (C5479h) it22.next();
                                        C5479h c5479h2 = (C5479h) next3;
                                        next3 = new C5479h(Math.min(c5479h2.f25222a, c5479h.f25222a), Math.max(c5479h2.f25223b, c5479h.f25223b), 1);
                                        it22 = it22;
                                    }
                                } else {
                                    next3 = null;
                                }
                                arrayList38.add((C5479h) next3);
                                it20 = c5478g2;
                                next6 = obj9;
                                str10 = str13;
                            }
                            str10 = str10;
                            next6 = next6;
                            ArrayList arrayList41 = new ArrayList();
                            Iterator it23 = list7.iterator();
                            while (it23.hasNext()) {
                                TableCell tableCell3 = (TableCell) it23.next();
                                Rect rectM8247a = TableIconColumnFilter.m8247a(tableCell3, rect4);
                                ArrayList arrayList42 = new ArrayList();
                                for (Object obj10 : arrayList2) {
                                    Iterator it24 = it23;
                                    Rect rect6 = (Rect) obj10;
                                    String str14 = str9;
                                    LoggerBase loggerBase4 = loggerBase3;
                                    if (rectM8247a.contains(rect6.centerX(), rect6.centerY())) {
                                        arrayList42.add(obj10);
                                    }
                                    it23 = it24;
                                    str9 = str14;
                                    loggerBase3 = loggerBase4;
                                }
                                Iterator it25 = it23;
                                LoggerBase loggerBase5 = loggerBase3;
                                String str15 = str9;
                                ArrayList arrayList43 = new ArrayList();
                                Iterator it26 = arrayList42.iterator();
                                while (it26.hasNext()) {
                                    Rect rect7 = (Rect) it26.next();
                                    int i24 = tableCell3.f16737g;
                                    int i25 = tableCell3.f16733c;
                                    Iterator it27 = it26;
                                    if (i24 == 1) {
                                        numValueOf = Integer.valueOf(i25);
                                        arrayList7 = arrayList38;
                                    } else {
                                        C5478g it28 = AbstractC11346v1.m20600g(i25, i24 + i25).iterator();
                                        while (true) {
                                            if (!it28.f25227c) {
                                                arrayList7 = arrayList38;
                                                next2 = null;
                                                break;
                                            }
                                            next2 = it28.next();
                                            C5479h c5479h3 = (C5479h) AbstractC7332o.m15723K(((Number) next2).intValue(), arrayList38);
                                            arrayList7 = arrayList38;
                                            if (c5479h3 != null && c5479h3.m13017f(rect7.centerX())) {
                                                break;
                                            }
                                            arrayList38 = arrayList7;
                                        }
                                        numValueOf = (Integer) next2;
                                    }
                                    if (numValueOf != null) {
                                        arrayList43.add(numValueOf);
                                    }
                                    it26 = it27;
                                    arrayList38 = arrayList7;
                                }
                                ArrayList arrayList44 = arrayList38;
                                ArrayList arrayList45 = new ArrayList(AbstractC7333p.m15774d(arrayList43, 10));
                                Iterator it29 = arrayList43.iterator();
                                while (it29.hasNext()) {
                                    arrayList45.add(new Pair(Integer.valueOf(tableCell3.f16732b), Integer.valueOf(((Number) it29.next()).intValue())));
                                }
                                AbstractC7337t.m15788r(arrayList41, arrayList45);
                                it23 = it25;
                                arrayList38 = arrayList44;
                                str9 = str15;
                                loggerBase3 = loggerBase5;
                            }
                            LoggerBase loggerBase6 = loggerBase3;
                            String str16 = str9;
                            Set setM15711A0 = AbstractC7332o.m15711A0(arrayList41);
                            ArrayList arrayList46 = new ArrayList();
                            for (Object obj11 : list7) {
                                if (!AbstractC12165o.m21648C(((TableCell) obj11).m7903c())) {
                                    arrayList46.add(obj11);
                                }
                            }
                            ArrayList arrayList47 = new ArrayList(AbstractC7333p.m15774d(arrayList46, 10));
                            Iterator it30 = arrayList46.iterator();
                            while (it30.hasNext()) {
                                arrayList47.add(Integer.valueOf(((TableCell) it30.next()).f16732b));
                            }
                            Set set = setM15711A0;
                            ArrayList arrayList48 = new ArrayList(AbstractC7333p.m15774d(set, 10));
                            Iterator it31 = set.iterator();
                            while (it31.hasNext()) {
                                arrayList48.add(Integer.valueOf(((Number) ((Pair) it31.next()).f28131a).intValue()));
                            }
                            int size2 = AbstractC7332o.m15712B(AbstractC7332o.m15744f0(arrayList47, arrayList48)).size();
                            C5479h c5479hM20600g2 = AbstractC11346v1.m20600g(0, i23);
                            ArrayList arrayList49 = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g2, 10));
                            C5478g it32 = c5479hM20600g2.iterator();
                            while (it32.f25227c) {
                                int iNextInt3 = it32.nextInt();
                                if ((set instanceof Collection) && set.isEmpty()) {
                                    i14 = 0;
                                } else {
                                    Iterator it33 = set.iterator();
                                    i14 = 0;
                                    while (it33.hasNext()) {
                                        Set set2 = set;
                                        if (((Number) ((Pair) it33.next()).f28132b).intValue() == iNextInt3 && (i14 = i14 + 1) < 0) {
                                            AbstractC7333p.m15784n();
                                            throw null;
                                        }
                                        set = set2;
                                    }
                                }
                                Set set3 = set;
                                arrayList49.add(Integer.valueOf(i14));
                                set = set3;
                            }
                            C5479h c5479hM15777g = AbstractC7333p.m15777g(arrayList49);
                            ArrayList arrayList50 = new ArrayList();
                            C5478g it34 = c5479hM15777g.iterator();
                            while (it34.f25227c) {
                                Object next7 = it34.next();
                                int iIntValue = ((Number) next7).intValue();
                                if (size2 > 0 && ((Number) arrayList49.get(iIntValue)).intValue() >= size2 * 0.75f) {
                                    arrayList50.add(next7);
                                }
                            }
                            StringBuilder sb2 = new StringBuilder("table ");
                            sb2.append(rect4);
                            sb2.append(" (");
                            sb2.append(str11);
                            sb2.append("): shape=");
                            AbstractC6317a.m14178v(sb2, i22, "x", i23, ", contentRows=");
                            sb2.append(size2);
                            sb2.append(", iconCellsPerColumn=");
                            sb2.append(arrayList49);
                            String string = sb2.toString();
                            if (arrayList50.isEmpty()) {
                                ArrayList arrayList51 = new ArrayList();
                                for (Object obj12 : arrayList2) {
                                    Rect rect8 = (Rect) obj12;
                                    if (rect4.contains(rect8.centerX(), rect8.centerY())) {
                                        arrayList51.add(obj12);
                                    }
                                }
                                loggerBase3 = loggerBase6;
                                loggerBase3.mo6511c(string + " -> no icon column; icon/image boxes inside the table: " + arrayList51.size(), new Object[0]);
                                loggerBase3.m6514d("boxes inside " + rect4 + str16 + AbstractC7332o.m15727O(arrayList51, null, null, null, new C5685a(19), 31), new Object[0]);
                                str9 = str16;
                                i11 = i22;
                            } else {
                                String str17 = str16;
                                loggerBase3 = loggerBase6;
                                ArrayList arrayList52 = new ArrayList();
                                Iterator it35 = arrayList50.iterator();
                                while (it35.hasNext()) {
                                    Object next8 = it35.next();
                                    Iterator it36 = it35;
                                    int iIntValue2 = ((Number) next8).intValue();
                                    if (arrayList32.isEmpty()) {
                                        str2 = str17;
                                        i12 = i22;
                                        break;
                                    }
                                    Iterator it37 = arrayList32.iterator();
                                    while (true) {
                                        if (!it37.hasNext()) {
                                            str2 = str17;
                                            i12 = i22;
                                            break;
                                            break;
                                        }
                                        str2 = str17;
                                        TableCell tableCell4 = (TableCell) it37.next();
                                        i12 = i22;
                                        if (tableCell4.f16733c == iIntValue2 && !AbstractC12165o.m21648C(tableCell4.m7903c())) {
                                            if (!setM15711A0.contains(new Pair(Integer.valueOf(tableCell4.f16732b), Integer.valueOf(iIntValue2)))) {
                                                arrayList52.add(next8);
                                                break;
                                            }
                                        }
                                        i22 = i12;
                                        str17 = str2;
                                        iIntValue2 = iIntValue2;
                                    }
                                    it35 = it36;
                                    i22 = i12;
                                    str17 = str2;
                                }
                                str9 = str17;
                                i11 = i22;
                                List listM15741c0 = AbstractC7332o.m15741c0(AbstractC7332o.m15711A0(arrayList52), arrayList50);
                                if (listM15741c0.isEmpty()) {
                                    loggerBase3.mo6511c(string + ", icon/image columns=" + arrayList50 + ", labelled=" + arrayList52 + " -> every icon column has a label-only cell, pictogram columns of a table; keeping the table", new Object[0]);
                                } else {
                                    loggerBase3.mo6511c(string + ", icon/image columns=" + arrayList50 + ", labelled=" + arrayList52 + " -> columns " + listM15741c0 + " are icons only, it is a list; dropping the table", new Object[0]);
                                }
                                loggerBase3 = loggerBase3;
                                it19 = it;
                                arrayList29 = arrayList2;
                                arrayList22 = arrayList22;
                                arrayList26 = arrayList26;
                                arrayList4 = arrayList37;
                            }
                            ArrayList arrayList53 = new ArrayList();
                            for (Object obj13 : list7) {
                                TableCell tableCell5 = (TableCell) obj13;
                                if (tableCell5.f16736f == 1 && !AbstractC12165o.m21648C(tableCell5.m7903c()) && !tableCell5.f16731a.isEmpty()) {
                                    arrayList53.add(obj13);
                                }
                            }
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            for (Object obj14 : arrayList53) {
                                Integer numValueOf3 = Integer.valueOf(((TableCell) obj14).f16732b);
                                Object arrayList54 = linkedHashMap4.get(numValueOf3);
                                if (arrayList54 == null) {
                                    arrayList54 = new ArrayList();
                                    linkedHashMap4.put(numValueOf3, arrayList54);
                                }
                                ((List) arrayList54).add(obj14);
                            }
                            Collection<List> collectionValues = linkedHashMap4.values();
                            ArrayList arrayList55 = new ArrayList(AbstractC7333p.m15774d(collectionValues, 10));
                            for (List list8 : collectionValues) {
                                Rect rect9 = new Rect(((TableCell) AbstractC7332o.m15720H(list8)).f16731a);
                                Iterator it38 = list8.iterator();
                                while (it38.hasNext()) {
                                    rect9.union(((TableCell) it38.next()).f16731a);
                                }
                                arrayList55.add(rect9);
                            }
                            if (arrayList55.size() >= 3) {
                                ArrayList arrayList56 = new ArrayList();
                                for (Object obj15 : arrayList2) {
                                    Rect rect10 = (Rect) obj15;
                                    if (list7.isEmpty()) {
                                        arrayList6 = arrayList55;
                                        arrayList56.add(obj15);
                                    } else {
                                        Iterator it39 = list7.iterator();
                                        while (true) {
                                            if (it39.hasNext()) {
                                                arrayList6 = arrayList55;
                                                if (!TableIconColumnFilter.m8247a((TableCell) it39.next(), rect4).contains(rect10.centerX(), rect10.centerY())) {
                                                    arrayList55 = arrayList6;
                                                }
                                            } else {
                                                arrayList6 = arrayList55;
                                                arrayList56.add(obj15);
                                            }
                                        }
                                    }
                                    arrayList55 = arrayList6;
                                }
                                ArrayList arrayList57 = arrayList55;
                                List listM15780j = AbstractC7333p.m15780j(new Pair("left", new C0934w(8)), new Pair("right", new C0934w(9)));
                                StringBuilder sb3 = new StringBuilder("table ");
                                sb3.append(rect4);
                                sb3.append(" (");
                                sb3.append(str11);
                                sb3.append("): shape=");
                                String strM156h = AbstractC0073a.m156h(i11, i23, "x", sb3);
                                if (!listM15780j.isEmpty()) {
                                    Iterator it40 = listM15780j.iterator();
                                    while (true) {
                                        if (it40.hasNext()) {
                                            Pair pair = (Pair) it40.next();
                                            String str18 = (String) pair.f28131a;
                                            Function2 function2 = (Function2) pair.f28132b;
                                            ArrayList arrayList58 = new ArrayList();
                                            Iterator it41 = arrayList56.iterator();
                                            while (it41.hasNext()) {
                                                Object next9 = it41.next();
                                                Rect rect11 = (Rect) next9;
                                                if (arrayList57.isEmpty()) {
                                                    arrayList5 = arrayList56;
                                                    it3 = it40;
                                                    it4 = it41;
                                                    break;
                                                }
                                                Iterator it42 = arrayList57.iterator();
                                                while (true) {
                                                    if (!it42.hasNext()) {
                                                        arrayList5 = arrayList56;
                                                        it3 = it40;
                                                        it4 = it41;
                                                        break;
                                                        break;
                                                    }
                                                    Rect rect12 = (Rect) it42.next();
                                                    arrayList5 = arrayList56;
                                                    int i26 = rect12.top;
                                                    it3 = it40;
                                                    int i27 = rect12.bottom;
                                                    it4 = it41;
                                                    int iCenterY2 = rect11.centerY();
                                                    if (i26 <= iCenterY2 && iCenterY2 < i27 && ((Boolean) function2.invoke(rect12, rect11)).booleanValue()) {
                                                        arrayList58.add(next9);
                                                        break;
                                                    }
                                                    arrayList56 = arrayList5;
                                                    it40 = it3;
                                                    it41 = it4;
                                                }
                                                arrayList56 = arrayList5;
                                                it40 = it3;
                                                it41 = it4;
                                            }
                                            ArrayList arrayList59 = arrayList56;
                                            Iterator it43 = it40;
                                            ArrayList arrayList60 = new ArrayList(AbstractC7333p.m15774d(arrayList58, 10));
                                            Iterator it44 = arrayList58.iterator();
                                            while (it44.hasNext()) {
                                                Rect rect13 = (Rect) it44.next();
                                                ArrayList arrayList61 = new ArrayList();
                                                for (Object obj16 : arrayList58) {
                                                    Rect rect14 = (Rect) obj16;
                                                    Iterator it45 = it44;
                                                    int i28 = rect14.left;
                                                    int i29 = rect14.right;
                                                    ArrayList arrayList62 = arrayList58;
                                                    int iCenterX2 = rect13.centerX();
                                                    if (i28 <= iCenterX2 && iCenterX2 <= i29) {
                                                        arrayList61.add(obj16);
                                                    }
                                                    it44 = it45;
                                                    arrayList58 = arrayList62;
                                                }
                                                arrayList60.add(arrayList61);
                                            }
                                            ArrayList arrayList63 = arrayList58;
                                            Iterator it46 = arrayList60.iterator();
                                            if (it46.hasNext()) {
                                                next = it46.next();
                                                if (it46.hasNext()) {
                                                    int size3 = ((List) next).size();
                                                    do {
                                                        Object next10 = it46.next();
                                                        int size4 = ((List) next10).size();
                                                        if (size3 < size4) {
                                                            next = next10;
                                                            size3 = size4;
                                                        }
                                                    } while (it46.hasNext());
                                                }
                                            } else {
                                                next = null;
                                            }
                                            List list9 = (List) next;
                                            if (list9 == null) {
                                                list9 = C7339v.f30921a;
                                            }
                                            List list10 = list9;
                                            if (arrayList57.isEmpty()) {
                                                i13 = 0;
                                            } else {
                                                Iterator it47 = arrayList57.iterator();
                                                i13 = 0;
                                                while (it47.hasNext()) {
                                                    Rect rect15 = (Rect) it47.next();
                                                    if (list10.isEmpty()) {
                                                        it2 = it47;
                                                        break;
                                                    }
                                                    Iterator it48 = list10.iterator();
                                                    while (true) {
                                                        if (!it48.hasNext()) {
                                                            it2 = it47;
                                                            break;
                                                            break;
                                                        }
                                                        Rect rect16 = (Rect) it48.next();
                                                        int i31 = rect15.top;
                                                        int i32 = rect15.bottom;
                                                        it2 = it47;
                                                        int iCenterY3 = rect16.centerY();
                                                        if (i31 <= iCenterY3 && iCenterY3 < i32 && ((Boolean) function2.invoke(rect15, rect16)).booleanValue()) {
                                                            i13++;
                                                            if (i13 >= 0) {
                                                                break;
                                                            }
                                                            AbstractC7333p.m15784n();
                                                            throw null;
                                                        }
                                                        it47 = it2;
                                                    }
                                                    it47 = it2;
                                                }
                                            }
                                            boolean z13 = ((float) i13) >= ((float) arrayList57.size()) * 0.75f;
                                            if (arrayList63.isEmpty()) {
                                                str3 = str10;
                                            } else {
                                                int size5 = arrayList63.size();
                                                int size6 = list10.size();
                                                int size7 = arrayList57.size();
                                                String str19 = z13 ? "it is a list; dropping the table" : str;
                                                StringBuilder sb4 = new StringBuilder();
                                                sb4.append(strM156h);
                                                sb4.append(ArcCommonLog.TAG_COMMA);
                                                sb4.append(str18);
                                                sb4.append(" side: ");
                                                sb4.append(size5);
                                                sb4.append(" icon/image boxes beside the rows outside the cells, ");
                                                sb4.append(size6);
                                                sb4.append(" stacked at one x beside ");
                                                sb4.append(i13);
                                                str3 = str10;
                                                sb4.append(str3);
                                                sb4.append(size7);
                                                sb4.append(" text rows -> ");
                                                sb4.append(str19);
                                                loggerBase3.mo6511c(sb4.toString(), new Object[0]);
                                                loggerBase3.m6514d(AbstractC10177l0.m19442h(str18, " side stack: ", AbstractC7332o.m15727O(list10, null, null, null, new C5685a(18), 31)), new Object[0]);
                                            }
                                            str10 = str3;
                                            if (z13) {
                                                loggerBase3 = loggerBase3;
                                                it19 = it;
                                                arrayList29 = arrayList2;
                                                arrayList22 = arrayList22;
                                                arrayList26 = arrayList26;
                                                arrayList4 = arrayList37;
                                            } else {
                                                arrayList56 = arrayList59;
                                                it40 = it43;
                                            }
                                        }
                                    }
                                }
                            }
                            arrayList3 = arrayList37;
                            arrayList3.add(next6);
                            arrayList4 = arrayList3;
                            loggerBase3 = loggerBase3;
                            it19 = it;
                            arrayList29 = arrayList2;
                            arrayList22 = arrayList22;
                            arrayList26 = arrayList26;
                        }
                        str10 = str10;
                        str9 = str9;
                        arrayList31 = arrayList4;
                    } else {
                        it = it19;
                        arrayList2 = arrayList29;
                    }
                    arrayList3 = arrayList31;
                    arrayList3.add(next6);
                    arrayList4 = arrayList3;
                    loggerBase3 = loggerBase3;
                    it19 = it;
                    arrayList29 = arrayList2;
                    arrayList22 = arrayList22;
                    arrayList26 = arrayList26;
                    str10 = str10;
                    str9 = str9;
                    arrayList31 = arrayList4;
                }
                arrayList = arrayList22;
                list3 = arrayList31;
            }
            ArrayList arrayList64 = arrayList26;
            str5 = str9;
            TableGridViewFilter.f17533a.getClass();
            ArrayList arrayListM8245a = TableGridViewFilter.m8245a(list3, arrayList, arrayList64);
            TableListViewFilter tableListViewFilter = TableListViewFilter.f17537a;
            int width = bitmap.getWidth();
            tableListViewFilter.getClass();
            arrayList9 = new ArrayList();
            it5 = arrayListM8245a.iterator();
            while (it5.hasNext()) {
                next4 = it5.next();
                onScreenEntity = (OnScreenEntity) next4;
                if (onScreenEntity instanceof TableEntity) {
                    tableEntity = (TableEntity) onScreenEntity;
                    list5 = tableEntity.f16742e;
                    if (list5.isEmpty()) {
                        it9 = it5;
                        arrayList15 = arrayList9;
                        obj = next4;
                        str5 = str5;
                        z9 = false;
                    } else {
                        TableListViewFilter.f17537a.getClass();
                        loggerBase = TableListViewFilter.f17538b;
                        str7 = tableEntity.f16743f;
                        rect = tableEntity.f16738a;
                        i17 = tableEntity.f16741d;
                        i18 = tableEntity.f16740c;
                        arrayList16 = new ArrayList();
                        for (Object obj17 : list5) {
                            if (!AbstractC12165o.m21648C(((TableCell) obj17).m7903c())) {
                                arrayList16.add(obj17);
                            }
                        }
                        it9 = it5;
                        arrayList17 = new ArrayList(AbstractC7333p.m15774d(arrayList16, 10));
                        it10 = arrayList16.iterator();
                        while (it10.hasNext()) {
                            arrayList17.add(Integer.valueOf(((TableCell) it10.next()).f16732b));
                        }
                        size = AbstractC7332o.m15712B(arrayList17).size();
                        if (size < 2) {
                            StringBuilder sb5 = new StringBuilder("table ");
                            sb5.append(rect);
                            sb5.append(" (");
                            sb5.append(str7);
                            sb5.append("): shape=");
                            AbstractC6317a.m14178v(sb5, i18, "x", i17, ", textRows=");
                            loggerBase.mo6511c(AbstractC6317a.m14169m(sb5, size, " -> fewer than 2 rows with text, a table has at least a header row and a data row; dropping the table"), new Object[0]);
                            arrayList15 = arrayList9;
                            obj = next4;
                            z9 = false;
                            str5 = str5;
                            z12 = true;
                        } else {
                            C5479h c5479hM20600g3 = AbstractC11346v1.m20600g(0, i17);
                            arrayList18 = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g3, 10));
                            it11 = c5479hM20600g3.iterator();
                            while (it11.f25227c) {
                                iNextInt = it11.nextInt();
                                if (arrayList16.isEmpty()) {
                                    i19 = 0;
                                } else {
                                    it13 = arrayList16.iterator();
                                    i19 = 0;
                                    while (it13.hasNext()) {
                                        C5478g c5478g3 = it11;
                                        tableCell = (TableCell) it13.next();
                                        Iterator it49 = it13;
                                        i21 = tableCell.f16733c;
                                        if (iNextInt >= tableCell.f16737g + i21 && i21 <= iNextInt && (i19 = i19 + 1) < 0) {
                                            AbstractC7333p.m15784n();
                                            throw th2;
                                        }
                                        it13 = it49;
                                        it11 = c5478g3;
                                    }
                                }
                                C5478g c5478g4 = it11;
                                arrayList18.add(Integer.valueOf(i19));
                                it11 = c5478g4;
                            }
                            C5479h c5479hM15777g2 = AbstractC7333p.m15777g(arrayList18);
                            arrayList19 = new ArrayList();
                            it12 = c5479hM15777g2.iterator();
                            while (it12.f25227c) {
                                next5 = it12.next();
                                C5478g c5478g5 = it12;
                                if (((Number) arrayList18.get(((Number) next5).intValue())).intValue() > i18 * 0.3f) {
                                    arrayList19.add(next5);
                                }
                                it12 = c5478g5;
                            }
                            if (arrayList19.size() == 1 || width <= 0) {
                                arrayList15 = arrayList9;
                                obj = next4;
                                str5 = str5;
                                z9 = false;
                                z12 = false;
                            } else {
                                int iIntValue3 = ((Number) AbstractC7332o.m15749k0(arrayList19)).intValue();
                                ArrayList arrayList65 = new ArrayList();
                                Iterator it50 = arrayList16.iterator();
                                while (it50.hasNext()) {
                                    Iterator it51 = it50;
                                    Object next11 = it51.next();
                                    ArrayList arrayList66 = arrayList9;
                                    TableCell tableCell6 = (TableCell) next11;
                                    Object obj18 = next4;
                                    int i33 = tableCell6.f16733c;
                                    LoggerBase loggerBase7 = loggerBase;
                                    if (iIntValue3 < tableCell6.f16737g + i33 && i33 <= iIntValue3 && !tableCell6.f16731a.isEmpty()) {
                                        arrayList65.add(next11);
                                    }
                                    it50 = it51;
                                    arrayList9 = arrayList66;
                                    next4 = obj18;
                                    loggerBase = loggerBase7;
                                }
                                arrayList15 = arrayList9;
                                obj = next4;
                                LoggerBase loggerBase8 = loggerBase;
                                ArrayList arrayList67 = new ArrayList(AbstractC7333p.m15774d(arrayList65, 10));
                                Iterator it52 = arrayList65.iterator();
                                while (it52.hasNext()) {
                                    arrayList67.add(((TableCell) it52.next()).f16731a);
                                }
                                if (arrayList67.isEmpty()) {
                                    str5 = str5;
                                    z12 = false;
                                    z9 = false;
                                } else {
                                    Iterator it53 = arrayList67.iterator();
                                    if (!it53.hasNext()) {
                                        throw new UnsupportedOperationException("Empty collection can't be reduced.");
                                    }
                                    Object next12 = it53.next();
                                    while (it53.hasNext()) {
                                        Rect rect17 = (Rect) it53.next();
                                        Rect rect18 = new Rect((Rect) next12);
                                        rect18.union(rect17);
                                        next12 = rect18;
                                    }
                                    Rect rect19 = (Rect) next12;
                                    float fWidth = rect19.width() / width;
                                    boolean z14 = fWidth >= 0.8f;
                                    String str20 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fWidth)}, 1));
                                    String str21 = z14 ? "a full-width single text column, it is a list; dropping the table" : str;
                                    StringBuilder sb6 = new StringBuilder("table ");
                                    sb6.append(rect);
                                    sb6.append(" (");
                                    sb6.append(str7);
                                    sb6.append("): shape=");
                                    AbstractC6317a.m14178v(sb6, i18, "x", i17, ", textCellsPerColumn=");
                                    sb6.append(arrayList18);
                                    sb6.append(", text cells of column ");
                                    sb6.append(iIntValue3);
                                    sb6.append(" span ");
                                    sb6.append(rect19);
                                    sb6.append(" = ");
                                    sb6.append(str20);
                                    sb6.append(" of screen -> ");
                                    sb6.append(str21);
                                    loggerBase8.mo6511c(sb6.toString(), new Object[0]);
                                    String strM15727O = AbstractC7332o.m15727O(arrayList67, null, null, null, new C5685a(20), 31);
                                    StringBuilder sb7 = new StringBuilder("text cells of column ");
                                    sb7.append(iIntValue3);
                                    str5 = str5;
                                    sb7.append(str5);
                                    sb7.append(strM15727O);
                                    String string2 = sb7.toString();
                                    z9 = false;
                                    loggerBase8.m6514d(string2, new Object[0]);
                                    z12 = z14;
                                }
                            }
                        }
                        if (z12) {
                            z11 = true;
                        }
                    }
                    z11 = z9;
                } else {
                    it9 = it5;
                    arrayList15 = arrayList9;
                    obj = next4;
                    str5 = str5;
                    z9 = false;
                    z11 = z9;
                }
                if (z11) {
                    arrayList9 = arrayList15;
                } else {
                    arrayList9 = arrayList15;
                    arrayList9.add(obj);
                }
                it5 = it9;
            }
            TableThousandsSeparatorFixer.f17539a.getClass();
            arrayList10 = new ArrayList(AbstractC7333p.m15774d(arrayList9, 10));
            for (?? M7904e : arrayList9) {
                if (M7904e instanceof TableEntity) {
                    M7904e = (TableEntity) M7904e;
                    TableThousandsSeparatorFixer.f17539a.getClass();
                    C12163m c12163m = TableThousandsSeparatorFixer.f17540b;
                    list4 = M7904e.f16742e;
                    iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(list4, 10));
                    if (iM15647a < 16) {
                        iM15647a = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iM15647a);
                    for (Object obj19 : list4) {
                        linkedHashMap.put(obj19, AbstractC12165o.m21669X(((TableCell) obj19).m7903c()).toString());
                    }
                    linkedHashMap2 = new LinkedHashMap();
                    for (Object obj20 : list4) {
                        numValueOf2 = Integer.valueOf(((TableCell) obj20).f16733c);
                        arrayList14 = linkedHashMap2.get(numValueOf2);
                        if (arrayList14 == null) {
                            arrayList14 = new ArrayList();
                            linkedHashMap2.put(numValueOf2, arrayList14);
                        }
                        ((List) arrayList14).add(obj20);
                    }
                    linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                        List list11 = (List) entry.getValue();
                        arrayList12 = new ArrayList(AbstractC7333p.m15774d(list11, 10));
                        it6 = list11.iterator();
                        while (it6.hasNext()) {
                            arrayList12.add((String) AbstractC7313b0.m15637d((TableCell) it6.next(), linkedHashMap));
                        }
                        arrayList13 = new ArrayList();
                        for (Object obj21 : arrayList12) {
                            if (TableThousandsSeparatorFixer.f17542d.m21642d((String) obj21)) {
                                arrayList13.add(obj21);
                            }
                        }
                        if (arrayList13.isEmpty()) {
                            it7 = arrayList13.iterator();
                            while (it7.hasNext()) {
                                if (TableThousandsSeparatorFixer.f17541c.m21642d((String) it7.next())) {
                                    if (arrayList13.isEmpty()) {
                                        it8 = arrayList13.iterator();
                                        while (true) {
                                            if (it8.hasNext()) {
                                                str6 = (String) it8.next();
                                                if (!AbstractC12165o.m21673t(str6, '.') && !c12163m.m21642d(str6)) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                                    break;
                                }
                            }
                        }
                    }
                    setKeySet = linkedHashMap3.keySet();
                    if (setKeySet.isEmpty()) {
                        arrayList11 = new ArrayList(AbstractC7333p.m15774d(list4, 10));
                        i16 = 0;
                        for (TableCell tableCellM7901a : list4) {
                            String str22 = (String) AbstractC7313b0.m15637d(tableCellM7901a, linkedHashMap);
                            if (!setKeySet.contains(Integer.valueOf(tableCellM7901a.f16733c)) && AbstractC12165o.m21673t(str22, '.') && c12163m.m21642d(str22)) {
                                i16++;
                                tableCellM7901a = TableCell.m7901a(tableCellM7901a, AbstractC12172v.m21692m(str22, '.', ','));
                            }
                            arrayList11.add(tableCellM7901a);
                        }
                        if (i16 == 0) {
                            LoggerBase loggerBase9 = TableThousandsSeparatorFixer.f17543e;
                            Rect rect20 = M7904e.f16738a;
                            String str23 = M7904e.f16743f;
                            StringBuilder sb8 = new StringBuilder("table ");
                            sb8.append(rect20);
                            sb8.append(" (");
                            sb8.append(str23);
                            sb8.append("): restored thousands separators in ");
                            loggerBase9.mo6511c(AbstractC6317a.m14169m(sb8, i16, " cell(s)"), new Object[0]);
                            M7904e = TableEntity.m7904e(M7904e, arrayList11);
                        }
                    }
                }
                arrayList10.add(M7904e);
            }
            c8952a.invoke(new Snapshot(screenAiOption, PipelineState.END, AbstractC7332o.m15754p0(arrayList10, AbstractC11726g0.m21020a(new C8576e(21), new C8576e(22))), th2));
            return Unit.f28134a;
        }
        list2 = listMo8047b;
        str = "keeping the table";
        th2 = null;
        arrayList = arrayList22;
        list3 = list2;
        ArrayList arrayList68 = arrayList26;
        str5 = str9;
        TableGridViewFilter.f17533a.getClass();
        ArrayList arrayListM8245a2 = TableGridViewFilter.m8245a(list3, arrayList, arrayList68);
        TableListViewFilter tableListViewFilter2 = TableListViewFilter.f17537a;
        int width2 = bitmap.getWidth();
        tableListViewFilter2.getClass();
        arrayList9 = new ArrayList();
        it5 = arrayListM8245a2.iterator();
        while (it5.hasNext()) {
            next4 = it5.next();
            onScreenEntity = (OnScreenEntity) next4;
            if (onScreenEntity instanceof TableEntity) {
                tableEntity = (TableEntity) onScreenEntity;
                list5 = tableEntity.f16742e;
                if (list5.isEmpty()) {
                    TableListViewFilter.f17537a.getClass();
                    loggerBase = TableListViewFilter.f17538b;
                    str7 = tableEntity.f16743f;
                    rect = tableEntity.f16738a;
                    i17 = tableEntity.f16741d;
                    i18 = tableEntity.f16740c;
                    arrayList16 = new ArrayList();
                    while (r5.hasNext()) {
                        if (!AbstractC12165o.m21648C(((TableCell) obj17).m7903c())) {
                            arrayList16.add(obj17);
                        }
                    }
                    it9 = it5;
                    arrayList17 = new ArrayList(AbstractC7333p.m15774d(arrayList16, 10));
                    it10 = arrayList16.iterator();
                    while (it10.hasNext()) {
                        arrayList17.add(Integer.valueOf(((TableCell) it10.next()).f16732b));
                    }
                    size = AbstractC7332o.m15712B(arrayList17).size();
                    if (size < 2) {
                        StringBuilder sb9 = new StringBuilder("table ");
                        sb9.append(rect);
                        sb9.append(" (");
                        sb9.append(str7);
                        sb9.append("): shape=");
                        AbstractC6317a.m14178v(sb9, i18, "x", i17, ", textRows=");
                        loggerBase.mo6511c(AbstractC6317a.m14169m(sb9, size, " -> fewer than 2 rows with text, a table has at least a header row and a data row; dropping the table"), new Object[0]);
                        arrayList15 = arrayList9;
                        obj = next4;
                        z9 = false;
                        str5 = str5;
                        z12 = true;
                    } else {
                        C5479h c5479hM20600g4 = AbstractC11346v1.m20600g(0, i17);
                        arrayList18 = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g4, 10));
                        it11 = c5479hM20600g4.iterator();
                        while (it11.f25227c) {
                            iNextInt = it11.nextInt();
                            if (arrayList16.isEmpty()) {
                                i19 = 0;
                            } else {
                                it13 = arrayList16.iterator();
                                i19 = 0;
                                while (it13.hasNext()) {
                                    C5478g c5478g6 = it11;
                                    tableCell = (TableCell) it13.next();
                                    Iterator it410 = it13;
                                    i21 = tableCell.f16733c;
                                    if (iNextInt >= tableCell.f16737g + i21) {
                                    }
                                    it13 = it410;
                                    it11 = c5478g6;
                                }
                            }
                            C5478g c5478g7 = it11;
                            arrayList18.add(Integer.valueOf(i19));
                            it11 = c5478g7;
                        }
                        C5479h c5479hM15777g3 = AbstractC7333p.m15777g(arrayList18);
                        arrayList19 = new ArrayList();
                        it12 = c5479hM15777g3.iterator();
                        while (it12.f25227c) {
                            next5 = it12.next();
                            C5478g c5478g8 = it12;
                            if (((Number) arrayList18.get(((Number) next5).intValue())).intValue() > i18 * 0.3f) {
                                arrayList19.add(next5);
                            }
                            it12 = c5478g8;
                        }
                        if (arrayList19.size() == 1) {
                            arrayList15 = arrayList9;
                            obj = next4;
                            str5 = str5;
                            z9 = false;
                            z12 = false;
                        } else {
                            arrayList15 = arrayList9;
                            obj = next4;
                            str5 = str5;
                            z9 = false;
                            z12 = false;
                        }
                    }
                    if (z12) {
                        z11 = true;
                    }
                } else {
                    it9 = it5;
                    arrayList15 = arrayList9;
                    obj = next4;
                    str5 = str5;
                    z9 = false;
                }
                z11 = z9;
            } else {
                it9 = it5;
                arrayList15 = arrayList9;
                obj = next4;
                str5 = str5;
                z9 = false;
                z11 = z9;
            }
            if (z11) {
                arrayList9 = arrayList15;
                arrayList9.add(obj);
            } else {
                arrayList9 = arrayList15;
            }
            it5 = it9;
        }
        TableThousandsSeparatorFixer.f17539a.getClass();
        arrayList10 = new ArrayList(AbstractC7333p.m15774d(arrayList9, 10));
        while (r1.hasNext()) {
            if (M7904e instanceof TableEntity) {
                M7904e = (TableEntity) M7904e;
                TableThousandsSeparatorFixer.f17539a.getClass();
                C12163m c12163m2 = TableThousandsSeparatorFixer.f17540b;
                list4 = M7904e.f16742e;
                iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(list4, 10));
                if (iM15647a < 16) {
                    iM15647a = 16;
                }
                linkedHashMap = new LinkedHashMap(iM15647a);
                while (r7.hasNext()) {
                    linkedHashMap.put(obj19, AbstractC12165o.m21669X(((TableCell) obj19).m7903c()).toString());
                }
                linkedHashMap2 = new LinkedHashMap();
                while (r8.hasNext()) {
                    numValueOf2 = Integer.valueOf(((TableCell) obj20).f16733c);
                    arrayList14 = linkedHashMap2.get(numValueOf2);
                    if (arrayList14 == null) {
                        arrayList14 = new ArrayList();
                        linkedHashMap2.put(numValueOf2, arrayList14);
                    }
                    ((List) arrayList14).add(obj20);
                }
                linkedHashMap3 = new LinkedHashMap();
                while (r7.hasNext()) {
                    List list12 = (List) entry.getValue();
                    arrayList12 = new ArrayList(AbstractC7333p.m15774d(list12, 10));
                    it6 = list12.iterator();
                    while (it6.hasNext()) {
                        arrayList12.add((String) AbstractC7313b0.m15637d((TableCell) it6.next(), linkedHashMap));
                    }
                    arrayList13 = new ArrayList();
                    while (r12.hasNext()) {
                        if (TableThousandsSeparatorFixer.f17542d.m21642d((String) obj21)) {
                            arrayList13.add(obj21);
                        }
                    }
                    if (arrayList13.isEmpty()) {
                        it7 = arrayList13.iterator();
                        while (it7.hasNext()) {
                            if (TableThousandsSeparatorFixer.f17541c.m21642d((String) it7.next())) {
                                if (arrayList13.isEmpty()) {
                                    it8 = arrayList13.iterator();
                                    while (true) {
                                        if (it8.hasNext()) {
                                            str6 = (String) it8.next();
                                            if (!AbstractC12165o.m21673t(str6, '.')) {
                                            }
                                        }
                                    }
                                }
                                linkedHashMap3.put(entry.getKey(), entry.getValue());
                                break;
                                break;
                            }
                        }
                    }
                }
                setKeySet = linkedHashMap3.keySet();
                if (setKeySet.isEmpty()) {
                    arrayList11 = new ArrayList(AbstractC7333p.m15774d(list4, 10));
                    i16 = 0;
                    while (r5.hasNext()) {
                        String str24 = (String) AbstractC7313b0.m15637d(tableCellM7901a, linkedHashMap);
                        if (!setKeySet.contains(Integer.valueOf(tableCellM7901a.f16733c))) {
                        }
                        arrayList11.add(tableCellM7901a);
                    }
                    if (i16 == 0) {
                        LoggerBase loggerBase10 = TableThousandsSeparatorFixer.f17543e;
                        Rect rect21 = M7904e.f16738a;
                        String str25 = M7904e.f16743f;
                        StringBuilder sb10 = new StringBuilder("table ");
                        sb10.append(rect21);
                        sb10.append(" (");
                        sb10.append(str25);
                        sb10.append("): restored thousands separators in ");
                        loggerBase10.mo6511c(AbstractC6317a.m14169m(sb10, i16, " cell(s)"), new Object[0]);
                        M7904e = TableEntity.m7904e(M7904e, arrayList11);
                    }
                }
            }
            arrayList10.add(M7904e);
        }
        c8952a.invoke(new Snapshot(screenAiOption, PipelineState.END, AbstractC7332o.m15754p0(arrayList10, AbstractC11726g0.m21020a(new C8576e(21), new C8576e(22))), th2));
        return Unit.f28134a;
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    public final void release() {
        try {
            MocrTableSolutionAdapter mocrTableSolutionAdapter = this.f16469d;
            if (mocrTableSolutionAdapter != null) {
                mocrTableSolutionAdapter.mo8046a(this.f16466a);
            }
        } catch (Throwable th2) {
            AbstractC11267qe.m20541a(th2);
        }
        this.f16469d = null;
    }
}
