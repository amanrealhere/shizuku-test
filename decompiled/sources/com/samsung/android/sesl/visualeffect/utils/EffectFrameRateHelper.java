package com.samsung.android.sesl.visualeffect.utils;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.util.Log;
import com.samsung.android.feature.SemFloatingFeature;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/utils/EffectFrameRateHelper;", "", "<init>", "()V", "Companion", "FrameRateAnimatorUpdateListener", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class EffectFrameRateHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "EffectFrameRateHelper";
    private static Boolean sHasDynamicFrameRate;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\b¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/utils/EffectFrameRateHelper$Companion;", "", "<init>", "()V", "TAG", "", "sHasDynamicFrameRate", "", "Ljava/lang/Boolean;", "isViewFrameRateUpdateAvailable", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isViewFrameRateUpdateAvailable() {
            if (EffectFrameRateHelper.sHasDynamicFrameRate != null) {
                Boolean bool = EffectFrameRateHelper.sHasDynamicFrameRate;
                AbstractC6405j.m14276d(bool, "null cannot be cast to non-null type kotlin.Boolean");
                return bool.booleanValue();
            }
            EffectFrameRateHelper.sHasDynamicFrameRate = Boolean.valueOf(AbstractC6405j.m14274b(SemFloatingFeature.getInstance().getString("SEC_FLOATING_FEATURE_LCD_CONFIG_HFR_MODE"), "4"));
            Log.i(EffectFrameRateHelper.TAG, "hasDynamicFrameRate : " + EffectFrameRateHelper.sHasDynamicFrameRate);
            Boolean bool2 = EffectFrameRateHelper.sHasDynamicFrameRate;
            AbstractC6405j.m14276d(bool2, "null cannot be cast to non-null type kotlin.Boolean");
            return bool2.booleanValue();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0010R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR*\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00028\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/utils/EffectFrameRateHelper$FrameRateAnimatorUpdateListener;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "", "frameRate", "Lkotlin/Function1;", "Landroid/animation/ValueAnimator;", "", "updateListener", "<init>", "(FLkotlin/jvm/functions/Function1;)V", "animation", "", "force", "update", "(Landroid/animation/ValueAnimator;Z)V", "addAnimationStateChangeListener", "(Landroid/animation/ValueAnimator;)V", "onAnimationUpdate", "Lkotlin/jvm/functions/Function1;", "Ljava/lang/ref/WeakReference;", "refAnimator", "Ljava/lang/ref/WeakReference;", "", "durationMsByFps", "J", "lastUpdateTime", "Ljava/lang/Long;", "value", "requestedFrameRate", "F", "getRequestedFrameRate", "()F", "setRequestedFrameRate", "(F)V", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static class FrameRateAnimatorUpdateListener implements ValueAnimator.AnimatorUpdateListener {
        private long durationMsByFps;
        private Long lastUpdateTime;
        private WeakReference<ValueAnimator> refAnimator;
        private float requestedFrameRate;
        private final Function1 updateListener;

        public FrameRateAnimatorUpdateListener(float f11, Function1 updateListener) {
            AbstractC6405j.m14278f(updateListener, "updateListener");
            this.updateListener = updateListener;
            this.refAnimator = new WeakReference<>(null);
            this.durationMsByFps = (long) (1000 / f11);
            this.requestedFrameRate = f11;
        }

        private final void addAnimationStateChangeListener(final ValueAnimator valueAnimator) {
            valueAnimator.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.sesl.visualeffect.utils.EffectFrameRateHelper$FrameRateAnimatorUpdateListener$addAnimationStateChangeListener$$inlined$addListener$default$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    final EffectFrameRateHelper.FrameRateAnimatorUpdateListener frameRateAnimatorUpdateListener = this.this$0;
                    final ValueAnimator valueAnimator2 = valueAnimator;
                    new Animator.AnimatorListener() { // from class: com.samsung.android.sesl.visualeffect.utils.EffectFrameRateHelper$FrameRateAnimatorUpdateListener$addAnimationStateChangeListener$1$1
                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animation) {
                            AbstractC6405j.m14278f(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animation) {
                            AbstractC6405j.m14278f(animation, "animation");
                            frameRateAnimatorUpdateListener.update(valueAnimator2, true);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationRepeat(Animator animation) {
                            AbstractC6405j.m14278f(animation, "animation");
                            frameRateAnimatorUpdateListener.update(valueAnimator2, true);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animation) {
                            AbstractC6405j.m14278f(animation, "animation");
                            frameRateAnimatorUpdateListener.update(valueAnimator2, true);
                        }
                    };
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void update(ValueAnimator animation, boolean force) {
            if (this.lastUpdateTime == null) {
                this.lastUpdateTime = Long.valueOf(SystemClock.elapsedRealtime());
            }
            Long l11 = this.lastUpdateTime;
            if (l11 != null) {
                long jLongValue = l11.longValue();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (force || jElapsedRealtime - jLongValue >= this.durationMsByFps) {
                    this.updateListener.invoke(animation);
                    this.lastUpdateTime = Long.valueOf(jElapsedRealtime);
                }
            }
        }

        public static /* synthetic */ void update$default(FrameRateAnimatorUpdateListener frameRateAnimatorUpdateListener, ValueAnimator valueAnimator, boolean z9, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
            }
            if ((i11 & 2) != 0) {
                z9 = false;
            }
            frameRateAnimatorUpdateListener.update(valueAnimator, z9);
        }

        public final float getRequestedFrameRate() {
            return this.requestedFrameRate;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            AbstractC6405j.m14278f(animation, "animation");
            if (this.refAnimator.get() == null) {
                this.refAnimator = new WeakReference<>(animation);
                addAnimationStateChangeListener(animation);
            }
            update$default(this, animation, false, 2, null);
        }

        public final void setRequestedFrameRate(float f11) {
            this.requestedFrameRate = f11;
            this.durationMsByFps = (long) (1000 / f11);
        }

        public /* synthetic */ FrameRateAnimatorUpdateListener(float f11, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 60.0f : f11, function1);
        }
    }
}
