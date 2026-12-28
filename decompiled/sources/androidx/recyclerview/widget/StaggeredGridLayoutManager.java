package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.ocr.AbstractC2834b;
import h00.AbstractC5233d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p111e4.C4178d;
import p111e4.C4179e;
import p271kx.C6455o;
import p367p5.AbstractC8125b;
import p367p5.C8128c0;
import p367p5.C8151o;
import p367p5.C8156q0;
import p367p5.C8158r0;
import p367p5.C8159s;
import p367p5.C8160s0;
import p367p5.C8162t0;
import p367p5.C8164u0;
import p367p5.InterfaceC8142j0;
import p367p5.RunnableC8139i;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends AbstractC0589d0 implements InterfaceC8142j0 {

    /* JADX INFO: renamed from: B */
    public final C6455o f2882B;

    /* JADX INFO: renamed from: C */
    public final int f2883C;

    /* JADX INFO: renamed from: D */
    public boolean f2884D;

    /* JADX INFO: renamed from: E */
    public boolean f2885E;

    /* JADX INFO: renamed from: F */
    public C8162t0 f2886F;

    /* JADX INFO: renamed from: G */
    public final Rect f2887G;

    /* JADX INFO: renamed from: H */
    public final C8156q0 f2888H;

    /* JADX INFO: renamed from: I */
    public final boolean f2889I;

    /* JADX INFO: renamed from: J */
    public int[] f2890J;

    /* JADX INFO: renamed from: K */
    public final RunnableC8139i f2891K;

    /* JADX INFO: renamed from: p */
    public final int f2892p;

    /* JADX INFO: renamed from: q */
    public final C8164u0[] f2893q;

    /* JADX INFO: renamed from: r */
    public final AbstractC5233d0 f2894r;

    /* JADX INFO: renamed from: s */
    public final AbstractC5233d0 f2895s;

    /* JADX INFO: renamed from: t */
    public final int f2896t;

    /* JADX INFO: renamed from: u */
    public int f2897u;

    /* JADX INFO: renamed from: v */
    public final C8151o f2898v;

    /* JADX INFO: renamed from: w */
    public boolean f2899w;

    /* JADX INFO: renamed from: y */
    public final BitSet f2901y;

    /* JADX INFO: renamed from: x */
    public boolean f2900x = false;

    /* JADX INFO: renamed from: z */
    public int f2902z = -1;

    /* JADX INFO: renamed from: A */
    public int f2881A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f2892p = -1;
        this.f2899w = false;
        C6455o c6455o = new C6455o(25, false);
        this.f2882B = c6455o;
        this.f2883C = 2;
        this.f2887G = new Rect();
        this.f2888H = new C8156q0(this);
        this.f2889I = true;
        this.f2891K = new RunnableC8139i(1, this);
        C8128c0 c8128c0M1954O = AbstractC0589d0.m1954O(context, attributeSet, i11, i12);
        int i13 = c8128c0M1954O.f34384a;
        if (i13 != 0 && i13 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo1730c(null);
        if (i13 != this.f2896t) {
            this.f2896t = i13;
            AbstractC5233d0 abstractC5233d0 = this.f2894r;
            this.f2894r = this.f2895s;
            this.f2895s = abstractC5233d0;
            m1989x0();
        }
        int i14 = c8128c0M1954O.f34385b;
        mo1730c(null);
        if (i14 != this.f2892p) {
            c6455o.m14354i();
            m1989x0();
            this.f2892p = i14;
            this.f2901y = new BitSet(this.f2892p);
            this.f2893q = new C8164u0[this.f2892p];
            for (int i15 = 0; i15 < this.f2892p; i15++) {
                this.f2893q[i15] = new C8164u0(this, i15);
            }
            m1989x0();
        }
        boolean z9 = c8128c0M1954O.f34386c;
        mo1730c(null);
        C8162t0 c8162t0 = this.f2886F;
        if (c8162t0 != null && c8162t0.f34517H != z9) {
            c8162t0.f34517H = z9;
        }
        this.f2899w = z9;
        m1989x0();
        C8151o c8151o = new C8151o();
        c8151o.f34464a = true;
        c8151o.f34469f = 0;
        c8151o.f34470g = 0;
        this.f2898v = c8151o;
        this.f2894r = AbstractC5233d0.m12686c(this, this.f2896t);
        this.f2895s = AbstractC5233d0.m12686c(this, 1 - this.f2896t);
    }

    /* JADX INFO: renamed from: m1 */
    public static int m1881m1(int i11, int i12, int i13) {
        int mode;
        return (!(i12 == 0 && i13 == 0) && ((mode = View.MeasureSpec.getMode(i11)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i11) - i12) - i13), mode) : i11;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: A0 */
    public final int mo1668A0(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        return m1907i1(i11, c0597h0, c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: D0 */
    public final void mo1672D0(Rect rect, int i11, int i12) {
        int iM1957h;
        int iM1957h2;
        int iM1971L = m1971L() + m1969K();
        int iM1968J = m1968J() + m1972M();
        int i13 = this.f2896t;
        int i14 = this.f2892p;
        if (i13 == 1) {
            int iHeight = rect.height() + iM1968J;
            RecyclerView recyclerView = this.f2930b;
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            iM1957h2 = AbstractC0589d0.m1957h(i12, iHeight, recyclerView.getMinimumHeight());
            iM1957h = AbstractC0589d0.m1957h(i11, (this.f2897u * i14) + iM1971L, this.f2930b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iM1971L;
            RecyclerView recyclerView2 = this.f2930b;
            WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
            iM1957h = AbstractC0589d0.m1957h(i11, iWidth, recyclerView2.getMinimumWidth());
            iM1957h2 = AbstractC0589d0.m1957h(i12, (this.f2897u * i14) + iM1968J, this.f2930b.getMinimumHeight());
        }
        this.f2930b.setMeasuredDimension(iM1957h, iM1957h2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: J0 */
    public final void mo1711J0(RecyclerView recyclerView, int i11) {
        C8159s c8159s = new C8159s(recyclerView.getContext());
        c8159s.f34495a = i11;
        m1970K0(c8159s);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: L0 */
    public final boolean mo1674L0() {
        return this.f2886F == null;
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m1882M0() {
        int iM1889T0;
        if (m1987w() != 0 && this.f2883C != 0 && this.f2935g) {
            if (this.f2900x) {
                iM1889T0 = m1890U0();
                m1889T0();
            } else {
                iM1889T0 = m1889T0();
                m1890U0();
            }
            if (iM1889T0 == 0 && m1897Y0() != null) {
                this.f2882B.m14354i();
                this.f2934f = true;
                m1989x0();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: N0 */
    public final int m1883N0(C0603k0 c0603k0) {
        if (m1987w() == 0) {
            return 0;
        }
        boolean z9 = !this.f2889I;
        return AbstractC8125b.m17257e(c0603k0, this.f2894r, m1886Q0(z9), m1885P0(z9), this, this.f2889I, this.f2900x);
    }

    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean, int] */
    /* JADX INFO: renamed from: O0 */
    public final int m1884O0(C0597h0 c0597h0, C8151o c8151o, C0603k0 c0603k0) {
        C8164u0 c8164u0;
        ?? r11;
        int iM17293k;
        int iMo12691h;
        int iMo12699p;
        int iMo12691h2;
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        int i15 = 1;
        this.f2901y.set(0, this.f2892p, true);
        C8151o c8151o2 = this.f2898v;
        int i16 = c8151o2.f34472i ? c8151o.f34468e == 1 ? EnumC1814f0.EDITION_MAX_VALUE : Integer.MIN_VALUE : c8151o.f34468e == 1 ? c8151o.f34470g + c8151o.f34465b : c8151o.f34469f - c8151o.f34465b;
        int i17 = c8151o.f34468e;
        for (int i18 = 0; i18 < this.f2892p; i18++) {
            if (!((ArrayList) this.f2893q[i18].f34532f).isEmpty()) {
                m1910l1(this.f2893q[i18], i17, i16);
            }
        }
        int iMo12695l = this.f2900x ? this.f2894r.mo12695l() : this.f2894r.mo12699p();
        boolean z9 = false;
        while (true) {
            int i19 = c8151o.f34466c;
            if (i19 < 0 || i19 >= c0603k0.m2008b() || (!c8151o2.f34472i && this.f2901y.isEmpty())) {
                break;
            }
            View viewM1995d = c0597h0.m1995d(c8151o.f34466c);
            c8151o.f34466c += c8151o.f34467d;
            C8158r0 c8158r0 = (C8158r0) viewM1995d.getLayoutParams();
            int iM1866b = c8158r0.f2946a.m1866b();
            C6455o c6455o = this.f2882B;
            int[] iArr = (int[]) c6455o.f28242b;
            int i21 = (iArr == null || iM1866b >= iArr.length) ? -1 : iArr[iM1866b];
            if (i21 == -1) {
                if (m1901c1(c8151o.f34468e)) {
                    i13 = this.f2892p - i15;
                    i12 = -1;
                    i11 = -1;
                } else {
                    i11 = i15;
                    i12 = this.f2892p;
                    i13 = i14;
                }
                C8164u0 c8164u1 = null;
                if (c8151o.f34468e == i15) {
                    int iMo12699p2 = this.f2894r.mo12699p();
                    int i22 = EnumC1814f0.EDITION_MAX_VALUE;
                    while (i13 != i12) {
                        C8164u0 c8164u2 = this.f2893q[i13];
                        int iM17291i = c8164u2.m17291i(iMo12699p2);
                        if (iM17291i < i22) {
                            i22 = iM17291i;
                            c8164u1 = c8164u2;
                        }
                        i13 += i11;
                    }
                } else {
                    int iMo12695l2 = this.f2894r.mo12695l();
                    int i23 = Integer.MIN_VALUE;
                    while (i13 != i12) {
                        C8164u0 c8164u3 = this.f2893q[i13];
                        int iM17293k2 = c8164u3.m17293k(iMo12695l2);
                        if (iM17293k2 > i23) {
                            c8164u1 = c8164u3;
                            i23 = iM17293k2;
                        }
                        i13 += i11;
                    }
                }
                c8164u0 = c8164u1;
                c6455o.m14356n(iM1866b);
                ((int[]) c6455o.f28242b)[iM1866b] = c8164u0.f34531e;
            } else {
                c8164u0 = this.f2893q[i21];
            }
            c8158r0.f34494e = c8164u0;
            if (c8151o.f34468e == 1) {
                r11 = 0;
                m1976b(viewM1995d, -1, false);
            } else {
                r11 = 0;
                m1976b(viewM1995d, 0, false);
            }
            if (this.f2896t == 1) {
                m1899a1(viewM1995d, AbstractC0589d0.m1958x(this.f2897u, this.f2940l, r11, ((ViewGroup.MarginLayoutParams) c8158r0).width, r11), AbstractC0589d0.m1958x(this.f2943o, this.f2941m, m1968J() + m1972M(), ((ViewGroup.MarginLayoutParams) c8158r0).height, true));
            } else {
                m1899a1(viewM1995d, AbstractC0589d0.m1958x(this.f2942n, this.f2940l, m1971L() + m1969K(), ((ViewGroup.MarginLayoutParams) c8158r0).width, true), AbstractC0589d0.m1958x(this.f2897u, this.f2941m, 0, ((ViewGroup.MarginLayoutParams) c8158r0).height, false));
            }
            if (c8151o.f34468e == 1) {
                iMo12691h = c8164u0.m17291i(iMo12695l);
                iM17293k = this.f2894r.mo12691h(viewM1995d) + iMo12691h;
            } else {
                iM17293k = c8164u0.m17293k(iMo12695l);
                iMo12691h = iM17293k - this.f2894r.mo12691h(viewM1995d);
            }
            if (c8151o.f34468e == 1) {
                C8164u0 c8164u4 = c8158r0.f34494e;
                c8164u4.getClass();
                C8158r0 c8158r1 = (C8158r0) viewM1995d.getLayoutParams();
                c8158r1.f34494e = c8164u4;
                ArrayList arrayList = (ArrayList) c8164u4.f34532f;
                arrayList.add(viewM1995d);
                c8164u4.f34529c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    c8164u4.f34528b = Integer.MIN_VALUE;
                }
                if (c8158r1.f2946a.m1872h() || c8158r1.f2946a.m1875k()) {
                    c8164u4.f34530d = ((StaggeredGridLayoutManager) c8164u4.f34533g).f2894r.mo12691h(viewM1995d) + c8164u4.f34530d;
                }
            } else {
                C8164u0 c8164u5 = c8158r0.f34494e;
                c8164u5.getClass();
                C8158r0 c8158r2 = (C8158r0) viewM1995d.getLayoutParams();
                c8158r2.f34494e = c8164u5;
                ArrayList arrayList2 = (ArrayList) c8164u5.f34532f;
                arrayList2.add(0, viewM1995d);
                c8164u5.f34528b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    c8164u5.f34529c = Integer.MIN_VALUE;
                }
                if (c8158r2.f2946a.m1872h() || c8158r2.f2946a.m1875k()) {
                    c8164u5.f34530d = ((StaggeredGridLayoutManager) c8164u5.f34533g).f2894r.mo12691h(viewM1995d) + c8164u5.f34530d;
                }
            }
            if (m1898Z0() && this.f2896t == 1) {
                iMo12691h2 = this.f2895s.mo12695l() - (((this.f2892p - 1) - c8164u0.f34531e) * this.f2897u);
                iMo12699p = iMo12691h2 - this.f2895s.mo12691h(viewM1995d);
            } else {
                iMo12699p = this.f2895s.mo12699p() + (c8164u0.f34531e * this.f2897u);
                iMo12691h2 = this.f2895s.mo12691h(viewM1995d) + iMo12699p;
            }
            if (this.f2896t == 1) {
                AbstractC0589d0.m1956U(viewM1995d, iMo12699p, iMo12691h, iMo12691h2, iM17293k);
            } else {
                AbstractC0589d0.m1956U(viewM1995d, iMo12691h, iMo12699p, iM17293k, iMo12691h2);
            }
            m1910l1(c8164u0, c8151o2.f34468e, i16);
            m1903e1(c0597h0, c8151o2);
            if (c8151o2.f34471h && viewM1995d.hasFocusable()) {
                this.f2901y.set(c8164u0.f34531e, false);
            }
            i15 = 1;
            z9 = true;
            i14 = 0;
        }
        if (!z9) {
            m1903e1(c0597h0, c8151o2);
        }
        int iMo12699p3 = c8151o2.f34468e == -1 ? this.f2894r.mo12699p() - m1894W0(this.f2894r.mo12699p()) : m1892V0(this.f2894r.mo12695l()) - this.f2894r.mo12695l();
        if (iMo12699p3 > 0) {
            return Math.min(c8151o.f34465b, iMo12699p3);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: P */
    public final int mo1676P(C0597h0 c0597h0, C0603k0 c0603k0) {
        return this.f2896t == 0 ? this.f2892p : super.mo1676P(c0597h0, c0603k0);
    }

    /* JADX INFO: renamed from: P0 */
    public final View m1885P0(boolean z9) {
        int iMo12699p = this.f2894r.mo12699p();
        int iMo12695l = this.f2894r.mo12695l();
        View view = null;
        for (int iM1987w = m1987w() - 1; iM1987w >= 0; iM1987w--) {
            View viewM1985v = m1985v(iM1987w);
            int iMo12693j = this.f2894r.mo12693j(viewM1985v);
            int iMo12690g = this.f2894r.mo12690g(viewM1985v);
            if (iMo12690g > iMo12699p && iMo12693j < iMo12695l) {
                if (iMo12690g <= iMo12695l || !z9) {
                    return viewM1985v;
                }
                if (view == null) {
                    view = viewM1985v;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: Q0 */
    public final View m1886Q0(boolean z9) {
        int iMo12699p = this.f2894r.mo12699p();
        int iMo12695l = this.f2894r.mo12695l();
        int iM1987w = m1987w();
        View view = null;
        for (int i11 = 0; i11 < iM1987w; i11++) {
            View viewM1985v = m1985v(i11);
            int iMo12693j = this.f2894r.mo12693j(viewM1985v);
            if (this.f2894r.mo12690g(viewM1985v) > iMo12699p && iMo12693j < iMo12695l) {
                if (iMo12693j >= iMo12699p || !z9) {
                    return viewM1985v;
                }
                if (view == null) {
                    view = viewM1985v;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: R */
    public final boolean mo1716R() {
        return this.f2883C != 0;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m1887R0(C0597h0 c0597h0, C0603k0 c0603k0, boolean z9) {
        int iMo12695l;
        int iM1892V0 = m1892V0(Integer.MIN_VALUE);
        if (iM1892V0 != Integer.MIN_VALUE && (iMo12695l = this.f2894r.mo12695l() - iM1892V0) > 0) {
            int i11 = iMo12695l - (-m1907i1(-iMo12695l, c0597h0, c0603k0));
            if (!z9 || i11 <= 0) {
                return;
            }
            this.f2894r.mo12705v(i11);
        }
    }

    /* JADX INFO: renamed from: S0 */
    public final void m1888S0(C0597h0 c0597h0, C0603k0 c0603k0, boolean z9) {
        int iMo12699p;
        int iM1894W0 = m1894W0(EnumC1814f0.EDITION_MAX_VALUE);
        if (iM1894W0 != Integer.MAX_VALUE && (iMo12699p = iM1894W0 - this.f2894r.mo12699p()) > 0) {
            int iM1907i1 = iMo12699p - m1907i1(iMo12699p, c0597h0, c0603k0);
            if (!z9 || iM1907i1 <= 0) {
                return;
            }
            this.f2894r.mo12705v(-iM1907i1);
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final int m1889T0() {
        if (m1987w() == 0) {
            return 0;
        }
        return AbstractC0589d0.m1953N(m1985v(0));
    }

    /* JADX INFO: renamed from: U0 */
    public final int m1890U0() {
        int iM1987w = m1987w();
        if (iM1987w == 0) {
            return 0;
        }
        return AbstractC0589d0.m1953N(m1985v(iM1987w - 1));
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: V */
    public final void mo1891V(int i11) {
        super.mo1891V(i11);
        for (int i12 = 0; i12 < this.f2892p; i12++) {
            C8164u0 c8164u0 = this.f2893q[i12];
            int i13 = c8164u0.f34528b;
            if (i13 != Integer.MIN_VALUE) {
                c8164u0.f34528b = i13 + i11;
            }
            int i14 = c8164u0.f34529c;
            if (i14 != Integer.MIN_VALUE) {
                c8164u0.f34529c = i14 + i11;
            }
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final int m1892V0(int i11) {
        int iM17291i = this.f2893q[0].m17291i(i11);
        for (int i12 = 1; i12 < this.f2892p; i12++) {
            int iM17291i2 = this.f2893q[i12].m17291i(i11);
            if (iM17291i2 > iM17291i) {
                iM17291i = iM17291i2;
            }
        }
        return iM17291i;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: W */
    public final void mo1893W(int i11) {
        super.mo1893W(i11);
        for (int i12 = 0; i12 < this.f2892p; i12++) {
            C8164u0 c8164u0 = this.f2893q[i12];
            int i13 = c8164u0.f34528b;
            if (i13 != Integer.MIN_VALUE) {
                c8164u0.f34528b = i13 + i11;
            }
            int i14 = c8164u0.f34529c;
            if (i14 != Integer.MIN_VALUE) {
                c8164u0.f34529c = i14 + i11;
            }
        }
    }

    /* JADX INFO: renamed from: W0 */
    public final int m1894W0(int i11) {
        int iM17293k = this.f2893q[0].m17293k(i11);
        for (int i12 = 1; i12 < this.f2892p; i12++) {
            int iM17293k2 = this.f2893q[i12].m17293k(i11);
            if (iM17293k2 < iM17293k) {
                iM17293k = iM17293k2;
            }
        }
        return iM17293k;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: X */
    public final void mo1895X() {
        this.f2882B.m14354i();
        for (int i11 = 0; i11 < this.f2892p; i11++) {
            this.f2893q[i11].m17284b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036  */
    /* JADX WARN: Code duplicated, block: B:24:0x003e  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d A[LOOP:0: B:23:0x003c->B:27:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074 A[LOOP:1: B:32:0x0063->B:36:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:61:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0051 A[EDGE_INSN: B:62:0x0051->B:29:0x0051 BREAK  A[LOOP:0: B:23:0x003c->B:27:0x004d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0078 A[EDGE_INSN: B:64:0x0078->B:38:0x0078 BREAK  A[LOOP:1: B:32:0x0063->B:36:0x0074], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: X0 */
    public final void m1896X0(int i11, int i12, int i13) {
        int i14;
        int i15;
        C6455o c6455o;
        int[] iArr;
        int iM1890U0;
        ArrayList arrayList;
        int size;
        C8160s0 c8160s0;
        int size2;
        int i16;
        int i17;
        int iM1890U1 = this.f2900x ? m1890U0() : m1889T0();
        if (i13 == 8) {
            if (i11 < i12) {
                i14 = i12 + 1;
            } else {
                i14 = i11 + 1;
                i15 = i12;
            }
            c6455o = this.f2882B;
            iArr = (int[]) c6455o.f28242b;
            if (iArr != null && i15 < iArr.length) {
                arrayList = (ArrayList) c6455o.f28243c;
                if (arrayList == null) {
                    i17 = -1;
                } else {
                    size = arrayList.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            c8160s0 = null;
                            break;
                        }
                        c8160s0 = (C8160s0) ((ArrayList) c6455o.f28243c).get(size);
                        if (c8160s0.f34512a == i15) {
                            break;
                        } else {
                            size--;
                        }
                    }
                    if (c8160s0 != null) {
                        ((ArrayList) c6455o.f28243c).remove(c8160s0);
                    }
                    size2 = ((ArrayList) c6455o.f28243c).size();
                    i16 = 0;
                    while (true) {
                        if (i16 < size2) {
                            i16 = -1;
                            break;
                        } else if (((C8160s0) ((ArrayList) c6455o.f28243c).get(i16)).f34512a >= i15) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                    if (i16 != -1) {
                        C8160s0 c8160s1 = (C8160s0) ((ArrayList) c6455o.f28243c).get(i16);
                        ((ArrayList) c6455o.f28243c).remove(i16);
                        i17 = c8160s1.f34512a;
                    } else {
                        i17 = -1;
                    }
                }
                if (i17 == -1) {
                    int[] iArr2 = (int[]) c6455o.f28242b;
                    Arrays.fill(iArr2, i15, iArr2.length, -1);
                    int length = ((int[]) c6455o.f28242b).length;
                } else {
                    Arrays.fill((int[]) c6455o.f28242b, i15, Math.min(i17 + 1, ((int[]) c6455o.f28242b).length), -1);
                }
            }
            if (i13 != 1) {
                c6455o.m14365y(i11, i12);
            } else if (i13 != 2) {
                c6455o.m14366z(i11, i12);
            } else if (i13 == 8) {
                c6455o.m14366z(i11, 1);
                c6455o.m14365y(i12, 1);
            }
            if (i14 <= iM1890U1) {
                return;
            }
            if (this.f2900x) {
                iM1890U0 = m1889T0();
            } else {
                iM1890U0 = m1890U0();
            }
            if (i15 <= iM1890U0) {
                m1989x0();
            }
        }
        i14 = i11 + i12;
        i15 = i11;
        c6455o = this.f2882B;
        iArr = (int[]) c6455o.f28242b;
        if (iArr != null) {
            arrayList = (ArrayList) c6455o.f28243c;
            if (arrayList == null) {
                i17 = -1;
            } else {
                size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        c8160s0 = null;
                        break;
                    }
                    c8160s0 = (C8160s0) ((ArrayList) c6455o.f28243c).get(size);
                    if (c8160s0.f34512a == i15) {
                        break;
                        break;
                    }
                    size--;
                }
                if (c8160s0 != null) {
                    ((ArrayList) c6455o.f28243c).remove(c8160s0);
                }
                size2 = ((ArrayList) c6455o.f28243c).size();
                i16 = 0;
                while (true) {
                    if (i16 < size2) {
                        i16 = -1;
                        break;
                    } else {
                        if (((C8160s0) ((ArrayList) c6455o.f28243c).get(i16)).f34512a >= i15) {
                            break;
                            break;
                        }
                        i16++;
                    }
                }
                if (i16 != -1) {
                    C8160s0 c8160s2 = (C8160s0) ((ArrayList) c6455o.f28243c).get(i16);
                    ((ArrayList) c6455o.f28243c).remove(i16);
                    i17 = c8160s2.f34512a;
                } else {
                    i17 = -1;
                }
            }
            if (i17 == -1) {
                int[] iArr3 = (int[]) c6455o.f28242b;
                Arrays.fill(iArr3, i15, iArr3.length, -1);
                int length2 = ((int[]) c6455o.f28242b).length;
            } else {
                Arrays.fill((int[]) c6455o.f28242b, i15, Math.min(i17 + 1, ((int[]) c6455o.f28242b).length), -1);
            }
        }
        if (i13 != 1) {
            c6455o.m14365y(i11, i12);
        } else if (i13 != 2) {
            c6455o.m14366z(i11, i12);
        } else if (i13 == 8) {
            c6455o.m14366z(i11, 1);
            c6455o.m14365y(i12, 1);
        }
        if (i14 <= iM1890U1) {
            return;
        }
        if (this.f2900x) {
            iM1890U0 = m1889T0();
        } else {
            iM1890U0 = m1890U0();
        }
        if (i15 <= iM1890U0) {
            m1989x0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x002c A[SYNTHETIC] */
    /* JADX INFO: renamed from: Y0 */
    public final View m1897Y0() {
        boolean z9;
        boolean z11;
        int iM1987w = m1987w();
        int i11 = iM1987w - 1;
        BitSet bitSet = new BitSet(this.f2892p);
        bitSet.set(0, this.f2892p, true);
        byte b9 = (this.f2896t == 1 && m1898Z0()) ? (byte) 1 : (byte) -1;
        if (this.f2900x) {
            iM1987w = -1;
        } else {
            i11 = 0;
        }
        int i12 = i11 < iM1987w ? 1 : -1;
        while (i11 != iM1987w) {
            View viewM1985v = m1985v(i11);
            C8158r0 c8158r0 = (C8158r0) viewM1985v.getLayoutParams();
            if (bitSet.get(c8158r0.f34494e.f34531e)) {
                C8164u0 c8164u0 = c8158r0.f34494e;
                if (this.f2900x) {
                    int i13 = c8164u0.f34529c;
                    if (i13 == Integer.MIN_VALUE) {
                        c8164u0.m17283a();
                        i13 = c8164u0.f34529c;
                    }
                    if (i13 < this.f2894r.mo12695l()) {
                        ((C8158r0) ((View) AbstractC2834b.m8491h(1, (ArrayList) c8164u0.f34532f)).getLayoutParams()).getClass();
                        return viewM1985v;
                    }
                } else {
                    int i14 = c8164u0.f34528b;
                    ArrayList arrayList = (ArrayList) c8164u0.f34532f;
                    if (i14 == Integer.MIN_VALUE) {
                        View view = (View) arrayList.get(0);
                        C8158r0 c8158r1 = (C8158r0) view.getLayoutParams();
                        c8164u0.f34528b = ((StaggeredGridLayoutManager) c8164u0.f34533g).f2894r.mo12693j(view);
                        c8158r1.getClass();
                        i14 = c8164u0.f34528b;
                    }
                    if (i14 > this.f2894r.mo12699p()) {
                        ((C8158r0) ((View) arrayList.get(0)).getLayoutParams()).getClass();
                        return viewM1985v;
                    }
                }
                bitSet.clear(c8158r0.f34494e.f34531e);
            }
            i11 += i12;
            if (i11 != iM1987w) {
                View viewM1985v2 = m1985v(i11);
                if (this.f2900x) {
                    int iMo12690g = this.f2894r.mo12690g(viewM1985v);
                    int iMo12690g2 = this.f2894r.mo12690g(viewM1985v2);
                    if (iMo12690g >= iMo12690g2) {
                        if (iMo12690g == iMo12690g2) {
                            if (c8158r0.f34494e.f34531e - ((C8158r0) viewM1985v2.getLayoutParams()).f34494e.f34531e < 0) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (b9 < 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z9 != z11) {
                            }
                        } else {
                            continue;
                        }
                    }
                    return viewM1985v;
                }
                int iMo12693j = this.f2894r.mo12693j(viewM1985v);
                int iMo12693j2 = this.f2894r.mo12693j(viewM1985v2);
                if (iMo12693j <= iMo12693j2) {
                    if (iMo12693j == iMo12693j2) {
                        if (c8158r0.f34494e.f34531e - ((C8158r0) viewM1985v2.getLayoutParams()).f34494e.f34531e < 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (b9 < 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z9 != z11) {
                        }
                    } else {
                        continue;
                    }
                }
                return viewM1985v;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: Z */
    public final void mo1724Z(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f2930b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f2891K);
        }
        for (int i11 = 0; i11 < this.f2892p; i11++) {
            this.f2893q[i11].m17284b();
        }
        recyclerView.requestLayout();
    }

    /* JADX INFO: renamed from: Z0 */
    public final boolean m1898Z0() {
        return m1966I() == 1;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // p367p5.InterfaceC8142j0
    /* JADX INFO: renamed from: a */
    public final PointF mo1726a(int i11) {
        int i12 = -1;
        if (m1987w() != 0) {
            if ((i11 < m1889T0()) == this.f2900x) {
                i12 = 1;
            }
        } else if (this.f2900x) {
            i12 = 1;
        }
        PointF pointF = new PointF();
        if (i12 == 0) {
            return null;
        }
        if (this.f2896t == 0) {
            pointF.x = i12;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i12;
        return pointF;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0046  */
    /* JADX WARN: Code duplicated, block: B:37:0x0051  */
    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: a0 */
    public final View mo1678a0(View view, int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        View viewM1789L;
        int i12;
        if (m1987w() != 0) {
            RecyclerView recyclerView = this.f2930b;
            if (recyclerView == null || (viewM1789L = recyclerView.m1789L(view)) == null || this.f2929a.f2926c.contains(viewM1789L)) {
                viewM1789L = null;
            }
            if (viewM1789L != null) {
                m1906h1();
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 17) {
                            if (i11 != 33) {
                                if (i11 == 66 ? this.f2896t == 0 : !(i11 != 130 || this.f2896t != 1)) {
                                    i12 = 1;
                                }
                            } else if (this.f2896t == 1) {
                                i12 = -1;
                            }
                            i12 = Integer.MIN_VALUE;
                        } else if (this.f2896t == 0) {
                            i12 = -1;
                        } else {
                            i12 = Integer.MIN_VALUE;
                        }
                    } else if (this.f2896t != 1 && m1898Z0()) {
                        i12 = -1;
                    } else {
                        i12 = 1;
                    }
                } else if (this.f2896t != 1 && m1898Z0()) {
                    i12 = 1;
                } else {
                    i12 = -1;
                }
                if (i12 != Integer.MIN_VALUE) {
                    C8158r0 c8158r0 = (C8158r0) viewM1789L.getLayoutParams();
                    c8158r0.getClass();
                    C8164u0 c8164u0 = c8158r0.f34494e;
                    int iM1890U0 = i12 == 1 ? m1890U0() : m1889T0();
                    m1909k1(iM1890U0, c0603k0);
                    m1908j1(i12);
                    C8151o c8151o = this.f2898v;
                    c8151o.f34466c = c8151o.f34467d + iM1890U0;
                    c8151o.f34465b = (int) (this.f2894r.mo12700q() * 0.33333334f);
                    c8151o.f34471h = true;
                    c8151o.f34464a = false;
                    m1884O0(c0597h0, c8151o, c0603k0);
                    this.f2884D = this.f2900x;
                    View viewM17292j = c8164u0.m17292j(iM1890U0, i12);
                    if (viewM17292j != null && viewM17292j != viewM1789L) {
                        return viewM17292j;
                    }
                    if (m1901c1(i12)) {
                        for (int i13 = this.f2892p - 1; i13 >= 0; i13--) {
                            View viewM17292j2 = this.f2893q[i13].m17292j(iM1890U0, i12);
                            if (viewM17292j2 != null && viewM17292j2 != viewM1789L) {
                                return viewM17292j2;
                            }
                        }
                    } else {
                        for (int i14 = 0; i14 < this.f2892p; i14++) {
                            View viewM17292j3 = this.f2893q[i14].m17292j(iM1890U0, i12);
                            if (viewM17292j3 != null && viewM17292j3 != viewM1789L) {
                                return viewM17292j3;
                            }
                        }
                    }
                    boolean z9 = (this.f2899w ^ true) == (i12 == -1);
                    View viewMo1751r = mo1751r(z9 ? c8164u0.m17287e() : c8164u0.m17288f());
                    if (viewMo1751r != null && viewMo1751r != viewM1789L) {
                        return viewMo1751r;
                    }
                    if (m1901c1(i12)) {
                        for (int i15 = this.f2892p - 1; i15 >= 0; i15--) {
                            if (i15 != c8164u0.f34531e) {
                                View viewMo1751r2 = mo1751r(z9 ? this.f2893q[i15].m17287e() : this.f2893q[i15].m17288f());
                                if (viewMo1751r2 != null && viewMo1751r2 != viewM1789L) {
                                    return viewMo1751r2;
                                }
                            }
                        }
                    } else {
                        for (int i16 = 0; i16 < this.f2892p; i16++) {
                            View viewMo1751r3 = mo1751r(z9 ? this.f2893q[i16].m17287e() : this.f2893q[i16].m17288f());
                            if (viewMo1751r3 != null && viewMo1751r3 != viewM1789L) {
                                return viewMo1751r3;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a1 */
    public final void m1899a1(View view, int i11, int i12) {
        Rect rect = this.f2887G;
        m1977d(rect, view);
        C8158r0 c8158r0 = (C8158r0) view.getLayoutParams();
        int iM1881m1 = m1881m1(i11, ((ViewGroup.MarginLayoutParams) c8158r0).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) c8158r0).rightMargin + rect.right);
        int iM1881m2 = m1881m1(i12, ((ViewGroup.MarginLayoutParams) c8158r0).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) c8158r0).bottomMargin + rect.bottom);
        if (m1964G0(view, iM1881m1, iM1881m2, c8158r0)) {
            view.measure(iM1881m1, iM1881m2);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: b0 */
    public final void mo1728b0(AccessibilityEvent accessibilityEvent) {
        super.mo1728b0(accessibilityEvent);
        if (m1987w() > 0) {
            View viewM1886Q0 = m1886Q0(false);
            View viewM1885P0 = m1885P0(false);
            if (viewM1886Q0 == null || viewM1885P0 == null) {
                return;
            }
            int iM1953N = AbstractC0589d0.m1953N(viewM1886Q0);
            int iM1953N2 = AbstractC0589d0.m1953N(viewM1885P0);
            if (iM1953N < iM1953N2) {
                accessibilityEvent.setFromIndex(iM1953N);
                accessibilityEvent.setToIndex(iM1953N2);
            } else {
                accessibilityEvent.setFromIndex(iM1953N2);
                accessibilityEvent.setToIndex(iM1953N);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:133:0x0209  */
    /* JADX WARN: Code duplicated, block: B:262:0x044e  */
    /* JADX WARN: Code duplicated, block: B:273:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x01fc A[SYNTHETIC] */
    /* JADX INFO: renamed from: b1 */
    public final void m1900b1(C0597h0 c0597h0, C0603k0 c0603k0, boolean z9) {
        boolean z11;
        C8162t0 c8162t0;
        int[] iArr;
        int[] iArr2;
        int iM1987w;
        int i11;
        int iM1953N;
        int iM1953N2;
        int iM1987w2;
        int i12;
        boolean z12;
        C8162t0 c8162t1 = this.f2886F;
        C8156q0 c8156q0 = this.f2888H;
        if (!(c8162t1 == null && this.f2902z == -1) && c0603k0.m2008b() == 0) {
            m1983t0(c0597h0);
            c8156q0.m17276a();
            return;
        }
        boolean z13 = c8156q0.f34488e;
        StaggeredGridLayoutManager staggeredGridLayoutManager = c8156q0.f34490g;
        boolean z14 = (z13 && this.f2902z == -1 && this.f2886F == null) ? false : true;
        C6455o c6455o = this.f2882B;
        if (z14) {
            c8156q0.m17276a();
            C8162t0 c8162t2 = this.f2886F;
            if (c8162t2 != null) {
                int i13 = c8162t2.f34522c;
                if (i13 > 0) {
                    if (i13 == this.f2892p) {
                        for (int i14 = 0; i14 < this.f2892p; i14++) {
                            this.f2893q[i14].m17284b();
                            C8162t0 c8162t3 = this.f2886F;
                            int iMo12695l = c8162t3.f34523d[i14];
                            if (iMo12695l != Integer.MIN_VALUE) {
                                iMo12695l += c8162t3.f34518L ? this.f2894r.mo12695l() : this.f2894r.mo12699p();
                            }
                            C8164u0 c8164u0 = this.f2893q[i14];
                            c8164u0.f34528b = iMo12695l;
                            c8164u0.f34529c = iMo12695l;
                        }
                    } else {
                        c8162t2.f34523d = null;
                        c8162t2.f34522c = 0;
                        c8162t2.f34524e = 0;
                        c8162t2.f34525f = null;
                        c8162t2.f34526s = null;
                        c8162t2.f34520a = c8162t2.f34521b;
                    }
                }
                C8162t0 c8162t4 = this.f2886F;
                this.f2885E = c8162t4.f34519M;
                boolean z15 = c8162t4.f34517H;
                mo1730c(null);
                C8162t0 c8162t5 = this.f2886F;
                if (c8162t5 != null && c8162t5.f34517H != z15) {
                    c8162t5.f34517H = z15;
                }
                this.f2899w = z15;
                m1989x0();
                m1906h1();
                C8162t0 c8162t6 = this.f2886F;
                int i15 = c8162t6.f34520a;
                if (i15 != -1) {
                    this.f2902z = i15;
                    c8156q0.f34486c = c8162t6.f34518L;
                } else {
                    c8156q0.f34486c = this.f2900x;
                }
                if (c8162t6.f34524e > 1) {
                    c6455o.f28242b = c8162t6.f34525f;
                    c6455o.f28243c = c8162t6.f34526s;
                }
            } else {
                m1906h1();
                c8156q0.f34486c = this.f2900x;
            }
            if (c0603k0.f2993g || (i12 = this.f2902z) == -1) {
                if (this.f2884D) {
                    int iM2008b = c0603k0.m2008b();
                    iM1987w2 = m1987w() - 1;
                    while (true) {
                        if (iM1987w2 < 0) {
                            iM1953N2 = 0;
                            break;
                        }
                        iM1953N2 = AbstractC0589d0.m1953N(m1985v(iM1987w2));
                        if (iM1953N2 < 0 && iM1953N2 < iM2008b) {
                            break;
                        } else {
                            iM1987w2--;
                        }
                    }
                } else {
                    int iM2008b2 = c0603k0.m2008b();
                    iM1987w = m1987w();
                    i11 = 0;
                    while (true) {
                        if (i11 >= iM1987w) {
                            iM1953N2 = 0;
                            break;
                        }
                        iM1953N = AbstractC0589d0.m1953N(m1985v(i11));
                        if (iM1953N < 0 && iM1953N < iM2008b2) {
                            iM1953N2 = iM1953N;
                            break;
                        }
                        i11++;
                    }
                }
                c8156q0.f34484a = iM1953N2;
                c8156q0.f34485b = Integer.MIN_VALUE;
            } else if (i12 < 0 || i12 >= c0603k0.m2008b()) {
                this.f2902z = -1;
                this.f2881A = Integer.MIN_VALUE;
                if (this.f2884D) {
                    int iM2008b3 = c0603k0.m2008b();
                    iM1987w2 = m1987w() - 1;
                    while (true) {
                        if (iM1987w2 < 0) {
                            iM1953N2 = 0;
                            break;
                        } else {
                            iM1953N2 = AbstractC0589d0.m1953N(m1985v(iM1987w2));
                            if (iM1953N2 < 0) {
                            }
                            iM1987w2--;
                        }
                    }
                } else {
                    int iM2008b4 = c0603k0.m2008b();
                    iM1987w = m1987w();
                    i11 = 0;
                    while (true) {
                        if (i11 >= iM1987w) {
                            iM1953N2 = 0;
                            break;
                        } else {
                            iM1953N = AbstractC0589d0.m1953N(m1985v(i11));
                            if (iM1953N < 0) {
                            }
                            i11++;
                        }
                    }
                }
                c8156q0.f34484a = iM1953N2;
                c8156q0.f34485b = Integer.MIN_VALUE;
            } else {
                C8162t0 c8162t7 = this.f2886F;
                if (c8162t7 == null || c8162t7.f34520a == -1 || c8162t7.f34522c < 1) {
                    View viewMo1751r = mo1751r(this.f2902z);
                    if (viewMo1751r != null) {
                        c8156q0.f34484a = this.f2900x ? m1890U0() : m1889T0();
                        if (this.f2881A != Integer.MIN_VALUE) {
                            if (c8156q0.f34486c) {
                                c8156q0.f34485b = (this.f2894r.mo12695l() - this.f2881A) - this.f2894r.mo12690g(viewMo1751r);
                            } else {
                                c8156q0.f34485b = (this.f2894r.mo12699p() + this.f2881A) - this.f2894r.mo12693j(viewMo1751r);
                            }
                        } else if (this.f2894r.mo12691h(viewMo1751r) > this.f2894r.mo12700q()) {
                            c8156q0.f34485b = c8156q0.f34486c ? this.f2894r.mo12695l() : this.f2894r.mo12699p();
                        } else {
                            int iMo12693j = this.f2894r.mo12693j(viewMo1751r) - this.f2894r.mo12699p();
                            if (iMo12693j < 0) {
                                c8156q0.f34485b = -iMo12693j;
                            } else {
                                int iMo12695l2 = this.f2894r.mo12695l() - this.f2894r.mo12690g(viewMo1751r);
                                if (iMo12695l2 < 0) {
                                    c8156q0.f34485b = iMo12695l2;
                                } else {
                                    c8156q0.f34485b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i16 = this.f2902z;
                        c8156q0.f34484a = i16;
                        int i17 = this.f2881A;
                        if (i17 == Integer.MIN_VALUE) {
                            if (m1987w() != 0) {
                                if ((i16 < m1889T0()) != this.f2900x) {
                                    z12 = false;
                                } else {
                                    z12 = true;
                                }
                            } else if (this.f2900x) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            c8156q0.f34486c = z12;
                            c8156q0.f34485b = z12 ? staggeredGridLayoutManager.f2894r.mo12695l() : staggeredGridLayoutManager.f2894r.mo12699p();
                        } else if (c8156q0.f34486c) {
                            c8156q0.f34485b = staggeredGridLayoutManager.f2894r.mo12695l() - i17;
                        } else {
                            c8156q0.f34485b = staggeredGridLayoutManager.f2894r.mo12699p() + i17;
                        }
                        c8156q0.f34487d = true;
                    }
                } else {
                    c8156q0.f34485b = Integer.MIN_VALUE;
                    c8156q0.f34484a = this.f2902z;
                }
            }
            c8156q0.f34488e = true;
        }
        if (this.f2886F == null && this.f2902z == -1 && (c8156q0.f34486c != this.f2884D || m1898Z0() != this.f2885E)) {
            c6455o.m14354i();
            c8156q0.f34487d = true;
        }
        if (m1987w() > 0 && ((c8162t0 = this.f2886F) == null || c8162t0.f34522c < 1)) {
            if (c8156q0.f34487d) {
                for (int i18 = 0; i18 < this.f2892p; i18++) {
                    this.f2893q[i18].m17284b();
                    int i19 = c8156q0.f34485b;
                    if (i19 != Integer.MIN_VALUE) {
                        C8164u0 c8164u1 = this.f2893q[i18];
                        c8164u1.f34528b = i19;
                        c8164u1.f34529c = i19;
                    }
                }
            } else if (z14 || (iArr2 = c8156q0.f34489f) == null || iArr2.length < this.f2892p) {
                if (!z14 && (iArr = c8156q0.f34489f) != null && iArr.length < this.f2892p) {
                    Log.w("StaggeredGridLManager", "mSpanReferenceLines length(" + c8156q0.f34489f.length + ") smaller than SpanCount(" + this.f2892p + ")");
                }
                for (int i21 = 0; i21 < this.f2892p; i21++) {
                    C8164u0 c8164u2 = this.f2893q[i21];
                    boolean z16 = this.f2900x;
                    int i22 = c8156q0.f34485b;
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) c8164u2.f34533g;
                    int iM17291i = z16 ? c8164u2.m17291i(Integer.MIN_VALUE) : c8164u2.m17293k(Integer.MIN_VALUE);
                    c8164u2.m17284b();
                    if (iM17291i != Integer.MIN_VALUE && ((!z16 || iM17291i >= staggeredGridLayoutManager2.f2894r.mo12695l()) && (z16 || iM17291i <= staggeredGridLayoutManager2.f2894r.mo12699p()))) {
                        if (i22 != Integer.MIN_VALUE) {
                            iM17291i += i22;
                        }
                        c8164u2.f34529c = iM17291i;
                        c8164u2.f34528b = iM17291i;
                    }
                }
                C8164u0[] c8164u0Arr = this.f2893q;
                int length = c8164u0Arr.length;
                int[] iArr3 = c8156q0.f34489f;
                if (iArr3 == null || iArr3.length < length) {
                    c8156q0.f34489f = new int[staggeredGridLayoutManager.f2893q.length];
                }
                for (int i23 = 0; i23 < length; i23++) {
                    c8156q0.f34489f[i23] = c8164u0Arr[i23].m17293k(Integer.MIN_VALUE);
                }
            } else {
                for (int i24 = 0; i24 < this.f2892p; i24++) {
                    C8164u0 c8164u3 = this.f2893q[i24];
                    c8164u3.m17284b();
                    int i25 = c8156q0.f34489f[i24];
                    c8164u3.f34528b = i25;
                    c8164u3.f34529c = i25;
                }
            }
        }
        m1980q(c0597h0);
        C8151o c8151o = this.f2898v;
        c8151o.f34464a = false;
        int iMo12700q = this.f2895s.mo12700q();
        this.f2897u = iMo12700q / this.f2892p;
        View.MeasureSpec.makeMeasureSpec(iMo12700q, this.f2895s.mo12697n());
        m1909k1(c8156q0.f34484a, c0603k0);
        if (c8156q0.f34486c) {
            m1908j1(-1);
            m1884O0(c0597h0, c8151o, c0603k0);
            m1908j1(1);
            c8151o.f34466c = c8156q0.f34484a + c8151o.f34467d;
            m1884O0(c0597h0, c8151o, c0603k0);
        } else {
            m1908j1(1);
            m1884O0(c0597h0, c8151o, c0603k0);
            m1908j1(-1);
            c8151o.f34466c = c8156q0.f34484a + c8151o.f34467d;
            m1884O0(c0597h0, c8151o, c0603k0);
        }
        if (this.f2895s.mo12697n() != 1073741824) {
            int iM1987w3 = m1987w();
            float fMax = 0.0f;
            for (int i26 = 0; i26 < iM1987w3; i26++) {
                View viewM1985v = m1985v(i26);
                float fMo12691h = this.f2895s.mo12691h(viewM1985v);
                if (fMo12691h >= fMax) {
                    ((C8158r0) viewM1985v.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fMo12691h);
                }
            }
            int i27 = this.f2897u;
            int iRound = Math.round(fMax * this.f2892p);
            if (this.f2895s.mo12697n() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.f2895s.mo12700q());
            }
            this.f2897u = iRound / this.f2892p;
            View.MeasureSpec.makeMeasureSpec(iRound, this.f2895s.mo12697n());
            if (this.f2897u != i27) {
                for (int i28 = 0; i28 < iM1987w3; i28++) {
                    View viewM1985v2 = m1985v(i28);
                    C8158r0 c8158r0 = (C8158r0) viewM1985v2.getLayoutParams();
                    c8158r0.getClass();
                    if (m1898Z0() && this.f2896t == 1) {
                        int i29 = -((this.f2892p - 1) - c8158r0.f34494e.f34531e);
                        viewM1985v2.offsetLeftAndRight((this.f2897u * i29) - (i29 * i27));
                    } else {
                        int i31 = c8158r0.f34494e.f34531e;
                        int i32 = this.f2897u * i31;
                        int i33 = i31 * i27;
                        if (this.f2896t == 1) {
                            viewM1985v2.offsetLeftAndRight(i32 - i33);
                        } else {
                            viewM1985v2.offsetTopAndBottom(i32 - i33);
                        }
                    }
                }
            }
        }
        if (m1987w() > 0) {
            if (this.f2900x) {
                m1887R0(c0597h0, c0603k0, true);
                m1888S0(c0597h0, c0603k0, false);
            } else {
                m1888S0(c0597h0, c0603k0, true);
                m1887R0(c0597h0, c0603k0, false);
            }
        }
        if (z9 && !c0603k0.f2993g && this.f2883C != 0 && m1987w() > 0 && m1897Y0() != null) {
            RecyclerView recyclerView = this.f2930b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.f2891K);
            }
            z11 = m1882M0();
        }
        if (c0603k0.f2993g) {
            c8156q0.m17276a();
        }
        this.f2884D = c8156q0.f34486c;
        this.f2885E = m1898Z0();
        if (z11) {
            c8156q0.m17276a();
            m1900b1(c0597h0, c0603k0, false);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: c */
    public final void mo1730c(String str) {
        if (this.f2886F == null) {
            super.mo1730c(str);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: c0 */
    public final void mo1679c0(C0597h0 c0597h0, C0603k0 c0603k0, C4179e c4179e) {
        super.mo1679c0(c0597h0, c0603k0, c4179e);
        c4179e.m11583f("androidx.recyclerview.widget.StaggeredGridLayoutManager");
    }

    /* JADX INFO: renamed from: c1 */
    public final boolean m1901c1(int i11) {
        if (this.f2896t == 0) {
            return (i11 == -1) != this.f2900x;
        }
        return ((i11 == -1) == this.f2900x) == m1898Z0();
    }

    /* JADX INFO: renamed from: d1 */
    public final void m1902d1(int i11, C0603k0 c0603k0) {
        int iM1889T0;
        int i12;
        if (i11 > 0) {
            iM1889T0 = m1890U0();
            i12 = 1;
        } else {
            iM1889T0 = m1889T0();
            i12 = -1;
        }
        C8151o c8151o = this.f2898v;
        c8151o.f34464a = true;
        m1909k1(iM1889T0, c0603k0);
        m1908j1(i12);
        c8151o.f34466c = iM1889T0 + c8151o.f34467d;
        c8151o.f34465b = Math.abs(i11);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: e */
    public final boolean mo1733e() {
        return this.f2896t == 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: e0 */
    public final void mo1680e0(C0597h0 c0597h0, C0603k0 c0603k0, View view, C4179e c4179e) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C8158r0)) {
            m1978d0(view, c4179e);
            return;
        }
        C8158r0 c8158r0 = (C8158r0) layoutParams;
        if (this.f2896t == 0) {
            C8164u0 c8164u0 = c8158r0.f34494e;
            c4179e.m11584g(C4178d.m11576b(c8164u0 == null ? -1 : c8164u0.f34531e, 1, -1, -1, false));
        } else {
            C8164u0 c8164u1 = c8158r0.f34494e;
            c4179e.m11584g(C4178d.m11576b(-1, -1, c8164u1 == null ? -1 : c8164u1.f34531e, 1, false));
        }
    }

    /* JADX INFO: renamed from: e1 */
    public final void m1903e1(C0597h0 c0597h0, C8151o c8151o) {
        int iMin;
        if (!c8151o.f34464a || c8151o.f34472i) {
            return;
        }
        if (c8151o.f34465b == 0) {
            if (c8151o.f34468e == -1) {
                m1904f1(c0597h0, c8151o.f34470g);
                return;
            } else {
                m1905g1(c0597h0, c8151o.f34469f);
                return;
            }
        }
        int i11 = 1;
        if (c8151o.f34468e == -1) {
            int i12 = c8151o.f34469f;
            int iM17293k = this.f2893q[0].m17293k(i12);
            while (i11 < this.f2892p) {
                int iM17293k2 = this.f2893q[i11].m17293k(i12);
                if (iM17293k2 > iM17293k) {
                    iM17293k = iM17293k2;
                }
                i11++;
            }
            int i13 = i12 - iM17293k;
            m1904f1(c0597h0, i13 < 0 ? c8151o.f34470g : c8151o.f34470g - Math.min(i13, c8151o.f34465b));
            return;
        }
        int i14 = c8151o.f34470g;
        int iM17291i = this.f2893q[0].m17291i(i14);
        while (i11 < this.f2892p) {
            int iM17291i2 = this.f2893q[i11].m17291i(i14);
            if (iM17291i2 < iM17291i) {
                iM17291i = iM17291i2;
            }
            i11++;
        }
        int i15 = iM17291i - c8151o.f34470g;
        if (i15 < 0) {
            iMin = c8151o.f34469f;
        } else {
            iMin = Math.min(i15, c8151o.f34465b) + c8151o.f34469f;
        }
        m1905g1(c0597h0, iMin);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: f */
    public final boolean mo1735f() {
        return this.f2896t == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: f0 */
    public final void mo1681f0(int i11, int i12) {
        m1896X0(i11, i12, 1);
    }

    /* JADX INFO: renamed from: f1 */
    public final void m1904f1(C0597h0 c0597h0, int i11) {
        for (int iM1987w = m1987w() - 1; iM1987w >= 0; iM1987w--) {
            View viewM1985v = m1985v(iM1987w);
            if (this.f2894r.mo12693j(viewM1985v) < i11 || this.f2894r.mo12703t(viewM1985v) < i11) {
                return;
            }
            C8158r0 c8158r0 = (C8158r0) viewM1985v.getLayoutParams();
            c8158r0.getClass();
            if (((ArrayList) c8158r0.f34494e.f34532f).size() == 1) {
                return;
            }
            C8164u0 c8164u0 = c8158r0.f34494e;
            ArrayList arrayList = (ArrayList) c8164u0.f34532f;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            C8158r0 c8158r1 = (C8158r0) view.getLayoutParams();
            c8158r1.f34494e = null;
            if (c8158r1.f2946a.m1872h() || c8158r1.f2946a.m1875k()) {
                c8164u0.f34530d -= ((StaggeredGridLayoutManager) c8164u0.f34533g).f2894r.mo12691h(view);
            }
            if (size == 1) {
                c8164u0.f34528b = Integer.MIN_VALUE;
            }
            c8164u0.f34529c = Integer.MIN_VALUE;
            m1986v0(viewM1985v, c0597h0);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: g */
    public final boolean mo1682g(C0591e0 c0591e0) {
        return c0591e0 instanceof C8158r0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: g0 */
    public final void mo1683g0() {
        this.f2882B.m14354i();
        m1989x0();
    }

    /* JADX INFO: renamed from: g1 */
    public final void m1905g1(C0597h0 c0597h0, int i11) {
        while (m1987w() > 0) {
            View viewM1985v = m1985v(0);
            if (this.f2894r.mo12690g(viewM1985v) > i11 || this.f2894r.mo12702s(viewM1985v) > i11) {
                return;
            }
            C8158r0 c8158r0 = (C8158r0) viewM1985v.getLayoutParams();
            c8158r0.getClass();
            if (((ArrayList) c8158r0.f34494e.f34532f).size() == 1) {
                return;
            }
            C8164u0 c8164u0 = c8158r0.f34494e;
            ArrayList arrayList = (ArrayList) c8164u0.f34532f;
            View view = (View) arrayList.remove(0);
            C8158r0 c8158r1 = (C8158r0) view.getLayoutParams();
            c8158r1.f34494e = null;
            if (arrayList.size() == 0) {
                c8164u0.f34529c = Integer.MIN_VALUE;
            }
            if (c8158r1.f2946a.m1872h() || c8158r1.f2946a.m1875k()) {
                c8164u0.f34530d -= ((StaggeredGridLayoutManager) c8164u0.f34533g).f2894r.mo12691h(view);
            }
            c8164u0.f34528b = Integer.MIN_VALUE;
            m1986v0(viewM1985v, c0597h0);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: h0 */
    public final void mo1685h0(int i11, int i12) {
        m1896X0(i11, i12, 8);
    }

    /* JADX INFO: renamed from: h1 */
    public final void m1906h1() {
        if (this.f2896t == 1 || !m1898Z0()) {
            this.f2900x = this.f2899w;
        } else {
            this.f2900x = !this.f2899w;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: i */
    public final void mo1737i(int i11, int i12, C0603k0 c0603k0, C0613q c0613q) {
        C8151o c8151o;
        int iM17291i;
        int iM17293k;
        if (this.f2896t != 0) {
            i11 = i12;
        }
        if (m1987w() == 0 || i11 == 0) {
            return;
        }
        m1902d1(i11, c0603k0);
        int[] iArr = this.f2890J;
        if (iArr == null || iArr.length < this.f2892p) {
            this.f2890J = new int[this.f2892p];
        }
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = this.f2892p;
            c8151o = this.f2898v;
            if (i13 >= i15) {
                break;
            }
            if (c8151o.f34467d == -1) {
                iM17291i = c8151o.f34469f;
                iM17293k = this.f2893q[i13].m17293k(iM17291i);
            } else {
                iM17291i = this.f2893q[i13].m17291i(c8151o.f34470g);
                iM17293k = c8151o.f34470g;
            }
            int i16 = iM17291i - iM17293k;
            if (i16 >= 0) {
                this.f2890J[i14] = i16;
                i14++;
            }
            i13++;
        }
        Arrays.sort(this.f2890J, 0, i14);
        for (int i17 = 0; i17 < i14; i17++) {
            int i18 = c8151o.f34466c;
            if (i18 < 0 || i18 >= c0603k0.m2008b()) {
                return;
            }
            c0613q.m2026a(c8151o.f34466c, this.f2890J[i17]);
            c8151o.f34466c += c8151o.f34467d;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: i0 */
    public final void mo1687i0(int i11, int i12) {
        m1896X0(i11, i12, 2);
    }

    /* JADX INFO: renamed from: i1 */
    public final int m1907i1(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        if (m1987w() == 0 || i11 == 0) {
            return 0;
        }
        m1902d1(i11, c0603k0);
        C8151o c8151o = this.f2898v;
        int iM1884O0 = m1884O0(c0597h0, c8151o, c0603k0);
        if (c8151o.f34465b >= iM1884O0) {
            i11 = i11 < 0 ? -iM1884O0 : iM1884O0;
        }
        this.f2894r.mo12705v(-i11);
        this.f2884D = this.f2900x;
        c8151o.f34465b = 0;
        m1903e1(c0597h0, c8151o);
        return i11;
    }

    /* JADX INFO: renamed from: j1 */
    public final void m1908j1(int i11) {
        C8151o c8151o = this.f2898v;
        c8151o.f34468e = i11;
        c8151o.f34467d = this.f2900x != (i11 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: k */
    public final int mo1741k(C0603k0 c0603k0) {
        if (m1987w() == 0) {
            return 0;
        }
        boolean z9 = !this.f2889I;
        return AbstractC8125b.m17256d(c0603k0, this.f2894r, m1886Q0(z9), m1885P0(z9), this, this.f2889I);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: k0 */
    public final void mo1688k0(RecyclerView recyclerView, int i11, int i12) {
        m1896X0(i11, i12, 4);
    }

    /* JADX INFO: renamed from: k1 */
    public final void m1909k1(int i11, C0603k0 c0603k0) {
        int iMo12700q;
        int iMo12700q2;
        int i12;
        C8151o c8151o = this.f2898v;
        boolean z9 = false;
        c8151o.f34465b = 0;
        c8151o.f34466c = i11;
        C8159s c8159s = this.f2933e;
        if (c8159s == null || !c8159s.f34499e || (i12 = c0603k0.f2987a) == -1) {
            iMo12700q = 0;
            iMo12700q2 = 0;
        } else {
            if (this.f2900x == (i12 < i11)) {
                iMo12700q = this.f2894r.mo12700q();
                iMo12700q2 = 0;
            } else {
                iMo12700q2 = this.f2894r.mo12700q();
                iMo12700q = 0;
            }
        }
        RecyclerView recyclerView = this.f2930b;
        if (recyclerView == null || !recyclerView.f2710L) {
            c8151o.f34470g = this.f2894r.mo12694k() + iMo12700q;
            c8151o.f34469f = -iMo12700q2;
        } else {
            c8151o.f34469f = this.f2894r.mo12699p() - iMo12700q2;
            c8151o.f34470g = this.f2894r.mo12695l() + iMo12700q;
        }
        c8151o.f34471h = false;
        c8151o.f34464a = true;
        if (this.f2894r.mo12697n() == 0 && this.f2894r.mo12694k() == 0) {
            z9 = true;
        }
        c8151o.f34472i = z9;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: l */
    public final int mo1689l(C0603k0 c0603k0) {
        return m1883N0(c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: l0 */
    public final void mo1690l0(C0597h0 c0597h0, C0603k0 c0603k0) {
        m1900b1(c0597h0, c0603k0, true);
    }

    /* JADX INFO: renamed from: l1 */
    public final void m1910l1(C8164u0 c8164u0, int i11, int i12) {
        int i13 = c8164u0.f34530d;
        int i14 = c8164u0.f34531e;
        if (i11 != -1) {
            int i15 = c8164u0.f34529c;
            if (i15 == Integer.MIN_VALUE) {
                c8164u0.m17283a();
                i15 = c8164u0.f34529c;
            }
            if (i15 - i13 >= i12) {
                this.f2901y.set(i14, false);
                return;
            }
            return;
        }
        int i16 = c8164u0.f34528b;
        if (i16 == Integer.MIN_VALUE) {
            View view = (View) ((ArrayList) c8164u0.f34532f).get(0);
            C8158r0 c8158r0 = (C8158r0) view.getLayoutParams();
            c8164u0.f34528b = ((StaggeredGridLayoutManager) c8164u0.f34533g).f2894r.mo12693j(view);
            c8158r0.getClass();
            i16 = c8164u0.f34528b;
        }
        if (i16 + i13 <= i12) {
            this.f2901y.set(i14, false);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: m */
    public final int mo1691m(C0603k0 c0603k0) {
        if (m1987w() == 0) {
            return 0;
        }
        boolean z9 = !this.f2889I;
        return AbstractC8125b.m17258f(c0603k0, this.f2894r, m1886Q0(z9), m1885P0(z9), this, this.f2889I);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: m0 */
    public final void mo1692m0(C0603k0 c0603k0) {
        this.f2902z = -1;
        this.f2881A = Integer.MIN_VALUE;
        this.f2886F = null;
        this.f2888H.m17276a();
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: n */
    public final int mo1745n(C0603k0 c0603k0) {
        if (m1987w() == 0) {
            return 0;
        }
        boolean z9 = !this.f2889I;
        return AbstractC8125b.m17256d(c0603k0, this.f2894r, m1886Q0(z9), m1885P0(z9), this, this.f2889I);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: n0 */
    public final void mo1746n0(Parcelable parcelable) {
        if (parcelable instanceof C8162t0) {
            C8162t0 c8162t0 = (C8162t0) parcelable;
            this.f2886F = c8162t0;
            if (this.f2902z != -1) {
                c8162t0.f34520a = -1;
                c8162t0.f34521b = -1;
                c8162t0.f34523d = null;
                c8162t0.f34522c = 0;
                c8162t0.f34524e = 0;
                c8162t0.f34525f = null;
                c8162t0.f34526s = null;
            }
            m1989x0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: o */
    public final int mo1693o(C0603k0 c0603k0) {
        return m1883N0(c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: o0 */
    public final Parcelable mo1748o0() {
        int iM17293k;
        int iMo12699p;
        int[] iArr;
        C8162t0 c8162t0 = this.f2886F;
        if (c8162t0 != null) {
            C8162t0 c8162t1 = new C8162t0();
            c8162t1.f34522c = c8162t0.f34522c;
            c8162t1.f34520a = c8162t0.f34520a;
            c8162t1.f34521b = c8162t0.f34521b;
            c8162t1.f34523d = c8162t0.f34523d;
            c8162t1.f34524e = c8162t0.f34524e;
            c8162t1.f34525f = c8162t0.f34525f;
            c8162t1.f34517H = c8162t0.f34517H;
            c8162t1.f34518L = c8162t0.f34518L;
            c8162t1.f34519M = c8162t0.f34519M;
            c8162t1.f34526s = c8162t0.f34526s;
            return c8162t1;
        }
        C8162t0 c8162t2 = new C8162t0();
        c8162t2.f34517H = this.f2899w;
        c8162t2.f34518L = this.f2884D;
        c8162t2.f34519M = this.f2885E;
        C6455o c6455o = this.f2882B;
        if (c6455o == null || (iArr = (int[]) c6455o.f28242b) == null) {
            c8162t2.f34524e = 0;
        } else {
            c8162t2.f34525f = iArr;
            c8162t2.f34524e = iArr.length;
            c8162t2.f34526s = (ArrayList) c6455o.f28243c;
        }
        if (m1987w() <= 0) {
            c8162t2.f34520a = -1;
            c8162t2.f34521b = -1;
            c8162t2.f34522c = 0;
            return c8162t2;
        }
        c8162t2.f34520a = this.f2884D ? m1890U0() : m1889T0();
        View viewM1885P0 = this.f2900x ? m1885P0(true) : m1886Q0(true);
        c8162t2.f34521b = viewM1885P0 != null ? AbstractC0589d0.m1953N(viewM1885P0) : -1;
        int i11 = this.f2892p;
        c8162t2.f34522c = i11;
        c8162t2.f34523d = new int[i11];
        for (int i12 = 0; i12 < this.f2892p; i12++) {
            if (this.f2884D) {
                iM17293k = this.f2893q[i12].m17291i(Integer.MIN_VALUE);
                if (iM17293k != Integer.MIN_VALUE) {
                    iMo12699p = this.f2894r.mo12695l();
                    iM17293k -= iMo12699p;
                }
            } else {
                iM17293k = this.f2893q[i12].m17293k(Integer.MIN_VALUE);
                if (iM17293k != Integer.MIN_VALUE) {
                    iMo12699p = this.f2894r.mo12699p();
                    iM17293k -= iMo12699p;
                }
            }
            c8162t2.f34523d[i12] = iM17293k;
        }
        return c8162t2;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: p */
    public final int mo1695p(C0603k0 c0603k0) {
        if (m1987w() == 0) {
            return 0;
        }
        boolean z9 = !this.f2889I;
        return AbstractC8125b.m17258f(c0603k0, this.f2894r, m1886Q0(z9), m1885P0(z9), this, this.f2889I);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: p0 */
    public final void mo1911p0(int i11) {
        if (i11 == 0) {
            m1882M0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: s */
    public final C0591e0 mo1697s() {
        return this.f2896t == 0 ? new C8158r0(-2, -1) : new C8158r0(-1, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: t */
    public final C0591e0 mo1699t(Context context, AttributeSet attributeSet) {
        return new C8158r0(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: u */
    public final C0591e0 mo1701u(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C8158r0((ViewGroup.MarginLayoutParams) layoutParams) : new C8158r0(layoutParams);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: y0 */
    public final int mo1706y0(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        return m1907i1(i11, c0597h0, c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: z */
    public final int mo1708z(C0597h0 c0597h0, C0603k0 c0603k0) {
        return this.f2896t == 1 ? this.f2892p : super.mo1708z(c0597h0, c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: z0 */
    public final void mo1753z0(int i11) {
        C8162t0 c8162t0 = this.f2886F;
        if (c8162t0 != null && c8162t0.f34520a != i11) {
            c8162t0.f34523d = null;
            c8162t0.f34522c = 0;
            c8162t0.f34520a = -1;
            c8162t0.f34521b = -1;
        }
        this.f2902z = i11;
        this.f2881A = Integer.MIN_VALUE;
        m1989x0();
    }
}
