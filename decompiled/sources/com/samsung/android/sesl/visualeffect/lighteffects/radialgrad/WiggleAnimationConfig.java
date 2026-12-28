package com.samsung.android.sesl.visualeffect.lighteffects.radialgrad;

import al.C0273a;
import android.animation.Animator;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sesl.visualeffect.lighteffects.common.config.AnimatableAttribute;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectControl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import p021ay.C0901l;
import p157fv.AbstractC4891a;
import p157fv.AbstractC4894d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0087\b\u0018\u0000 [2\u00020\u0001:\u0001[BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0081\u0001\u0010\u0019\u001a6\u0012\u0004\u0012\u00020\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00100\u000e0\u0014j\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00100\u000e`\u00162\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000e2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0097\u0001\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\"2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\t2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000e2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00100\u000eH\u0000¢\u0006\u0004\b#\u0010$J\u0095\u0001\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\"2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\t2:\u0010&\u001a6\u0012\u0004\u0012\u00020\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00100\u000e0\u0014j\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00100\u000e`\u00162\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00100\u000eH\u0001¢\u0006\u0004\b#\u0010(J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b/\u0010.J\u0012\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b2\u00103JR\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b8\u00109J\u001a\u0010<\u001a\u00020;2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b<\u0010=J;\u0010D\u001a\u00020C2\u0006\u0010>\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00062\u0006\u0010@\u001a\u00020\u00062\b\b\u0002\u0010A\u001a\u00020\u00062\b\b\u0002\u0010B\u001a\u00020\u0006H\u0002¢\u0006\u0004\bD\u0010EJ5\u0010L\u001a\u00020\u00102\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00020F2\u0006\u0010H\u001a\u00020\t2\u0006\u0010I\u001a\u00020\t2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010N\u001a\u0004\bO\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010P\u001a\u0004\bQ\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010R\u001a\u0004\bS\u0010.R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010R\u001a\u0004\bT\u0010.R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010U\u001a\u0004\bV\u00101R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010W\u001a\u0004\bX\u00103R\u0014\u0010Z\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u00103¨\u0006\\"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/WiggleAnimationConfig;", "", "", "interval", "Landroid/view/animation/Interpolator;", "interpolation", "", "deltaPosition", "deltaScale", "", "changeColor", "fps", "<init>", "(JLandroid/view/animation/Interpolator;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;F)V", "Lkotlin/Function1;", "Landroid/graphics/PointF;", "", "positionListener", "scaleListener", "colorListener", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "buildListener$sesl_visualeffect_INTERNAL_2_1_10_release", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/HashMap;", "buildListener", "initialPosition", "initialScale", "initialColor", "currentPosition", "currentScale", "currentColor", "Landroid/animation/ValueAnimator;", "onTransformAnimationFinish", "", "build$sesl_visualeffect_INTERNAL_2_1_10_release", "(Landroid/graphics/PointF;FILandroid/graphics/PointF;FILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "build", "onUpdateListeners", "onAnimationFinish", "(Landroid/graphics/PointF;FILandroid/graphics/PointF;FILjava/util/HashMap;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "component1", "()J", "component2", "()Landroid/view/animation/Interpolator;", "component3", "()Ljava/lang/Float;", "component4", "component5", "()Ljava/lang/Integer;", "component6", "()F", "copy", "(JLandroid/view/animation/Interpolator;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;F)Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/WiggleAnimationConfig;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "keyString", "fromValue", "toValue", "fromFraction", "toFraction", "Landroid/animation/PropertyValuesHolder;", "makeKeyframe", "(Ljava/lang/String;FFFF)Landroid/animation/PropertyValuesHolder;", "", "lastTime", "index", "threshold", "Ljava/lang/Runnable;", "runnable", "invokeBasedFps", "([Ljava/lang/Long;IILjava/lang/Runnable;)V", "J", "getInterval", "Landroid/view/animation/Interpolator;", "getInterpolation", "Ljava/lang/Float;", "getDeltaPosition", "getDeltaScale", "Ljava/lang/Integer;", "getChangeColor", "F", "getFps", "getRandf", "randf", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class WiggleAnimationConfig {
    public static final String KEY_COLORINT = "color";
    public static final String KEY_POSITION = "position";
    private static final String KEY_POSITION_X = "x";
    private static final String KEY_POSITION_Y = "y";
    public static final String KEY_SCALE = "scale";
    private final Integer changeColor;
    private final Float deltaPosition;
    private final Float deltaScale;
    private final float fps;
    private final Interpolator interpolation;
    private final long interval;

    public WiggleAnimationConfig() {
        this(0L, null, null, null, null, 0.0f, 63, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$13$lambda$12(WiggleAnimationConfig wiggleAnimationConfig, Long[] lArr, int i11, final HashMap map, final ValueAnimator valueAnimator, ValueAnimator it) {
        AbstractC6405j.m14278f(it, "it");
        if (wiggleAnimationConfig.deltaPosition != null) {
            final int i12 = 0;
            wiggleAnimationConfig.invokeBasedFps(lArr, 0, i11, new Runnable() { // from class: com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.g
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i12) {
                        case 0:
                            WiggleAnimationConfig.build$lambda$13$lambda$12$lambda$9$lambda$8(map, valueAnimator);
                            break;
                        default:
                            WiggleAnimationConfig.build$lambda$13$lambda$12$lambda$11$lambda$10(map, valueAnimator);
                            break;
                    }
                }
            });
        }
        if (wiggleAnimationConfig.deltaScale != null) {
            final int i13 = 1;
            wiggleAnimationConfig.invokeBasedFps(lArr, 1, i11, new Runnable() { // from class: com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.g
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i13) {
                        case 0:
                            WiggleAnimationConfig.build$lambda$13$lambda$12$lambda$9$lambda$8(map, valueAnimator);
                            break;
                        default:
                            WiggleAnimationConfig.build$lambda$13$lambda$12$lambda$11$lambda$10(map, valueAnimator);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$13$lambda$12$lambda$11$lambda$10(HashMap map, ValueAnimator valueAnimator) {
        Function1 function1 = (Function1) map.get(KEY_SCALE);
        if (function1 != null) {
            Object animatedValue = valueAnimator.getAnimatedValue(KEY_SCALE);
            AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            function1.invoke((Float) animatedValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$13$lambda$12$lambda$9$lambda$8(HashMap map, ValueAnimator valueAnimator) {
        Function1 function1 = (Function1) map.get(KEY_POSITION);
        if (function1 != null) {
            Object animatedValue = valueAnimator.getAnimatedValue(KEY_POSITION_X);
            AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            Object animatedValue2 = valueAnimator.getAnimatedValue(KEY_POSITION_Y);
            AbstractC6405j.m14276d(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            function1.invoke(new PointF(fFloatValue, ((Float) animatedValue2).floatValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$15$lambda$14(HashMap map, VibeEffectControl vibeEffectControl, float f11, Color animatedValue) {
        AbstractC6405j.m14278f(animatedValue, "animatedValue");
        Function1 function1 = (Function1) map.get(KEY_COLORINT);
        if (function1 != null) {
            function1.invoke(Integer.valueOf(animatedValue.toArgb()));
        }
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildListener$lambda$4$lambda$0(Function1 function1, Object it) {
        AbstractC6405j.m14278f(it, "it");
        function1.invoke((PointF) it);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildListener$lambda$4$lambda$1(Function1 function1, Object it) {
        AbstractC6405j.m14278f(it, "it");
        function1.invoke((Float) it);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildListener$lambda$4$lambda$3$lambda$2(Function1 function1, Object it) {
        AbstractC6405j.m14278f(it, "it");
        function1.invoke((Integer) it);
        return Unit.f28134a;
    }

    public static /* synthetic */ WiggleAnimationConfig copy$default(WiggleAnimationConfig wiggleAnimationConfig, long j11, Interpolator interpolator, Float f11, Float f12, Integer num, float f13, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = wiggleAnimationConfig.interval;
        }
        long j12 = j11;
        if ((i11 & 2) != 0) {
            interpolator = wiggleAnimationConfig.interpolation;
        }
        Interpolator interpolator2 = interpolator;
        if ((i11 & 4) != 0) {
            f11 = wiggleAnimationConfig.deltaPosition;
        }
        Float f14 = f11;
        if ((i11 & 8) != 0) {
            f12 = wiggleAnimationConfig.deltaScale;
        }
        Float f15 = f12;
        if ((i11 & 16) != 0) {
            num = wiggleAnimationConfig.changeColor;
        }
        Integer num2 = num;
        if ((i11 & 32) != 0) {
            f13 = wiggleAnimationConfig.fps;
        }
        return wiggleAnimationConfig.copy(j12, interpolator2, f14, f15, num2, f13);
    }

    private final float getRandf() {
        AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
        return (AbstractC4894d.f23327a.mo12350f().nextFloat() - 0.5f) * 2.0f;
    }

    private final void invokeBasedFps(Long[] lastTime, int index, int threshold, Runnable runnable) {
        long jNanoTime = System.nanoTime();
        if (jNanoTime - lastTime[index].longValue() >= threshold) {
            runnable.run();
            lastTime[index] = Long.valueOf(jNanoTime);
        }
    }

    private final PropertyValuesHolder makeKeyframe(String keyString, float fromValue, float toValue, float fromFraction, float toFraction) {
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(keyString, Keyframe.ofFloat(fromFraction, fromValue), Keyframe.ofFloat(toFraction, toValue));
        AbstractC6405j.m14277e(propertyValuesHolderOfKeyframe, "ofKeyframe(...)");
        return propertyValuesHolderOfKeyframe;
    }

    public static /* synthetic */ PropertyValuesHolder makeKeyframe$default(WiggleAnimationConfig wiggleAnimationConfig, String str, float f11, float f12, float f13, float f14, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            f13 = 0.0f;
        }
        float f15 = f13;
        if ((i11 & 16) != 0) {
            f14 = 1.0f;
        }
        return wiggleAnimationConfig.makeKeyframe(str, f11, f12, f15, f14);
    }

    public final List<ValueAnimator> build$sesl_visualeffect_INTERNAL_2_1_10_release(PointF initialPosition, float initialScale, int initialColor, PointF currentPosition, float currentScale, int currentColor, Function1 positionListener, Function1 scaleListener, Function1 colorListener, Function1 onTransformAnimationFinish) {
        AbstractC6405j.m14278f(initialPosition, "initialPosition");
        AbstractC6405j.m14278f(currentPosition, "currentPosition");
        AbstractC6405j.m14278f(positionListener, "positionListener");
        AbstractC6405j.m14278f(scaleListener, "scaleListener");
        AbstractC6405j.m14278f(onTransformAnimationFinish, "onTransformAnimationFinish");
        return build$sesl_visualeffect_INTERNAL_2_1_10_release(initialPosition, initialScale, initialColor, currentPosition, currentScale, currentColor, buildListener$sesl_visualeffect_INTERNAL_2_1_10_release(positionListener, scaleListener, colorListener), onTransformAnimationFinish);
    }

    public final HashMap<String, Function1> buildListener$sesl_visualeffect_INTERNAL_2_1_10_release(Function1 positionListener, Function1 scaleListener, Function1 colorListener) {
        AbstractC6405j.m14278f(positionListener, "positionListener");
        AbstractC6405j.m14278f(scaleListener, "scaleListener");
        HashMap<String, Function1> map = new HashMap<>();
        map.put(KEY_POSITION, new C0273a(1, positionListener));
        map.put(KEY_SCALE, new C0273a(2, scaleListener));
        if (colorListener != null) {
            map.put(KEY_COLORINT, new C0273a(3, colorListener));
        }
        return map;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInterval() {
        return this.interval;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Interpolator getInterpolation() {
        return this.interpolation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getDeltaPosition() {
        return this.deltaPosition;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getDeltaScale() {
        return this.deltaScale;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getChangeColor() {
        return this.changeColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getFps() {
        return this.fps;
    }

    public final WiggleAnimationConfig copy(long interval, Interpolator interpolation, Float deltaPosition, Float deltaScale, Integer changeColor, float fps) {
        AbstractC6405j.m14278f(interpolation, "interpolation");
        return new WiggleAnimationConfig(interval, interpolation, deltaPosition, deltaScale, changeColor, fps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WiggleAnimationConfig)) {
            return false;
        }
        WiggleAnimationConfig wiggleAnimationConfig = (WiggleAnimationConfig) other;
        return this.interval == wiggleAnimationConfig.interval && AbstractC6405j.m14274b(this.interpolation, wiggleAnimationConfig.interpolation) && AbstractC6405j.m14274b(this.deltaPosition, wiggleAnimationConfig.deltaPosition) && AbstractC6405j.m14274b(this.deltaScale, wiggleAnimationConfig.deltaScale) && AbstractC6405j.m14274b(this.changeColor, wiggleAnimationConfig.changeColor) && Float.compare(this.fps, wiggleAnimationConfig.fps) == 0;
    }

    public final Integer getChangeColor() {
        return this.changeColor;
    }

    public final Float getDeltaPosition() {
        return this.deltaPosition;
    }

    public final Float getDeltaScale() {
        return this.deltaScale;
    }

    public final float getFps() {
        return this.fps;
    }

    public final Interpolator getInterpolation() {
        return this.interpolation;
    }

    public final long getInterval() {
        return this.interval;
    }

    public int hashCode() {
        int iHashCode = (this.interpolation.hashCode() + (Long.hashCode(this.interval) * 31)) * 31;
        Float f11 = this.deltaPosition;
        int iHashCode2 = (iHashCode + (f11 == null ? 0 : f11.hashCode())) * 31;
        Float f12 = this.deltaScale;
        int iHashCode3 = (iHashCode2 + (f12 == null ? 0 : f12.hashCode())) * 31;
        Integer num = this.changeColor;
        return Float.hashCode(this.fps) + ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "WiggleAnimationConfig(interval=" + this.interval + ", interpolation=" + this.interpolation + ", deltaPosition=" + this.deltaPosition + ", deltaScale=" + this.deltaScale + ", changeColor=" + this.changeColor + ", fps=" + this.fps + ")";
    }

    public WiggleAnimationConfig(long j11, Interpolator interpolation, Float f11, Float f12, Integer num, float f13) {
        AbstractC6405j.m14278f(interpolation, "interpolation");
        this.interval = j11;
        this.interpolation = interpolation;
        this.deltaPosition = f11;
        this.deltaScale = f12;
        this.changeColor = num;
        this.fps = f13;
    }

    public final List<ValueAnimator> build$sesl_visualeffect_INTERNAL_2_1_10_release(PointF initialPosition, float initialScale, int initialColor, PointF currentPosition, float currentScale, int currentColor, final HashMap<String, Function1> onUpdateListeners, final Function1 onAnimationFinish) {
        PropertyValuesHolder propertyValuesHolderMakeKeyframe$default;
        PropertyValuesHolder propertyValuesHolderMakeKeyframe$default2;
        PropertyValuesHolder propertyValuesHolderMakeKeyframe$default3;
        AbstractC6405j.m14278f(initialPosition, "initialPosition");
        AbstractC6405j.m14278f(currentPosition, "currentPosition");
        AbstractC6405j.m14278f(onUpdateListeners, "onUpdateListeners");
        AbstractC6405j.m14278f(onAnimationFinish, "onAnimationFinish");
        ValueAnimator valueAnimatorBuild$sesl_visualeffect_INTERNAL_2_1_10_release = null;
        if (this.deltaPosition != null) {
            propertyValuesHolderMakeKeyframe$default = makeKeyframe$default(this, KEY_POSITION_X, currentPosition.x, (this.deltaPosition.floatValue() * getRandf()) + initialPosition.x, 0.0f, 0.0f, 24, null);
        } else {
            propertyValuesHolderMakeKeyframe$default = null;
        }
        if (this.deltaPosition != null) {
            propertyValuesHolderMakeKeyframe$default2 = makeKeyframe$default(this, KEY_POSITION_Y, currentPosition.y, (this.deltaPosition.floatValue() * getRandf()) + initialPosition.y, 0.0f, 0.0f, 24, null);
        } else {
            propertyValuesHolderMakeKeyframe$default2 = null;
        }
        if (this.deltaScale != null) {
            propertyValuesHolderMakeKeyframe$default3 = makeKeyframe$default(this, KEY_SCALE, currentScale, (this.deltaScale.floatValue() * getRandf()) + initialScale, 0.0f, 0.0f, 24, null);
        } else {
            propertyValuesHolderMakeKeyframe$default3 = null;
        }
        final ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(propertyValuesHolderMakeKeyframe$default, propertyValuesHolderMakeKeyframe$default2, propertyValuesHolderMakeKeyframe$default3);
        valueAnimatorOfPropertyValuesHolder.setRepeatCount(0);
        valueAnimatorOfPropertyValuesHolder.setRepeatMode(1);
        valueAnimatorOfPropertyValuesHolder.setInterpolator(this.interpolation);
        valueAnimatorOfPropertyValuesHolder.setDuration(this.interval);
        final int i11 = (int) (1000000000 / this.fps);
        long j11 = i11;
        final Long[] lArr = {Long.valueOf(System.nanoTime() - j11), Long.valueOf(System.nanoTime() - j11)};
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                WiggleAnimationConfig.build$lambda$13$lambda$12(this.f18574a, lArr, i11, onUpdateListeners, valueAnimatorOfPropertyValuesHolder, valueAnimator);
            }
        });
        valueAnimatorOfPropertyValuesHolder.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig$build$xFormAnim$4$2
            private boolean cancelled;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                this.cancelled = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                if (this.cancelled) {
                    return;
                }
                onAnimationFinish.invoke((ValueAnimator) animation);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
            }
        });
        if (this.changeColor != null && onUpdateListeners.get(KEY_COLORINT) != null) {
            long j12 = this.interval;
            Interpolator interpolator = this.interpolation;
            Color colorValueOf = Color.valueOf(initialColor);
            AbstractC6405j.m14277e(colorValueOf, "valueOf(...)");
            Color colorValueOf2 = Color.valueOf(this.changeColor.intValue());
            AbstractC6405j.m14277e(colorValueOf2, "valueOf(...)");
            valueAnimatorBuild$sesl_visualeffect_INTERNAL_2_1_10_release = new AnimatableAttribute(j12, 0L, colorValueOf, colorValueOf2, interpolator, 2, -1, null, new C0901l(3, onUpdateListeners), MOCRLang.THAI, null).build$sesl_visualeffect_INTERNAL_2_1_10_release(null);
        }
        ArrayList arrayListM15771a = AbstractC7333p.m15771a(valueAnimatorOfPropertyValuesHolder);
        if (valueAnimatorBuild$sesl_visualeffect_INTERNAL_2_1_10_release != null) {
            arrayListM15771a.add(valueAnimatorBuild$sesl_visualeffect_INTERNAL_2_1_10_release);
        }
        return arrayListM15771a;
    }

    public /* synthetic */ WiggleAnimationConfig(long j11, Interpolator interpolator, Float f11, Float f12, Integer num, float f13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? Constants.WGL_INTERVAL : j11, (i11 & 2) != 0 ? new LinearInterpolator() : interpolator, (i11 & 4) != 0 ? null : f11, (i11 & 8) != 0 ? null : f12, (i11 & 16) == 0 ? num : null, (i11 & 32) != 0 ? 60.0f : f13);
    }
}
