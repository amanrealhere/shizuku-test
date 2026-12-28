package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3098a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18495a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Runnable f18496b;

    public /* synthetic */ RunnableC3098a(int i11, Runnable runnable) {
        this.f18495a = i11;
        this.f18496b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18495a) {
            case 0:
                AnimationFactory$Companion$createAnimation$1$1.onAnimationStart$lambda$0(this.f18496b);
                break;
            case 1:
                AnimationFactory$Companion$createAnimation$1$1.onAnimationEnd$lambda$1(this.f18496b);
                break;
            case 2:
                AnimationFactory$Companion$createAnimation$1$1.onAnimationCancel$lambda$2(this.f18496b);
                break;
            case 3:
                com.samsung.android.sesl.visualeffect.lighteffects.processinglight.AnimationFactory$Companion$createAnimation$1$1.onAnimationCancel$lambda$2(this.f18496b);
                break;
            case 4:
                com.samsung.android.sesl.visualeffect.lighteffects.processinglight.AnimationFactory$Companion$createAnimation$1$1.onAnimationEnd$lambda$1(this.f18496b);
                break;
            case 5:
                com.samsung.android.sesl.visualeffect.lighteffects.processinglight.AnimationFactory$Companion$createAnimation$1$1.onAnimationStart$lambda$0(this.f18496b);
                break;
            default:
                C2paEmbedder.f13123d.post(C2paEmbedder.f13125f);
                this.f18496b.run();
                break;
        }
    }
}
