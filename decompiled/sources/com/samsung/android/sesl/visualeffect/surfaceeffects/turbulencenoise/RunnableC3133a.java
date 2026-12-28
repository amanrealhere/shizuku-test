package com.samsung.android.sesl.visualeffect.surfaceeffects.turbulencenoise;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.surfaceeffects.turbulencenoise.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3133a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18591a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TurbulenceNoiseController f18592b;

    public /* synthetic */ RunnableC3133a(TurbulenceNoiseController turbulenceNoiseController, int i11) {
        this.f18591a = i11;
        this.f18592b = turbulenceNoiseController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f18591a;
        TurbulenceNoiseController turbulenceNoiseController = this.f18592b;
        switch (i11) {
            case 0:
                TurbulenceNoiseController.playEaseOutAnimation$lambda$0(turbulenceNoiseController);
                break;
            case 1:
                turbulenceNoiseController.playEaseOutAnimation();
                break;
            default:
                turbulenceNoiseController.playMainAnimation();
                break;
        }
    }
}
