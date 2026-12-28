package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.PathInterpolator;
import h00.AbstractC5233d0;
import java.util.List;
import p111e4.C4176b;
import p111e4.C4179e;
import p367p5.AbstractC8125b;
import p367p5.C8128c0;
import p367p5.C8153p;
import p367p5.C8155q;
import p367p5.C8157r;
import p367p5.C8159s;
import p367p5.InterfaceC8142j0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends AbstractC0589d0 implements InterfaceC8142j0 {

    /* JADX INFO: renamed from: A */
    public final C8153p f2651A;

    /* JADX INFO: renamed from: B */
    public final C8155q f2652B;

    /* JADX INFO: renamed from: C */
    public final int f2653C;

    /* JADX INFO: renamed from: D */
    public final int[] f2654D;

    /* JADX INFO: renamed from: q */
    public C0615s f2656q;

    /* JADX INFO: renamed from: r */
    public AbstractC5233d0 f2657r;

    /* JADX INFO: renamed from: s */
    public boolean f2658s;

    /* JADX INFO: renamed from: t */
    public final boolean f2659t;

    /* JADX INFO: renamed from: z */
    public C8157r f2665z;

    /* JADX INFO: renamed from: p */
    public int f2655p = 1;

    /* JADX INFO: renamed from: u */
    public boolean f2660u = false;

    /* JADX INFO: renamed from: v */
    public boolean f2661v = false;

    /* JADX INFO: renamed from: w */
    public final boolean f2662w = true;

    /* JADX INFO: renamed from: x */
    public int f2663x = -1;

    /* JADX INFO: renamed from: y */
    public int f2664y = Integer.MIN_VALUE;

    public LinearLayoutManager(int i11) {
        this.f2659t = false;
        new PathInterpolator(0.22f, 0.5f, 0.0f, 1.0f);
        this.f2665z = null;
        this.f2651A = new C8153p();
        this.f2652B = new C8155q();
        this.f2653C = 2;
        this.f2654D = new int[2];
        m1747n1(i11);
        mo1730c(null);
        if (this.f2659t) {
            this.f2659t = false;
            m1989x0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: A0 */
    public int mo1668A0(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        if (this.f2655p == 0) {
            return 0;
        }
        return m1743l1(i11, c0597h0, c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: H0 */
    public final boolean mo1710H0() {
        if (this.f2941m != 1073741824 && this.f2940l != 1073741824) {
            int iM1987w = m1987w();
            for (int i11 = 0; i11 < iM1987w; i11++) {
                ViewGroup.LayoutParams layoutParams = m1985v(i11).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: J0 */
    public final void mo1711J0(RecyclerView recyclerView, int i11) {
        C8159s c8159s = new C8159s(recyclerView.getContext());
        Rect rectSeslGetAvailableBounds = recyclerView.seslGetAvailableBounds();
        if (rectSeslGetAvailableBounds != null) {
            Rect rect = new Rect(rectSeslGetAvailableBounds);
            rect.top = Math.max(rect.top, m1972M());
            rect.bottom = Math.min(rect.bottom, this.f2943o - m1968J());
            rectSeslGetAvailableBounds = rect;
        }
        c8159s.f34503i = rectSeslGetAvailableBounds;
        c8159s.f34495a = i11;
        m1970K0(c8159s);
        Log.d("SeslLinearLayoutManager", "SS pos to : " + i11);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: L0 */
    public boolean mo1674L0() {
        return this.f2665z == null && this.f2658s == this.f2661v;
    }

    /* JADX INFO: renamed from: M0 */
    public void mo1712M0(C0603k0 c0603k0, int[] iArr) {
        int i11;
        int iMo12700q = c0603k0.f2987a != -1 ? this.f2657r.mo12700q() : 0;
        if (this.f2656q.f3065f == -1) {
            i11 = 0;
        } else {
            i11 = iMo12700q;
            iMo12700q = 0;
        }
        iArr[0] = iMo12700q;
        iArr[1] = i11;
    }

    /* JADX INFO: renamed from: N0 */
    public void mo1675N0(C0603k0 c0603k0, C0615s c0615s, C0613q c0613q) {
        int i11 = c0615s.f3063d;
        if (i11 < 0 || i11 >= c0603k0.m2008b()) {
            return;
        }
        c0613q.m2026a(i11, Math.max(0, c0615s.f3066g));
    }

    /* JADX INFO: renamed from: O0 */
    public final int m1713O0(C0603k0 c0603k0) {
        if (m1987w() == 0) {
            return 0;
        }
        m1717R0();
        return AbstractC8125b.m17257e(c0603k0, this.f2657r, m1725Z0(), m1723Y0(), this, this.f2662w, this.f2660u);
    }

    /* JADX INFO: renamed from: P0 */
    public final int m1714P0(C0603k0 c0603k0) {
        if (m1987w() == 0) {
            return 0;
        }
        m1717R0();
        return AbstractC8125b.m17258f(c0603k0, this.f2657r, m1725Z0(), m1723Y0(), this, this.f2662w);
    }

    /* JADX INFO: renamed from: Q0 */
    public final int m1715Q0(int i11) {
        if (i11 == 1) {
            return (this.f2655p != 1 && m1736f1()) ? 1 : -1;
        }
        if (i11 == 2) {
            return (this.f2655p != 1 && m1736f1()) ? -1 : 1;
        }
        if (i11 == 17) {
            return this.f2655p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i11 == 33) {
            return this.f2655p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i11 != 66) {
            return (i11 == 130 && this.f2655p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f2655p == 0 ? 1 : Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: R */
    public final boolean mo1716R() {
        return true;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m1717R0() {
        if (this.f2656q == null) {
            C0615s c0615s = new C0615s();
            c0615s.f3060a = true;
            c0615s.f3067h = 0;
            c0615s.f3068i = 0;
            c0615s.f3070k = null;
            this.f2656q = c0615s;
        }
    }

    /* JADX INFO: renamed from: S0 */
    public final int m1718S0(C0597h0 c0597h0, C0615s c0615s, C0603k0 c0603k0, boolean z9) {
        int i11;
        int i12 = c0615s.f3062c;
        int i13 = c0615s.f3066g;
        if (i13 != Integer.MIN_VALUE) {
            if (i12 < 0) {
                c0615s.f3066g = i13 + i12;
            }
            m1738i1(c0597h0, c0615s);
        }
        int i14 = c0615s.f3062c + c0615s.f3067h;
        while (true) {
            if ((!c0615s.f3071l && i14 <= 0) || (i11 = c0615s.f3063d) < 0 || i11 >= c0603k0.m2008b()) {
                break;
            }
            C8155q c8155q = this.f2652B;
            c8155q.f34480a = 0;
            c8155q.f34481b = false;
            c8155q.f34482c = false;
            c8155q.f34483d = false;
            mo1684g1(c0597h0, c0603k0, c0615s, c8155q);
            if (!c8155q.f34481b) {
                int i15 = c0615s.f3061b;
                int i16 = c8155q.f34480a;
                c0615s.f3061b = (c0615s.f3065f * i16) + i15;
                if (!c8155q.f34482c || c0615s.f3070k != null || !c0603k0.f2993g) {
                    c0615s.f3062c -= i16;
                    i14 -= i16;
                }
                int i17 = c0615s.f3066g;
                if (i17 != Integer.MIN_VALUE) {
                    int i18 = i17 + i16;
                    c0615s.f3066g = i18;
                    int i19 = c0615s.f3062c;
                    if (i19 < 0) {
                        c0615s.f3066g = i18 + i19;
                    }
                    m1738i1(c0597h0, c0615s);
                }
                if (z9 && c8155q.f34483d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i12 - c0615s.f3062c;
    }

    /* JADX INFO: renamed from: T0 */
    public final int m1719T0() {
        View viewM1722W0 = m1722W0(0, m1987w(), false);
        if (viewM1722W0 == null) {
            return -1;
        }
        return AbstractC0589d0.m1953N(viewM1722W0);
    }

    /* JADX INFO: renamed from: U0 */
    public final View m1720U0(int i11, int i12) {
        int i13;
        int i14;
        m1717R0();
        if (i12 <= i11 && i12 >= i11) {
            return m1985v(i11);
        }
        Rect rectSeslGetAvailableBounds = this.f2930b.seslGetAvailableBounds();
        if (this.f2657r.mo12693j(m1985v(i11)) < this.f2657r.mo12699p() + (rectSeslGetAvailableBounds != null ? rectSeslGetAvailableBounds.top : 0)) {
            i13 = 16644;
            i14 = 16388;
        } else {
            i13 = 4161;
            i14 = 4097;
        }
        return this.f2655p == 0 ? this.f2931c.m14357o(i11, i12, i13, i14) : this.f2932d.m14357o(i11, i12, i13, i14);
    }

    /* JADX INFO: renamed from: V0 */
    public final View m1721V0(int i11, int i12) {
        int i13;
        int i14;
        m1717R0();
        if (i12 <= i11 && i12 >= i11) {
            return m1985v(i11);
        }
        if (this.f2657r.mo12693j(m1985v(i11)) < this.f2657r.mo12699p()) {
            i13 = 16644;
            i14 = 16388;
        } else {
            i13 = 4161;
            i14 = 4097;
        }
        return this.f2655p == 0 ? this.f2931c.m14358p(i11, i12, i13, i14) : this.f2932d.m14358p(i11, i12, i13, i14);
    }

    /* JADX INFO: renamed from: W0 */
    public final View m1722W0(int i11, int i12, boolean z9) {
        m1717R0();
        int i13 = z9 ? 24579 : 320;
        return this.f2655p == 0 ? this.f2931c.m14358p(i11, i12, i13, 320) : this.f2932d.m14358p(i11, i12, i13, 320);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x007d  */
    /* JADX INFO: renamed from: X0 */
    public View mo1677X0(C0597h0 c0597h0, C0603k0 c0603k0, boolean z9, boolean z11) {
        int i11;
        int i12;
        int i13;
        int iM1953N;
        m1717R0();
        int iMax = Math.max(m1987w(), 0);
        if (z11) {
            i12 = iMax - 1;
            i11 = -1;
            i13 = -1;
        } else {
            i11 = iMax;
            i12 = 0;
            i13 = 1;
        }
        int iM2008b = c0603k0.m2008b();
        int iMo12699p = this.f2657r.mo12699p();
        int iMo12695l = this.f2657r.mo12695l();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i12 != i11) {
            View viewM1985v = m1985v(i12);
            if (viewM1985v != null && (iM1953N = AbstractC0589d0.m1953N(viewM1985v)) >= 0 && iM1953N < iM2008b) {
                int iMo12693j = this.f2657r.mo12693j(viewM1985v);
                int iMo12690g = this.f2657r.mo12690g(viewM1985v);
                if (!((C0591e0) viewM1985v.getLayoutParams()).f2946a.m1872h()) {
                    boolean z12 = iMo12690g <= iMo12699p && iMo12693j < iMo12699p;
                    boolean z13 = iMo12693j >= iMo12695l && iMo12690g > iMo12695l;
                    if (!z12 && !z13) {
                        return viewM1985v;
                    }
                    if (z9) {
                        if (z13) {
                            view2 = viewM1985v;
                        } else if (view == null) {
                            view = viewM1985v;
                        }
                    } else if (z12) {
                        view2 = viewM1985v;
                    } else if (view == null) {
                        view = viewM1985v;
                    }
                } else if (view3 == null) {
                    view3 = viewM1985v;
                }
            }
            i12 += i13;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    /* JADX INFO: renamed from: Y0 */
    public final View m1723Y0() {
        boolean z9 = !this.f2662w;
        return m1734e1(this.f2660u ? m1722W0(0, m1987w(), z9) : m1722W0(m1987w() - 1, -1, z9), this.f2660u ? -1 : 1, false);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: Z */
    public final void mo1724Z(RecyclerView recyclerView) {
    }

    /* JADX INFO: renamed from: Z0 */
    public final View m1725Z0() {
        boolean z9 = !this.f2662w;
        return m1734e1(this.f2660u ? m1722W0(m1987w() - 1, -1, z9) : m1722W0(0, m1987w(), z9), this.f2660u ? 1 : -1, true);
    }

    @Override // p367p5.InterfaceC8142j0
    /* JADX INFO: renamed from: a */
    public final PointF mo1726a(int i11) {
        if (m1987w() == 0) {
            return null;
        }
        int i12 = (i11 < AbstractC0589d0.m1953N(m1985v(0))) != this.f2660u ? -1 : 1;
        return this.f2655p == 0 ? new PointF(i12, 0.0f) : new PointF(0.0f, i12);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: a0 */
    public View mo1678a0(View view, int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        int iM1715Q0;
        View viewM1721V0;
        m1742k1();
        if (m1987w() == 0 || (iM1715Q0 = m1715Q0(i11)) == Integer.MIN_VALUE) {
            return null;
        }
        m1717R0();
        m1749p1(iM1715Q0, (int) (this.f2657r.mo12700q() * 0.33333334f), false, c0603k0);
        C0615s c0615s = this.f2656q;
        c0615s.f3066g = Integer.MIN_VALUE;
        c0615s.f3060a = false;
        m1718S0(c0597h0, c0615s, c0603k0, true);
        if (this.f2930b.seslGetAvailableBounds() != null) {
            if (iM1715Q0 == -1) {
                viewM1721V0 = this.f2660u ? m1720U0(m1987w() - 1, -1) : m1720U0(0, m1987w());
            } else {
                viewM1721V0 = this.f2660u ? m1720U0(0, m1987w()) : m1720U0(m1987w() - 1, -1);
            }
        } else if (iM1715Q0 == -1) {
            viewM1721V0 = this.f2660u ? m1721V0(m1987w() - 1, -1) : m1721V0(0, m1987w());
        } else {
            viewM1721V0 = this.f2660u ? m1721V0(0, m1987w()) : m1721V0(m1987w() - 1, -1);
        }
        View viewM1732d1 = iM1715Q0 == -1 ? m1732d1() : m1731c1();
        if (!viewM1732d1.hasFocusable()) {
            if (iM1715Q0 == -1 && !viewM1732d1.hasFocusable()) {
                this.f2930b.getClass();
                if (RecyclerView.m1756W(viewM1732d1) == 0) {
                    this.f2930b.getClass();
                    if (RecyclerView.m1756W(viewM1721V0) == 0 || (this.f2930b.m1779F0() == 0 && !this.f2930b.canScrollVertically(-1))) {
                    }
                }
            }
            return viewM1721V0;
        }
        if (viewM1721V0 == null) {
            return null;
        }
        return viewM1732d1;
    }

    /* JADX INFO: renamed from: a1 */
    public final int m1727a1(int i11, C0597h0 c0597h0, C0603k0 c0603k0, boolean z9) {
        int iMo12695l;
        int iMo12695l2 = this.f2657r.mo12695l() - i11;
        if (iMo12695l2 <= 0) {
            return 0;
        }
        int i12 = -m1743l1(-iMo12695l2, c0597h0, c0603k0);
        int i13 = i11 + i12;
        if (!z9 || (iMo12695l = this.f2657r.mo12695l() - i13) <= 0) {
            return i12;
        }
        this.f2657r.mo12705v(iMo12695l);
        return iMo12695l + i12;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: b0 */
    public final void mo1728b0(AccessibilityEvent accessibilityEvent) {
        super.mo1728b0(accessibilityEvent);
        if (m1987w() > 0) {
            accessibilityEvent.setFromIndex(m1719T0());
            View viewM1722W0 = m1722W0(m1987w() - 1, -1, false);
            accessibilityEvent.setToIndex(viewM1722W0 != null ? AbstractC0589d0.m1953N(viewM1722W0) : -1);
        }
    }

    /* JADX INFO: renamed from: b1 */
    public final int m1729b1(int i11, C0597h0 c0597h0, C0603k0 c0603k0, boolean z9) {
        int iMo12699p;
        int iMo12699p2 = i11 - this.f2657r.mo12699p();
        if (iMo12699p2 <= 0) {
            return 0;
        }
        int i12 = -m1743l1(iMo12699p2, c0597h0, c0603k0);
        int i13 = i11 + i12;
        if (!z9 || (iMo12699p = i13 - this.f2657r.mo12699p()) <= 0) {
            return i12;
        }
        this.f2657r.mo12705v(-iMo12699p);
        return i12 - iMo12699p;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: c */
    public final void mo1730c(String str) {
        if (this.f2665z == null) {
            super.mo1730c(str);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: c0 */
    public void mo1679c0(C0597h0 c0597h0, C0603k0 c0603k0, C4179e c4179e) {
        super.mo1679c0(c0597h0, c0603k0, c4179e);
        RecyclerView.Adapter adapter = this.f2930b.f2790i2;
        if (adapter == null || adapter.getItemCount() <= 0) {
            return;
        }
        c4179e.m11580b(C4176b.f21282m);
    }

    /* JADX INFO: renamed from: c1 */
    public final View m1731c1() {
        return m1985v(this.f2660u ? 0 : m1987w() - 1);
    }

    /* JADX INFO: renamed from: d1 */
    public final View m1732d1() {
        return m1985v(this.f2660u ? m1987w() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: e */
    public final boolean mo1733e() {
        return this.f2655p == 0;
    }

    /* JADX INFO: renamed from: e1 */
    public final View m1734e1(View view, int i11, boolean z9) {
        if (view == null) {
            return null;
        }
        int iM1987w = m1987w();
        int i12 = 0;
        while (true) {
            if (i12 >= iM1987w) {
                i12 = -1;
                break;
            }
            if (m1985v(i12) == view) {
                break;
            }
            i12++;
        }
        if (i12 < 0) {
            return view;
        }
        int i13 = i12 + i11;
        while (i13 >= 0 && i13 < iM1987w) {
            View viewM1985v = m1985v(i13);
            if (viewM1985v != null && this.f2657r.mo12691h(viewM1985v) == 0) {
                if (!z9) {
                    if (this.f2657r.mo12690g(viewM1985v) > this.f2657r.mo12695l()) {
                        break;
                    }
                    i13 += i11;
                    view = viewM1985v;
                } else {
                    if (this.f2657r.mo12693j(viewM1985v) < this.f2657r.mo12699p()) {
                        break;
                    }
                    i13 += i11;
                    view = viewM1985v;
                }
            } else {
                break;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: f */
    public final boolean mo1735f() {
        return this.f2655p == 1;
    }

    /* JADX INFO: renamed from: f1 */
    public final boolean m1736f1() {
        return m1966I() == 1;
    }

    /* JADX INFO: renamed from: g1 */
    public void mo1684g1(C0597h0 c0597h0, C0603k0 c0603k0, C0615s c0615s, C8155q c8155q) {
        int iMo12692i;
        int iMo12692i2;
        int i11;
        int i12;
        int iMo12692i3;
        View viewM2032b = c0615s.m2032b(c0597h0);
        if (viewM2032b == null) {
            c8155q.f34481b = true;
            return;
        }
        C0591e0 c0591e0 = (C0591e0) viewM2032b.getLayoutParams();
        if (c0615s.f3070k == null) {
            if (this.f2660u == (c0615s.f3065f == -1)) {
                m1976b(viewM2032b, -1, false);
            } else {
                m1976b(viewM2032b, 0, false);
            }
        } else {
            if (this.f2660u == (c0615s.f3065f == -1)) {
                m1976b(viewM2032b, -1, true);
            } else {
                m1976b(viewM2032b, 0, true);
            }
        }
        C0591e0 c0591e1 = (C0591e0) viewM2032b.getLayoutParams();
        Rect rectM1808b0 = this.f2930b.m1808b0(viewM2032b);
        int i13 = rectM1808b0.left + rectM1808b0.right;
        int i14 = rectM1808b0.top + rectM1808b0.bottom;
        int iM1958x = AbstractC0589d0.m1958x(this.f2942n, this.f2940l, m1971L() + m1969K() + ((ViewGroup.MarginLayoutParams) c0591e1).leftMargin + ((ViewGroup.MarginLayoutParams) c0591e1).rightMargin + i13, ((ViewGroup.MarginLayoutParams) c0591e1).width, mo1733e());
        int iM1958x2 = AbstractC0589d0.m1958x(this.f2943o, this.f2941m, m1968J() + m1972M() + ((ViewGroup.MarginLayoutParams) c0591e1).topMargin + ((ViewGroup.MarginLayoutParams) c0591e1).bottomMargin + i14, ((ViewGroup.MarginLayoutParams) c0591e1).height, mo1735f());
        if (m1964G0(viewM2032b, iM1958x, iM1958x2, c0591e1)) {
            viewM2032b.measure(iM1958x, iM1958x2);
        }
        c8155q.f34480a = this.f2657r.mo12691h(viewM2032b);
        if (this.f2655p == 1) {
            if (m1736f1()) {
                iMo12692i3 = this.f2942n - m1971L();
                iMo12692i2 = iMo12692i3 - this.f2657r.mo12692i(viewM2032b);
            } else {
                int iM1969K = m1969K();
                iMo12692i3 = this.f2657r.mo12692i(viewM2032b) + iM1969K;
                iMo12692i2 = iM1969K;
            }
            if (c0615s.f3065f == -1) {
                iMo12692i = c0615s.f3061b;
                i12 = iMo12692i - c8155q.f34480a;
            } else {
                i12 = c0615s.f3061b;
                iMo12692i = c8155q.f34480a + i12;
            }
        } else {
            int iM1972M = m1972M();
            iMo12692i = this.f2657r.mo12692i(viewM2032b) + iM1972M;
            if (c0615s.f3065f == -1) {
                int i15 = c0615s.f3061b;
                i11 = i15;
                iMo12692i2 = i15 - c8155q.f34480a;
            } else {
                int i16 = c0615s.f3061b;
                iMo12692i2 = i16;
                i11 = c8155q.f34480a + i16;
            }
            i12 = iM1972M;
            iMo12692i3 = i11;
        }
        AbstractC0589d0.m1956U(viewM2032b, iMo12692i2, i12, iMo12692i3, iMo12692i);
        if (c0591e0.f2946a.m1872h() || c0591e0.f2946a.m1875k()) {
            c8155q.f34482c = true;
        }
        c8155q.f34483d = viewM2032b.hasFocusable();
    }

    /* JADX INFO: renamed from: h1 */
    public void mo1686h1(C0597h0 c0597h0, C0603k0 c0603k0, C8153p c8153p, int i11) {
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: i */
    public final void mo1737i(int i11, int i12, C0603k0 c0603k0, C0613q c0613q) {
        if (this.f2655p != 0) {
            i11 = i12;
        }
        if (m1987w() == 0 || i11 == 0) {
            return;
        }
        m1717R0();
        m1749p1(i11 > 0 ? 1 : -1, Math.abs(i11), true, c0603k0);
        mo1675N0(c0603k0, this.f2656q, c0613q);
    }

    /* JADX INFO: renamed from: i1 */
    public final void m1738i1(C0597h0 c0597h0, C0615s c0615s) {
        if (!c0615s.f3060a || c0615s.f3071l) {
            return;
        }
        int i11 = c0615s.f3066g;
        int i12 = c0615s.f3068i;
        if (c0615s.f3065f == -1) {
            int iM1987w = m1987w();
            if (i11 < 0) {
                return;
            }
            int iMo12694k = (this.f2657r.mo12694k() - i11) + i12;
            if (this.f2660u) {
                for (int i13 = 0; i13 < iM1987w; i13++) {
                    View viewM1985v = m1985v(i13);
                    if (this.f2657r.mo12693j(viewM1985v) < iMo12694k || this.f2657r.mo12703t(viewM1985v) < iMo12694k) {
                        m1740j1(c0597h0, 0, i13);
                        return;
                    }
                }
                return;
            }
            int i14 = iM1987w - 1;
            for (int i15 = i14; i15 >= 0; i15--) {
                View viewM1985v2 = m1985v(i15);
                if (this.f2657r.mo12693j(viewM1985v2) < iMo12694k || this.f2657r.mo12703t(viewM1985v2) < iMo12694k) {
                    m1740j1(c0597h0, i14, i15);
                    return;
                }
            }
            return;
        }
        if (i11 < 0) {
            return;
        }
        int i16 = i11 - i12;
        int iM1987w2 = m1987w();
        if (!this.f2660u) {
            for (int i17 = 0; i17 < iM1987w2; i17++) {
                View viewM1985v3 = m1985v(i17);
                if (this.f2657r.mo12690g(viewM1985v3) > i16 || this.f2657r.mo12702s(viewM1985v3) > i16) {
                    m1740j1(c0597h0, 0, i17);
                    return;
                }
            }
            return;
        }
        int i18 = iM1987w2 - 1;
        for (int i19 = i18; i19 >= 0; i19--) {
            View viewM1985v4 = m1985v(i19);
            if (this.f2657r.mo12690g(viewM1985v4) > i16 || this.f2657r.mo12702s(viewM1985v4) > i16) {
                m1740j1(c0597h0, i18, i19);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: j */
    public final void mo1739j(int i11, C0613q c0613q) {
        boolean z9;
        int i12;
        C8157r c8157r = this.f2665z;
        if (c8157r == null || (i12 = c8157r.f34491a) < 0) {
            m1742k1();
            z9 = this.f2660u;
            i12 = this.f2663x;
            if (i12 == -1) {
                i12 = z9 ? i11 - 1 : 0;
            }
        } else {
            z9 = c8157r.f34493c;
        }
        int i13 = z9 ? -1 : 1;
        for (int i14 = 0; i14 < this.f2653C && i12 >= 0 && i12 < i11; i14++) {
            c0613q.m2026a(i12, 0);
            i12 += i13;
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final void m1740j1(C0597h0 c0597h0, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        if (i12 <= i11) {
            while (i11 > i12) {
                View viewM1985v = m1985v(i11);
                if (m1985v(i11) != null) {
                    this.f2929a.m1945j(i11);
                }
                c0597h0.m2000i(viewM1985v);
                i11--;
            }
            return;
        }
        for (int i13 = i12 - 1; i13 >= i11; i13--) {
            View viewM1985v2 = m1985v(i13);
            if (m1985v(i13) != null) {
                this.f2929a.m1945j(i13);
            }
            c0597h0.m2000i(viewM1985v2);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: k */
    public final int mo1741k(C0603k0 c0603k0) {
        if (m1987w() == 0) {
            return 0;
        }
        m1717R0();
        return AbstractC8125b.m17256d(c0603k0, this.f2657r, m1725Z0(), m1723Y0(), this, this.f2662w);
    }

    /* JADX INFO: renamed from: k1 */
    public final void m1742k1() {
        if (this.f2655p == 1 || !m1736f1()) {
            this.f2660u = this.f2659t;
        } else {
            this.f2660u = !this.f2659t;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: l */
    public int mo1689l(C0603k0 c0603k0) {
        return m1713O0(c0603k0);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:114:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:118:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x020a  */
    /* JADX WARN: Code duplicated, block: B:122:0x020d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x0211  */
    /* JADX WARN: Code duplicated, block: B:126:0x0214 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0216  */
    /* JADX WARN: Code duplicated, block: B:129:0x021a  */
    /* JADX WARN: Code duplicated, block: B:131:0x021e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0225  */
    /* JADX WARN: Code duplicated, block: B:134:0x022b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0189  */
    /* JADX WARN: Code duplicated, block: B:98:0x019e  */
    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: l0 */
    public void mo1690l0(C0597h0 c0597h0, C0603k0 c0603k0) {
        View focusedChild;
        int iM2008b;
        RecyclerView recyclerView;
        View focusedChild2;
        boolean z9;
        boolean z11;
        View viewMo1677X0;
        int iMo12693j;
        int iMo12690g;
        int iMo12699p;
        int iMo12695l;
        boolean z12;
        boolean z13;
        C0591e0 c0591e0;
        int i11;
        int i12;
        int i13;
        List list;
        int i14;
        int i15;
        int iM1727a1;
        int i16;
        View viewMo1751r;
        int iMo12693j2;
        int iMo12695l2;
        int i17;
        int i18 = -1;
        if (!(this.f2665z == null && this.f2663x == -1) && c0603k0.m2008b() == 0) {
            m1983t0(c0597h0);
            return;
        }
        C8157r c8157r = this.f2665z;
        if (c8157r != null && (i17 = c8157r.f34491a) >= 0) {
            this.f2663x = i17;
        }
        m1717R0();
        this.f2656q.f3060a = false;
        m1742k1();
        RecyclerView recyclerView2 = this.f2930b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || this.f2929a.f2926c.contains(focusedChild)) {
            focusedChild = null;
        }
        C8153p c8153p = this.f2651A;
        if (!c8153p.f34477e || this.f2663x != -1 || this.f2665z != null) {
            c8153p.m17275d();
            c8153p.f34476d = this.f2660u ^ this.f2661v;
            if (c0603k0.f2993g || (i11 = this.f2663x) == -1) {
                if (m1987w() != 0) {
                    recyclerView = this.f2930b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || this.f2929a.f2926c.contains(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        c0591e0 = (C0591e0) focusedChild2.getLayoutParams();
                        if (!c0591e0.f2946a.m1872h() || c0591e0.f2946a.m1866b() < 0 || c0591e0.f2946a.m1866b() >= c0603k0.m2008b()) {
                            z9 = this.f2658s;
                            z11 = this.f2661v;
                            if (z9 == z11 || (viewMo1677X0 = mo1677X0(c0597h0, c0603k0, c8153p.f34476d, z11)) == null) {
                                c8153p.m17272a();
                                if (this.f2661v) {
                                    iM2008b = c0603k0.m2008b() - 1;
                                } else {
                                    iM2008b = 0;
                                }
                                c8153p.f34474b = iM2008b;
                            } else {
                                c8153p.m17273b(viewMo1677X0, AbstractC0589d0.m1953N(viewMo1677X0));
                                if (!c0603k0.f2993g && mo1674L0()) {
                                    iMo12693j = this.f2657r.mo12693j(viewMo1677X0);
                                    iMo12690g = this.f2657r.mo12690g(viewMo1677X0);
                                    iMo12699p = this.f2657r.mo12699p();
                                    iMo12695l = this.f2657r.mo12695l();
                                    if (iMo12690g <= iMo12699p || iMo12693j >= iMo12699p) {
                                        z12 = false;
                                    } else {
                                        z12 = true;
                                    }
                                    if (iMo12693j >= iMo12695l || iMo12690g <= iMo12695l) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    if (z12 || z13) {
                                        if (c8153p.f34476d) {
                                            iMo12699p = iMo12695l;
                                        }
                                        c8153p.f34475c = iMo12699p;
                                    }
                                }
                            }
                        } else {
                            c8153p.m17274c(focusedChild2, AbstractC0589d0.m1953N(focusedChild2));
                        }
                    } else {
                        z9 = this.f2658s;
                        z11 = this.f2661v;
                        if (z9 == z11) {
                            c8153p.m17272a();
                            if (this.f2661v) {
                                iM2008b = c0603k0.m2008b() - 1;
                            } else {
                                iM2008b = 0;
                            }
                            c8153p.f34474b = iM2008b;
                        } else {
                            c8153p.m17273b(viewMo1677X0, AbstractC0589d0.m1953N(viewMo1677X0));
                            if (!c0603k0.f2993g) {
                                iMo12693j = this.f2657r.mo12693j(viewMo1677X0);
                                iMo12690g = this.f2657r.mo12690g(viewMo1677X0);
                                iMo12699p = this.f2657r.mo12699p();
                                iMo12695l = this.f2657r.mo12695l();
                                if (iMo12690g <= iMo12699p) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (iMo12693j >= iMo12695l) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (z12) {
                                    if (c8153p.f34476d) {
                                        iMo12699p = iMo12695l;
                                    }
                                    c8153p.f34475c = iMo12699p;
                                } else {
                                    if (c8153p.f34476d) {
                                        iMo12699p = iMo12695l;
                                    }
                                    c8153p.f34475c = iMo12699p;
                                }
                            }
                        }
                    }
                } else {
                    c8153p.m17272a();
                    if (this.f2661v) {
                        iM2008b = c0603k0.m2008b() - 1;
                    } else {
                        iM2008b = 0;
                    }
                    c8153p.f34474b = iM2008b;
                }
            } else if (i11 < 0 || i11 >= c0603k0.m2008b()) {
                this.f2663x = -1;
                this.f2664y = Integer.MIN_VALUE;
                if (m1987w() != 0) {
                    recyclerView = this.f2930b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        c0591e0 = (C0591e0) focusedChild2.getLayoutParams();
                        if (c0591e0.f2946a.m1872h()) {
                            z9 = this.f2658s;
                            z11 = this.f2661v;
                            if (z9 == z11) {
                                c8153p.m17272a();
                                if (this.f2661v) {
                                    iM2008b = c0603k0.m2008b() - 1;
                                } else {
                                    iM2008b = 0;
                                }
                                c8153p.f34474b = iM2008b;
                            } else {
                                c8153p.m17273b(viewMo1677X0, AbstractC0589d0.m1953N(viewMo1677X0));
                                if (!c0603k0.f2993g) {
                                    iMo12693j = this.f2657r.mo12693j(viewMo1677X0);
                                    iMo12690g = this.f2657r.mo12690g(viewMo1677X0);
                                    iMo12699p = this.f2657r.mo12699p();
                                    iMo12695l = this.f2657r.mo12695l();
                                    if (iMo12690g <= iMo12699p) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (iMo12693j >= iMo12695l) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z12) {
                                        if (c8153p.f34476d) {
                                            iMo12699p = iMo12695l;
                                        }
                                        c8153p.f34475c = iMo12699p;
                                    } else {
                                        if (c8153p.f34476d) {
                                            iMo12699p = iMo12695l;
                                        }
                                        c8153p.f34475c = iMo12699p;
                                    }
                                }
                            }
                        } else {
                            z9 = this.f2658s;
                            z11 = this.f2661v;
                            if (z9 == z11) {
                                c8153p.m17272a();
                                if (this.f2661v) {
                                    iM2008b = c0603k0.m2008b() - 1;
                                } else {
                                    iM2008b = 0;
                                }
                                c8153p.f34474b = iM2008b;
                            } else {
                                c8153p.m17273b(viewMo1677X0, AbstractC0589d0.m1953N(viewMo1677X0));
                                if (!c0603k0.f2993g) {
                                    iMo12693j = this.f2657r.mo12693j(viewMo1677X0);
                                    iMo12690g = this.f2657r.mo12690g(viewMo1677X0);
                                    iMo12699p = this.f2657r.mo12699p();
                                    iMo12695l = this.f2657r.mo12695l();
                                    if (iMo12690g <= iMo12699p) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (iMo12693j >= iMo12695l) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z12) {
                                        if (c8153p.f34476d) {
                                            iMo12699p = iMo12695l;
                                        }
                                        c8153p.f34475c = iMo12699p;
                                    } else {
                                        if (c8153p.f34476d) {
                                            iMo12699p = iMo12695l;
                                        }
                                        c8153p.f34475c = iMo12699p;
                                    }
                                }
                            }
                        }
                    } else {
                        z9 = this.f2658s;
                        z11 = this.f2661v;
                        if (z9 == z11) {
                            c8153p.m17272a();
                            if (this.f2661v) {
                                iM2008b = c0603k0.m2008b() - 1;
                            } else {
                                iM2008b = 0;
                            }
                            c8153p.f34474b = iM2008b;
                        } else {
                            c8153p.m17273b(viewMo1677X0, AbstractC0589d0.m1953N(viewMo1677X0));
                            if (!c0603k0.f2993g) {
                                iMo12693j = this.f2657r.mo12693j(viewMo1677X0);
                                iMo12690g = this.f2657r.mo12690g(viewMo1677X0);
                                iMo12699p = this.f2657r.mo12699p();
                                iMo12695l = this.f2657r.mo12695l();
                                if (iMo12690g <= iMo12699p) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (iMo12693j >= iMo12695l) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (z12) {
                                    if (c8153p.f34476d) {
                                        iMo12699p = iMo12695l;
                                    }
                                    c8153p.f34475c = iMo12699p;
                                } else {
                                    if (c8153p.f34476d) {
                                        iMo12699p = iMo12695l;
                                    }
                                    c8153p.f34475c = iMo12699p;
                                }
                            }
                        }
                    }
                } else {
                    c8153p.m17272a();
                    if (this.f2661v) {
                        iM2008b = c0603k0.m2008b() - 1;
                    } else {
                        iM2008b = 0;
                    }
                    c8153p.f34474b = iM2008b;
                }
            } else {
                int i19 = this.f2663x;
                c8153p.f34474b = i19;
                C8157r c8157r2 = this.f2665z;
                if (c8157r2 != null && c8157r2.f34491a >= 0) {
                    boolean z14 = c8157r2.f34493c;
                    c8153p.f34476d = z14;
                    if (z14) {
                        c8153p.f34475c = this.f2657r.mo12695l() - this.f2665z.f34492b;
                    } else {
                        c8153p.f34475c = this.f2657r.mo12699p() + this.f2665z.f34492b;
                    }
                } else if (this.f2664y == Integer.MIN_VALUE) {
                    View viewMo1751r2 = mo1751r(i19);
                    if (viewMo1751r2 == null) {
                        if (m1987w() > 0) {
                            c8153p.f34476d = (this.f2663x < AbstractC0589d0.m1953N(m1985v(0))) == this.f2660u;
                        }
                        c8153p.m17272a();
                    } else if (this.f2657r.mo12691h(viewMo1751r2) > this.f2657r.mo12700q()) {
                        c8153p.m17272a();
                    } else if (this.f2657r.mo12693j(viewMo1751r2) - this.f2657r.mo12699p() < 0) {
                        c8153p.f34475c = this.f2657r.mo12699p();
                        c8153p.f34476d = false;
                    } else if (this.f2657r.mo12695l() - this.f2657r.mo12690g(viewMo1751r2) < 0) {
                        c8153p.f34475c = this.f2657r.mo12695l();
                        c8153p.f34476d = true;
                    } else {
                        c8153p.f34475c = c8153p.f34476d ? this.f2657r.m12701r() + this.f2657r.mo12690g(viewMo1751r2) : this.f2657r.mo12693j(viewMo1751r2);
                    }
                } else {
                    boolean z15 = this.f2660u;
                    c8153p.f34476d = z15;
                    if (z15) {
                        c8153p.f34475c = this.f2657r.mo12695l() - this.f2664y;
                    } else {
                        c8153p.f34475c = this.f2657r.mo12699p() + this.f2664y;
                    }
                }
            }
            c8153p.f34477e = true;
        } else if (focusedChild != null && (this.f2657r.mo12693j(focusedChild) >= this.f2657r.mo12695l() || this.f2657r.mo12690g(focusedChild) <= this.f2657r.mo12699p())) {
            c8153p.m17274c(focusedChild, AbstractC0589d0.m1953N(focusedChild));
        }
        C0615s c0615s = this.f2656q;
        c0615s.f3065f = c0615s.f3069j >= 0 ? 1 : -1;
        int[] iArr = this.f2654D;
        iArr[0] = 0;
        iArr[1] = 0;
        mo1712M0(c0603k0, iArr);
        int iMo12699p2 = this.f2657r.mo12699p() + Math.max(0, iArr[0]);
        int iMo12696m = this.f2657r.mo12696m() + Math.max(0, iArr[1]);
        if (c0603k0.f2993g && (i16 = this.f2663x) != -1 && this.f2664y != Integer.MIN_VALUE && (viewMo1751r = mo1751r(i16)) != null) {
            if (this.f2660u) {
                iMo12695l2 = this.f2657r.mo12695l() - this.f2657r.mo12690g(viewMo1751r);
                iMo12693j2 = this.f2664y;
            } else {
                iMo12693j2 = this.f2657r.mo12693j(viewMo1751r) - this.f2657r.mo12699p();
                iMo12695l2 = this.f2664y;
            }
            int i21 = iMo12695l2 - iMo12693j2;
            if (i21 > 0) {
                iMo12699p2 += i21;
            } else {
                iMo12696m -= i21;
            }
        }
        if (!c8153p.f34476d ? !this.f2660u : this.f2660u) {
            i18 = 1;
        }
        mo1686h1(c0597h0, c0603k0, c8153p, i18);
        m1980q(c0597h0);
        this.f2656q.f3071l = this.f2657r.mo12697n() == 0 && this.f2657r.mo12694k() == 0;
        this.f2656q.getClass();
        this.f2656q.f3068i = 0;
        if (c8153p.f34476d) {
            m1752r1(c8153p.f34474b, c8153p.f34475c);
            C0615s c0615s2 = this.f2656q;
            c0615s2.f3067h = iMo12699p2;
            m1718S0(c0597h0, c0615s2, c0603k0, false);
            C0615s c0615s3 = this.f2656q;
            i13 = c0615s3.f3061b;
            int i22 = c0615s3.f3063d;
            int i23 = c0615s3.f3062c;
            if (i23 > 0) {
                iMo12696m += i23;
            }
            m1750q1(c8153p.f34474b, c8153p.f34475c);
            C0615s c0615s4 = this.f2656q;
            c0615s4.f3067h = iMo12696m;
            c0615s4.f3063d += c0615s4.f3064e;
            m1718S0(c0597h0, c0615s4, c0603k0, false);
            C0615s c0615s5 = this.f2656q;
            i12 = c0615s5.f3061b;
            int i24 = c0615s5.f3062c;
            if (i24 > 0) {
                m1752r1(i22, i13);
                C0615s c0615s6 = this.f2656q;
                c0615s6.f3067h = i24;
                m1718S0(c0597h0, c0615s6, c0603k0, false);
                i13 = this.f2656q.f3061b;
            }
        } else {
            m1750q1(c8153p.f34474b, c8153p.f34475c);
            C0615s c0615s7 = this.f2656q;
            c0615s7.f3067h = iMo12696m;
            m1718S0(c0597h0, c0615s7, c0603k0, false);
            C0615s c0615s8 = this.f2656q;
            i12 = c0615s8.f3061b;
            int i25 = c0615s8.f3063d;
            int i26 = c0615s8.f3062c;
            if (i26 > 0) {
                iMo12699p2 += i26;
            }
            m1752r1(c8153p.f34474b, c8153p.f34475c);
            C0615s c0615s9 = this.f2656q;
            c0615s9.f3067h = iMo12699p2;
            c0615s9.f3063d += c0615s9.f3064e;
            m1718S0(c0597h0, c0615s9, c0603k0, false);
            C0615s c0615s10 = this.f2656q;
            int i27 = c0615s10.f3061b;
            int i28 = c0615s10.f3062c;
            if (i28 > 0) {
                m1750q1(i25, i12);
                C0615s c0615s11 = this.f2656q;
                c0615s11.f3067h = i28;
                m1718S0(c0597h0, c0615s11, c0603k0, false);
                i12 = this.f2656q.f3061b;
            }
            i13 = i27;
        }
        if (m1987w() > 0) {
            if (this.f2660u ^ this.f2661v) {
                int iM1727a2 = m1727a1(i12, c0597h0, c0603k0, true);
                i14 = i13 + iM1727a2;
                i15 = i12 + iM1727a2;
                iM1727a1 = m1729b1(i14, c0597h0, c0603k0, false);
            } else {
                int iM1729b1 = m1729b1(i13, c0597h0, c0603k0, true);
                i14 = i13 + iM1729b1;
                i15 = i12 + iM1729b1;
                iM1727a1 = m1727a1(i15, c0597h0, c0603k0, false);
            }
            i13 = i14 + iM1727a1;
            i12 = i15 + iM1727a1;
        }
        if (c0603k0.f2997k && m1987w() != 0 && !c0603k0.f2993g && mo1674L0()) {
            List list2 = c0597h0.f2970d;
            int size = list2.size();
            int iM1953N = AbstractC0589d0.m1953N(m1985v(0));
            int iMo12691h = 0;
            int iMo12691h2 = 0;
            for (int i29 = 0; i29 < size; i29++) {
                RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) list2.get(i29);
                boolean zM1872h = viewHolder.m1872h();
                View view = viewHolder.f2861a;
                if (!zM1872h) {
                    if ((viewHolder.m1866b() < iM1953N) != this.f2660u) {
                        iMo12691h += this.f2657r.mo12691h(view);
                    } else {
                        iMo12691h2 += this.f2657r.mo12691h(view);
                    }
                }
            }
            this.f2656q.f3070k = list2;
            if (iMo12691h > 0) {
                m1752r1(AbstractC0589d0.m1953N(m1732d1()), i13);
                C0615s c0615s12 = this.f2656q;
                c0615s12.f3067h = iMo12691h;
                c0615s12.f3062c = 0;
                c0615s12.m2031a(null);
                m1718S0(c0597h0, this.f2656q, c0603k0, false);
            }
            if (iMo12691h2 > 0) {
                m1750q1(AbstractC0589d0.m1953N(m1731c1()), i12);
                C0615s c0615s13 = this.f2656q;
                c0615s13.f3067h = iMo12691h2;
                c0615s13.f3062c = 0;
                list = null;
                c0615s13.m2031a(null);
                m1718S0(c0597h0, this.f2656q, c0603k0, false);
            } else {
                list = null;
            }
            this.f2656q.f3070k = list;
        }
        if (c0603k0.f2993g) {
            c8153p.m17275d();
        } else {
            AbstractC5233d0 abstractC5233d0 = this.f2657r;
            abstractC5233d0.f24412a = abstractC5233d0.mo12700q();
        }
        this.f2658s = this.f2661v;
    }

    /* JADX INFO: renamed from: l1 */
    public final int m1743l1(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        if (m1987w() != 0 && i11 != 0) {
            m1717R0();
            this.f2656q.f3060a = true;
            int i12 = i11 > 0 ? 1 : -1;
            int iAbs = Math.abs(i11);
            m1749p1(i12, iAbs, true, c0603k0);
            C0615s c0615s = this.f2656q;
            int iM1718S0 = m1718S0(c0597h0, c0615s, c0603k0, false) + c0615s.f3066g;
            if (iM1718S0 >= 0) {
                if (iAbs > iM1718S0) {
                    i11 = i12 * iM1718S0;
                }
                this.f2657r.mo12705v(-i11);
                this.f2656q.f3069j = i11;
                return i11;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: m */
    public int mo1691m(C0603k0 c0603k0) {
        return m1714P0(c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: m0 */
    public void mo1692m0(C0603k0 c0603k0) {
        this.f2665z = null;
        this.f2663x = -1;
        this.f2664y = Integer.MIN_VALUE;
        this.f2651A.m17275d();
    }

    /* JADX INFO: renamed from: m1 */
    public final void m1744m1(int i11, int i12) {
        this.f2663x = i11;
        this.f2664y = i12;
        C8157r c8157r = this.f2665z;
        if (c8157r != null) {
            c8157r.f34491a = -1;
        }
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView != null) {
            recyclerView.getClass();
        }
        m1989x0();
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: n */
    public final int mo1745n(C0603k0 c0603k0) {
        if (m1987w() == 0) {
            return 0;
        }
        m1717R0();
        return AbstractC8125b.m17256d(c0603k0, this.f2657r, m1725Z0(), m1723Y0(), this, this.f2662w);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: n0 */
    public final void mo1746n0(Parcelable parcelable) {
        if (parcelable instanceof C8157r) {
            C8157r c8157r = (C8157r) parcelable;
            this.f2665z = c8157r;
            if (this.f2663x != -1) {
                c8157r.f34491a = -1;
            }
            m1989x0();
        }
    }

    /* JADX INFO: renamed from: n1 */
    public final void m1747n1(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "invalid orientation:"));
        }
        mo1730c(null);
        if (i11 != this.f2655p || this.f2657r == null) {
            AbstractC5233d0 abstractC5233d0M12686c = AbstractC5233d0.m12686c(this, i11);
            this.f2657r = abstractC5233d0M12686c;
            this.f2651A.f34473a = abstractC5233d0M12686c;
            this.f2655p = i11;
            m1989x0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: o */
    public int mo1693o(C0603k0 c0603k0) {
        return m1713O0(c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: o0 */
    public final Parcelable mo1748o0() {
        C8157r c8157r = this.f2665z;
        if (c8157r != null) {
            C8157r c8157r2 = new C8157r();
            c8157r2.f34491a = c8157r.f34491a;
            c8157r2.f34492b = c8157r.f34492b;
            c8157r2.f34493c = c8157r.f34493c;
            return c8157r2;
        }
        C8157r c8157r3 = new C8157r();
        if (m1987w() <= 0) {
            c8157r3.f34491a = -1;
            return c8157r3;
        }
        m1717R0();
        boolean z9 = this.f2658s ^ this.f2660u;
        c8157r3.f34493c = z9;
        if (z9) {
            View viewM1731c1 = m1731c1();
            c8157r3.f34492b = this.f2657r.mo12695l() - this.f2657r.mo12690g(viewM1731c1);
            c8157r3.f34491a = AbstractC0589d0.m1953N(viewM1731c1);
            return c8157r3;
        }
        View viewM1732d1 = m1732d1();
        c8157r3.f34491a = AbstractC0589d0.m1953N(viewM1732d1);
        c8157r3.f34492b = this.f2657r.mo12693j(viewM1732d1) - this.f2657r.mo12699p();
        return c8157r3;
    }

    /* JADX INFO: renamed from: o1 */
    public void mo1694o1(boolean z9) {
        mo1730c(null);
        if (this.f2661v == z9) {
            return;
        }
        this.f2661v = z9;
        m1989x0();
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: p */
    public int mo1695p(C0603k0 c0603k0) {
        return m1714P0(c0603k0);
    }

    /* JADX INFO: renamed from: p1 */
    public final void m1749p1(int i11, int i12, boolean z9, C0603k0 c0603k0) {
        int iMo12699p;
        this.f2656q.f3071l = this.f2657r.mo12697n() == 0 && this.f2657r.mo12694k() == 0;
        this.f2656q.f3065f = i11;
        int[] iArr = this.f2654D;
        iArr[0] = 0;
        iArr[1] = 0;
        mo1712M0(c0603k0, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z11 = i11 == 1;
        C0615s c0615s = this.f2656q;
        int i13 = z11 ? iMax2 : iMax;
        c0615s.f3067h = i13;
        if (!z11) {
            iMax = iMax2;
        }
        c0615s.f3068i = iMax;
        if (z11) {
            c0615s.f3067h = this.f2657r.mo12696m() + i13;
            View viewM1731c1 = m1731c1();
            if (viewM1731c1 == null) {
                return;
            }
            C0615s c0615s2 = this.f2656q;
            c0615s2.f3064e = this.f2660u ? -1 : 1;
            int iM1953N = AbstractC0589d0.m1953N(viewM1731c1);
            C0615s c0615s3 = this.f2656q;
            c0615s2.f3063d = iM1953N + c0615s3.f3064e;
            c0615s3.f3061b = this.f2657r.mo12690g(viewM1731c1);
            iMo12699p = this.f2657r.mo12690g(viewM1731c1) - this.f2657r.mo12695l();
        } else {
            View viewM1732d1 = m1732d1();
            if (viewM1732d1 == null) {
                return;
            }
            C0615s c0615s4 = this.f2656q;
            c0615s4.f3067h = this.f2657r.mo12699p() + c0615s4.f3067h;
            C0615s c0615s5 = this.f2656q;
            c0615s5.f3064e = this.f2660u ? 1 : -1;
            int iM1953N2 = AbstractC0589d0.m1953N(viewM1732d1);
            C0615s c0615s6 = this.f2656q;
            c0615s5.f3063d = iM1953N2 + c0615s6.f3064e;
            c0615s6.f3061b = this.f2657r.mo12693j(viewM1732d1);
            iMo12699p = (-this.f2657r.mo12693j(viewM1732d1)) + this.f2657r.mo12699p();
        }
        C0615s c0615s7 = this.f2656q;
        c0615s7.f3062c = i12;
        if (z9) {
            c0615s7.f3062c = i12 - iMo12699p;
        }
        c0615s7.f3066g = iMo12699p;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: q0 */
    public boolean mo1696q0(int i11, Bundle bundle) {
        int iMin;
        if (super.mo1696q0(i11, bundle)) {
            return true;
        }
        if (i11 == 16908343 && bundle != null) {
            if (this.f2655p == 1) {
                int i12 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                if (i12 < 0) {
                    return false;
                }
                RecyclerView recyclerView = this.f2930b;
                iMin = Math.min(i12, mo1676P(recyclerView.f2771d, recyclerView.f2760a3) - 1);
            } else {
                int i13 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i13 < 0) {
                    return false;
                }
                RecyclerView recyclerView2 = this.f2930b;
                iMin = Math.min(i13, mo1708z(recyclerView2.f2771d, recyclerView2.f2760a3) - 1);
            }
            if (iMin >= 0) {
                m1744m1(iMin, 0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q1 */
    public final void m1750q1(int i11, int i12) {
        this.f2656q.f3062c = this.f2657r.mo12695l() - i12;
        C0615s c0615s = this.f2656q;
        c0615s.f3064e = this.f2660u ? -1 : 1;
        c0615s.f3063d = i11;
        c0615s.f3065f = 1;
        c0615s.f3061b = i12;
        c0615s.f3066g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: r */
    public final View mo1751r(int i11) {
        int iM1987w = m1987w();
        if (iM1987w == 0) {
            return null;
        }
        int iM1953N = i11 - AbstractC0589d0.m1953N(m1985v(0));
        if (iM1953N >= 0 && iM1953N < iM1987w) {
            View viewM1985v = m1985v(iM1953N);
            if (AbstractC0589d0.m1953N(viewM1985v) == i11) {
                return viewM1985v;
            }
        }
        return super.mo1751r(i11);
    }

    /* JADX INFO: renamed from: r1 */
    public final void m1752r1(int i11, int i12) {
        this.f2656q.f3062c = i12 - this.f2657r.mo12699p();
        C0615s c0615s = this.f2656q;
        c0615s.f3063d = i11;
        c0615s.f3064e = this.f2660u ? 1 : -1;
        c0615s.f3065f = -1;
        c0615s.f3061b = i12;
        c0615s.f3066g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: s */
    public C0591e0 mo1697s() {
        return new C0591e0(-2, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: y0 */
    public int mo1706y0(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        if (this.f2655p == 1) {
            return 0;
        }
        return m1743l1(i11, c0597h0, c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: z0 */
    public final void mo1753z0(int i11) {
        this.f2663x = i11;
        this.f2664y = Integer.MIN_VALUE;
        C8157r c8157r = this.f2665z;
        if (c8157r != null) {
            c8157r.f34491a = -1;
        }
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView != null) {
            recyclerView.getClass();
        }
        m1989x0();
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f2659t = false;
        new PathInterpolator(0.22f, 0.5f, 0.0f, 1.0f);
        this.f2665z = null;
        this.f2651A = new C8153p();
        this.f2652B = new C8155q();
        this.f2653C = 2;
        this.f2654D = new int[2];
        C8128c0 c8128c0M1954O = AbstractC0589d0.m1954O(context, attributeSet, i11, i12);
        m1747n1(c8128c0M1954O.f34384a);
        boolean z9 = c8128c0M1954O.f34386c;
        mo1730c(null);
        if (z9 != this.f2659t) {
            this.f2659t = z9;
            m1989x0();
        }
        mo1694o1(c8128c0M1954O.f34387d);
    }
}
