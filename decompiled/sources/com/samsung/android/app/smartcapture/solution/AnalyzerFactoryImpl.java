package com.samsung.android.app.smartcapture.solution;

import android.content.Context;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.AnalyzerFactoryImpl;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.AutoHighlightEngine;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.BoundaryDetector;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.MultimodalInferenceEngine;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.NamedTextExtractor;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.ObjectDetector;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.TableDetector;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.TextExtractor;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import ng.C7551d;
import p344og.C7879b;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/AnalyzerFactoryImpl;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AnalyzerFactoryImpl {

    /* JADX INFO: renamed from: a */
    public final Configuration.ScreenAiEngineConfiguration f16380a;

    /* JADX INFO: renamed from: b */
    public final C6866o f16381b;

    /* JADX INFO: renamed from: c */
    public final C6866o f16382c;

    /* JADX INFO: renamed from: d */
    public final C6866o f16383d;

    /* JADX INFO: renamed from: e */
    public final C6866o f16384e;

    /* JADX INFO: renamed from: f */
    public final C6866o f16385f;

    /* JADX INFO: renamed from: g */
    public final C6866o f16386g;

    /* JADX INFO: renamed from: h */
    public final C6866o f16387h;

    /* JADX INFO: renamed from: i */
    public final C6866o f16388i;

    /* JADX INFO: renamed from: j */
    public final C6866o f16389j;

    /* JADX INFO: renamed from: k */
    public final C6866o f16390k;

    /* JADX INFO: renamed from: l */
    public final C6866o f16391l;

    /* JADX INFO: renamed from: m */
    public final C6866o f16392m;

    /* JADX INFO: renamed from: n */
    public final C6866o f16393n;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16394a;

        static {
            int[] iArr = new int[ScreenAiFeature.values().length];
            try {
                iArr[ScreenAiFeature.BARCODE_DETECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenAiFeature.BOUNDARY_DETECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScreenAiFeature.IMAGE_CLIPPING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ScreenAiFeature.TEXT_EXTRACTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ScreenAiFeature.NAMED_TEXT_EXTRACTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ScreenAiFeature.OBJECT_DETECTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ScreenAiFeature.MULTIMODAL_INFERENCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ScreenAiFeature.AUTO_HIGHLIGHT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ScreenAiFeature.TEXT_TRANSLATABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ScreenAiFeature.ICON_CLASSIFICATION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ScreenAiFeature.TABLE_DETECTION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ScreenAiFeature.DOCUMENT_DETECTION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            f16394a = iArr;
        }
    }

    public AnalyzerFactoryImpl(final Context context, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        AbstractC6405j.m14278f(context, "context");
        this.f16380a = screenAiEngineConfiguration;
        context.getApplicationContext();
        this.f16381b = AbstractC11248pe.m20529b(new C7551d(context, 4));
        this.f16382c = AbstractC11248pe.m20529b(new C7551d(context, 7));
        final int i11 = 3;
        this.f16383d = AbstractC11248pe.m20529b(new Function0() { // from class: pk.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return new AutoHighlightEngine(context, this.f16380a);
                    case 1:
                        AnalyzerFactoryImpl analyzerFactoryImpl = this;
                        return new MultimodalInferenceEngine(context, (SolutionConfig) analyzerFactoryImpl.f16381b.getValue(), analyzerFactoryImpl.f16380a);
                    case 2:
                        return new TableDetector(context, this.f16380a);
                    case 3:
                        return new BoundaryDetector(context, this.f16380a);
                    case 4:
                        AnalyzerFactoryImpl analyzerFactoryImpl2 = this;
                        return new TextExtractor(context, (SolutionConfig) analyzerFactoryImpl2.f16381b.getValue(), analyzerFactoryImpl2.f16380a);
                    case 5:
                        AnalyzerFactoryImpl analyzerFactoryImpl3 = this;
                        return new NamedTextExtractor(context, (SolutionConfig) analyzerFactoryImpl3.f16381b.getValue(), analyzerFactoryImpl3.f16380a);
                    default:
                        AnalyzerFactoryImpl analyzerFactoryImpl4 = this;
                        return new ObjectDetector(context, (SolutionConfig) analyzerFactoryImpl4.f16381b.getValue(), analyzerFactoryImpl4.f16380a);
                }
            }
        });
        final int i12 = 4;
        this.f16384e = AbstractC11248pe.m20529b(new Function0() { // from class: pk.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return new AutoHighlightEngine(context, this.f16380a);
                    case 1:
                        AnalyzerFactoryImpl analyzerFactoryImpl = this;
                        return new MultimodalInferenceEngine(context, (SolutionConfig) analyzerFactoryImpl.f16381b.getValue(), analyzerFactoryImpl.f16380a);
                    case 2:
                        return new TableDetector(context, this.f16380a);
                    case 3:
                        return new BoundaryDetector(context, this.f16380a);
                    case 4:
                        AnalyzerFactoryImpl analyzerFactoryImpl2 = this;
                        return new TextExtractor(context, (SolutionConfig) analyzerFactoryImpl2.f16381b.getValue(), analyzerFactoryImpl2.f16380a);
                    case 5:
                        AnalyzerFactoryImpl analyzerFactoryImpl3 = this;
                        return new NamedTextExtractor(context, (SolutionConfig) analyzerFactoryImpl3.f16381b.getValue(), analyzerFactoryImpl3.f16380a);
                    default:
                        AnalyzerFactoryImpl analyzerFactoryImpl4 = this;
                        return new ObjectDetector(context, (SolutionConfig) analyzerFactoryImpl4.f16381b.getValue(), analyzerFactoryImpl4.f16380a);
                }
            }
        });
        final int i13 = 5;
        this.f16385f = AbstractC11248pe.m20529b(new Function0() { // from class: pk.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return new AutoHighlightEngine(context, this.f16380a);
                    case 1:
                        AnalyzerFactoryImpl analyzerFactoryImpl = this;
                        return new MultimodalInferenceEngine(context, (SolutionConfig) analyzerFactoryImpl.f16381b.getValue(), analyzerFactoryImpl.f16380a);
                    case 2:
                        return new TableDetector(context, this.f16380a);
                    case 3:
                        return new BoundaryDetector(context, this.f16380a);
                    case 4:
                        AnalyzerFactoryImpl analyzerFactoryImpl2 = this;
                        return new TextExtractor(context, (SolutionConfig) analyzerFactoryImpl2.f16381b.getValue(), analyzerFactoryImpl2.f16380a);
                    case 5:
                        AnalyzerFactoryImpl analyzerFactoryImpl3 = this;
                        return new NamedTextExtractor(context, (SolutionConfig) analyzerFactoryImpl3.f16381b.getValue(), analyzerFactoryImpl3.f16380a);
                    default:
                        AnalyzerFactoryImpl analyzerFactoryImpl4 = this;
                        return new ObjectDetector(context, (SolutionConfig) analyzerFactoryImpl4.f16381b.getValue(), analyzerFactoryImpl4.f16380a);
                }
            }
        });
        this.f16386g = AbstractC11248pe.m20529b(new C7551d(context, 8));
        final int i14 = 6;
        this.f16387h = AbstractC11248pe.m20529b(new Function0() { // from class: pk.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i14) {
                    case 0:
                        return new AutoHighlightEngine(context, this.f16380a);
                    case 1:
                        AnalyzerFactoryImpl analyzerFactoryImpl = this;
                        return new MultimodalInferenceEngine(context, (SolutionConfig) analyzerFactoryImpl.f16381b.getValue(), analyzerFactoryImpl.f16380a);
                    case 2:
                        return new TableDetector(context, this.f16380a);
                    case 3:
                        return new BoundaryDetector(context, this.f16380a);
                    case 4:
                        AnalyzerFactoryImpl analyzerFactoryImpl2 = this;
                        return new TextExtractor(context, (SolutionConfig) analyzerFactoryImpl2.f16381b.getValue(), analyzerFactoryImpl2.f16380a);
                    case 5:
                        AnalyzerFactoryImpl analyzerFactoryImpl3 = this;
                        return new NamedTextExtractor(context, (SolutionConfig) analyzerFactoryImpl3.f16381b.getValue(), analyzerFactoryImpl3.f16380a);
                    default:
                        AnalyzerFactoryImpl analyzerFactoryImpl4 = this;
                        return new ObjectDetector(context, (SolutionConfig) analyzerFactoryImpl4.f16381b.getValue(), analyzerFactoryImpl4.f16380a);
                }
            }
        });
        final int i15 = 0;
        this.f16388i = AbstractC11248pe.m20529b(new Function0() { // from class: pk.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i15) {
                    case 0:
                        return new AutoHighlightEngine(context, this.f16380a);
                    case 1:
                        AnalyzerFactoryImpl analyzerFactoryImpl = this;
                        return new MultimodalInferenceEngine(context, (SolutionConfig) analyzerFactoryImpl.f16381b.getValue(), analyzerFactoryImpl.f16380a);
                    case 2:
                        return new TableDetector(context, this.f16380a);
                    case 3:
                        return new BoundaryDetector(context, this.f16380a);
                    case 4:
                        AnalyzerFactoryImpl analyzerFactoryImpl2 = this;
                        return new TextExtractor(context, (SolutionConfig) analyzerFactoryImpl2.f16381b.getValue(), analyzerFactoryImpl2.f16380a);
                    case 5:
                        AnalyzerFactoryImpl analyzerFactoryImpl3 = this;
                        return new NamedTextExtractor(context, (SolutionConfig) analyzerFactoryImpl3.f16381b.getValue(), analyzerFactoryImpl3.f16380a);
                    default:
                        AnalyzerFactoryImpl analyzerFactoryImpl4 = this;
                        return new ObjectDetector(context, (SolutionConfig) analyzerFactoryImpl4.f16381b.getValue(), analyzerFactoryImpl4.f16380a);
                }
            }
        });
        final int i16 = 1;
        this.f16389j = AbstractC11248pe.m20529b(new Function0() { // from class: pk.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i16) {
                    case 0:
                        return new AutoHighlightEngine(context, this.f16380a);
                    case 1:
                        AnalyzerFactoryImpl analyzerFactoryImpl = this;
                        return new MultimodalInferenceEngine(context, (SolutionConfig) analyzerFactoryImpl.f16381b.getValue(), analyzerFactoryImpl.f16380a);
                    case 2:
                        return new TableDetector(context, this.f16380a);
                    case 3:
                        return new BoundaryDetector(context, this.f16380a);
                    case 4:
                        AnalyzerFactoryImpl analyzerFactoryImpl2 = this;
                        return new TextExtractor(context, (SolutionConfig) analyzerFactoryImpl2.f16381b.getValue(), analyzerFactoryImpl2.f16380a);
                    case 5:
                        AnalyzerFactoryImpl analyzerFactoryImpl3 = this;
                        return new NamedTextExtractor(context, (SolutionConfig) analyzerFactoryImpl3.f16381b.getValue(), analyzerFactoryImpl3.f16380a);
                    default:
                        AnalyzerFactoryImpl analyzerFactoryImpl4 = this;
                        return new ObjectDetector(context, (SolutionConfig) analyzerFactoryImpl4.f16381b.getValue(), analyzerFactoryImpl4.f16380a);
                }
            }
        });
        this.f16390k = AbstractC11248pe.m20529b(new C7551d(context, 5));
        final int i17 = 2;
        this.f16391l = AbstractC11248pe.m20529b(new Function0() { // from class: pk.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i17) {
                    case 0:
                        return new AutoHighlightEngine(context, this.f16380a);
                    case 1:
                        AnalyzerFactoryImpl analyzerFactoryImpl = this;
                        return new MultimodalInferenceEngine(context, (SolutionConfig) analyzerFactoryImpl.f16381b.getValue(), analyzerFactoryImpl.f16380a);
                    case 2:
                        return new TableDetector(context, this.f16380a);
                    case 3:
                        return new BoundaryDetector(context, this.f16380a);
                    case 4:
                        AnalyzerFactoryImpl analyzerFactoryImpl2 = this;
                        return new TextExtractor(context, (SolutionConfig) analyzerFactoryImpl2.f16381b.getValue(), analyzerFactoryImpl2.f16380a);
                    case 5:
                        AnalyzerFactoryImpl analyzerFactoryImpl3 = this;
                        return new NamedTextExtractor(context, (SolutionConfig) analyzerFactoryImpl3.f16381b.getValue(), analyzerFactoryImpl3.f16380a);
                    default:
                        AnalyzerFactoryImpl analyzerFactoryImpl4 = this;
                        return new ObjectDetector(context, (SolutionConfig) analyzerFactoryImpl4.f16381b.getValue(), analyzerFactoryImpl4.f16380a);
                }
            }
        });
        this.f16392m = AbstractC11248pe.m20529b(new C7879b(15));
        this.f16393n = AbstractC11248pe.m20529b(new C7551d(context, this));
    }

    /* JADX INFO: renamed from: a */
    public final Analyzer m7815a(ScreenAiFeature screenAiFeature) {
        AbstractC6405j.m14278f(screenAiFeature, "screenAiFeature");
        switch (WhenMappings.f16394a[screenAiFeature.ordinal()]) {
            case 1:
                return (Analyzer) this.f16382c.getValue();
            case 2:
                return (Analyzer) this.f16383d.getValue();
            case 3:
                return (Analyzer) this.f16386g.getValue();
            case 4:
                return (Analyzer) this.f16384e.getValue();
            case 5:
                return (Analyzer) this.f16385f.getValue();
            case 6:
                return (Analyzer) this.f16387h.getValue();
            case 7:
                return (Analyzer) this.f16389j.getValue();
            case 8:
                return (Analyzer) this.f16388i.getValue();
            case 9:
                return (Analyzer) this.f16390k.getValue();
            case 10:
                return (Analyzer) this.f16393n.getValue();
            case 11:
                return (Analyzer) this.f16391l.getValue();
            case 12:
                return (Analyzer) this.f16392m.getValue();
            default:
                throw new C0436e0(7);
        }
    }
}
