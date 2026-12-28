package com.samsung.android.app.smartcapture.solution.feature.analyzer;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineState;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.TextExtractionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.DeepskyEngineLock;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.DeepskyTextExtractor;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.MlkitTextExtractor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0130f0;
import p425rk.C8952a;
import p611zd.C13126d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/TextExtractor;", "Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/Analyzer;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextExtractor implements Analyzer {

    /* JADX INFO: renamed from: a */
    public final Context f16471a;

    /* JADX INFO: renamed from: b */
    public final SolutionConfig f16472b;

    /* JADX INFO: renamed from: c */
    public final Configuration.ScreenAiEngineConfiguration f16473c;

    /* JADX INFO: renamed from: d */
    public final DeepskyTextExtractor f16474d;

    /* JADX INFO: renamed from: e */
    public final MlkitTextExtractor f16475e;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/TextExtractor$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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
        public static final /* synthetic */ int[] f16476a;

        static {
            int[] iArr = new int[ScreenAiSubFeature.values().length];
            try {
                iArr[ScreenAiSubFeature.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenAiSubFeature.MONOLINGUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScreenAiSubFeature.MONOLINGUAL_MULTI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16476a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    public TextExtractor(Context context, SolutionConfig solutionConfig, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        AbstractC6405j.m14278f(context, "context");
        this.f16471a = context;
        this.f16472b = solutionConfig;
        this.f16473c = screenAiEngineConfiguration;
        this.f16474d = new DeepskyTextExtractor(screenAiEngineConfiguration);
        this.f16475e = new MlkitTextExtractor();
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: a */
    public final void mo7830a() {
        this.f16475e.initialize(this.f16471a);
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: b */
    public final Object mo7831b(Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, C8952a c8952a, Continuation continuation) {
        ScreenAiOption screenAiOption2;
        List listMo8047b;
        TextExtractionConfig textExtractionConfig;
        SolutionConfig solutionConfig = this.f16472b;
        SolutionAdapter solutionAdapter = (AbstractC6405j.m14274b((solutionConfig == null || (textExtractionConfig = solutionConfig.getTextExtractionConfig()) == null) ? null : textExtractionConfig.getDefaultAdapter(), "mlkit") || this.f16473c.m6894L0() == Configuration.OcrSolution.OCR_MLKIT) ? this.f16475e : this.f16474d;
        int i11 = WhenMappings.f16476a[screenAiOption.f16503b.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            screenAiOption2 = screenAiOption;
            listMo8047b = solutionAdapter.mo8047b(this.f16471a, bitmap, list, screenAiOption2, screenAiContext);
        } else {
            listMo8047b = this.f16474d.mo8047b(this.f16471a, bitmap, list, screenAiOption, screenAiContext);
            screenAiOption2 = screenAiOption;
        }
        c8952a.invoke(new Snapshot(screenAiOption2, PipelineState.END, listMo8047b, null));
        return Unit.f28134a;
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: e */
    public final boolean mo7834e(Bitmap bitmap, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(screenAiOption, "screenAiOption");
        this.f16474d.getClass();
        Context context = this.f16471a;
        AbstractC6405j.m14278f(context, "context");
        DeepskyEngineLock deepskyEngineLock = DeepskyEngineLock.f16967a;
        DeepskyEngineLock.Engine engine = DeepskyEngineLock.Engine.OCR;
        C0130f0 c0130f0 = new C0130f0(context, screenAiContext, bitmap, 6);
        deepskyEngineLock.getClass();
        return ((Boolean) DeepskyEngineLock.m8044a(engine, "DeepskyTextExtractor", c0130f0)).booleanValue();
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    public final void prepare() {
        MlkitTextExtractor mlkitTextExtractor = this.f16475e;
        mlkitTextExtractor.getClass();
        Context context = this.f16471a;
        AbstractC6405j.m14278f(context, "context");
        HashMap map = DeviceUtils.f12964a;
        if (FeatureUtils.m6379c()) {
            mlkitTextExtractor.f17596a.mo6510b("Unsupported Region(China)", new Object[0]);
            return;
        }
        List listM8261e = mlkitTextExtractor.m8261e();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM8261e.iterator();
        while (it.hasNext()) {
            C13126d c13126dM8258f = MlkitTextExtractor.m8258f((MlkitTextExtractor.TextRecognizerType) it.next());
            if (c13126dM8258f != null) {
                arrayList.add(c13126dM8258f);
            }
        }
        mlkitTextExtractor.f17598c.m8103a(context, arrayList);
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    public final void release() {
        this.f16474d.mo8046a(this.f16471a);
    }
}
