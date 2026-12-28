package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p163g0.C4946c;
import p315n4.C7476g;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/AnimationFactory;", "", "<init>", "()V", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class AnimationFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007JM\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/AnimationFactory$Companion;", "", "<init>", "()V", "createSpringAnimation", "Landroidx/dynamicanimation/animation/SpringAnimation;", "listener", "Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationUpdateListener;", "createAnimation", "Landroid/animation/ValueAnimator;", "type", "Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/AnimationFactory$Companion$AnimationType;", "updateListener", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "onStart", "Ljava/lang/Runnable;", "onEnd", "onCancel", "customDuration", "", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/AnimationFactory$Companion$AnimationType;Landroid/animation/ValueAnimator$AnimatorUpdateListener;Ljava/lang/Runnable;Ljava/lang/Runnable;Ljava/lang/Runnable;Ljava/lang/Long;)Landroid/animation/ValueAnimator;", "AnimationType", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/AnimationFactory$Companion$AnimationType;", "", "duration", "", "interpolator", "Landroid/view/animation/Interpolator;", "from", "", "to", "<init>", "(Ljava/lang/String;IJLandroid/view/animation/Interpolator;FF)V", "getDuration", "()J", "getInterpolator", "()Landroid/view/animation/Interpolator;", "getFrom", "()F", "getTo", "SHOW_SIZE_PHASE_1", "SHOW_SIZE_PHASE_2", "SHOW_LUMINANCE", "SHOW_LUMINANCE_LONG", "HIDE_LUMINANCE", "HIDE_LUMINANCE_LONG", "SHOW_SIZE_NOW_BAR_PHASE_1", "SHOW_SIZE_NOW_BAR_PHASE_2", "HIDE_SIZE_NOW_BAR", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public enum AnimationType {
            SHOW_SIZE_PHASE_1(800, new PathInterpolator(0.22f, 0.35f, 0.35f, 1.0f), 0.0f, 1.25f),
            SHOW_SIZE_PHASE_2(850, new PathInterpolator(0.33f, 0.0f, 0.4f, 1.0f), 1.25f, 1.0f),
            SHOW_LUMINANCE(200, new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f), 0.0f, 1.0f),
            SHOW_LUMINANCE_LONG(1000, new PathInterpolator(0.33f, 0.0f, 0.4f, 1.0f), 0.0f, 1.0f),
            HIDE_LUMINANCE(200, new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f), 1.0f, 0.0f),
            HIDE_LUMINANCE_LONG(1000, new PathInterpolator(0.33f, 0.0f, 0.4f, 1.0f), 1.0f, 0.0f),
            SHOW_SIZE_NOW_BAR_PHASE_1(800, new PathInterpolator(0.22f, 0.35f, 0.35f, 1.0f), 0.0f, 1.25f),
            SHOW_SIZE_NOW_BAR_PHASE_2(850, new PathInterpolator(0.33f, 0.0f, 0.4f, 1.0f), 1.25f, 1.0f),
            HIDE_SIZE_NOW_BAR(850, new PathInterpolator(0.33f, 0.0f, 0.4f, 1.0f), 1.25f, 0.45f);

            private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
            private final long duration;
            private final float from;
            private final Interpolator interpolator;
            private final float to;

            AnimationType(long j11, Interpolator interpolator, float f11, float f12) {
                this.duration = j11;
                this.interpolator = interpolator;
                this.from = f11;
                this.to = f12;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public final long getDuration() {
                return this.duration;
            }

            public final float getFrom() {
                return this.from;
            }

            public final Interpolator getInterpolator() {
                return this.interpolator;
            }

            public final float getTo() {
                return this.to;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ValueAnimator createAnimation$default(Companion companion, AnimationType animationType, ValueAnimator.AnimatorUpdateListener animatorUpdateListener, Runnable runnable, Runnable runnable2, Runnable runnable3, Long l11, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                runnable = null;
            }
            if ((i11 & 8) != 0) {
                runnable2 = null;
            }
            if ((i11 & 16) != 0) {
                runnable3 = null;
            }
            if ((i11 & 32) != 0) {
                l11 = null;
            }
            return companion.createAnimation(animationType, animatorUpdateListener, runnable, runnable2, runnable3, l11);
        }

        public final ValueAnimator createAnimation(AnimationType type, ValueAnimator.AnimatorUpdateListener updateListener, Runnable onStart, Runnable onEnd, Runnable onCancel, Long customDuration) {
            AbstractC6405j.m14278f(type, "type");
            AbstractC6405j.m14278f(updateListener, "updateListener");
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(type.getFrom(), type.getTo());
            Handler handler = new Handler(Looper.getMainLooper());
            valueAnimatorOfFloat.setDuration(customDuration != null ? customDuration.longValue() : type.getDuration());
            valueAnimatorOfFloat.setInterpolator(type.getInterpolator());
            valueAnimatorOfFloat.addUpdateListener(updateListener);
            valueAnimatorOfFloat.addListener(new AnimationFactory$Companion$createAnimation$1$1(handler, onStart, onEnd, onCancel));
            return valueAnimatorOfFloat;
        }

        public final SpringAnimation createSpringAnimation(DynamicAnimation.OnAnimationUpdateListener listener) {
            AbstractC6405j.m14278f(listener, "listener");
            C4946c c4946c = new C4946c(false);
            c4946c.f23460b = 1.0f;
            SpringAnimation springAnimation = new SpringAnimation(c4946c);
            C7476g c7476g = new C7476g(100.0f);
            c7476g.m16001a(1.0f);
            c7476g.m16002b(361.0f);
            springAnimation.m1235b(listener);
            springAnimation.f1774u = c7476g;
            return springAnimation;
        }

        private Companion() {
        }
    }
}
