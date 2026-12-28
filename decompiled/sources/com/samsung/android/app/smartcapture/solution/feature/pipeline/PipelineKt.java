package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, m14256d2 = {"solution_aiRelease"}, m14257k = 2, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class PipelineKt {
    /* JADX INFO: renamed from: a */
    public static final List m7859a(HashMap map, ScreenAiOption option) {
        AbstractC6405j.m14278f(map, "<this>");
        AbstractC6405j.m14278f(option, "option");
        List list = (List) map.get(option);
        return list == null ? (List) map.get(new ScreenAiOption(option.f16502a)) : list;
    }
}
