package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3101d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18505a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnimationManager.AnimationCallback f18506b;

    public /* synthetic */ RunnableC3101d(AnimationManager.AnimationCallback animationCallback, int i11) {
        this.f18505a = i11;
        this.f18506b = animationCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f18505a;
        AnimationManager.AnimationCallback animationCallback = this.f18506b;
        switch (i11) {
            case 0:
                AnimationManager.createSizeAnimation$lambda$7(animationCallback);
                break;
            case 1:
                AnimationManager.createNowBarAnimation$lambda$21(animationCallback);
                break;
            case 2:
                AnimationManager.createLuminanceAnimation$lambda$12(animationCallback);
                break;
            default:
                AnimationManager.hideByLuminance$lambda$24(animationCallback);
                break;
        }
    }
}
