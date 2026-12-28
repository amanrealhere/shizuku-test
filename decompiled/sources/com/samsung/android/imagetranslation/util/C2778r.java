package com.samsung.android.imagetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.ArrayList;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.imagetranslation.util.r */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2778r implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17864a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f17865b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f17866c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f17867d;

    public /* synthetic */ C2778r(Object obj, ArrayList arrayList, int i11, int i12) {
        this.f17864a = i12;
        this.f17867d = obj;
        this.f17865b = arrayList;
        this.f17866c = i11;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f17864a) {
            case 0:
                return ((OcrDataToSceneTextConverter) this.f17867d).lambda$convertStLines$3(this.f17865b, this.f17866c, (LttOcrResult.LineInfo) obj);
            default:
                return ((com.samsung.android.livetranslation.util.OcrDataToSceneTextConverter) this.f17867d).lambda$convertStLines$3(this.f17865b, this.f17866c, (LttOcrResult.LineInfo) obj);
        }
    }
}
