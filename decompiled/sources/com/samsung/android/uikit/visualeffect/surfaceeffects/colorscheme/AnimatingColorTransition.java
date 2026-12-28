package com.samsung.android.uikit.visualeffect.surfaceeffects.colorscheme;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import androidx.compose.material3.ColorScheme;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0002\u0010\nJ\b\u0010\u001a\u001a\u00020\u0019H\u0017J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0019H\u0016J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u0016R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/surfaceeffects/colorscheme/AnimatingColorTransition;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/colorscheme/ColorTransition;", "defaultColor", "", "extractColor", "Lkotlin/Function1;", "Landroidx/compose/material3/ColorScheme;", "applyColor", "", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "argbEvaluator", "Landroid/animation/ArgbEvaluator;", "currentColor", "getCurrentColor", "()I", "setCurrentColor", "(I)V", "sourceColor", "getSourceColor", "setSourceColor", "targetColor", "getTargetColor", "setTargetColor", "valueAnimator", "Landroid/animation/ValueAnimator;", "buildAnimator", "onAnimationUpdate", "animation", "updateColorScheme", "", "scheme", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public class AnimatingColorTransition implements ValueAnimator.AnimatorUpdateListener, ColorTransition {
    private final Function1 applyColor;
    private final ArgbEvaluator argbEvaluator;
    private int currentColor;
    private final int defaultColor;
    private final Function1 extractColor;
    private int sourceColor;
    private int targetColor;
    private final ValueAnimator valueAnimator;

    public AnimatingColorTransition(int i11, Function1 extractColor, Function1 applyColor) {
        AbstractC6405j.m14278f(extractColor, "extractColor");
        AbstractC6405j.m14278f(applyColor, "applyColor");
        this.defaultColor = i11;
        this.extractColor = extractColor;
        this.applyColor = applyColor;
        this.argbEvaluator = new ArgbEvaluator();
        this.valueAnimator = buildAnimator();
        this.sourceColor = i11;
        this.currentColor = i11;
        this.targetColor = i11;
        applyColor.invoke(Integer.valueOf(i11));
    }

    public ValueAnimator buildAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(333L);
        valueAnimatorOfFloat.addUpdateListener(this);
        return valueAnimatorOfFloat;
    }

    public final int getCurrentColor() {
        return this.currentColor;
    }

    public final int getSourceColor() {
        return this.sourceColor;
    }

    public final int getTargetColor() {
        return this.targetColor;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) {
        AbstractC6405j.m14278f(animation, "animation");
        Object objEvaluate = this.argbEvaluator.evaluate(animation.getAnimatedFraction(), Integer.valueOf(this.sourceColor), Integer.valueOf(this.targetColor));
        AbstractC6405j.m14276d(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objEvaluate).intValue();
        this.currentColor = iIntValue;
        this.applyColor.invoke(Integer.valueOf(iIntValue));
    }

    public final void setCurrentColor(int i11) {
        this.currentColor = i11;
    }

    public final void setSourceColor(int i11) {
        this.sourceColor = i11;
    }

    public final void setTargetColor(int i11) {
        this.targetColor = i11;
    }

    @Override // com.samsung.android.uikit.visualeffect.surfaceeffects.colorscheme.ColorTransition
    public boolean updateColorScheme(ColorScheme scheme) {
        int iIntValue = scheme == null ? this.defaultColor : ((Number) this.extractColor.invoke(scheme)).intValue();
        if (iIntValue == this.targetColor) {
            return false;
        }
        this.sourceColor = this.currentColor;
        this.targetColor = iIntValue;
        this.valueAnimator.cancel();
        this.valueAnimator.start();
        return true;
    }
}
