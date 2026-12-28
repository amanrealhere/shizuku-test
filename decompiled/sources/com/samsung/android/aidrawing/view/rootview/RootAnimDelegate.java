package com.samsung.android.aidrawing.view.rootview;

import af.ViewOnClickListenerC0248f;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.databinding.ActivityDrawingBinding;
import com.samsung.android.aidrawing.saccount.AiFeatureController;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.aidrawing.view.anim.AiDrawingAnimator;
import com.samsung.android.aidrawing.view.anim.FtuAnimator;
import com.samsung.android.aidrawing.view.anim.PanelAnimator;
import com.samsung.android.aidrawing.view.ftu.FtuController;
import com.samsung.android.aidrawing.view.ftu.FtuParams;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/rootview/RootAnimDelegate;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RootAnimDelegate {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9754a;

    /* JADX INFO: renamed from: b */
    public final ActivityDrawingBinding f9755b;

    /* JADX INFO: renamed from: c */
    public final PanelAnimator f9756c;

    public RootAnimDelegate(DrawingActivity drawingActivity, ActivityDrawingBinding activityDrawingBinding) {
        this.f9754a = drawingActivity;
        this.f9755b = activityDrawingBinding;
        this.f9756c = new PanelAnimator(drawingActivity);
    }

    /* JADX INFO: renamed from: a */
    public final void m5098a() {
        AiFeatureController.f9390a.getClass();
        DrawingActivity drawingActivity = this.f9754a;
        if (AiFeatureController.m4996d(drawingActivity)) {
            FlowFactory.f8474a.getClass();
            FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateGuideTextVisibility.f8541a, "");
            return;
        }
        final int i11 = 1;
        if (new AiDrawingSettingsProvider(drawingActivity).f9482c.getBoolean("PREF_KEY_NEED_FTU", true)) {
            ModeStateManager.f8683a.getClass();
            if (ModeStateManager.m4865e()) {
                ActivityDrawingBinding activityDrawingBinding = this.f9755b;
                ConstraintLayout constraintLayout = activityDrawingBinding.f8758j2;
                FtuController ftuController = new FtuController(drawingActivity, activityDrawingBinding);
                Object systemService = drawingActivity.getSystemService("layout_inflater");
                AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                FtuParams ftuParams = ftuController.f9727c;
                final int i12 = 0;
                View viewInflate = ((LayoutInflater) systemService).inflate(ftuParams.mo5085a(), (ViewGroup) constraintLayout, false);
                AbstractC6405j.m14277e(viewInflate, "inflate(...)");
                ftuController.f9729e = viewInflate;
                View viewFindViewById = viewInflate.findViewById(R.id.ftu_lottie);
                AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
                ftuController.f9730f = (LottieAnimationView) viewFindViewById;
                View view = ftuController.f9729e;
                if (view == null) {
                    AbstractC6405j.m14283k("ftuView");
                    throw null;
                }
                View viewFindViewById2 = view.findViewById(R.id.ftu_lottie_for_button);
                AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
                ftuController.f9731g = (LottieAnimationView) viewFindViewById2;
                View view2 = ftuController.f9729e;
                if (view2 == null) {
                    AbstractC6405j.m14283k("ftuView");
                    throw null;
                }
                View viewFindViewById3 = view2.findViewById(R.id.ftu_text_step0);
                AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
                ArrayList arrayList = ftuController.f9732h;
                arrayList.add(viewFindViewById3);
                View view3 = ftuController.f9729e;
                if (view3 == null) {
                    AbstractC6405j.m14283k("ftuView");
                    throw null;
                }
                View viewFindViewById4 = view3.findViewById(R.id.ftu_text_step1);
                AbstractC6405j.m14277e(viewFindViewById4, "findViewById(...)");
                arrayList.add(viewFindViewById4);
                View view4 = ftuController.f9729e;
                if (view4 == null) {
                    AbstractC6405j.m14283k("ftuView");
                    throw null;
                }
                View viewFindViewById5 = view4.findViewById(R.id.ftu_text_step2);
                AbstractC6405j.m14277e(viewFindViewById5, "findViewById(...)");
                arrayList.add(viewFindViewById5);
                View view5 = ftuController.f9729e;
                if (view5 == null) {
                    AbstractC6405j.m14283k("ftuView");
                    throw null;
                }
                View viewFindViewById6 = view5.findViewById(R.id.ftu_start_button);
                AbstractC6405j.m14277e(viewFindViewById6, "findViewById(...)");
                ftuController.f9733i = (FrameLayout) viewFindViewById6;
                View view6 = ftuController.f9729e;
                if (view6 == null) {
                    AbstractC6405j.m14283k("ftuView");
                    throw null;
                }
                constraintLayout.addView(view6);
                LottieAnimationView lottieAnimationView = ftuController.f9730f;
                if (lottieAnimationView == null) {
                    AbstractC6405j.m14283k("ftuLottie");
                    throw null;
                }
                lottieAnimationView.setAnimation(R.raw.spen_ftu_ai_drawing);
                LottieAnimationView lottieAnimationView2 = ftuController.f9731g;
                if (lottieAnimationView2 == null) {
                    AbstractC6405j.m14283k("ftuLottieForBtn");
                    throw null;
                }
                lottieAnimationView2.setAnimation(R.raw.spen_ftu_ai_drawing_btn);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ViewGroup.LayoutParams layoutParams = ((TextView) it.next()).getLayoutParams();
                    AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = ftuParams.mo5087c();
                }
                FrameLayout frameLayout = ftuController.f9733i;
                if (frameLayout == null) {
                    AbstractC6405j.m14283k("ftuStartButton");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = ftuParams.mo5086b();
                FrameLayout frameLayout2 = ftuController.f9733i;
                if (frameLayout2 == null) {
                    AbstractC6405j.m14283k("ftuStartButton");
                    throw null;
                }
                frameLayout2.setOnClickListener(new ViewOnClickListenerC0248f(10, ftuController));
                LottieAnimationView lottieAnimationView3 = ftuController.f9730f;
                if (lottieAnimationView3 == null) {
                    AbstractC6405j.m14283k("ftuLottie");
                    throw null;
                }
                LottieAnimationView lottieAnimationView4 = ftuController.f9731g;
                if (lottieAnimationView4 == null) {
                    AbstractC6405j.m14283k("ftuLottieForBtn");
                    throw null;
                }
                FrameLayout frameLayout3 = ftuController.f9733i;
                if (frameLayout3 == null) {
                    AbstractC6405j.m14283k("ftuStartButton");
                    throw null;
                }
                final FtuAnimator ftuAnimator = new FtuAnimator(ftuController.f9725a, lottieAnimationView3, lottieAnimationView4, arrayList, frameLayout3);
                ftuController.f9728d = ftuAnimator;
                AnimatorSet animatorSetM5058f = ftuAnimator.m5058f(0);
                ObjectAnimator objectAnimatorM5059g = ftuAnimator.m5059g(0);
                AnimatorSet animatorSetM5058f2 = ftuAnimator.m5058f(1);
                ObjectAnimator objectAnimatorM5059g2 = ftuAnimator.m5059g(1);
                AnimatorSet animatorSetM5058f3 = ftuAnimator.m5058f(2);
                Function0 function0 = new Function0() { // from class: ef.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i13 = i12;
                        FtuAnimator ftuAnimator2 = ftuAnimator;
                        switch (i13) {
                            case 0:
                                ftuAnimator2.f9583e.m3558d();
                                break;
                            default:
                                ftuAnimator2.f9584f.m3558d();
                                break;
                        }
                        return Unit.f28134a;
                    }
                };
                LottieAnimationView lottieAnimationView5 = ftuAnimator.f9583e;
                LinearInterpolator linearInterpolator = ftuAnimator.f9599u;
                ObjectAnimator objectAnimatorM5050a = AiDrawingAnimator.m5050a(lottieAnimationView5, 0.0f, 1.0f, 0, linearInterpolator, ftuAnimator.f9593o, function0);
                ObjectAnimator objectAnimatorM5050a2 = AiDrawingAnimator.m5050a(ftuAnimator.f9584f, 0.0f, 1.0f, 0, linearInterpolator, ftuAnimator.f9593o, new Function0() { // from class: ef.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i13 = i11;
                        FtuAnimator ftuAnimator2 = ftuAnimator;
                        switch (i13) {
                            case 0:
                                ftuAnimator2.f9583e.m3558d();
                                break;
                            default:
                                ftuAnimator2.f9584f.m3558d();
                                break;
                        }
                        return Unit.f28134a;
                    }
                });
                Property SCALE_X = View.SCALE_X;
                AbstractC6405j.m14277e(SCALE_X, "SCALE_X");
                long j11 = ftuAnimator.f9595q;
                FrameLayout frameLayout4 = ftuAnimator.f9586h;
                PathInterpolator pathInterpolator = ftuAnimator.f9600v;
                ObjectAnimator objectAnimatorM5054e = AiDrawingAnimator.m5054e(frameLayout4, SCALE_X, 0.9f, 1.0f, pathInterpolator, j11);
                Property SCALE_Y = View.SCALE_Y;
                AbstractC6405j.m14277e(SCALE_Y, "SCALE_Y");
                ObjectAnimator objectAnimatorM5054e2 = AiDrawingAnimator.m5054e(ftuAnimator.f9586h, SCALE_Y, 0.9f, 1.0f, pathInterpolator, ftuAnimator.f9595q);
                ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(ftuAnimator, ftuAnimator.f9586h, 0.0f, 1.0f, 0, linearInterpolator, ftuAnimator.f9596r);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorM5054e, objectAnimatorM5054e2, objectAnimatorM5051b);
                animatorSet.setStartDelay(ftuAnimator.f9594p);
                animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.FtuAnimator$getStartButtonAppearAnim$lambda$0$$inlined$doOnStart$1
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
                        FtuAnimator ftuAnimator2 = ftuAnimator;
                        ftuAnimator2.f9586h.setAlpha(0.0f);
                        ftuAnimator2.f9586h.setVisibility(0);
                    }
                });
                animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.FtuAnimator$getStartButtonAppearAnim$lambda$0$$inlined$doOnEnd$1
                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        ftuAnimator.f9586h.setAlpha(1.0f);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }
                });
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.setStartDelay(ftuAnimator.f9592n);
                animatorSet2.playTogether(objectAnimatorM5050a, objectAnimatorM5050a2, objectAnimatorM5059g, animatorSetM5058f2, objectAnimatorM5059g2, animatorSetM5058f3, animatorSet);
                animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.FtuAnimator$playFtuStartAnimation$lambda$2$$inlined$doOnStart$1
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
                        FtuAnimator ftuAnimator2 = ftuAnimator;
                        ftuAnimator2.f9583e.setVisibility(0);
                        ftuAnimator2.f9584f.setVisibility(0);
                    }
                });
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playSequentially(animatorSetM5058f, animatorSet2);
                animatorSet3.start();
                return;
            }
        }
        FlowFactory.f8474a.getClass();
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateGuideTextVisibility.f8541a, "");
    }
}
