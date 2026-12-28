package com.samsung.android.sdk.scs.p071ai.asr_6_0;

import com.samsung.android.scs.p069ai.sdkcommon.asr.SpeechRecognitionConst;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr_6_0.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2972f implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18331a;

    public /* synthetic */ C2972f(int i11) {
        this.f18331a = i11;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18331a) {
            case 0:
                return SpeechRecognitionConst.SERVICE_SYSTEM_BIND_ACTION;
            case 1:
                return SpeechRecognitionConst.SERVICE_BIND_ACTION;
            case 2:
                return SpeechRecognizerControl.lambda$static$0();
            default:
                return RecognitionConfig.Builder.lambda$build$2();
        }
    }
}
