package com.samsung.android.app.smartcapture.solution.feature;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.AnalyzerFactoryImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p405qu.C8703g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/ScreenAnalysisImpl;", "Lcom/samsung/android/app/smartcapture/solution/feature/ScreenAnalysis;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenAnalysisImpl implements ScreenAnalysis {

    /* JADX INFO: renamed from: a */
    public final AnalyzerFactoryImpl f16398a;

    /* JADX INFO: renamed from: b */
    public final PipelineDelegate f16399b;

    /* JADX INFO: renamed from: c */
    public final Logger f16400c;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/ScreenAnalysisImpl$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ScreenAnalysisImpl(Context context, AnalyzerFactoryImpl analyzerFactoryImpl, LinkedHashMap featureDependencyMap) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(featureDependencyMap, "featureDependencyMap");
        this.f16398a = analyzerFactoryImpl;
        this.f16399b = new PipelineDelegate(context, analyzerFactoryImpl, featureDependencyMap);
        this.f16400c = Logger.getLogger("ScreenAnalysisImpl");
    }

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap m7826c(Bitmap bitmap, Set screenAiOption, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(screenAiOption, "screenAiOption");
        Map mapM7828e = m7828e(bitmap, screenAiOption, screenAiContext);
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(mapM7828e.size()));
        for (Map.Entry entry : mapM7828e.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((Snapshot) entry.getValue()).data);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap m7827d(Bitmap bitmap, Set screenAiOption, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(screenAiOption, "screenAiOption");
        AbstractC6405j.m14278f(screenAiContext, "screenAiContext");
        PipelineDelegate pipelineDelegate = this.f16399b;
        pipelineDelegate.m7855f(bitmap, screenAiOption);
        Set set = screenAiOption;
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(set, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Object obj : set) {
            linkedHashMap.put(obj, pipelineDelegate.m7854e(bitmap, (ScreenAiOption) obj, screenAiContext));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e */
    public final Map m7828e(Bitmap bitmap, Set screenAiOption, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(screenAiOption, "screenAiOption");
        PipelineDelegate pipelineDelegate = this.f16399b;
        pipelineDelegate.m7855f(bitmap, screenAiOption);
        Set set = screenAiOption;
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(set, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Object obj : set) {
            linkedHashMap.put(obj, pipelineDelegate.m7853d(bitmap, (ScreenAiOption) obj, screenAiContext));
        }
        return (Map) AbstractC0878d0.m2349G(C8703g.f36530a, new ScreenAnalysisImpl$analyzeForSnapshot$1(linkedHashMap, this, null));
    }

    /* JADX INFO: renamed from: f */
    public final void m7829f(Set set) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ScreenAnalysisImpl$release$1(set, this, null), 3);
    }
}
