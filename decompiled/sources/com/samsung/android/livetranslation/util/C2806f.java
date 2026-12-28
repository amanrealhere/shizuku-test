package com.samsung.android.livetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.samsung.android.livetranslation.util.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2806f implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17891a;

    public /* synthetic */ C2806f(int i11) {
        this.f17891a = i11;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f17891a) {
            case 0:
                return LineWidthRule.lambda$getScore$0((LttOcrResult.BlockInfo) obj);
            case 1:
                return ParagraphRenderLineBreaker.BulletParagraphDetector.lambda$new$0((LttOcrResult.LineInfo) obj);
            case 2:
                return OcrDataToSceneTextConverter.lambda$convertStLines$2((LttOcrResult.LineInfo) obj);
            case 3:
                return OcrDataToSceneTextConverter.lambda$convert$0((LttOcrResult.BlockInfo) obj);
            default:
                return OcrDataToSceneTextConverter.lambda$convertStWords$4((LttOcrResult.WordInfo) obj);
        }
    }
}
