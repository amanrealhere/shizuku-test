package com.samsung.android.livetranslation.util;

import android.graphics.Point;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.livetranslation.util.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2801a implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17883a;

    public /* synthetic */ C2801a(int i11) {
        this.f17883a = i11;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f17883a) {
            case 0:
                return BlockInfoUtil.lambda$getMaxLineWidth$0((LttOcrResult.LineInfo) obj);
            default:
                return OCRResultUtils.lambda$calculateRotatedRect$0((Point) obj);
        }
    }
}
