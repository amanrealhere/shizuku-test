package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal;

import ag.C0255a;
import ai.C0261d;
import al.C0273a;
import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.IntelligentAnalyticsHelperWrapper;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ScreenAiEngineIAManager;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.StructuredData;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.EventExtractor;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.Extractor;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.ExtractorFactory;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.ReservationExtractor;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.extractdelegate.ChnExtractDelegate;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.extractdelegate.ExtractDelegate;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.extractdelegate.SpacExtractDelegate;
import com.samsung.android.p064ia.support.IaLog;
import com.samsung.android.p064ia.support.IaStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.AbstractC7337t;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/ExtractionSolutionAdapter;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ExtractionSolutionAdapter implements SolutionAdapter {

    /* JADX INFO: renamed from: a */
    public final Configuration.ScreenAiEngineConfiguration f17131a;

    /* JADX INFO: renamed from: b */
    public final ScreenAiEngineIAManager f17132b;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17133a;

        static {
            int[] iArr = new int[Configuration.MultimodalInferenceSolution.values().length];
            try {
                iArr[Configuration.MultimodalInferenceSolution.SPAC_QWEN3_6_35B.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Configuration.MultimodalInferenceSolution.SPAC_GEMMA_4_31B.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17133a = iArr;
        }
    }

    public ExtractionSolutionAdapter(SolutionConfig solutionConfig, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration, ScreenAiEngineIAManager screenAiEngineIAManager) {
        this.f17131a = screenAiEngineConfiguration;
        this.f17132b = screenAiEngineIAManager;
        Logger.f13199a.getClass();
        Logger.Companion.m6513b("ExtractionSolutionAdapter");
    }

    /* JADX INFO: renamed from: e */
    public static ArrayList m8106e(MultimodalEntity multimodalEntity, List list) {
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(MultimodalEntity.m7887d(multimodalEntity, null, (StructuredData) it.next(), 447));
        }
        return arrayList;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: a */
    public final void mo8046a(Context context) {
        AbstractC6405j.m14278f(context, "context");
        m8108d(context);
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        return m8107c(context, bitmap, collectedOnScreenEntityList, screenAiContext, new C0255a(5));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d5  */
    /* JADX INFO: renamed from: c */
    public final ArrayList m8107c(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiContext screenAiContext, Function1 function1) {
        Extractor eventExtractor;
        Extractor extractor;
        long jCurrentTimeMillis;
        List listMo8224a;
        ScreenAiEngineIAManager screenAiEngineIAManager;
        Iterable iterableM8106e;
        long jCurrentTimeMillis2;
        String category;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList arrayList = new ArrayList();
        List list = screenAiContext.f16480c;
        ArrayList<MultimodalEntity> arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof MultimodalEntity) {
                arrayList2.add(obj);
            }
        }
        for (MultimodalEntity multimodalEntity : arrayList2) {
            C0273a c0273a = new C0273a(0, function1);
            if (multimodalEntity.f16692g != null) {
                iterableM8106e = AbstractC7333p.m15779i(multimodalEntity);
            } else {
                Classification.Companion companion = Classification.INSTANCE;
                String key = multimodalEntity.f16688c.getKey();
                companion.getClass();
                Classification classificationM7876a = Classification.Companion.m7876a(key);
                if (classificationM7876a == null) {
                    iterableM8106e = AbstractC7333p.m15779i(multimodalEntity);
                } else {
                    ExtractDelegate extractDelegateM8108d = m8108d(context);
                    if (extractDelegateM8108d == null) {
                        iterableM8106e = AbstractC7333p.m15779i(multimodalEntity);
                    } else {
                        ExtractorFactory.f17477a.getClass();
                        int i11 = ExtractorFactory.WhenMappings.f17478a[classificationM7876a.ordinal()];
                        if (i11 != 1) {
                            if (i11 != 2) {
                                extractor = null;
                            } else {
                                eventExtractor = new ReservationExtractor(extractDelegateM8108d);
                            }
                            if (extractor == null) {
                                iterableM8106e = AbstractC7333p.m15779i(multimodalEntity);
                            } else {
                                jCurrentTimeMillis = System.currentTimeMillis();
                                listMo8224a = extractor.mo8224a(context, bitmap, collectedOnScreenEntityList, new C0261d(c0273a, this, multimodalEntity));
                                if (listMo8224a.isEmpty()) {
                                    iterableM8106e = AbstractC7333p.m15779i(multimodalEntity);
                                } else {
                                    screenAiEngineIAManager = this.f17132b;
                                    if (screenAiEngineIAManager != null) {
                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                        category = classificationM7876a.getKey();
                                        ScreenAiEngineIAManager.Companion companion2 = ScreenAiEngineIAManager.f12857k;
                                        AbstractC6405j.m14278f(category, "category");
                                        if (screenAiEngineIAManager.m6206a().mo6204a() == IaStatus.AVAILABLE) {
                                            IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapperM6206a = screenAiEngineIAManager.m6206a();
                                            IaLog iaLogBuild = new IaLog.Builder("screen_ai_engine_multimodal_extraction").putLog("duration", String.valueOf(jCurrentTimeMillis2)).putLog("category", category).build();
                                            AbstractC6405j.m14277e(iaLogBuild, "build(...)");
                                            intelligentAnalyticsHelperWrapperM6206a.mo6205b(iaLogBuild);
                                        }
                                    }
                                    iterableM8106e = m8106e(multimodalEntity, listMo8224a);
                                }
                            }
                        } else {
                            eventExtractor = new EventExtractor(extractDelegateM8108d);
                        }
                        extractor = eventExtractor;
                        if (extractor == null) {
                            iterableM8106e = AbstractC7333p.m15779i(multimodalEntity);
                        } else {
                            jCurrentTimeMillis = System.currentTimeMillis();
                            listMo8224a = extractor.mo8224a(context, bitmap, collectedOnScreenEntityList, new C0261d(c0273a, this, multimodalEntity));
                            if (listMo8224a.isEmpty()) {
                                iterableM8106e = AbstractC7333p.m15779i(multimodalEntity);
                            } else {
                                screenAiEngineIAManager = this.f17132b;
                                if (screenAiEngineIAManager != null) {
                                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                    category = classificationM7876a.getKey();
                                    ScreenAiEngineIAManager.Companion companion3 = ScreenAiEngineIAManager.f12857k;
                                    AbstractC6405j.m14278f(category, "category");
                                    if (screenAiEngineIAManager.m6206a().mo6204a() == IaStatus.AVAILABLE) {
                                        IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapperM6206a2 = screenAiEngineIAManager.m6206a();
                                        IaLog iaLogBuild2 = new IaLog.Builder("screen_ai_engine_multimodal_extraction").putLog("duration", String.valueOf(jCurrentTimeMillis2)).putLog("category", category).build();
                                        AbstractC6405j.m14277e(iaLogBuild2, "build(...)");
                                        intelligentAnalyticsHelperWrapperM6206a2.mo6205b(iaLogBuild2);
                                    }
                                }
                                iterableM8106e = m8106e(multimodalEntity, listMo8224a);
                            }
                        }
                    }
                }
            }
            AbstractC7337t.m15788r(arrayList, iterableM8106e);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final ExtractDelegate m8108d(Context context) {
        boolean zM6379c = FeatureUtils.m6379c();
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration = this.f17131a;
        if (zM6379c) {
            ChnExtractDelegate chnExtractDelegate = new ChnExtractDelegate(screenAiEngineConfiguration);
            AbstractC6405j.m14278f(context, "context");
            return chnExtractDelegate;
        }
        Configuration.MultimodalInferenceSolution multimodalInferenceSolutionM6892J0 = screenAiEngineConfiguration.m6892J0();
        int i11 = multimodalInferenceSolutionM6892J0 == null ? -1 : WhenMappings.f17133a[multimodalInferenceSolutionM6892J0.ordinal()];
        if (i11 != 1 && i11 != 2) {
            return null;
        }
        SpacExtractDelegate spacExtractDelegate = new SpacExtractDelegate(screenAiEngineConfiguration);
        AbstractC6405j.m14278f(context, "context");
        return spacExtractDelegate;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    public final void initialize(Context context) {
        AbstractC6405j.m14278f(context, "context");
        m8108d(context);
    }
}
