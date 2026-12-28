package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.g */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3104g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18513a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnimationManager f18514b;

    public /* synthetic */ RunnableC3104g(AnimationManager animationManager, int i11) {
        this.f18513a = i11;
        this.f18514b = animationManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f18513a;
        AnimationManager animationManager = this.f18514b;
        switch (i11) {
            case 0:
                AnimationManager.createNowBarAnimation$lambda$14(animationManager);
                break;
            default:
                AnimationManager.createSizeAnimation$lambda$3(animationManager);
                break;
        }
    }
}
