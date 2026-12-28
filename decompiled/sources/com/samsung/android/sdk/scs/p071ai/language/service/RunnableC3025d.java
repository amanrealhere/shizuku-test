package com.samsung.android.sdk.scs.p071ai.language.service;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.service.d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3025d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18398a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SpacServiceRunnable f18399b;

    public /* synthetic */ RunnableC3025d(SpacServiceRunnable spacServiceRunnable, int i11) {
        this.f18398a = i11;
        this.f18399b = spacServiceRunnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f18398a;
        SpacServiceRunnable spacServiceRunnable = this.f18399b;
        switch (i11) {
            case 0:
                spacServiceRunnable.lambda$startDeadline$3();
                break;
            default:
                spacServiceRunnable.lambda$startDeadline$2();
                break;
        }
    }
}
