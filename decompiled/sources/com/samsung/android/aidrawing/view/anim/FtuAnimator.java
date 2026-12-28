package com.samsung.android.aidrawing.view.anim;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.app.smartcapture.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0153r;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/anim/FtuAnimator;", "Lcom/samsung/android/aidrawing/view/anim/AiDrawingAnimator;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FtuAnimator extends AiDrawingAnimator {

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ int f9581w = 0;

    /* JADX INFO: renamed from: d */
    public final DrawingActivity f9582d;

    /* JADX INFO: renamed from: e */
    public final LottieAnimationView f9583e;

    /* JADX INFO: renamed from: f */
    public final LottieAnimationView f9584f;

    /* JADX INFO: renamed from: g */
    public final List f9585g;

    /* JADX INFO: renamed from: h */
    public final FrameLayout f9586h;

    /* JADX INFO: renamed from: i */
    public final Long[] f9587i;

    /* JADX INFO: renamed from: j */
    public final long f9588j;

    /* JADX INFO: renamed from: k */
    public final long f9589k;

    /* JADX INFO: renamed from: l */
    public final Integer[] f9590l;

    /* JADX INFO: renamed from: m */
    public final long f9591m;

    /* JADX INFO: renamed from: n */
    public final long f9592n;

    /* JADX INFO: renamed from: o */
    public final long f9593o;

    /* JADX INFO: renamed from: p */
    public final long f9594p;

    /* JADX INFO: renamed from: q */
    public final long f9595q;

    /* JADX INFO: renamed from: r */
    public final long f9596r;

    /* JADX INFO: renamed from: s */
    public final long f9597s;

    /* JADX INFO: renamed from: t */
    public final PathInterpolator f9598t;

    /* JADX INFO: renamed from: u */
    public final LinearInterpolator f9599u;

    /* JADX INFO: renamed from: v */
    public final PathInterpolator f9600v;

    public FtuAnimator(DrawingActivity drawingActivity, LottieAnimationView ftuLottie, LottieAnimationView ftuLottieForBtn, List ftuTextList, FrameLayout ftuStartButton) {
        AbstractC6405j.m14278f(ftuLottie, "ftuLottie");
        AbstractC6405j.m14278f(ftuLottieForBtn, "ftuLottieForBtn");
        AbstractC6405j.m14278f(ftuTextList, "ftuTextList");
        AbstractC6405j.m14278f(ftuStartButton, "ftuStartButton");
        this.f9582d = drawingActivity;
        this.f9583e = ftuLottie;
        this.f9584f = ftuLottieForBtn;
        this.f9585g = ftuTextList;
        this.f9586h = ftuStartButton;
        Logger.f8663a.getClass();
        Logger.Companion companion = Logger.Companion.f8664a;
        this.f9587i = new Long[]{200L, 5533L, 7199L};
        this.f9588j = 300L;
        this.f9589k = 150L;
        this.f9590l = new Integer[]{5500, 7116};
        this.f9591m = 100L;
        this.f9592n = 166L;
        this.f9593o = 100L;
        this.f9594p = 7199L;
        this.f9595q = 400L;
        this.f9596r = 200L;
        this.f9597s = 150L;
        this.f9598t = new PathInterpolator(0.16f, 0.0f, 0.2f, 1.0f);
        this.f9599u = new LinearInterpolator();
        this.f9600v = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);
    }

    /* JADX INFO: renamed from: f */
    public final AnimatorSet m5058f(int i11) {
        final TextView textView = (TextView) this.f9585g.get(i11);
        ObjectAnimator objectAnimatorM5053d = AiDrawingAnimator.m5053d(this, textView, this.f9582d.getResources().getDimensionPixelSize(R.dimen.ai_drawing_ftu_text_move_length), 0.0f, "translationY", this.f9598t, this.f9588j);
        ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(this, textView, 0.0f, 1.0f, 0, this.f9599u, this.f9589k);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorM5053d, objectAnimatorM5051b);
        animatorSet.setStartDelay(this.f9587i[i11].longValue());
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.FtuAnimator$getFtuTextAppearAnim$lambda$0$$inlined$doOnStart$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                TextView textView2 = textView;
                textView2.setAlpha(0.0f);
                textView2.setVisibility(0);
            }
        });
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.FtuAnimator$getFtuTextAppearAnim$lambda$0$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                textView.setAlpha(1.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        return animatorSet;
    }

    /* JADX INFO: renamed from: g */
    public final ObjectAnimator m5059g(int i11) {
        TextView textView = (TextView) this.f9585g.get(i11);
        return AiDrawingAnimator.m5050a(textView, 1.0f, 0.0f, this.f9590l[i11].intValue(), this.f9599u, this.f9591m, new C0153r(18, textView));
    }
}
