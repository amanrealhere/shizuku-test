package com.samsung.android.app.smartcapture.solution;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.textextraction.Recognizer;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.DeepskyTextExtractor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import mu.C7339v;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/ScreenAiEngine;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenAiEngine {

    /* JADX INFO: renamed from: a */
    public static final ScreenAiEngine f16395a = new ScreenAiEngine();

    /* JADX INFO: renamed from: b */
    public static final LinkedHashMap f16396b;

    static {
        ScreenAiFeature screenAiFeature = ScreenAiFeature.BARCODE_DETECTION;
        ScreenAiOption screenAiOption = new ScreenAiOption(screenAiFeature);
        C7339v c7339v = C7339v.f30921a;
        Pair pair = new Pair(screenAiOption, c7339v);
        ScreenAiFeature screenAiFeature2 = ScreenAiFeature.BOUNDARY_DETECTION;
        Pair pair2 = new Pair(new ScreenAiOption(screenAiFeature2), c7339v);
        ScreenAiFeature screenAiFeature3 = ScreenAiFeature.DOCUMENT_DETECTION;
        Pair pair3 = new Pair(new ScreenAiOption(screenAiFeature3), c7339v);
        Pair pair4 = new Pair(new ScreenAiOption(ScreenAiFeature.IMAGE_CLIPPING), c7339v);
        ScreenAiFeature screenAiFeature4 = ScreenAiFeature.TEXT_EXTRACTION;
        Pair pair5 = new Pair(new ScreenAiOption(screenAiFeature4), c7339v);
        ScreenAiFeature screenAiFeature5 = ScreenAiFeature.ICON_CLASSIFICATION;
        Pair pair6 = new Pair(new ScreenAiOption(screenAiFeature5), AbstractC7333p.m15779i(screenAiFeature2));
        ScreenAiFeature screenAiFeature6 = ScreenAiFeature.NAMED_TEXT_EXTRACTION;
        Pair pair7 = new Pair(new ScreenAiOption(screenAiFeature6), AbstractC7333p.m15780j(screenAiFeature4, screenAiFeature5));
        ScreenAiFeature screenAiFeature7 = ScreenAiFeature.TEXT_TRANSLATABLE;
        Pair pair8 = new Pair(new ScreenAiOption(screenAiFeature7), AbstractC7333p.m15779i(screenAiFeature4));
        ScreenAiFeature screenAiFeature8 = ScreenAiFeature.OBJECT_DETECTION;
        Pair pair9 = new Pair(new ScreenAiOption(screenAiFeature8), AbstractC7333p.m15780j(screenAiFeature, screenAiFeature2));
        ScreenAiFeature screenAiFeature9 = ScreenAiFeature.MULTIMODAL_INFERENCE;
        Pair pair10 = new Pair(new ScreenAiOption(screenAiFeature9), AbstractC7333p.m15780j(screenAiFeature2, screenAiFeature8, screenAiFeature, screenAiFeature4, screenAiFeature6, screenAiFeature5));
        Pair pair11 = new Pair(new ScreenAiOption(screenAiFeature9, ScreenAiSubFeature.MULTIMODAL_CLASSIFICATION_RULE_CAPTURE, true), AbstractC7333p.m15780j(screenAiFeature, screenAiFeature4));
        Pair pair12 = new Pair(new ScreenAiOption(screenAiFeature9, ScreenAiSubFeature.MULTIMODAL_CLASSIFICATION_RULE_AI_SELECT, true), AbstractC7333p.m15780j(screenAiFeature, screenAiFeature4, screenAiFeature2, screenAiFeature5));
        Pair pair13 = new Pair(new ScreenAiOption(screenAiFeature9, ScreenAiSubFeature.MULTIMODAL_EXTRACTION, true), AbstractC7333p.m15780j(screenAiFeature, screenAiFeature4));
        ScreenAiFeature screenAiFeature10 = ScreenAiFeature.AUTO_HIGHLIGHT;
        f16396b = AbstractC7313b0.m15639f(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, new Pair(new ScreenAiOption(screenAiFeature10), AbstractC7333p.m15780j(screenAiFeature, screenAiFeature2, screenAiFeature9, screenAiFeature4, screenAiFeature7, screenAiFeature8)), new Pair(new ScreenAiOption(ScreenAiFeature.TABLE_DETECTION), AbstractC7333p.m15780j(screenAiFeature2, screenAiFeature3, screenAiFeature4)), new Pair(new ScreenAiOption(screenAiFeature10, ScreenAiSubFeature.WITHOUT_MULTIMODAL_CLASSIFICATION, true), AbstractC7333p.m15780j(screenAiFeature, screenAiFeature2, screenAiFeature4, screenAiFeature7, screenAiFeature8)));
    }

    private ScreenAiEngine() {
    }

    /* JADX INFO: renamed from: a */
    public static void m7816a() {
        Recognizer recognizer;
        DeepskyTextExtractor.f17572b.getClass();
        if (DeepskyTextExtractor.f17575e && (recognizer = DeepskyTextExtractor.f17573c) != null) {
            Logger.f13199a.getClass();
            LoggerBase loggerBaseM6513b = Logger.Companion.m6513b("DeepskyTextExtractor");
            long jNanoTime = System.nanoTime();
            loggerBaseM6513b.mo6511c("cancelExtract requested", new Object[0]);
            recognizer.cancelExtract();
            loggerBaseM6513b.mo6511c(AbstractC10177l0.m19438d((System.nanoTime() - jNanoTime) / ((long) 1000000), "cancelExtract returned: ", " ms"), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static AnalyzerFactoryImpl m7817b(Context context) {
        AbstractC6405j.m14278f(context, "context");
        ConfigurationRepository.f12930a.getClass();
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q = ConfigurationRepository.m6266d().m6776Q();
        AbstractC6405j.m14277e(screenAiEngineConfigurationM6776Q, "getScreenAiEngineConfiguration(...)");
        return new AnalyzerFactoryImpl(context, screenAiEngineConfigurationM6776Q);
    }

    /* JADX INFO: renamed from: c */
    public static ScreenAnalysisImpl m7818c(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return new ScreenAnalysisImpl(context, m7817b(context), f16396b);
    }

    /* JADX INFO: renamed from: d */
    public static void m7819d(Context context) {
        AbstractC6405j.m14278f(context, "context");
        AnalyzerFactoryImpl analyzerFactoryImplM7817b = m7817b(context);
        Iterator<E> it = ScreenAiFeature.m7842a().iterator();
        while (it.hasNext()) {
            analyzerFactoryImplM7817b.m7815a((ScreenAiFeature) it.next()).mo7830a();
        }
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ScreenAiEngine$initialize$2(context, null), 3).start();
    }

    /* JADX INFO: renamed from: e */
    public static void m7820e(Context context) {
        AbstractC6405j.m14278f(context, "context");
        AnalyzerFactoryImpl analyzerFactoryImplM7817b = m7817b(context);
        Iterator<E> it = ScreenAiFeature.m7842a().iterator();
        while (it.hasNext()) {
            analyzerFactoryImplM7817b.m7815a((ScreenAiFeature) it.next()).prepare();
        }
    }
}
