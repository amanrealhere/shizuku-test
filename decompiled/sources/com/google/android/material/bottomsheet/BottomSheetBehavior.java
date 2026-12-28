package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.C0454i2;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import p004a3.AbstractC0073a;
import p005a4.C0099k;
import p022b.RunnableC0955b;
import p027b4.C0998f;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p083d4.C3858a;
import p083d4.C3861b;
import p083d4.C3917w0;
import p089da.AbstractC3985a;
import p111e4.C4176b;
import p143f9.C4678k;
import p144fa.C4708o;
import p183h3.AbstractC5299c;
import p183h3.C5302f;
import p184h4.C5313e;
import p191hb.C5375g;
import p191hb.C5377i;
import p191hb.C5381m;
import p210i4.ViewOnAttachStateChangeListenerC5634h;
import p217ib.C5671b;
import p260ka.C6339a;
import p260ka.C6340b;
import p474u9.AbstractC10248r8;
import q00.AbstractC8471a;
import q00.C8473c;
import sa.C9429a;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends AbstractC5299c {

    /* JADX INFO: renamed from: A2 */
    public boolean f7028A2;

    /* JADX INFO: renamed from: B2 */
    public boolean f7029B2;

    /* JADX INFO: renamed from: C2 */
    public final boolean f7030C2;

    /* JADX INFO: renamed from: D2 */
    public final boolean f7031D2;

    /* JADX INFO: renamed from: E2 */
    public boolean f7032E2;

    /* JADX INFO: renamed from: F2 */
    public int f7033F2;

    /* JADX INFO: renamed from: G2 */
    public C5313e f7034G2;

    /* JADX INFO: renamed from: H */
    public final int f7035H;

    /* JADX INFO: renamed from: H2 */
    public boolean f7036H2;

    /* JADX INFO: renamed from: I2 */
    public int f7037I2;

    /* JADX INFO: renamed from: J2 */
    public boolean f7038J2;

    /* JADX INFO: renamed from: K2 */
    public final float f7039K2;

    /* JADX INFO: renamed from: L */
    public final C5377i f7040L;

    /* JADX INFO: renamed from: L2 */
    public int f7041L2;

    /* JADX INFO: renamed from: M */
    public final ColorStateList f7042M;

    /* JADX INFO: renamed from: M2 */
    public int f7043M2;

    /* JADX INFO: renamed from: N2 */
    public int f7044N2;

    /* JADX INFO: renamed from: O2 */
    public WeakReference f7045O2;

    /* JADX INFO: renamed from: P2 */
    public WeakReference f7046P2;

    /* JADX INFO: renamed from: Q */
    public final int f7047Q;

    /* JADX INFO: renamed from: Q2 */
    public final ArrayList f7048Q2;

    /* JADX INFO: renamed from: R2 */
    public VelocityTracker f7049R2;

    /* JADX INFO: renamed from: S2 */
    public int f7050S2;

    /* JADX INFO: renamed from: T2 */
    public int f7051T2;

    /* JADX INFO: renamed from: U2 */
    public boolean f7052U2;

    /* JADX INFO: renamed from: V1 */
    public final boolean f7053V1;

    /* JADX INFO: renamed from: V2 */
    public HashMap f7054V2;

    /* JADX INFO: renamed from: W2 */
    public final SparseIntArray f7055W2;

    /* JADX INFO: renamed from: X */
    public final int f7056X;

    /* JADX INFO: renamed from: X2 */
    public final C5671b f7057X2;

    /* JADX INFO: renamed from: Y */
    public int f7058Y;

    /* JADX INFO: renamed from: Z */
    public final boolean f7059Z;

    /* JADX INFO: renamed from: a */
    public final int f7060a;

    /* JADX INFO: renamed from: b */
    public boolean f7061b;

    /* JADX INFO: renamed from: c */
    public final float f7062c;

    /* JADX INFO: renamed from: d */
    public final int f7063d;

    /* JADX INFO: renamed from: e */
    public int f7064e;

    /* JADX INFO: renamed from: f */
    public boolean f7065f;

    /* JADX INFO: renamed from: h2 */
    public final boolean f7066h2;

    /* JADX INFO: renamed from: i2 */
    public final boolean f7067i2;

    /* JADX INFO: renamed from: j2 */
    public final boolean f7068j2;

    /* JADX INFO: renamed from: k2 */
    public final boolean f7069k2;

    /* JADX INFO: renamed from: l2 */
    public final boolean f7070l2;

    /* JADX INFO: renamed from: m2 */
    public final boolean f7071m2;

    /* JADX INFO: renamed from: n2 */
    public int f7072n2;

    /* JADX INFO: renamed from: o2 */
    public int f7073o2;

    /* JADX INFO: renamed from: p2 */
    public final boolean f7074p2;

    /* JADX INFO: renamed from: q2 */
    public final C5381m f7075q2;

    /* JADX INFO: renamed from: r2 */
    public boolean f7076r2;

    /* JADX INFO: renamed from: s */
    public int f7077s;

    /* JADX INFO: renamed from: s2 */
    public final C4678k f7078s2;

    /* JADX INFO: renamed from: t2 */
    public final ValueAnimator f7079t2;

    /* JADX INFO: renamed from: u2 */
    public final int f7080u2;

    /* JADX INFO: renamed from: v2 */
    public int f7081v2;

    /* JADX INFO: renamed from: w2 */
    public int f7082w2;

    /* JADX INFO: renamed from: x2 */
    public final float f7083x2;

    /* JADX INFO: renamed from: y2 */
    public int f7084y2;

    /* JADX INFO: renamed from: z2 */
    public final float f7085z2;

    public BottomSheetBehavior() {
        this.f7060a = 0;
        this.f7061b = true;
        this.f7047Q = -1;
        this.f7056X = -1;
        this.f7078s2 = new C4678k(this);
        this.f7083x2 = 0.5f;
        this.f7085z2 = -1.0f;
        this.f7030C2 = true;
        this.f7031D2 = true;
        this.f7033F2 = 4;
        this.f7039K2 = 0.1f;
        this.f7048Q2 = new ArrayList();
        this.f7051T2 = -1;
        this.f7055W2 = new SparseIntArray();
        this.f7057X2 = new C5671b(this, 1);
    }

    /* JADX INFO: renamed from: x */
    public static View m3680x(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View viewM3680x = m3680x(viewGroup.getChildAt(i11));
            if (viewM3680x != null) {
                return viewM3680x;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static int m3681y(int i11, int i12, int i13, int i14) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, i12, i14);
        if (i13 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i13), 1073741824);
        }
        if (size != 0) {
            i13 = Math.min(size, i13);
        }
        return View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: A */
    public final int m3682A(int i11) {
        if (i11 == 3) {
            return m3699z();
        }
        if (i11 == 4) {
            return this.f7084y2;
        }
        if (i11 == 5) {
            return this.f7044N2;
        }
        if (i11 == 6) {
            return this.f7082w2;
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Invalid state to get top offset: "));
    }

    /* JADX INFO: renamed from: B */
    public final boolean m3683B() {
        WeakReference weakReference = this.f7045O2;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f7045O2.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    public final void m3684C(int i11) {
        if (i11 == -1) {
            if (this.f7065f) {
                return;
            } else {
                this.f7065f = true;
            }
        } else {
            if (!this.f7065f && this.f7064e == i11) {
                return;
            }
            this.f7065f = false;
            this.f7064e = Math.max(0, i11);
        }
        m3692K();
    }

    /* JADX INFO: renamed from: D */
    public final void m3685D(int i11) {
        if (i11 == 1 || i11 == 2) {
            throw new IllegalArgumentException(AbstractC0073a.m167s(new StringBuilder("STATE_"), i11 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.f7028A2 && i11 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i11);
            return;
        }
        int i12 = (i11 == 6 && this.f7061b && m3682A(i11) <= this.f7081v2) ? 3 : i11;
        WeakReference weakReference = this.f7045O2;
        if (weakReference == null || weakReference.get() == null) {
            m3686E(i11);
            return;
        }
        View view = (View) this.f7045O2.get();
        RunnableC0955b runnableC0955b = new RunnableC0955b(this, view, i12);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && view.isAttachedToWindow()) {
            view.post(runnableC0955b);
        } else {
            runnableC0955b.run();
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m3686E(int i11) {
        if (this.f7033F2 == i11) {
            return;
        }
        this.f7033F2 = i11;
        WeakReference weakReference = this.f7045O2;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        if (i11 == 3) {
            m3691J(true);
        } else if (i11 == 6 || i11 == 5 || i11 == 4) {
            m3691J(false);
        }
        m3690I(i11, true);
        ArrayList arrayList = this.f7048Q2;
        if (arrayList.size() <= 0) {
            m3689H();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: F */
    public final boolean m3687F(View view, float f11) {
        if (this.f7029B2) {
            return true;
        }
        if (view.getTop() < this.f7084y2) {
            return false;
        }
        return Math.abs(((f11 * this.f7039K2) + ((float) view.getTop())) - ((float) this.f7084y2)) / ((float) m3697v()) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r3 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        m3686E(2);
        m3690I(r4, true);
        r2.f7078s2.m12127b(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (r1.m12785n(r3.getLeft(), r0) != false) goto L16;
     */
    /* JADX INFO: renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3688G(View view, int i11, boolean z9) {
        int iM3682A = m3682A(i11);
        C5313e c5313e = this.f7034G2;
        if (c5313e != null) {
            if (!z9) {
                int left = view.getLeft();
                c5313e.f24654r = view;
                c5313e.f24639c = -1;
                boolean zM12779h = c5313e.m12779h(left, iM3682A, 0, 0);
                if (!zM12779h && c5313e.f24637a == 0 && c5313e.f24654r != null) {
                    c5313e.f24654r = null;
                }
            }
        }
        m3686E(i11);
    }

    /* JADX INFO: renamed from: H */
    public final void m3689H() {
        View view;
        int iM11571a;
        WeakReference weakReference = this.f7045O2;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC3898n0.m11320f(view, SpenSettingSelectionInfo.FIND_TYPE_PLOT);
        AbstractC3898n0.m11318d(view, 0);
        AbstractC3898n0.m11320f(view, SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN);
        AbstractC3898n0.m11318d(view, 0);
        AbstractC3898n0.m11320f(view, SpenSettingSelectionInfo.FIND_TYPE_MATH);
        AbstractC3898n0.m11318d(view, 0);
        SparseIntArray sparseIntArray = this.f7055W2;
        int i11 = sparseIntArray.get(0, -1);
        if (i11 != -1) {
            AbstractC3898n0.m11320f(view, i11);
            AbstractC3898n0.m11318d(view, 0);
            sparseIntArray.delete(0);
        }
        int i12 = 6;
        if (!this.f7061b && this.f7033F2 != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            C0099k c0099k = new C0099k(i12, i12, this);
            ArrayList arrayListM11317c = AbstractC3898n0.m11317c(view);
            int i13 = 0;
            while (true) {
                if (i13 >= arrayListM11317c.size()) {
                    int i14 = 0;
                    int i15 = -1;
                    while (true) {
                        int[] iArr = AbstractC3898n0.f20463b;
                        if (i14 >= 32 || i15 != -1) {
                            break;
                        }
                        int i16 = iArr[i14];
                        boolean z9 = true;
                        for (int i17 = 0; i17 < arrayListM11317c.size(); i17++) {
                            z9 &= ((C4176b) arrayListM11317c.get(i17)).m11571a() != i16;
                        }
                        if (z9) {
                            i15 = i16;
                        }
                        i14++;
                    }
                    iM11571a = i15;
                    break;
                }
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((C4176b) arrayListM11317c.get(i13)).f21288a).getLabel())) {
                    iM11571a = ((C4176b) arrayListM11317c.get(i13)).m11571a();
                    break;
                }
                i13++;
            }
            if (iM11571a != -1) {
                C4176b c4176b = new C4176b(null, iM11571a, string, c0099k, null);
                View.AccessibilityDelegate accessibilityDelegateM11301a = AbstractC3892l0.m11301a(view);
                C3861b c3861b = accessibilityDelegateM11301a == null ? null : accessibilityDelegateM11301a instanceof C3858a ? ((C3858a) accessibilityDelegateM11301a).f20421a : new C3861b(accessibilityDelegateM11301a);
                if (c3861b == null) {
                    c3861b = new C3861b();
                }
                AbstractC3898n0.m11322h(view, c3861b);
                AbstractC3898n0.m11320f(view, c4176b.m11571a());
                AbstractC3898n0.m11317c(view).add(c4176b);
                AbstractC3898n0.m11318d(view, 0);
            }
            sparseIntArray.put(0, iM11571a);
        }
        if (this.f7028A2) {
            int i18 = 5;
            if (this.f7033F2 != 5) {
                AbstractC3898n0.m11321g(view, C4176b.f21281l, new C0099k(i18, i12, this));
            }
        }
        int i19 = this.f7033F2;
        int i21 = 4;
        int i22 = 3;
        if (i19 == 3) {
            AbstractC3898n0.m11321g(view, C4176b.f21280k, new C0099k(this.f7061b ? 4 : 6, i12, this));
            return;
        }
        if (i19 == 4) {
            AbstractC3898n0.m11321g(view, C4176b.f21279j, new C0099k(this.f7061b ? 3 : 6, i12, this));
        } else {
            if (i19 != 6) {
                return;
            }
            AbstractC3898n0.m11321g(view, C4176b.f21280k, new C0099k(i21, i12, this));
            AbstractC3898n0.m11321g(view, C4176b.f21279j, new C0099k(i22, i12, this));
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m3690I(int i11, boolean z9) {
        C5377i c5377i;
        if (i11 == 2) {
            return;
        }
        boolean z11 = this.f7033F2 == 3 && (this.f7074p2 || m3683B());
        if (this.f7076r2 == z11 || (c5377i = this.f7040L) == null) {
            return;
        }
        this.f7076r2 = z11;
        ValueAnimator valueAnimator = this.f7079t2;
        if (z9 && valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            } else {
                valueAnimator.setFloatValues(c5377i.f24931b.f24912j, z11 ? m3696u() : 1.0f);
                valueAnimator.start();
                return;
            }
        }
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float fM3696u = this.f7076r2 ? m3696u() : 1.0f;
        C5375g c5375g = c5377i.f24931b;
        if (c5375g.f24912j != fM3696u) {
            c5375g.f24912j = fM3696u;
            c5377i.f24935f = true;
            c5377i.f24947s = true;
            c5377i.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m3691J(boolean z9) {
        WeakReference weakReference = this.f7045O2;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z9) {
                if (this.f7054V2 != null) {
                    return;
                } else {
                    this.f7054V2 = new HashMap(childCount);
                }
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = coordinatorLayout.getChildAt(i11);
                if (childAt != this.f7045O2.get() && z9) {
                    this.f7054V2.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z9) {
                return;
            }
            this.f7054V2 = null;
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m3692K() {
        View view;
        if (this.f7045O2 != null) {
            m3695t();
            if (this.f7033F2 != 4 || (view = (View) this.f7045O2.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: c */
    public final void mo3693c(C5302f c5302f) {
        this.f7045O2 = null;
        this.f7034G2 = null;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: f */
    public final void mo3694f() {
        this.f7045O2 = null;
        this.f7034G2 = null;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: g */
    public final boolean mo3678g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i11;
        C5313e c5313e;
        if (!view.isShown() || !this.f7030C2) {
            this.f7036H2 = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f7050S2 = -1;
            this.f7051T2 = -1;
            VelocityTracker velocityTracker = this.f7049R2;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f7049R2 = null;
            }
        }
        if (this.f7049R2 == null) {
            this.f7049R2 = VelocityTracker.obtain();
        }
        this.f7049R2.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x2 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            this.f7051T2 = y6;
            if (this.f7033F2 != 2) {
                WeakReference weakReference = this.f7046P2;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.m803i(view2, x2, y6)) {
                    this.f7050S2 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f7052U2 = true;
                }
            }
            this.f7036H2 = this.f7050S2 == -1 && !coordinatorLayout.m803i(view, x2, this.f7051T2);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f7052U2 = false;
            this.f7050S2 = -1;
            if (this.f7036H2) {
                this.f7036H2 = false;
                return false;
            }
        }
        if (this.f7036H2 || (c5313e = this.f7034G2) == null || !c5313e.m12786o(motionEvent)) {
            WeakReference weakReference2 = this.f7046P2;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.f7036H2 || this.f7033F2 == 1 || coordinatorLayout.m803i(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f7034G2 == null || (i11 = this.f7051T2) == -1 || Math.abs(i11 - motionEvent.getY()) <= this.f7034G2.f24638b) {
                return false;
            }
        }
        return true;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: h */
    public final boolean mo3645h(CoordinatorLayout coordinatorLayout, View view, int i11) {
        int i12 = 1;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i13 = 6;
        if (this.f7045O2 == null) {
            this.f7077s = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z9 = (this.f7059Z || this.f7065f) ? false : true;
            if (this.f7053V1 || this.f7066h2 || this.f7067i2 || this.f7069k2 || this.f7070l2 || this.f7071m2 || z9) {
                C0998f c0998f = new C0998f(this, z9, i13);
                int paddingStart = view.getPaddingStart();
                view.getPaddingTop();
                int paddingEnd = view.getPaddingEnd();
                int paddingBottom = view.getPaddingBottom();
                C0454i2 c0454i2 = new C0454i2();
                c0454i2.f1920a = paddingStart;
                c0454i2.f1921b = paddingEnd;
                c0454i2.f1922c = paddingBottom;
                C8473c c8473c = new C8473c(16, c0998f, c0454i2);
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                AbstractC3880h0.m11279i(view, c8473c);
                if (view.isAttachedToWindow()) {
                    view.requestApplyInsets();
                } else {
                    view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5634h(i12));
                }
            }
            C6340b c6340b = new C6340b(view);
            WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
            view.setWindowInsetsAnimationCallback(new C3917w0(c6340b));
            this.f7045O2 = new WeakReference(view);
            new C9429a(view);
            Resources resources = view.getResources();
            resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
            resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
            C5377i c5377i = this.f7040L;
            if (c5377i != null) {
                view.setBackground(c5377i);
                float elevation = this.f7085z2;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                c5377i.m12881i(elevation);
            } else {
                ColorStateList colorStateList = this.f7042M;
                if (colorStateList != null) {
                    AbstractC3880h0.m11276f(view, colorStateList);
                }
            }
            m3689H();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.f7034G2 == null) {
            this.f7034G2 = new C5313e(coordinatorLayout.getContext(), coordinatorLayout, this.f7057X2);
        }
        int top = view.getTop();
        coordinatorLayout.m805k(view, i11);
        this.f7043M2 = coordinatorLayout.getWidth();
        this.f7044N2 = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f7041L2 = height;
        int iMin = this.f7044N2;
        int i14 = iMin - height;
        int i15 = this.f7073o2;
        if (i14 < i15) {
            boolean z11 = this.f7068j2;
            int i16 = this.f7056X;
            if (z11) {
                if (i16 != -1) {
                    iMin = Math.min(iMin, i16);
                }
                this.f7041L2 = iMin;
            } else {
                int iMin2 = iMin - i15;
                if (i16 != -1) {
                    iMin2 = Math.min(iMin2, i16);
                }
                this.f7041L2 = iMin2;
            }
        }
        this.f7081v2 = Math.max(0, this.f7044N2 - this.f7041L2);
        this.f7082w2 = (int) ((1.0f - this.f7083x2) * this.f7044N2);
        m3695t();
        int i17 = this.f7033F2;
        if (i17 == 3) {
            int iM3699z = m3699z();
            WeakHashMap weakHashMap3 = AbstractC3898n0.f20462a;
            view.offsetTopAndBottom(iM3699z);
        } else if (i17 == 6) {
            int i18 = this.f7082w2;
            WeakHashMap weakHashMap4 = AbstractC3898n0.f20462a;
            view.offsetTopAndBottom(i18);
        } else if (this.f7028A2 && i17 == 5) {
            int i19 = this.f7044N2;
            WeakHashMap weakHashMap5 = AbstractC3898n0.f20462a;
            view.offsetTopAndBottom(i19);
        } else if (i17 == 4) {
            int i21 = this.f7084y2;
            WeakHashMap weakHashMap6 = AbstractC3898n0.f20462a;
            view.offsetTopAndBottom(i21);
        } else if (i17 == 1 || i17 == 2) {
            int top2 = top - view.getTop();
            WeakHashMap weakHashMap7 = AbstractC3898n0.f20462a;
            view.offsetTopAndBottom(top2);
        }
        m3690I(this.f7033F2, false);
        this.f7046P2 = new WeakReference(m3680x(view));
        ArrayList arrayList = this.f7048Q2;
        if (arrayList.size() <= 0) {
            return true;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: i */
    public final boolean mo3646i(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m3681y(i11, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i12, this.f7047Q, marginLayoutParams.width), m3681y(i13, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f7056X, marginLayoutParams.height));
        return true;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: j */
    public final boolean mo3647j(View view, View view2, float f11, float f12) {
        WeakReference weakReference = this.f7046P2;
        return (weakReference == null || view2 != weakReference.get() || this.f7033F2 == 3 || this.f7032E2) ? false : true;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: k */
    public final void mo3648k(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, int i12, int[] iArr, int i13) {
        if (i13 == 1) {
            return;
        }
        WeakReference weakReference = this.f7046P2;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != view3) {
            return;
        }
        int top = view.getTop();
        int i14 = top - i12;
        boolean z9 = this.f7030C2;
        boolean z11 = this.f7031D2;
        if (i12 > 0) {
            if (!this.f7038J2 && !z11 && view2 == view3 && view2.canScrollVertically(1)) {
                this.f7032E2 = true;
                return;
            }
            if (i14 < m3699z()) {
                int iM3699z = top - m3699z();
                iArr[1] = iM3699z;
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                view.offsetTopAndBottom(-iM3699z);
                m3686E(3);
            } else {
                if (!z9) {
                    return;
                }
                iArr[1] = i12;
                WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                view.offsetTopAndBottom(-i12);
                m3686E(1);
            }
        } else if (i12 < 0) {
            boolean zCanScrollVertically = view2.canScrollVertically(-1);
            if (!this.f7038J2 && !z11 && view2 == view3 && zCanScrollVertically) {
                this.f7032E2 = true;
                return;
            }
            if (!zCanScrollVertically) {
                int i15 = this.f7084y2;
                if (i14 > i15 && !this.f7028A2) {
                    int i16 = top - i15;
                    iArr[1] = i16;
                    WeakHashMap weakHashMap3 = AbstractC3898n0.f20462a;
                    view.offsetTopAndBottom(-i16);
                    m3686E(4);
                } else {
                    if (!z9) {
                        return;
                    }
                    iArr[1] = i12;
                    WeakHashMap weakHashMap4 = AbstractC3898n0.f20462a;
                    view.offsetTopAndBottom(-i12);
                    m3686E(1);
                }
            }
        }
        m3698w(view.getTop());
        this.f7037I2 = i12;
        this.f7038J2 = true;
        this.f7032E2 = false;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: m */
    public final void mo3649m(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: o */
    public final void mo3650o(View view, Parcelable parcelable) {
        C6339a c6339a = (C6339a) parcelable;
        int i11 = this.f7060a;
        if (i11 != 0) {
            if (i11 == -1 || (i11 & 1) == 1) {
                this.f7064e = c6339a.f27965d;
            }
            if (i11 == -1 || (i11 & 2) == 2) {
                this.f7061b = c6339a.f27966e;
            }
            if (i11 == -1 || (i11 & 4) == 4) {
                this.f7028A2 = c6339a.f27967f;
            }
            if (i11 == -1 || (i11 & 8) == 8) {
                this.f7029B2 = c6339a.f27968s;
            }
        }
        int i12 = c6339a.f27964c;
        if (i12 == 1 || i12 == 2) {
            this.f7033F2 = 4;
        } else {
            this.f7033F2 = i12;
        }
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: p */
    public final Parcelable mo3651p(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new C6339a(this);
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: q */
    public final boolean mo3652q(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i11, int i12) {
        this.f7037I2 = 0;
        this.f7038J2 = false;
        return (i11 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: r */
    public final void mo3653r(CoordinatorLayout coordinatorLayout, View view, View view2, int i11) {
        int top;
        int top2;
        int i12;
        float yVelocity;
        int i13 = 3;
        if (view.getTop() == m3699z()) {
            m3686E(3);
            return;
        }
        WeakReference weakReference = this.f7046P2;
        if (weakReference != null && view2 == weakReference.get() && this.f7038J2) {
            if (this.f7037I2 > 0) {
                if (!this.f7061b && view.getTop() > this.f7082w2) {
                    i13 = 6;
                }
            } else if (this.f7028A2) {
                VelocityTracker velocityTracker = this.f7049R2;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.f7062c);
                    yVelocity = this.f7049R2.getYVelocity(this.f7050S2);
                }
                if (m3687F(view, yVelocity)) {
                    i13 = 5;
                } else if (this.f7037I2 == 0) {
                    top2 = view.getTop();
                    if (this.f7061b) {
                        i12 = this.f7082w2;
                        if (top2 < i12) {
                            if (top2 >= Math.abs(top2 - this.f7084y2)) {
                            }
                        } else if (Math.abs(top2 - i12) < Math.abs(top2 - this.f7084y2)) {
                            i13 = 4;
                        }
                        i13 = 6;
                    } else if (Math.abs(top2 - this.f7081v2) >= Math.abs(top2 - this.f7084y2)) {
                        i13 = 4;
                    }
                } else {
                    if (!this.f7061b) {
                        top = view.getTop();
                        if (Math.abs(top - this.f7082w2) < Math.abs(top - this.f7084y2)) {
                            i13 = 6;
                        }
                    }
                    i13 = 4;
                }
            } else if (this.f7037I2 == 0) {
                top2 = view.getTop();
                if (this.f7061b) {
                    i12 = this.f7082w2;
                    if (top2 < i12) {
                        if (top2 >= Math.abs(top2 - this.f7084y2)) {
                        }
                    } else if (Math.abs(top2 - i12) < Math.abs(top2 - this.f7084y2)) {
                        i13 = 4;
                    }
                    i13 = 6;
                } else if (Math.abs(top2 - this.f7081v2) >= Math.abs(top2 - this.f7084y2)) {
                    i13 = 4;
                }
            } else {
                if (!this.f7061b) {
                    top = view.getTop();
                    if (Math.abs(top - this.f7082w2) < Math.abs(top - this.f7084y2)) {
                        i13 = 6;
                    }
                }
                i13 = 4;
            }
            m3688G(view, i13, false);
            this.f7038J2 = false;
        }
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: s */
    public final boolean mo3654s(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i11 = this.f7033F2;
        if (i11 == 1 && actionMasked == 0) {
            return true;
        }
        C5313e c5313e = this.f7034G2;
        if (c5313e != null && (this.f7030C2 || i11 == 1)) {
            c5313e.m12780i(motionEvent);
        }
        if (actionMasked == 0) {
            this.f7050S2 = -1;
            this.f7051T2 = -1;
            VelocityTracker velocityTracker = this.f7049R2;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f7049R2 = null;
            }
        }
        if (this.f7049R2 == null) {
            this.f7049R2 = VelocityTracker.obtain();
        }
        this.f7049R2.addMovement(motionEvent);
        if (this.f7034G2 != null && ((this.f7030C2 || this.f7033F2 == 1) && actionMasked == 2 && !this.f7036H2)) {
            float fAbs = Math.abs(this.f7051T2 - motionEvent.getY());
            C5313e c5313e2 = this.f7034G2;
            if (fAbs > c5313e2.f24638b) {
                c5313e2.m12773b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f7036H2;
    }

    /* JADX INFO: renamed from: t */
    public final void m3695t() {
        int iM3697v = m3697v();
        if (this.f7061b) {
            this.f7084y2 = Math.max(this.f7044N2 - iM3697v, this.f7081v2);
        } else {
            this.f7084y2 = this.f7044N2 - iM3697v;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX INFO: renamed from: u */
    public final float m3696u() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        float f11;
        float f12 = 0.0f;
        if (this.f7040L != null && (weakReference = this.f7045O2) != null && weakReference.get() != null) {
            View view = (View) this.f7045O2.get();
            if (m3683B() && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                C5377i c5377i = this.f7040L;
                float[] fArr = c5377i.f24948s2;
                float fMo12868a = fArr != null ? fArr[3] : c5377i.f24931b.f24903a.f24968e.mo12868a(c5377i.m12876d());
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    float radius = roundedCorner.getRadius();
                    if (radius <= 0.0f || fMo12868a <= 0.0f) {
                        f11 = 0.0f;
                    } else {
                        f11 = radius / fMo12868a;
                    }
                } else {
                    f11 = 0.0f;
                }
                C5377i c5377i2 = this.f7040L;
                float[] fArr2 = c5377i2.f24948s2;
                float fMo12868a2 = fArr2 != null ? fArr2[0] : c5377i2.f24931b.f24903a.f24969f.mo12868a(c5377i2.m12876d());
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                if (roundedCorner2 != null) {
                    float radius2 = roundedCorner2.getRadius();
                    if (radius2 > 0.0f && fMo12868a2 > 0.0f) {
                        f12 = radius2 / fMo12868a2;
                    }
                }
                return Math.max(f11, f12);
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: v */
    public final int m3697v() {
        int iMin;
        int i11;
        int i12;
        if (this.f7065f) {
            iMin = Math.min(Math.max(this.f7077s, this.f7044N2 - ((this.f7043M2 * 9) / 16)), this.f7041L2);
            i11 = this.f7072n2;
        } else {
            if (!this.f7059Z && !this.f7053V1 && (i12 = this.f7058Y) > 0) {
                return Math.max(this.f7064e, i12 + this.f7035H);
            }
            iMin = this.f7064e;
            i11 = this.f7072n2;
        }
        return iMin + i11;
    }

    /* JADX INFO: renamed from: w */
    public final void m3698w(int i11) {
        if (((View) this.f7045O2.get()) != null) {
            ArrayList arrayList = this.f7048Q2;
            if (arrayList.isEmpty()) {
                return;
            }
            int i12 = this.f7084y2;
            if (i11 <= i12 && i12 != m3699z()) {
                m3699z();
            }
            if (arrayList.size() <= 0) {
                return;
            }
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: z */
    public final int m3699z() {
        if (this.f7061b) {
            return this.f7081v2;
        }
        return Math.max(this.f7080u2, this.f7068j2 ? 0 : this.f7073o2);
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i11;
        this.f7060a = 0;
        int i12 = 1;
        this.f7061b = true;
        this.f7047Q = -1;
        this.f7056X = -1;
        this.f7078s2 = new C4678k(this);
        this.f7083x2 = 0.5f;
        this.f7085z2 = -1.0f;
        this.f7030C2 = true;
        this.f7031D2 = true;
        this.f7033F2 = 4;
        this.f7039K2 = 0.1f;
        this.f7048Q2 = new ArrayList();
        this.f7051T2 = -1;
        this.f7055W2 = new SparseIntArray();
        this.f7057X2 = new C5671b(this, i12);
        this.f7035H = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3985a.f20719d);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f7042M = AbstractC10248r8.m19518a(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(22)) {
            this.f7075q2 = C5381m.m12894b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).m12889a();
        }
        C5381m c5381m = this.f7075q2;
        if (c5381m != null) {
            C5377i c5377i = new C5377i(c5381m);
            this.f7040L = c5377i;
            c5377i.m12879g(context);
            ColorStateList colorStateList = this.f7042M;
            if (colorStateList != null) {
                this.f7040L.m12882j(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f7040L.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m3696u(), 1.0f);
        this.f7079t2 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f7079t2.addUpdateListener(new C4708o(i12, this));
        this.f7085z2 = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f7047Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f7056X = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(10);
        if (typedValuePeekValue != null && (i11 = typedValuePeekValue.data) == -1) {
            m3684C(i11);
        } else {
            m3684C(typedArrayObtainStyledAttributes.getDimensionPixelSize(10, -1));
        }
        boolean z9 = typedArrayObtainStyledAttributes.getBoolean(9, false);
        if (this.f7028A2 != z9) {
            this.f7028A2 = z9;
            if (!z9 && this.f7033F2 == 5) {
                m3685D(4);
            }
            m3689H();
        }
        this.f7059Z = typedArrayObtainStyledAttributes.getBoolean(14, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(7, true);
        if (this.f7061b != z11) {
            this.f7061b = z11;
            if (this.f7045O2 != null) {
                m3695t();
            }
            m3686E((this.f7061b && this.f7033F2 == 6) ? 3 : this.f7033F2);
            m3690I(this.f7033F2, true);
            m3689H();
        }
        this.f7029B2 = typedArrayObtainStyledAttributes.getBoolean(13, false);
        this.f7030C2 = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.f7031D2 = typedArrayObtainStyledAttributes.getBoolean(5, true);
        this.f7060a = typedArrayObtainStyledAttributes.getInt(11, 0);
        float f11 = typedArrayObtainStyledAttributes.getFloat(8, 0.5f);
        if (f11 > 0.0f && f11 < 1.0f) {
            this.f7083x2 = f11;
            if (this.f7045O2 != null) {
                this.f7082w2 = (int) ((1.0f - f11) * this.f7044N2);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(6);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i13 = typedValuePeekValue2.data;
                if (i13 >= 0) {
                    this.f7080u2 = i13;
                    m3690I(this.f7033F2, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, 0);
                if (dimensionPixelOffset >= 0) {
                    this.f7080u2 = dimensionPixelOffset;
                    m3690I(this.f7033F2, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f7063d = typedArrayObtainStyledAttributes.getInt(12, 500);
            this.f7053V1 = typedArrayObtainStyledAttributes.getBoolean(18, false);
            this.f7066h2 = typedArrayObtainStyledAttributes.getBoolean(19, false);
            this.f7067i2 = typedArrayObtainStyledAttributes.getBoolean(20, false);
            this.f7068j2 = typedArrayObtainStyledAttributes.getBoolean(21, true);
            this.f7069k2 = typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.f7070l2 = typedArrayObtainStyledAttributes.getBoolean(16, false);
            this.f7071m2 = typedArrayObtainStyledAttributes.getBoolean(17, false);
            this.f7074p2 = typedArrayObtainStyledAttributes.getBoolean(24, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f7062c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }
}
