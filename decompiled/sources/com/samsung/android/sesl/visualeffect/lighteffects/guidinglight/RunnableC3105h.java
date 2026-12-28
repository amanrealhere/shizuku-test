package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.h */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3105h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18515a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnimationManager f18516b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f18517c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AnimationManager.AnimationCallback f18518d;

    public /* synthetic */ RunnableC3105h(AnimationManager animationManager, float f11, AnimationManager.AnimationCallback animationCallback, int i11) {
        this.f18515a = i11;
        this.f18516b = animationManager;
        this.f18517c = f11;
        this.f18518d = animationCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18515a) {
            case 0:
                AnimationManager.createLuminanceAnimation$lambda$11(this.f18516b, this.f18517c, this.f18518d);
                break;
            default:
                AnimationManager.hideByLuminance$lambda$23(this.f18516b, this.f18517c, this.f18518d);
                break;
        }
    }
}
