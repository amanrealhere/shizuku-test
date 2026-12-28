package com.samsung.android.app.smartcapture.solution.solutionadapter;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public interface SolutionAdapter {
    /* JADX INFO: renamed from: a */
    default void mo8046a(Context context) {
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX INFO: renamed from: b */
    List mo8047b(Context context, Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext);

    default void initialize(Context context) {
        AbstractC6405j.m14278f(context, "context");
    }
}
