package com.samsung.android.livetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.function.ToDoubleFunction;

/* JADX INFO: renamed from: com.samsung.android.livetranslation.util.h */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2808h implements ToDoubleFunction {
    @Override // java.util.function.ToDoubleFunction
    public final double applyAsDouble(Object obj) {
        return LineWidthRule.LineOutlierDetector.lambda$getStdDeviation$1((LttOcrResult.LineInfo) obj);
    }
}
