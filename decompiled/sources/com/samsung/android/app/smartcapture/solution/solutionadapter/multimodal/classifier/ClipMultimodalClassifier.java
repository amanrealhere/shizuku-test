package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.smartcapture.baseutil.image.RectUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.SemanticText;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SemanticClass;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip.ClipImageEncoder;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip.ClipTextEncoder;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import lu.C6867p;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import my.C7414b;
import p021ay.AbstractC0878d0;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12453id;
import p610zc.C13107k;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/ClipMultimodalClassifier;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/Classifier;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ClipMultimodalClassifier implements Classifier {

    /* JADX INFO: renamed from: c */
    public static final LinkedHashMap f17172c;

    /* JADX INFO: renamed from: d */
    public static final List f17173d;

    /* JADX INFO: renamed from: e */
    public static final C7414b f17174e;

    /* JADX INFO: renamed from: f */
    public static ClipImageEncoder f17175f;

    /* JADX INFO: renamed from: g */
    public static ClipTextEncoder f17176g;

    /* JADX INFO: renamed from: a */
    public final Configuration.ScreenAiEngineConfiguration f17177a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17178b;

    @Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/ClipMultimodalClassifier$Companion;", "", "<init>", "()V", "TAG", "", "TOP_N", "", "MAX_ITERATION", "classThresholds", "", "", "ruleSentenceRandom", "", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "clipImageEncoder", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/clip/ClipImageEncoder;", "clipTextEncoder", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/clip/ClipTextEncoder;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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
        public static final /* synthetic */ int[] f17179a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f17180b;

        static {
            int[] iArr = new int[Configuration.SmallVisionLanguageModel.values().length];
            try {
                iArr[Configuration.SmallVisionLanguageModel.CLIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f17179a = iArr;
            int[] iArr2 = new int[Classification.values().length];
            try {
                iArr2[Classification.EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Classification.TRANSPORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            f17180b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ClipMultimodalClassifier$initialize$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ClipMultimodalClassifier$initialize$1", m18691f = "ClipMultimodalClassifier.kt", m18692l = {399}, m18693m = "invokeSuspend", m18694v = 1)
    final class C26461 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: H */
        public int f17194H;

        /* JADX INFO: renamed from: M */
        public final /* synthetic */ Context f17196M;

        /* JADX INFO: renamed from: e */
        public C7414b f17197e;

        /* JADX INFO: renamed from: f */
        public ClipMultimodalClassifier f17198f;

        /* JADX INFO: renamed from: s */
        public Context f17199s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26461(Context context, Continuation continuation) {
            super(2, continuation);
            this.f17196M = context;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return ClipMultimodalClassifier.this.new C26461(this.f17196M, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26461) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            ClipMultimodalClassifier clipMultimodalClassifier;
            C7414b c7414b;
            Context context;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f17194H;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                C7414b c7414b2 = ClipMultimodalClassifier.f17174e;
                this.f17197e = c7414b2;
                clipMultimodalClassifier = ClipMultimodalClassifier.this;
                this.f17198f = clipMultimodalClassifier;
                Context context2 = this.f17196M;
                this.f17199s = context2;
                this.f17194H = 1;
                if (c7414b2.mo14314a(this) == enumC9174a) {
                    return enumC9174a;
                }
                c7414b = c7414b2;
                context = context2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = this.f17199s;
                clipMultimodalClassifier = this.f17198f;
                c7414b = this.f17197e;
                AbstractC11267qe.m20542b(obj);
            }
            try {
                ClipMultimodalClassifier.m8112d(clipMultimodalClassifier, context);
                return Unit.f28134a;
            } finally {
                c7414b.mo14315d(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ClipMultimodalClassifier$release$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ClipMultimodalClassifier$release$1", m18691f = "ClipMultimodalClassifier.kt", m18692l = {399}, m18693m = "invokeSuspend", m18694v = 1)
    final class C26471 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public C7414b f17200e;

        /* JADX INFO: renamed from: f */
        public int f17201f;

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return new C26471(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26471) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            C7414b c7414b;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f17201f;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                C7414b c7414b2 = ClipMultimodalClassifier.f17174e;
                this.f17200e = c7414b2;
                this.f17201f = 1;
                if (c7414b2.mo14314a(this) == enumC9174a) {
                    return enumC9174a;
                }
                c7414b = c7414b2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c7414b = this.f17200e;
                AbstractC11267qe.m20542b(obj);
            }
            try {
                ClipTextEncoder clipTextEncoder = ClipMultimodalClassifier.f17176g;
                if (clipTextEncoder != null) {
                    clipTextEncoder.close();
                }
                ClipImageEncoder clipImageEncoder = ClipMultimodalClassifier.f17175f;
                if (clipImageEncoder != null) {
                    clipImageEncoder.m8089c();
                }
                ClipMultimodalClassifier.f17176g = null;
                ClipMultimodalClassifier.f17175f = null;
                return Unit.f28134a;
            } finally {
                c7414b.mo14315d(null);
            }
        }
    }

    static {
        new Companion(0);
        EnumEntries<Classification> enumEntriesM7871a = Classification.m7871a();
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(enumEntriesM7871a, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Classification classification : enumEntriesM7871a) {
            String key = classification.getKey();
            int i11 = WhenMappings.f17180b[classification.ordinal()];
            linkedHashMap.put(key, Float.valueOf(i11 != 1 ? i11 != 2 ? 0.5f : 0.92f : 0.8f));
        }
        f17172c = linkedHashMap;
        f17173d = AbstractC7333p.m15780j("14(토) 오후 6:30 화 week of 2023-11-13 1/23 Saturday, September 3, 2022 at 7:00, 2022.03.25", "월 화 수 목 금 토 일 monday tuesday wednesday thursday friday saturday sunday", "오전 오후 am pm 12 1 2 3 4 5 6 7 8 9 10 11", "january february march april may june july august september october november december");
        f17174e = new C7414b();
    }

    public ClipMultimodalClassifier(Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        this.f17177a = screenAiEngineConfiguration;
        Logger.f13199a.getClass();
        this.f17178b = Logger.Companion.m6513b("ClipMultimodalClassifier");
    }

    /* JADX INFO: renamed from: b */
    public static final Rect m8110b(ClipMultimodalClassifier clipMultimodalClassifier, ArrayList arrayList, ArrayList arrayList2, Rect rect, int i11) throws Throwable {
        Throwable th2;
        Rect rect2;
        LoggerBase loggerBase = clipMultimodalClassifier.f17178b;
        int i12 = 10;
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SemanticText semanticText = (SemanticText) it.next();
            RectUtils rectUtils = RectUtils.f13146a;
            List list = semanticText.f16727a;
            rectUtils.getClass();
            arrayList3.add(RectUtils.m6482b(list));
        }
        Rect rect3 = new Rect(rect);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int iIndexOf = arrayList3.indexOf(rect);
        int i13 = 0;
        if (iIndexOf != -1) {
            linkedHashSet.add(Integer.valueOf(iIndexOf));
            loggerBase.mo6511c("init contain sentence: " + ((SemanticText) arrayList.get(iIndexOf)).f16727a, new Object[0]);
        }
        int i14 = 0;
        while (i14 < 3) {
            int i15 = i14 + 1;
            loggerBase.mo6511c(AbstractC8471a.m17546g(i15, "--- [Iteration ", "] ---"), new Object[i13]);
            loggerBase.mo6511c(AbstractC2834b.m8492i("Current Rect: ", rect3.toShortString()), new Object[i13]);
            loggerBase.mo6511c("merged Index: " + linkedHashSet, new Object[i13]);
            int i16 = (i14 == 0 || i14 == 1) ? i12 : 5;
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList3.iterator();
            int i17 = i13;
            while (true) {
                th2 = null;
                if (it2.hasNext()) {
                    Object next = it2.next();
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        AbstractC7333p.m15785o();
                        throw null;
                    }
                    Rect rect4 = (Rect) next;
                    if (linkedHashSet.contains(Integer.valueOf(i17)) || rect4.contains(rect3)) {
                        rect2 = rect3;
                    } else if (rect3.contains(rect4)) {
                        linkedHashSet.add(Integer.valueOf(i17));
                        rect2 = rect3;
                    } else {
                        rect2 = rect3;
                        double d11 = 2;
                        arrayList4.add(new C6867p(rect4, Integer.valueOf(i17), Double.valueOf(Math.pow(rect4.centerY() - rect2.centerY(), d11) + Math.pow(rect4.centerX() - rect3.centerX(), d11))));
                    }
                    i17 = i18;
                    rect3 = rect2;
                    it2 = it2;
                }
            }
            Rect rect5 = rect3;
            List<C6867p> listM15755q0 = AbstractC7332o.m15755q0(AbstractC7332o.m15754p0(arrayList4, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ClipMultimodalClassifier$findAndMergeRects$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return AbstractC11726g0.m21021b((Double) ((C6867p) obj).f29840c, (Double) ((C6867p) obj2).f29840c);
                }
            }), i16);
            if (listM15755q0.isEmpty()) {
                loggerBase.mo6511c("No rect (already all rect combined or no candidates) found. Exiting loop.", new Object[0]);
                return rect5;
            }
            loggerBase.mo6511c(AbstractC8471a.m17545f(listM15755q0.size(), "closestKRects size = "), new Object[0]);
            int i19 = EnumC1814f0.EDITION_MAX_VALUE;
            Rect rect6 = null;
            int i21 = -1;
            for (C6867p c6867p : listM15755q0) {
                Rect rect7 = (Rect) c6867p.f29838a;
                int iIntValue = ((Number) c6867p.f29839b).intValue();
                int iIndexOf2 = arrayList2.indexOf(Integer.valueOf(iIntValue));
                Throwable th3 = th2;
                if (iIndexOf2 != -1 && iIndexOf2 < i11 && iIndexOf2 < i19) {
                    loggerBase.m6514d(((SemanticText) arrayList.get(iIntValue)).f16727a + " --> top ranker = " + iIndexOf2, new Object[0]);
                    i21 = iIntValue;
                    rect6 = rect7;
                    i19 = iIndexOf2;
                }
                th2 = th3;
            }
            Throwable th4 = th2;
            if (rect6 == null) {
                loggerBase.mo6511c(i16 + " candidates, not find satisfies the top (" + i11 + ") condition", new Object[0]);
                return rect5;
            }
            rect5.union(rect6);
            linkedHashSet.add(Integer.valueOf(i21));
            loggerBase.mo6511c("new Rect: " + rect5, new Object[0]);
            int i22 = 0;
            for (Object obj : arrayList3) {
                int i23 = i22 + 1;
                if (i22 < 0) {
                    AbstractC7333p.m15785o();
                    throw th4;
                }
                Rect rect8 = (Rect) obj;
                if (!linkedHashSet.contains(Integer.valueOf(i22)) && rect5.contains(rect8)) {
                    linkedHashSet.add(Integer.valueOf(i22));
                }
                i22 = i23;
            }
            rect3 = rect5;
            i14 = i15;
            i12 = 10;
            i13 = 0;
        }
        return rect3;
    }

    /* JADX INFO: renamed from: c */
    public static final SemanticClass m8111c(ClipMultimodalClassifier clipMultimodalClassifier, Context context) throws IOException {
        clipMultimodalClassifier.f17178b.m6514d("getSemanticVectorResource", new Object[0]);
        Configuration.SmallVisionLanguageModel smallVisionLanguageModelM6895M0 = clipMultimodalClassifier.f17177a.m6895M0();
        if (smallVisionLanguageModelM6895M0 != null) {
            int i11 = WhenMappings.f17179a[smallVisionLanguageModelM6895M0.ordinal()];
        }
        InputStream inputStreamOpen = context.getAssets().open("tflite_class_embeddings_mapping_phase1_addOther_250916.json");
        AbstractC6405j.m14277e(inputStreamOpen, "open(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, AbstractC12151a.f46090a), SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
        try {
            String strM21966a = AbstractC12453id.m21966a(bufferedReader);
            bufferedReader.close();
            Object objM22571d = new C13107k().m22571d(strM21966a, SemanticClass.class);
            AbstractC6405j.m14277e(objM22571d, "fromJson(...)");
            return (SemanticClass) objM22571d;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(bufferedReader, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m8112d(ClipMultimodalClassifier clipMultimodalClassifier, Context context) {
        clipMultimodalClassifier.getClass();
        if (f17175f == null) {
            ClipImageEncoder clipImageEncoder = new ClipImageEncoder(context);
            clipImageEncoder.m8092f();
            f17175f = clipImageEncoder;
        }
        if (f17176g == null) {
            ClipTextEncoder clipTextEncoder = new ClipTextEncoder(context);
            clipTextEncoder.m8095c();
            f17176g = clipTextEncoder;
        }
    }

    /* JADX INFO: renamed from: e */
    public static List m8113e(ArrayList arrayList, boolean z9) {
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

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    /* JADX INFO: renamed from: a */
    public final List mo8109a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        return (List) AbstractC0878d0.m2349G(C8703g.f36530a, new ClipMultimodalClassifier$classify$1(this, context, collectedOnScreenEntityList, screenAiContext, bitmap, null));
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    public final void initialize(Context context) throws Throwable {
        AbstractC6405j.m14278f(context, "context");
        AbstractC0878d0.m2349G(C8703g.f36530a, new C26461(context, null));
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    public final void release() throws Throwable {
        AbstractC0878d0.m2349G(C8703g.f36530a, new C26471(2, null));
    }
}
