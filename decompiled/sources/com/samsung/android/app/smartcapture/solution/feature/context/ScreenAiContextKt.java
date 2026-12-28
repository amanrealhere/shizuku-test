package com.samsung.android.app.smartcapture.solution.feature.context;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, m14256d2 = {"solution_aiRelease"}, m14257k = 2, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class ScreenAiContextKt {
    /* JADX INFO: renamed from: a */
    public static final ScreenAiContext m7841a(Function1 function1) {
        ScreenAiContextBuilder screenAiContextBuilder = new ScreenAiContextBuilder();
        function1.invoke(screenAiContextBuilder);
        return new ScreenAiContext(screenAiContextBuilder.f16485a, screenAiContextBuilder.f16486b, screenAiContextBuilder.f16487c, screenAiContextBuilder.f16488d, screenAiContextBuilder.f16489e, screenAiContextBuilder.f16490f, screenAiContextBuilder.f16491g);
    }
}
