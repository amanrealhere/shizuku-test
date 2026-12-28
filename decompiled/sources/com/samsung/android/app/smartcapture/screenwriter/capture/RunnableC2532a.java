package com.samsung.android.app.smartcapture.screenwriter.capture;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.PathInterpolator;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.AnimationUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenwriter.capture.GlobalScreenshot;
import com.samsung.android.app.smartcapture.screenwriter.widget.CaptureEffectView;
import com.samsung.android.sesl.visualeffect.utils.DeviceSettingsUtil;
import java.util.Objects;
import p033bk.RunnableC1138b;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenwriter.capture.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2532a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15440a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GlobalScreenshot f15441b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15442c;

    public /* synthetic */ RunnableC2532a(GlobalScreenshot globalScreenshot, View view, float f11, float f12) {
        this.f15441b = globalScreenshot;
        this.f15442c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f15440a;
        final GlobalScreenshot globalScreenshot = this.f15441b;
        Object obj = this.f15442c;
        switch (i11) {
            case 0:
                View view = (View) obj;
                if (!globalScreenshot.f15418y) {
                    final CaptureEffectView captureEffectView = (CaptureEffectView) view.findViewById(R.id.global_screenshot_capture_effect);
                    final View viewFindViewById = view.findViewById(R.id.global_screenshot_white_effect);
                    Context context = globalScreenshot.f15394a;
                    Resources resources = context.getResources();
                    int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.gradient_screenshot_effect_width);
                    if (DeviceUtils.m6323k0(context)) {
                        dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.global_screenshot_effect_round_one_handed_mode);
                    }
                    captureEffectView.setVisibility(4);
                    final int i12 = 0;
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, dimensionPixelSize);
                    valueAnimatorOfInt.setInterpolator(GlobalScreenshot.f15392A);
                    valueAnimatorOfInt.setDuration(150L);
                    valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bk.c
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int i13 = i12;
                            CaptureEffectView captureEffectView2 = captureEffectView;
                            switch (i13) {
                                case 0:
                                    PathInterpolator pathInterpolator = GlobalScreenshot.f15393z;
                                    captureEffectView2.setEffectParams(((Integer) valueAnimator.getAnimatedValue()).intValue());
                                    captureEffectView2.invalidate();
                                    break;
                                default:
                                    PathInterpolator pathInterpolator2 = GlobalScreenshot.f15393z;
                                    captureEffectView2.setEffectParams(((Integer) valueAnimator.getAnimatedValue()).intValue());
                                    captureEffectView2.invalidate();
                                    break;
                            }
                        }
                    });
                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(dimensionPixelSize, 0);
                    valueAnimatorOfInt2.setInterpolator(GlobalScreenshot.f15393z);
                    valueAnimatorOfInt2.setDuration(167L);
                    valueAnimatorOfInt2.setStartDelay(216L);
                    final int i13 = 1;
                    valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bk.c
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int i14 = i13;
                            CaptureEffectView captureEffectView2 = captureEffectView;
                            switch (i14) {
                                case 0:
                                    PathInterpolator pathInterpolator = GlobalScreenshot.f15393z;
                                    captureEffectView2.setEffectParams(((Integer) valueAnimator.getAnimatedValue()).intValue());
                                    captureEffectView2.invalidate();
                                    break;
                                default:
                                    PathInterpolator pathInterpolator2 = GlobalScreenshot.f15393z;
                                    captureEffectView2.setEffectParams(((Integer) valueAnimator.getAnimatedValue()).intValue());
                                    captureEffectView2.invalidate();
                                    break;
                            }
                        }
                    });
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2);
                    animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.capture.GlobalScreenshot.3

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ CaptureEffectView f15422a;

                        public C25303() {
                            captureEffectView = captureEffectView;
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            captureEffectView.setVisibility(8);
                            GlobalScreenshot globalScreenshot2 = GlobalScreenshot.this;
                            globalScreenshot2.f15404k = true;
                            globalScreenshot2.m7511b();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            captureEffectView.setVisibility(0);
                            GlobalScreenshot.this.f15397d.m6691c();
                        }
                    });
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.6f);
                    final AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.6f, 0.0f);
                    alphaAnimation.setDuration(150L);
                    alphaAnimation2.setDuration(167L);
                    alphaAnimation2.setStartOffset(66L);
                    alphaAnimation2.setFillAfter(true);
                    alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.capture.GlobalScreenshot.4

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ View f15424a;

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ AlphaAnimation f15425b;

                        public AnimationAnimationListenerC25314() {
                            view = viewFindViewById;
                            alphaAnimation = alphaAnimation2;
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            view.startAnimation(alphaAnimation);
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                        }
                    });
                    AnimationUtils.f12963a.getClass();
                    if (Settings.Global.getInt(context.getContentResolver(), DeviceSettingsUtil.REDUCE_ANIMATION, 0) != 1) {
                        viewFindViewById.setVisibility(0);
                    }
                    animatorSet.start();
                    viewFindViewById.startAnimation(alphaAnimation);
                    break;
                }
                break;
            default:
                ScreenWriterService.ServiceHandler serviceHandler = (ScreenWriterService.ServiceHandler) obj;
                int i14 = ScreenWriterService.ServiceHandler.f15438b;
                Log.m6501a("ScreenWriterService", "takeScreenshot::stopSelf()");
                Objects.requireNonNull(globalScreenshot);
                serviceHandler.postDelayed(new RunnableC1138b(globalScreenshot, 2), 500L);
                final ScreenWriterService screenWriterService = serviceHandler.f15439a;
                serviceHandler.postDelayed(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenwriter.capture.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i15 = ScreenWriterService.ServiceHandler.f15438b;
                        ScreenWriterService.m7515a(screenWriterService);
                    }
                }, 500L);
                break;
        }
    }

    public /* synthetic */ RunnableC2532a(ScreenWriterService.ServiceHandler serviceHandler, GlobalScreenshot globalScreenshot) {
        this.f15442c = serviceHandler;
        this.f15441b = globalScreenshot;
    }
}
