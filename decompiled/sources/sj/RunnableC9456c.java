package sj;

import android.animation.AnimatorSet;
import com.samsung.android.app.smartcapture.screenshot.SplitAnimationLayout;

/* JADX INFO: renamed from: sj.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9456c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38880a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnimatorSet f38881b;

    public /* synthetic */ RunnableC9456c(AnimatorSet animatorSet, int i11) {
        this.f38880a = i11;
        this.f38881b = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f38880a;
        AnimatorSet animatorSet = this.f38881b;
        switch (i11) {
            case 0:
                animatorSet.start();
                break;
            case 1:
                int i12 = SplitAnimationLayout.f14832k2;
                animatorSet.start();
                break;
            default:
                int i13 = SplitAnimationLayout.f14832k2;
                animatorSet.start();
                break;
        }
    }
}
