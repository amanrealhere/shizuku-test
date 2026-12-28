package com.samsung.android.app.smartcapture.aiassist.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.C0332s;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001:\u0001'B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u000b\u0010\u0012R\"\u0010\u0017\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010 \u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\fR\"\u0010$\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010\fR\"\u0010%\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0016\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001a¨\u0006("}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/GuideTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "endY", "", "setMovePositionYAnimator", "(F)V", "Landroid/animation/ValueAnimator;", "a", "Landroid/animation/ValueAnimator;", "getMovePositionYAnimator", "()Landroid/animation/ValueAnimator;", "(Landroid/animation/ValueAnimator;)V", "movePositionYAnimator", "", "b", "Z", "isAbleToMoveFlexMode", "()Z", "setAbleToMoveFlexMode", "(Z)V", "c", "F", "getFlatModePositionY", "()F", "setFlatModePositionY", "flatModePositionY", "d", "getFlexModePositionY", "setFlexModePositionY", "flexModePositionY", "isFlexMode", "setFlexMode", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GuideTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f12700e = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ValueAnimator movePositionYAnimator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isAbleToMoveFlexMode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public float flatModePositionY;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public float flexModePositionY;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/GuideTextView$Companion;", "", "<init>", "()V", "DURATION_TRANSACT_FOLDING_MODE_ANIMATION_DURATION", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GuideTextView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX INFO: renamed from: d */
    public final void m6141d(boolean z9) {
        if (this.isAbleToMoveFlexMode) {
            setMovePositionYAnimator(z9 ? this.flexModePositionY : this.flatModePositionY);
        }
    }

    public final float getFlatModePositionY() {
        return this.flatModePositionY;
    }

    public final float getFlexModePositionY() {
        return this.flexModePositionY;
    }

    public final ValueAnimator getMovePositionYAnimator() {
        return this.movePositionYAnimator;
    }

    public final void setAbleToMoveFlexMode(boolean z9) {
        this.isAbleToMoveFlexMode = z9;
    }

    public final void setFlatModePositionY(float f11) {
        this.flatModePositionY = f11;
    }

    public final void setFlexMode(boolean z9) {
    }

    public final void setFlexModePositionY(float f11) {
        this.flexModePositionY = f11;
    }

    public final void setMovePositionYAnimator(ValueAnimator valueAnimator) {
        this.movePositionYAnimator = valueAnimator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.flatModePositionY = Float.MIN_VALUE;
        this.flexModePositionY = Float.MIN_VALUE;
    }

    private final void setMovePositionYAnimator(float endY) {
        float y6 = getY();
        ValueAnimator valueAnimator = this.movePositionYAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(y6, endY);
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(250L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new C0332s(11, this));
        } else {
            valueAnimatorOfFloat = null;
        }
        this.movePositionYAnimator = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.start();
        }
    }

    public /* synthetic */ GuideTextView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
