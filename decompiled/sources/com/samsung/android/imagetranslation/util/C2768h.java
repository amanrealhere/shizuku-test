package com.samsung.android.imagetranslation.util;

import android.content.Context;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.samsung.android.imagetranslation.util.h */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2768h implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17851a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17852b;

    public /* synthetic */ C2768h(int i11, Object obj) {
        this.f17851a = i11;
        this.f17852b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i11 = this.f17851a;
        Object obj2 = this.f17852b;
        switch (i11) {
            case 0:
                return LineWidthRule.lambda$getScore$1((LineWidthRule.LineOutlierDetector) obj2, (LttOcrResult.LineInfo) obj);
            case 1:
                return NLPAnalyzer.lambda$new$0((Context) obj2, (String) obj);
            default:
                return ((OcrDataToSceneTextConverter) obj2).lambda$convertStChars$6((LttOcrResult.CharInfo) obj);
        }
    }
}
