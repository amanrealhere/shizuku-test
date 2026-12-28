package com.samsung.android.imagetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.sdk.scs.p071ai.text.bnlp.Token;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.samsung.android.imagetranslation.util.j */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2770j implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17854a;

    public /* synthetic */ C2770j(int i11) {
        this.f17854a = i11;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f17854a) {
            case 0:
                return LineWidthRule.lambda$getScore$0((LttOcrResult.BlockInfo) obj);
            case 1:
                return NLPAnalyzer.lambda$isSentenceBlock$1((Token) obj);
            case 2:
                return ParagraphRenderLineBreaker.BulletParagraphDetector.lambda$new$0((LttOcrResult.LineInfo) obj);
            case 3:
                return OcrDataToSceneTextConverter.lambda$convert$0((LttOcrResult.BlockInfo) obj);
            case 4:
                return OcrDataToSceneTextConverter.lambda$convertStLines$2((LttOcrResult.LineInfo) obj);
            default:
                return OcrDataToSceneTextConverter.lambda$convertStWords$4((LttOcrResult.WordInfo) obj);
        }
    }
}
