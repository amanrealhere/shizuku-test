package com.samsung.android.livetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.livetranslation.util.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2802b implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17884a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17885b;

    public /* synthetic */ C2802b(int i11, Object obj) {
        this.f17884a = i11;
        this.f17885b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = this.f17884a;
        Object obj2 = this.f17885b;
        switch (i11) {
            case 0:
                BrokenLineDetector.lambda$new$0((BrokenLineDetector.C27981) obj2, (LttOcrResult.LineInfo) obj);
                break;
            default:
                LineWidthRule.lambda$getScore$2((LineWidthRule.C28002) obj2, (LttOcrResult.LineInfo) obj);
                break;
        }
    }
}
