package com.samsung.android.imagetranslation.util;

import android.graphics.Point;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.imagetranslation.util.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2761a implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17843a;

    public /* synthetic */ C2761a(int i11) {
        this.f17843a = i11;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f17843a) {
            case 0:
                return BlockInfoUtil.lambda$getWordCount$1((LttOcrResult.LineInfo) obj);
            case 1:
                return BlockInfoUtil.lambda$getMaxLineWidth$0((LttOcrResult.LineInfo) obj);
            case 2:
                return ((LttOcrResult.LineInfo) obj).getString();
            default:
                return OCRResultUtils.lambda$calculateRotatedRect$0((Point) obj);
        }
    }
}
