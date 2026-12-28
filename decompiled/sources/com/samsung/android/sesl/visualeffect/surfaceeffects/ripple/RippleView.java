package com.samsung.android.sesl.visualeffect.surfaceeffects.ripple;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.widget.C0332s;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p301m3.AbstractC7140c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007J\u0018\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001dH\u0007J\u0012\u0010$\u001a\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010&H\u0015J\b\u0010'\u001a\u00020\u001bH\u0015J\b\u0010(\u001a\u00020\u001bH\u0007J0\u0010)\u001a\u00020\u001b2\b\b\u0002\u0010*\u001a\u00020\u001d2\b\b\u0002\u0010+\u001a\u00020\u001d2\b\b\u0002\u0010,\u001a\u00020\u001d2\b\b\u0002\u0010-\u001a\u00020\u001dH\u0007J0\u0010.\u001a\u00020\u001b2\b\b\u0002\u0010*\u001a\u00020\u001d2\b\b\u0002\u0010+\u001a\u00020\u001d2\b\b\u0002\u0010,\u001a\u00020\u001d2\b\b\u0002\u0010-\u001a\u00020\u001dH\u0007J0\u0010/\u001a\u00020\u001b2\b\b\u0002\u0010*\u001a\u00020\u001d2\b\b\u0002\u0010+\u001a\u00020\u001d2\b\b\u0002\u0010,\u001a\u00020\u001d2\b\b\u0002\u0010-\u001a\u00020\u001dH\u0007J0\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u0002022\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001dH\u0002J\u0018\u00103\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\u001dH\u0007J!\u00106\u001a\u00020\u001b2\u0012\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020908\"\u000209H\u0007¢\u0006\u0002\u0010:J\u0014\u0010;\u001a\u00020\u001b2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=H\u0007J\u001a\u0010>\u001a\u00020\u001b2\u0006\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020@H\u0007J\u001a\u0010B\u001a\u00020\u001b2\u0006\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020@H\u0007J\u0010\u0010C\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020\u001dH\u0007J\u0006\u0010E\u001a\u00020FJ\u0010\u0010G\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020IH\u0015R\u001a\u0010\b\u001a\u00020\tX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u0011X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001f\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "rippleShader", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleShader;", "getRippleShader", "()Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleShader;", "setRippleShader", "(Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleShader;)V", "ripplePaint", "Landroid/graphics/Paint;", "animator", "Landroid/animation/ValueAnimator;", "getAnimator", "()Landroid/animation/ValueAnimator;", "duration", "", "getDuration", "()J", "setDuration", "(J)V", "setMaxSize", "", "maxWidth", "", "maxHeight", "centerX", "centerY", "setCenter", "x", "y", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onAttachedToWindow", "setupShader", "setBaseRingFadeParams", "fadeInStart", "fadeInEnd", "fadeOutStart", "fadeOutEnd", "setSparkleRingFadeParams", "setCenterFillFadeParams", "setFadeParams", "fadeParams", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleShader$FadeParams;", "setBlur", "start", "end", "setSizeAtProgresses", "targetSizes", "", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleShader$SizeAtProgress;", "([Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleShader$SizeAtProgress;)V", "startRipple", "onAnimationEnd", "Ljava/lang/Runnable;", "setColor", WiggleAnimationConfig.KEY_COLORINT, "", "alpha", "setSparkleColor", "setSparkleStrength", "strength", "rippleInProgress", "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class RippleView extends View {
    private final ValueAnimator animator;
    private float centerX;
    private float centerY;
    private long duration;
    private final Paint ripplePaint;
    protected RippleShader rippleShader;

    public RippleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ripplePaint = new Paint();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        AbstractC6405j.m14277e(valueAnimatorOfFloat, "ofFloat(...)");
        this.animator = valueAnimatorOfFloat;
        this.duration = 1750L;
    }

    public static /* synthetic */ void setBaseRingFadeParams$default(RippleView rippleView, float f11, float f12, float f13, float f14, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setBaseRingFadeParams");
        }
        if ((i11 & 1) != 0) {
            f11 = rippleView.getRippleShader().getBaseRingFadeParams().getFadeInStart();
        }
        if ((i11 & 2) != 0) {
            f12 = rippleView.getRippleShader().getBaseRingFadeParams().getFadeInEnd();
        }
        if ((i11 & 4) != 0) {
            f13 = rippleView.getRippleShader().getBaseRingFadeParams().getFadeOutStart();
        }
        if ((i11 & 8) != 0) {
            f14 = rippleView.getRippleShader().getBaseRingFadeParams().getFadeOutEnd();
        }
        rippleView.setBaseRingFadeParams(f11, f12, f13, f14);
    }

    public static /* synthetic */ void setCenterFillFadeParams$default(RippleView rippleView, float f11, float f12, float f13, float f14, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCenterFillFadeParams");
        }
        if ((i11 & 1) != 0) {
            f11 = rippleView.getRippleShader().getCenterFillFadeParams().getFadeInStart();
        }
        if ((i11 & 2) != 0) {
            f12 = rippleView.getRippleShader().getCenterFillFadeParams().getFadeInEnd();
        }
        if ((i11 & 4) != 0) {
            f13 = rippleView.getRippleShader().getCenterFillFadeParams().getFadeOutStart();
        }
        if ((i11 & 8) != 0) {
            f14 = rippleView.getRippleShader().getCenterFillFadeParams().getFadeOutEnd();
        }
        rippleView.setCenterFillFadeParams(f11, f12, f13, f14);
    }

    public static /* synthetic */ void setColor$default(RippleView rippleView, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setColor");
        }
        if ((i13 & 2) != 0) {
            i12 = 115;
        }
        rippleView.setColor(i11, i12);
    }

    private final void setFadeParams(RippleShader.FadeParams fadeParams, float fadeInStart, float fadeInEnd, float fadeOutStart, float fadeOutEnd) {
        fadeParams.setFadeInStart(fadeInStart);
        fadeParams.setFadeInEnd(fadeInEnd);
        fadeParams.setFadeOutStart(fadeOutStart);
        fadeParams.setFadeOutEnd(fadeOutEnd);
    }

    public static /* synthetic */ void setSparkleColor$default(RippleView rippleView, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSparkleColor");
        }
        if ((i13 & 2) != 0) {
            i12 = 115;
        }
        rippleView.setSparkleColor(i11, i12);
    }

    public static /* synthetic */ void setSparkleRingFadeParams$default(RippleView rippleView, float f11, float f12, float f13, float f14, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSparkleRingFadeParams");
        }
        if ((i11 & 1) != 0) {
            f11 = rippleView.getRippleShader().getSparkleRingFadeParams().getFadeInStart();
        }
        if ((i11 & 2) != 0) {
            f12 = rippleView.getRippleShader().getSparkleRingFadeParams().getFadeInEnd();
        }
        if ((i11 & 4) != 0) {
            f13 = rippleView.getRippleShader().getSparkleRingFadeParams().getFadeOutStart();
        }
        if ((i11 & 8) != 0) {
            f14 = rippleView.getRippleShader().getSparkleRingFadeParams().getFadeOutEnd();
        }
        rippleView.setSparkleRingFadeParams(f11, f12, f13, f14);
    }

    public static /* synthetic */ void startRipple$default(RippleView rippleView, Runnable runnable, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startRipple");
        }
        if ((i11 & 1) != 0) {
            runnable = null;
        }
        rippleView.startRipple(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startRipple$lambda$1(RippleView rippleView, ValueAnimator updateListener) {
        AbstractC6405j.m14278f(updateListener, "updateListener");
        long currentPlayTime = updateListener.getCurrentPlayTime();
        Object animatedValue = updateListener.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        rippleView.getRippleShader().setRawProgress(fFloatValue);
        rippleView.getRippleShader().setDistortionStrength(1 - fFloatValue);
        rippleView.getRippleShader().setTime(currentPlayTime);
        rippleView.invalidate();
    }

    public final ValueAnimator getAnimator() {
        return this.animator;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final RippleShader getRippleShader() {
        RippleShader rippleShader = this.rippleShader;
        if (rippleShader != null) {
            return rippleShader;
        }
        AbstractC6405j.m14283k("rippleShader");
        throw null;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        getRippleShader().setPixelDensity(getResources().getDisplayMetrics().density);
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        getRippleShader().setPixelDensity(getResources().getDisplayMetrics().density);
        super.onConfigurationChanged(newConfig);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        if (canvas.isHardwareAccelerated()) {
            canvas.drawCircle(this.centerX, this.centerY, getRippleShader().getRippleSize().getCurrentWidth(), this.ripplePaint);
        }
    }

    public final boolean rippleInProgress() {
        return this.animator.isRunning();
    }

    public final void setBaseRingFadeParams() {
        setBaseRingFadeParams$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public final void setBlur(float start, float end) {
        getRippleShader().setBlurStart(start);
        getRippleShader().setBlurEnd(end);
    }

    public final void setCenter(float x2, float y6) {
        this.centerX = x2;
        this.centerY = y6;
        getRippleShader().setCenter(x2, y6);
    }

    public final void setCenterFillFadeParams() {
        setCenterFillFadeParams$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public final void setColor(int color, int alpha) {
        getRippleShader().setColor(AbstractC7140c.m15475i(color, alpha));
    }

    public final void setDuration(long j11) {
        this.duration = j11;
    }

    public final void setMaxSize(float maxWidth, float maxHeight) {
        getRippleShader().getRippleSize().setMaxSize(maxWidth, maxHeight);
    }

    public final void setRippleShader(RippleShader rippleShader) {
        AbstractC6405j.m14278f(rippleShader, "<set-?>");
        this.rippleShader = rippleShader;
    }

    public final void setSizeAtProgresses(RippleShader.SizeAtProgress... targetSizes) {
        AbstractC6405j.m14278f(targetSizes, "targetSizes");
        getRippleShader().getRippleSize().setSizeAtProgresses((RippleShader.SizeAtProgress[]) Arrays.copyOf(targetSizes, targetSizes.length));
    }

    public final void setSparkleColor(int color, int alpha) {
        getRippleShader().setSparkleColor(AbstractC7140c.m15475i(color, alpha));
    }

    public final void setSparkleRingFadeParams() {
        setSparkleRingFadeParams$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public final void setSparkleStrength(float strength) {
        getRippleShader().setSparkleStrength(strength);
    }

    public final void setupShader() {
        setRippleShader(new RippleShader());
        getRippleShader().setColor(-1);
        getRippleShader().setSparkleColor(-1);
        getRippleShader().setRawProgress(0.0f);
        getRippleShader().setSparkleStrength(0.3f);
        getRippleShader().setPixelDensity(getResources().getDisplayMetrics().density);
        this.ripplePaint.setShader(getRippleShader());
    }

    public final void startRipple() {
        startRipple$default(this, null, 1, null);
    }

    public final void setBaseRingFadeParams(float f11) {
        setBaseRingFadeParams$default(this, f11, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public final void setCenterFillFadeParams(float f11) {
        setCenterFillFadeParams$default(this, f11, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public final void setSparkleRingFadeParams(float f11) {
        setSparkleRingFadeParams$default(this, f11, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public final void startRipple(final Runnable onAnimationEnd) {
        if (this.animator.isRunning()) {
            return;
        }
        this.animator.setDuration(this.duration);
        this.animator.addUpdateListener(new C0332s(4, this));
        this.animator.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.sesl.visualeffect.surfaceeffects.ripple.RippleView.startRipple.2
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

    public final void setBaseRingFadeParams(float f11, float f12) {
        setBaseRingFadeParams$default(this, f11, f12, 0.0f, 0.0f, 12, null);
    }

    public final void setCenterFillFadeParams(float f11, float f12) {
        setCenterFillFadeParams$default(this, f11, f12, 0.0f, 0.0f, 12, null);
    }

    public final void setSparkleRingFadeParams(float f11, float f12) {
        setSparkleRingFadeParams$default(this, f11, f12, 0.0f, 0.0f, 12, null);
    }

    public final void setBaseRingFadeParams(float f11, float f12, float f13) {
        setBaseRingFadeParams$default(this, f11, f12, f13, 0.0f, 8, null);
    }

    public final void setCenterFillFadeParams(float f11, float f12, float f13) {
        setCenterFillFadeParams$default(this, f11, f12, f13, 0.0f, 8, null);
    }

    public final void setSparkleRingFadeParams(float f11, float f12, float f13) {
        setSparkleRingFadeParams$default(this, f11, f12, f13, 0.0f, 8, null);
    }

    public final void setBaseRingFadeParams(float fadeInStart, float fadeInEnd, float fadeOutStart, float fadeOutEnd) {
        setFadeParams(getRippleShader().getBaseRingFadeParams(), fadeInStart, fadeInEnd, fadeOutStart, fadeOutEnd);
    }

    public final void setCenterFillFadeParams(float fadeInStart, float fadeInEnd, float fadeOutStart, float fadeOutEnd) {
        setFadeParams(getRippleShader().getCenterFillFadeParams(), fadeInStart, fadeInEnd, fadeOutStart, fadeOutEnd);
    }

    public final void setSparkleRingFadeParams(float fadeInStart, float fadeInEnd, float fadeOutStart, float fadeOutEnd) {
        setFadeParams(getRippleShader().getSparkleRingFadeParams(), fadeInStart, fadeInEnd, fadeOutStart, fadeOutEnd);
    }
}
