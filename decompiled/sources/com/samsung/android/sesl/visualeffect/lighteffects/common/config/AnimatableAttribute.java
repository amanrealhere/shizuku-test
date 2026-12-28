package com.samsung.android.sesl.visualeffect.lighteffects.common.config;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import cm.C1707a;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectControl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0087\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B}\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0007\u001a\u00028\u0000\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012$\b\u0002\u0010\u0013\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0018\u001a\u00020\u0017\"\n\b\u0001\u0010\u0016\u0018\u0001*\u00020\u0001H\u0082\b¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u001a*\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0010\u0010$\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b+\u0010*J\u0012\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b,\u0010-J,\u0010.\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b.\u0010/J\u008e\u0001\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00028\u00002\b\b\u0002\u0010\u0007\u001a\u00028\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2$\b\u0002\u0010\u0013\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u000202HÖ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b5\u0010*J\u001a\u00107\u001a\u00020\u00172\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b7\u00108R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00109\u001a\u0004\b:\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b;\u0010\"R\u0017\u0010\u0006\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010<\u001a\u0004\b=\u0010%R\u0017\u0010\u0007\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0007\u0010<\u001a\u0004\b>\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010?\u001a\u0004\b@\u0010(R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bB\u0010*R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010A\u001a\u0004\bC\u0010*R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010D\u001a\u0004\bE\u0010-R3\u0010\u0013\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010F\u001a\u0004\bG\u0010/R\u0018\u0010H\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010D¨\u0006I"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/common/config/AnimatableAttribute;", "", "T", "", "duration", "delay", "fromValue", "toValue", "Landroid/view/animation/Interpolator;", "interpolation", "", "repeatMode", "repeatCount", "Landroid/animation/Animator$AnimatorListener;", "animationListener", "Lkotlin/Function3;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/control/VibeEffectControl;", "", "", "onValueUpdated", "<init>", "(JJLjava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;IILandroid/animation/Animator$AnimatorListener;Lkotlin/jvm/functions/Function3;)V", "R", "", "isTypeOf", "()Z", "Landroid/animation/ValueAnimator;", "effect", "applyAttrs", "(Landroid/animation/ValueAnimator;Lcom/samsung/android/sesl/visualeffect/lighteffects/common/control/VibeEffectControl;)Landroid/animation/ValueAnimator;", "build$sesl_visualeffect_INTERNAL_2_1_10_release", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/common/control/VibeEffectControl;)Landroid/animation/ValueAnimator;", "build", "component1", "()J", "component2", "component3", "()Ljava/lang/Object;", "component4", "component5", "()Landroid/view/animation/Interpolator;", "component6", "()I", "component7", "component8", "()Landroid/animation/Animator$AnimatorListener;", "component9", "()Lkotlin/jvm/functions/Function3;", "copy", "(JJLjava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;IILandroid/animation/Animator$AnimatorListener;Lkotlin/jvm/functions/Function3;)Lcom/samsung/android/sesl/visualeffect/lighteffects/common/config/AnimatableAttribute;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getDuration", "getDelay", "Ljava/lang/Object;", "getFromValue", "getToValue", "Landroid/view/animation/Interpolator;", "getInterpolation", "I", "getRepeatMode", "getRepeatCount", "Landroid/animation/Animator$AnimatorListener;", "getAnimationListener", "Lkotlin/jvm/functions/Function3;", "getOnValueUpdated", "animationListenerInternal", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class AnimatableAttribute<T> {
    private final Animator.AnimatorListener animationListener;
    private Animator.AnimatorListener animationListenerInternal;
    private final long delay;
    private final long duration;
    private final T fromValue;
    private final Interpolator interpolation;
    private final Function3 onValueUpdated;
    private final int repeatCount;
    private final int repeatMode;
    private final T toValue;

    public AnimatableAttribute(long j11, long j12, T fromValue, T toValue, Interpolator interpolation, int i11, int i12, Animator.AnimatorListener animatorListener, Function3 function3) {
        AbstractC6405j.m14278f(fromValue, "fromValue");
        AbstractC6405j.m14278f(toValue, "toValue");
        AbstractC6405j.m14278f(interpolation, "interpolation");
        this.duration = j11;
        this.delay = j12;
        this.fromValue = fromValue;
        this.toValue = toValue;
        this.interpolation = interpolation;
        this.repeatMode = i11;
        this.repeatCount = i12;
        this.animationListener = animatorListener;
        this.onValueUpdated = function3;
    }

    private final ValueAnimator applyAttrs(ValueAnimator valueAnimator, VibeEffectControl vibeEffectControl) {
        valueAnimator.setDuration(this.duration);
        valueAnimator.setStartDelay(this.delay);
        valueAnimator.setRepeatMode(this.repeatMode);
        valueAnimator.setRepeatCount(this.repeatCount);
        valueAnimator.setInterpolator(this.interpolation);
        valueAnimator.addUpdateListener(new C1707a(valueAnimator, this, vibeEffectControl, 0));
        Animator.AnimatorListener animatorListener = this.animationListener;
        if (animatorListener != null) {
            valueAnimator.addListener(animatorListener);
        }
        Animator.AnimatorListener animatorListener2 = this.animationListenerInternal;
        if (animatorListener2 != null) {
            valueAnimator.addListener(animatorListener2);
        }
        return valueAnimator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyAttrs$lambda$3$lambda$0(ValueAnimator valueAnimator, AnimatableAttribute animatableAttribute, VibeEffectControl vibeEffectControl, ValueAnimator it) {
        AbstractC6405j.m14278f(it, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if ((animatedValue instanceof Integer ? (Integer) animatedValue : null) != null) {
            T t5 = animatableAttribute.fromValue;
            if (((Color) (t5 instanceof Color ? t5 : null)) != null) {
                Function3 function3 = animatableAttribute.onValueUpdated;
                if (function3 != null) {
                    Float fValueOf = Float.valueOf(valueAnimator.getAnimatedFraction());
                    Color colorValueOf = Color.valueOf(((Number) animatedValue).intValue());
                    AbstractC6405j.m14276d(colorValueOf, "null cannot be cast to non-null type T of com.samsung.android.sesl.visualeffect.lighteffects.common.config.AnimatableAttribute");
                    function3.invoke(vibeEffectControl, fValueOf, colorValueOf);
                    return;
                }
                return;
            }
        }
        Function3 function4 = animatableAttribute.onValueUpdated;
        if (function4 != null) {
            Float fValueOf2 = Float.valueOf(valueAnimator.getAnimatedFraction());
            AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type T of com.samsung.android.sesl.visualeffect.lighteffects.common.config.AnimatableAttribute");
            function4.invoke(vibeEffectControl, fValueOf2, animatedValue);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnimatableAttribute copy$default(AnimatableAttribute animatableAttribute, long j11, long j12, Object obj, Object obj2, Interpolator interpolator, int i11, int i12, Animator.AnimatorListener animatorListener, Function3 function3, int i13, Object obj3) {
        if ((i13 & 1) != 0) {
            j11 = animatableAttribute.duration;
        }
        return animatableAttribute.copy(j11, (i13 & 2) != 0 ? animatableAttribute.delay : j12, (i13 & 4) != 0 ? animatableAttribute.fromValue : obj, (i13 & 8) != 0 ? animatableAttribute.toValue : obj2, (i13 & 16) != 0 ? animatableAttribute.interpolation : interpolator, (i13 & 32) != 0 ? animatableAttribute.repeatMode : i11, (i13 & 64) != 0 ? animatableAttribute.repeatCount : i12, (i13 & 128) != 0 ? animatableAttribute.animationListener : animatorListener, (i13 & 256) != 0 ? animatableAttribute.onValueUpdated : function3);
    }

    private final /* synthetic */ <R> boolean isTypeOf() {
        AbstractC6405j.m14281i();
        throw null;
    }

    public final ValueAnimator build$sesl_visualeffect_INTERNAL_2_1_10_release(VibeEffectControl effect) {
        ValueAnimator valueAnimatorOfArgb;
        T t5 = this.fromValue;
        if (((Float) (!(t5 instanceof Float) ? null : t5)) != null) {
            AbstractC6405j.m14276d(t5, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) t5).floatValue();
            T t8 = this.toValue;
            AbstractC6405j.m14276d(t8, "null cannot be cast to non-null type kotlin.Float");
            valueAnimatorOfArgb = ValueAnimator.ofFloat(fFloatValue, ((Float) t8).floatValue());
        } else {
            if (((Color) (t5 instanceof Color ? t5 : null)) == null) {
                throw new RuntimeException("RTTI Failed. Unsupported animation type used. Implement for this type on " + AbstractC6416u.f28156a.mo14287b(AnimatableAttribute.class));
            }
            AbstractC6405j.m14276d(t5, "null cannot be cast to non-null type android.graphics.Color");
            int argb = ((Color) t5).toArgb();
            T t11 = this.toValue;
            AbstractC6405j.m14276d(t11, "null cannot be cast to non-null type android.graphics.Color");
            valueAnimatorOfArgb = ValueAnimator.ofArgb(argb, ((Color) t11).toArgb());
        }
        AbstractC6405j.m14275c(valueAnimatorOfArgb);
        return applyAttrs(valueAnimatorOfArgb, effect);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getDelay() {
        return this.delay;
    }

    public final T component3() {
        return this.fromValue;
    }

    public final T component4() {
        return this.toValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Interpolator getInterpolation() {
        return this.interpolation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRepeatMode() {
        return this.repeatMode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getRepeatCount() {
        return this.repeatCount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Animator.AnimatorListener getAnimationListener() {
        return this.animationListener;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Function3 getOnValueUpdated() {
        return this.onValueUpdated;
    }

    public final AnimatableAttribute<T> copy(long duration, long delay, T fromValue, T toValue, Interpolator interpolation, int repeatMode, int repeatCount, Animator.AnimatorListener animationListener, Function3 onValueUpdated) {
        AbstractC6405j.m14278f(fromValue, "fromValue");
        AbstractC6405j.m14278f(toValue, "toValue");
        AbstractC6405j.m14278f(interpolation, "interpolation");
        return new AnimatableAttribute<>(duration, delay, fromValue, toValue, interpolation, repeatMode, repeatCount, animationListener, onValueUpdated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimatableAttribute)) {
            return false;
        }
        AnimatableAttribute animatableAttribute = (AnimatableAttribute) other;
        return this.duration == animatableAttribute.duration && this.delay == animatableAttribute.delay && AbstractC6405j.m14274b(this.fromValue, animatableAttribute.fromValue) && AbstractC6405j.m14274b(this.toValue, animatableAttribute.toValue) && AbstractC6405j.m14274b(this.interpolation, animatableAttribute.interpolation) && this.repeatMode == animatableAttribute.repeatMode && this.repeatCount == animatableAttribute.repeatCount && AbstractC6405j.m14274b(this.animationListener, animatableAttribute.animationListener) && AbstractC6405j.m14274b(this.onValueUpdated, animatableAttribute.onValueUpdated);
    }

    public final Animator.AnimatorListener getAnimationListener() {
        return this.animationListener;
    }

    public final long getDelay() {
        return this.delay;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final T getFromValue() {
        return this.fromValue;
    }

    public final Interpolator getInterpolation() {
        return this.interpolation;
    }

    public final Function3 getOnValueUpdated() {
        return this.onValueUpdated;
    }

    public final int getRepeatCount() {
        return this.repeatCount;
    }

    public final int getRepeatMode() {
        return this.repeatMode;
    }

    public final T getToValue() {
        return this.toValue;
    }

    public int hashCode() {
        int iM8485b = AbstractC2834b.m8485b(this.repeatCount, AbstractC2834b.m8485b(this.repeatMode, (this.interpolation.hashCode() + ((this.toValue.hashCode() + ((this.fromValue.hashCode() + AbstractC0073a.m153e(Long.hashCode(this.duration) * 31, this.delay, 31)) * 31)) * 31)) * 31, 31), 31);
        Animator.AnimatorListener animatorListener = this.animationListener;
        int iHashCode = (iM8485b + (animatorListener == null ? 0 : animatorListener.hashCode())) * 31;
        Function3 function3 = this.onValueUpdated;
        return iHashCode + (function3 != null ? function3.hashCode() : 0);
    }

    public String toString() {
        long j11 = this.duration;
        long j12 = this.delay;
        T t5 = this.fromValue;
        T t8 = this.toValue;
        Interpolator interpolator = this.interpolation;
        int i11 = this.repeatMode;
        int i12 = this.repeatCount;
        Animator.AnimatorListener animatorListener = this.animationListener;
        Function3 function3 = this.onValueUpdated;
        StringBuilder sbM169u = AbstractC0073a.m169u(j11, "AnimatableAttribute(duration=", ", delay=");
        sbM169u.append(j12);
        sbM169u.append(", fromValue=");
        sbM169u.append(t5);
        sbM169u.append(", toValue=");
        sbM169u.append(t8);
        sbM169u.append(", interpolation=");
        sbM169u.append(interpolator);
        sbM169u.append(", repeatMode=");
        sbM169u.append(i11);
        sbM169u.append(", repeatCount=");
        sbM169u.append(i12);
        sbM169u.append(", animationListener=");
        sbM169u.append(animatorListener);
        sbM169u.append(", onValueUpdated=");
        sbM169u.append(function3);
        sbM169u.append(")");
        return sbM169u.toString();
    }

    public /* synthetic */ AnimatableAttribute(long j11, long j12, Object obj, Object obj2, Interpolator interpolator, int i11, int i12, Animator.AnimatorListener animatorListener, Function3 function3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0L : j11, (i13 & 2) != 0 ? 0L : j12, obj, (i13 & 8) != 0 ? obj : obj2, (i13 & 16) != 0 ? new LinearInterpolator() : interpolator, (i13 & 32) != 0 ? 1 : i11, (i13 & 64) != 0 ? -1 : i12, (i13 & 128) != 0 ? null : animatorListener, (i13 & 256) != 0 ? null : function3);
    }
}
