package com.samsung.android.uikit.visualeffect.surfaceeffects.turbulencenoise;

/* JADX INFO: renamed from: com.samsung.android.uikit.visualeffect.surfaceeffects.turbulencenoise.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3190a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18649a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TurbulenceNoiseController f18650b;

    public /* synthetic */ RunnableC3190a(TurbulenceNoiseController turbulenceNoiseController, int i11) {
        this.f18649a = i11;
        this.f18650b = turbulenceNoiseController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f18649a;
        TurbulenceNoiseController turbulenceNoiseController = this.f18650b;
        switch (i11) {
            case 0:
                turbulenceNoiseController.playEaseOutAnimation();
                break;
            case 1:
                turbulenceNoiseController.playMainAnimation();
                break;
            default:
                TurbulenceNoiseController.playEaseOutAnimation$lambda$0(turbulenceNoiseController);
                break;
        }
    }
}
