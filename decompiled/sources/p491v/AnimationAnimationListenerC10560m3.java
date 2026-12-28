package p491v;

import android.view.animation.Animation;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: renamed from: v.m3 */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationAnimationListenerC10560m3 implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f42178a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SwitchCompat f42179b;

    public AnimationAnimationListenerC10560m3(SwitchCompat switchCompat, boolean z9) {
        this.f42179b = switchCompat;
        this.f42178a = z9;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        SwitchCompat switchCompat = this.f42179b;
        if (switchCompat.f1128K2 == animation) {
            switchCompat.setThumbPosition(this.f42178a ? 1.0f : 0.0f);
            switchCompat.f1128K2 = null;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
