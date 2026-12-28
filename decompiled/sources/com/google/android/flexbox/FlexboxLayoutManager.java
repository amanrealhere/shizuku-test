package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.C0591e0;
import androidx.recyclerview.widget.C0597h0;
import androidx.recyclerview.widget.C0603k0;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import h00.AbstractC5233d0;
import java.util.ArrayList;
import java.util.List;
import p010a9.C0177b;
import p010a9.C0178c;
import p010a9.C0179d;
import p010a9.C0180e;
import p010a9.C0182g;
import p010a9.C0183h;
import p010a9.C0184i;
import p367p5.C8128c0;
import p367p5.C8159s;
import p367p5.C8165v;
import p367p5.InterfaceC8142j0;

/* JADX INFO: loaded from: classes.dex */
public class FlexboxLayoutManager extends AbstractC0589d0 implements InterfaceC8142j0 {

    /* JADX INFO: renamed from: N */
    public static final Rect f6780N = new Rect();

    /* JADX INFO: renamed from: A */
    public final C0180e f6781A;

    /* JADX INFO: renamed from: B */
    public AbstractC5233d0 f6782B;

    /* JADX INFO: renamed from: C */
    public AbstractC5233d0 f6783C;

    /* JADX INFO: renamed from: D */
    public C0184i f6784D;

    /* JADX INFO: renamed from: E */
    public int f6785E;

    /* JADX INFO: renamed from: F */
    public int f6786F;

    /* JADX INFO: renamed from: G */
    public int f6787G;

    /* JADX INFO: renamed from: H */
    public int f6788H;

    /* JADX INFO: renamed from: I */
    public final SparseArray f6789I;

    /* JADX INFO: renamed from: J */
    public final Context f6790J;

    /* JADX INFO: renamed from: K */
    public View f6791K;

    /* JADX INFO: renamed from: L */
    public int f6792L;

    /* JADX INFO: renamed from: M */
    public final C0178c f6793M;

    /* JADX INFO: renamed from: p */
    public int f6794p;

    /* JADX INFO: renamed from: q */
    public final int f6795q;

    /* JADX INFO: renamed from: r */
    public final int f6796r;

    /* JADX INFO: renamed from: t */
    public boolean f6798t;

    /* JADX INFO: renamed from: u */
    public boolean f6799u;

    /* JADX INFO: renamed from: x */
    public C0597h0 f6802x;

    /* JADX INFO: renamed from: y */
    public C0603k0 f6803y;

    /* JADX INFO: renamed from: z */
    public C0183h f6804z;

    /* JADX INFO: renamed from: s */
    public final int f6797s = -1;

    /* JADX INFO: renamed from: v */
    public List f6800v = new ArrayList();

    /* JADX INFO: renamed from: w */
    public final C0179d f6801w = new C0179d(this);

    public FlexboxLayoutManager(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        C0180e c0180e = new C0180e(this);
        this.f6781A = c0180e;
        this.f6785E = -1;
        this.f6786F = Integer.MIN_VALUE;
        this.f6787G = Integer.MIN_VALUE;
        this.f6788H = Integer.MIN_VALUE;
        this.f6789I = new SparseArray();
        this.f6792L = -1;
        this.f6793M = new C0178c();
        C8128c0 c8128c0M1954O = AbstractC0589d0.m1954O(context, attrs, defStyleAttr, defStyleRes);
        int i11 = c8128c0M1954O.f34384a;
        if (i11 != 0) {
            if (i11 == 1) {
                if (c8128c0M1954O.f34386c) {
                    m3585g1(3);
                } else {
                    m3585g1(2);
                }
            }
        } else if (c8128c0M1954O.f34386c) {
            m3585g1(1);
        } else {
            m3585g1(0);
        }
        int i12 = this.f6795q;
        if (i12 != 1) {
            if (i12 == 0) {
                m1982s0();
                this.f6800v.clear();
                C0180e.m455b(c0180e);
                c0180e.f531d = 0;
            }
            this.f6795q = 1;
            this.f6782B = null;
            this.f6783C = null;
            m1989x0();
        }
        if (this.f6796r != 4) {
            m1982s0();
            this.f6800v.clear();
            C0180e.m455b(c0180e);
            c0180e.f531d = 0;
            this.f6796r = 4;
            m1989x0();
        }
        this.f6790J = context;
    }

