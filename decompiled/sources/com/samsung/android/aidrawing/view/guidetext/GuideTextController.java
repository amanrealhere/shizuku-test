package com.samsung.android.aidrawing.view.guidetext;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.view.ImageLocationInfo;
import com.samsung.android.aidrawing.view.anim.AiDrawingAnimator;
import com.samsung.android.aidrawing.view.anim.GuideTextAnimator;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/guidetext/GuideTextController;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GuideTextController {

    /* JADX INFO: renamed from: a */
    public final AiDrawingBodyLayoutBinding f9738a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f9739b;

    /* JADX INFO: renamed from: c */
    public final GuideTextAnimator f9740c;

    /* JADX INFO: renamed from: d */
    public boolean f9741d;

    public GuideTextController(AiDrawingBodyLayoutBinding binding) {
        AbstractC6405j.m14278f(binding, "binding");
        this.f9738a = binding;
        Logger.f8663a.getClass();
        this.f9739b = Logger.Companion.m4849a("GuideTextController");
        this.f9740c = new GuideTextAnimator();
    }

    /* JADX INFO: renamed from: a */
    public final View m5089a() {
        ModeStateManager.f8683a.getClass();
        boolean zM4863c = ModeStateManager.m4863c();
        AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = this.f9738a;
        if (!zM4863c) {
            TextView textView = aiDrawingBodyLayoutBinding.f8782w2;
            AbstractC6405j.m14275c(textView);
            return textView;
        }
        if (!this.f9741d) {
            this.f9741d = true;
            m5090b();
        }
        FrameLayout frameLayout = aiDrawingBodyLayoutBinding.f8781v2;
        AbstractC6405j.m14275c(frameLayout);
        return frameLayout;
    }

    /* JADX INFO: renamed from: b */
    public final void m5090b() {
        FrameLayout frameLayout = this.f9738a.f8781v2;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        FlowFactory.f8474a.getClass();
        ImageLocationInfo imageLocationInfo = (ImageLocationInfo) FlowFactory.f8475b.f8632Q.f8605p.f21943a.getValue();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) (imageLocationInfo.f9523d + imageLocationInfo.f9521b + frameLayout.getContext().getResources().getDimensionPixelSize(R.dimen.ai_drawing_sketch_guided_inpainting_guide_top_margin));
        frameLayout.requestLayout();
    }

    /* JADX INFO: renamed from: c */
    public final void m5091c() {
        final View viewM5089a = m5089a();
        ModeStateManager.f8683a.getClass();
        this.f9739b.m4853d(AbstractC0073a.m164p("updateGuideTextVisibility isDrawingMode=", ModeStateManager.m4861a()), new Object[0]);
        FlowFactory.f8474a.getClass();
        if (((Boolean) FlowFactory.f8475b.f8632Q.f8587H.f21943a.getValue()).booleanValue()) {
            viewM5089a.setVisibility(8);
            return;
        }
        if (ModeStateManager.m4861a()) {
            boolean zM5139h = this.f9738a.f8783x2.m5139h();
            GuideTextAnimator guideTextAnimator = this.f9740c;
            if (zM5139h) {
                guideTextAnimator.m5060f(viewM5089a);
                return;
            }
            PathInterpolator pathInterpolator = guideTextAnimator.f9561a;
            if (viewM5089a.getVisibility() == 0) {
                return;
            }
            Property SCALE_X = View.SCALE_X;
            AbstractC6405j.m14277e(SCALE_X, "SCALE_X");
            ObjectAnimator objectAnimatorM5054e = AiDrawingAnimator.m5054e(viewM5089a, SCALE_X, 0.9f, 1.0f, pathInterpolator, 400L);
            Property SCALE_Y = View.SCALE_Y;
            AbstractC6405j.m14277e(SCALE_Y, "SCALE_Y");
            ObjectAnimator objectAnimatorM5054e2 = AiDrawingAnimator.m5054e(viewM5089a, SCALE_Y, 0.9f, 1.0f, pathInterpolator, 400L);
            ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(guideTextAnimator, viewM5089a, 0.0f, 1.0f, 0, guideTextAnimator.f9562b, 200L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorM5054e, objectAnimatorM5054e2, objectAnimatorM5051b);
            animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.GuideTextAnimator$showGuideText$lambda$0$$inlined$doOnStart$1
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
                    View view = viewM5089a;
                    view.setAlpha(0.0f);
                    view.setVisibility(0);
                }
            });
            animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.GuideTextAnimator$showGuideText$lambda$0$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    viewM5089a.setAlpha(1.0f);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            });
            animatorSet.start();
        }
    }
}
