package com.samsung.android.uikit.visualeffect;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b&\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0014\u001a\u00020\u0015H\u0017J\b\u0010\u0016\u001a\u00020\u0015H$J\b\u0010\u0017\u001a\u00020\u0015H'J\b\u0010\u0018\u001a\u00020\u0015H\u0017R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/EffectView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "<set-?>", "Lcom/samsung/android/uikit/visualeffect/EffectView$AnimationState;", "animationState", "getAnimationState", "()Lcom/samsung/android/uikit/visualeffect/EffectView$AnimationState;", "duration", "", "getDuration", "()J", "setDuration", "(J)V", "cancelAnimation", "", "initView", "reset", "startAnimation", "AnimationState", "Companion", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public abstract class EffectView extends LinearLayout {
    public static final String TAG = "EffectView";
    private AnimationState animationState;
    private long duration;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/EffectView$AnimationState;", "", "(Ljava/lang/String;I)V", "READY", "RUNNING", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
    public enum AnimationState {
        READY,
        RUNNING
    }

    public /* synthetic */ EffectView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    public void cancelAnimation() {
        Log.d("EffectView", "cancelAnimation");
        reset();
        this.animationState = AnimationState.READY;
    }

    public final AnimationState getAnimationState() {
        return this.animationState;
    }

    public final long getDuration() {
        return this.duration;
    }

    public abstract void initView();

    public abstract void reset();

    public final void setDuration(long j11) {
        this.duration = j11;
    }

    public void startAnimation() {
        Log.d("EffectView", "startAnimation");
        this.animationState = AnimationState.RUNNING;
    }

    public EffectView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.animationState = AnimationState.READY;
    }
}
