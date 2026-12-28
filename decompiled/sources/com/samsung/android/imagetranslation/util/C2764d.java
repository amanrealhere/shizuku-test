package com.samsung.android.imagetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.imagetranslation.util.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2764d implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17844a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17845b;

    public /* synthetic */ C2764d(int i11, Object obj) {
        this.f17844a = i11;
        this.f17845b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = this.f17844a;
        Object obj2 = this.f17845b;
        switch (i11) {
            case 0:
                BrokenLineDetector.lambda$new$0((BrokenLineDetector.C27581) obj2, (LttOcrResult.LineInfo) obj);
                break;
            default:
                LineWidthRule.lambda$getScore$2((LineWidthRule.C27602) obj2, (LttOcrResult.LineInfo) obj);
                break;
        }
    }
}
