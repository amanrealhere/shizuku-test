package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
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
import p183h3.C5302f;
import p216ia.AccessibilityManagerTouchExplorationStateChangeListenerC5667a;
import p216ia.C5668b;
import p545x9.AbstractC11902u8;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public class HideViewOnScrollBehavior<V extends View> extends AbstractC5299c {

    /* JADX INFO: renamed from: H */
    public TimeInterpolator f7010H;

    /* JADX INFO: renamed from: Q */
    public ViewPropertyAnimator f7013Q;

    /* JADX INFO: renamed from: a */
    public C5668b f7014a;

    /* JADX INFO: renamed from: b */
    public AccessibilityManager f7015b;

    /* JADX INFO: renamed from: c */
    public AccessibilityManagerTouchExplorationStateChangeListenerC5667a f7016c;

    /* JADX INFO: renamed from: e */
    public int f7018e;

    /* JADX INFO: renamed from: f */
    public int f7019f;

    /* JADX INFO: renamed from: s */
    public TimeInterpolator f7020s;

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet f7017d = new LinkedHashSet();

    /* JADX INFO: renamed from: L */
    public int f7011L = 0;

    /* JADX INFO: renamed from: M */
    public int f7012M = 2;

    public HideViewOnScrollBehavior() {
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: h */
    public final boolean mo3645h(CoordinatorLayout coordinatorLayout, View view, int i11) {
        int measuredHeight;
        int i12;
        if (this.f7015b == null) {
            this.f7015b = (AccessibilityManager) view.getContext().getSystemService(AccessibilityManager.class);
        }
        AccessibilityManager accessibilityManager = this.f7015b;
        if (accessibilityManager != null && this.f7016c == null) {
            AccessibilityManagerTouchExplorationStateChangeListenerC5667a accessibilityManagerTouchExplorationStateChangeListenerC5667a = new AccessibilityManagerTouchExplorationStateChangeListenerC5667a(this, view, 1);
            this.f7016c = accessibilityManagerTouchExplorationStateChangeListenerC5667a;
            accessibilityManager.addTouchExplorationStateChangeListener(accessibilityManagerTouchExplorationStateChangeListenerC5667a);
            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC3802u(4, this));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i13 = ((C5302f) view.getLayoutParams()).f24554c;
        if (i13 == 80 || i13 == 81) {
            m3676t(1);
        } else {
            int absoluteGravity = Gravity.getAbsoluteGravity(i13, i11);
            m3676t((absoluteGravity == 3 || absoluteGravity == 19) ? 2 : 0);
        }
        switch (this.f7014a.f25792a) {
            case 0:
                measuredHeight = view.getMeasuredHeight();
                i12 = marginLayoutParams.bottomMargin;
                break;
            case 1:
                measuredHeight = view.getMeasuredWidth();
                i12 = marginLayoutParams.leftMargin;
                break;
            default:
                measuredHeight = view.getMeasuredWidth();
                i12 = marginLayoutParams.rightMargin;
                break;
        }
        this.f7011L = measuredHeight + i12;
        this.f7018e = AbstractC11902u8.m21296c(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f7019f = AbstractC11902u8.m21296c(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.f7020s = AbstractC11902u8.m21297d(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC4220a.f21342d);
        this.f7010H = AbstractC11902u8.m21297d(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC4220a.f21341c);
        return false;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: m */
    public final void mo3649m(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        if (i12 <= 0) {
            if (i12 < 0) {
                m3677u(view);
                return;
            }
            return;
        }
        if (this.f7012M == 1) {
            return;
        }
        AccessibilityManager accessibilityManager = this.f7015b;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            ViewPropertyAnimator viewPropertyAnimator = this.f7013Q;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f7012M = 1;
            Iterator it = this.f7017d.iterator();
            if (it.hasNext()) {
                throw AbstractC2834b.m8490g(it);
            }
            this.f7013Q = this.f7014a.m13190a(view, this.f7011L).setInterpolator(this.f7010H).setDuration(this.f7019f).setListener(new C0333t(2, this));
        }
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: q */
    public final boolean mo3652q(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i11, int i12) {
        return i11 == 2;
    }

    /* JADX INFO: renamed from: t */
    public final void m3676t(int i11) {
        int i12;
        C5668b c5668b = this.f7014a;
        if (c5668b != null) {
            switch (c5668b.f25792a) {
                case 0:
                    i12 = 1;
                    break;
                case 1:
                    i12 = 2;
                    break;
                default:
                    i12 = 0;
                    break;
            }
            if (i12 == i11) {
                return;
            }
        }
        if (i11 == 0) {
            this.f7014a = new C5668b(2);
        } else if (i11 == 1) {
            this.f7014a = new C5668b(0);
        } else {
            if (i11 != 2) {
                throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Invalid view edge position value: ", ". Must be 0, 1 or 2."));
            }
            this.f7014a = new C5668b(1);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m3677u(View view) {
        if (this.f7012M == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f7013Q;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f7012M = 2;
        Iterator it = this.f7017d.iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
        this.f7014a.getClass();
        this.f7013Q = this.f7014a.m13190a(view, 0).setInterpolator(this.f7020s).setDuration(this.f7018e).setListener(new C0333t(2, this));
    }

    public HideViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
