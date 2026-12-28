package p228j;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.WeakHashMap;
import p083d4.AbstractC3910t;
import p083d4.C3908s;

/* JADX INFO: renamed from: j.l */
/* JADX INFO: loaded from: classes.dex */
public final class C5948l implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogInterfaceC5952n f26722a;

    public C5948l(DialogInterfaceC5952n dialogInterfaceC5952n) {
        this.f26722a = dialogInterfaceC5952n;
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackCancelled() {
        DialogInterfaceC5952n dialogInterfaceC5952n = this.f26722a;
        View view = dialogInterfaceC5952n.f26733b;
        dialogInterfaceC5952n.f26733b = null;
        if (view != null) {
            WeakHashMap weakHashMap = AbstractC3910t.f20490c;
            Animator animator = (Animator) weakHashMap.remove(view);
            if (animator != null) {
                animator.cancel();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
            animatorSet.setInterpolator(AbstractC3910t.f20489b);
            animatorSet.setDuration(100L);
            animatorSet.addListener(new C3908s(0, view, animatorSet));
            weakHashMap.put(view, animatorSet);
            animatorSet.start();
        }
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        DialogInterfaceC5952n dialogInterfaceC5952n = this.f26722a;
        dialogInterfaceC5952n.f26733b = null;
        dialogInterfaceC5952n.cancel();
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackProgressed(BackEvent backEvent) {
        float progress = backEvent.getProgress();
        DialogInterfaceC5952n dialogInterfaceC5952n = this.f26722a;
        View view = dialogInterfaceC5952n.f26733b;
        if (view == null) {
            return;
        }
        float f11 = dialogInterfaceC5952n.f26737f;
        Animator animator = (Animator) AbstractC3910t.f20490c.remove(view);
        if (animator != null) {
            animator.cancel();
        }
        float interpolation = AbstractC3910t.f20488a.getInterpolation(Math.max(0.0f, Math.min(1.0f, progress)));
        float f12 = (0.0f * interpolation) + 0.0f;
        float fM8484a = AbstractC2834b.m8484a(f11, 0.0f, interpolation, 0.0f);
        if (Float.isNaN(f12) || Float.isNaN(fM8484a)) {
            return;
        }
        view.setTranslationX(f12);
        view.setTranslationY(fM8484a);
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackStarted(BackEvent backEvent) {
        int swipeEdge = backEvent.getSwipeEdge();
        DialogInterfaceC5952n dialogInterfaceC5952n = this.f26722a;
        dialogInterfaceC5952n.f26733b = (swipeEdge == 2 || dialogInterfaceC5952n.getWindow() == null) ? null : dialogInterfaceC5952n.getWindow().getDecorView();
    }
}
