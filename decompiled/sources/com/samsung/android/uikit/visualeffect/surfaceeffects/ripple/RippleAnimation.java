package com.samsung.android.uikit.visualeffect.surfaceeffects.ripple;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p052cj.C1704a;
import p301m3.AbstractC7140c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0003J\u001a\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\u0006\u0010\u0013\u001a\u00020\u0014J\u0014\u0010\u0015\u001a\u00020\u000e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0006\u0010\u001b\u001a\u00020\u000eJ\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001aH\u0007R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleAnimation;", "", "config", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleAnimationConfig;", "(Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleAnimationConfig;)V", "animator", "Landroid/animation/ValueAnimator;", "rippleShader", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleShader;", "getRippleShader$annotations", "()V", "getRippleShader", "()Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleShader;", "applyConfigToShader", "", "assignFadeParams", "destFadeParams", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleShader$FadeParams;", "srcFadeParams", "isPlaying", "", "play", "onAnimationEnd", "Ljava/lang/Runnable;", "updateColor", WiggleAnimationConfig.KEY_COLORINT, "", "updateConfigs", "updateSparkleColor", "sparkleColor", "Companion", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class RippleAnimation {
    private static final float MS_TO_SEC = 0.001f;
    private ValueAnimator animator;
    private final RippleAnimationConfig config;
    private final RippleShader rippleShader;

    public RippleAnimation(RippleAnimationConfig config) {
        AbstractC6405j.m14278f(config, "config");
        this.config = config;
        this.rippleShader = new RippleShader();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        AbstractC6405j.m14277e(valueAnimatorOfFloat, "ofFloat(0f, 1f)");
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

    public static /* synthetic */ void play$default(RippleAnimation rippleAnimation, Runnable runnable, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            runnable = null;
        }
        rippleAnimation.play(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void play$lambda$2(RippleAnimation this$0, float f11, float f12, ValueAnimator updateListener) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(updateListener, "updateListener");
        float currentPlayTime = updateListener.getCurrentPlayTime() * 0.001f;
        this$0.rippleShader.setMove((this$0.config.getMoveSpeedX() * currentPlayTime) + f11, (this$0.config.getMoveSpeedY() * currentPlayTime) + f12);
        long currentPlayTime2 = updateListener.getCurrentPlayTime();
        Object animatedValue = updateListener.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        this$0.rippleShader.setRawProgress(fFloatValue);
        this$0.rippleShader.setDistortionStrength(this$0.config.getShouldDistort() ? 1 - fFloatValue : 0.0f);
        this$0.rippleShader.setTime(currentPlayTime2);
    }

    public final RippleShader getRippleShader() {
        return this.rippleShader;
    }

    public final boolean isPlaying() {
        return this.animator.isRunning();
    }

    public final void play() {
        play$default(this, null, 1, null);
    }

    public final void updateColor(int color) {
        this.config.setColor(color);
        applyConfigToShader();
    }

    public final void updateConfigs() {
        applyConfigToShader();
    }

    public final void updateSparkleColor(int sparkleColor) {
        RippleAnimationConfig rippleAnimationConfig = this.config;
        rippleAnimationConfig.setSparkleColor(rippleAnimationConfig.getColor());
        applyConfigToShader();
    }

    public final void play(final Runnable onAnimationEnd) {
        if (isPlaying()) {
            return;
        }
        int i11 = 2;
        if (this.config.isReverse()) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            AbstractC6405j.m14277e(valueAnimatorOfFloat, "ofFloat(1f, 0f)");
            this.animator = valueAnimatorOfFloat;
        }
        this.animator.setInterpolator(this.config.getInterpolator());
        this.animator.setDuration(this.config.getDuration());
        this.animator.addUpdateListener(new C1704a(this, this.config.getCenterX(), this.config.getCenterY(), i11));
        this.animator.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.RippleAnimation.play.2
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
