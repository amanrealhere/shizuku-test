package com.samsung.android.uikit.visualeffect;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.MultiRippleController;
import com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.MultiRippleView;
import com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.RippleAnimation;
import com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.RippleAnimationConfig;
import com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.RippleShader;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 B2\u00020\u00012\u00020\u0002:\u0002ABB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020:H\u0014J\b\u0010<\u001a\u00020:H\u0016J\b\u0010=\u001a\u00020:H\u0017J\b\u0010>\u001a\u00020?H\u0007J\b\u0010@\u001a\u00020?H\u0003R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001a\u0010\"\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001a\u0010%\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001c\"\u0004\b'\u0010\u001eR\u000e\u0010(\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R\u000e\u00102\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u001a\u00103\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006C"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/ScanningEffectView;", "Lcom/samsung/android/uikit/visualeffect/EffectView;", "Lcom/samsung/android/uikit/visualeffect/MaskingSupportedEffectView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "interpolator", "Landroid/view/animation/Interpolator;", "getInterpolator", "()Landroid/view/animation/Interpolator;", "setInterpolator", "(Landroid/view/animation/Interpolator;)V", "value", "Landroid/graphics/Path;", "maskPath", "getMaskPath", "()Landroid/graphics/Path;", "setMaskPath", "(Landroid/graphics/Path;)V", "multiRippleController", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/MultiRippleController;", "multiRippleView", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/MultiRippleView;", "rippleCenterColor", "", "getRippleCenterColor", "()I", "setRippleCenterColor", "(I)V", "rippleInnerColor", "getRippleInnerColor", "setRippleInnerColor", "rippleOuterColor", "getRippleOuterColor", "setRippleOuterColor", "sparkleColor", "getSparkleColor", "setSparkleColor", "sparkleController", "sparkleScale", "", "getSparkleScale", "()F", "setSparkleScale", "(F)V", "sparkleStrength", "getSparkleStrength", "setSparkleStrength", "sparkleView", "startPoint", "Landroid/graphics/PointF;", "getStartPoint", "()Landroid/graphics/PointF;", "setStartPoint", "(Landroid/graphics/PointF;)V", "cancelAnimation", "", "initView", "reset", "startAnimation", "startAnimationTokenized", "Lcom/samsung/android/uikit/visualeffect/ScanningEffectView$AnimationToken;", "startScanningAnimation", "AnimationToken", "Companion", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class ScanningEffectView extends EffectView implements MaskingSupportedEffectView {
    public static final String TAG = "ScanningEffectView";
    private Interpolator interpolator;
    private MultiRippleController multiRippleController;
    private MultiRippleView multiRippleView;
    private int rippleCenterColor;
    private int rippleInnerColor;
    private int rippleOuterColor;
    private int sparkleColor;
    private MultiRippleController sparkleController;
    private float sparkleScale;
    private float sparkleStrength;
    private MultiRippleView sparkleView;
    private PointF startPoint;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int COLOR_SPARKLE = Color.parseColor("#FFFFFF");
    private static final int COLOR_RIPPLE_INNER = Color.parseColor("#2275FF");
    private static final int COLOR_RIPPLE_CENTER = Color.parseColor("#23C492");
    private static final int COLOR_RIPPLE_OUTER = Color.parseColor("#2275FF");

    @Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\r\u00102\u001a\u000203H\u0000¢\u0006\u0002\b4J\u0006\u00105\u001a\u000206J\u000e\u00107\u001a\u0002032\u0006\u00108\u001a\u00020\u0006J\b\u00109\u001a\u000203H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00160\bj\b\u0012\u0004\u0012\u00020\u0016`\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR$\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\u001b\u0010\u0014R$\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010$\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\u001c\u0010'\u001a\u0004\u0018\u00010\u0016X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010-\u001a\u00020,2\u0006\u0010\u000f\u001a\u00020,8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006:"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/ScanningEffectView$AnimationToken;", "", "()V", "expireCount", "", "onExpiredRunnable", "Ljava/lang/Runnable;", "rippleAnimations", "Ljava/util/ArrayList;", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleAnimation;", "Lkotlin/collections/ArrayList;", "getRippleAnimations$VisualEffect_0_0_10_release", "()Ljava/util/ArrayList;", "setRippleAnimations$VisualEffect_0_0_10_release", "(Ljava/util/ArrayList;)V", "value", "rippleCenterColor", "getRippleCenterColor", "()I", "setRippleCenterColor", "(I)V", "rippleConfigs", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleAnimationConfig;", "getRippleConfigs$VisualEffect_0_0_10_release", "setRippleConfigs$VisualEffect_0_0_10_release", "rippleInnerColor", "getRippleInnerColor", "setRippleInnerColor", "rippleOuterColor", "getRippleOuterColor", "setRippleOuterColor", "sparkleAnimation", "getSparkleAnimation$VisualEffect_0_0_10_release", "()Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleAnimation;", "setSparkleAnimation$VisualEffect_0_0_10_release", "(Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleAnimation;)V", "sparkleColor", "getSparkleColor", "setSparkleColor", "sparkleConfig", "getSparkleConfig$VisualEffect_0_0_10_release", "()Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleAnimationConfig;", "setSparkleConfig$VisualEffect_0_0_10_release", "(Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleAnimationConfig;)V", "", "sparkleStrength", "getSparkleStrength", "()F", "setSparkleStrength", "(F)V", "countExpired", "", "countExpired$VisualEffect_0_0_10_release", "isExpired", "", "setOnExpired", "runnable", "updateConfigs", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
    public static final class AnimationToken {
        private int expireCount;
        private Runnable onExpiredRunnable;
        private ArrayList<RippleAnimation> rippleAnimations = new ArrayList<>();
        private ArrayList<RippleAnimationConfig> rippleConfigs = new ArrayList<>();
        private RippleAnimation sparkleAnimation;
        private RippleAnimationConfig sparkleConfig;

        public final void countExpired$VisualEffect_0_0_10_release() {
            Runnable runnable;
            this.expireCount++;
            if (!isExpired() || (runnable = this.onExpiredRunnable) == null) {
                return;
            }
            runnable.run();
        }

        public final ArrayList<RippleAnimation> getRippleAnimations$VisualEffect_0_0_10_release() {
            return this.rippleAnimations;
        }

        public final int getRippleCenterColor() {
            return this.rippleConfigs.get(2).getColor();
        }

        public final ArrayList<RippleAnimationConfig> getRippleConfigs$VisualEffect_0_0_10_release() {
            return this.rippleConfigs;
        }

        public final int getRippleInnerColor() {
            return this.rippleConfigs.get(1).getColor();
        }

        public final int getRippleOuterColor() {
            return this.rippleConfigs.get(0).getColor();
        }

        /* JADX INFO: renamed from: getSparkleAnimation$VisualEffect_0_0_10_release, reason: from getter */
        public final RippleAnimation getSparkleAnimation() {
            return this.sparkleAnimation;
        }

        public final int getSparkleColor() {
            RippleAnimationConfig rippleAnimationConfig = this.sparkleConfig;
            if (rippleAnimationConfig != null) {
                return rippleAnimationConfig.getSparkleColor();
            }
            return 0;
        }

        /* JADX INFO: renamed from: getSparkleConfig$VisualEffect_0_0_10_release, reason: from getter */
        public final RippleAnimationConfig getSparkleConfig() {
            return this.sparkleConfig;
        }

        public final float getSparkleStrength() {
            RippleAnimationConfig rippleAnimationConfig = this.sparkleConfig;
            if (rippleAnimationConfig != null) {
                return rippleAnimationConfig.getSparkleStrength();
            }
            return 0.0f;
        }

        public final boolean isExpired() {
            return this.expireCount >= this.rippleConfigs.size() + 1;
        }

        public final void setOnExpired(Runnable runnable) {
            AbstractC6405j.m14278f(runnable, "runnable");
            this.onExpiredRunnable = runnable;
        }

        public final void setRippleAnimations$VisualEffect_0_0_10_release(ArrayList<RippleAnimation> arrayList) {
            AbstractC6405j.m14278f(arrayList, "<set-?>");
            this.rippleAnimations = arrayList;
        }

        public final void setRippleCenterColor(int i11) {
            this.rippleConfigs.get(2).setColor(i11);
        }

        public final void setRippleConfigs$VisualEffect_0_0_10_release(ArrayList<RippleAnimationConfig> arrayList) {
            AbstractC6405j.m14278f(arrayList, "<set-?>");
            this.rippleConfigs = arrayList;
        }

        public final void setRippleInnerColor(int i11) {
            this.rippleConfigs.get(1).setColor(i11);
        }

        public final void setRippleOuterColor(int i11) {
            this.rippleConfigs.get(0).setColor(i11);
        }

        public final void setSparkleAnimation$VisualEffect_0_0_10_release(RippleAnimation rippleAnimation) {
            this.sparkleAnimation = rippleAnimation;
        }

        public final void setSparkleColor(int i11) {
            RippleAnimationConfig rippleAnimationConfig = this.sparkleConfig;
            if (rippleAnimationConfig == null) {
                return;
            }
            rippleAnimationConfig.setSparkleColor(i11);
        }

        public final void setSparkleConfig$VisualEffect_0_0_10_release(RippleAnimationConfig rippleAnimationConfig) {
            this.sparkleConfig = rippleAnimationConfig;
        }

        public final void setSparkleStrength(float f11) {
            RippleAnimationConfig rippleAnimationConfig = this.sparkleConfig;
            if (rippleAnimationConfig == null) {
                return;
            }
            rippleAnimationConfig.setSparkleStrength(f11);
        }

        public final void updateConfigs() {
            if (isExpired()) {
                Log.w("ScanningEffectView", "updateConfigs called but the token is already expired. ");
                return;
            }
            RippleAnimation rippleAnimation = this.sparkleAnimation;
            if (rippleAnimation != null) {
                rippleAnimation.updateConfigs();
            }
            Iterator<T> it = this.rippleAnimations.iterator();
            while (it.hasNext()) {
                ((RippleAnimation) it.next()).updateConfigs();
            }
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/ScanningEffectView$Companion;", "", "()V", "COLOR_RIPPLE_CENTER", "", "getCOLOR_RIPPLE_CENTER", "()I", "COLOR_RIPPLE_INNER", "getCOLOR_RIPPLE_INNER", "COLOR_RIPPLE_OUTER", "getCOLOR_RIPPLE_OUTER", "COLOR_SPARKLE", "getCOLOR_SPARKLE", "TAG", "", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getCOLOR_RIPPLE_CENTER() {
            return ScanningEffectView.COLOR_RIPPLE_CENTER;
        }

        public final int getCOLOR_RIPPLE_INNER() {
            return ScanningEffectView.COLOR_RIPPLE_INNER;
        }

        public final int getCOLOR_RIPPLE_OUTER() {
            return ScanningEffectView.COLOR_RIPPLE_OUTER;
        }

        public final int getCOLOR_SPARKLE() {
            return ScanningEffectView.COLOR_SPARKLE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanningEffectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
        this.startPoint = new PointF(0.0f, 0.0f);
        this.interpolator = new PathInterpolator(0.22f, 0.5f, 0.0f, 1.0f);
        this.sparkleStrength = 0.6f;
        this.sparkleScale = 1.0f;
        this.sparkleColor = COLOR_SPARKLE;
        this.rippleInnerColor = COLOR_RIPPLE_INNER;
        this.rippleCenterColor = COLOR_RIPPLE_CENTER;
        this.rippleOuterColor = COLOR_RIPPLE_OUTER;
        LayoutInflater.from(context).inflate(C3182R.layout.scanning_effect_view, this);
        initView();
        setDuration(2000L);
    }

    private final AnimationToken startScanningAnimation() {
        int width = getWidth();
        int height = getHeight();
        if (width < height) {
            width = height;
        }
        float f11 = getContext().getResources().getDisplayMetrics().density * 1.0f;
        final AnimationToken animationToken = new AnimationToken();
        MultiRippleController multiRippleController = this.multiRippleController;
        if (multiRippleController == null) {
            AbstractC6405j.m14283k("multiRippleController");
            throw null;
        }
        long duration = getDuration();
        PointF pointF = this.startPoint;
        float f12 = width;
        RippleAnimationConfig rippleAnimationConfig = new RippleAnimationConfig(duration, pointF.x, pointF.y, 0.0f, 0.0f, this.sparkleScale, 1.4284f * f12 * 1.25f, f12 * 1.785f, f11, this.rippleOuterColor, Color.parseColor("#FFFFFF"), 100, 0.0f, new RippleShader.FadeParams(0.0f, 0.1f, 0.55f, 1.0f), new RippleShader.FadeParams(0.0f, 0.0f, 0.0f, 0.8f), new RippleShader.FadeParams(0.0f, 0.0f, 0.0f, 0.8f), false, false, this.interpolator);
        animationToken.getRippleConfigs$VisualEffect_0_0_10_release().add(rippleAnimationConfig);
        RippleAnimation rippleAnimation = new RippleAnimation(rippleAnimationConfig);
        animationToken.getRippleAnimations$VisualEffect_0_0_10_release().add(rippleAnimation);
        final int i11 = 0;
        multiRippleController.play(rippleAnimation, new Runnable() { // from class: com.samsung.android.uikit.visualeffect.b
            @Override // java.lang.Runnable
            public final void run() {
                int i12 = i11;
                ScanningEffectView.AnimationToken animationToken2 = animationToken;
                switch (i12) {
                    case 0:
                        ScanningEffectView.startScanningAnimation$lambda$2(animationToken2);
                        break;
                    case 1:
                        ScanningEffectView.startScanningAnimation$lambda$5(animationToken2);
                        break;
                    default:
                        ScanningEffectView.startScanningAnimation$lambda$8(animationToken2);
                        break;
                }
            }
        });
        MultiRippleController multiRippleController2 = this.multiRippleController;
        if (multiRippleController2 == null) {
            AbstractC6405j.m14283k("multiRippleController");
            throw null;
        }
        long duration2 = getDuration();
        PointF pointF2 = this.startPoint;
        float f13 = 1.162f * f12 * 1.25f;
        float f14 = f12 * 1.4525f;
        RippleAnimationConfig rippleAnimationConfig2 = new RippleAnimationConfig(duration2, pointF2.x, pointF2.y, 0.0f, 0.0f, this.sparkleScale, f13, f14, getContext().getResources().getDisplayMetrics().density * 1.0f, this.rippleCenterColor, Color.parseColor("#FFFFFF"), 100, 0.0f, new RippleShader.FadeParams(0.0f, 0.1f, 0.55f, 1.0f), new RippleShader.FadeParams(0.0f, 0.0f, 0.0f, 0.8f), new RippleShader.FadeParams(0.0f, 0.0f, 0.0f, 0.8f), false, false, this.interpolator);
        animationToken.getRippleConfigs$VisualEffect_0_0_10_release().add(rippleAnimationConfig2);
        RippleAnimation rippleAnimation2 = new RippleAnimation(rippleAnimationConfig2);
        animationToken.getRippleAnimations$VisualEffect_0_0_10_release().add(rippleAnimation2);
        final int i12 = 1;
        multiRippleController2.play(rippleAnimation2, new Runnable() { // from class: com.samsung.android.uikit.visualeffect.b
            @Override // java.lang.Runnable
            public final void run() {
                int i13 = i12;
                ScanningEffectView.AnimationToken animationToken2 = animationToken;
                switch (i13) {
                    case 0:
                        ScanningEffectView.startScanningAnimation$lambda$2(animationToken2);
                        break;
                    case 1:
                        ScanningEffectView.startScanningAnimation$lambda$5(animationToken2);
                        break;
                    default:
                        ScanningEffectView.startScanningAnimation$lambda$8(animationToken2);
                        break;
                }
            }
        });
        MultiRippleController multiRippleController3 = this.sparkleController;
        if (multiRippleController3 == null) {
            AbstractC6405j.m14283k("sparkleController");
            throw null;
        }
        long duration3 = getDuration();
        PointF pointF3 = this.startPoint;
        RippleAnimationConfig rippleAnimationConfig3 = new RippleAnimationConfig(duration3, pointF3.x, pointF3.y, 0.0f, 0.0f, this.sparkleScale, f13, f14, getContext().getResources().getDisplayMetrics().density * 1.2f, Color.parseColor("#FFFFFF"), this.sparkleColor, 0, this.sparkleStrength, null, null, null, false, false, this.interpolator);
        animationToken.setSparkleConfig$VisualEffect_0_0_10_release(rippleAnimationConfig3);
        RippleAnimation rippleAnimation3 = new RippleAnimation(rippleAnimationConfig3);
        animationToken.setSparkleAnimation$VisualEffect_0_0_10_release(rippleAnimation3);
        final int i13 = 2;
        multiRippleController3.play(rippleAnimation3, new Runnable() { // from class: com.samsung.android.uikit.visualeffect.b
            @Override // java.lang.Runnable
            public final void run() {
                int i14 = i13;
                ScanningEffectView.AnimationToken animationToken2 = animationToken;
                switch (i14) {
                    case 0:
                        ScanningEffectView.startScanningAnimation$lambda$2(animationToken2);
                        break;
                    case 1:
                        ScanningEffectView.startScanningAnimation$lambda$5(animationToken2);
                        break;
                    default:
                        ScanningEffectView.startScanningAnimation$lambda$8(animationToken2);
                        break;
                }
            }
        });
        return animationToken;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startScanningAnimation$lambda$2(AnimationToken token) {
        AbstractC6405j.m14278f(token, "$token");
        token.countExpired$VisualEffect_0_0_10_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startScanningAnimation$lambda$5(AnimationToken token) {
        AbstractC6405j.m14278f(token, "$token");
        token.countExpired$VisualEffect_0_0_10_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startScanningAnimation$lambda$8(AnimationToken token) {
        AbstractC6405j.m14278f(token, "$token");
        token.countExpired$VisualEffect_0_0_10_release();
    }

    @Override // com.samsung.android.uikit.visualeffect.EffectView
    public void cancelAnimation() {
        super.cancelAnimation();
    }

    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    @Override // com.samsung.android.uikit.visualeffect.MaskingSupportedEffectView
    public Path getMaskPath() {
        MultiRippleView multiRippleView = this.sparkleView;
        if (multiRippleView != null) {
            return multiRippleView.getMaskPath();
        }
        AbstractC6405j.m14283k("sparkleView");
        throw null;
    }

    public final int getRippleCenterColor() {
        return this.rippleCenterColor;
    }

    public final int getRippleInnerColor() {
        return this.rippleInnerColor;
    }

    public final int getRippleOuterColor() {
        return this.rippleOuterColor;
    }

    public final int getSparkleColor() {
        return this.sparkleColor;
    }

    public final float getSparkleScale() {
        return this.sparkleScale;
    }

    public final float getSparkleStrength() {
        return this.sparkleStrength;
    }

    public final PointF getStartPoint() {
        return this.startPoint;
    }

    @Override // com.samsung.android.uikit.visualeffect.EffectView
    public void initView() {
        View viewFindViewById = findViewById(C3182R.id.ripple_view);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(R.id.ripple_view)");
        this.multiRippleView = (MultiRippleView) viewFindViewById;
        MultiRippleView multiRippleView = this.multiRippleView;
        if (multiRippleView == null) {
            AbstractC6405j.m14283k("multiRippleView");
            throw null;
        }
        this.multiRippleController = new MultiRippleController(multiRippleView);
        View viewFindViewById2 = findViewById(C3182R.id.sparkle_view);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(R.id.sparkle_view)");
        this.sparkleView = (MultiRippleView) viewFindViewById2;
        MultiRippleView multiRippleView2 = this.sparkleView;
        if (multiRippleView2 != null) {
            this.sparkleController = new MultiRippleController(multiRippleView2);
        } else {
            AbstractC6405j.m14283k("sparkleView");
            throw null;
        }
    }

    @Override // com.samsung.android.uikit.visualeffect.EffectView
    public void reset() {
    }

    public final void setInterpolator(Interpolator interpolator) {
        AbstractC6405j.m14278f(interpolator, "<set-?>");
        this.interpolator = interpolator;
    }

    @Override // com.samsung.android.uikit.visualeffect.MaskingSupportedEffectView
    public void setMaskPath(Path path) {
        MultiRippleView multiRippleView = this.sparkleView;
        if (multiRippleView == null) {
            AbstractC6405j.m14283k("sparkleView");
            throw null;
        }
        multiRippleView.setMaskPath(path);
        MultiRippleView multiRippleView2 = this.multiRippleView;
        if (multiRippleView2 != null) {
            multiRippleView2.setMaskPath(path);
        } else {
            AbstractC6405j.m14283k("multiRippleView");
            throw null;
        }
    }

    public final void setRippleCenterColor(int i11) {
        this.rippleCenterColor = i11;
    }

    public final void setRippleInnerColor(int i11) {
        this.rippleInnerColor = i11;
    }

    public final void setRippleOuterColor(int i11) {
        this.rippleOuterColor = i11;
    }

    public final void setSparkleColor(int i11) {
        this.sparkleColor = i11;
    }

    public final void setSparkleScale(float f11) {
        this.sparkleScale = f11;
    }

    public final void setSparkleStrength(float f11) {
        this.sparkleStrength = f11;
    }

    public final void setStartPoint(PointF pointF) {
        AbstractC6405j.m14278f(pointF, "<set-?>");
        this.startPoint = pointF;
    }

    @Override // com.samsung.android.uikit.visualeffect.EffectView
    public void startAnimation() {
        super.startAnimation();
        startScanningAnimation();
    }

    public final AnimationToken startAnimationTokenized() {
        super.startAnimation();
        return startScanningAnimation();
    }
}
