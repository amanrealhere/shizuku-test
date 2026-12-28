package p367p5;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.C0591e0;
import androidx.recyclerview.widget.C0603k0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: p5.s */
/* JADX INFO: loaded from: classes.dex */
public class C8159s {

    /* JADX INFO: renamed from: b */
    public RecyclerView f34496b;

    /* JADX INFO: renamed from: c */
    public AbstractC0589d0 f34497c;

    /* JADX INFO: renamed from: d */
    public boolean f34498d;

    /* JADX INFO: renamed from: e */
    public boolean f34499e;

    /* JADX INFO: renamed from: f */
    public View f34500f;

    /* JADX INFO: renamed from: g */
    public final C8140i0 f34501g;

    /* JADX INFO: renamed from: h */
    public boolean f34502h;

    /* JADX INFO: renamed from: j */
    public final LinearInterpolator f34504j;

    /* JADX INFO: renamed from: k */
    public final DecelerateInterpolator f34505k;

    /* JADX INFO: renamed from: l */
    public PointF f34506l;

    /* JADX INFO: renamed from: m */
    public final DisplayMetrics f34507m;

    /* JADX INFO: renamed from: n */
    public boolean f34508n;

    /* JADX INFO: renamed from: o */
    public float f34509o;

    /* JADX INFO: renamed from: p */
    public int f34510p;

    /* JADX INFO: renamed from: q */
    public int f34511q;

    /* JADX INFO: renamed from: a */
    public int f34495a = -1;

    /* JADX INFO: renamed from: i */
    public Rect f34503i = null;

    public C8159s(Context context) {
        C8140i0 c8140i0 = new C8140i0();
        c8140i0.f34415d = -1;
        c8140i0.f34417f = false;
        c8140i0.f34418g = 0;
        c8140i0.f34412a = 0;
        c8140i0.f34413b = 0;
        c8140i0.f34414c = Integer.MIN_VALUE;
        c8140i0.f34416e = null;
        this.f34501g = c8140i0;
        this.f34504j = new LinearInterpolator();
        this.f34505k = new DecelerateInterpolator();
        this.f34508n = false;
        this.f34510p = 0;
        this.f34511q = 0;
        this.f34507m = context.getResources().getDisplayMetrics();
    }

