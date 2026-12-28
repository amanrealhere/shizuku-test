package com.samsung.android.sdk.scs.p071ai.translation;

import com.samsung.android.sdk.scs.base.tasks.OnCompleteListener;
import com.samsung.android.sdk.scs.base.tasks.Task;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.translation.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3057f implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18457a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ NeuralTranslator f18458b;

    public /* synthetic */ C3057f(NeuralTranslator neuralTranslator, int i11) {
        this.f18457a = i11;
        this.f18458b = neuralTranslator;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i11 = this.f18457a;
        NeuralTranslator neuralTranslator = this.f18458b;
        switch (i11) {
            case 0:
                neuralTranslator.lambda$clear$3(task);
                break;
            case 1:
                neuralTranslator.lambda$refresh$5(task);
                break;
            default:
                neuralTranslator.lambda$clear$4(task);
                break;
        }
    }
}
