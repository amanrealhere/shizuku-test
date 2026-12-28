package p261kb;

import android.view.animation.Animation;
import com.google.android.material.tabs.SeslTabRoundRectIndicator;

/* JADX INFO: renamed from: kb.b */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationAnimationListenerC6342b implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SeslTabRoundRectIndicator f27974a;

    public AnimationAnimationListenerC6342b(SeslTabRoundRectIndicator seslTabRoundRectIndicator) {
        this.f27974a = seslTabRoundRectIndicator;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f27974a.f7168a = null;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
