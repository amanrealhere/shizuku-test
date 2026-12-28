package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.C0333t;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p081d2.ViewOnAttachStateChangeListenerC3802u;
import p117ea.AbstractC4220a;
import p183h3.AbstractC5299c;
import p216ia.AccessibilityManagerTouchExplorationStateChangeListenerC5667a;
import p545x9.AbstractC11902u8;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class HideBottomViewOnScrollBehavior<V extends View> extends AbstractC5299c {

    /* JADX INFO: renamed from: H */
    public AccessibilityManagerTouchExplorationStateChangeListenerC5667a f6999H;

    /* JADX INFO: renamed from: Q */
    public ViewPropertyAnimator f7002Q;

    /* JADX INFO: renamed from: b */
    public int f7004b;

    /* JADX INFO: renamed from: c */
    public int f7005c;

    /* JADX INFO: renamed from: d */
    public TimeInterpolator f7006d;

    /* JADX INFO: renamed from: e */
    public TimeInterpolator f7007e;

    /* JADX INFO: renamed from: s */
    public AccessibilityManager f7009s;

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet f7003a = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    public int f7008f = 0;

    /* JADX INFO: renamed from: L */
    public final boolean f7000L = true;

    /* JADX INFO: renamed from: M */
    public int f7001M = 2;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: h */
    public boolean mo3645h(CoordinatorLayout coordinatorLayout, View view, int i11) {
        this.f7008f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f7004b = AbstractC11902u8.m21296c(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f7005c = AbstractC11902u8.m21296c(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.f7006d = AbstractC11902u8.m21297d(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC4220a.f21342d);
        this.f7007e = AbstractC11902u8.m21297d(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC4220a.f21341c);
        if (this.f7009s == null) {
            this.f7009s = (AccessibilityManager) view.getContext().getSystemService(AccessibilityManager.class);
        }
        AccessibilityManager accessibilityManager = this.f7009s;
        if (accessibilityManager != null && this.f6999H == null) {
            AccessibilityManagerTouchExplorationStateChangeListenerC5667a accessibilityManagerTouchExplorationStateChangeListenerC5667a = new AccessibilityManagerTouchExplorationStateChangeListenerC5667a(this, view, 0);
            this.f6999H = accessibilityManagerTouchExplorationStateChangeListenerC5667a;
            accessibilityManager.addTouchExplorationStateChangeListener(accessibilityManagerTouchExplorationStateChangeListenerC5667a);
            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC3802u(3, this));
        }
        return false;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: m */
    public final void mo3649m(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        AccessibilityManager accessibilityManager;
        if (i12 <= 0) {
            if (i12 < 0) {
                m3675t(view);
                return;
            }
            return;
        }
        if (this.f7001M == 1) {
            return;
        }
        if (this.f7000L && (accessibilityManager = this.f7009s) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f7002Q;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f7001M = 1;
        Iterator it = this.f7003a.iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
        this.f7002Q = view.animate().translationY(this.f7008f).setInterpolator(this.f7007e).setDuration(this.f7005c).setListener(new C0333t(1, this));
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: q */
    public boolean mo3652q(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i11, int i12) {
        return i11 == 2;
    }

    /* JADX INFO: renamed from: t */
    public final void m3675t(View view) {
        if (this.f7001M == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f7002Q;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f7001M = 2;
        Iterator it = this.f7003a.iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
        this.f7002Q = view.animate().translationY(0).setInterpolator(this.f7006d).setDuration(this.f7004b).setListener(new C0333t(1, this));
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
