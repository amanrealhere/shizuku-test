package com.samsung.android.livetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.livetranslation.util.l */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2812l implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17895a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ OcrDataToSceneTextConverter f17896b;

    public /* synthetic */ C2812l(OcrDataToSceneTextConverter ocrDataToSceneTextConverter, int i11) {
        this.f17895a = i11;
        this.f17896b = ocrDataToSceneTextConverter;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i11 = this.f17895a;
        OcrDataToSceneTextConverter ocrDataToSceneTextConverter = this.f17896b;
        switch (i11) {
            case 0:
                return ocrDataToSceneTextConverter.lambda$convertStChars$7((LttOcrResult.CharInfo) obj);
            default:
                return ocrDataToSceneTextConverter.lambda$convertStWords$5((LttOcrResult.WordInfo) obj);
        }
    }
}
