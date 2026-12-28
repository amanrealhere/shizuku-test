package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sdk.scs.base.StatusCodes;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p184h4.InterpolatorC5311c;
import p367p5.AbstractC8170y;
import p367p5.C8159s;
import p545x9.AbstractC11804m6;
import p578y9.AbstractC12522mb;

/* JADX INFO: renamed from: androidx.recyclerview.widget.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0605l0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public int f3005a;

    /* JADX INFO: renamed from: b */
    public int f3006b;

    /* JADX INFO: renamed from: c */
    public OverScroller f3007c;

    /* JADX INFO: renamed from: d */
    public Interpolator f3008d;

    /* JADX INFO: renamed from: e */
    public boolean f3009e;

    /* JADX INFO: renamed from: f */
    public boolean f3010f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ RecyclerView f3011s;

    public RunnableC0605l0(RecyclerView recyclerView) {
        this.f3011s = recyclerView;
        InterpolatorC5311c interpolatorC5311c = RecyclerView.f2671F5;
        this.f3008d = interpolatorC5311c;
        this.f3009e = false;
        this.f3010f = false;
        this.f3007c = new OverScroller(recyclerView.getContext(), interpolatorC5311c);
    }

    /* JADX INFO: renamed from: a */
    public final void m2009a(int i11, int i12) {
        RecyclerView recyclerView = this.f3011s;
        recyclerView.setScrollState(2);
        this.f3006b = 0;
        this.f3005a = 0;
        Interpolator interpolator = this.f3008d;
        InterpolatorC5311c interpolatorC5311c = RecyclerView.f2671F5;
        if (interpolator != interpolatorC5311c) {
            this.f3008d = interpolatorC5311c;
            this.f3007c = new OverScroller(recyclerView.getContext(), interpolatorC5311c);
        }
        OverScroller overScroller = this.f3007c;
        boolean z9 = recyclerView.f2823q3;
        float f11 = recyclerView.f2827r3;
        Class cls = Boolean.TYPE;
        Class cls2 = Float.TYPE;
        Class cls3 = Integer.TYPE;
        Method methodM21105d = AbstractC11804m6.m21105d(OverScroller.class, "hidden_fling", cls3, cls3, cls, cls2);
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(overScroller, methodM21105d, Integer.valueOf(i11), Integer.valueOf(i12), Boolean.valueOf(z9), Float.valueOf(f11));
        } else {
            overScroller.fling(0, 0, i11, i12, Integer.MIN_VALUE, EnumC1814f0.EDITION_MAX_VALUE, Integer.MIN_VALUE, EnumC1814f0.EDITION_MAX_VALUE);
        }
        m2010b();
    }

    /* JADX INFO: renamed from: b */
    public final void m2010b() {
        if (this.f3009e) {
            this.f3010f = true;
            return;
        }
        RecyclerView recyclerView = this.f3011s;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        recyclerView.postOnAnimation(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m2011c(int i11, int i12, int i13, Interpolator interpolator) {
        int iMin;
        int iRound;
        RecyclerView recyclerView = this.f3011s;
        if (i13 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i11);
            int iAbs2 = Math.abs(i12);
            boolean z9 = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt(0);
            int iSqrt2 = (int) Math.sqrt((i12 * i12) + (i11 * i11));
            int width = z9 ? recyclerView.getWidth() : recyclerView.getHeight();
            int i14 = width / 2;
            float f11 = width;
            float f12 = i14;
            float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f11) - 0.5f) * 0.47123894f)) * f12) + f12;
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z9) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f11) + 1.0f) * 300.0f);
            }
            iMin = Math.min(iRound, StatusCodes.ERROR);
        } else {
            iMin = i13;
        }
        Interpolator interpolator2 = interpolator == null ? RecyclerView.f2671F5 : interpolator;
        recyclerView.m1794N0(i11 != 0 ? 2 : 1, 1);
        if (this.f3008d != interpolator2) {
            this.f3008d = interpolator2;
            this.f3007c = new OverScroller(recyclerView.getContext(), interpolator2);
        }
        this.f3006b = 0;
        this.f3005a = 0;
        recyclerView.setScrollState(2);
        this.f3007c.startScroll(0, 0, i11, i12, iMin);
        m2010b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        RecyclerView recyclerView = this.f3011s;
        int[] iArr = recyclerView.f2799k3;
        int[] iArr2 = recyclerView.f2699H3;
        if (recyclerView.f2794j2 == null) {
            recyclerView.removeCallbacks(this);
            this.f3007c.abortAnimation();
            AbstractC12522mb.m22038i(recyclerView, 0.0f);
            return;
        }
        this.f3010f = false;
        this.f3009e = true;
        recyclerView.m1835s();
        OverScroller overScroller = this.f3007c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i16 = currX - this.f3005a;
            int i17 = currY - this.f3006b;
            this.f3005a = currX;
            this.f3006b = currY;
            int iM1767r = RecyclerView.m1767r(i16, recyclerView.f2688E2, recyclerView.f2694G2, recyclerView.getWidth());
            int iM1767r2 = RecyclerView.m1767r(i17, recyclerView.f2691F2, recyclerView.f2698H2, recyclerView.getHeight());
            int[] iArr3 = recyclerView.f2699H3;
            iArr3[0] = 0;
            iArr3[1] = 0;
            if (recyclerView.m1847y(iM1767r, iM1767r2, iArr3, null, 1)) {
                iM1767r -= iArr2[0];
                int i18 = iArr2[1];
                iM1767r2 -= i18;
                recyclerView.m1821k(i18);
            } else {
                recyclerView.m1821k(iM1767r2);
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.m1832q(iM1767r, iM1767r2);
            }
            if (recyclerView.f2790i2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                recyclerView.m1773C0(iM1767r, iM1767r2, iArr2);
                int i19 = iArr2[0];
                int i21 = iArr2[1];
                int i22 = iM1767r - i19;
                int i23 = iM1767r2 - i21;
                C8159s c8159s = recyclerView.f2794j2.f2933e;
                if (c8159s != null && !c8159s.f34498d && c8159s.f34499e) {
                    int iM2008b = recyclerView.f2760a3.m2008b();
                    if (iM2008b == 0) {
                        c8159s.m17282i();
                    } else if (c8159s.f34495a >= iM2008b) {
                        c8159s.f34495a = iM2008b - 1;
                        c8159s.m17280g(i19, i21);
                    } else {
                        c8159s.m17280g(i19, i21);
                    }
                }
                i11 = i22;
                i13 = i19;
                i12 = i23;
                i14 = i21;
            } else {
                i11 = iM1767r;
                i12 = iM1767r2;
                i13 = 0;
                i14 = 0;
            }
            if (!recyclerView.f2802l2.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr4 = recyclerView.f2699H3;
            iArr4[0] = 0;
            iArr4[1] = 0;
            if (recyclerView.m1777E0(i13, i14, i11, i12, null, 1, iArr4)) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            if (iArr[0] < 0 || iArr[1] < 0) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            int i24 = i11 - iArr2[0];
            int i25 = i12 - iArr2[1];
            if (i13 != 0 || i14 != 0) {
                recyclerView.m1768A(i13, i14);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z9 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i24 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i25 != 0));
            C8159s c8159s2 = recyclerView.f2794j2.f2933e;
            if ((c8159s2 == null || !c8159s2.f34498d) && z9) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i24 < 0) {
                        i15 = -currVelocity;
                    } else {
                        i15 = i24 > 0 ? currVelocity : 0;
                    }
                    if (i25 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i25 <= 0) {
                        currVelocity = 0;
                    }
                    if (i15 < 0) {
                        recyclerView.m1774D();
                        if (recyclerView.f2688E2.isFinished()) {
                            recyclerView.f2688E2.onAbsorb(-i15);
                        }
                    } else if (i15 > 0) {
                        recyclerView.m1776E();
                        if (recyclerView.f2694G2.isFinished()) {
                            recyclerView.f2694G2.onAbsorb(i15);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.m1778F();
                        if (recyclerView.f2691F2.isFinished()) {
                            recyclerView.f2691F2.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.m1772C();
                        if (recyclerView.f2698H2.isFinished()) {
                            recyclerView.f2698H2.onAbsorb(currVelocity);
                        }
                    }
                    if (i15 != 0 || currVelocity != 0) {
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                if (RecyclerView.f2668C5) {
                    C0613q c0613q = recyclerView.f2756Z2;
                    int[] iArr5 = c0613q.f3052c;
                    if (iArr5 != null) {
                        Arrays.fill(iArr5, -1);
                    }
                    c0613q.f3053d = 0;
                }
            } else {
                m2010b();
                RunnableC0614r runnableC0614r = recyclerView.f2753Y2;
                if (runnableC0614r != null) {
                    runnableC0614r.m2029a(recyclerView, i13, i14);
                }
            }
            AbstractC8170y.m17297a(recyclerView, Math.abs(overScroller.getCurrVelocity()));
        }
        C8159s c8159s3 = recyclerView.f2794j2.f2933e;
        if (c8159s3 != null && c8159s3.f34498d) {
            c8159s3.m17280g(0, 0);
        }
        this.f3009e = false;
        if (!this.f3010f) {
            recyclerView.setScrollState(0);
            recyclerView.stopNestedScroll(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            recyclerView.postOnAnimation(this);
        }
    }
}
