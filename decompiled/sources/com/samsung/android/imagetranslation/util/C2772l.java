package com.samsung.android.imagetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.function.ToDoubleFunction;

/* JADX INFO: renamed from: com.samsung.android.imagetranslation.util.l */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2772l implements ToDoubleFunction {
    @Override // java.util.function.ToDoubleFunction
    public final double applyAsDouble(Object obj) {
        return LineWidthRule.LineOutlierDetector.lambda$getStdDeviation$1((LttOcrResult.LineInfo) obj);
    }
}
