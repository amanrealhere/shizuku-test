package com.samsung.android.app.smartcapture.solution.solutionadapter.embedding;

import android.graphics.Rect;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.image.RectUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.app.smartcapture.solution.model.SemanticText;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.encoder.TextEncoder;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.minilm.MiniLmTextEncoder;
import com.samsung.android.app.smartcapture.solution.util.SimilarityUtil;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6867p;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7343z;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11726g0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/FindSemanticTextRect;", "", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FindSemanticTextRect {

    /* JADX INFO: renamed from: c */
    public static final List f17004c;

    /* JADX INFO: renamed from: a */
    public final TextEncoder f17005a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17006b;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/FindSemanticTextRect$Companion;", "", "<init>", "()V", "TAG", "", "MAX_ITERATION", "", "MAX_SENTENCE_LENGTH", "ruleSentenceRandom", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f17004c = AbstractC7333p.m15779i("14(토) 오후 6:30 화 week of 2023-11-13 1/23 Saturday, September 3, 2022 at 7:00, 2022.03.25 월 화 수 목 금 토 일 monday tuesday wednesday thursday friday saturday sunday 오전 오후 am pm 12 1 2 3 4 5 6 7 8 9 10 11 january february march april may june july august september october november december");
    }

    public FindSemanticTextRect(MiniLmTextEncoder textEncoder) {
        AbstractC6405j.m14278f(textEncoder, "textEncoder");
        this.f17005a = textEncoder;
        Logger.f13199a.getClass();
        this.f17006b = Logger.Companion.m6513b("FindSemanticTextRect");
    }

    /* JADX INFO: renamed from: a */
    public static List m8084a(ArrayList arrayList, boolean z9) {
        if (arrayList.isEmpty()) {
            return C7339v.f30921a;
        }
        double dM15736X = AbstractC7332o.m15736X(arrayList);
        double dM15732T = AbstractC7332o.m15732T(arrayList);
        double d11 = dM15732T - dM15736X;
        if (dM15736X != dM15732T) {
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                double dDoubleValue = (((Number) it.next()).doubleValue() - dM15736X) / d11;
                arrayList2.add(Double.valueOf(z9 ? 1.0d - (dDoubleValue * 0.5d) : (dDoubleValue * 0.5d) + 0.5d));
            }
            return arrayList2;
        }
        int size = arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList3.add(Double.valueOf(1.0d));
        }
        return arrayList3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [android.graphics.Rect, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX INFO: renamed from: b */
    public final Rect m8085b(OcrData ocrData) throws Throwable {
        TextEncoder textEncoder;
        Throwable th2 = null;
        if (ocrData == null) {
            return null;
        }
        OcrDataUtils.f13439a.getClass();
        List<OcrData.BlockInfo> listM6707a = OcrDataUtils.m6707a(ocrData);
        ArrayList<SemanticText> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i11 = 0;
        LoggerBase loggerBase = this.f17006b;
        loggerBase.m6514d("SemanticText analyze start", new Object[0]);
        Iterator it = AbstractC7332o.m15755q0(AbstractC7332o.m15754p0(listM6707a, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.FindSemanticTextRect$runSemanticTextList$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                OcrData.BlockInfo blockInfo = (OcrData.BlockInfo) obj2;
                OcrData.BlockInfo blockInfo2 = (OcrData.BlockInfo) obj;
                return AbstractC11726g0.m21021b(Integer.valueOf(blockInfo.getRect().height() * blockInfo.getRect().width()), Integer.valueOf(blockInfo2.getRect().height() * blockInfo2.getRect().width()));
            }
        }), 15).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            textEncoder = this.f17005a;
            if (!zHasNext) {
                break;
            }
            OcrData.BlockInfo blockInfo = (OcrData.BlockInfo) it.next();
            OcrDataUtils.f13439a.getClass();
            ArrayList arrayListM6709c = OcrDataUtils.m6709c(blockInfo);
            ArrayList<OcrDataUtils.Sentence> arrayList3 = new ArrayList();
            for (Object obj : arrayListM6709c) {
                if (((OcrDataUtils.Sentence) obj).f13440a.length() > 2) {
                    arrayList3.add(obj);
                }
            }
            for (OcrDataUtils.Sentence sentence : arrayList3) {
                ArrayList arrayList4 = sentence.f13441b;
                String str = sentence.f13440a;
                float[] fArrMo8094b = textEncoder.mo8094b(str);
                if (fArrMo8094b.length == 0) {
                    fArrMo8094b = null;
                }
                arrayList.add(new SemanticText(arrayList4, str, fArrMo8094b != null ? AbstractC7329l.m15676J(fArrMo8094b, AbstractC11346v1.m20600g(0, 384)) : new float[0]));
            }
        }
        loggerBase.m6514d("Calculate SemanticTextList", new Object[0]);
        for (String str2 : f17004c) {
            List listM15779i = AbstractC7333p.m15779i(new Rect());
            float[] fArrMo8094b2 = textEncoder.mo8094b(str2);
            if (fArrMo8094b2.length == 0) {
                fArrMo8094b2 = null;
            }
            arrayList2.add(new SemanticText(listM15779i, str2, fArrMo8094b2 != null ? AbstractC7329l.m15676J(fArrMo8094b2, AbstractC11346v1.m20600g(0, 384)) : new float[0]));
        }
        loggerBase.m6514d("Calculate semanticRuleList", new Object[0]);
        ArrayList arrayList5 = new ArrayList();
        int i12 = 0;
        for (Object obj2 : arrayList) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                Throwable th3 = th2;
                AbstractC7333p.m15785o();
                throw th3;
            }
            SemanticText semanticText = (SemanticText) obj2;
            float fM8303a = 0.0f;
            int i14 = 0;
            for (Object obj3 : arrayList) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    Throwable th4 = th2;
                    AbstractC7333p.m15785o();
                    throw th4;
                }
                SemanticText semanticText2 = (SemanticText) obj3;
                if (i12 != i14) {
                    SimilarityUtil similarityUtil = SimilarityUtil.f17650a;
                    float[] fArr = semanticText.f16729c;
                    float[] fArr2 = semanticText2.f16729c;
                    similarityUtil.getClass();
                    fM8303a = SimilarityUtil.m8303a(fArr, fArr2) + fM8303a;
                }
                i14 = i15;
                th2 = th2;
            }
            Throwable th5 = th2;
            int i16 = 0;
            for (Object obj4 : arrayList2) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    AbstractC7333p.m15785o();
                    throw th5;
                }
                SimilarityUtil similarityUtil2 = SimilarityUtil.f17650a;
                float[] fArr3 = semanticText.f16729c;
                float[] fArr4 = ((SemanticText) obj4).f16729c;
                similarityUtil2.getClass();
                fM8303a += SimilarityUtil.m8303a(fArr3, fArr4);
                i16 = i17;
            }
            arrayList5.add(Float.valueOf(fM8303a));
            i12 = i13;
            th2 = th5;
        }
        ?? r17 = th2;
        int i18 = 10;
        ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(listM6707a, 10));
        Iterator it2 = listM6707a.iterator();
        while (it2.hasNext()) {
            arrayList6.add(Double.valueOf(((OcrData.BlockInfo) it2.next()).toString().length()));
        }
        int i19 = 1;
        List listM8084a = m8084a(arrayList6, true);
        ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(listM6707a, 10));
        for (OcrData.BlockInfo blockInfo2 : listM6707a) {
            arrayList7.add(Double.valueOf(blockInfo2.getRect().width() * blockInfo2.getRect().height()));
        }
        ArrayList<Pair> arrayListM15715C0 = AbstractC7332o.m15715C0(listM8084a, m8084a(arrayList7, false));
        ArrayList arrayList8 = new ArrayList(AbstractC7333p.m15774d(arrayListM15715C0, 10));
        for (Pair pair : arrayListM15715C0) {
            arrayList8.add(Double.valueOf(((((Number) pair.f28132b).doubleValue() * 1.5d) + ((Number) pair.f28131a).doubleValue()) / 2.5d));
        }
        Rect rect = ((OcrData.BlockInfo) listM6707a.get(arrayList8.indexOf(Double.valueOf(AbstractC7332o.m15732T(arrayList8))))).getRect();
        int size = (int) (((double) arrayList.size()) * 0.5d);
        List listM15754p0 = AbstractC7332o.m15754p0(AbstractC7332o.m15713B0(arrayList5), new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.FindSemanticTextRect$findAndMergeRect$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj5, Object obj6) {
                return AbstractC11726g0.m21021b((Float) ((C7343z) obj6).f30925b, (Float) ((C7343z) obj5).f30925b);
            }
        });
        ArrayList arrayList9 = new ArrayList(AbstractC7333p.m15774d(listM15754p0, 10));
        Iterator it3 = listM15754p0.iterator();
        while (it3.hasNext()) {
            arrayList9.add(Integer.valueOf(((C7343z) it3.next()).f30924a));
        }
        ArrayList arrayList10 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        for (SemanticText semanticText3 : arrayList) {
            RectUtils rectUtils = RectUtils.f13146a;
            List list = semanticText3.f16727a;
            rectUtils.getClass();
            arrayList10.add(RectUtils.m6482b(list));
        }
        Rect rect2 = new Rect(rect);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int iIndexOf = arrayList10.indexOf(rect);
        if (iIndexOf != -1) {
            linkedHashSet.add(Integer.valueOf(iIndexOf));
            loggerBase.mo6511c("init contain sentence: " + ((SemanticText) arrayList.get(iIndexOf)).f16727a, new Object[0]);
        }
        int i21 = 0;
        Rect rect3 = rect2;
        while (i21 < 3) {
            int i22 = i21 + 1;
            loggerBase.mo6511c(AbstractC8471a.m17546g(i22, "--- [Iteration ", "] ---"), new Object[i11]);
            loggerBase.mo6511c(AbstractC2834b.m8492i("Current Rect: ", rect3.toShortString()), new Object[i11]);
            loggerBase.mo6511c("merged Index: " + linkedHashSet, new Object[i11]);
            int i23 = (i21 == 0 || i21 == i19) ? i18 : 5;
            ArrayList arrayList11 = new ArrayList();
            int i24 = i11;
            Rect rect4 = rect3;
            for (Object obj5 : arrayList10) {
                int i25 = i24 + 1;
                if (i24 < 0) {
                    AbstractC7333p.m15785o();
                    throw r17;
                }
                Rect rect5 = (Rect) obj5;
                if (!linkedHashSet.contains(Integer.valueOf(i24)) && !rect5.contains(rect4)) {
                    if (rect4.contains(rect5)) {
                        linkedHashSet.add(Integer.valueOf(i24));
                    } else {
                        double dCenterX = rect5.centerX() - rect4.centerX();
                        double dCenterY = rect5.centerY() - rect4.centerY();
                        double d11 = 2;
                        arrayList11.add(new C6867p(rect5, Integer.valueOf(i24), Double.valueOf(Math.pow(dCenterY, d11) + Math.pow(dCenterX, d11))));
                    }
                }
                rect4 = rect4;
                i24 = i25;
                i22 = i22;
                arrayList9 = arrayList9;
                linkedHashSet = linkedHashSet;
            }
            ArrayList arrayList12 = arrayList9;
            Rect rect6 = rect4;
            LinkedHashSet linkedHashSet2 = linkedHashSet;
            int i26 = i22;
            List<C6867p> listM15755q0 = AbstractC7332o.m15755q0(AbstractC7332o.m15754p0(arrayList11, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.FindSemanticTextRect$findAndMergeRect$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj6, Object obj7) {
                    return AbstractC11726g0.m21021b((Double) ((C6867p) obj6).f29840c, (Double) ((C6867p) obj7).f29840c);
                }
            }), i23);
            if (listM15755q0.isEmpty()) {
                loggerBase.mo6511c("No rect (already all rect combined or no candidates) found. Exiting loop.", new Object[0]);
                return rect6;
            }
            loggerBase.mo6511c(AbstractC8471a.m17545f(listM15755q0.size(), "closestKRects size = "), new Object[0]);
            int i27 = EnumC1814f0.EDITION_MAX_VALUE;
            Rect rect7 = r17;
            int i28 = -1;
            for (C6867p c6867p : listM15755q0) {
                Rect rect8 = (Rect) c6867p.f29838a;
                int iIntValue = ((Number) c6867p.f29839b).intValue();
                ArrayList arrayList13 = arrayList12;
                int iIndexOf2 = arrayList13.indexOf(Integer.valueOf(iIntValue));
                if (iIndexOf2 != -1 && iIndexOf2 < size && iIndexOf2 < i27) {
                    loggerBase.m6514d(((SemanticText) arrayList.get(iIntValue)).f16727a + " --> top ranker = " + iIndexOf2, new Object[0]);
                    i28 = iIntValue;
                    rect7 = rect8;
                    i27 = iIndexOf2;
                }
                arrayList12 = arrayList13;
                rect7 = rect7;
            }
            ArrayList arrayList14 = arrayList12;
            if (rect7 == 0) {
                loggerBase.mo6511c(i23 + " candidates, not find satisfies the top (" + size + ") condition", new Object[0]);
                return r17;
            }
            rect6.union(rect7);
            linkedHashSet2.add(Integer.valueOf(i28));
            loggerBase.mo6511c("new Rect: " + rect6, new Object[0]);
            int i29 = 0;
            for (Object obj6 : arrayList10) {
                int i31 = i29 + 1;
                if (i29 < 0) {
                    AbstractC7333p.m15785o();
                    throw r17;
                }
                Rect rect9 = (Rect) obj6;
                if (!linkedHashSet2.contains(Integer.valueOf(i29)) && rect6.contains(rect9)) {
                    linkedHashSet2.add(Integer.valueOf(i29));
                }
                i29 = i31;
            }
            linkedHashSet = linkedHashSet2;
            rect3 = rect6;
            arrayList9 = arrayList14;
            i21 = i26;
            i18 = 10;
            i19 = 1;
            i11 = 0;
        }
        return rect3;
    }
}
