package com.samsung.android.sdk.scs.p071ai.asr;

import com.samsung.android.sivs.p073ai.sdkcommon.asr.SpeechRecognitionConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.h */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2945h implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18297a;

    public /* synthetic */ C2945h(int i11) {
        this.f18297a = i11;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18297a) {
            case 0:
                return SpeechRecognitionConst.SERVICE_SYSTEM_BIND_ACTION;
            case 1:
                return SpeechRecognitionConst.SERVICE_BIND_ACTION;
            case 2:
                return SpeechRecognizerControl.lambda$static$0();
            case 3:
                return new ArrayList();
            case 4:
                return new String();
            case 5:
                return Collections.EMPTY_SET;
            default:
                return RecognitionConfig.Builder.lambda$build$2();
        }
    }
}
