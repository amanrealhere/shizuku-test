package com.samsung.android.sdk.scs.p071ai.language;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC2998e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18363a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18364b;

    public /* synthetic */ RunnableC2998e(int i11, Object obj) {
        this.f18363a = i11;
        this.f18364b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f18363a;
        Object obj = this.f18364b;
        switch (i11) {
            case 0:
                ((ServiceRequestBundle) obj).close();
                break;
            case 1:
                ((SpacRequestEnvelope) obj).close();
                break;
            default:
                ((SpacStreamingTaskImpl.Dispatcher) obj).drain();
                break;
        }
    }
}
