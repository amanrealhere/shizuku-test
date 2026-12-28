package com.samsung.android.app.smartcapture.solution.feature.analyzer;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p425rk.C8952a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/Analyzer;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public interface Analyzer {
    /* JADX INFO: renamed from: a */
    default void mo7830a() {
    }

    /* JADX INFO: renamed from: b */
    Object mo7831b(Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, C8952a c8952a, Continuation continuation);

    /* JADX INFO: renamed from: c */
    default boolean mo7832c(ScreenAiSubFeature screenAiSubFeature) {
        return true;
    }

    /* JADX INFO: renamed from: d */
    default List mo7833d(ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        return screenAiContext.f16480c;
    }

    /* JADX INFO: renamed from: e */
    default boolean mo7834e(Bitmap bitmap, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(screenAiOption, "screenAiOption");
        return true;
    }

    default void prepare() {
    }

    default void release() {
    }
}
