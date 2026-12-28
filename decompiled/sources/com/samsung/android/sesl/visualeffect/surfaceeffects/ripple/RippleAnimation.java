package com.samsung.android.sesl.visualeffect.surfaceeffects.ripple;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import androidx.room.C0624a0;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.sesl.visualeffect.utils.EffectFrameRateHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p052cj.C1704a;
import p301m3.AbstractC7140c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J\b\u0010\u0016\u001a\u00020\u0013H\u0007J \u0010\u0017\u001a\u00020\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0007J\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u00020\u0013H\u0003J\u001a\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002J\b\u0010\"\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleAnimation;", "", "config", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleAnimationConfig;", "<init>", "(Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleAnimationConfig;)V", "frameCount", "", "startFrameTime", "", "rippleShader", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleShader;", "getRippleShader$annotations", "()V", "getRippleShader", "()Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleShader;", "animator", "Landroid/animation/ValueAnimator;", "updateConfigs", "", "updateColor", WiggleAnimationConfig.KEY_COLORINT, "updateSparkleColor", "play", "onAnimationEnd", "Ljava/lang/Runnable;", "onAnimationCancel", "isPlaying", "", "applyConfigToShader", "assignFadeParams", "destFadeParams", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleShader$FadeParams;", "srcFadeParams", "logFrameRate", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class RippleAnimation {
    private static final boolean FRAMERATE_DEBUG = false;
    private static final float MS_TO_SEC = 0.001f;
    private static final String TAG = "RippleAnimation";
    private ValueAnimator animator;
    private final RippleAnimationConfig config;
    private int frameCount;
    private final RippleShader rippleShader;
    private long startFrameTime;

    public RippleAnimation(RippleAnimationConfig config) {
        AbstractC6405j.m14278f(config, "config");
        this.config = config;
        this.rippleShader = new RippleShader();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        AbstractC6405j.m14277e(valueAnimatorOfFloat, "ofFloat(...)");
        this.animator = valueAnimatorOfFloat;
        applyConfigToShader();
    }

    private final void applyConfigToShader() {
        RippleShader rippleShader = this.rippleShader;
        rippleShader.setCenter(this.config.getCenterX(), this.config.getCenterY());
        rippleShader.getRippleSize().setMaxSize(this.config.getScale() * this.config.getMaxWidth(), this.config.getScale() * this.config.getMaxHeight());
        rippleShader.setPixelDensity(this.config.getPixelDensity());
        rippleShader.setColor(AbstractC7140c.m15475i(this.config.getColor(), this.config.getOpacity()));
        rippleShader.setSparkleColor(this.config.getSparkleColor());
        rippleShader.setSparkleStrength(this.config.getSparkleStrength());
        assignFadeParams(rippleShader.getBaseRingFadeParams(), this.config.getBaseRingFadeParams());
        assignFadeParams(rippleShader.getSparkleRingFadeParams(), this.config.getSparkleRingFadeParams());
        assignFadeParams(rippleShader.getCenterFillFadeParams(), this.config.getCenterFillFadeParams());
    }

    private final void assignFadeParams(RippleShader.FadeParams destFadeParams, RippleShader.FadeParams srcFadeParams) {
        if (srcFadeParams != null) {
            destFadeParams.setFadeInStart(srcFadeParams.getFadeInStart());
            destFadeParams.setFadeInEnd(srcFadeParams.getFadeInEnd());
            destFadeParams.setFadeOutStart(srcFadeParams.getFadeOutStart());
            destFadeParams.setFadeOutEnd(srcFadeParams.getFadeOutEnd());
        }
    }

    public static /* synthetic */ void getRippleShader$annotations() {
    }

    private final void logFrameRate() {
    }

    public static /* synthetic */ void play$default(RippleAnimation rippleAnimation, Runnable runnable, Runnable runnable2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            runnable = null;
        }
        if ((i11 & 2) != 0) {
            runnable2 = runnable;
        }
        rippleAnimation.play(runnable, runnable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void play$lambda$2(RippleAnimation rippleAnimation, float f11, float f12, ValueAnimator anim) {
        AbstractC6405j.m14278f(anim, "anim");
        float currentPlayTime = anim.getCurrentPlayTime() * 0.001f;
        rippleAnimation.rippleShader.setMove((rippleAnimation.config.getMoveSpeedX() * currentPlayTime) + f11, (rippleAnimation.config.getMoveSpeedY() * currentPlayTime) + f12);
        long currentPlayTime2 = anim.getCurrentPlayTime();
        Object animatedValue = anim.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        rippleAnimation.rippleShader.setRawProgress(fFloatValue);
        rippleAnimation.rippleShader.setDistortionStrength(rippleAnimation.config.getShouldDistort() ? 1 - fFloatValue : 0.0f);
        rippleAnimation.rippleShader.setTime(currentPlayTime2);
        if (rippleAnimation.config.getHintSparkleOnly() && rippleAnimation.rippleShader.getSparkleDisappearedState()) {
            rippleAnimation.animator.cancel();
        }
        rippleAnimation.logFrameRate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit play$lambda$3(ValueAnimator.AnimatorUpdateListener animatorUpdateListener, ValueAnimator animator) {
        AbstractC6405j.m14278f(animator, "animator");
        animatorUpdateListener.onAnimationUpdate(animator);
        return Unit.f28134a;
    }

    public final RippleShader getRippleShader() {
        return this.rippleShader;
    }

    public final boolean isPlaying() {
        return this.animator.isRunning();
    }

    public final void play() {
        play$default(this, null, null, 3, null);
    }

    public final void updateColor(int color) {
        this.config.setColor(color);
        applyConfigToShader();
    }

    public final void updateConfigs() {
        applyConfigToShader();
    }

    public final void updateSparkleColor() {
        RippleAnimationConfig rippleAnimationConfig = this.config;
        rippleAnimationConfig.setSparkleColor(rippleAnimationConfig.getColor());
        applyConfigToShader();
    }

    public final void play(Runnable runnable) {
        play$default(this, runnable, null, 2, null);
    }

    public final void play(final Runnable onAnimationEnd, final Runnable onAnimationCancel) {
        if (isPlaying()) {
            return;
        }
        if (this.config.isReverse()) {
            this.animator = ValueAnimator.ofFloat(1.0f, 0.0f);
        }
        this.animator.setInterpolator(this.config.getInterpolator());
        this.animator.setDuration(this.config.getDuration());
        ValueAnimator.AnimatorUpdateListener c1704a = new C1704a(this, this.config.getCenterX(), this.config.getCenterY(), 1);
        if (this.config.getRequestedFrameRate() != null && !EffectFrameRateHelper.INSTANCE.isViewFrameRateUpdateAvailable()) {
            c1704a = new EffectFrameRateHelper.FrameRateAnimatorUpdateListener(this.config.getRequestedFrameRate().floatValue(), new C0624a0(13, c1704a));
        }
        this.animator.addUpdateListener(c1704a);
        this.animator.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.sesl.visualeffect.surfaceeffects.ripple.RippleAnimation.play.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                super.onAnimationCancel(animation);
                Runnable runnable = onAnimationCancel;
                if (runnable != null) {
                    runnable.run();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                Runnable runnable = onAnimationEnd;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
        this.animator.start();
    }
}
