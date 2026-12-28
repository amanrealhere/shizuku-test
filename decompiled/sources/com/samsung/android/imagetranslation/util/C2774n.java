package com.samsung.android.imagetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.function.ToIntFunction;

/* JADX INFO: renamed from: com.samsung.android.imagetranslation.util.n */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2774n implements ToIntFunction {
    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        return LineWidthRule.LineOutlierDetector.lambda$getMeanHeight$0((LttOcrResult.LineInfo) obj);
    }
}
