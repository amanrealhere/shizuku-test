package com.samsung.android.app.smartcapture.solution.solutionadapter.table;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryType;
import com.samsung.android.app.smartcapture.solution.model.TableCell;
import com.samsung.android.app.smartcapture.solution.model.TableEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.SerTableSolutionAdapter;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p200hv.C5477f;
import p200hv.C5479h;
import p257k3.AbstractC6317a;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/SerTableSolutionAdapter;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "<init>", "()V", "TextBand", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SerTableSolutionAdapter implements SolutionAdapter {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f17529b = 0;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f17530a;

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/SerTableSolutionAdapter$Companion;", "", "<init>", "()V", "TAG", "", "SOLUTION", "VISUAL_BAND_MIN_OVERLAP_RATIO", "", "WRAP_MAX_SHARED_COLUMNS", "", "WRAP_MAX_GAP_RATIO", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/SerTableSolutionAdapter$TextBand;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class TextBand {

        /* JADX INFO: renamed from: a */
        public final Rect f17531a;

        /* JADX INFO: renamed from: b */
        public final Set f17532b;

        public TextBand(Rect rect, Set set) {
            this.f17531a = rect;
            this.f17532b = set;
        }
    }

    static {
        new Companion(0);
    }

    public SerTableSolutionAdapter() {
        Logger.f13199a.getClass();
        this.f17530a = Logger.Companion.m6513b("SerTableSolutionAdapter");
    }

    /* JADX INFO: renamed from: c */
    public static int m8244c(final int i11, final List list, final boolean z9) {
        final int i12 = 0;
        final int i13 = 1;
        return ((Number) AbstractC7332o.m15739a0(AbstractC7333p.m15777g(list), AbstractC11726g0.m21020a(new Function1() { // from class: ll.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i14 = i12;
                int i15 = i11;
                boolean z11 = z9;
                List list2 = list;
                int iIntValue = ((Integer) obj).intValue();
                switch (i14) {
                    case 0:
                        int i16 = SerTableSolutionAdapter.f17529b;
                        Rect rect = (Rect) list2.get(iIntValue);
                        C5477f c5479h = z11 ? new C5479h(rect.top, rect.bottom, 1) : new C5477f(rect.left, rect.right, 1);
                        return Integer.valueOf(Math.max(c5479h.f25222a - i15, Math.max(i15 - c5479h.f25223b, 0)));
                    default:
                        int i17 = SerTableSolutionAdapter.f17529b;
                        Rect rect2 = (Rect) list2.get(iIntValue);
                        C5477f c5479h2 = z11 ? new C5479h(rect2.top, rect2.bottom, 1) : new C5477f(rect2.left, rect2.right, 1);
                        return Integer.valueOf(Math.abs(((c5479h2.f25222a + c5479h2.f25223b) / 2) - i15));
                }
            }
        }, new Function1() { // from class: ll.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i14 = i13;
                int i15 = i11;
                boolean z11 = z9;
                List list2 = list;
                int iIntValue = ((Integer) obj).intValue();
                switch (i14) {
                    case 0:
                        int i16 = SerTableSolutionAdapter.f17529b;
                        Rect rect = (Rect) list2.get(iIntValue);
                        C5477f c5479h = z11 ? new C5479h(rect.top, rect.bottom, 1) : new C5477f(rect.left, rect.right, 1);
                        return Integer.valueOf(Math.max(c5479h.f25222a - i15, Math.max(i15 - c5479h.f25223b, 0)));
                    default:
                        int i17 = SerTableSolutionAdapter.f17529b;
                        Rect rect2 = (Rect) list2.get(iIntValue);
                        C5477f c5479h2 = z11 ? new C5479h(rect2.top, rect2.bottom, 1) : new C5477f(rect2.left, rect2.right, 1);
                        return Integer.valueOf(Math.abs(((c5479h2.f25222a + c5479h2.f25223b) / 2) - i15));
                }
            }
        }))).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0303  */
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        ArrayList arrayList;
        ArrayList arrayList2;
        C7339v c7339v;
        ArrayList arrayList3;
        ArrayList arrayList4;
        C7339v c7339v2;
        ArrayList arrayList5;
        int iMin;
        List listM15754p0;
        boolean z9;
        TableEntity tableEntity;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList arrayList6 = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof BoundaryEntity) {
                arrayList6.add(obj);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj2 : arrayList6) {
            if (((BoundaryEntity) obj2).f16662c == BoundaryType.TABLE) {
                arrayList7.add(obj2);
            }
        }
        boolean zIsEmpty = arrayList7.isEmpty();
        C7339v c7339v3 = C7339v.f30921a;
        LoggerBase loggerBase = this.f17530a;
        if (zIsEmpty) {
            loggerBase.mo6511c("no boundary table regions; nothing to reconstruct", new Object[0]);
            return c7339v3;
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj3 : arrayList6) {
            if (((BoundaryEntity) obj3).f16662c == BoundaryType.ROW) {
                arrayList8.add(obj3);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj4 : arrayList6) {
            if (((BoundaryEntity) obj4).f16662c == BoundaryType.COLUMN) {
                arrayList9.add(obj4);
            }
        }
        ArrayList arrayList10 = new ArrayList();
        for (Object obj5 : collectedOnScreenEntityList) {
            if (obj5 instanceof TextEntity) {
                arrayList10.add(obj5);
            }
        }
        loggerBase.mo6511c(AbstractC0073a.m156h(arrayList9.size(), arrayList10.size(), " ocrBlocks=", AbstractC2834b.m8502s("building ", " table(s) from boundary rows=", " columns=", arrayList7.size(), arrayList8.size())), new Object[0]);
        int i11 = 10;
        ArrayList arrayList11 = new ArrayList(AbstractC7333p.m15774d(arrayList7, 10));
        Iterator it = arrayList7.iterator();
        while (it.hasNext()) {
            BoundaryEntity boundaryEntity = (BoundaryEntity) it.next();
            ArrayList arrayList12 = new ArrayList(AbstractC7333p.m15774d(arrayList8, i11));
            Iterator it2 = arrayList8.iterator();
            while (it2.hasNext()) {
                arrayList12.add(((BoundaryEntity) it2.next()).f16660a);
            }
            ArrayList arrayList13 = new ArrayList();
            for (Object obj6 : arrayList12) {
                if (Rect.intersects((Rect) obj6, boundaryEntity.f16660a)) {
                    arrayList13.add(obj6);
                }
            }
            List listM15754p1 = AbstractC7332o.m15754p0(arrayList13, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.table.SerTableSolutionAdapter$buildTable$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj7, Object obj8) {
                    return AbstractC11726g0.m21021b(Integer.valueOf(((Rect) obj7).centerY()), Integer.valueOf(((Rect) obj8).centerY()));
                }
            });
            ArrayList arrayList14 = new ArrayList(AbstractC7333p.m15774d(arrayList9, i11));
            Iterator it3 = arrayList9.iterator();
            while (it3.hasNext()) {
                arrayList14.add(((BoundaryEntity) it3.next()).f16660a);
            }
            ArrayList arrayList15 = new ArrayList();
            for (Object obj7 : arrayList14) {
                if (Rect.intersects((Rect) obj7, boundaryEntity.f16660a)) {
                    arrayList15.add(obj7);
                }
            }
            List listM15754p2 = AbstractC7332o.m15754p0(arrayList15, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.table.SerTableSolutionAdapter$buildTable$$inlined$sortedBy$2
                @Override // java.util.Comparator
                public final int compare(Object obj8, Object obj9) {
                    return AbstractC11726g0.m21021b(Integer.valueOf(((Rect) obj8).centerX()), Integer.valueOf(((Rect) obj9).centerX()));
                }
            });
            ArrayList arrayList16 = new ArrayList();
            Iterator it4 = arrayList10.iterator();
            while (it4.hasNext()) {
                AbstractC7337t.m15788r(arrayList16, ((TextEntity) it4.next()).f16756c.getLineList());
            }
            ArrayList arrayList17 = new ArrayList();
            for (Object obj8 : arrayList16) {
                OcrData.LineInfo lineInfo = (OcrData.LineInfo) obj8;
                ArrayList arrayList18 = arrayList10;
                if (boundaryEntity.f16660a.contains(lineInfo.getRect().centerX(), lineInfo.getRect().centerY())) {
                    arrayList17.add(obj8);
                }
                arrayList10 = arrayList18;
            }
            ArrayList arrayList19 = arrayList10;
            ArrayList arrayList20 = new ArrayList();
            Iterator it5 = arrayList17.iterator();
            while (it5.hasNext()) {
                List<OcrData.WordInfo> wordList = ((OcrData.LineInfo) it5.next()).getWordList();
                Iterator it6 = it;
                ArrayList arrayList21 = new ArrayList(AbstractC7333p.m15774d(wordList, 10));
                for (Iterator it7 = wordList.iterator(); it7.hasNext(); it7 = it7) {
                    OcrData.WordInfo wordInfo = (OcrData.WordInfo) it7.next();
                    arrayList21.add(new Pair(wordInfo.getRect(), Integer.valueOf(listM15754p2.isEmpty() ? 0 : m8244c(wordInfo.getRect().centerX(), listM15754p2, false))));
                }
                AbstractC7337t.m15788r(arrayList20, arrayList21);
                it = it6;
            }
            Iterator it8 = it;
            if (arrayList20.isEmpty()) {
                ArrayList arrayList22 = new ArrayList(AbstractC7333p.m15774d(listM15754p1, 10));
                Iterator it9 = listM15754p1.iterator();
                while (it9.hasNext()) {
                    arrayList22.add(new Rect((Rect) it9.next()));
                }
                arrayList = arrayList8;
                arrayList2 = arrayList17;
                c7339v = c7339v3;
                arrayList3 = arrayList9;
                listM15754p0 = arrayList22;
            } else {
                ArrayList arrayList23 = new ArrayList();
                Iterator it10 = AbstractC7332o.m15754p0(arrayList20, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.table.SerTableSolutionAdapter$refineRowBands$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj9, Object obj10) {
                        return AbstractC11726g0.m21021b(Integer.valueOf(((Rect) ((Pair) obj9).f28131a).centerY()), Integer.valueOf(((Rect) ((Pair) obj10).f28131a).centerY()));
                    }
                }).iterator();
                while (it10.hasNext()) {
                    Pair pair = (Pair) it10.next();
                    Rect rect = (Rect) pair.f28131a;
                    int iIntValue = ((Number) pair.f28132b).intValue();
                    TextBand textBand = (TextBand) AbstractC7332o.m15730R(arrayList23);
                    if (textBand != null) {
                        Rect rect2 = textBand.f17531a;
                        iMin = Math.min(rect2.bottom, rect.bottom) - Math.max(rect2.top, rect.top);
                    } else {
                        iMin = 0;
                    }
                    if (textBand != null) {
                        Rect rect3 = textBand.f17531a;
                        if (iMin >= Math.min(rect3.height(), rect.height()) * 0.5f) {
                            rect3.union(rect);
                            textBand.f17532b.add(Integer.valueOf(iIntValue));
                        } else {
                            arrayList23.add(new TextBand(new Rect(rect), AbstractC7325h0.m15656d(Integer.valueOf(iIntValue))));
                        }
                    } else {
                        arrayList23.add(new TextBand(new Rect(rect), AbstractC7325h0.m15656d(Integer.valueOf(iIntValue))));
                    }
                    it10 = it10;
                    arrayList8 = arrayList8;
                }
                arrayList = arrayList8;
                ArrayList arrayList24 = new ArrayList();
                Iterator it11 = arrayList23.iterator();
                AbstractC6405j.m14277e(it11, "iterator(...)");
                int i12 = 0;
                while (it11.hasNext()) {
                    Object next = it11.next();
                    AbstractC6405j.m14277e(next, "next(...)");
                    TextBand textBand2 = (TextBand) next;
                    Rect rect4 = textBand2.f17531a;
                    Set set = textBand2.f17532b;
                    ArrayList arrayList25 = arrayList23;
                    TextBand textBand3 = (TextBand) AbstractC7332o.m15730R(arrayList24);
                    Iterator it12 = it11;
                    if (textBand3 != null) {
                        Rect rect5 = textBand3.f17531a;
                        Set set2 = textBand3.f17532b;
                        arrayList4 = arrayList17;
                        c7339v2 = c7339v3;
                        Set set3 = set;
                        int size = AbstractC7332o.m15724L(set2, set3).size();
                        int size2 = AbstractC7325h0.m15657e(set2, set3).size() - size;
                        if (size <= 1 && size2 != 0 && rect4.top - rect5.bottom < Math.min(rect5.height(), rect4.height()) * 0.8f) {
                            if (listM15754p1.isEmpty()) {
                                arrayList5 = arrayList9;
                            } else {
                                arrayList5 = arrayList9;
                                if (m8244c(rect5.centerY(), listM15754p1, true) != m8244c(rect4.centerY(), listM15754p1, true)) {
                                }
                                arrayList23 = arrayList25;
                                it11 = it12;
                                arrayList17 = arrayList4;
                                c7339v3 = c7339v2;
                                arrayList9 = arrayList5;
                            }
                            rect5.union(rect4);
                            set2.addAll(set);
                            i12++;
                            arrayList23 = arrayList25;
                            it11 = it12;
                            arrayList17 = arrayList4;
                            c7339v3 = c7339v2;
                            arrayList9 = arrayList5;
                        }
                        arrayList24.add(textBand2);
                        arrayList23 = arrayList25;
                        it11 = it12;
                        arrayList17 = arrayList4;
                        c7339v3 = c7339v2;
                        arrayList9 = arrayList5;
                    } else {
                        arrayList4 = arrayList17;
                        c7339v2 = c7339v3;
                    }
                    arrayList5 = arrayList9;
                    arrayList24.add(textBand2);
                    arrayList23 = arrayList25;
                    it11 = it12;
                    arrayList17 = arrayList4;
                    c7339v3 = c7339v2;
                    arrayList9 = arrayList5;
                }
                ArrayList arrayList26 = arrayList23;
                arrayList2 = arrayList17;
                c7339v = c7339v3;
                arrayList3 = arrayList9;
                ArrayList arrayList27 = new ArrayList();
                for (Object obj9 : listM15754p1) {
                    Rect rect6 = (Rect) obj9;
                    if (!arrayList24.isEmpty()) {
                        Iterator it13 = arrayList24.iterator();
                        do {
                            if (it13.hasNext()) {
                            }
                        } while (!Rect.intersects(((TextBand) it13.next()).f17531a, rect6));
                    }
                    arrayList27.add(obj9);
                }
                int size3 = listM15754p1.size();
                int size4 = arrayList26.size();
                int size5 = arrayList24.size();
                int size6 = arrayList27.size();
                StringBuilder sbM8502s = AbstractC2834b.m8502s("refineRowBands: boundaryBands=", " -> visualBands=", ", wrapMerged=", size3, size4);
                AbstractC6317a.m14178v(sbM8502s, i12, ", rows=", size5, " + emptyBands=");
                sbM8502s.append(size6);
                loggerBase.mo6511c(sbM8502s.toString(), new Object[0]);
                ArrayList arrayList28 = new ArrayList(AbstractC7333p.m15774d(arrayList24, 10));
                Iterator it14 = arrayList24.iterator();
                while (it14.hasNext()) {
                    arrayList28.add(((TextBand) it14.next()).f17531a);
                }
                ArrayList arrayList29 = new ArrayList(AbstractC7333p.m15774d(arrayList27, 10));
                Iterator it15 = arrayList27.iterator();
                while (it15.hasNext()) {
                    arrayList29.add(new Rect((Rect) it15.next()));
                }
                listM15754p0 = AbstractC7332o.m15754p0(AbstractC7332o.m15744f0(arrayList28, arrayList29), new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.table.SerTableSolutionAdapter$refineRowBands$$inlined$sortedBy$2
                    @Override // java.util.Comparator
                    public final int compare(Object obj10, Object obj11) {
                        return AbstractC11726g0.m21021b(Integer.valueOf(((Rect) obj10).centerY()), Integer.valueOf(((Rect) obj11).centerY()));
                    }
                });
            }
            if (listM15754p0.isEmpty() || listM15754p2.isEmpty() || arrayList2.isEmpty()) {
                List list = listM15754p0;
                Rect rect7 = boundaryEntity.f16660a;
                int size7 = list.size();
                int size8 = listM15754p2.size();
                int size9 = arrayList2.size();
                StringBuilder sb2 = new StringBuilder("table ");
                sb2.append(rect7);
                sb2.append(" kept cell-less: rows=");
                sb2.append(size7);
                sb2.append(" columns=");
                z9 = false;
                loggerBase.mo6511c(AbstractC0073a.m156h(size8, size9, " lines=", sb2), new Object[0]);
                tableEntity = new TableEntity(boundaryEntity.f16660a, boundaryEntity.f16661b, list.size(), listM15754p2.size(), c7339v, "SER");
            } else {
                ArrayList<Pair> arrayList30 = new ArrayList();
                Iterator it16 = arrayList2.iterator();
                while (it16.hasNext()) {
                    List<OcrData.WordInfo> wordList2 = ((OcrData.LineInfo) it16.next()).getWordList();
                    ArrayList arrayList31 = new ArrayList(AbstractC7333p.m15774d(wordList2, 10));
                    for (OcrData.WordInfo wordInfo2 : wordList2) {
                        arrayList31.add(new Pair(new Pair(Integer.valueOf(m8244c(wordInfo2.getRect().centerY(), listM15754p0, true)), Integer.valueOf(m8244c(wordInfo2.getRect().centerX(), listM15754p2, false))), wordInfo2));
                    }
                    AbstractC7337t.m15788r(arrayList30, arrayList31);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Pair pair2 : arrayList30) {
                    Pair pair3 = (Pair) pair2.f28131a;
                    Object arrayList32 = linkedHashMap.get(pair3);
                    if (arrayList32 == null) {
                        arrayList32 = new ArrayList();
                        linkedHashMap.put(pair3, arrayList32);
                    }
                    ((List) arrayList32).add((OcrData.WordInfo) pair2.f28132b);
                }
                ArrayList arrayList33 = new ArrayList(listM15754p2.size() * listM15754p0.size());
                int size10 = listM15754p0.size();
                int i13 = 0;
                List list2 = listM15754p0;
                while (i13 < size10) {
                    int size11 = listM15754p2.size();
                    int i14 = 0;
                    List list3 = list2;
                    while (i14 < size11) {
                        List list4 = listM15754p1;
                        List list5 = listM15754p2;
                        List list6 = list3;
                        Rect rect8 = new Rect(((Rect) listM15754p2.get(i14)).left, ((Rect) list3.get(i13)).top, ((Rect) listM15754p2.get(i14)).right, ((Rect) list3.get(i13)).bottom);
                        List list7 = (List) linkedHashMap.get(new Pair(Integer.valueOf(i13), Integer.valueOf(i14)));
                        int i15 = i14;
                        arrayList33.add(new TableCell(rect8, i13, i15, list7 == null ? c7339v : list7, null, 0, 0, 112));
                        i14 = i15 + 1;
                        listM15754p1 = list4;
                        listM15754p2 = list5;
                        list3 = list6;
                    }
                    i13++;
                    list2 = list3;
                }
                List list8 = list2;
                List list9 = listM15754p1;
                List list10 = listM15754p2;
                Rect rect9 = boundaryEntity.f16660a;
                int size12 = list8.size();
                int size13 = list10.size();
                int size14 = list9.size();
                int size15 = linkedHashMap.size();
                int size16 = arrayList33.size();
                int size17 = arrayList2.size();
                StringBuilder sb3 = new StringBuilder("table ");
                sb3.append(rect9);
                sb3.append(": grid=");
                sb3.append(size12);
                sb3.append("x");
                AbstractC6317a.m14178v(sb3, size13, " (boundary rows=", size14, "), filled=");
                AbstractC6317a.m14178v(sb3, size15, "/", size16, " cell(s) from ");
                loggerBase.mo6511c(AbstractC6317a.m14169m(sb3, size17, " line(s)"), new Object[0]);
                tableEntity = new TableEntity(boundaryEntity.f16660a, boundaryEntity.f16661b, list8.size(), list10.size(), arrayList33, "SER");
                z9 = false;
            }
            arrayList11.add(tableEntity);
            arrayList10 = arrayList19;
            it = it8;
            arrayList8 = arrayList;
            c7339v3 = c7339v;
            arrayList9 = arrayList3;
            i11 = 10;
        }
        return arrayList11;
    }
}
