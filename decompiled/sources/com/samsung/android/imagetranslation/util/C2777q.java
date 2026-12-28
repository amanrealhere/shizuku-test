package com.samsung.android.imagetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.imagetranslation.util.q */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2777q implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17862a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ OcrDataToSceneTextConverter f17863b;

    public /* synthetic */ C2777q(OcrDataToSceneTextConverter ocrDataToSceneTextConverter, int i11) {
        this.f17862a = i11;
        this.f17863b = ocrDataToSceneTextConverter;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i11 = this.f17862a;
        OcrDataToSceneTextConverter ocrDataToSceneTextConverter = this.f17863b;
        switch (i11) {
            case 0:
                return ocrDataToSceneTextConverter.lambda$convertStChars$7((LttOcrResult.CharInfo) obj);
            default:
                return ocrDataToSceneTextConverter.lambda$convertStWords$5((LttOcrResult.WordInfo) obj);
        }
    }
}
