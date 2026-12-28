package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p111e4.C4176b;
import p111e4.C4178d;
import p111e4.C4179e;
import p257k3.AbstractC6317a;
import p271kx.C6455o;
import p367p5.C8149n;
import p367p5.C8153p;
import p367p5.C8155q;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: P */
    public static final Set f2639P = Collections.unmodifiableSet(new HashSet(Arrays.asList(17, 66, 33, Integer.valueOf(MOCRLang.THAI))));

    /* JADX INFO: renamed from: E */
    public boolean f2640E;

    /* JADX INFO: renamed from: F */
    public final int f2641F;

    /* JADX INFO: renamed from: G */
    public int[] f2642G;

    /* JADX INFO: renamed from: H */
    public View[] f2643H;

    /* JADX INFO: renamed from: I */
    public final SparseIntArray f2644I;

    /* JADX INFO: renamed from: J */
    public final SparseIntArray f2645J;

    /* JADX INFO: renamed from: K */
    public final C6455o f2646K;

    /* JADX INFO: renamed from: L */
    public final Rect f2647L;

    /* JADX INFO: renamed from: M */
    public int f2648M;

    /* JADX INFO: renamed from: N */
    public int f2649N;

    /* JADX INFO: renamed from: O */
    public int f2650O;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f2640E = false;
        this.f2641F = -1;
        this.f2644I = new SparseIntArray();
        this.f2645J = new SparseIntArray();
        C6455o c6455o = new C6455o(24);
        this.f2646K = c6455o;
        this.f2647L = new Rect();
        this.f2648M = -1;
        this.f2649N = -1;
        this.f2650O = -1;
        int i13 = AbstractC0589d0.m1954O(context, attributeSet, i11, i12).f34385b;
        if (i13 == this.f2641F) {
            return;
        }
        this.f2640E = true;
        if (i13 < 1) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i13, "Span count should be at least 1. Provided "));
        }
        this.f2641F = i13;
        c6455o.m14363w();
        m1989x0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: A0 */
    public final int mo1668A0(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        m1673D1();
        m1700t1();
        return super.mo1668A0(i11, c0597h0, c0603k0);
    }

    /* JADX INFO: renamed from: A1 */
    public final int m1669A1(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        boolean z9 = c0603k0.f2993g;
        C6455o c6455o = this.f2646K;
        if (!z9) {
            c6455o.getClass();
            return i11 % this.f2641F;
        }
        int i12 = this.f2645J.get(i11, -1);
        if (i12 != -1) {
            return i12;
        }
        int iM1993b = c0597h0.m1993b(i11);
        if (iM1993b != -1) {
            c6455o.getClass();
            return iM1993b % this.f2641F;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i11);
        return 0;
    }

    /* JADX INFO: renamed from: B1 */
    public final int m1670B1(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        boolean z9 = c0603k0.f2993g;
        C6455o c6455o = this.f2646K;
        if (!z9) {
            c6455o.getClass();
            return 1;
        }
        int i12 = this.f2644I.get(i11, -1);
        if (i12 != -1) {
            return i12;
        }
        if (c0597h0.m1993b(i11) != -1) {
            c6455o.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i11);
        return 1;
    }

    /* JADX INFO: renamed from: C1 */
    public final void m1671C1(View view, int i11, boolean z9) {
        int iM1958x;
        int iM1958x2;
        C8149n c8149n = (C8149n) view.getLayoutParams();
        Rect rect = c8149n.f2947b;
        int i12 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c8149n).topMargin + ((ViewGroup.MarginLayoutParams) c8149n).bottomMargin;
        int i13 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c8149n).leftMargin + ((ViewGroup.MarginLayoutParams) c8149n).rightMargin;
        int iM1707y1 = m1707y1(c8149n.f34460e, c8149n.f34461f);
        if (this.f2655p == 1) {
            iM1958x2 = AbstractC0589d0.m1958x(iM1707y1, i11, i13, ((ViewGroup.MarginLayoutParams) c8149n).width, false);
            iM1958x = AbstractC0589d0.m1958x(this.f2657r.mo12700q(), this.f2941m, i12, ((ViewGroup.MarginLayoutParams) c8149n).height, true);
        } else {
            int iM1958x3 = AbstractC0589d0.m1958x(iM1707y1, i11, i12, ((ViewGroup.MarginLayoutParams) c8149n).height, false);
            int iM1958x4 = AbstractC0589d0.m1958x(this.f2657r.mo12700q(), this.f2940l, i13, ((ViewGroup.MarginLayoutParams) c8149n).width, true);
            iM1958x = iM1958x3;
            iM1958x2 = iM1958x4;
        }
        C0591e0 c0591e0 = (C0591e0) view.getLayoutParams();
        if (z9 ? m1967I0(view, iM1958x2, iM1958x, c0591e0) : m1964G0(view, iM1958x2, iM1958x, c0591e0)) {
            view.measure(iM1958x2, iM1958x);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: D0 */
    public final void mo1672D0(Rect rect, int i11, int i12) {
        int iM1957h;
        int iM1957h2;
        if (this.f2642G == null) {
            super.mo1672D0(rect, i11, i12);
        }
        int iM1971L = m1971L() + m1969K();
        int iM1968J = m1968J() + m1972M();
        if (this.f2655p == 1) {
            int iHeight = rect.height() + iM1968J;
            RecyclerView recyclerView = this.f2930b;
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            iM1957h2 = AbstractC0589d0.m1957h(i12, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.f2642G;
            iM1957h = AbstractC0589d0.m1957h(i11, iArr[iArr.length - 1] + iM1971L, this.f2930b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iM1971L;
            RecyclerView recyclerView2 = this.f2930b;
            WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
            iM1957h = AbstractC0589d0.m1957h(i11, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.f2642G;
            iM1957h2 = AbstractC0589d0.m1957h(i12, iArr2[iArr2.length - 1] + iM1968J, this.f2930b.getMinimumHeight());
        }
        this.f2930b.setMeasuredDimension(iM1957h, iM1957h2);
    }

    /* JADX INFO: renamed from: D1 */
    public final void m1673D1() {
        int iM1968J;
        int iM1972M;
        if (this.f2655p == 1) {
            iM1968J = this.f2942n - m1971L();
            iM1972M = m1969K();
        } else {
            iM1968J = this.f2943o - m1968J();
            iM1972M = m1972M();
        }
        m1698s1(iM1968J - iM1972M);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: L0 */
    public final boolean mo1674L0() {
        return this.f2665z == null && !this.f2640E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: N0 */
    public final void mo1675N0(C0603k0 c0603k0, C0615s c0615s, C0613q c0613q) {
        int i11;
        int i12 = this.f2641F;
        for (int i13 = 0; i13 < this.f2641F && (i11 = c0615s.f3063d) >= 0 && i11 < c0603k0.m2008b() && i12 > 0; i13++) {
            c0613q.m2026a(c0615s.f3063d, Math.max(0, c0615s.f3066g));
            this.f2646K.getClass();
            i12--;
            c0615s.f3063d += c0615s.f3064e;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: P */
    public final int mo1676P(C0597h0 c0597h0, C0603k0 c0603k0) {
        if (this.f2655p == 0) {
            return Math.min(this.f2641F, m1965H());
        }
        if (c0603k0.m2008b() < 1) {
            return 0;
        }
        return m1709z1(c0603k0.m2008b() - 1, c0597h0, c0603k0) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: X0 */
    public final View mo1677X0(C0597h0 c0597h0, C0603k0 c0603k0, boolean z9, boolean z11) {
        int i11;
        int i12 = 0;
        int iMax = Math.max(m1987w(), 0);
        if (z11) {
            i12 = iMax - 1;
            iMax = -1;
            i11 = -1;
        } else {
            i11 = 1;
        }
        int iM2008b = c0603k0.m2008b();
        m1717R0();
        int iMo12699p = this.f2657r.mo12699p();
        int iMo12695l = this.f2657r.mo12695l();
        View view = null;
        View view2 = null;
        while (i12 != iMax) {
            View viewM1985v = m1985v(i12);
            int iM1953N = AbstractC0589d0.m1953N(viewM1985v);
            if (iM1953N >= 0 && iM1953N < iM2008b && m1669A1(iM1953N, c0597h0, c0603k0) == 0) {
                if (((C0591e0) viewM1985v.getLayoutParams()).f2946a.m1872h()) {
                    if (view2 == null) {
                        view2 = viewM1985v;
                    }
                } else {
                    if (this.f2657r.mo12693j(viewM1985v) < iMo12695l && this.f2657r.mo12690g(viewM1985v) > iMo12699p) {
                        return viewM1985v;
                    }
                    if (view == null) {
                        view = viewM1985v;
                    }
                }
            }
            i12 += i11;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x00ff A[PHI: r19 r21
      0x00ff: PHI (r19v8 int) = (r19v5 int), (r19v5 int), (r8v1 int) binds: [B:70:0x00f3, B:76:0x00fd, B:55:0x00c2] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r21v1 int) = (r21v0 int), (r21v0 int), (r21v2 int) binds: [B:70:0x00f3, B:76:0x00fd, B:55:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x0105  */
    /* JADX WARN: Code duplicated, block: B:81:0x0119  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e2, code lost:
    
        if (r13 == (r2 > r15)) goto L59;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View mo1678a0(View view, int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        View viewM1789L;
        int iM1987w;
        int i12;
        int iM1987w2;
        View view2;
        View view3;
        int i13;
        C0597h0 c0597h1 = c0597h0;
        C0603k0 c0603k1 = c0603k0;
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView == null || (viewM1789L = recyclerView.m1789L(view)) == null || this.f2929a.f2926c.contains(viewM1789L)) {
            viewM1789L = null;
        }
        if (viewM1789L != null) {
            C8149n c8149n = (C8149n) viewM1789L.getLayoutParams();
            int i14 = c8149n.f34460e;
            int i15 = c8149n.f34461f + i14;
            if (super.mo1678a0(view, i11, c0597h0, c0603k0) != null) {
                if ((m1715Q0(i11) == 1) != this.f2660u) {
                    iM1987w2 = m1987w() - 1;
                    iM1987w = -1;
                    i12 = -1;
                } else {
                    iM1987w = m1987w();
                    i12 = 1;
                    iM1987w2 = 0;
                }
                boolean z9 = this.f2655p == 1 && m1736f1();
                int iM1709z1 = m1709z1(iM1987w2, c0597h1, c0603k1);
                View view4 = null;
                int i16 = -1;
                int i17 = -1;
                int iMin = 0;
                int i18 = iM1987w2;
                int iMin2 = 0;
                View view5 = null;
                while (true) {
                    view2 = view5;
                    if (i18 == iM1987w) {
                        break;
                    }
                    int iM1709z2 = m1709z1(i18, c0597h1, c0603k1);
                    View viewM1985v = m1985v(i18);
                    if (viewM1985v == viewM1789L) {
                        break;
                    }
                    if (!viewM1985v.hasFocusable() || iM1709z2 == iM1709z1) {
                        C8149n c8149n2 = (C8149n) viewM1985v.getLayoutParams();
                        int i19 = c8149n2.f34460e;
                        view3 = viewM1789L;
                        int i21 = c8149n2.f34461f + i19;
                        if (viewM1985v.hasFocusable() && i19 == i14 && i21 == i15) {
                            return viewM1985v;
                        }
                        if (!(viewM1985v.hasFocusable() && view4 == null) && (viewM1985v.hasFocusable() || view2 != null)) {
                            i13 = iM1987w;
                            int iMin3 = Math.min(i21, i15) - Math.max(i19, i14);
                            if (!viewM1985v.hasFocusable()) {
                                if (view4 == null) {
                                    iMin = iMin;
                                    if (m1974T(viewM1985v, false)) {
                                        if (iMin3 <= iMin2) {
                                            if (iMin3 == iMin2) {
                                                if (z9 == (i19 > i16)) {
                                                    if (viewM1985v.hasFocusable()) {
                                                        int i22 = c8149n2.f34460e;
                                                        view4 = viewM1985v;
                                                        iMin = Math.min(i21, i15) - Math.max(i19, i14);
                                                        i17 = i22;
                                                    } else {
                                                        int i23 = c8149n2.f34460e;
                                                        view5 = viewM1985v;
                                                        i16 = i23;
                                                        iMin2 = Math.min(i21, i15) - Math.max(i19, i14);
                                                    }
                                                }
                                            }
                                        } else if (viewM1985v.hasFocusable()) {
                                            int i24 = c8149n2.f34460e;
                                            view4 = viewM1985v;
                                            iMin = Math.min(i21, i15) - Math.max(i19, i14);
                                            i17 = i24;
                                        } else {
                                            int i25 = c8149n2.f34460e;
                                            view5 = viewM1985v;
                                            i16 = i25;
                                            iMin2 = Math.min(i21, i15) - Math.max(i19, i14);
                                        }
                                        i18 += i12;
                                        c0597h1 = c0597h0;
                                        c0603k1 = c0603k0;
                                        viewM1789L = view3;
                                        iMin = iMin;
                                        iM1987w = i13;
                                    }
                                }
                                view5 = view2;
                                i18 += i12;
                                c0597h1 = c0597h0;
                                c0603k1 = c0603k0;
                                viewM1789L = view3;
                                iMin = iMin;
                                iM1987w = i13;
                            } else if (iMin3 <= iMin) {
                                if (iMin3 == iMin) {
                                }
                            }
                        } else {
                            i13 = iM1987w;
                        }
                        if (viewM1985v.hasFocusable()) {
                            int i26 = c8149n2.f34460e;
                            view4 = viewM1985v;
                            iMin = Math.min(i21, i15) - Math.max(i19, i14);
                            i17 = i26;
                            view5 = view2;
                        } else {
                            int i27 = c8149n2.f34460e;
                            view5 = viewM1985v;
                            i16 = i27;
                            iMin2 = Math.min(i21, i15) - Math.max(i19, i14);
                        }
                        i18 += i12;
                        c0597h1 = c0597h0;
                        c0603k1 = c0603k0;
                        viewM1789L = view3;
                        iMin = iMin;
                        iM1987w = i13;
                    } else {
                        if (view4 != null) {
                            break;
                        }
                        view3 = viewM1789L;
                        i13 = iM1987w;
                    }
                    view5 = view2;
                    i18 += i12;
                    c0597h1 = c0597h0;
                    c0603k1 = c0603k0;
                    viewM1789L = view3;
                    iMin = iMin;
                    iM1987w = i13;
                }
                return view4 != null ? view4 : view2;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: c0 */
    public final void mo1679c0(C0597h0 c0597h0, C0603k0 c0603k0, C4179e c4179e) {
        super.mo1679c0(c0597h0, c0603k0, c4179e);
        c4179e.m11583f("android.widget.GridView");
        RecyclerView.Adapter adapter = this.f2930b.f2790i2;
        if (adapter == null || adapter.getItemCount() <= 1) {
            return;
        }
        c4179e.m11580b(C4176b.f21287r);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: e0 */
    public final void mo1680e0(C0597h0 c0597h0, C0603k0 c0603k0, View view, C4179e c4179e) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C8149n)) {
            m1978d0(view, c4179e);
            return;
        }
        C8149n c8149n = (C8149n) layoutParams;
        int iM1709z1 = m1709z1(c8149n.f2946a.m1866b(), c0597h0, c0603k0);
        if (this.f2655p == 0) {
            c4179e.m11584g(C4178d.m11576b(c8149n.f34460e, c8149n.f34461f, iM1709z1, 1, false));
        } else {
            c4179e.m11584g(C4178d.m11576b(iM1709z1, 1, c8149n.f34460e, c8149n.f34461f, false));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: f0 */
    public final void mo1681f0(int i11, int i12) {
        C6455o c6455o = this.f2646K;
        c6455o.m14363w();
        ((SparseIntArray) c6455o.f28243c).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: g */
    public final boolean mo1682g(C0591e0 c0591e0) {
        return c0591e0 instanceof C8149n;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: g0 */
    public final void mo1683g0() {
        C6455o c6455o = this.f2646K;
        c6455o.m14363w();
        ((SparseIntArray) c6455o.f28243c).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: g1 */
    public final void mo1684g1(C0597h0 c0597h0, C0603k0 c0603k0, C0615s c0615s, C8155q c8155q) {
        int i11;
        int i12;
        int i13;
        int iMo12692i;
        int iM1969K;
        int iMo12692i2;
        int iM1958x;
        int iM1958x2;
        boolean z9;
        int i14;
        View viewM2032b;
        int iMo12698o = this.f2657r.mo12698o();
        boolean z11 = iMo12698o != 1073741824;
        int i15 = m1987w() > 0 ? this.f2642G[this.f2641F] : 0;
        if (z11) {
            m1673D1();
        }
        boolean z12 = c0615s.f3064e == 1;
        int iM1670B1 = !z12 ? m1670B1(c0615s.f3063d, c0597h0, c0603k0) + m1669A1(c0615s.f3063d, c0597h0, c0603k0) : this.f2641F;
        int i16 = 0;
        while (i16 < this.f2641F && (i14 = c0615s.f3063d) >= 0 && i14 < c0603k0.m2008b() && iM1670B1 > 0) {
            int i17 = c0615s.f3063d;
            int iM1670B2 = m1670B1(i17, c0597h0, c0603k0);
            if (iM1670B2 > this.f2641F) {
                throw new IllegalArgumentException(AbstractC6317a.m14169m(AbstractC2834b.m8502s("Item at position ", " requires ", " spans but GridLayoutManager has only ", i17, iM1670B2), this.f2641F, " spans."));
            }
            iM1670B1 -= iM1670B2;
            if (iM1670B1 < 0 || (viewM2032b = c0615s.m2032b(c0597h0)) == null) {
                break;
            }
            this.f2643H[i16] = viewM2032b;
            i16++;
        }
        if (i16 == 0) {
            c8155q.f34481b = true;
            return;
        }
        if (z12) {
            i13 = 1;
            i12 = i16;
            i11 = 0;
        } else {
            i11 = i16 - 1;
            i12 = -1;
            i13 = -1;
        }
        int i18 = 0;
        while (i11 != i12) {
            View view = this.f2643H[i11];
            C8149n c8149n = (C8149n) view.getLayoutParams();
            int iM1670B3 = m1670B1(AbstractC0589d0.m1953N(view), c0597h0, c0603k0);
            c8149n.f34461f = iM1670B3;
            c8149n.f34460e = i18;
            i18 += iM1670B3;
            i11 += i13;
        }
        float f11 = 0.0f;
        int i19 = 0;
        for (int i21 = 0; i21 < i16; i21++) {
            View view2 = this.f2643H[i21];
            if (c0615s.f3070k != null) {
                z9 = false;
                if (z12) {
                    m1976b(view2, -1, true);
                } else {
                    m1976b(view2, 0, true);
                }
            } else if (z12) {
                z9 = false;
                m1976b(view2, -1, false);
            } else {
                z9 = false;
                m1976b(view2, 0, false);
            }
            m1977d(this.f2647L, view2);
            m1671C1(view2, iMo12698o, z9);
            int iMo12691h = this.f2657r.mo12691h(view2);
            if (iMo12691h > i19) {
                i19 = iMo12691h;
            }
            float fMo12692i = (this.f2657r.mo12692i(view2) * 1.0f) / ((C8149n) view2.getLayoutParams()).f34461f;
            if (fMo12692i > f11) {
                f11 = fMo12692i;
            }
        }
        if (z11) {
            m1698s1(Math.max(Math.round(f11 * this.f2641F), i15));
            i19 = 0;
            for (int i22 = 0; i22 < i16; i22++) {
                View view3 = this.f2643H[i22];
                m1671C1(view3, 1073741824, true);
                int iMo12691h2 = this.f2657r.mo12691h(view3);
                if (iMo12691h2 > i19) {
                    i19 = iMo12691h2;
                }
            }
        }
        for (int i23 = 0; i23 < i16; i23++) {
            View view4 = this.f2643H[i23];
            if (this.f2657r.mo12691h(view4) != i19) {
                C8149n c8149n2 = (C8149n) view4.getLayoutParams();
                Rect rect = c8149n2.f2947b;
                int i24 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c8149n2).topMargin + ((ViewGroup.MarginLayoutParams) c8149n2).bottomMargin;
                int i25 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c8149n2).leftMargin + ((ViewGroup.MarginLayoutParams) c8149n2).rightMargin;
                int iM1707y1 = m1707y1(c8149n2.f34460e, c8149n2.f34461f);
                if (this.f2655p == 1) {
                    iM1958x2 = AbstractC0589d0.m1958x(iM1707y1, 1073741824, i25, ((ViewGroup.MarginLayoutParams) c8149n2).width, false);
                    iM1958x = View.MeasureSpec.makeMeasureSpec(i19 - i24, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i19 - i25, 1073741824);
                    iM1958x = AbstractC0589d0.m1958x(iM1707y1, 1073741824, i24, ((ViewGroup.MarginLayoutParams) c8149n2).height, false);
                    iM1958x2 = iMakeMeasureSpec;
                }
                if (m1967I0(view4, iM1958x2, iM1958x, (C0591e0) view4.getLayoutParams())) {
                    view4.measure(iM1958x2, iM1958x);
                }
            }
        }
        int iM1972M = 0;
        c8155q.f34480a = i19;
        if (this.f2655p != 1) {
            if (c0615s.f3065f == -1) {
                int i26 = c0615s.f3061b;
                iM1969K = i26 - i19;
                iMo12692i = i26;
            } else {
                int i27 = c0615s.f3061b;
                iMo12692i = i27 + i19;
                iM1969K = i27;
            }
            iMo12692i2 = iM1972M;
        } else if (c0615s.f3065f == -1) {
            iMo12692i2 = c0615s.f3061b;
            iM1972M = iMo12692i2 - i19;
            iM1969K = 0;
            iMo12692i = 0;
        } else {
            int i28 = c0615s.f3061b;
            iMo12692i = 0;
            iM1972M = i28;
            iMo12692i2 = i28 + i19;
            iM1969K = 0;
        }
        for (int i29 = 0; i29 < i16; i29++) {
            View view5 = this.f2643H[i29];
            C8149n c8149n3 = (C8149n) view5.getLayoutParams();
            if (this.f2655p != 1) {
                iM1972M = m1972M() + this.f2642G[c8149n3.f34460e];
                iMo12692i2 = this.f2657r.mo12692i(view5) + iM1972M;
            } else if (m1736f1()) {
                int iM1969K2 = m1969K() + this.f2642G[this.f2641F - c8149n3.f34460e];
                iMo12692i = iM1969K2;
                iM1969K = iM1969K2 - this.f2657r.mo12692i(view5);
            } else {
                iM1969K = m1969K() + this.f2642G[c8149n3.f34460e];
                iMo12692i = this.f2657r.mo12692i(view5) + iM1969K;
            }
            AbstractC0589d0.m1956U(view5, iM1969K, iM1972M, iMo12692i, iMo12692i2);
            if (c8149n3.f2946a.m1872h() || c8149n3.f2946a.m1875k()) {
                c8155q.f34482c = true;
            }
            c8155q.f34483d = view5.hasFocusable() | c8155q.f34483d;
        }
        Arrays.fill(this.f2643H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: h0 */
    public final void mo1685h0(int i11, int i12) {
        C6455o c6455o = this.f2646K;
        c6455o.m14363w();
        ((SparseIntArray) c6455o.f28243c).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: h1 */
    public final void mo1686h1(C0597h0 c0597h0, C0603k0 c0603k0, C8153p c8153p, int i11) {
        m1673D1();
        if (c0603k0.m2008b() > 0 && !c0603k0.f2993g) {
            boolean z9 = i11 == 1;
            int iM1669A1 = m1669A1(c8153p.f34474b, c0597h0, c0603k0);
            if (z9) {
                while (iM1669A1 > 0) {
                    int i12 = c8153p.f34474b;
                    if (i12 <= 0) {
                        break;
                    }
                    int i13 = i12 - 1;
                    c8153p.f34474b = i13;
                    iM1669A1 = m1669A1(i13, c0597h0, c0603k0);
                }
            } else {
                int iM2008b = c0603k0.m2008b() - 1;
                int i14 = c8153p.f34474b;
                while (i14 < iM2008b) {
                    int i15 = i14 + 1;
                    int iM1669A2 = m1669A1(i15, c0597h0, c0603k0);
                    if (iM1669A2 <= iM1669A1) {
                        break;
                    }
                    i14 = i15;
                    iM1669A1 = iM1669A2;
                }
                c8153p.f34474b = i14;
            }
        }
        m1700t1();
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: i0 */
    public final void mo1687i0(int i11, int i12) {
        C6455o c6455o = this.f2646K;
        c6455o.m14363w();
        ((SparseIntArray) c6455o.f28243c).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: k0 */
    public final void mo1688k0(RecyclerView recyclerView, int i11, int i12) {
        C6455o c6455o = this.f2646K;
        c6455o.m14363w();
        ((SparseIntArray) c6455o.f28243c).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: l */
    public final int mo1689l(C0603k0 c0603k0) {
        return m1713O0(c0603k0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: l0 */
    public final void mo1690l0(C0597h0 c0597h0, C0603k0 c0603k0) {
        boolean z9 = c0603k0.f2993g;
        SparseIntArray sparseIntArray = this.f2645J;
        SparseIntArray sparseIntArray2 = this.f2644I;
        if (z9) {
            int iM1987w = m1987w();
            for (int i11 = 0; i11 < iM1987w; i11++) {
                C8149n c8149n = (C8149n) m1985v(i11).getLayoutParams();
                int iM1866b = c8149n.f2946a.m1866b();
                sparseIntArray2.put(iM1866b, c8149n.f34461f);
                sparseIntArray.put(iM1866b, c8149n.f34460e);
            }
        }
        super.mo1690l0(c0597h0, c0603k0);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: m */
    public final int mo1691m(C0603k0 c0603k0) {
        return m1714P0(c0603k0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: m0 */
    public final void mo1692m0(C0603k0 c0603k0) {
        View viewMo1751r;
        super.mo1692m0(c0603k0);
        this.f2640E = false;
        int i11 = this.f2648M;
        if (i11 == -1 || (viewMo1751r = mo1751r(i11)) == null) {
            return;
        }
        viewMo1751r.sendAccessibilityEvent(67108864);
        this.f2648M = -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: o */
    public final int mo1693o(C0603k0 c0603k0) {
        return m1713O0(c0603k0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: o1 */
    public final void mo1694o1(boolean z9) {
        if (z9) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo1694o1(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: p */
    public final int mo1695p(C0603k0 c0603k0) {
        return m1714P0(c0603k0);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:126:0x01af A[EDGE_INSN: B:126:0x01af->B:170:0x0282 BREAK  A[LOOP:2: B:130:0x01bf->B:139:0x01e8]] */
    /* JADX WARN: Code duplicated, block: B:127:0x01b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:135:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e0 A[LOOP:3: B:133:0x01cd->B:138:0x01e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:146:0x0219  */
    /* JADX WARN: Code duplicated, block: B:147:0x021b  */
    /* JADX WARN: Code duplicated, block: B:149:0x021e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x022d  */
    /* JADX WARN: Code duplicated, block: B:157:0x023b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0249  */
    /* JADX WARN: Code duplicated, block: B:167:0x0268  */
    /* JADX WARN: Code duplicated, block: B:171:0x0284  */
    /* JADX WARN: Code duplicated, block: B:210:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:? A[LOOP:4: B:141:0x01f3->B:215:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x024f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0274 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:? A[LOOP:7: B:165:0x0262->B:225:?, LOOP_END, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: q0 */
    public final boolean mo1696q0(int i11, Bundle bundle) {
        View viewM1985v;
        RecyclerView.ViewHolder viewHolderM1807Y;
        int iIntValue;
        int i12;
        TreeMap treeMap;
        int i13;
        Iterator it;
        Integer num;
        int iIntValue2;
        Iterator it2;
        Integer num2;
        TreeMap treeMap2;
        int i14;
        Iterator it3;
        Integer num3;
        int iIntValue3;
        Iterator it4;
        Integer num4;
        if (i11 == C4176b.f21287r.m11571a() && i11 != -1) {
            int i15 = 0;
            while (true) {
                if (i15 >= m1987w()) {
                    viewM1985v = null;
                    break;
                }
                View viewM1985v2 = m1985v(i15);
                Objects.requireNonNull(viewM1985v2);
                if (viewM1985v2.isAccessibilityFocused()) {
                    viewM1985v = m1985v(i15);
                    break;
                }
                i15++;
            }
            if (viewM1985v != null && bundle != null) {
                int i16 = bundle.getInt("android.view.accessibility.action.ARGUMENT_DIRECTION_INT", -1);
                if (f2639P.contains(Integer.valueOf(i16)) && (viewHolderM1807Y = this.f2930b.m1807Y(viewM1985v)) != null) {
                    RecyclerView recyclerView = viewHolderM1807Y.f2878r;
                    int iM1805U = recyclerView == null ? -1 : recyclerView.m1805U(viewHolderM1807Y);
                    int iM1703v1 = m1703v1(iM1805U);
                    int iM1702u1 = m1702u1(iM1805U);
                    if (iM1703v1 >= 0 && iM1702u1 >= 0) {
                        if (!m1704w1(iM1805U).contains(Integer.valueOf(this.f2649N)) || !m1705x1(m1702u1(iM1805U), iM1805U).contains(Integer.valueOf(this.f2650O))) {
                            this.f2649N = iM1703v1;
                            this.f2650O = iM1702u1;
                        }
                        int i17 = this.f2649N;
                        if (i17 == -1) {
                            i17 = iM1703v1;
                        }
                        int i18 = this.f2650O;
                        if (i18 != -1) {
                            iM1702u1 = i18;
                        }
                        if (i16 == 17) {
                            iIntValue = iM1805U - 1;
                            while (true) {
                                if (iIntValue >= 0) {
                                    int iM1703v2 = m1703v1(iIntValue);
                                    int iM1702u2 = m1702u1(iIntValue);
                                    if (iM1703v2 >= 0 && iM1702u2 >= 0) {
                                        if (this.f2655p != 1) {
                                            if (m1704w1(iIntValue).contains(Integer.valueOf(i17)) && iM1702u2 < iM1702u1) {
                                                this.f2650O = iM1702u2;
                                                break;
                                            }
                                            iIntValue--;
                                        } else {
                                            if ((iM1703v2 == i17 && iM1702u2 < iM1702u1) || iM1703v2 < i17) {
                                                this.f2649N = iM1703v2;
                                                this.f2650O = iM1702u2;
                                                break;
                                            }
                                            iIntValue--;
                                        }
                                    }
                                }
                                iIntValue = -1;
                                break;
                            }
                            if (iIntValue == -1) {
                                if (i16 == 17) {
                                    if (i16 == 66) {
                                        if (iM1703v1 < 0) {
                                            treeMap = new TreeMap();
                                            i13 = 0;
                                            loop5: while (true) {
                                                if (i13 < m1965H()) {
                                                    it2 = m1704w1(i13).iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            num2 = (Integer) it2.next();
                                                            if (num2.intValue() < 0) {
                                                                if (!treeMap.containsKey(num2)) {
                                                                    treeMap.put(num2, Integer.valueOf(i13));
                                                                }
                                                            }
                                                        } else {
                                                            i13++;
                                                        }
                                                    }
                                                } else {
                                                    it = treeMap.keySet().iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            num = (Integer) it.next();
                                                            iIntValue2 = num.intValue();
                                                            if (iIntValue2 > iM1703v1) {
                                                                iIntValue = ((Integer) treeMap.get(num)).intValue();
                                                                this.f2649N = iIntValue2;
                                                                this.f2650O = 0;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                iIntValue = -1;
                                                break;
                                            }
                                        }
                                        iIntValue = -1;
                                        break;
                                    }
                                } else {
                                    if (iM1703v1 < 0) {
                                        treeMap2 = new TreeMap(Collections.reverseOrder());
                                        i14 = 0;
                                        loop2: while (true) {
                                            if (i14 < m1965H()) {
                                                it4 = m1704w1(i14).iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        num4 = (Integer) it4.next();
                                                        if (num4.intValue() < 0) {
                                                            treeMap2.put(num4, Integer.valueOf(i14));
                                                        }
                                                    } else {
                                                        i14++;
                                                    }
                                                }
                                            } else {
                                                it3 = treeMap2.keySet().iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        num3 = (Integer) it3.next();
                                                        iIntValue3 = num3.intValue();
                                                        if (iIntValue3 < iM1703v1) {
                                                            iIntValue = ((Integer) treeMap2.get(num3)).intValue();
                                                            this.f2649N = iIntValue3;
                                                            this.f2650O = m1702u1(iIntValue);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            iIntValue = -1;
                                            break;
                                        }
                                    }
                                    iIntValue = -1;
                                    break;
                                }
                            }
                            if (iIntValue != -1) {
                                mo1753z0(iIntValue);
                                this.f2648M = iIntValue;
                                return true;
                            }
                        } else if (i16 == 33) {
                            iIntValue = iM1805U - 1;
                            while (true) {
                                if (iIntValue >= 0) {
                                    int iM1703v3 = m1703v1(iIntValue);
                                    int iM1702u3 = m1702u1(iIntValue);
                                    if (iM1703v3 >= 0 && iM1702u3 >= 0) {
                                        if (this.f2655p != 1) {
                                            if (iM1703v3 < i17 && iM1702u3 == iM1702u1) {
                                                this.f2649N = ((Integer) Collections.max(m1704w1(iIntValue))).intValue();
                                                break;
                                            }
                                            iIntValue--;
                                        } else {
                                            if (iM1703v3 < i17 && m1705x1(m1702u1(iIntValue), iIntValue).contains(Integer.valueOf(iM1702u1))) {
                                                this.f2649N = iM1703v3;
                                                break;
                                            }
                                            iIntValue--;
                                        }
                                    }
                                }
                                iIntValue = -1;
                                break;
                            }
                            if (iIntValue == -1) {
                                if (i16 == 17) {
                                    if (i16 == 66) {
                                        if (iM1703v1 < 0) {
                                            treeMap = new TreeMap();
                                            i13 = 0;
                                            loop5: while (true) {
                                                if (i13 < m1965H()) {
                                                    it2 = m1704w1(i13).iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            num2 = (Integer) it2.next();
                                                            if (num2.intValue() < 0) {
                                                                if (!treeMap.containsKey(num2)) {
                                                                    treeMap.put(num2, Integer.valueOf(i13));
                                                                }
                                                            }
                                                        } else {
                                                            i13++;
                                                        }
                                                    }
                                                } else {
                                                    it = treeMap.keySet().iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            num = (Integer) it.next();
                                                            iIntValue2 = num.intValue();
                                                            if (iIntValue2 > iM1703v1) {
                                                                iIntValue = ((Integer) treeMap.get(num)).intValue();
                                                                this.f2649N = iIntValue2;
                                                                this.f2650O = 0;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                iIntValue = -1;
                                                break;
                                            }
                                        }
                                        iIntValue = -1;
                                        break;
                                    }
                                } else {
                                    if (iM1703v1 < 0) {
                                        treeMap2 = new TreeMap(Collections.reverseOrder());
                                        i14 = 0;
                                        loop2: while (true) {
                                            if (i14 < m1965H()) {
                                                it4 = m1704w1(i14).iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        num4 = (Integer) it4.next();
                                                        if (num4.intValue() < 0) {
                                                            treeMap2.put(num4, Integer.valueOf(i14));
                                                        }
                                                    } else {
                                                        i14++;
                                                    }
                                                }
                                            } else {
                                                it3 = treeMap2.keySet().iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        num3 = (Integer) it3.next();
                                                        iIntValue3 = num3.intValue();
                                                        if (iIntValue3 < iM1703v1) {
                                                            iIntValue = ((Integer) treeMap2.get(num3)).intValue();
                                                            this.f2649N = iIntValue3;
                                                            this.f2650O = m1702u1(iIntValue);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            iIntValue = -1;
                                            break;
                                        }
                                    }
                                    iIntValue = -1;
                                    break;
                                }
                            }
                            if (iIntValue != -1) {
                                mo1753z0(iIntValue);
                                this.f2648M = iIntValue;
                                return true;
                            }
                        } else if (i16 == 66) {
                            iIntValue = iM1805U + 1;
                            while (true) {
                                if (iIntValue < m1965H()) {
                                    int iM1703v4 = m1703v1(iIntValue);
                                    int iM1702u4 = m1702u1(iIntValue);
                                    if (iM1703v4 >= 0 && iM1702u4 >= 0) {
                                        if (this.f2655p != 1) {
                                            if (iM1702u4 > iM1702u1 && m1704w1(iIntValue).contains(Integer.valueOf(i17))) {
                                                this.f2650O = iM1702u4;
                                                break;
                                            }
                                            iIntValue++;
                                        } else {
                                            if ((iM1703v4 == i17 && iM1702u4 > iM1702u1) || iM1703v4 > i17) {
                                                this.f2649N = iM1703v4;
                                                this.f2650O = iM1702u4;
                                                break;
                                            }
                                            iIntValue++;
                                        }
                                    }
                                }
                                iIntValue = -1;
                                break;
                            }
                            if (iIntValue == -1) {
                                if (i16 == 17) {
                                    if (i16 == 66) {
                                        if (iM1703v1 < 0) {
                                            treeMap = new TreeMap();
                                            i13 = 0;
                                            loop5: while (true) {
                                                if (i13 < m1965H()) {
                                                    it2 = m1704w1(i13).iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            num2 = (Integer) it2.next();
                                                            if (num2.intValue() < 0) {
                                                                if (!treeMap.containsKey(num2)) {
                                                                    treeMap.put(num2, Integer.valueOf(i13));
                                                                }
                                                            }
                                                        } else {
                                                            i13++;
                                                        }
                                                    }
                                                } else {
                                                    it = treeMap.keySet().iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            num = (Integer) it.next();
                                                            iIntValue2 = num.intValue();
                                                            if (iIntValue2 > iM1703v1) {
                                                                iIntValue = ((Integer) treeMap.get(num)).intValue();
                                                                this.f2649N = iIntValue2;
                                                                this.f2650O = 0;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                iIntValue = -1;
                                                break;
                                            }
                                        }
                                        iIntValue = -1;
                                        break;
                                    }
                                } else {
                                    if (iM1703v1 < 0) {
                                        treeMap2 = new TreeMap(Collections.reverseOrder());
                                        i14 = 0;
                                        loop2: while (true) {
                                            if (i14 < m1965H()) {
                                                it4 = m1704w1(i14).iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        num4 = (Integer) it4.next();
                                                        if (num4.intValue() < 0) {
                                                            treeMap2.put(num4, Integer.valueOf(i14));
                                                        }
                                                    } else {
                                                        i14++;
                                                    }
                                                }
                                            } else {
                                                it3 = treeMap2.keySet().iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        num3 = (Integer) it3.next();
                                                        iIntValue3 = num3.intValue();
                                                        if (iIntValue3 < iM1703v1) {
                                                            iIntValue = ((Integer) treeMap2.get(num3)).intValue();
                                                            this.f2649N = iIntValue3;
                                                            this.f2650O = m1702u1(iIntValue);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            iIntValue = -1;
                                            break;
                                        }
                                    }
                                    iIntValue = -1;
                                    break;
                                }
                            }
                            if (iIntValue != -1) {
                                mo1753z0(iIntValue);
                                this.f2648M = iIntValue;
                                return true;
                            }
                        } else if (i16 == 130) {
                            iIntValue = iM1805U + 1;
                            while (true) {
                                if (iIntValue < m1965H()) {
                                    int iM1703v5 = m1703v1(iIntValue);
                                    int iM1702u5 = m1702u1(iIntValue);
                                    if (iM1703v5 >= 0 && iM1702u5 >= 0) {
                                        if (this.f2655p != 1) {
                                            if (iM1703v5 > i17 && iM1702u5 == iM1702u1) {
                                                this.f2649N = m1703v1(iIntValue);
                                                break;
                                            }
                                            iIntValue++;
                                        } else {
                                            if (iM1703v5 > i17 && (iM1702u5 == iM1702u1 || m1705x1(m1702u1(iIntValue), iIntValue).contains(Integer.valueOf(iM1702u1)))) {
                                                this.f2649N = iM1703v5;
                                                break;
                                            }
                                            iIntValue++;
                                        }
                                    }
                                }
                                iIntValue = -1;
                                break;
                            }
                            if (iIntValue == -1 && (i12 = this.f2655p) == 0) {
                                if (i16 == 17) {
                                    if (i16 == 66) {
                                        if (iM1703v1 < 0 || i12 == 1) {
                                            iIntValue = -1;
                                            break;
                                        }
                                        treeMap = new TreeMap();
                                        i13 = 0;
                                        loop5: while (true) {
                                            if (i13 < m1965H()) {
                                                it2 = m1704w1(i13).iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        num2 = (Integer) it2.next();
                                                        if (num2.intValue() < 0) {
                                                            if (!treeMap.containsKey(num2)) {
                                                                treeMap.put(num2, Integer.valueOf(i13));
                                                            }
                                                        }
                                                    } else {
                                                        i13++;
                                                    }
                                                }
                                            } else {
                                                it = treeMap.keySet().iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        num = (Integer) it.next();
                                                        iIntValue2 = num.intValue();
                                                        if (iIntValue2 > iM1703v1) {
                                                            iIntValue = ((Integer) treeMap.get(num)).intValue();
                                                            this.f2649N = iIntValue2;
                                                            this.f2650O = 0;
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            iIntValue = -1;
                                            break;
                                        }
                                    }
                                } else {
                                    if (iM1703v1 < 0 || i12 == 1) {
                                        iIntValue = -1;
                                        break;
                                    }
                                    treeMap2 = new TreeMap(Collections.reverseOrder());
                                    i14 = 0;
                                    loop2: while (true) {
                                        if (i14 < m1965H()) {
                                            it4 = m1704w1(i14).iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    num4 = (Integer) it4.next();
                                                    if (num4.intValue() < 0) {
                                                        treeMap2.put(num4, Integer.valueOf(i14));
                                                    }
                                                } else {
                                                    i14++;
                                                }
                                            }
                                        } else {
                                            it3 = treeMap2.keySet().iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    num3 = (Integer) it3.next();
                                                    iIntValue3 = num3.intValue();
                                                    if (iIntValue3 < iM1703v1) {
                                                        iIntValue = ((Integer) treeMap2.get(num3)).intValue();
                                                        this.f2649N = iIntValue3;
                                                        this.f2650O = m1702u1(iIntValue);
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        iIntValue = -1;
                                        break;
                                    }
                                }
                            }
                            if (iIntValue != -1) {
                                mo1753z0(iIntValue);
                                this.f2648M = iIntValue;
                                return true;
                            }
                        }
                    }
                }
            }
        } else {
            if (i11 != 16908343 || bundle == null) {
                return super.mo1696q0(i11, bundle);
            }
            int i19 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
            int i21 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
            if (i19 != -1 && i21 != -1) {
                int itemCount = this.f2930b.f2790i2.getItemCount();
                int i22 = 0;
                while (true) {
                    if (i22 >= itemCount) {
                        i22 = -1;
                        break;
                    }
                    RecyclerView recyclerView2 = this.f2930b;
                    int iM1669A1 = m1669A1(i22, recyclerView2.f2771d, recyclerView2.f2760a3);
                    RecyclerView recyclerView3 = this.f2930b;
                    int iM1709z1 = m1709z1(i22, recyclerView3.f2771d, recyclerView3.f2760a3);
                    if (this.f2655p != 1) {
                        if (iM1669A1 == i19 && iM1709z1 == i21) {
                            break;
                        }
                        i22++;
                    } else {
                        if (iM1669A1 == i21 && iM1709z1 == i19) {
                            break;
                        }
                        i22++;
                    }
                }
                if (i22 > -1) {
                    m1744m1(i22, 0);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: s */
    public final C0591e0 mo1697s() {
        return this.f2655p == 0 ? new C8149n(-2, -1) : new C8149n(-1, -2);
    }

    /* JADX INFO: renamed from: s1 */
    public final void m1698s1(int i11) {
        int i12;
        int[] iArr = this.f2642G;
        int i13 = this.f2641F;
        if (iArr == null || iArr.length != i13 + 1 || iArr[iArr.length - 1] != i11) {
            iArr = new int[i13 + 1];
        }
        int i14 = 0;
        iArr[0] = 0;
        int i15 = i11 / i13;
        int i16 = i11 % i13;
        int i17 = 0;
        for (int i18 = 1; i18 <= i13; i18++) {
            i14 += i16;
            if (i14 <= 0 || i13 - i14 >= i16) {
                i12 = i15;
            } else {
                i12 = i15 + 1;
                i14 -= i13;
            }
            i17 += i12;
            iArr[i18] = i17;
        }
        this.f2642G = iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: t */
    public final C0591e0 mo1699t(Context context, AttributeSet attributeSet) {
        C8149n c8149n = new C8149n(context, attributeSet);
        c8149n.f34460e = -1;
        c8149n.f34461f = 0;
        return c8149n;
    }

    /* JADX INFO: renamed from: t1 */
    public final void m1700t1() {
        View[] viewArr = this.f2643H;
        if (viewArr == null || viewArr.length != this.f2641F) {
            this.f2643H = new View[this.f2641F];
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: u */
    public final C0591e0 mo1701u(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C8149n c8149n = new C8149n((ViewGroup.MarginLayoutParams) layoutParams);
            c8149n.f34460e = -1;
            c8149n.f34461f = 0;
            return c8149n;
        }
        C8149n c8149n2 = new C8149n(layoutParams);
        c8149n2.f34460e = -1;
        c8149n2.f34461f = 0;
        return c8149n2;
    }

    /* JADX INFO: renamed from: u1 */
    public final int m1702u1(int i11) {
        if (this.f2655p == 0) {
            RecyclerView recyclerView = this.f2930b;
            return m1709z1(i11, recyclerView.f2771d, recyclerView.f2760a3);
        }
        RecyclerView recyclerView2 = this.f2930b;
        return m1669A1(i11, recyclerView2.f2771d, recyclerView2.f2760a3);
    }

    /* JADX INFO: renamed from: v1 */
    public final int m1703v1(int i11) {
        if (this.f2655p == 1) {
            RecyclerView recyclerView = this.f2930b;
            return m1709z1(i11, recyclerView.f2771d, recyclerView.f2760a3);
        }
        RecyclerView recyclerView2 = this.f2930b;
        return m1669A1(i11, recyclerView2.f2771d, recyclerView2.f2760a3);
    }

    /* JADX INFO: renamed from: w1 */
    public final HashSet m1704w1(int i11) {
        return m1705x1(m1703v1(i11), i11);
    }

    /* JADX INFO: renamed from: x1 */
    public final HashSet m1705x1(int i11, int i12) {
        HashSet hashSet = new HashSet();
        RecyclerView recyclerView = this.f2930b;
        int iM1670B1 = m1670B1(i12, recyclerView.f2771d, recyclerView.f2760a3);
        for (int i13 = i11; i13 < i11 + iM1670B1; i13++) {
            hashSet.add(Integer.valueOf(i13));
        }
        return hashSet;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: y0 */
    public final int mo1706y0(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        m1673D1();
        m1700t1();
        return super.mo1706y0(i11, c0597h0, c0603k0);
    }

    /* JADX INFO: renamed from: y1 */
    public final int m1707y1(int i11, int i12) {
        if (this.f2655p != 1 || !m1736f1()) {
            int[] iArr = this.f2642G;
            return iArr[i12 + i11] - iArr[i11];
        }
        int[] iArr2 = this.f2642G;
        int i13 = this.f2641F;
        return iArr2[i13 - i11] - iArr2[(i13 - i11) - i12];
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: z */
    public final int mo1708z(C0597h0 c0597h0, C0603k0 c0603k0) {
        if (this.f2655p == 1) {
            if (c0603k0.m2008b() < 1) {
                return this.f2641F;
            }
            return (m1709z1(c0603k0.m2008b() - 1, c0597h0, c0603k0) + 1 != 1 || c0603k0.m2008b() >= this.f2641F) ? Math.min(this.f2641F, m1965H()) : c0603k0.m2008b();
        }
        if (c0603k0.m2008b() < 1) {
            return 0;
        }
        return m1709z1(c0603k0.m2008b() - 1, c0597h0, c0603k0) + 1;
    }

    /* JADX INFO: renamed from: z1 */
    public final int m1709z1(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        boolean z9 = c0603k0.f2993g;
        C6455o c6455o = this.f2646K;
        if (!z9) {
            c6455o.getClass();
            return C6455o.m14343v(i11, this.f2641F);
        }
        int iM1993b = c0597h0.m1993b(i11);
        if (iM1993b != -1) {
            c6455o.getClass();
            return C6455o.m14343v(iM1993b, this.f2641F);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i11);
        return 0;
    }
}
