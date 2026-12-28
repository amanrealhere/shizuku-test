package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import bz.C1227a;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p111e4.C4178d;
import p111e4.C4179e;
import p257k3.AbstractC6317a;
import p271kx.C6455o;
import p337o5.AbstractC7818a;
import p359ow.C8055d;
import p359ow.C8056e;
import p367p5.C8128c0;
import p367p5.C8159s;
import p367p5.C8168w0;
import p367p5.InterfaceC8166v0;
import p578y9.AbstractC12522mb;
import p600z.C12938f0;

/* JADX INFO: renamed from: androidx.recyclerview.widget.d0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0589d0 {

    /* JADX INFO: renamed from: a */
    public C0588d f2929a;

    /* JADX INFO: renamed from: b */
    public RecyclerView f2930b;

    /* JADX INFO: renamed from: c */
    public final C6455o f2931c;

    /* JADX INFO: renamed from: d */
    public final C6455o f2932d;

    /* JADX INFO: renamed from: e */
    public C8159s f2933e;

    /* JADX INFO: renamed from: f */
    public boolean f2934f;

    /* JADX INFO: renamed from: g */
    public boolean f2935g;

    /* JADX INFO: renamed from: h */
    public final boolean f2936h;

    /* JADX INFO: renamed from: i */
    public final boolean f2937i;

    /* JADX INFO: renamed from: j */
    public int f2938j;

    /* JADX INFO: renamed from: k */
    public boolean f2939k;

    /* JADX INFO: renamed from: l */
    public int f2940l;

    /* JADX INFO: renamed from: m */
    public int f2941m;

    /* JADX INFO: renamed from: n */
    public int f2942n;

    /* JADX INFO: renamed from: o */
    public int f2943o;

    public AbstractC0589d0() {
        C8055d c8055d = new C8055d(this);
        C8056e c8056e = new C8056e(2, this);
        this.f2931c = new C6455o((InterfaceC8166v0) c8055d);
        this.f2932d = new C6455o((InterfaceC8166v0) c8056e);
        this.f2934f = false;
        this.f2935g = false;
        this.f2936h = true;
        this.f2937i = true;
    }

    /* JADX INFO: renamed from: A */
    public static int m1947A(View view) {
        return view.getBottom() + ((C0591e0) view.getLayoutParams()).f2947b.bottom;
    }

    /* JADX INFO: renamed from: C */
    public static int m1948C(View view) {
        return view.getLeft() - ((C0591e0) view.getLayoutParams()).f2947b.left;
    }

    /* JADX INFO: renamed from: D */
    public static int m1949D(View view) {
        Rect rect = ((C0591e0) view.getLayoutParams()).f2947b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    /* JADX INFO: renamed from: E */
    public static int m1950E(View view) {
        Rect rect = ((C0591e0) view.getLayoutParams()).f2947b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    /* JADX INFO: renamed from: F */
    public static int m1951F(View view) {
        return view.getRight() + ((C0591e0) view.getLayoutParams()).f2947b.right;
    }

    /* JADX INFO: renamed from: G */
    public static int m1952G(View view) {
        return view.getTop() - ((C0591e0) view.getLayoutParams()).f2947b.top;
    }

    /* JADX INFO: renamed from: N */
    public static int m1953N(View view) {
        if (view != null) {
            return ((C0591e0) view.getLayoutParams()).f2946a.m1866b();
        }
        Log.e("SeslRecyclerView", "View is null.");
        return -1;
    }

    /* JADX INFO: renamed from: O */
    public static C8128c0 m1954O(Context context, AttributeSet attributeSet, int i11, int i12) {
        C8128c0 c8128c0 = new C8128c0();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7818a.f32637a, i11, i12);
        c8128c0.f34384a = typedArrayObtainStyledAttributes.getInt(0, 1);
        c8128c0.f34385b = typedArrayObtainStyledAttributes.getInt(10, 1);
        c8128c0.f34386c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        c8128c0.f34387d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return c8128c0;
    }

    /* JADX INFO: renamed from: S */
    public static boolean m1955S(int i11, int i12, int i13) {
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        if (i13 > 0 && i11 != i13) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i11;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i11;
        }
        return true;
    }

    /* JADX INFO: renamed from: U */
    public static void m1956U(View view, int i11, int i12, int i13, int i14) {
        C0591e0 c0591e0 = (C0591e0) view.getLayoutParams();
        Rect rect = c0591e0.f2947b;
        view.layout(i11 + rect.left + ((ViewGroup.MarginLayoutParams) c0591e0).leftMargin, i12 + rect.top + ((ViewGroup.MarginLayoutParams) c0591e0).topMargin, (i13 - rect.right) - ((ViewGroup.MarginLayoutParams) c0591e0).rightMargin, (i14 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c0591e0).bottomMargin);
    }

    /* JADX INFO: renamed from: h */
    public static int m1957h(int i11, int i12, int i13) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i12, i13) : size;
        }
        return Math.min(size, Math.max(i12, i13));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    /* JADX INFO: renamed from: x */
    public static int m1958x(int i11, int i12, int i13, int i14, boolean z9) {
        int iMax = Math.max(0, i11 - i13);
        if (z9) {
            if (i14 >= 0) {
                i12 = 1073741824;
            } else if (i14 != -1 || (i12 != Integer.MIN_VALUE && (i12 == 0 || i12 != 1073741824))) {
                i12 = 0;
                i14 = 0;
            } else {
                i14 = iMax;
            }
        } else if (i14 >= 0) {
            i12 = 1073741824;
        } else if (i14 == -1) {
            i14 = iMax;
        } else if (i14 != -2) {
            i12 = 0;
            i14 = 0;
        } else if (i12 == Integer.MIN_VALUE || i12 == 1073741824) {
            i14 = iMax;
            i12 = Integer.MIN_VALUE;
        } else {
            i14 = iMax;
            i12 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i14, i12);
    }

    /* JADX INFO: renamed from: A0 */
    public abstract int mo1668A0(int i11, C0597h0 c0597h0, C0603k0 c0603k0);

    /* JADX INFO: renamed from: B */
    public void mo1959B(Rect rect, View view) {
        RecyclerView.m1760a0(rect, view);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m1960B0(RecyclerView recyclerView) {
        m1961C0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    /* JADX INFO: renamed from: C0 */
    public final void m1961C0(int i11, int i12) {
        this.f2942n = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        this.f2940l = mode;
        if (mode == 0 && !RecyclerView.f2667B5) {
            this.f2942n = 0;
        }
        this.f2943o = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i12);
        this.f2941m = mode2;
        if (mode2 != 0 || RecyclerView.f2667B5) {
            return;
        }
        this.f2943o = 0;
    }

    /* JADX INFO: renamed from: D0 */
    public void mo1672D0(Rect rect, int i11, int i12) {
        int iM1971L = m1971L() + m1969K() + rect.width();
        int iM1968J = m1968J() + m1972M() + rect.height();
        RecyclerView recyclerView = this.f2930b;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        this.f2930b.setMeasuredDimension(m1957h(i11, iM1971L, recyclerView.getMinimumWidth()), m1957h(i12, iM1968J, this.f2930b.getMinimumHeight()));
    }

    /* JADX INFO: renamed from: E0 */
    public final void m1962E0(int i11, int i12) {
        int iM1987w = m1987w();
        if (iM1987w == 0) {
            this.f2930b.m1837t(i11, i12);
            return;
        }
        int i13 = Integer.MIN_VALUE;
        int i14 = Integer.MAX_VALUE;
        int i15 = Integer.MIN_VALUE;
        int i16 = Integer.MAX_VALUE;
        for (int i17 = 0; i17 < iM1987w; i17++) {
            View viewM1985v = m1985v(i17);
            Rect rect = this.f2930b.f2727Q;
            mo1959B(rect, viewM1985v);
            int i18 = rect.left;
            if (i18 < i16) {
                i16 = i18;
            }
            int i19 = rect.right;
            if (i19 > i13) {
                i13 = i19;
            }
            int i21 = rect.top;
            if (i21 < i14) {
                i14 = i21;
            }
            int i22 = rect.bottom;
            if (i22 > i15) {
                i15 = i22;
            }
        }
        this.f2930b.f2727Q.set(i16, i14, i13, i15);
        mo1672D0(this.f2930b.f2727Q, i11, i12);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m1963F0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f2930b = null;
            this.f2929a = null;
            this.f2942n = 0;
            this.f2943o = 0;
        } else {
            this.f2930b = recyclerView;
            this.f2929a = recyclerView.f2830s;
            this.f2942n = recyclerView.getWidth();
            this.f2943o = recyclerView.getHeight();
        }
        this.f2940l = 1073741824;
        this.f2941m = 1073741824;
    }

    /* JADX INFO: renamed from: G0 */
    final boolean m1964G0(View view, int i11, int i12, C0591e0 c0591e0) {
        return (!view.isLayoutRequested() && this.f2936h && m1955S(view.getWidth(), i11, ((ViewGroup.MarginLayoutParams) c0591e0).width) && m1955S(view.getHeight(), i12, ((ViewGroup.MarginLayoutParams) c0591e0).height)) ? false : true;
    }

    /* JADX INFO: renamed from: H */
    public final int m1965H() {
        RecyclerView recyclerView = this.f2930b;
        RecyclerView.Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    /* JADX INFO: renamed from: H0 */
    public boolean mo1710H0() {
        return false;
    }

    /* JADX INFO: renamed from: I */
    public final int m1966I() {
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView != null) {
            return recyclerView.getLayoutDirection();
        }
        Log.e("SeslRecyclerView", "RecyclerView is null.");
        return 0;
    }

    /* JADX INFO: renamed from: I0 */
    public final boolean m1967I0(View view, int i11, int i12, C0591e0 c0591e0) {
        return (this.f2936h && m1955S(view.getMeasuredWidth(), i11, ((ViewGroup.MarginLayoutParams) c0591e0).width) && m1955S(view.getMeasuredHeight(), i12, ((ViewGroup.MarginLayoutParams) c0591e0).height)) ? false : true;
    }

    /* JADX INFO: renamed from: J */
    public final int m1968J() {
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    /* JADX INFO: renamed from: J0 */
    public abstract void mo1711J0(RecyclerView recyclerView, int i11);

    /* JADX INFO: renamed from: K */
    public final int m1969K() {
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    /* JADX INFO: renamed from: K0 */
    public final void m1970K0(C8159s c8159s) {
        C8159s c8159s2 = this.f2933e;
        if (c8159s2 != null && c8159s != c8159s2 && c8159s2.f34499e) {
            c8159s2.m17282i();
        }
        this.f2933e = c8159s;
        RecyclerView recyclerView = this.f2930b;
        RunnableC0605l0 runnableC0605l0 = recyclerView.f2750X2;
        RecyclerView recyclerView2 = runnableC0605l0.f3011s;
        recyclerView2.removeCallbacks(runnableC0605l0);
        runnableC0605l0.f3007c.abortAnimation();
        AbstractC12522mb.m22038i(recyclerView2, 0.0f);
        if (c8159s.f34502h) {
            Log.w("SeslRecyclerView", "An instance of " + c8159s.getClass().getSimpleName() + " was started more than once. Each instance of" + c8159s.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        c8159s.f34496b = recyclerView;
        c8159s.f34497c = this;
        int i11 = c8159s.f34495a;
        if (i11 == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.f2760a3.f2987a = i11;
        c8159s.f34499e = true;
        c8159s.f34498d = true;
        c8159s.f34500f = recyclerView.f2794j2.mo1751r(i11);
        c8159s.f34496b.f2750X2.m2010b();
        c8159s.f34502h = true;
    }

    /* JADX INFO: renamed from: L */
    public final int m1971L() {
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    /* JADX INFO: renamed from: L0 */
    public boolean mo1674L0() {
        return false;
    }

    /* JADX INFO: renamed from: M */
    public final int m1972M() {
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    /* JADX INFO: renamed from: P */
    public int mo1676P(C0597h0 c0597h0, C0603k0 c0603k0) {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView == null || (adapter = recyclerView.f2790i2) == null) {
            return 1;
        }
        if (adapter.seslUseCustomAccessibilityPosition()) {
            if (mo1735f()) {
                return this.f2930b.f2790i2.seslGetAccessibilityItemCount();
            }
            return 1;
        }
        if (mo1735f()) {
            return this.f2930b.f2790i2.getItemCount();
        }
        return 1;
    }

    /* JADX INFO: renamed from: Q */
    public final void m1973Q(Rect rect, View view) {
        Matrix matrix;
        Rect rect2 = ((C0591e0) view.getLayoutParams()).f2947b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f2930b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f2930b.f2786h2;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    /* JADX INFO: renamed from: R */
    public abstract boolean mo1716R();

    /* JADX INFO: renamed from: T */
    public final boolean m1974T(View view, boolean z9) {
        boolean z11 = this.f2931c.m14364x(view) && this.f2932d.m14364x(view);
        return z9 ? z11 : !z11;
    }

    /* JADX INFO: renamed from: V */
    public void mo1891V(int i11) {
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView != null) {
            int iM1940e = recyclerView.f2830s.m1940e();
            for (int i12 = 0; i12 < iM1940e; i12++) {
                recyclerView.f2830s.m1939d(i12).offsetLeftAndRight(i11);
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public void mo1893W(int i11) {
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView != null) {
            int iM1940e = recyclerView.f2830s.m1940e();
            for (int i12 = 0; i12 < iM1940e; i12++) {
                recyclerView.f2830s.m1939d(i12).offsetTopAndBottom(i11);
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public void mo1895X() {
    }

    /* JADX INFO: renamed from: Y */
    public void mo1975Y(RecyclerView recyclerView) {
    }

    /* JADX INFO: renamed from: Z */
    public abstract void mo1724Z(RecyclerView recyclerView);

    /* JADX INFO: renamed from: a0 */
    public View mo1678a0(View view, int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m1976b(View view, int i11, boolean z9) {
        RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(view);
        if (z9 || viewHolderM1758Z.m1872h()) {
            C12938f0 c12938f0 = this.f2930b.f2697H.f3041a;
            C8168w0 c8168w0M17296a = (C8168w0) c12938f0.get(viewHolderM1758Z);
            if (c8168w0M17296a == null) {
                c8168w0M17296a = C8168w0.m17296a();
                c12938f0.put(viewHolderM1758Z, c8168w0M17296a);
            }
            c8168w0M17296a.f34537a |= 1;
        } else {
            this.f2930b.f2697H.m2023c(viewHolderM1758Z);
        }
        C0591e0 c0591e0 = (C0591e0) view.getLayoutParams();
        if (viewHolderM1758Z.m1880p() || viewHolderM1758Z.m1873i()) {
            if (viewHolderM1758Z.m1873i()) {
                viewHolderM1758Z.f2874n.m2004m(viewHolderM1758Z);
            } else {
                viewHolderM1758Z.f2870j &= -33;
            }
            this.f2929a.m1937b(view, i11, view.getLayoutParams(), false);
        } else if (view.getParent() == this.f2930b) {
            C0588d c0588d = this.f2929a;
            C1227a c1227a = c0588d.f2925b;
            int iIndexOfChild = c0588d.f2924a.f3073a.indexOfChild(view);
            int iM2953b = (iIndexOfChild == -1 || c1227a.m2955d(iIndexOfChild)) ? -1 : iIndexOfChild - c1227a.m2953b(iIndexOfChild);
            if (i11 == -1) {
                i11 = this.f2929a.m1940e();
            }
            if (iM2953b == -1) {
                StringBuilder sb2 = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                sb2.append(this.f2930b.indexOfChild(view));
                throw new IllegalStateException(AbstractC6317a.m14165i(this.f2930b, sb2));
            }
            if (iM2953b != i11) {
                AbstractC0589d0 abstractC0589d0 = this.f2930b.f2794j2;
                View viewM1985v = abstractC0589d0.m1985v(iM2953b);
                if (viewM1985v == null) {
                    throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iM2953b + abstractC0589d0.f2930b.toString());
                }
                abstractC0589d0.m1985v(iM2953b);
                abstractC0589d0.f2929a.m1938c(iM2953b);
                C0591e0 c0591e1 = (C0591e0) viewM1985v.getLayoutParams();
                RecyclerView.ViewHolder viewHolderM1758Z2 = RecyclerView.m1758Z(viewM1985v);
                if (viewHolderM1758Z2.m1872h()) {
                    C12938f0 c12938f1 = abstractC0589d0.f2930b.f2697H.f3041a;
                    C8168w0 c8168w0M17296a2 = (C8168w0) c12938f1.get(viewHolderM1758Z2);
                    if (c8168w0M17296a2 == null) {
                        c8168w0M17296a2 = C8168w0.m17296a();
                        c12938f1.put(viewHolderM1758Z2, c8168w0M17296a2);
                    }
                    c8168w0M17296a2.f34537a = 1 | c8168w0M17296a2.f34537a;
                } else {
                    abstractC0589d0.f2930b.f2697H.m2023c(viewHolderM1758Z2);
                }
                abstractC0589d0.f2929a.m1937b(viewM1985v, i11, c0591e1, viewHolderM1758Z2.m1872h());
            }
        } else {
            this.f2929a.m1936a(view, i11, false);
            c0591e0.f2948c = true;
            C8159s c8159s = this.f2933e;
            if (c8159s != null && c8159s.f34499e) {
                c8159s.f34496b.getClass();
                if (RecyclerView.m1757X(view) == c8159s.f34495a) {
                    c8159s.f34500f = view;
                    if (RecyclerView.f2674y5) {
                        Log.d("SeslRecyclerView", "smooth scroll target view has been attached");
                    }
                }
            }
        }
        if (c0591e0.f2949d) {
            if (RecyclerView.f2674y5) {
                Log.d("SeslRecyclerView", "consuming pending invalidate on child " + c0591e0.f2946a);
            }
            viewHolderM1758Z.f2861a.invalidate();
            c0591e0.f2949d = false;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void mo1728b0(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f2930b;
        C0597h0 c0597h0 = recyclerView.f2771d;
        if (accessibilityEvent == null) {
            return;
        }
        boolean z9 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f2930b.canScrollVertically(-1) && !this.f2930b.canScrollHorizontally(-1) && !this.f2930b.canScrollHorizontally(1)) {
            z9 = false;
        }
        accessibilityEvent.setScrollable(z9);
        RecyclerView.Adapter adapter = this.f2930b.f2790i2;
        if (adapter != null) {
            if (adapter.seslUseCustomAccessibilityPosition()) {
                accessibilityEvent.setItemCount(this.f2930b.f2790i2.seslGetAccessibilityItemCount());
            } else {
                accessibilityEvent.setItemCount(this.f2930b.f2790i2.getItemCount());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo1730c(String str) {
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView != null) {
            recyclerView.m1823l(str);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void mo1679c0(C0597h0 c0597h0, C0603k0 c0603k0, C4179e c4179e) {
        AccessibilityNodeInfo accessibilityNodeInfo = c4179e.f21294a;
        if (this.f2930b.canScrollVertically(-1) || this.f2930b.canScrollHorizontally(-1)) {
            c4179e.m11579a(SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
            c4179e.m11586i(true);
            Bundle extras = accessibilityNodeInfo.getExtras();
            if (extras != null) {
                extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-67108865)) | 67108864);
            }
        }
        if (this.f2930b.canScrollVertically(1) || this.f2930b.canScrollHorizontally(1)) {
            c4179e.m11579a(SpenSettingSelectionInfo.FIND_TYPE_WEB);
            c4179e.m11586i(true);
            Bundle extras2 = accessibilityNodeInfo.getExtras();
            if (extras2 != null) {
                extras2.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras2.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-67108865)) | 67108864);
            }
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(mo1676P(c0597h0, c0603k0), mo1708z(c0597h0, c0603k0), false, 0));
    }

    /* JADX INFO: renamed from: d */
    public final void m1977d(Rect rect, View view) {
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.m1808b0(view));
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m1978d0(View view, C4179e c4179e) {
        RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(view);
        if (viewHolderM1758Z == null || viewHolderM1758Z.m1872h()) {
            return;
        }
        C0588d c0588d = this.f2929a;
        if (c0588d.f2926c.contains(viewHolderM1758Z.f2861a)) {
            return;
        }
        RecyclerView recyclerView = this.f2930b;
        mo1680e0(recyclerView.f2771d, recyclerView.f2760a3, view, c4179e);
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo1733e();

    /* JADX INFO: renamed from: e0 */
    public void mo1680e0(C0597h0 c0597h0, C0603k0 c0603k0, View view, C4179e c4179e) {
        int iM1953N = mo1735f() ? m1953N(view) : 0;
        int iM1953N2 = mo1733e() ? m1953N(view) : 0;
        if (this.f2930b.f2790i2.seslUseCustomAccessibilityPosition()) {
            iM1953N = this.f2930b.f2790i2.seslGetAccessibilityItemPosition(iM1953N);
            iM1953N2 = this.f2930b.f2790i2.seslGetAccessibilityItemPosition(iM1953N2);
        }
        c4179e.m11584g(C4178d.m11576b(iM1953N, 1, iM1953N2, 1, false));
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo1735f();

    /* JADX INFO: renamed from: f0 */
    public void mo1681f0(int i11, int i12) {
    }

    /* JADX INFO: renamed from: g */
    public boolean mo1682g(C0591e0 c0591e0) {
        return c0591e0 != null;
    }

    /* JADX INFO: renamed from: g0 */
    public void mo1683g0() {
    }

    /* JADX INFO: renamed from: h0 */
    public void mo1685h0(int i11, int i12) {
    }

    /* JADX INFO: renamed from: i */
    public void mo1737i(int i11, int i12, C0603k0 c0603k0, C0613q c0613q) {
    }

    /* JADX INFO: renamed from: i0 */
    public void mo1687i0(int i11, int i12) {
    }

    /* JADX INFO: renamed from: j */
    public void mo1739j(int i11, C0613q c0613q) {
    }

    /* JADX INFO: renamed from: j0 */
    public void mo1979j0(int i11) {
    }

    /* JADX INFO: renamed from: k */
    public abstract int mo1741k(C0603k0 c0603k0);

    /* JADX INFO: renamed from: k0 */
    public void mo1688k0(RecyclerView recyclerView, int i11, int i12) {
        mo1979j0(i11);
    }

    /* JADX INFO: renamed from: l */
    public abstract int mo1689l(C0603k0 c0603k0);

    /* JADX INFO: renamed from: l0 */
    public abstract void mo1690l0(C0597h0 c0597h0, C0603k0 c0603k0);

    /* JADX INFO: renamed from: m */
    public abstract int mo1691m(C0603k0 c0603k0);

    /* JADX INFO: renamed from: m0 */
    public abstract void mo1692m0(C0603k0 c0603k0);

    /* JADX INFO: renamed from: n */
    public abstract int mo1745n(C0603k0 c0603k0);

    /* JADX INFO: renamed from: n0 */
    public void mo1746n0(Parcelable parcelable) {
    }

    /* JADX INFO: renamed from: o */
    public abstract int mo1693o(C0603k0 c0603k0);

    /* JADX INFO: renamed from: o0 */
    public Parcelable mo1748o0() {
        return null;
    }

    /* JADX INFO: renamed from: p */
    public abstract int mo1695p(C0603k0 c0603k0);

    /* JADX INFO: renamed from: p0 */
    public void mo1911p0(int i11) {
    }

    /* JADX INFO: renamed from: q */
    public final void m1980q(C0597h0 c0597h0) {
        for (int iM1987w = m1987w() - 1; iM1987w >= 0; iM1987w--) {
            View viewM1985v = m1985v(iM1987w);
            RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(viewM1985v);
            if (viewHolderM1758Z.m1879o()) {
                if (RecyclerView.f2674y5) {
                    Log.d("SeslRecyclerView", "ignoring view " + viewHolderM1758Z);
                }
            } else if (!viewHolderM1758Z.m1870f() || viewHolderM1758Z.m1872h() || this.f2930b.f2790i2.hasStableIds()) {
                m1985v(iM1987w);
                this.f2929a.m1938c(iM1987w);
                c0597h0.m2002k(viewM1985v);
                this.f2930b.f2697H.m2023c(viewHolderM1758Z);
            } else {
                if (m1985v(iM1987w) != null) {
                    this.f2929a.m1945j(iM1987w);
                }
                c0597h0.m2001j(viewHolderM1758Z);
            }
        }
    }

    /* JADX INFO: renamed from: q0 */
    public boolean mo1696q0(int i11, Bundle bundle) {
        RecyclerView recyclerView = this.f2930b;
        return mo1981r0(recyclerView.f2771d, recyclerView.f2760a3, i11, bundle);
    }

    /* JADX INFO: renamed from: r */
    public View mo1751r(int i11) {
        int iM1987w = m1987w();
        for (int i12 = 0; i12 < iM1987w; i12++) {
            View viewM1985v = m1985v(i12);
            RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(viewM1985v);
            if (viewHolderM1758Z != null && viewHolderM1758Z.m1866b() == i11 && !viewHolderM1758Z.m1879o() && (this.f2930b.f2760a3.f2993g || !viewHolderM1758Z.m1872h())) {
                return viewM1985v;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062 A[PHI: r8
      0x0062: PHI (r8v8 int) = (r8v5 int), (r8v20 int) binds: [B:27:0x007e, B:19:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: r0 */
    public boolean mo1981r0(C0597h0 c0597h0, C0603k0 c0603k0, int i11, Bundle bundle) {
        int iM1972M;
        int iM1969K;
        float f11;
        if (this.f2930b != null) {
            int iHeight = this.f2943o;
            int iWidth = this.f2942n;
            Rect rect = new Rect();
            if (this.f2930b.getMatrix().isIdentity() && this.f2930b.getGlobalVisibleRect(rect)) {
                iHeight = rect.height();
                iWidth = rect.width();
            }
            if (i11 == 4096) {
                iM1972M = this.f2930b.canScrollVertically(1) ? (iHeight - m1972M()) - m1968J() : 0;
                if (this.f2930b.canScrollHorizontally(1)) {
                    iM1969K = (iWidth - m1969K()) - m1971L();
                } else {
                    iM1969K = 0;
                }
            } else if (i11 != 8192) {
                iM1972M = 0;
                iM1969K = 0;
            } else {
                iM1972M = this.f2930b.canScrollVertically(-1) ? -((iHeight - m1972M()) - m1968J()) : 0;
                if (this.f2930b.canScrollHorizontally(-1)) {
                    iM1969K = -((iWidth - m1969K()) - m1971L());
                } else {
                    iM1969K = 0;
                }
            }
            if (iM1972M != 0 || iM1969K != 0) {
                if (bundle != null) {
                    f11 = bundle.getFloat("androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT", 1.0f);
                    if (f11 < 0.0f) {
                        if (RecyclerView.f2673x5) {
                            throw new IllegalArgumentException("attempting to use ACTION_ARGUMENT_SCROLL_AMOUNT_FLOAT with a negative value (" + f11 + ")");
                        }
                    }
                } else {
                    f11 = 1.0f;
                }
                if (Float.compare(f11, Float.POSITIVE_INFINITY) != 0) {
                    if (Float.compare(1.0f, f11) != 0 && Float.compare(0.0f, f11) != 0) {
                        iM1969K = (int) (iM1969K * f11);
                        iM1972M = (int) (iM1972M * f11);
                    }
                    this.f2930b.m1788K0(iM1969K, iM1972M, true);
                    return true;
                }
                RecyclerView recyclerView = this.f2930b;
                RecyclerView.Adapter adapter = recyclerView.f2790i2;
                if (adapter != null) {
                    if (i11 == 4096) {
                        recyclerView.m1790L0(adapter.getItemCount() - 1);
                        return true;
                    }
                    if (i11 != 8192) {
                        return true;
                    }
                    recyclerView.m1790L0(0);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public abstract C0591e0 mo1697s();

    /* JADX INFO: renamed from: s0 */
    public final void m1982s0() {
        for (int iM1987w = m1987w() - 1; iM1987w >= 0; iM1987w--) {
            this.f2929a.m1945j(iM1987w);
        }
    }

    /* JADX INFO: renamed from: t */
    public C0591e0 mo1699t(Context context, AttributeSet attributeSet) {
        return new C0591e0(context, attributeSet);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m1983t0(C0597h0 c0597h0) {
        for (int iM1987w = m1987w() - 1; iM1987w >= 0; iM1987w--) {
            if (!RecyclerView.m1758Z(m1985v(iM1987w)).m1879o()) {
                View viewM1985v = m1985v(iM1987w);
                if (m1985v(iM1987w) != null) {
                    this.f2929a.m1945j(iM1987w);
                }
                c0597h0.m2000i(viewM1985v);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public C0591e0 mo1701u(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0591e0) {
            return new C0591e0((C0591e0) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0591e0((ViewGroup.MarginLayoutParams) layoutParams) : new C0591e0(layoutParams);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m1984u0(C0597h0 c0597h0) {
        ArrayList arrayList = c0597h0.f2967a;
        int size = arrayList.size();
        for (int i11 = size - 1; i11 >= 0; i11--) {
            View view = ((RecyclerView.ViewHolder) arrayList.get(i11)).f2861a;
            RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(view);
            if (!viewHolderM1758Z.m1879o()) {
                viewHolderM1758Z.m1878n(false);
                if (viewHolderM1758Z.m1874j()) {
                    this.f2930b.removeDetachedView(view, false);
                }
                AbstractC0585b0 abstractC0585b0 = this.f2930b.f2701I2;
                if (abstractC0585b0 != null) {
                    abstractC0585b0.mo1932d(viewHolderM1758Z);
                }
                viewHolderM1758Z.m1878n(true);
                RecyclerView.ViewHolder viewHolderM1758Z2 = RecyclerView.m1758Z(view);
                viewHolderM1758Z2.f2874n = null;
                viewHolderM1758Z2.f2875o = false;
                viewHolderM1758Z2.f2870j &= -33;
                c0597h0.m2001j(viewHolderM1758Z2);
            }
        }
        arrayList.clear();
        ArrayList arrayList2 = c0597h0.f2968b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f2930b.invalidate();
        }
    }

    /* JADX INFO: renamed from: v */
    public final View m1985v(int i11) {
        C0588d c0588d = this.f2929a;
        if (c0588d != null) {
            return c0588d.m1939d(i11);
        }
        return null;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m1986v0(View view, C0597h0 c0597h0) {
        C0588d c0588d = this.f2929a;
        C0617u c0617u = c0588d.f2924a;
        int i11 = c0588d.f2927d;
        if (i11 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i11 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            c0588d.f2927d = 1;
            c0588d.f2928e = view;
            int iIndexOfChild = c0617u.f3073a.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (c0588d.f2925b.m2958g(iIndexOfChild)) {
                    c0588d.m1946k(view);
                }
                c0617u.m2033a(iIndexOfChild);
            }
            c0588d.f2927d = 0;
            c0588d.f2928e = null;
            c0597h0.m2000i(view);
        } catch (Throwable th2) {
            c0588d.f2927d = 0;
            c0588d.f2928e = null;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: w */
    public final int m1987w() {
        C0588d c0588d = this.f2929a;
        if (c0588d != null) {
            return c0588d.m1940e();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX INFO: renamed from: w0 */
    public boolean mo1988w0(RecyclerView recyclerView, View view, Rect rect, boolean z9, boolean z11) {
        int i11;
        int i12;
        int[] iArrM1990y = m1990y(rect, view);
        int i13 = iArrM1990y[0];
        int i14 = iArrM1990y[1];
        if (z11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                Rect rectSeslGetAvailableBounds = this.f2930b.seslGetAvailableBounds();
                if (rectSeslGetAvailableBounds != null) {
                    i11 = rectSeslGetAvailableBounds.top;
                    i12 = this.f2943o - rectSeslGetAvailableBounds.bottom;
                    RecyclerView recyclerView2 = this.f2930b;
                    if (recyclerView2.f2723O4) {
                        i12 -= recyclerView2.f2749W4;
                    }
                } else {
                    i11 = 0;
                    i12 = 0;
                }
                int iM1969K = m1969K();
                int iM1972M = m1972M() + i11;
                int iM1971L = this.f2942n - m1971L();
                int iM1968J = (this.f2943o - m1968J()) - i12;
                Rect rect2 = this.f2930b.f2727Q;
                mo1959B(rect2, focusedChild);
                if (rect2.left - i13 < iM1971L && rect2.right - i13 > iM1969K && rect2.top - i14 < iM1968J && rect2.bottom - i14 > iM1972M) {
                    if (i13 == 0) {
                    }
                    if (z9) {
                        recyclerView.scrollBy(i13, i14);
                        return true;
                    }
                    recyclerView.m1788K0(i13, i14, false);
                    return true;
                }
            }
        } else if (i13 == 0 || i14 != 0) {
            if (z9) {
                recyclerView.scrollBy(i13, i14);
                return true;
            }
            recyclerView.m1788K0(i13, i14, false);
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m1989x0() {
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    /* JADX INFO: renamed from: y */
    public final int[] m1990y(Rect rect, View view) {
        int i11;
        int i12;
        Rect rectSeslGetAvailableBounds = this.f2930b.seslGetAvailableBounds();
        if (rectSeslGetAvailableBounds != null) {
            i11 = rectSeslGetAvailableBounds.top;
            i12 = this.f2943o - rectSeslGetAvailableBounds.bottom;
            RecyclerView recyclerView = this.f2930b;
            if (recyclerView.f2723O4) {
                i12 -= recyclerView.f2749W4;
            }
        } else {
            i11 = 0;
            i12 = 0;
        }
        int iM1969K = m1969K();
        int iM1972M = m1972M() + i11;
        int iM1971L = this.f2942n - m1971L();
        int iM1968J = (this.f2943o - m1968J()) - i12;
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i13 = left - iM1969K;
        int iMin = Math.min(0, i13);
        int i14 = top - iM1972M;
        int iMin2 = Math.min(0, i14);
        int i15 = iWidth - iM1971L;
        int iMax = Math.max(0, i15);
        int iMax2 = Math.max(0, iHeight - iM1968J);
        if (m1966I() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i13, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i15);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i14, iMax2);
        }
        return new int[]{iMax, iMin2};
    }

    /* JADX INFO: renamed from: y0 */
    public abstract int mo1706y0(int i11, C0597h0 c0597h0, C0603k0 c0603k0);

    /* JADX INFO: renamed from: z */
    public int mo1708z(C0597h0 c0597h0, C0603k0 c0603k0) {
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView == null || recyclerView.f2790i2 == null || !mo1733e()) {
            return 1;
        }
        return this.f2930b.f2790i2.getItemCount();
    }

    /* JADX INFO: renamed from: z0 */
    public abstract void mo1753z0(int i11);
}
