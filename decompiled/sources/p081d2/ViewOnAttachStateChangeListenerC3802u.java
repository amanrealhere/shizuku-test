package p081d2;

import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import com.samsung.android.app.smartcapture.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import lb.C6679l;
import p021ay.C0915p1;
import p083d4.C3907r0;
import p191hb.C5380l;
import p216ia.AccessibilityManagerTouchExplorationStateChangeListenerC5667a;
import p303m5.AbstractC7191v;
import p464u.ViewOnKeyListenerC9937b0;
import p534wx.AbstractC11564l;
import p546xa.C12009w0;
import p546xa.C12010x;

/* JADX INFO: renamed from: d2.u */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC3802u implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20282a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20283b;

    public /* synthetic */ ViewOnAttachStateChangeListenerC3802u(int i11, Object obj) {
        this.f20282a = i11;
        this.f20283b = obj;
    }

    /* JADX INFO: renamed from: a */
    private final void m11154a(View view) {
    }

    /* JADX INFO: renamed from: b */
    private final void m11155b(View view) {
    }

    /* JADX INFO: renamed from: c */
    private final void m11156c(View view) {
    }

    /* JADX INFO: renamed from: d */
    private final void m11157d(View view) {
    }

    /* JADX INFO: renamed from: e */
    private final void m11158e(View view) {
    }

    /* JADX INFO: renamed from: f */
    private final void m11159f(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f20282a) {
            case 0:
                C3739e0 c3739e0 = (C3739e0) this.f20283b;
                AccessibilityManager accessibilityManager = c3739e0.f19980d;
                accessibilityManager.addAccessibilityStateChangeListener(c3739e0.f19982f);
                accessibilityManager.addTouchExplorationStateChangeListener(c3739e0.f19983g);
                break;
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                C6679l c6679l = (C6679l) this.f20283b;
                AccessibilityManager accessibilityManager2 = c6679l.f29165o2;
                if (c6679l.f29166p2 != null && accessibilityManager2 != null && c6679l.isAttachedToWindow()) {
                    accessibilityManager2.addTouchExplorationStateChangeListener(c6679l.f29166p2);
                    break;
                }
                break;
            case 6:
            case 7:
                break;
            default:
                AbstractC6405j.m14278f(view, "view");
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z9;
        AccessibilityManager accessibilityManager;
        AccessibilityManager accessibilityManager2;
        AccessibilityManager accessibilityManager3;
        int i11 = this.f20282a;
        Object obj = this.f20283b;
        switch (i11) {
            case 0:
                C3739e0 c3739e0 = (C3739e0) obj;
                c3739e0.f19985i.removeCallbacks(c3739e0.f19974H);
                AccessibilityManager accessibilityManager4 = c3739e0.f19980d;
                accessibilityManager4.removeAccessibilityStateChangeListener(c3739e0.f19982f);
                accessibilityManager4.removeTouchExplorationStateChangeListener(c3739e0.f19983g);
                break;
            case 1:
                AbstractC3722a abstractC3722a = (AbstractC3722a) obj;
                Iterator it = AbstractC11564l.m20814g(abstractC3722a.getParent(), C3907r0.f20483a).iterator();
                while (true) {
                    z9 = false;
                    if (it.hasNext()) {
                        Object obj2 = (ViewParent) it.next();
                        if (obj2 instanceof View) {
                            View view2 = (View) obj2;
                            AbstractC6405j.m14278f(view2, "<this>");
                            Object tag = view2.getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z9 = true;
                            }
                        }
                    }
                }
                if (!z9) {
                    abstractC3722a.m11009c();
                }
                break;
            case 2:
                view.removeOnAttachStateChangeListener(this);
                ((C0915p1) obj).mo2419e(null);
                break;
            case 3:
                HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = (HideBottomViewOnScrollBehavior) obj;
                AccessibilityManagerTouchExplorationStateChangeListenerC5667a accessibilityManagerTouchExplorationStateChangeListenerC5667a = hideBottomViewOnScrollBehavior.f6999H;
                if (accessibilityManagerTouchExplorationStateChangeListenerC5667a != null && (accessibilityManager = hideBottomViewOnScrollBehavior.f7009s) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(accessibilityManagerTouchExplorationStateChangeListenerC5667a);
                    hideBottomViewOnScrollBehavior.f6999H = null;
                    break;
                }
                break;
            case 4:
                HideViewOnScrollBehavior hideViewOnScrollBehavior = (HideViewOnScrollBehavior) obj;
                AccessibilityManagerTouchExplorationStateChangeListenerC5667a accessibilityManagerTouchExplorationStateChangeListenerC5667a2 = hideViewOnScrollBehavior.f7016c;
                if (accessibilityManagerTouchExplorationStateChangeListenerC5667a2 != null && (accessibilityManager2 = hideViewOnScrollBehavior.f7015b) != null) {
                    accessibilityManager2.removeTouchExplorationStateChangeListener(accessibilityManagerTouchExplorationStateChangeListenerC5667a2);
                    hideViewOnScrollBehavior.f7016c = null;
                    break;
                }
                break;
            case 5:
                C6679l c6679l = (C6679l) obj;
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = c6679l.f29166p2;
                if (touchExplorationStateChangeListener != null && (accessibilityManager3 = c6679l.f29165o2) != null) {
                    accessibilityManager3.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
                    break;
                }
                break;
            case 6:
                AbstractC7191v abstractC7191v = (AbstractC7191v) obj;
                view.getViewTreeObserver().removeOnPreDrawListener(abstractC7191v.f30527Y);
                view.removeOnAttachStateChangeListener(this);
                abstractC7191v.f30527Y = null;
                break;
            case 7:
                ViewOnKeyListenerC9937b0 viewOnKeyListenerC9937b0 = (ViewOnKeyListenerC9937b0) obj;
                ViewTreeObserver viewTreeObserver = viewOnKeyListenerC9937b0.f40704k2;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewOnKeyListenerC9937b0.f40704k2 = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC9937b0.f40704k2.removeGlobalOnLayoutListener(viewOnKeyListenerC9937b0.f40694Y);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                AbstractC6405j.m14278f(view, "view");
                C5380l c5380l = (C5380l) obj;
                if (view == ((C12009w0) c5380l.f24952a)) {
                    c5380l.m12890b();
                    break;
                } else {
                    C12010x c12010x = (C12010x) ((LinkedHashMap) c5380l.f24954c).remove(view);
                    if (c12010x != null) {
                        view.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC3802u) c5380l.f24963l);
                        C5380l.m12888c(view, c12010x);
                        break;
                    }
                }
                break;
        }
    }
}
