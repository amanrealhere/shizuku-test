package com.samsung.android.uikit.visualeffect.surfaceeffects.turbulencenoise;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.sesl.visualeffect.surfaceeffects.turbulencenoise.C3135c;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p301m3.AbstractC7140c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 02\u00020\u0001:\u00010B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010H\u0007J\r\u0010\u001d\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001eJ\u0014\u0010\u001f\u001a\u00020\u001b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0007J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$H\u0015J\u0014\u0010%\u001a\u00020\u001b2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010!H\u0007J(\u0010'\u001a\u00020\u001b2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020)2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010!H\u0007J\u0014\u0010+\u001a\u00020\u001b2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010!H\u0007J\u0015\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R&\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR&\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u00020\u00178\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u00198\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u00061"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "currentAnimator", "Landroid/animation/ValueAnimator;", "getCurrentAnimator$annotations", "()V", "getCurrentAnimator", "()Landroid/animation/ValueAnimator;", "setCurrentAnimator", "(Landroid/animation/ValueAnimator;)V", "noiseConfig", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseAnimationConfig;", "getNoiseConfig$annotations", "getNoiseConfig", "()Lcom/samsung/android/uikit/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseAnimationConfig;", "setNoiseConfig", "(Lcom/samsung/android/uikit/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseAnimationConfig;)V", "paint", "Landroid/graphics/Paint;", "turbulenceNoiseShader", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseShader;", "applyConfig", "", "config", "clearConfig", "clearConfig$VisualEffect_0_0_10_release", "finish", "nextAnimation", "Ljava/lang/Runnable;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "play", "onAnimationEnd", "playEaseIn", "offsetX", "", "offsetY", "playEaseOut", "updateColor", WiggleAnimationConfig.KEY_COLORINT, "", "updateColor$VisualEffect_0_0_10_release", "Companion", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class TurbulenceNoiseView extends View {
    private static final float MS_TO_SEC = 0.001f;
    private ValueAnimator currentAnimator;
    private TurbulenceNoiseAnimationConfig noiseConfig;
    private final Paint paint;
    private final TurbulenceNoiseShader turbulenceNoiseShader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TurbulenceNoiseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        TurbulenceNoiseShader turbulenceNoiseShader = new TurbulenceNoiseShader(false, 1, null);
        this.turbulenceNoiseShader = turbulenceNoiseShader;
        Paint paint = new Paint();
        paint.setShader(turbulenceNoiseShader);
        this.paint = paint;
    }

    public static /* synthetic */ void finish$default(TurbulenceNoiseView turbulenceNoiseView, Runnable runnable, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            runnable = null;
        }
        turbulenceNoiseView.finish(runnable);
    }

    public static /* synthetic */ void getCurrentAnimator$annotations() {
    }

    public static /* synthetic */ void getNoiseConfig$annotations() {
    }

    public static /* synthetic */ void play$default(TurbulenceNoiseView turbulenceNoiseView, Runnable runnable, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            runnable = null;
        }
        turbulenceNoiseView.play(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void play$lambda$2(TurbulenceNoiseView this$0, float f11, TurbulenceNoiseAnimationConfig config, float f12, float f13, ValueAnimator updateListener) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(config, "$config");
        AbstractC6405j.m14278f(updateListener, "updateListener");
        float currentPlayTime = updateListener.getCurrentPlayTime() * 0.001f;
        this$0.turbulenceNoiseShader.setNoiseMove((config.getNoiseMoveSpeedX() * currentPlayTime) + f11, (config.getNoiseMoveSpeedY() * currentPlayTime) + f12, (config.getNoiseMoveSpeedZ() * currentPlayTime) + f13);
        this$0.turbulenceNoiseShader.setOpacity(config.getLuminosityMultiplier());
        this$0.invalidate();
    }

    public static /* synthetic */ void playEaseIn$default(TurbulenceNoiseView turbulenceNoiseView, float f11, float f12, Runnable runnable, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f12 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            runnable = null;
        }
        turbulenceNoiseView.playEaseIn(f11, f12, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playEaseIn$lambda$3(TurbulenceNoiseView this$0, float f11, float f12, TurbulenceNoiseAnimationConfig config, float f13, float f14, float f15, ValueAnimator updateListener) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(config, "$config");
        AbstractC6405j.m14278f(updateListener, "updateListener");
        float currentPlayTime = updateListener.getCurrentPlayTime() * 0.001f;
        Object animatedValue = updateListener.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        this$0.turbulenceNoiseShader.setNoiseMove((config.getNoiseMoveSpeedX() * currentPlayTime) + f11 + f12, (config.getNoiseMoveSpeedY() * currentPlayTime) + f13 + f14, (config.getNoiseMoveSpeedZ() * currentPlayTime) + f15);
        this$0.turbulenceNoiseShader.setOpacity(config.getLuminosityMultiplier() * fFloatValue);
        this$0.invalidate();
    }

    public static /* synthetic */ void playEaseOut$default(TurbulenceNoiseView turbulenceNoiseView, Runnable runnable, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            runnable = null;
        }
        turbulenceNoiseView.playEaseOut(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playEaseOut$lambda$4(TurbulenceNoiseView this$0, float f11, TurbulenceNoiseAnimationConfig config, float f12, float f13, ValueAnimator updateListener) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(config, "$config");
        AbstractC6405j.m14278f(updateListener, "updateListener");
        float currentPlayTime = updateListener.getCurrentPlayTime() * 0.001f;
        Object animatedValue = updateListener.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        this$0.turbulenceNoiseShader.setNoiseMove((config.getNoiseMoveSpeedX() * currentPlayTime) + f11, (config.getNoiseMoveSpeedY() * currentPlayTime) + f12, (config.getNoiseMoveSpeedZ() * currentPlayTime) + f13);
        this$0.turbulenceNoiseShader.setOpacity(config.getLuminosityMultiplier() * (1.0f - fFloatValue));
        this$0.invalidate();
    }

    public final void applyConfig(TurbulenceNoiseAnimationConfig config) {
        AbstractC6405j.m14278f(config, "config");
        this.noiseConfig = config;
        TurbulenceNoiseShader turbulenceNoiseShader = this.turbulenceNoiseShader;
        turbulenceNoiseShader.setGridCount(config.getGridCount());
        turbulenceNoiseShader.setColor(config.getColor());
        turbulenceNoiseShader.setBackgroundColor(config.getBackgroundColor());
        turbulenceNoiseShader.setSize(config.getWidth(), config.getHeight());
        turbulenceNoiseShader.setPixelDensity(config.getPixelDensity());
        turbulenceNoiseShader.setInverseNoiseLuminosity(false);
        turbulenceNoiseShader.setLumaMatteFactors(config.getLumaMatteBlendFactor(), config.getLumaMatteOverallBrightness());
        this.paint.setBlendMode(config.getBlendMode());
    }

    public final void clearConfig$VisualEffect_0_0_10_release() {
        this.noiseConfig = null;
    }

    public final void finish(Runnable nextAnimation) {
        ValueAnimator valueAnimator = this.currentAnimator;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        this.currentAnimator = null;
        if (nextAnimation != null) {
            nextAnimation.run();
        }
    }

    public final ValueAnimator getCurrentAnimator() {
        return this.currentAnimator;
    }

    public final TurbulenceNoiseAnimationConfig getNoiseConfig() {
        return this.noiseConfig;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        if (canvas.isHardwareAccelerated()) {
            canvas.drawPaint(this.paint);
        }
    }

    public final void play(final Runnable onAnimationEnd) {
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = this.noiseConfig;
        if (turbulenceNoiseAnimationConfig == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration((long) turbulenceNoiseAnimationConfig.getMaxDuration());
        valueAnimatorOfFloat.addUpdateListener(new C3191b(this, this.turbulenceNoiseShader.getNoiseOffsetX(), turbulenceNoiseAnimationConfig, this.turbulenceNoiseShader.getNoiseOffsetY(), this.turbulenceNoiseShader.getNoiseOffsetZ(), 0));
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.uikit.visualeffect.surfaceeffects.turbulencenoise.TurbulenceNoiseView.play.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                TurbulenceNoiseView.this.setCurrentAnimator(null);
                Runnable runnable = onAnimationEnd;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public final void playEaseIn(float offsetX, float offsetY, final Runnable onAnimationEnd) {
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = this.noiseConfig;
        if (turbulenceNoiseAnimationConfig == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration((long) turbulenceNoiseAnimationConfig.getEaseInDuration());
        valueAnimatorOfFloat.addUpdateListener(new C3135c(this, offsetX, this.turbulenceNoiseShader.getNoiseOffsetX(), turbulenceNoiseAnimationConfig, offsetY, this.turbulenceNoiseShader.getNoiseOffsetY(), this.turbulenceNoiseShader.getNoiseOffsetZ(), 1));
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.uikit.visualeffect.surfaceeffects.turbulencenoise.TurbulenceNoiseView.playEaseIn.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                TurbulenceNoiseView.this.setCurrentAnimator(null);
                Runnable runnable = onAnimationEnd;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public final void playEaseOut(final Runnable onAnimationEnd) {
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = this.noiseConfig;
        if (turbulenceNoiseAnimationConfig == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration((long) turbulenceNoiseAnimationConfig.getEaseOutDuration());
        valueAnimatorOfFloat.addUpdateListener(new C3191b(this, this.turbulenceNoiseShader.getNoiseOffsetX(), turbulenceNoiseAnimationConfig, this.turbulenceNoiseShader.getNoiseOffsetY(), this.turbulenceNoiseShader.getNoiseOffsetZ(), 1));
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.uikit.visualeffect.surfaceeffects.turbulencenoise.TurbulenceNoiseView.playEaseOut.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                TurbulenceNoiseView.this.setCurrentAnimator(null);
                Runnable runnable = onAnimationEnd;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public final void setCurrentAnimator(ValueAnimator valueAnimator) {
        this.currentAnimator = valueAnimator;
    }

    public final void setNoiseConfig(TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig) {
        this.noiseConfig = turbulenceNoiseAnimationConfig;
    }

    public final void updateColor$VisualEffect_0_0_10_release(int color) {
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = this.noiseConfig;
        if (turbulenceNoiseAnimationConfig != null) {
            this.turbulenceNoiseShader.setColor(AbstractC7140c.m15475i(color, turbulenceNoiseAnimationConfig.getOpacity()));
        }
    }
}
