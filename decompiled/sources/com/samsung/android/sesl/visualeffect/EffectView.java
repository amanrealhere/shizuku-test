package com.samsung.android.sesl.visualeffect;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.LinearLayout;
import androidx.fragment.app.C0436e0;
import com.samsung.android.sesl.visualeffect.utils.EffectFrameRateHelper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b&\u0018\u0000 ,2\u00020\u0001:\u0003,-.B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0018H\u0002J\b\u0010(\u001a\u00020%H$J\b\u0010)\u001a\u00020%H\u0017J\b\u0010*\u001a\u00020%H\u0017J\b\u0010+\u001a\u00020%H&R$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010'\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/EffectView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "Lcom/samsung/android/sesl/visualeffect/EffectView$FrameRateCategory;", "frameRatePolicy", "getFrameRatePolicy", "()Lcom/samsung/android/sesl/visualeffect/EffectView$FrameRateCategory;", "setFrameRatePolicy", "(Lcom/samsung/android/sesl/visualeffect/EffectView$FrameRateCategory;)V", "requestedEffectFrameRate", "", "getRequestedEffectFrameRate$sesl_visualeffect_INTERNAL_2_1_10_release", "()Ljava/lang/Float;", "setRequestedEffectFrameRate$sesl_visualeffect_INTERNAL_2_1_10_release", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "Lcom/samsung/android/sesl/visualeffect/EffectView$AnimationState;", "animationState", "getAnimationState", "()Lcom/samsung/android/sesl/visualeffect/EffectView$AnimationState;", "setAnimationState", "(Lcom/samsung/android/sesl/visualeffect/EffectView$AnimationState;)V", "duration", "", "getDuration", "()J", "setDuration", "(J)V", "updateEffectFrameRateByState", "", "state", "initialFrameRate", "initView", "startAnimation", "cancelAnimation", "reset", "Companion", "AnimationState", "FrameRateCategory", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class EffectView extends LinearLayout {
    public static final String TAG = "EffectView";
    private AnimationState animationState;
    private long duration;
    private FrameRateCategory frameRatePolicy;
    private final float initialFrameRate;
    private Float requestedEffectFrameRate;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/EffectView$AnimationState;", "", "<init>", "(Ljava/lang/String;I)V", "READY", "RUNNING", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum AnimationState {
        READY,
        RUNNING;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/EffectView$FrameRateCategory;", "", "<init>", "(Ljava/lang/String;I)V", "LOW", "NORMAL", "HIGH", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum FrameRateCategory {
        LOW,
        NORMAL,
        HIGH;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FrameRateCategory.values().length];
            try {
                iArr[FrameRateCategory.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FrameRateCategory.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FrameRateCategory.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AnimationState.values().length];
            try {
                iArr2[AnimationState.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AnimationState.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public /* synthetic */ EffectView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    private final void setAnimationState(AnimationState animationState) {
        this.animationState = animationState;
        updateEffectFrameRateByState(animationState);
    }

    private final void updateEffectFrameRateByState(AnimationState state) {
        Float f11 = this.requestedEffectFrameRate;
        if (f11 != null) {
            float fFloatValue = f11.floatValue();
            if (EffectFrameRateHelper.INSTANCE.isViewFrameRateUpdateAvailable()) {
                int i11 = WhenMappings.$EnumSwitchMapping$1[state.ordinal()];
                if (i11 == 1) {
                    fFloatValue = this.initialFrameRate;
                } else if (i11 != 2) {
                    throw new C0436e0(7);
                }
                setRequestedFrameRate(fFloatValue);
            }
        }
    }

    public void cancelAnimation() {
        Log.d("EffectView", "cancelAnimation");
        reset();
        setAnimationState(AnimationState.READY);
    }

    public final AnimationState getAnimationState() {
        return this.animationState;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final FrameRateCategory getFrameRatePolicy() {
        return this.frameRatePolicy;
    }

    /* JADX INFO: renamed from: getRequestedEffectFrameRate$sesl_visualeffect_INTERNAL_2_1_10_release, reason: from getter */
    public final Float getRequestedEffectFrameRate() {
        return this.requestedEffectFrameRate;
    }

    public abstract void initView();

    public abstract void reset();

    public final void setDuration(long j11) {
        this.duration = j11;
    }

    public final void setFrameRatePolicy(FrameRateCategory value) {
        Float fValueOf;
        AbstractC6405j.m14278f(value, "value");
        this.frameRatePolicy = value;
        int i11 = WhenMappings.$EnumSwitchMapping$0[value.ordinal()];
        if (i11 == 1) {
            fValueOf = Float.valueOf(30.0f);
        } else if (i11 == 2) {
            fValueOf = Float.valueOf(60.0f);
        } else {
            if (i11 != 3) {
                throw new C0436e0(7);
            }
            fValueOf = null;
        }
        this.requestedEffectFrameRate = fValueOf;
    }

    /* JADX INFO: renamed from: setRequestedEffectFrameRate$sesl_visualeffect_INTERNAL_2_1_10_release */
    public final void m9316x4c213c76(Float f11) {
        this.requestedEffectFrameRate = f11;
    }

    public void startAnimation() {
        Log.d("EffectView", "startAnimation");
        setAnimationState(AnimationState.RUNNING);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.frameRatePolicy = FrameRateCategory.NORMAL;
        this.requestedEffectFrameRate = Float.valueOf(60.0f);
        this.animationState = AnimationState.READY;
        this.initialFrameRate = getRequestedFrameRate();
    }
}
