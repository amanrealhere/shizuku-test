package com.samsung.android.app.smartcapture.solution.feature.analyzer;

import android.content.Context;
import android.graphics.Bitmap;
import ar.C0758b;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ScreenAiEngineIAManager;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineState;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ExtractionSolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.OpenGraphSolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.PostClassificationSolutionAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import p425rk.C8952a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/MultimodalInferenceEngine;", "Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/Analyzer;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MultimodalInferenceEngine implements Analyzer {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f16448e = 0;

    /* JADX INFO: renamed from: a */
    public final Context f16449a;

    /* JADX INFO: renamed from: b */
    public final SolutionConfig f16450b;

    /* JADX INFO: renamed from: c */
    public final Configuration.ScreenAiEngineConfiguration f16451c;

    /* JADX INFO: renamed from: d */
    public final ScreenAiEngineIAManager f16452d;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/MultimodalInferenceEngine$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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
        public static final /* synthetic */ int[] f16453a;

        static {
            int[] iArr = new int[ScreenAiSubFeature.values().length];
            try {
                iArr[ScreenAiSubFeature.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenAiSubFeature.MULTIMODAL_CLASSIFICATION_RULE_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScreenAiSubFeature.MULTIMODAL_CLASSIFICATION_RULE_AI_SELECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ScreenAiSubFeature.MULTIMODAL_EXTRACTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ScreenAiSubFeature.OPEN_GRAPH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f16453a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    public MultimodalInferenceEngine(Context context, SolutionConfig solutionConfig, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        AbstractC6405j.m14278f(context, "context");
        this.f16449a = context;
        this.f16450b = solutionConfig;
        this.f16451c = screenAiEngineConfiguration;
        ScreenAiEngineIAManager.Companion companion = ScreenAiEngineIAManager.f12857k;
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.f16452d = companion.m6207a(applicationContext);
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: a */
    public final void mo7830a() {
        ClassificationSolutionAdapter classificationSolutionAdapter = new ClassificationSolutionAdapter(this.f16450b, this.f16451c);
        Context context = this.f16449a;
        classificationSolutionAdapter.initialize(context);
        m7838f().m8108d(context);
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: b */
    public final Object mo7831b(Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, C8952a c8952a, Continuation continuation) {
        List listMo8047b;
        ScreenAiOption screenAiOption2 = screenAiOption;
        Log.m6504d("MultimodalInferenceEngine", "analyze");
        int i11 = WhenMappings.f16453a[screenAiOption2.f16503b.ordinal()];
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration = this.f16451c;
        SolutionConfig solutionConfig = this.f16450b;
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            if (screenAiContext.f16484g) {
                ClassificationSolutionAdapter classificationSolutionAdapter = new ClassificationSolutionAdapter(solutionConfig, screenAiEngineConfiguration);
                Context context = this.f16449a;
                AbstractC6405j.m14278f(context, "context");
                classificationSolutionAdapter.f17070c.mo6511c("prewarm", new Object[0]);
                m7838f().m8108d(context);
            }
            List listMo8047b2 = new ClassificationSolutionAdapter(solutionConfig, screenAiEngineConfiguration).mo8047b(this.f16449a, bitmap, list, screenAiOption2, screenAiContext);
            screenAiOption2 = screenAiOption;
            listMo8047b = new PostClassificationSolutionAdapter(solutionConfig, screenAiEngineConfiguration).mo8047b(this.f16449a, bitmap, AbstractC7332o.m15744f0(list, listMo8047b2), screenAiOption2, screenAiContext);
        } else if (i11 != 4) {
            listMo8047b = i11 != 5 ? C7339v.f30921a : new OpenGraphSolutionAdapter(solutionConfig, screenAiEngineConfiguration).mo8047b(this.f16449a, bitmap, list, screenAiOption2, screenAiContext);
        } else {
            listMo8047b = m7838f().m8107c(this.f16449a, bitmap, list, screenAiContext, new C0758b(new ArrayList(), c8952a, screenAiOption2, 10));
        }
        c8952a.invoke(new Snapshot(screenAiOption2, PipelineState.END, listMo8047b, null));
        return Unit.f28134a;
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: c */
    public final boolean mo7832c(ScreenAiSubFeature screenAiSubFeature) {
        int i11 = WhenMappings.f16453a[screenAiSubFeature.ordinal()];
        Context context = this.f16449a;
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            new ClassificationSolutionAdapter(this.f16450b, this.f16451c);
            AbstractC6405j.m14278f(context, "context");
            return true;
        }
        if (i11 != 4) {
            return false;
        }
        ExtractionSolutionAdapter extractionSolutionAdapterM7838f = m7838f();
        AbstractC6405j.m14278f(context, "context");
        return extractionSolutionAdapterM7838f.m8108d(context) != null;
    }

    /* JADX INFO: renamed from: f */
    public final ExtractionSolutionAdapter m7838f() {
        return new ExtractionSolutionAdapter(this.f16450b, this.f16451c, this.f16452d);
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    public final void release() {
        ClassificationSolutionAdapter classificationSolutionAdapter = new ClassificationSolutionAdapter(this.f16450b, this.f16451c);
        Context context = this.f16449a;
        classificationSolutionAdapter.mo8046a(context);
        m7838f().m8108d(context);
    }
}
