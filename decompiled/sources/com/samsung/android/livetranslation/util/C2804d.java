package com.samsung.android.livetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.samsung.android.livetranslation.util.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2804d implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17888a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17889b;

    public /* synthetic */ C2804d(int i11, Object obj) {
        this.f17888a = i11;
        this.f17889b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i11 = this.f17888a;
        Object obj2 = this.f17889b;
        switch (i11) {
            case 0:
                return LineWidthRule.lambda$getScore$1((LineWidthRule.LineOutlierDetector) obj2, (LttOcrResult.LineInfo) obj);
            default:
                return ((OcrDataToSceneTextConverter) obj2).lambda$convertStChars$6((LttOcrResult.CharInfo) obj);
        }
    }
}