    /* JADX INFO: renamed from: a */
    public static int m17277a(int i11, int i12, int i13, int i14, int i15) {
        if (i15 == -1) {
            return i13 - i11;
        }
        if (i15 != 0) {
            if (i15 == 1) {
                return i14 - i12;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i16 = i13 - i11;
        if (i16 > 0) {
            return i16;
        }
        int i17 = i14 - i12;
        if (i17 < 0) {
            return i17;
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public int mo15574b(View view, int i11) {
        int i12;
        int i13;
        AbstractC0589d0 abstractC0589d0 = this.f34497c;
        if (abstractC0589d0 == null || !abstractC0589d0.mo1733e()) {
            return 0;
        }
        C0591e0 c0591e0 = (C0591e0) view.getLayoutParams();
        int iM1948C = AbstractC0589d0.m1948C(view) - ((ViewGroup.MarginLayoutParams) c0591e0).leftMargin;
        int iM1951F = AbstractC0589d0.m1951F(view) + ((ViewGroup.MarginLayoutParams) c0591e0).rightMargin;
        Rect rect = this.f34503i;
        if (rect != null) {
            i12 = rect.left;
            i13 = rect.right;
        } else {
            int iM1969K = abstractC0589d0.m1969K();
            int iM1971L = abstractC0589d0.f2942n - abstractC0589d0.m1971L();
            i12 = iM1969K;
            i13 = iM1971L;
        }
        return m17277a(iM1948C, iM1951F, i12, i13, i11);
    }

    /* JADX INFO: renamed from: c */
    public int mo15575c(View view, int i11) {
        int i12;
        int i13;
        AbstractC0589d0 abstractC0589d0 = this.f34497c;
        if (abstractC0589d0 == null || !abstractC0589d0.mo1735f()) {
            return 0;
        }
        C0591e0 c0591e0 = (C0591e0) view.getLayoutParams();
        int iM1952G = AbstractC0589d0.m1952G(view) - ((ViewGroup.MarginLayoutParams) c0591e0).topMargin;
        int iM1947A = AbstractC0589d0.m1947A(view) + ((ViewGroup.MarginLayoutParams) c0591e0).bottomMargin;
        Rect rect = this.f34503i;
        if (rect != null) {
            i12 = rect.top;
            i13 = rect.bottom;
        } else {
            int iM1972M = abstractC0589d0.m1972M();
            int iM1968J = abstractC0589d0.f2943o - abstractC0589d0.m1968J();
            i12 = iM1972M;
            i13 = iM1968J;
        }
        return m17277a(iM1952G, iM1947A, i12, i13, i11);
    }

    /* JADX INFO: renamed from: d */
    public float mo17278d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: renamed from: e */
    public int mo17279e(int i11) {
        float fAbs = Math.abs(i11);
        if (!this.f34508n) {
            this.f34509o = mo17278d(this.f34507m);
            this.f34508n = true;
        }
        return (int) Math.ceil(fAbs * this.f34509o);
    }

    /* JADX INFO: renamed from: f */
    public PointF mo15576f(int i11) {
        Object obj = this.f34497c;
        if (obj instanceof InterfaceC8142j0) {
            return ((InterfaceC8142j0) obj).mo1726a(i11);
        }
        Log.w("SeslRecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + InterfaceC8142j0.class.getCanonicalName());
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX INFO: renamed from: g */
    public final void m17280g(int i11, int i12) {
        PointF pointFMo15576f;
        RecyclerView recyclerView = this.f34496b;
        if (this.f34495a == -1 || recyclerView == null) {
            m17282i();
        }
        if (this.f34498d && this.f34500f == null && this.f34497c != null && (pointFMo15576f = mo15576f(this.f34495a)) != null) {
            float f11 = pointFMo15576f.x;
            if (f11 != 0.0f || pointFMo15576f.y != 0.0f) {
                recyclerView.m1773C0((int) Math.signum(f11), (int) Math.signum(pointFMo15576f.y), null);
            }
        }
        this.f34498d = false;
        View view = this.f34500f;
        C8140i0 c8140i0 = this.f34501g;
        if (view != null) {
            this.f34496b.getClass();
            if (RecyclerView.m1757X(view) == this.f34495a) {
                View view2 = this.f34500f;
                C0603k0 c0603k0 = recyclerView.f2760a3;
                mo17281h(view2, c8140i0);
                c8140i0.m17266a(recyclerView);
                m17282i();
            } else {
                Log.e("SeslRecyclerView", "Passed over target position while smooth scrolling.");
                this.f34500f = null;
            }
        }
        if (this.f34499e) {
            C0603k0 c0603k1 = recyclerView.f2760a3;
            if (this.f34496b.f2794j2.m1987w() == 0) {
                m17282i();
            } else {
                int i13 = this.f34510p;
                int i14 = i13 - i11;
                if (i13 * i14 <= 0) {
                    i14 = 0;
                }
                this.f34510p = i14;
                int i15 = this.f34511q;
                int i16 = i15 - i12;
                if (i15 * i16 <= 0) {
                    i16 = 0;
                }
                this.f34511q = i16;
                if (i14 == 0 && i16 == 0) {
                    PointF pointFMo15576f2 = mo15576f(this.f34495a);
                    if (pointFMo15576f2 != null) {
                        float f12 = pointFMo15576f2.x;
                        if (f12 == 0.0f && pointFMo15576f2.y == 0.0f) {
                            c8140i0.f34415d = this.f34495a;
                            m17282i();
                        } else {
                            float f13 = pointFMo15576f2.y;
                            float fSqrt = (float) Math.sqrt((f13 * f13) + (f12 * f12));
                            float f14 = pointFMo15576f2.x / fSqrt;
                            pointFMo15576f2.x = f14;
                            float f15 = pointFMo15576f2.y / fSqrt;
                            pointFMo15576f2.y = f15;
                            this.f34506l = pointFMo15576f2;
                            this.f34510p = (int) (f14 * 10000.0f);
                            this.f34511q = (int) (f15 * 10000.0f);
                            int iMo17279e = mo17279e(10000);
                            int i17 = (int) (this.f34510p * 1.2f);
                            int i18 = (int) (this.f34511q * 1.2f);
                            c8140i0.f34412a = i17;
                            c8140i0.f34413b = i18;
                            c8140i0.f34414c = (int) (iMo17279e * 1.2f);
                            c8140i0.f34416e = this.f34504j;
                            c8140i0.f34417f = true;
                        }
                    } else {
                        c8140i0.f34415d = this.f34495a;
                        m17282i();
                    }
                }
            }
            boolean z9 = c8140i0.f34415d >= 0;
            c8140i0.m17266a(recyclerView);
            if (z9 && this.f34499e) {
                this.f34498d = true;
                recyclerView.f2750X2.m2010b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX INFO: renamed from: h */
    public void mo17281h(View view, C8140i0 c8140i0) {
        int i11;
        PointF pointF = this.f34506l;
        int i12 = 0;
        if (pointF != null) {
            float f11 = pointF.x;
            if (f11 == 0.0f) {
                i11 = 0;
            } else {
                i11 = f11 > 0.0f ? 1 : -1;
            }
        } else {
            i11 = 0;
        }
        int iMo15574b = mo15574b(view, i11);
        PointF pointF2 = this.f34506l;
        if (pointF2 != null) {
            float f12 = pointF2.y;
            if (f12 != 0.0f) {
                i12 = f12 > 0.0f ? 1 : -1;
            }
        }
        int iMo15575c = mo15575c(view, i12);
        int iCeil = (int) Math.ceil(((double) mo17279e((int) Math.sqrt((iMo15575c * iMo15575c) + (iMo15574b * iMo15574b)))) / 0.3356d);
        if (iCeil > 0) {
            c8140i0.f34412a = -iMo15574b;
            c8140i0.f34413b = -iMo15575c;
            c8140i0.f34414c = iCeil;
            c8140i0.f34416e = this.f34505k;
            c8140i0.f34417f = true;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m17282i() {
        if (this.f34499e) {
            this.f34499e = false;
            this.f34511q = 0;
            this.f34510p = 0;
            this.f34506l = null;
            this.f34496b.f2760a3.f2987a = -1;
            this.f34500f = null;
            this.f34495a = -1;
            this.f34498d = false;
            AbstractC0589d0 abstractC0589d0 = this.f34497c;
            if (abstractC0589d0.f2933e == this) {
                abstractC0589d0.f2933e = null;
            }
            this.f34497c = null;
            this.f34496b = null;
        }
    }
}
