package com.samsung.android.scs.p069ai.sdkcommon.asr;

import com.samsung.android.app.sdk.deepsky.classifier.TextClassifierExtraUtils;
import com.samsung.android.sdk.scs.p071ai.visual.VisualErrorCode;
import java.util.ArrayList;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.samsung.android.scs.ai.sdkcommon.asr.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2843a implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17915a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f17916b;

    public /* synthetic */ C2843a(int i11, int i12) {
        this.f17915a = i12;
        this.f17916b = i11;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i11 = this.f17915a;
        int i12 = this.f17916b;
        switch (i11) {
            case 0:
                return DialogInfo.lambda$getSpeechInfosById$0(i12, (SpeechInfo) obj);
            case 1:
                return VisualErrorCode.lambda$toCoreErrorCode$0(i12, (VisualErrorCode) obj);
            case 2:
                return com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.lambda$toCoreErrorCode$0(i12, (com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode) obj);
            case 3:
                return TextClassifierExtraUtils.lambda$getEntityIndex$4(i12, (int[]) obj);
            default:
                return TextClassifierExtraUtils.lambda$getEntityExtras$7(i12, (ArrayList) obj);
        }
    }
}
