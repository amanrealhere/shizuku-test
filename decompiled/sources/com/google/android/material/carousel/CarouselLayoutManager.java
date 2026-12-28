package com.google.android.material.carousel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.C0591e0;
import androidx.recyclerview.widget.C0597h0;
import androidx.recyclerview.widget.C0603k0;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.app.smartcapture.R;
import fk.ViewOnLayoutChangeListenerC4756e;
import ma.C7239a;
import ma.C7240b;
import ma.C7241c;
import p023b0.C0962f;
import p083d4.AbstractC3915v0;
import p089da.AbstractC3985a;
import p367p5.InterfaceC8142j0;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends AbstractC0589d0 implements InterfaceC8142j0 {

    /* JADX INFO: renamed from: p */
    public final C0962f f7086p;

    /* JADX INFO: renamed from: q */
    public AbstractC3915v0 f7087q;

    /* JADX INFO: renamed from: r */
    public final View.OnLayoutChangeListener f7088r;

    public CarouselLayoutManager() {
        C0962f c0962f = new C0962f();
        new C7240b();
        this.f7088r = new ViewOnLayoutChangeListenerC4756e(2, this);
        this.f7086p = c0962f;
        m1989x0();
        m3703P0(0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: A0 */
    public final int mo1668A0(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        if (!mo1735f() || m1987w() == 0 || i11 == 0) {
            return 0;
        }
        c0597h0.m1995d(0);
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: B */
    public final void mo1959B(Rect rect, View view) {
        RecyclerView.m1760a0(rect, view);
        rect.centerY();
        if (m3701N0()) {
            rect.centerX();
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: J0 */
    public final void mo1711J0(RecyclerView recyclerView, int i11) {
        C7239a c7239a = new C7239a(recyclerView.getContext());
        c7239a.f34495a = i11;
        m1970K0(c7239a);
    }

    /* JADX INFO: renamed from: M0 */
    public final float m3700M0(float f11, float f12) {
        return m3702O0() ? f11 - f12 : f11 + f12;
    }

    /* JADX INFO: renamed from: N0 */
    public final boolean m3701N0() {
        return this.f7087q.f20496a == 0;
    }

    /* JADX INFO: renamed from: O0 */
    public final boolean m3702O0() {
        return m3701N0() && m1966I() == 1;
    }

    /* JADX INFO: renamed from: P0 */
    public final void m3703P0(int i11) {
        C7241c c7241c;
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "invalid orientation:"));
        }
        mo1730c(null);
        AbstractC3915v0 abstractC3915v0 = this.f7087q;
        if (abstractC3915v0 == null || i11 != abstractC3915v0.f20496a) {
            if (i11 == 0) {
                c7241c = new C7241c(this, 1);
            } else {
                if (i11 != 1) {
                    throw new IllegalArgumentException("invalid orientation");
                }
                c7241c = new C7241c(this, 0);
            }
            this.f7087q = c7241c;
            m1989x0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: R */
    public final boolean mo1716R() {
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: Y */
    public final void mo1975Y(RecyclerView recyclerView) {
        Context context = recyclerView.getContext();
        C0962f c0962f = this.f7086p;
        float dimension = c0962f.f4039a;
        if (dimension <= 0.0f) {
            dimension = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        c0962f.f4039a = dimension;
        float dimension2 = c0962f.f4040b;
        if (dimension2 <= 0.0f) {
            dimension2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        c0962f.f4040b = dimension2;
        m1989x0();
        recyclerView.addOnLayoutChangeListener(this.f7088r);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: Z */
    public final void mo1724Z(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.f7088r);
    }

    @Override // p367p5.InterfaceC8142j0
    /* JADX INFO: renamed from: a */
    public final PointF mo1726a(int i11) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: a0 */
    public final View mo1678a0(View view, int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        byte b9;
        if (m1987w() == 0) {
            return null;
        }
        int i12 = this.f7087q.f20496a;
        if (i11 == 1) {
            b9 = -1;
        } else if (i11 == 2) {
            b9 = 1;
        } else if (i11 != 17) {
            if (i11 != 33) {
                if (i11 != 66) {
                    if (i11 != 130) {
                        AbstractC10177l0.m19454t(i11, "Unknown focus request:", "CarouselLayoutManager");
                    } else if (i12 == 1) {
                        b9 = 1;
                    }
                    b9 = -2147483648;
                } else if (i12 != 0) {
                    b9 = -2147483648;
                } else if (m3702O0()) {
                    b9 = -1;
                } else {
                    b9 = 1;
                }
            } else if (i12 == 1) {
                b9 = -1;
            } else {
                b9 = -2147483648;
            }
        } else if (i12 != 0) {
            b9 = -2147483648;
        } else if (m3702O0()) {
            b9 = 1;
        } else {
            b9 = -1;
        }
        if (b9 == -2147483648) {
            return null;
        }
        if (b9 == -1) {
            if (AbstractC0589d0.m1953N(view) == 0) {
                return null;
            }
            int iM1953N = AbstractC0589d0.m1953N(m1985v(0)) - 1;
            if (iM1953N < 0 || iM1953N >= m1965H()) {
                return m1985v(m3702O0() ? m1987w() - 1 : 0);
            }
            this.f7087q.mo11340e();
            throw null;
        }
        if (AbstractC0589d0.m1953N(view) == m1965H() - 1) {
            return null;
        }
        int iM1953N2 = AbstractC0589d0.m1953N(m1985v(m1987w() - 1)) + 1;
        if (iM1953N2 < 0 || iM1953N2 >= m1965H()) {
            return m1985v(m3702O0() ? 0 : m1987w() - 1);
        }
        this.f7087q.mo11340e();
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: b0 */
    public final void mo1728b0(AccessibilityEvent accessibilityEvent) {
        super.mo1728b0(accessibilityEvent);
        if (m1987w() > 0) {
            accessibilityEvent.setFromIndex(AbstractC0589d0.m1953N(m1985v(0)));
            accessibilityEvent.setToIndex(AbstractC0589d0.m1953N(m1985v(m1987w() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: e */
    public final boolean mo1733e() {
        return m3701N0();
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: f */
    public final boolean mo1735f() {
        return !m3701N0();
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: f0 */
    public final void mo1681f0(int i11, int i12) {
        m1965H();
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: g0 */
    public final void mo1683g0() {
        m1965H();
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: i0 */
    public final void mo1687i0(int i11, int i12) {
        m1965H();
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: k */
    public final int mo1741k(C0603k0 c0603k0) {
        m1987w();
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: l */
    public final int mo1689l(C0603k0 c0603k0) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: l0 */
    public final void mo1690l0(C0597h0 c0597h0, C0603k0 c0603k0) {
        if (c0603k0.m2008b() > 0) {
            if ((m3701N0() ? this.f2942n : this.f2943o) > 0.0f) {
                m3702O0();
                c0597h0.m1995d(0);
                throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
            }
        }
        m1983t0(c0597h0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: m */
    public final int mo1691m(C0603k0 c0603k0) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: m0 */
    public final void mo1692m0(C0603k0 c0603k0) {
        if (m1987w() == 0) {
            return;
        }
        AbstractC0589d0.m1953N(m1985v(0));
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: n */
    public final int mo1745n(C0603k0 c0603k0) {
        m1987w();
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: o */
    public final int mo1693o(C0603k0 c0603k0) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: p */
    public final int mo1695p(C0603k0 c0603k0) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: s */
    public final C0591e0 mo1697s() {
        return new C0591e0(-2, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: w0 */
    public final boolean mo1988w0(RecyclerView recyclerView, View view, Rect rect, boolean z9, boolean z11) {
        return false;
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: y0 */
    public final int mo1706y0(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        if (!m3701N0() || m1987w() == 0 || i11 == 0) {
            return 0;
        }
        c0597h0.m1995d(0);
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: z0 */
    public final void mo1753z0(int i11) {
    }

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        new C7240b();
        this.f7088r = new ViewOnLayoutChangeListenerC4756e(2, this);
        this.f7086p = new C0962f();
        m1989x0();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3985a.f20720e);
            typedArrayObtainStyledAttributes.getInt(0, 0);
            m1989x0();
            m3703P0(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
