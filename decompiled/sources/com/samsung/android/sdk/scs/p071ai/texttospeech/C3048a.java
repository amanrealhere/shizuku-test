package com.samsung.android.sdk.scs.p071ai.texttospeech;

import com.samsung.android.sdk.scs.base.tasks.OnCompleteListener;
import com.samsung.android.sdk.scs.base.tasks.Task;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.texttospeech.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3048a implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18439a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TextToSpeech.OnConntectListener f18440b;

    public /* synthetic */ C3048a(TextToSpeech.OnConntectListener onConntectListener, int i11) {
        this.f18439a = i11;
        this.f18440b = onConntectListener;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i11 = this.f18439a;
        TextToSpeech.OnConntectListener onConntectListener = this.f18440b;
        switch (i11) {
            case 0:
                CustomTextToSpeech.lambda$bindSynthesizer$0(onConntectListener, task);
                break;
            case 1:
                TextToSpeech.lambda$bindSynthesizer$0(onConntectListener, task);
                break;
            case 2:
                TextToSpeech.lambda$bindPrivateCloudSynthesizer$3(onConntectListener, task);
                break;
            case 3:
                TextToSpeech.lambda$bindCloudSynthesizer$1(onConntectListener, task);
                break;
            default:
                TextToSpeech.lambda$bindSystemSynthesizer$2(onConntectListener, task);
                break;
        }
    }
}
