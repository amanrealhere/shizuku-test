package com.samsung.android.app.smartcapture.aiassist.view;

import android.content.Context;
import android.graphics.Insets;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.view.TaskBarUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import p083d4.C3905q0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/CapsuleScrollView;", "Landroid/widget/HorizontalScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getLeftFadingEdgeStrength", "()F", "getRightFadingEdgeStrength", "", "getClipChildren", "()Z", "Landroid/widget/LinearLayout;", "getCapsuleParentView", "()Landroid/widget/LinearLayout;", "", "getCurrentLayoutGravity", "()I", "getSuggestedLayoutGravity", "getBottomMargin", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsuleScrollView extends HorizontalScrollView {

    /* JADX INFO: renamed from: a */
    public float f12665a;

    /* JADX INFO: renamed from: b */
    public float f12666b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CapsuleScrollView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX INFO: renamed from: a */
    public final void m6139a(int i11) {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.capsule_parent);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = i11;
        layoutParams2.bottomMargin = getBottomMargin();
        linearLayout.setLayoutParams(layoutParams2);
    }

    public final int getBottomMargin() {
        Object systemService = getContext().getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Insets insetsIgnoringVisibility = ((WindowManager) systemService).getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.systemBars());
        AbstractC6405j.m14277e(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        int dimension = (int) getResources().getDimension(R.dimen.contextual_capsule_margin_bottom);
        return TaskBarUtils.m6751b(getContext()) != 0 ? Settings.Global.getInt(getContext().getContentResolver(), "task_bar_current_size", 0) + dimension : dimension + insetsIgnoringVisibility.bottom;
    }

    public final LinearLayout getCapsuleParentView() {
        return (LinearLayout) findViewById(R.id.capsule_parent);
    }

    @Override // android.view.ViewGroup
    public boolean getClipChildren() {
        return false;
    }

    public final int getCurrentLayoutGravity() {
        ViewGroup.LayoutParams layoutParams = ((LinearLayout) findViewById(R.id.capsule_parent)).getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        return ((FrameLayout.LayoutParams) layoutParams).gravity;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public float getLeftFadingEdgeStrength() {
        return 0.0f;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public float getRightFadingEdgeStrength() {
        return 0.0f;
    }

    public final int getSuggestedLayoutGravity() {
        this.f12665a = 0.0f;
        LinearLayout capsuleParentView = getCapsuleParentView();
        int i11 = 0;
        if (capsuleParentView != null) {
            int i12 = 0;
            while (true) {
                if (!(i12 < capsuleParentView.getChildCount())) {
                    break;
                }
                int i13 = i12 + 1;
                View childAt = capsuleParentView.getChildAt(i12);
                if (childAt == null) {
                    throw new IndexOutOfBoundsException();
                }
                LinearLayout linearLayout = (LinearLayout) childAt.findViewById(R.id.nudge_container);
                TextView textView = (TextView) linearLayout.findViewById(R.id.nudge_capsule_text);
                Context context = linearLayout.getContext();
                AbstractC6405j.m14277e(context, "getContext(...)");
                AbstractC6405j.m14275c(textView);
                this.f12665a += textView.getPaint().measureText(textView.getText().toString()) + context.getResources().getDimension(R.dimen.ai_select_capsule_image_height_width) + context.getResources().getDimension(R.dimen.ai_select_capsule_margin_for_glow_effect) + context.getResources().getDimension(R.dimen.contextual_capsule_margin_start) + context.getResources().getDimension(R.dimen.ai_select_capsule_margin_for_glow_effect) + context.getResources().getDimension(R.dimen.contextual_capsule_margin_end) + 1;
                i12 = i13;
            }
        }
        float dimension = getContext().getResources().getDimension(R.dimen.ai_select_contextual_capsule_margin_between_image_text);
        float f11 = this.f12665a;
        C3905q0 c3905q0 = new C3905q0(i11, this);
        while (c3905q0.hasNext()) {
            c3905q0.next();
            i11++;
            if (i11 < 0) {
                AbstractC7333p.m15784n();
                throw null;
            }
        }
        float f12 = (dimension * (i11 - 1)) + f11;
        this.f12665a = f12;
        float f13 = this.f12666b;
        return (f13 != 0.0f && f13 - f12 < 0.0f) ? 8388691 : 81;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        super.onLayout(z9, i11, i12, i13, i14);
        this.f12666b = i13 - i11;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f11 = this.f12666b;
        if (f11 != 0.0f && f11 - this.f12665a < 0.0f) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setFocusable(false);
    }

    public /* synthetic */ CapsuleScrollView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
