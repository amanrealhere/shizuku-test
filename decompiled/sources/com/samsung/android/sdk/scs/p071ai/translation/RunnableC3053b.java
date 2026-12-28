package com.samsung.android.sdk.scs.p071ai.translation;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.translation.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3053b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18446a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18447b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18448c;

    public /* synthetic */ RunnableC3053b(int i11, Object obj, Object obj2) {
        this.f18446a = i11;
        this.f18448c = obj;
        this.f18447b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18446a) {
            case 0:
                ((NeuralTranslationByChunkRunnable) this.f18448c).lambda$execute$0((NeuralTranslationResult) this.f18447b);
                break;
            case 1:
                ((NeuralTranslationRunnable.BinderC30501) this.f18448c).lambda$onSuccess$0((NeuralTranslationResult) this.f18447b);
                break;
            default:
                ((NeuralTranslationRunnable.BinderC30501) this.f18448c).lambda$onFailure$1((NeuralTranslationErrorCode) this.f18447b);
                break;
        }
    }
}
