package com.samsung.android.sesl.visualeffect.surfaceeffects.turbulencenoise;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p301m3.AbstractC7140c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\u0018\u0000 12\u00020\u0001:\u00011B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0015J\u0015\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"J\u0014\u0010#\u001a\u00020\u001c2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%H\u0007J(\u0010&\u001a\u00020\u001c2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020(2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%H\u0007J\u0014\u0010*\u001a\u00020\u001c2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%H\u0007J\u0014\u0010+\u001a\u00020\u001c2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010%H\u0007J\u0010\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\rH\u0007J\r\u0010/\u001a\u00020\u001cH\u0000¢\u0006\u0002\b0R\u0010\u0010\b\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R&\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R&\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u00062"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "turbulenceNoiseShader", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseShader;", "paint", "Landroid/graphics/Paint;", "noiseConfig", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseAnimationConfig;", "getNoiseConfig$annotations", "()V", "getNoiseConfig", "()Lcom/samsung/android/sesl/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseAnimationConfig;", "setNoiseConfig", "(Lcom/samsung/android/sesl/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseAnimationConfig;)V", "currentAnimator", "Landroid/animation/ValueAnimator;", "getCurrentAnimator$annotations", "getCurrentAnimator", "()Landroid/animation/ValueAnimator;", "setCurrentAnimator", "(Landroid/animation/ValueAnimator;)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "updateColor", WiggleAnimationConfig.KEY_COLORINT, "", "updateColor$sesl_visualeffect_INTERNAL_2_1_10_release", "play", "onAnimationEnd", "Ljava/lang/Runnable;", "playEaseIn", "offsetX", "", "offsetY", "playEaseOut", "finish", "nextAnimation", "applyConfig", "config", "clearConfig", "clearConfig$sesl_visualeffect_INTERNAL_2_1_10_release", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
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
    public static final void play$lambda$2(TurbulenceNoiseView turbulenceNoiseView, float f11, TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig, float f12, float f13, ValueAnimator updateListener) {
        AbstractC6405j.m14278f(updateListener, "updateListener");
        float currentPlayTime = updateListener.getCurrentPlayTime() * 0.001f;
        turbulenceNoiseView.turbulenceNoiseShader.setNoiseMove((turbulenceNoiseAnimationConfig.getNoiseMoveSpeedX() * currentPlayTime) + f11, (turbulenceNoiseAnimationConfig.getNoiseMoveSpeedY() * currentPlayTime) + f12, (turbulenceNoiseAnimationConfig.getNoiseMoveSpeedZ() * currentPlayTime) + f13);
        turbulenceNoiseView.turbulenceNoiseShader.setOpacity(turbulenceNoiseAnimationConfig.getLuminosityMultiplier());
        turbulenceNoiseView.invalidate();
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
    public static final void playEaseIn$lambda$3(TurbulenceNoiseView turbulenceNoiseView, float f11, float f12, TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig, float f13, float f14, float f15, ValueAnimator updateListener) {
        AbstractC6405j.m14278f(updateListener, "updateListener");
        float currentPlayTime = updateListener.getCurrentPlayTime() * 0.001f;
        Object animatedValue = updateListener.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        turbulenceNoiseView.turbulenceNoiseShader.setNoiseMove((turbulenceNoiseAnimationConfig.getNoiseMoveSpeedX() * currentPlayTime) + f11 + f12, (turbulenceNoiseAnimationConfig.getNoiseMoveSpeedY() * currentPlayTime) + f13 + f14, (turbulenceNoiseAnimationConfig.getNoiseMoveSpeedZ() * currentPlayTime) + f15);
        turbulenceNoiseView.turbulenceNoiseShader.setOpacity(turbulenceNoiseAnimationConfig.getLuminosityMultiplier() * fFloatValue);
        turbulenceNoiseView.invalidate();
    }

    public static /* synthetic */ void playEaseOut$default(TurbulenceNoiseView turbulenceNoiseView, Runnable runnable, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            runnable = null;
        }
        turbulenceNoiseView.playEaseOut(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playEaseOut$lambda$4(TurbulenceNoiseView turbulenceNoiseView, float f11, TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig, float f12, float f13, ValueAnimator updateListener) {
        AbstractC6405j.m14278f(updateListener, "updateListener");
        float currentPlayTime = updateListener.getCurrentPlayTime() * 0.001f;
        Object animatedValue = updateListener.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        turbulenceNoiseView.turbulenceNoiseShader.setNoiseMove((turbulenceNoiseAnimationConfig.getNoiseMoveSpeedX() * currentPlayTime) + f11, (turbulenceNoiseAnimationConfig.getNoiseMoveSpeedY() * currentPlayTime) + f12, (turbulenceNoiseAnimationConfig.getNoiseMoveSpeedZ() * currentPlayTime) + f13);
        turbulenceNoiseView.turbulenceNoiseShader.setOpacity(turbulenceNoiseAnimationConfig.getLuminosityMultiplier() * (1.0f - fFloatValue));
        turbulenceNoiseView.invalidate();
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

    public final void clearConfig$sesl_visualeffect_INTERNAL_2_1_10_release() {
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
        valueAnimatorOfFloat.addUpdateListener(new C3134b(this, this.turbulenceNoiseShader.getNoiseOffsetX(), turbulenceNoiseAnimationConfig, this.turbulenceNoiseShader.getNoiseOffsetY(), this.turbulenceNoiseShader.getNoiseOffsetZ(), 0));
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.sesl.visualeffect.surfaceeffects.turbulencenoise.TurbulenceNoiseView.play.2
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
        valueAnimatorOfFloat.addUpdateListener(new C3135c(this, offsetX, this.turbulenceNoiseShader.getNoiseOffsetX(), turbulenceNoiseAnimationConfig, offsetY, this.turbulenceNoiseShader.getNoiseOffsetY(), this.turbulenceNoiseShader.getNoiseOffsetZ(), 0));
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.sesl.visualeffect.surfaceeffects.turbulencenoise.TurbulenceNoiseView.playEaseIn.2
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
        valueAnimatorOfFloat.addUpdateListener(new C3134b(this, this.turbulenceNoiseShader.getNoiseOffsetX(), turbulenceNoiseAnimationConfig, this.turbulenceNoiseShader.getNoiseOffsetY(), this.turbulenceNoiseShader.getNoiseOffsetZ(), 1));
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.sesl.visualeffect.surfaceeffects.turbulencenoise.TurbulenceNoiseView.playEaseOut.2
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

    public final void updateColor$sesl_visualeffect_INTERNAL_2_1_10_release(int color) {
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = this.noiseConfig;
        if (turbulenceNoiseAnimationConfig != null) {
            this.turbulenceNoiseShader.setColor(AbstractC7140c.m15475i(color, turbulenceNoiseAnimationConfig.getOpacity()));
        }
    }
}
