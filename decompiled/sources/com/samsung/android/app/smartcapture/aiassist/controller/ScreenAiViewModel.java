package com.samsung.android.app.smartcapture.aiassist.controller;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.IBinder;
import androidx.lifecycle.AbstractC0522b1;
import androidx.lifecycle.AbstractC0568v0;
import ar.C0758b;
import com.samsung.android.app.smartcapture.aiassist.controller.state.WebDataState;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngine;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysis;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContextBuilder;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContextKt;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Pipeline;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineState;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.SocialEntityExtractorWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6413r;
import kotlinx.coroutines.Job;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import my.C7414b;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p131ey.AbstractC4374e1;
import p131ey.C4371d1;
import p131ey.C4410q1;
import p131ey.C4428y0;
import p131ey.InterfaceC4387j;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import p574y4.C12266a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/ScreenAiViewModel;", "Landroidx/lifecycle/b1;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenAiViewModel extends AbstractC0522b1 {

    /* JADX INFO: renamed from: h2 */
    public static final /* synthetic */ int f10551h2 = 0;

    /* JADX INFO: renamed from: H */
    public final ArrayList f10552H;

    /* JADX INFO: renamed from: L */
    public final ScreenAiOptionBuildDelegate f10553L;

    /* JADX INFO: renamed from: M */
    public final SocialEntityExtractorWrapper f10554M;

    /* JADX INFO: renamed from: Q */
    public final C4410q1 f10555Q;

    /* JADX INFO: renamed from: V1 */
    public final Object f10556V1;

    /* JADX INFO: renamed from: X */
    public final C4428y0 f10557X;

    /* JADX INFO: renamed from: Y */
    public final C7414b f10558Y;

    /* JADX INFO: renamed from: Z */
    public C0915p1 f10559Z;

    /* JADX INFO: renamed from: b */
    public final C4371d1 f10560b;

    /* JADX INFO: renamed from: c */
    public final C4371d1 f10561c;

    /* JADX INFO: renamed from: d */
    public Configuration.AiSelectConfiguration f10562d;

    /* JADX INFO: renamed from: e */
    public final Context f10563e;

    /* JADX INFO: renamed from: f */
    public final Object f10564f;

    /* JADX INFO: renamed from: s */
    public volatile ScreenAnalysisImpl f10565s;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/ScreenAiViewModel$Companion;", "", "<init>", "()V", "TAG", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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
        public static final /* synthetic */ int[] f10566a;

        static {
            int[] iArr = new int[Classification.values().length];
            try {
                iArr[Classification.COUPON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Classification.BOARDING_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Classification.MEMBERSHIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10566a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    public ScreenAiViewModel(Context context) {
        C4371d1 c4371d1M11835b = AbstractC4374e1.m11835b(0, 100, null, 5);
        this.f10560b = c4371d1M11835b;
        this.f10561c = c4371d1M11835b;
        ConfigurationRepository.f12930a.getClass();
        Configuration.AiSelectConfiguration aiSelectConfigurationM6774O = ConfigurationRepository.m6266d().m6774O();
        AbstractC6405j.m14277e(aiSelectConfigurationM6774O, "getAiSelectConfiguration(...)");
        this.f10562d = aiSelectConfigurationM6774O;
        this.f10563e = context.getApplicationContext();
        this.f10564f = new Object();
        this.f10552H = new ArrayList();
        this.f10553L = new ScreenAiOptionBuildDelegate();
        this.f10554M = new SocialEntityExtractorWrapper();
        C4410q1 c4410q1M11836c = AbstractC4374e1.m11836c(WebDataState.Loading.f11832a);
        this.f10555Q = c4410q1M11836c;
        this.f10557X = AbstractC4374e1.m11839f(c4410q1M11836c);
        this.f10558Y = new C7414b();
        ScreenAiFeature screenAiFeature = ScreenAiFeature.AUTO_HIGHLIGHT;
        ScreenAiOption screenAiOption = new ScreenAiOption(screenAiFeature, ScreenAiSubFeature.SEMANTIC_HIGHLIGHT, true);
        ScreenAiFeature screenAiFeature2 = ScreenAiFeature.NAMED_TEXT_EXTRACTION;
        this.f10556V1 = AbstractC7313b0.m15640g(new Pair(screenAiOption, AbstractC7333p.m15779i(screenAiFeature2)), new Pair(new ScreenAiOption(screenAiFeature, ScreenAiSubFeature.DEFAULT, true), AbstractC7333p.m15779i(screenAiFeature2)), new Pair(new ScreenAiOption(screenAiFeature, ScreenAiSubFeature.WITHOUT_MULTIMODAL_CLASSIFICATION, true), AbstractC7333p.m15779i(screenAiFeature2)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: f */
    public static final Object m5631f(ScreenAiViewModel screenAiViewModel, Context context, Bitmap bitmap, AbstractC9529c abstractC9529c) {
        ScreenAiViewModel$analyzeScreenEntered$1 screenAiViewModel$analyzeScreenEntered$1;
        LinkedHashSet linkedHashSet;
        ScreenAiOptionBuildDelegate screenAiOptionBuildDelegate = screenAiViewModel.f10553L;
        if (abstractC9529c instanceof ScreenAiViewModel$analyzeScreenEntered$1) {
            screenAiViewModel$analyzeScreenEntered$1 = (ScreenAiViewModel$analyzeScreenEntered$1) abstractC9529c;
            int i11 = screenAiViewModel$analyzeScreenEntered$1.f10612M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                screenAiViewModel$analyzeScreenEntered$1.f10612M = i11 - Integer.MIN_VALUE;
            } else {
                screenAiViewModel$analyzeScreenEntered$1 = new ScreenAiViewModel$analyzeScreenEntered$1(screenAiViewModel, abstractC9529c);
            }
        } else {
            screenAiViewModel$analyzeScreenEntered$1 = new ScreenAiViewModel$analyzeScreenEntered$1(screenAiViewModel, abstractC9529c);
        }
        Object obj = screenAiViewModel$analyzeScreenEntered$1.f10610H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = screenAiViewModel$analyzeScreenEntered$1.f10612M;
        Unit unit = Unit.f28134a;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            screenAiOptionBuildDelegate.getClass();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Rune.f13043a.getClass();
            if (((Boolean) Rune.f13033V.getValue()).booleanValue()) {
                linkedHashSet2.add(new ScreenAiOption(ScreenAiFeature.BARCODE_DETECTION));
            }
            if (Rune.m6389h()) {
                linkedHashSet2.add(new ScreenAiOption(ScreenAiFeature.BOUNDARY_DETECTION));
            }
            ScreenAiOptionBuildDelegate.m5629b(linkedHashSet2, false);
            ScreenAiOptionBuildDelegate.m5630c(linkedHashSet2, false);
            if (Rune.m6392k()) {
                linkedHashSet2.add(new ScreenAiOption(ScreenAiFeature.ICON_CLASSIFICATION));
            }
            ScreenAiOptionBuildDelegate.m5628a(linkedHashSet2, null);
            if (((Boolean) Rune.f13051c1.getValue()).booleanValue() && Rune.m6389h() && Rune.m6388g()) {
                linkedHashSet2.add(new ScreenAiOption(ScreenAiFeature.TABLE_DETECTION, ScreenAiSubFeature.TABLE_DETECTION_FULL, true));
            }
            linkedHashSet = new LinkedHashSet();
            if (Rune.m6397p()) {
                linkedHashSet.add(new ScreenAiOption(ScreenAiFeature.MULTIMODAL_INFERENCE, !Rune.m6394m() ? ScreenAiSubFeature.MULTIMODAL_CLASSIFICATION_RULE_AI_SELECT : ScreenAiSubFeature.DEFAULT, true));
            }
            if (((Boolean) Rune.f13037X.getValue()).booleanValue()) {
                linkedHashSet.add(new ScreenAiOption(ScreenAiFeature.OBJECT_DETECTION, ScreenAiSubFeature.DEFAULT, true));
            }
            screenAiViewModel$analyzeScreenEntered$1.f10613e = context;
            screenAiViewModel$analyzeScreenEntered$1.f10614f = bitmap;
            screenAiViewModel$analyzeScreenEntered$1.f10615s = linkedHashSet;
            screenAiViewModel$analyzeScreenEntered$1.f10612M = 1;
            screenAiViewModel.m5637k(context, bitmap, linkedHashSet2, 0);
            if (unit != enumC9174a) {
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return unit;
        }
        LinkedHashSet linkedHashSet3 = screenAiViewModel$analyzeScreenEntered$1.f10615s;
        bitmap = screenAiViewModel$analyzeScreenEntered$1.f10614f;
        Context context2 = screenAiViewModel$analyzeScreenEntered$1.f10613e;
        AbstractC11267qe.m20542b(obj);
        linkedHashSet = linkedHashSet3;
        context = context2;
        screenAiViewModel$analyzeScreenEntered$1.f10613e = null;
        screenAiViewModel$analyzeScreenEntered$1.f10614f = null;
        screenAiViewModel$analyzeScreenEntered$1.f10615s = null;
        screenAiViewModel$analyzeScreenEntered$1.f10612M = 2;
        screenAiViewModel.m5637k(context, bitmap, linkedHashSet, 1);
        return unit == enumC9174a ? enumC9174a : unit;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x0107 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0108  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[LOOP:0: B:34:0x00b3->B:48:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0108 -> B:42:0x010e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: g */
    public static final java.lang.Object m5632g(com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel r10, java.util.Set r11, java.util.Map r12, su.AbstractC9529c r13) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel.m5632g(com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel, java.util.Set, java.util.Map, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: j */
    public static final void m5635j(ScreenAiViewModel screenAiViewModel, Set set) {
        PipelineState pipelineState;
        screenAiViewModel.getClass();
        Log.m6504d("ScreenAiViewModel", "stopAnalysis: " + set);
        ScreenAnalysisImpl screenAnalysisImpl = (ScreenAnalysisImpl) screenAiViewModel.m5642p();
        PipelineDelegate pipelineDelegate = screenAnalysisImpl.f16399b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ScreenAiOption screenAiOption = (ScreenAiOption) it.next();
            ScreenAiFeature screenAiFeature = screenAiOption.f16502a;
            pipelineDelegate.getClass();
            Job job = (Job) pipelineDelegate.f16521h.remove(screenAiOption);
            if (job != null) {
                job.mo2419e(null);
            }
            Collection collectionValues = pipelineDelegate.f16522i.values();
            AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
            Iterator it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                Pipeline pipeline = (Pipeline) ((ConcurrentHashMap) it2.next()).get(screenAiOption);
                C4371d1 c4371d1 = pipeline != null ? pipeline.f16510a : null;
                Snapshot snapshot = c4371d1 != null ? (Snapshot) AbstractC7332o.m15723K(0, c4371d1.mo4801a()) : null;
                if (snapshot == null || (pipelineState = snapshot.f16639b) == null || !pipelineState.m7864a()) {
                    if (c4371d1 != null) {
                        c4371d1.mo4803e(new Snapshot(screenAiOption, PipelineState.END, C7339v.f30921a, null));
                    }
                }
            }
            screenAnalysisImpl.f16400c.info("[" + screenAiFeature + "] Abort analysis job, stopEntireJob : false");
        }
    }

    /* JADX INFO: renamed from: q */
    public static boolean m5636q(Context context) {
        ScreenAiEngine screenAiEngine = ScreenAiEngine.f16395a;
        ScreenAiFeature feature = ScreenAiFeature.MULTIMODAL_INFERENCE;
        ScreenAiSubFeature subFeature = ScreenAiSubFeature.MULTIMODAL_EXTRACTION;
        screenAiEngine.getClass();
        AbstractC6405j.m14278f(feature, "feature");
        AbstractC6405j.m14278f(subFeature, "subFeature");
        return ScreenAiEngine.m7817b(context).m7815a(feature).mo7832c(subFeature);
    }

    @Override // androidx.lifecycle.AbstractC0522b1
    /* JADX INFO: renamed from: d */
    public final void mo1339d() {
        Log.m6504d("ScreenAiViewModel", "onCleared");
        m5645t();
    }

    /* JADX INFO: renamed from: k */
    public final void m5637k(Context context, Bitmap bitmap, Set set, int i11) {
        Set set2 = set;
        Log.m6504d("ScreenAiViewModel", "start analyzeAsStream: " + set2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C6413r c6413r = new C6413r();
        Set set3 = set2;
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(set3, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM15647a);
        for (Object obj : set3) {
            linkedHashMap2.put(obj, Boolean.FALSE);
        }
        LinkedHashMap linkedHashMapM15646m = AbstractC7313b0.m15646m(linkedHashMap2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry : ((ScreenAnalysisImpl) m5642p()).m7827d(bitmap, set2, ScreenAiContextKt.m7841a(new C0758b(context, bitmap, this, 11))).entrySet()) {
            C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), ExecutorC6236e.f27668c, null, new ScreenAiViewModel$analyzeAsStream$3$collectJob$1(this, (InterfaceC4387j) entry.getValue(), i11, linkedHashMapM15646m, (ScreenAiOption) entry.getKey(), c6413r, linkedHashSet, linkedHashMap3, linkedHashMap, set2, null), 2);
            synchronized (this.f10564f) {
                this.f10552H.add(c0915p1M2345C);
            }
            set2 = set;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m5638l() {
        C12266a c12266aM1523h = AbstractC0568v0.m1523h(this);
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(c12266aM1523h, ExecutorC6236e.f27668c, null, new ScreenAiViewModel$cancelLongPress$1(this, null), 2);
    }

    /* JADX INFO: renamed from: m */
    public final void m5639m() {
        List listM15762v0;
        synchronized (this.f10564f) {
            listM15762v0 = AbstractC7332o.m15762v0(this.f10552H);
            this.f10552H.clear();
        }
        if (listM15762v0.isEmpty()) {
            return;
        }
        Log.m6504d("ScreenAiViewModel", "cancel " + listM15762v0.size() + " superseded result collector(s)");
        Iterator it = listM15762v0.iterator();
        while (it.hasNext()) {
            ((Job) it.next()).mo2419e(null);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m5640n(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        ScreenBoundaryInfo screenBoundaryInfoM5981a = ScreenBoundaryInfo.Companion.m5981a(ScreenBoundaryInfo.f11993o, aiAssistSmartSelectActivity);
        Context baseContext = aiAssistSmartSelectActivity.getBaseContext();
        AbstractC6405j.m14277e(baseContext, "getBaseContext(...)");
        Rect rect = new Rect((int) screenBoundaryInfoM5981a.m5975e(), screenBoundaryInfoM5981a.m5978h(), (int) screenBoundaryInfoM5981a.m5976f(), (int) screenBoundaryInfoM5981a.m5971a());
        IBinder applicationWindowToken = aiAssistSmartSelectActivity.getWindow().getDecorView().getApplicationWindowToken();
        if (this.f10555Q.getValue() instanceof WebDataState.Success) {
            Log.m6502b("ScreenAiViewModel", "web data exist!");
        } else {
            AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new ScreenAiViewModel$extractWebData$1(this, baseContext, rect, applicationWindowToken, null), 3);
        }
    }

    /* JADX INFO: renamed from: o */
    public final Object m5641o(Bitmap bitmap, Continuation continuation) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new ScreenAiViewModel$getLongPressClippedImageEntityList$2(this, bitmap, null), continuation);
    }

    /* JADX INFO: renamed from: p */
    public final ScreenAnalysis m5642p() {
        ScreenAnalysisImpl screenAnalysisImplM7818c;
        ScreenAnalysisImpl screenAnalysisImpl = this.f10565s;
        if (screenAnalysisImpl != null) {
            return screenAnalysisImpl;
        }
        synchronized (this.f10564f) {
            screenAnalysisImplM7818c = this.f10565s;
            if (screenAnalysisImplM7818c == null) {
                ScreenAiEngine screenAiEngine = ScreenAiEngine.f16395a;
                Context appContext = this.f10563e;
                AbstractC6405j.m14277e(appContext, "appContext");
                screenAiEngine.getClass();
                screenAnalysisImplM7818c = ScreenAiEngine.m7818c(appContext);
                Log.m6504d("ScreenAiViewModel", "screen analysis client is created");
                this.f10565s = screenAnalysisImplM7818c;
            }
        }
        return screenAnalysisImplM7818c;
    }

    /* JADX INFO: renamed from: r */
    public final Snapshot m5643r(Bitmap bitmap, MultimodalEntity multimodalEntity) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        ScreenAnalysis screenAnalysisM5642p = m5642p();
        Set setM15659g = AbstractC7325h0.m15659g(new ScreenAiOption(ScreenAiFeature.MULTIMODAL_INFERENCE, ScreenAiSubFeature.MULTIMODAL_EXTRACTION, false));
        ScreenAiContextBuilder screenAiContextBuilder = new ScreenAiContextBuilder();
        screenAiContextBuilder.f16487c = AbstractC7333p.m15779i(MultimodalEntity.m7887d(multimodalEntity, null, null, 511));
        screenAiContextBuilder.f16491g = true;
        return (Snapshot) AbstractC7332o.m15719G(((ScreenAnalysisImpl) screenAnalysisM5642p).m7828e(bitmap, setM15659g, new ScreenAiContext(screenAiContextBuilder.f16485a, screenAiContextBuilder.f16486b, screenAiContextBuilder.f16487c, screenAiContextBuilder.f16488d, screenAiContextBuilder.f16489e, screenAiContextBuilder.f16490f, screenAiContextBuilder.f16491g)).values());
    }

    /* JADX INFO: renamed from: s */
    public final void m5644s(Context context, Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        C12266a c12266aM1523h = AbstractC0568v0.m1523h(this);
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(c12266aM1523h, ExecutorC6236e.f27668c, null, new ScreenAiViewModel$onScreenChanged$1(this, context, bitmap, null), 2);
    }

    /* JADX INFO: renamed from: t */
    public final void m5645t() {
        ScreenAnalysisImpl screenAnalysisImpl;
        m5639m();
        synchronized (this.f10564f) {
            screenAnalysisImpl = this.f10565s;
            this.f10565s = null;
        }
        if (screenAnalysisImpl == null) {
            Log.m6504d("ScreenAiViewModel", "releaseClient: screen analysis client is not created");
            return;
        }
        Log.m6504d("ScreenAiViewModel", "releaseClient: release screen analysis client");
        EnumEntries enumEntriesM7842a = ScreenAiFeature.m7842a();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(enumEntriesM7842a, 10));
        Iterator<E> it = enumEntriesM7842a.iterator();
        while (it.hasNext()) {
            arrayList.add(new ScreenAiOption((ScreenAiFeature) it.next()));
        }
        screenAnalysisImpl.m7829f(AbstractC7332o.m15711A0(arrayList));
    }
}
