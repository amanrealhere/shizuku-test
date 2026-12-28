package com.samsung.android.app.smartcapture.solution.feature;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/ScreenAnalysis;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public interface ScreenAnalysis {
    /* JADX INFO: renamed from: a */
    static boolean m7824a(ScreenAnalysis screenAnalysis, Bitmap bitmap, ScreenAiOption screenAiOption) {
        ScreenAiContext screenAiContext = new ScreenAiContext(0);
        ScreenAnalysisImpl screenAnalysisImpl = (ScreenAnalysisImpl) screenAnalysis;
        screenAnalysisImpl.getClass();
        AbstractC6405j.m14278f(bitmap, "bitmap");
        return screenAnalysisImpl.f16398a.m7815a(screenAiOption.f16502a).mo7834e(bitmap, screenAiOption, screenAiContext);
    }
}
