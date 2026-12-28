package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.extractdelegate;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.model.GenerationConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.model.Prompt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/extractor/extractdelegate/ExtractDelegate;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public interface ExtractDelegate {
    /* JADX INFO: renamed from: a */
    GenerationConfig mo8229a();

    /* JADX INFO: renamed from: b */
    Prompt mo8230b(Context context, List list, Classification classification);

    /* JADX INFO: renamed from: c */
    String mo8231c(Context context, Bitmap bitmap, GenerationConfig generationConfig, Prompt prompt, Function1 function1);
}