    /* JADX INFO: renamed from: S */
    public static boolean m3564S(int i11, int i12, int i13) {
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

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: A0 */
    public final int mo1668A0(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        if (m3583e1() || (this.f6795q == 0 && !m3583e1())) {
            int iM3581c1 = m3581c1(i11, c0597h0, c0603k0);
            this.f6789I.clear();
            return iM3581c1;
        }
        int iM3582d1 = m3582d1(i11);
        this.f6781A.f531d += iM3582d1;
        this.f6783C.mo12705v(-iM3582d1);
        return iM3582d1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: J0 */
    public final void mo1711J0(RecyclerView recyclerView, int i11) {
        C8159s c8159s = new C8159s(recyclerView.getContext());
        c8159s.f34495a = i11;
        m1970K0(c8159s);
    }

    /* JADX INFO: renamed from: M0 */
    public final int m3565M0(C0603k0 c0603k0) {
        if (m1987w() == 0) {
            return 0;
        }
        int iM2008b = c0603k0.m2008b();
        m3568P0();
        View viewM3570R0 = m3570R0(iM2008b);
        View viewM3572T0 = m3572T0(iM2008b);
        if (c0603k0.m2008b() == 0 || viewM3570R0 == null || viewM3572T0 == null) {
            return 0;
        }
        return Math.min(this.f6782B.mo12700q(), this.f6782B.mo12690g(viewM3572T0) - this.f6782B.mo12693j(viewM3570R0));
    }

    /* JADX INFO: renamed from: N0 */
    public final int m3566N0(C0603k0 c0603k0) {
        if (m1987w() == 0) {
            return 0;
        }
        int iM2008b = c0603k0.m2008b();
        View viewM3570R0 = m3570R0(iM2008b);
        View viewM3572T0 = m3572T0(iM2008b);
        if (c0603k0.m2008b() == 0 || viewM3570R0 == null || viewM3572T0 == null) {
            return 0;
        }
        int iM1953N = AbstractC0589d0.m1953N(viewM3570R0);
        int iM1953N2 = AbstractC0589d0.m1953N(viewM3572T0);
        int iAbs = Math.abs(this.f6782B.mo12690g(viewM3572T0) - this.f6782B.mo12693j(viewM3570R0));
        int[] iArr = (int[]) this.f6801w.f525d;
        int i11 = iArr[iM1953N];
        if (i11 == 0 || i11 == -1) {
            return 0;
        }
        return Math.round((i11 * (iAbs / ((iArr[iM1953N2] - i11) + 1))) + (this.f6782B.mo12699p() - this.f6782B.mo12693j(viewM3570R0)));
    }

    /* JADX INFO: renamed from: O0 */
    public final int m3567O0(C0603k0 c0603k0) {
        if (m1987w() != 0) {
            int iM2008b = c0603k0.m2008b();
            View viewM3570R0 = m3570R0(iM2008b);
            View viewM3572T0 = m3572T0(iM2008b);
            if (c0603k0.m2008b() != 0 && viewM3570R0 != null && viewM3572T0 != null) {
                View viewM3574V0 = m3574V0(0, m1987w());
                int iM1953N = viewM3574V0 == null ? -1 : AbstractC0589d0.m1953N(viewM3574V0);
                View viewM3574V1 = m3574V0(m1987w() - 1, -1);
                return (int) ((Math.abs(this.f6782B.mo12690g(viewM3572T0) - this.f6782B.mo12693j(viewM3570R0)) / (((viewM3574V1 != null ? AbstractC0589d0.m1953N(viewM3574V1) : -1) - iM1953N) + 1)) * c0603k0.m2008b());
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: P0 */
    public final void m3568P0() {
        if (this.f6782B != null) {
            return;
        }
        if (m3583e1()) {
            if (this.f6795q == 0) {
                this.f6782B = new C8165v(this, 0);
                this.f6783C = new C8165v(this, 1);
                return;
            } else {
                this.f6782B = new C8165v(this, 1);
                this.f6783C = new C8165v(this, 0);
                return;
            }
        }
        if (this.f6795q == 0) {
            this.f6782B = new C8165v(this, 1);
            this.f6783C = new C8165v(this, 0);
        } else {
            this.f6782B = new C8165v(this, 0);
            this.f6783C = new C8165v(this, 1);
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final int m3569Q0(C0597h0 c0597h0, C0603k0 c0603k0, C0183h c0183h) {
        int i11;
        int i12;
        boolean z9;
        int i13;
        int i14;
        int i15;
        Rect rect;
        int i16;
        int i17;
        Rect rect2;
        int i18;
        float measuredHeight;
        int i19;
        Rect rect3;
        int i21 = c0183h.f551f;
        if (i21 != Integer.MIN_VALUE) {
            int i22 = c0183h.f546a;
            if (i22 < 0) {
                c0183h.f551f = i21 + i22;
            }
            m3584f1(c0597h0, c0183h);
        }
        int i23 = c0183h.f546a;
        boolean zM3583e1 = m3583e1();
        int i24 = i23;
        int i25 = 0;
        while (true) {
            if (i24 <= 0 && !this.f6804z.f547b) {
                break;
            }
            List list = this.f6800v;
            int i26 = c0183h.f549d;
            if (i26 < 0 || i26 >= c0603k0.m2008b() || (i11 = c0183h.f548c) < 0 || i11 >= list.size()) {
                break;
            }
            C0177b c0177b = (C0177b) this.f6800v.get(c0183h.f548c);
            c0183h.f549d = c0177b.f517k;
            boolean zM3583e2 = m3583e1();
            C0180e c0180e = this.f6781A;
            Rect rect4 = f6780N;
            C0179d c0179d = this.f6801w;
            if (zM3583e2) {
                int iM1969K = m1969K();
                int iM1971L = m1971L();
                int i27 = this.f2942n;
                int i28 = c0183h.f550e;
                if (c0183h.f553h == -1) {
                    i28 -= c0177b.f509c;
                }
                int i29 = i28;
                int i31 = c0183h.f549d;
                float f11 = c0180e.f531d;
                float f12 = iM1969K - f11;
                float measuredWidth = (i27 - iM1971L) - f11;
                float fMax = Math.max(0.0f, 0.0f);
                int i32 = c0177b.f510d;
                int i33 = i31;
                int i34 = 0;
                while (i33 < i31 + i32) {
                    int i35 = i32;
                    View viewM3579a1 = m3579a1(i33);
                    if (viewM3579a1 == null) {
                        i35 = i35;
                        i31 = i31;
                        i19 = i33;
                        rect3 = rect4;
                    } else {
                        if (c0183h.f553h == 1) {
                            m1977d(rect4, viewM3579a1);
                            m1976b(viewM3579a1, -1, false);
                        } else {
                            m1977d(rect4, viewM3579a1);
                            int i36 = i34;
                            m1976b(viewM3579a1, i36, false);
                            i34 = i36 + 1;
                        }
                        float f13 = measuredWidth;
                        long j11 = ((long[]) c0179d.f526e)[i33];
                        int i37 = (int) j11;
                        int i38 = (int) (j11 >> 32);
                        C0182g c0182g = (C0182g) viewM3579a1.getLayoutParams();
                        if (m3586h1(viewM3579a1, i37, i38, c0182g)) {
                            viewM3579a1.measure(i37, i38);
                        }
                        float f14 = f12 + ((ViewGroup.MarginLayoutParams) c0182g).leftMargin + ((C0591e0) viewM3579a1.getLayoutParams()).f2947b.left;
                        float f15 = f13 - (((ViewGroup.MarginLayoutParams) c0182g).rightMargin + ((C0591e0) viewM3579a1.getLayoutParams()).f2947b.right);
                        int i39 = i29 + ((C0591e0) viewM3579a1.getLayoutParams()).f2947b.top;
                        if (this.f6798t) {
                            int iRound = Math.round(f15) - viewM3579a1.getMeasuredWidth();
                            Rect rect5 = rect4;
                            int iRound2 = Math.round(f15);
                            int measuredHeight2 = viewM3579a1.getMeasuredHeight() + i39;
                            i19 = i33;
                            rect3 = rect5;
                            this.f6801w.m410A(viewM3579a1, c0177b, iRound, i39, iRound2, measuredHeight2);
                        } else {
                            i19 = i33;
                            rect3 = rect4;
                            this.f6801w.m410A(viewM3579a1, c0177b, Math.round(f14), i39, viewM3579a1.getMeasuredWidth() + Math.round(f14), viewM3579a1.getMeasuredHeight() + i39);
                        }
                        float measuredWidth2 = viewM3579a1.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0182g).rightMargin + ((C0591e0) viewM3579a1.getLayoutParams()).f2947b.right + fMax + f14;
                        measuredWidth = f15 - (((viewM3579a1.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0182g).leftMargin) + ((C0591e0) viewM3579a1.getLayoutParams()).f2947b.left) + fMax);
                        f12 = measuredWidth2;
                    }
                    i33 = i19 + 1;
                    i31 = i31;
                    i23 = i23;
                    zM3583e1 = zM3583e1;
                    i32 = i35;
                    rect4 = rect3;
                }
                i12 = i23;
                z9 = zM3583e1;
                c0183h.f548c += this.f6804z.f553h;
                i15 = c0177b.f509c;
            } else {
                i12 = i23;
                z9 = zM3583e1;
                Rect rect6 = rect4;
                int iM1972M = m1972M();
                int iM1968J = m1968J();
                int i41 = this.f2943o;
                int i42 = c0183h.f550e;
                if (c0183h.f553h == -1) {
                    int i43 = c0177b.f509c;
                    i13 = i42 + i43;
                    i14 = i42 - i43;
                } else {
                    i13 = i42;
                    i14 = i13;
                }
                int i44 = c0183h.f549d;
                float f16 = i41 - iM1968J;
                float f17 = c0180e.f531d;
                float f18 = iM1972M - f17;
                float f19 = f16 - f17;
                float fMax2 = Math.max(0.0f, 0.0f);
                int i45 = c0177b.f510d;
                float measuredHeight3 = f19;
                int i46 = i44;
                int i47 = 0;
                while (i46 < i44 + i45) {
                    int i48 = i45;
                    View viewM3579a2 = m3579a1(i46);
                    if (viewM3579a2 == null) {
                        measuredHeight = f18;
                        i16 = i44;
                        i17 = i48;
                        rect2 = rect6;
                        i18 = i46;
                    } else {
                        long j12 = ((long[]) c0179d.f526e)[i46];
                        float f21 = f18;
                        int i49 = (int) j12;
                        int i51 = (int) (j12 >> 32);
                        C0182g c0182g2 = (C0182g) viewM3579a2.getLayoutParams();
                        if (m3586h1(viewM3579a2, i49, i51, c0182g2)) {
                            viewM3579a2.measure(i49, i51);
                        }
                        float f22 = f21 + ((ViewGroup.MarginLayoutParams) c0182g2).topMargin + ((C0591e0) viewM3579a2.getLayoutParams()).f2947b.top;
                        float f23 = measuredHeight3 - (((ViewGroup.MarginLayoutParams) c0182g2).rightMargin + ((C0591e0) viewM3579a2.getLayoutParams()).f2947b.bottom);
                        if (c0183h.f553h == 1) {
                            rect = rect6;
                            m1977d(rect, viewM3579a2);
                            m1976b(viewM3579a2, -1, false);
                        } else {
                            rect = rect6;
                            m1977d(rect, viewM3579a2);
                            m1976b(viewM3579a2, i47, false);
                            i47++;
                        }
                        int i52 = i14 + ((C0591e0) viewM3579a2.getLayoutParams()).f2947b.left;
                        int i53 = i13 - ((C0591e0) viewM3579a2.getLayoutParams()).f2947b.right;
                        Rect rect7 = rect;
                        boolean z11 = this.f6798t;
                        if (!z11) {
                            i16 = i44;
                            i17 = i48;
                            rect2 = rect7;
                            i18 = i46;
                            if (this.f6799u) {
                                this.f6801w.m411B(viewM3579a2, c0177b, z11, i52, Math.round(f23) - viewM3579a2.getMeasuredHeight(), viewM3579a2.getMeasuredWidth() + i52, Math.round(f23));
                            } else {
                                this.f6801w.m411B(viewM3579a2, c0177b, z11, i52, Math.round(f22), viewM3579a2.getMeasuredWidth() + i52, viewM3579a2.getMeasuredHeight() + Math.round(f22));
                            }
                        } else if (this.f6799u) {
                            i16 = i44;
                            i17 = i48;
                            rect2 = rect7;
                            i18 = i46;
                            this.f6801w.m411B(viewM3579a2, c0177b, z11, i53 - viewM3579a2.getMeasuredWidth(), Math.round(f23) - viewM3579a2.getMeasuredHeight(), i53, Math.round(f23));
                        } else {
                            i16 = i44;
                            i17 = i48;
                            rect2 = rect7;
                            i18 = i46;
                            this.f6801w.m411B(viewM3579a2, c0177b, z11, i53 - viewM3579a2.getMeasuredWidth(), Math.round(f22), i53, viewM3579a2.getMeasuredHeight() + Math.round(f22));
                        }
                        measuredHeight = viewM3579a2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0182g2).topMargin + ((C0591e0) viewM3579a2.getLayoutParams()).f2947b.bottom + fMax2 + f22;
                        measuredHeight3 = f23 - (((viewM3579a2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0182g2).bottomMargin) + ((C0591e0) viewM3579a2.getLayoutParams()).f2947b.top) + fMax2);
                    }
                    i46 = i18 + 1;
                    i45 = i17;
                    c0179d = c0179d;
                    i44 = i16;
                    rect6 = rect2;
                    f18 = measuredHeight;
                }
                c0183h.f548c += this.f6804z.f553h;
                i15 = c0177b.f509c;
            }
            i25 += i15;
            if (z9 || !this.f6798t) {
                c0183h.f550e += c0177b.f509c * c0183h.f553h;
            } else {
                c0183h.f550e -= c0177b.f509c * c0183h.f553h;
            }
            i24 -= c0177b.f509c;
            i23 = i12;
            zM3583e1 = z9;
        }
        int i54 = i23;
        int i55 = c0183h.f546a - i25;
        c0183h.f546a = i55;
        int i56 = c0183h.f551f;
        if (i56 != Integer.MIN_VALUE) {
            int i57 = i56 + i25;
            c0183h.f551f = i57;
            if (i55 < 0) {
                c0183h.f551f = i57 + i55;
            }
            m3584f1(c0597h0, c0183h);
        }
        return i54 - c0183h.f546a;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: R */
    public final boolean mo1716R() {
        return true;
    }

    /* JADX INFO: renamed from: R0 */
    public final View m3570R0(int i11) {
        View viewM3575W0 = m3575W0(0, m1987w(), i11);
        if (viewM3575W0 == null) {
            return null;
        }
        int i12 = ((int[]) this.f6801w.f525d)[AbstractC0589d0.m1953N(viewM3575W0)];
        if (i12 == -1) {
            return null;
        }
        return m3571S0(viewM3575W0, (C0177b) this.f6800v.get(i12));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX INFO: renamed from: S0 */
    public final View m3571S0(View view, C0177b c0177b) {
        boolean zM3583e1 = m3583e1();
        int i11 = c0177b.f510d;
        for (int i12 = 1; i12 < i11; i12++) {
            View viewM1985v = m1985v(i12);
            if (viewM1985v != null && viewM1985v.getVisibility() != 8) {
                if (!this.f6798t || zM3583e1) {
                    if (this.f6782B.mo12693j(view) > this.f6782B.mo12693j(viewM1985v)) {
                        view = viewM1985v;
                    }
                } else if (this.f6782B.mo12690g(view) < this.f6782B.mo12690g(viewM1985v)) {
                    view = viewM1985v;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: T0 */
    public final View m3572T0(int i11) {
        View viewM3575W0 = m3575W0(m1987w() - 1, -1, i11);
        if (viewM3575W0 == null) {
            return null;
        }
        return m3573U0(viewM3575W0, (C0177b) this.f6800v.get(((int[]) this.f6801w.f525d)[AbstractC0589d0.m1953N(viewM3575W0)]));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX INFO: renamed from: U0 */
    public final View m3573U0(View view, C0177b c0177b) {
        boolean zM3583e1 = m3583e1();
        int iM1987w = (m1987w() - c0177b.f510d) - 1;
        for (int iM1987w2 = m1987w() - 2; iM1987w2 > iM1987w; iM1987w2--) {
            View viewM1985v = m1985v(iM1987w2);
            if (viewM1985v != null && viewM1985v.getVisibility() != 8) {
                if (!this.f6798t || zM3583e1) {
                    if (this.f6782B.mo12690g(view) < this.f6782B.mo12690g(viewM1985v)) {
                        view = viewM1985v;
                    }
                } else if (this.f6782B.mo12693j(view) > this.f6782B.mo12693j(viewM1985v)) {
                    view = viewM1985v;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: V0 */
    public final View m3574V0(int i11, int i12) {
        int i13 = i12 > i11 ? 1 : -1;
        while (i11 != i12) {
            View viewM1985v = m1985v(i11);
            int iM1969K = m1969K();
            int iM1972M = m1972M();
            int iM1971L = this.f2942n - m1971L();
            int iM1968J = this.f2943o - m1968J();
            int iM1948C = AbstractC0589d0.m1948C(viewM1985v) - ((ViewGroup.MarginLayoutParams) ((C0591e0) viewM1985v.getLayoutParams())).leftMargin;
            int iM1952G = AbstractC0589d0.m1952G(viewM1985v) - ((ViewGroup.MarginLayoutParams) ((C0591e0) viewM1985v.getLayoutParams())).topMargin;
            int iM1951F = AbstractC0589d0.m1951F(viewM1985v) + ((ViewGroup.MarginLayoutParams) ((C0591e0) viewM1985v.getLayoutParams())).rightMargin;
            int iM1947A = AbstractC0589d0.m1947A(viewM1985v) + ((ViewGroup.MarginLayoutParams) ((C0591e0) viewM1985v.getLayoutParams())).bottomMargin;
            boolean z9 = iM1948C >= iM1971L || iM1951F >= iM1969K;
            boolean z11 = iM1952G >= iM1968J || iM1947A >= iM1972M;
            if (z9 && z11) {
                return viewM1985v;
            }
            i11 += i13;
        }
        return null;
    }

    /* JADX INFO: renamed from: W0 */
    public final View m3575W0(int i11, int i12, int i13) {
        int iM1953N;
        m3568P0();
        if (this.f6804z == null) {
            C0183h c0183h = new C0183h();
            c0183h.f553h = 1;
            this.f6804z = c0183h;
        }
        int iMo12699p = this.f6782B.mo12699p();
        int iMo12695l = this.f6782B.mo12695l();
        int i14 = i12 <= i11 ? -1 : 1;
        View view = null;
        View view2 = null;
        while (i11 != i12) {
            View viewM1985v = m1985v(i11);
            if (viewM1985v != null && (iM1953N = AbstractC0589d0.m1953N(viewM1985v)) >= 0 && iM1953N < i13) {
                if (((C0591e0) viewM1985v.getLayoutParams()).f2946a.m1872h()) {
                    if (view2 == null) {
                        view2 = viewM1985v;
                    }
                } else {
                    if (this.f6782B.mo12693j(viewM1985v) >= iMo12699p && this.f6782B.mo12690g(viewM1985v) <= iMo12695l) {
                        return viewM1985v;
                    }
                    if (view == null) {
                        view = viewM1985v;
                    }
                }
            }
            i11 += i14;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: X */
    public final void mo1895X() {
        m1982s0();
    }

    /* JADX INFO: renamed from: X0 */
    public final int m3576X0(int i11, C0597h0 c0597h0, C0603k0 c0603k0, boolean z9) {
        int iM3581c1;
        int iMo12695l;
        if (m3583e1() || !this.f6798t) {
            int iMo12695l2 = this.f6782B.mo12695l() - i11;
            if (iMo12695l2 <= 0) {
                return 0;
            }
            iM3581c1 = -m3581c1(-iMo12695l2, c0597h0, c0603k0);
        } else {
            int iMo12699p = i11 - this.f6782B.mo12699p();
            if (iMo12699p <= 0) {
                return 0;
            }
            iM3581c1 = m3581c1(iMo12699p, c0597h0, c0603k0);
        }
        int i12 = i11 + iM3581c1;
        if (!z9 || (iMo12695l = this.f6782B.mo12695l() - i12) <= 0) {
            return iM3581c1;
        }
        this.f6782B.mo12705v(iMo12695l);
        return iMo12695l + iM3581c1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: Y */
    public final void mo1975Y(RecyclerView recyclerView) {
        this.f6791K = (View) recyclerView.getParent();
    }

    /* JADX INFO: renamed from: Y0 */
    public final int m3577Y0(int i11, C0597h0 c0597h0, C0603k0 c0603k0, boolean z9) {
        int iM3581c1;
        int iMo12699p;
        if (m3583e1() || !this.f6798t) {
            int iMo12699p2 = i11 - this.f6782B.mo12699p();
            if (iMo12699p2 <= 0) {
                return 0;
            }
            iM3581c1 = -m3581c1(iMo12699p2, c0597h0, c0603k0);
        } else {
            int iMo12695l = this.f6782B.mo12695l() - i11;
            if (iMo12695l <= 0) {
                return 0;
            }
            iM3581c1 = m3581c1(-iMo12695l, c0597h0, c0603k0);
        }
        int i12 = i11 + iM3581c1;
        if (!z9 || (iMo12699p = i12 - this.f6782B.mo12699p()) <= 0) {
            return iM3581c1;
        }
        this.f6782B.mo12705v(-iMo12699p);
        return iM3581c1 - iMo12699p;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: Z */
    public final void mo1724Z(RecyclerView recyclerView) {
    }

    /* JADX INFO: renamed from: Z0 */
    public final int m3578Z0(View view) {
        int i11;
        int i12;
        if (m3583e1()) {
            i11 = ((C0591e0) view.getLayoutParams()).f2947b.top;
            i12 = ((C0591e0) view.getLayoutParams()).f2947b.bottom;
        } else {
            i11 = ((C0591e0) view.getLayoutParams()).f2947b.left;
            i12 = ((C0591e0) view.getLayoutParams()).f2947b.right;
        }
        return i11 + i12;
    }

    @Override // p367p5.InterfaceC8142j0
    /* JADX INFO: renamed from: a */
    public final PointF mo1726a(int i11) {
        View viewM1985v;
        if (m1987w() == 0 || (viewM1985v = m1985v(0)) == null) {
            return null;
        }
        int i12 = i11 < AbstractC0589d0.m1953N(viewM1985v) ? -1 : 1;
        return m3583e1() ? new PointF(0.0f, i12) : new PointF(i12, 0.0f);
    }

    /* JADX INFO: renamed from: a1 */
    public final View m3579a1(int i11) {
        View view = (View) this.f6789I.get(i11);
        return view != null ? view : this.f6802x.m1995d(i11);
    }

    /* JADX INFO: renamed from: b1 */
    public final int m3580b1() {
        if (this.f6800v.size() == 0) {
            return 0;
        }
        int size = this.f6800v.size();
        int iMax = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < size; i11++) {
            iMax = Math.max(iMax, ((C0177b) this.f6800v.get(i11)).f507a);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01f3  */
    /* JADX INFO: renamed from: c1 */
    public final int m3581c1(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        int i12;
        if (m1987w() != 0 && i11 != 0) {
            m3568P0();
            this.f6804z.f554i = true;
            boolean z9 = !m3583e1() && this.f6798t;
            int i13 = (!z9 ? i11 > 0 : i11 < 0) ? -1 : 1;
            int iAbs = Math.abs(i11);
            this.f6804z.f553h = i13;
            boolean zM3583e1 = m3583e1();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f2942n, this.f2940l);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.f2943o, this.f2941m);
            boolean z11 = !zM3583e1 && this.f6798t;
            C0179d c0179d = this.f6801w;
            if (i13 == 1) {
                View viewM1985v = m1985v(m1987w() - 1);
                if (viewM1985v != null) {
                    this.f6804z.f550e = this.f6782B.mo12690g(viewM1985v);
                    int iM1953N = AbstractC0589d0.m1953N(viewM1985v);
                    View viewM3573U0 = m3573U0(viewM1985v, (C0177b) this.f6800v.get(((int[]) c0179d.f525d)[iM1953N]));
                    C0183h c0183h = this.f6804z;
                    c0183h.getClass();
                    int i14 = iM1953N + 1;
                    c0183h.f549d = i14;
                    int[] iArr = (int[]) c0179d.f525d;
                    if (iArr.length <= i14) {
                        c0183h.f548c = -1;
                    } else {
                        c0183h.f548c = iArr[i14];
                    }
                    if (z11) {
                        c0183h.f550e = this.f6782B.mo12693j(viewM3573U0);
                        this.f6804z.f551f = this.f6782B.mo12699p() + (-this.f6782B.mo12693j(viewM3573U0));
                        C0183h c0183h2 = this.f6804z;
                        c0183h2.f551f = Math.max(c0183h2.f551f, 0);
                    } else {
                        c0183h.f550e = this.f6782B.mo12690g(viewM3573U0);
                        this.f6804z.f551f = this.f6782B.mo12690g(viewM3573U0) - this.f6782B.mo12695l();
                    }
                    int i15 = this.f6804z.f548c;
                    if ((i15 == -1 || i15 > this.f6800v.size() - 1) && this.f6804z.f549d <= this.f6803y.m2008b()) {
                        C0183h c0183h3 = this.f6804z;
                        int i16 = iAbs - c0183h3.f551f;
                        C0178c c0178c = this.f6793M;
                        c0178c.f521a = null;
                        if (i16 > 0) {
                            if (zM3583e1) {
                                this.f6801w.m435h(c0178c, iMakeMeasureSpec, iMakeMeasureSpec2, i16, c0183h3.f549d, -1, this.f6800v);
                            } else {
                                this.f6801w.m435h(c0178c, iMakeMeasureSpec2, iMakeMeasureSpec, i16, c0183h3.f549d, -1, this.f6800v);
                                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                                iMakeMeasureSpec = iMakeMeasureSpec;
                            }
                            c0179d.m439l(iMakeMeasureSpec, iMakeMeasureSpec2, this.f6804z.f549d);
                            c0179d.m419J(this.f6804z.f549d);
                        }
                    }
                    C0183h c0183h4 = this.f6804z;
                    c0183h4.f546a = iAbs - c0183h4.f551f;
                }
            } else {
                View viewM1985v2 = m1985v(0);
                if (viewM1985v2 != null) {
                    this.f6804z.f550e = this.f6782B.mo12693j(viewM1985v2);
                    int iM1953N2 = AbstractC0589d0.m1953N(viewM1985v2);
                    View viewM3571S0 = m3571S0(viewM1985v2, (C0177b) this.f6800v.get(((int[]) c0179d.f525d)[iM1953N2]));
                    C0183h c0183h5 = this.f6804z;
                    c0183h5.getClass();
                    int i17 = ((int[]) c0179d.f525d)[iM1953N2];
                    if (i17 == -1) {
                        i17 = 0;
                    }
                    if (i17 > 0) {
                        this.f6804z.f549d = iM1953N2 - ((C0177b) this.f6800v.get(i17 - 1)).f510d;
                    } else {
                        c0183h5.f549d = -1;
                    }
                    C0183h c0183h6 = this.f6804z;
                    c0183h6.f548c = i17 > 0 ? i17 - 1 : 0;
                    if (z11) {
                        c0183h6.f550e = this.f6782B.mo12690g(viewM3571S0);
                        this.f6804z.f551f = this.f6782B.mo12690g(viewM3571S0) - this.f6782B.mo12695l();
                        C0183h c0183h7 = this.f6804z;
                        c0183h7.f551f = Math.max(c0183h7.f551f, 0);
                    } else {
                        c0183h6.f550e = this.f6782B.mo12693j(viewM3571S0);
                        this.f6804z.f551f = this.f6782B.mo12699p() + (-this.f6782B.mo12693j(viewM3571S0));
                    }
                    C0183h c0183h8 = this.f6804z;
                    c0183h8.f546a = iAbs - c0183h8.f551f;
                }
            }
            C0183h c0183h9 = this.f6804z;
            int iM3569Q0 = m3569Q0(c0597h0, c0603k0, c0183h9) + c0183h9.f551f;
            if (iM3569Q0 >= 0) {
                if (z9) {
                    if (iAbs > iM3569Q0) {
                        i12 = (-i13) * iM3569Q0;
                    } else {
                        i12 = i11;
                    }
                } else if (iAbs > iM3569Q0) {
                    i12 = i13 * iM3569Q0;
                } else {
                    i12 = i11;
                }
                this.f6782B.mo12705v(-i12);
                this.f6804z.f552g = i12;
                return i12;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: d1 */
    public final int m3582d1(int i11) {
        if (m1987w() == 0 || i11 == 0) {
            return 0;
        }
        m3568P0();
        boolean zM3583e1 = m3583e1();
        View view = this.f6791K;
        int width = zM3583e1 ? view.getWidth() : view.getHeight();
        int i12 = zM3583e1 ? this.f2942n : this.f2943o;
        int iM1966I = m1966I();
        C0180e c0180e = this.f6781A;
        if (iM1966I == 1) {
            int iAbs = Math.abs(i11);
            if (i11 < 0) {
                return -Math.min((i12 + c0180e.f531d) - width, iAbs);
            }
            int i13 = c0180e.f531d;
            if (i13 + i11 > 0) {
                return -i13;
            }
        } else {
            if (i11 > 0) {
                return Math.min((i12 - c0180e.f531d) - width, i11);
            }
            int i14 = c0180e.f531d;
            if (i14 + i11 < 0) {
                return -i14;
            }
        }
        return i11;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: e */
    public final boolean mo1733e() {
        if (this.f6795q == 0) {
            return m3583e1();
        }
        if (!m3583e1()) {
            return true;
        }
        int i11 = this.f2942n;
        View view = this.f6791K;
        return i11 > (view != null ? view.getWidth() : 0);
    }

    /* JADX INFO: renamed from: e1 */
    public final boolean m3583e1() {
        int i11 = this.f6794p;
        return i11 == 0 || i11 == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: f */
    public final boolean mo1735f() {
        if (this.f6795q == 0) {
            return !m3583e1();
        }
        if (!m3583e1()) {
            int i11 = this.f2943o;
            View view = this.f6791K;
            if (i11 <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: f0 */
    public final void mo1681f0(int i11, int i12) {
        m3587i1(i11);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:75:0x010a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0117 A[SYNTHETIC] */
    /* JADX INFO: renamed from: f1 */
    public final void m3584f1(C0597h0 c0597h0, C0183h c0183h) {
        int iM1987w;
        int i11;
        int iM1987w2;
        int i12;
        View viewM1985v;
        int i13;
        if (c0183h.f554i) {
            int i14 = c0183h.f553h;
            C0179d c0179d = this.f6801w;
            int i15 = -1;
            if (i14 == -1) {
                if (c0183h.f551f < 0 || (iM1987w2 = m1987w()) == 0 || (viewM1985v = m1985v((i12 = iM1987w2 - 1))) == null || (i13 = ((int[]) c0179d.f525d)[AbstractC0589d0.m1953N(viewM1985v)]) == -1) {
                    return;
                }
                C0177b c0177b = (C0177b) this.f6800v.get(i13);
                for (int i16 = i12; i16 >= 0; i16--) {
                    View viewM1985v2 = m1985v(i16);
                    if (viewM1985v2 != null) {
                        int i17 = c0183h.f551f;
                        if (!m3583e1() && this.f6798t) {
                            if (this.f6782B.mo12690g(viewM1985v2) > i17) {
                                break;
                            }
                            if (c0177b.f517k != AbstractC0589d0.m1953N(viewM1985v2)) {
                                continue;
                            } else if (i13 <= 0) {
                                iM1987w2 = i16;
                                break;
                            } else {
                                i13 += c0183h.f553h;
                                c0177b = (C0177b) this.f6800v.get(i13);
                                iM1987w2 = i16;
                            }
                        } else {
                            if (this.f6782B.mo12693j(viewM1985v2) < this.f6782B.mo12694k() - i17) {
                                break;
                            }
                            if (c0177b.f517k != AbstractC0589d0.m1953N(viewM1985v2)) {
                                continue;
                            } else if (i13 <= 0) {
                                iM1987w2 = i16;
                                break;
                            } else {
                                i13 += c0183h.f553h;
                                c0177b = (C0177b) this.f6800v.get(i13);
                                iM1987w2 = i16;
                            }
                        }
                    }
                }
                while (i12 >= iM1987w2) {
                    View viewM1985v3 = m1985v(i12);
                    if (m1985v(i12) != null) {
                        this.f2929a.m1945j(i12);
                    }
                    c0597h0.m2000i(viewM1985v3);
                    i12--;
                }
                return;
            }
            if (c0183h.f551f >= 0 && (iM1987w = m1987w()) != 0) {
                View viewM1985v4 = m1985v(0);
                if (viewM1985v4 == null || (i11 = ((int[]) c0179d.f525d)[AbstractC0589d0.m1953N(viewM1985v4)]) == -1) {
                    return;
                }
                C0177b c0177b2 = (C0177b) this.f6800v.get(i11);
                for (int i18 = 0; i18 < iM1987w; i18++) {
                    View viewM1985v5 = m1985v(i18);
                    if (viewM1985v5 != null) {
                        int i19 = c0183h.f551f;
                        if (!m3583e1() && this.f6798t) {
                            if (this.f6782B.mo12694k() - this.f6782B.mo12693j(viewM1985v5) > i19) {
                                break;
                            }
                            if (c0177b2.f518l != AbstractC0589d0.m1953N(viewM1985v5)) {
                                continue;
                            } else if (i11 >= this.f6800v.size() - 1) {
                                i15 = i18;
                                break;
                            } else {
                                i11 += c0183h.f553h;
                                c0177b2 = (C0177b) this.f6800v.get(i11);
                                i15 = i18;
                            }
                        } else {
                            if (this.f6782B.mo12690g(viewM1985v5) > i19) {
                                break;
                            }
                            if (c0177b2.f518l != AbstractC0589d0.m1953N(viewM1985v5)) {
                                continue;
                            } else if (i11 >= this.f6800v.size() - 1) {
                                i15 = i18;
                                break;
                            } else {
                                i11 += c0183h.f553h;
                                c0177b2 = (C0177b) this.f6800v.get(i11);
                                i15 = i18;
                            }
                        }
                    }
                }
                while (i15 >= 0) {
                    View viewM1985v6 = m1985v(i15);
                    if (m1985v(i15) != null) {
                        this.f2929a.m1945j(i15);
                    }
                    c0597h0.m2000i(viewM1985v6);
                    i15--;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: g */
    public final boolean mo1682g(C0591e0 c0591e0) {
        return c0591e0 instanceof C0182g;
    }

    /* JADX INFO: renamed from: g1 */
    public final void m3585g1(int i11) {
        if (this.f6794p != i11) {
            m1982s0();
            this.f6794p = i11;
            this.f6782B = null;
            this.f6783C = null;
            this.f6800v.clear();
            C0180e c0180e = this.f6781A;
            C0180e.m455b(c0180e);
            c0180e.f531d = 0;
            m1989x0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: h0 */
    public final void mo1685h0(int i11, int i12) {
        m3587i1(Math.min(i11, i12));
    }

    /* JADX INFO: renamed from: h1 */
    public final boolean m3586h1(View view, int i11, int i12, C0182g c0182g) {
        return (!view.isLayoutRequested() && this.f2936h && m3564S(view.getWidth(), i11, ((ViewGroup.MarginLayoutParams) c0182g).width) && m3564S(view.getHeight(), i12, ((ViewGroup.MarginLayoutParams) c0182g).height)) ? false : true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: i0 */
    public final void mo1687i0(int i11, int i12) {
        m3587i1(i11);
    }

    /* JADX INFO: renamed from: i1 */
    public final void m3587i1(int i11) {
        View viewM3574V0 = m3574V0(m1987w() - 1, -1);
        if (i11 >= (viewM3574V0 != null ? AbstractC0589d0.m1953N(viewM3574V0) : -1)) {
            return;
        }
        int iM1987w = m1987w();
        C0179d c0179d = this.f6801w;
        c0179d.m442o(iM1987w);
        c0179d.m443p(iM1987w);
        c0179d.m441n(iM1987w);
        if (i11 >= ((int[]) c0179d.f525d).length) {
            return;
        }
        this.f6792L = i11;
        View viewM1985v = m1985v(0);
        if (viewM1985v == null) {
            return;
        }
        this.f6785E = AbstractC0589d0.m1953N(viewM1985v);
        if (m3583e1() || !this.f6798t) {
            this.f6786F = this.f6782B.mo12693j(viewM1985v) - this.f6782B.mo12699p();
        } else {
            this.f6786F = this.f6782B.mo12696m() + this.f6782B.mo12690g(viewM1985v);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: j0 */
    public final void mo1979j0(int i11) {
        m3587i1(i11);
    }

    /* JADX INFO: renamed from: j1 */
    public final void m3588j1(C0180e c0180e, boolean z9, boolean z11) {
        int i11;
        if (z11) {
            int i12 = m3583e1() ? this.f2941m : this.f2940l;
            this.f6804z.f547b = i12 == 0 || i12 == Integer.MIN_VALUE;
        } else {
            this.f6804z.f547b = false;
        }
        if (m3583e1() || !this.f6798t) {
            this.f6804z.f546a = this.f6782B.mo12695l() - c0180e.f530c;
        } else {
            this.f6804z.f546a = c0180e.f530c - m1971L();
        }
        C0183h c0183h = this.f6804z;
        c0183h.f549d = c0180e.f528a;
        c0183h.f553h = 1;
        c0183h.f550e = c0180e.f530c;
        c0183h.f551f = Integer.MIN_VALUE;
        c0183h.f548c = c0180e.f529b;
        if (!z9 || this.f6800v.size() <= 1 || (i11 = c0180e.f529b) < 0 || i11 >= this.f6800v.size() - 1) {
            return;
        }
        C0177b c0177b = (C0177b) this.f6800v.get(c0180e.f529b);
        C0183h c0183h2 = this.f6804z;
        c0183h2.f548c++;
        c0183h2.f549d += c0177b.f510d;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: k */
    public final int mo1741k(C0603k0 c0603k0) {
        return m3565M0(c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: k0 */
    public final void mo1688k0(RecyclerView recyclerView, int i11, int i12) {
        m3587i1(i11);
        m3587i1(i11);
    }

    /* JADX INFO: renamed from: k1 */
    public final void m3589k1(C0180e c0180e, boolean z9, boolean z11) {
        if (z11) {
            int i11 = m3583e1() ? this.f2941m : this.f2940l;
            this.f6804z.f547b = i11 == 0 || i11 == Integer.MIN_VALUE;
        } else {
            this.f6804z.f547b = false;
        }
        if (m3583e1() || !this.f6798t) {
            this.f6804z.f546a = c0180e.f530c - this.f6782B.mo12699p();
        } else {
            this.f6804z.f546a = (this.f6791K.getWidth() - c0180e.f530c) - this.f6782B.mo12699p();
        }
        C0183h c0183h = this.f6804z;
        c0183h.f549d = c0180e.f528a;
        c0183h.f553h = -1;
        c0183h.f550e = c0180e.f530c;
        c0183h.f551f = Integer.MIN_VALUE;
        int i12 = c0180e.f529b;
        c0183h.f548c = i12;
        if (!z9 || i12 <= 0) {
            return;
        }
        int size = this.f6800v.size();
        int i13 = c0180e.f529b;
        if (size > i13) {
            C0177b c0177b = (C0177b) this.f6800v.get(i13);
            C0183h c0183h2 = this.f6804z;
            c0183h2.f548c--;
            c0183h2.f549d -= c0177b.f510d;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: l */
    public final int mo1689l(C0603k0 c0603k0) {
        return m3566N0(c0603k0);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0194  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:119:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:128:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:131:0x0200  */
    /* JADX WARN: Code duplicated, block: B:135:0x0217  */
    /* JADX WARN: Code duplicated, block: B:139:0x021d  */
    /* JADX WARN: Code duplicated, block: B:142:0x022a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0237  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:79:0x0108  */
    /* JADX WARN: Code duplicated, block: B:80:0x010d  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0128  */
    /* JADX WARN: Code duplicated, block: B:85:0x0137  */
    /* JADX WARN: Code duplicated, block: B:86:0x0143  */
    /* JADX WARN: Code duplicated, block: B:88:0x0147  */
    /* JADX WARN: Code duplicated, block: B:89:0x0155  */
    /* JADX WARN: Code duplicated, block: B:91:0x015f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0173  */
    /* JADX WARN: Code duplicated, block: B:98:0x0175  */
    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: l0 */
    public final void mo1690l0(C0597h0 c0597h0, C0603k0 c0603k0) {
        View viewM3570R0;
        FlexboxLayoutManager flexboxLayoutManager;
        AbstractC5233d0 abstractC5233d0;
        int iM1953N;
        int i11;
        int size;
        int i12;
        int i13;
        View viewMo1751r;
        View viewM1985v;
        boolean z9;
        int iMo12693j;
        boolean z11;
        int i14;
        boolean z12;
        int i15;
        int i16;
        int i17;
        this.f6802x = c0597h0;
        this.f6803y = c0603k0;
        int iM2008b = c0603k0.m2008b();
        if (iM2008b == 0 && c0603k0.f2993g) {
            return;
        }
        int iM1966I = m1966I();
        int i18 = this.f6794p;
        if (i18 == 0) {
            this.f6798t = iM1966I == 1;
            this.f6799u = this.f6795q == 2;
        } else if (i18 == 1) {
            this.f6798t = iM1966I != 1;
            this.f6799u = this.f6795q == 2;
        } else if (i18 == 2) {
            boolean z13 = iM1966I == 1;
            this.f6798t = z13;
            if (this.f6795q == 2) {
                this.f6798t = !z13;
            }
            this.f6799u = false;
        } else if (i18 != 3) {
            this.f6798t = false;
            this.f6799u = false;
        } else {
            boolean z14 = iM1966I == 1;
            this.f6798t = z14;
            if (this.f6795q == 2) {
                this.f6798t = !z14;
            }
            this.f6799u = true;
        }
        m3568P0();
        if (this.f6804z == null) {
            C0183h c0183h = new C0183h();
            c0183h.f553h = 1;
            this.f6804z = c0183h;
        }
        C0179d c0179d = this.f6801w;
        c0179d.m442o(iM2008b);
        c0179d.m443p(iM2008b);
        c0179d.m441n(iM2008b);
        this.f6804z.f554i = false;
        C0184i c0184i = this.f6784D;
        if (c0184i != null && (i17 = c0184i.f555a) >= 0 && i17 < iM2008b) {
            this.f6785E = i17;
        }
        C0180e c0180e = this.f6781A;
        if (!c0180e.f533f || this.f6785E != -1 || c0184i != null) {
            C0180e.m455b(c0180e);
            C0184i c0184i2 = this.f6784D;
            if (c0603k0.f2993g || (i13 = this.f6785E) == -1) {
                if (m1987w() != 0) {
                    if (c0180e.f532e) {
                        viewM3570R0 = m3572T0(c0603k0.m2008b());
                    } else {
                        viewM3570R0 = m3570R0(c0603k0.m2008b());
                    }
                    if (viewM3570R0 != null) {
                        flexboxLayoutManager = c0180e.f535h;
                        if (flexboxLayoutManager.f6795q == 0) {
                            abstractC5233d0 = flexboxLayoutManager.f6783C;
                        } else {
                            abstractC5233d0 = flexboxLayoutManager.f6782B;
                        }
                        if (flexboxLayoutManager.m3583e1() && flexboxLayoutManager.f6798t) {
                            if (c0180e.f532e) {
                                c0180e.f530c = abstractC5233d0.m12701r() + abstractC5233d0.mo12693j(viewM3570R0);
                            } else {
                                c0180e.f530c = abstractC5233d0.mo12690g(viewM3570R0);
                            }
                        } else if (c0180e.f532e) {
                            c0180e.f530c = abstractC5233d0.m12701r() + abstractC5233d0.mo12690g(viewM3570R0);
                        } else {
                            c0180e.f530c = abstractC5233d0.mo12693j(viewM3570R0);
                        }
                        iM1953N = AbstractC0589d0.m1953N(viewM3570R0);
                        c0180e.f528a = iM1953N;
                        c0180e.f534g = false;
                        int[] iArr = (int[]) flexboxLayoutManager.f6801w.f525d;
                        if (iM1953N == -1) {
                            iM1953N = 0;
                        }
                        i11 = iArr[iM1953N];
                        if (i11 == -1) {
                            i11 = 0;
                        }
                        c0180e.f529b = i11;
                        size = flexboxLayoutManager.f6800v.size();
                        i12 = c0180e.f529b;
                        if (size > i12) {
                            c0180e.f528a = ((C0177b) flexboxLayoutManager.f6800v.get(i12)).f517k;
                        }
                    } else {
                        C0180e.m454a(c0180e);
                        c0180e.f528a = 0;
                        c0180e.f529b = 0;
                    }
                } else {
                    C0180e.m454a(c0180e);
                    c0180e.f528a = 0;
                    c0180e.f529b = 0;
                }
            } else if (i13 < 0 || i13 >= c0603k0.m2008b()) {
                this.f6785E = -1;
                this.f6786F = Integer.MIN_VALUE;
                if (m1987w() != 0) {
                    if (c0180e.f532e) {
                        viewM3570R0 = m3572T0(c0603k0.m2008b());
                    } else {
                        viewM3570R0 = m3570R0(c0603k0.m2008b());
                    }
                    if (viewM3570R0 != null) {
                        flexboxLayoutManager = c0180e.f535h;
                        if (flexboxLayoutManager.f6795q == 0) {
                            abstractC5233d0 = flexboxLayoutManager.f6783C;
                        } else {
                            abstractC5233d0 = flexboxLayoutManager.f6782B;
                        }
                        if (flexboxLayoutManager.m3583e1()) {
                            if (c0180e.f532e) {
                                c0180e.f530c = abstractC5233d0.m12701r() + abstractC5233d0.mo12690g(viewM3570R0);
                            } else {
                                c0180e.f530c = abstractC5233d0.mo12693j(viewM3570R0);
                            }
                        } else if (c0180e.f532e) {
                            c0180e.f530c = abstractC5233d0.m12701r() + abstractC5233d0.mo12690g(viewM3570R0);
                        } else {
                            c0180e.f530c = abstractC5233d0.mo12693j(viewM3570R0);
                        }
                        iM1953N = AbstractC0589d0.m1953N(viewM3570R0);
                        c0180e.f528a = iM1953N;
                        c0180e.f534g = false;
                        int[] iArr2 = (int[]) flexboxLayoutManager.f6801w.f525d;
                        if (iM1953N == -1) {
                            iM1953N = 0;
                        }
                        i11 = iArr2[iM1953N];
                        if (i11 == -1) {
                            i11 = 0;
                        }
                        c0180e.f529b = i11;
                        size = flexboxLayoutManager.f6800v.size();
                        i12 = c0180e.f529b;
                        if (size > i12) {
                            c0180e.f528a = ((C0177b) flexboxLayoutManager.f6800v.get(i12)).f517k;
                        }
                    } else {
                        C0180e.m454a(c0180e);
                        c0180e.f528a = 0;
                        c0180e.f529b = 0;
                    }
                } else {
                    C0180e.m454a(c0180e);
                    c0180e.f528a = 0;
                    c0180e.f529b = 0;
                }
            } else {
                int i19 = this.f6785E;
                c0180e.f528a = i19;
                c0180e.f529b = ((int[]) c0179d.f525d)[i19];
                C0184i c0184i3 = this.f6784D;
                if (c0184i3 != null) {
                    int iM2008b2 = c0603k0.m2008b();
                    int i21 = c0184i3.f555a;
                    if (i21 >= 0 && i21 < iM2008b2) {
                        c0180e.f530c = this.f6782B.mo12699p() + c0184i2.f556b;
                        c0180e.f534g = true;
                        c0180e.f529b = -1;
                    } else if (this.f6786F == Integer.MIN_VALUE) {
                        viewMo1751r = mo1751r(this.f6785E);
                        if (viewMo1751r != null) {
                            if (m1987w() > 0 && (viewM1985v = m1985v(0)) != null) {
                                if (this.f6785E < AbstractC0589d0.m1953N(viewM1985v)) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                c0180e.f532e = z9;
                            }
                            C0180e.m454a(c0180e);
                        } else if (this.f6782B.mo12691h(viewMo1751r) > this.f6782B.mo12700q()) {
                            C0180e.m454a(c0180e);
                        } else if (this.f6782B.mo12693j(viewMo1751r) - this.f6782B.mo12699p() < 0) {
                            c0180e.f530c = this.f6782B.mo12699p();
                            c0180e.f532e = false;
                        } else if (this.f6782B.mo12695l() - this.f6782B.mo12690g(viewMo1751r) < 0) {
                            c0180e.f530c = this.f6782B.mo12695l();
                            c0180e.f532e = true;
                        } else {
                            if (c0180e.f532e) {
                                iMo12693j = this.f6782B.m12701r() + this.f6782B.mo12690g(viewMo1751r);
                            } else {
                                iMo12693j = this.f6782B.mo12693j(viewMo1751r);
                            }
                            c0180e.f530c = iMo12693j;
                        }
                    } else if (m3583e1() && this.f6798t) {
                        c0180e.f530c = this.f6786F - this.f6782B.mo12696m();
                    } else {
                        c0180e.f530c = this.f6782B.mo12699p() + this.f6786F;
                    }
                } else if (this.f6786F == Integer.MIN_VALUE) {
                    viewMo1751r = mo1751r(this.f6785E);
                    if (viewMo1751r != null) {
                        if (m1987w() > 0) {
                            if (this.f6785E < AbstractC0589d0.m1953N(viewM1985v)) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            c0180e.f532e = z9;
                        }
                        C0180e.m454a(c0180e);
                    } else if (this.f6782B.mo12691h(viewMo1751r) > this.f6782B.mo12700q()) {
                        C0180e.m454a(c0180e);
                    } else if (this.f6782B.mo12693j(viewMo1751r) - this.f6782B.mo12699p() < 0) {
                        c0180e.f530c = this.f6782B.mo12699p();
                        c0180e.f532e = false;
                    } else if (this.f6782B.mo12695l() - this.f6782B.mo12690g(viewMo1751r) < 0) {
                        c0180e.f530c = this.f6782B.mo12695l();
                        c0180e.f532e = true;
                    } else {
                        if (c0180e.f532e) {
                            iMo12693j = this.f6782B.m12701r() + this.f6782B.mo12690g(viewMo1751r);
                        } else {
                            iMo12693j = this.f6782B.mo12693j(viewMo1751r);
                        }
                        c0180e.f530c = iMo12693j;
                    }
                } else if (m3583e1()) {
                    c0180e.f530c = this.f6782B.mo12699p() + this.f6786F;
                } else {
                    c0180e.f530c = this.f6782B.mo12699p() + this.f6786F;
                }
            }
            c0180e.f533f = true;
        }
        m1980q(c0597h0);
        if (c0180e.f532e) {
            m3589k1(c0180e, false, true);
        } else {
            m3588j1(c0180e, false, true);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f2942n, this.f2940l);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.f2943o, this.f2941m);
        int i22 = this.f2942n;
        int i23 = this.f2943o;
        boolean zM3583e1 = m3583e1();
        Context context = this.f6790J;
        if (zM3583e1) {
            int i24 = this.f6787G;
            z11 = (i24 == Integer.MIN_VALUE || i24 == i22) ? false : true;
            C0183h c0183h2 = this.f6804z;
            i14 = c0183h2.f547b ? context.getResources().getDisplayMetrics().heightPixels : c0183h2.f546a;
        } else {
            int i25 = this.f6788H;
            z11 = (i25 == Integer.MIN_VALUE || i25 == i23) ? false : true;
            C0183h c0183h3 = this.f6804z;
            i14 = c0183h3.f547b ? context.getResources().getDisplayMetrics().widthPixels : c0183h3.f546a;
        }
        int i26 = i14;
        this.f6787G = i22;
        this.f6788H = i23;
        int i27 = this.f6792L;
        C0178c c0178c = this.f6793M;
        if (i27 != -1 || (this.f6785E == -1 && !z11)) {
            int iMin = i27 != -1 ? Math.min(i27, c0180e.f528a) : c0180e.f528a;
            c0178c.f521a = null;
            if (m3583e1()) {
                if (this.f6800v.size() > 0) {
                    c0179d.m437j(iMin, this.f6800v);
                    this.f6801w.m435h(this.f6793M, iMakeMeasureSpec, iMakeMeasureSpec2, i26, iMin, c0180e.f528a, this.f6800v);
                } else {
                    c0179d.m441n(iM2008b);
                    this.f6801w.m435h(this.f6793M, iMakeMeasureSpec, iMakeMeasureSpec2, i26, 0, -1, this.f6800v);
                }
            } else if (this.f6800v.size() > 0) {
                c0179d.m437j(iMin, this.f6800v);
                int i28 = iMin;
                this.f6801w.m435h(this.f6793M, iMakeMeasureSpec2, iMakeMeasureSpec, i26, i28, c0180e.f528a, this.f6800v);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                iMin = i28;
            } else {
                c0179d.m441n(iM2008b);
                this.f6801w.m435h(this.f6793M, iMakeMeasureSpec2, iMakeMeasureSpec, i26, 0, -1, this.f6800v);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.f6800v = c0178c.f521a;
            c0179d.m439l(iMakeMeasureSpec, iMakeMeasureSpec2, iMin);
            c0179d.m419J(iMin);
        } else if (!c0180e.f532e) {
            this.f6800v.clear();
            c0178c.f521a = null;
            if (m3583e1()) {
                this.f6801w.m435h(this.f6793M, iMakeMeasureSpec, iMakeMeasureSpec2, i26, 0, c0180e.f528a, this.f6800v);
            } else {
                this.f6801w.m435h(this.f6793M, iMakeMeasureSpec2, iMakeMeasureSpec, i26, 0, c0180e.f528a, this.f6800v);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.f6800v = c0178c.f521a;
            c0179d.m439l(iMakeMeasureSpec, iMakeMeasureSpec2, 0);
            c0179d.m419J(0);
            int i29 = ((int[]) c0179d.f525d)[c0180e.f528a];
            c0180e.f529b = i29;
            this.f6804z.f548c = i29;
        }
        m3569Q0(c0597h0, c0603k0, this.f6804z);
        if (c0180e.f532e) {
            i16 = this.f6804z.f550e;
            z12 = true;
            m3588j1(c0180e, true, false);
            m3569Q0(c0597h0, c0603k0, this.f6804z);
            i15 = this.f6804z.f550e;
        } else {
            z12 = true;
            i15 = this.f6804z.f550e;
            m3589k1(c0180e, true, false);
            m3569Q0(c0597h0, c0603k0, this.f6804z);
            i16 = this.f6804z.f550e;
        }
        if (m1987w() > 0) {
            if (c0180e.f532e) {
                m3577Y0(m3576X0(i15, c0597h0, c0603k0, z12) + i16, c0597h0, c0603k0, false);
            } else {
                m3576X0(m3577Y0(i16, c0597h0, c0603k0, z12) + i15, c0597h0, c0603k0, false);
            }
        }
    }

    /* JADX INFO: renamed from: l1 */
    public final void m3590l1(View view, int i11) {
        this.f6789I.put(i11, view);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: m */
    public final int mo1691m(C0603k0 c0603k0) {
        return m3567O0(c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: m0 */
    public final void mo1692m0(C0603k0 c0603k0) {
        this.f6784D = null;
        this.f6785E = -1;
        this.f6786F = Integer.MIN_VALUE;
        this.f6792L = -1;
        C0180e.m455b(this.f6781A);
        this.f6789I.clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: n */
    public final int mo1745n(C0603k0 c0603k0) {
        return m3565M0(c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: n0 */
    public final void mo1746n0(Parcelable parcelable) {
        if (parcelable instanceof C0184i) {
            this.f6784D = (C0184i) parcelable;
            m1989x0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: o */
    public final int mo1693o(C0603k0 c0603k0) {
        return m3566N0(c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: o0 */
    public final Parcelable mo1748o0() {
        C0184i c0184i = this.f6784D;
        if (c0184i != null) {
            C0184i c0184i2 = new C0184i();
            c0184i2.f555a = c0184i.f555a;
            c0184i2.f556b = c0184i.f556b;
            return c0184i2;
        }
        C0184i c0184i3 = new C0184i();
        if (m1987w() <= 0) {
            c0184i3.f555a = -1;
            return c0184i3;
        }
        View viewM1985v = m1985v(0);
        c0184i3.f555a = AbstractC0589d0.m1953N(viewM1985v);
        c0184i3.f556b = this.f6782B.mo12693j(viewM1985v) - this.f6782B.mo12699p();
        return c0184i3;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: p */
    public final int mo1695p(C0603k0 c0603k0) {
        return m3567O0(c0603k0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: s */
    public final C0591e0 mo1697s() {
        C0182g c0182g = new C0182g(-2, -2);
        c0182g.f543e = 0.0f;
        c0182g.f544f = 1.0f;
        c0182g.f545s = -1;
        c0182g.f537H = -1.0f;
        c0182g.f540Q = CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
        c0182g.f541X = CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
        return c0182g;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: t */
    public final C0591e0 mo1699t(Context context, AttributeSet attributeSet) {
        C0182g c0182g = new C0182g(context, attributeSet);
        c0182g.f543e = 0.0f;
        c0182g.f544f = 1.0f;
        c0182g.f545s = -1;
        c0182g.f537H = -1.0f;
        c0182g.f540Q = CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
        c0182g.f541X = CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
        return c0182g;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: y0 */
    public final int mo1706y0(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        if (!m3583e1() || this.f6795q == 0) {
            int iM3581c1 = m3581c1(i11, c0597h0, c0603k0);
            this.f6789I.clear();
            return iM3581c1;
        }
        int iM3582d1 = m3582d1(i11);
        this.f6781A.f531d += iM3582d1;
        this.f6783C.mo12705v(-iM3582d1);
        return iM3582d1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: z0 */
    public final void mo1753z0(int i11) {
        this.f6785E = i11;
        this.f6786F = Integer.MIN_VALUE;
        C0184i c0184i = this.f6784D;
        if (c0184i != null) {
            c0184i.f555a = -1;
        }
        m1989x0();
    }
}
