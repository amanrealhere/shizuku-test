package p184h4;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.samsung.android.sesl.token.SeslTokenTypography;
import java.util.Arrays;
import java.util.WeakHashMap;
import p012ab.RunnableC0209u;
import p083d4.AbstractC3898n0;
import p522w9.AbstractC11065g1;

/* JADX INFO: renamed from: h4.e */
/* JADX INFO: loaded from: classes.dex */
public final class C5313e {

    /* JADX INFO: renamed from: w */
    public static final InterpolatorC5311c f24636w = new InterpolatorC5311c(0);

    /* JADX INFO: renamed from: a */
    public int f24637a;

    /* JADX INFO: renamed from: b */
    public final int f24638b;

    /* JADX INFO: renamed from: d */
    public float[] f24640d;

    /* JADX INFO: renamed from: e */
    public float[] f24641e;

    /* JADX INFO: renamed from: f */
    public float[] f24642f;

    /* JADX INFO: renamed from: g */
    public float[] f24643g;

    /* JADX INFO: renamed from: h */
    public int[] f24644h;

    /* JADX INFO: renamed from: i */
    public int[] f24645i;

    /* JADX INFO: renamed from: j */
    public int[] f24646j;

    /* JADX INFO: renamed from: k */
    public int f24647k;

    /* JADX INFO: renamed from: l */
    public VelocityTracker f24648l;

    /* JADX INFO: renamed from: m */
    public final float f24649m;

    /* JADX INFO: renamed from: n */
    public final float f24650n;

    /* JADX INFO: renamed from: o */
    public final int f24651o;

    /* JADX INFO: renamed from: p */
    public final OverScroller f24652p;

    /* JADX INFO: renamed from: q */
    public final AbstractC11065g1 f24653q;

    /* JADX INFO: renamed from: r */
    public View f24654r;

    /* JADX INFO: renamed from: s */
    public boolean f24655s;

    /* JADX INFO: renamed from: t */
    public final CoordinatorLayout f24656t;

    /* JADX INFO: renamed from: u */
    public InterpolatorC5311c f24657u;

    /* JADX INFO: renamed from: c */
    public int f24639c = -1;

    /* JADX INFO: renamed from: v */
    public final RunnableC0209u f24658v = new RunnableC0209u(13, this);

    public C5313e(Context context, CoordinatorLayout coordinatorLayout, AbstractC11065g1 abstractC11065g1) {
        if (abstractC11065g1 == null) {
            throw new NullPointerException("Callback may not be null");
        }
        this.f24656t = coordinatorLayout;
        this.f24653q = abstractC11065g1;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f24651o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f24638b = viewConfiguration.getScaledTouchSlop();
        this.f24649m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f24650n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f24657u = f24636w;
        this.f24652p = new OverScroller(context, new InterpolatorC5312d(this));
    }

    /* JADX INFO: renamed from: a */
    public final void m12772a() {
        this.f24639c = -1;
        float[] fArr = this.f24640d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f24641e, 0.0f);
            Arrays.fill(this.f24642f, 0.0f);
            Arrays.fill(this.f24643g, 0.0f);
            Arrays.fill(this.f24644h, 0);
            Arrays.fill(this.f24645i, 0);
            Arrays.fill(this.f24646j, 0);
            this.f24647k = 0;
        }
        VelocityTracker velocityTracker = this.f24648l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f24648l = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12773b(View view, int i11) {
        ViewParent parent = view.getParent();
        CoordinatorLayout coordinatorLayout = this.f24656t;
        if (parent != coordinatorLayout) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + coordinatorLayout + ")");
        }
        this.f24654r = view;
        this.f24639c = i11;
        this.f24653q.mo13194e(view, i11);
        m12784m(1);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0044 A[RETURN] */
    /* JADX INFO: renamed from: c */
    public final boolean m12774c(View view, float f11, float f12) {
        if (view != null) {
            AbstractC11065g1 abstractC11065g1 = this.f24653q;
            boolean z9 = abstractC11065g1.mo13193c(view) > 0;
            boolean z11 = abstractC11065g1.mo13202d() > 0;
            if (z9 && z11) {
                float f13 = (f12 * f12) + (f11 * f11);
                int i11 = this.f24638b;
                if (f13 > i11 * i11) {
                    return true;
                }
            } else if (!z9 ? !(!z11 || Math.abs(f12) <= this.f24638b) : Math.abs(f11) > this.f24638b) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m12775d(int i11) {
        float[] fArr = this.f24640d;
        if (fArr != null) {
            int i12 = this.f24647k;
            int i13 = 1 << i11;
            if ((i12 & i13) != 0) {
                fArr[i11] = 0.0f;
                this.f24641e[i11] = 0.0f;
                this.f24642f[i11] = 0.0f;
                this.f24643g[i11] = 0.0f;
                this.f24644h[i11] = 0;
                this.f24645i[i11] = 0;
                this.f24646j[i11] = 0;
                this.f24647k = (~i13) & i12;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m12776e(int i11, int i12, int i13) {
        if (i11 == 0) {
            return 0;
        }
        int width = this.f24656t.getWidth();
        float f11 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i11) / width) - 0.5f) * 0.47123894f)) * f11) + f11;
        int iAbs = Math.abs(i12);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i11) / i13) + 1.0f) * 256.0f), SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m12777f() {
        if (this.f24637a == 2) {
            OverScroller overScroller = this.f24652p;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f24654r.getLeft();
            int top = currY - this.f24654r.getTop();
            if (left != 0) {
                View view = this.f24654r;
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f24654r;
                WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f24653q.mo13196g(this.f24654r, currX, currY);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.f24656t.post(this.f24658v);
            }
        }
        return this.f24637a == 2;
    }

    /* JADX INFO: renamed from: g */
    public final View m12778g(int i11, int i12) {
        CoordinatorLayout coordinatorLayout = this.f24656t;
        for (int childCount = coordinatorLayout.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f24653q.getClass();
            View childAt = coordinatorLayout.getChildAt(childCount);
            if (i11 >= childAt.getLeft() && i11 < childAt.getRight() && i12 >= childAt.getTop() && i12 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m12779h(int i11, int i12, int i13, int i14) {
        float f11;
        float f12;
        float f13;
        float f14;
        int left = this.f24654r.getLeft();
        int top = this.f24654r.getTop();
        int i15 = i11 - left;
        int i16 = i12 - top;
        OverScroller overScroller = this.f24652p;
        if (i15 == 0 && i16 == 0) {
            overScroller.abortAnimation();
            m12784m(0);
            return false;
        }
        View view = this.f24654r;
        int i17 = (int) this.f24650n;
        int i18 = (int) this.f24649m;
        int iAbs = Math.abs(i13);
        if (iAbs < i17) {
            i13 = 0;
        } else if (iAbs > i18) {
            i13 = i13 > 0 ? i18 : -i18;
        }
        int iAbs2 = Math.abs(i14);
        if (iAbs2 < i17) {
            i14 = 0;
        } else if (iAbs2 > i18) {
            i14 = i14 > 0 ? i18 : -i18;
        }
        int iAbs3 = Math.abs(i15);
        int iAbs4 = Math.abs(i16);
        int iAbs5 = Math.abs(i13);
        int iAbs6 = Math.abs(i14);
        int i19 = iAbs5 + iAbs6;
        int i21 = iAbs3 + iAbs4;
        if (i13 != 0) {
            f11 = iAbs5;
            f12 = i19;
        } else {
            f11 = iAbs3;
            f12 = i21;
        }
        float f15 = f11 / f12;
        if (i14 != 0) {
            f13 = iAbs6;
            f14 = i19;
        } else {
            f13 = iAbs4;
            f14 = i21;
        }
        float f16 = f13 / f14;
        AbstractC11065g1 abstractC11065g1 = this.f24653q;
        int iM12776e = (int) ((m12776e(i16, i14, abstractC11065g1.mo13202d()) * f16) + (m12776e(i15, i13, abstractC11065g1.mo13193c(view)) * f15));
        this.f24657u = f24636w;
        overScroller.startScroll(left, top, i15, i16, iM12776e);
        m12784m(2);
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m12780i(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int i11;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m12772a();
        }
        if (this.f24648l == null) {
            this.f24648l = VelocityTracker.obtain();
        }
        this.f24648l.addMovement(motionEvent);
        int i12 = 0;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX();
            float y6 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM12778g = m12778g((int) x2, (int) y6);
            m12782k(pointerId, x2, y6);
            m12787p(viewM12778g, pointerId);
            int i13 = this.f24644h[pointerId];
            return;
        }
        if (actionMasked == 1) {
            if (this.f24637a == 1) {
                m12781j();
            }
            m12772a();
            return;
        }
        AbstractC11065g1 abstractC11065g1 = this.f24653q;
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f24637a == 1) {
                    this.f24655s = true;
                    abstractC11065g1.mo13197h(this.f24654r, 0.0f, 0.0f);
                    this.f24655s = false;
                    if (this.f24637a == 1) {
                        m12784m(0);
                    }
                }
                m12772a();
                return;
            }
            if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x5 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                m12782k(pointerId2, x5, y11);
                if (this.f24637a == 0) {
                    m12787p(m12778g((int) x5, (int) y11), pointerId2);
                    int i14 = this.f24644h[pointerId2];
                    return;
                }
                int i15 = (int) x5;
                int i16 = (int) y11;
                View view = this.f24654r;
                if (view != null && i15 >= view.getLeft() && i15 < view.getRight() && i16 >= view.getTop() && i16 < view.getBottom()) {
                    i12 = 1;
                }
                if (i12 != 0) {
                    m12787p(this.f24654r, pointerId2);
                    return;
                }
                return;
            }
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f24637a == 1 && pointerId3 == this.f24639c) {
                int pointerCount = motionEvent.getPointerCount();
                while (true) {
                    if (i12 >= pointerCount) {
                        i11 = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i12);
                    if (pointerId4 != this.f24639c) {
                        View viewM12778g2 = m12778g((int) motionEvent.getX(i12), (int) motionEvent.getY(i12));
                        View view2 = this.f24654r;
                        if (viewM12778g2 == view2 && m12787p(view2, pointerId4)) {
                            i11 = this.f24639c;
                            break;
                        }
                    }
                    i12++;
                }
                if (i11 == -1) {
                    m12781j();
                }
            }
            m12775d(pointerId3);
            return;
        }
        if (this.f24637a == 1) {
            int i17 = this.f24639c;
            if (((this.f24647k & (1 << i17)) != 0 ? 1 : 0) == 0 || (iFindPointerIndex = motionEvent.findPointerIndex(i17)) == -1) {
                return;
            }
            float x11 = motionEvent.getX(iFindPointerIndex);
            float y12 = motionEvent.getY(iFindPointerIndex);
            float[] fArr = this.f24642f;
            int i18 = this.f24639c;
            int i19 = (int) (x11 - fArr[i18]);
            int i21 = (int) (y12 - this.f24643g[i18]);
            int left = this.f24654r.getLeft() + i19;
            int top = this.f24654r.getTop() + i21;
            int left2 = this.f24654r.getLeft();
            int top2 = this.f24654r.getTop();
            if (i19 != 0) {
                left = abstractC11065g1.mo13191a(this.f24654r, left);
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                this.f24654r.offsetLeftAndRight(left - left2);
            }
            if (i21 != 0) {
                top = abstractC11065g1.mo13192b(this.f24654r, top);
                WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                this.f24654r.offsetTopAndBottom(top - top2);
            }
            if (i19 != 0 || i21 != 0) {
                abstractC11065g1.mo13196g(this.f24654r, left, top);
            }
        } else {
            int pointerCount2 = motionEvent.getPointerCount();
            for (int i22 = 0; i22 < pointerCount2; i22++) {
                int pointerId5 = motionEvent.getPointerId(i22);
                if ((this.f24647k & (1 << pointerId5)) != 0) {
                    float x12 = motionEvent.getX(i22);
                    float y13 = motionEvent.getY(i22);
                    float f11 = x12 - this.f24640d[pointerId5];
                    float f12 = y13 - this.f24641e[pointerId5];
                    Math.abs(f11);
                    Math.abs(f12);
                    int i23 = this.f24644h[pointerId5];
                    Math.abs(f12);
                    Math.abs(f11);
                    int i24 = this.f24644h[pointerId5];
                    Math.abs(f11);
                    Math.abs(f12);
                    int i25 = this.f24644h[pointerId5];
                    Math.abs(f12);
                    Math.abs(f11);
                    int i26 = this.f24644h[pointerId5];
                    if (this.f24637a == 1) {
                        break;
                    }
                    View viewM12778g3 = m12778g((int) x12, (int) y13);
                    if (m12774c(viewM12778g3, f11, f12) && m12787p(viewM12778g3, pointerId5)) {
                        break;
                    }
                }
            }
        }
        m12783l(motionEvent);
    }

    /* JADX INFO: renamed from: j */
    public final void m12781j() {
        VelocityTracker velocityTracker = this.f24648l;
        float f11 = this.f24649m;
        velocityTracker.computeCurrentVelocity(1000, f11);
        float xVelocity = this.f24648l.getXVelocity(this.f24639c);
        float fAbs = Math.abs(xVelocity);
        float f12 = this.f24650n;
        if (fAbs < f12) {
            xVelocity = 0.0f;
        } else if (fAbs > f11) {
            xVelocity = xVelocity > 0.0f ? f11 : -f11;
        }
        float yVelocity = this.f24648l.getYVelocity(this.f24639c);
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 < f12) {
            f11 = 0.0f;
        } else if (fAbs2 <= f11) {
            f11 = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f11 = -f11;
        }
        this.f24655s = true;
        this.f24653q.mo13197h(this.f24654r, xVelocity, f11);
        this.f24655s = false;
        if (this.f24637a == 1) {
            m12784m(0);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m12782k(int i11, float f11, float f12) {
        float[] fArr = this.f24640d;
        if (fArr == null || fArr.length <= i11) {
            int i12 = i11 + 1;
            float[] fArr2 = new float[i12];
            float[] fArr3 = new float[i12];
            float[] fArr4 = new float[i12];
            float[] fArr5 = new float[i12];
            int[] iArr = new int[i12];
            int[] iArr2 = new int[i12];
            int[] iArr3 = new int[i12];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f24641e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f24642f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f24643g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f24644h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f24645i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f24646j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f24640d = fArr2;
            this.f24641e = fArr3;
            this.f24642f = fArr4;
            this.f24643g = fArr5;
            this.f24644h = iArr;
            this.f24645i = iArr2;
            this.f24646j = iArr3;
        }
        float[] fArr9 = this.f24640d;
        this.f24642f[i11] = f11;
        fArr9[i11] = f11;
        float[] fArr10 = this.f24641e;
        this.f24643g[i11] = f12;
        fArr10[i11] = f12;
        int[] iArr7 = this.f24644h;
        int i13 = (int) f11;
        int i14 = (int) f12;
        CoordinatorLayout coordinatorLayout = this.f24656t;
        int left = coordinatorLayout.getLeft();
        int i15 = this.f24651o;
        int i16 = i13 < left + i15 ? 1 : 0;
        if (i14 < coordinatorLayout.getTop() + i15) {
            i16 |= 4;
        }
        if (i13 > coordinatorLayout.getRight() - i15) {
            i16 |= 2;
        }
        if (i14 > coordinatorLayout.getBottom() - i15) {
            i16 |= 8;
        }
        iArr7[i11] = i16;
        this.f24647k = (1 << i11) | this.f24647k;
    }

    /* JADX INFO: renamed from: l */
    public final void m12783l(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i11 = 0; i11 < pointerCount; i11++) {
            int pointerId = motionEvent.getPointerId(i11);
            if ((this.f24647k & (1 << pointerId)) != 0) {
                float x2 = motionEvent.getX(i11);
                float y6 = motionEvent.getY(i11);
                this.f24642f[pointerId] = x2;
                this.f24643g[pointerId] = y6;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m12784m(int i11) {
        this.f24656t.removeCallbacks(this.f24658v);
        if (this.f24637a != i11) {
            this.f24637a = i11;
            this.f24653q.mo13195f(i11);
            if (this.f24637a == 0) {
                this.f24654r = null;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m12785n(int i11, int i12) {
        if (this.f24655s) {
            return m12779h(i11, i12, (int) this.f24648l.getXVelocity(this.f24639c), (int) this.f24648l.getYVelocity(this.f24639c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:55:0x010c  */
    /* JADX INFO: renamed from: o */
    public final boolean m12786o(MotionEvent motionEvent) {
        View viewM12778g;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m12772a();
        }
        if (this.f24648l == null) {
            this.f24648l = VelocityTracker.obtain();
        }
        this.f24648l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x2 = motionEvent.getX();
            float y6 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            m12782k(pointerId, x2, y6);
            View viewM12778g2 = m12778g((int) x2, (int) y6);
            if (viewM12778g2 == this.f24654r && this.f24637a == 2) {
                m12787p(viewM12778g2, pointerId);
            }
            int i11 = this.f24644h[pointerId];
        } else if (actionMasked == 1) {
            m12772a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                m12772a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x5 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                m12782k(pointerId2, x5, y11);
                int i12 = this.f24637a;
                if (i12 == 0) {
                    int i13 = this.f24644h[pointerId2];
                } else if (i12 == 2 && (viewM12778g = m12778g((int) x5, (int) y11)) == this.f24654r) {
                    m12787p(viewM12778g, pointerId2);
                }
            } else if (actionMasked == 6) {
                m12775d(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f24640d != null && this.f24641e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i14 = 0; i14 < pointerCount; i14++) {
                int pointerId3 = motionEvent.getPointerId(i14);
                if ((this.f24647k & (1 << pointerId3)) != 0) {
                    float x11 = motionEvent.getX(i14);
                    float y12 = motionEvent.getY(i14);
                    float f11 = x11 - this.f24640d[pointerId3];
                    float f12 = y12 - this.f24641e[pointerId3];
                    View viewM12778g3 = m12778g((int) x11, (int) y12);
                    boolean zM12774c = m12774c(viewM12778g3, f11, f12);
                    if (!zM12774c) {
                        Math.abs(f11);
                        Math.abs(f12);
                        int i15 = this.f24644h[pointerId3];
                        Math.abs(f12);
                        Math.abs(f11);
                        int i16 = this.f24644h[pointerId3];
                        Math.abs(f11);
                        Math.abs(f12);
                        int i17 = this.f24644h[pointerId3];
                        Math.abs(f12);
                        Math.abs(f11);
                        int i18 = this.f24644h[pointerId3];
                        if (this.f24637a != 1) {
                            break;
                        }
                    } else {
                        int left = viewM12778g3.getLeft();
                        AbstractC11065g1 abstractC11065g1 = this.f24653q;
                        int iMo13191a = abstractC11065g1.mo13191a(viewM12778g3, ((int) f11) + left);
                        int top = viewM12778g3.getTop();
                        int iMo13192b = abstractC11065g1.mo13192b(viewM12778g3, ((int) f12) + top);
                        int iMo13193c = abstractC11065g1.mo13193c(viewM12778g3);
                        int iMo13202d = abstractC11065g1.mo13202d();
                        if ((iMo13193c == 0 || (iMo13193c > 0 && iMo13191a == left)) && (iMo13202d == 0 || (iMo13202d > 0 && iMo13192b == top))) {
                            break;
                        }
                        Math.abs(f11);
                        Math.abs(f12);
                        int i19 = this.f24644h[pointerId3];
                        Math.abs(f12);
                        Math.abs(f11);
                        int i110 = this.f24644h[pointerId3];
                        Math.abs(f11);
                        Math.abs(f12);
                        int i111 = this.f24644h[pointerId3];
                        Math.abs(f12);
                        Math.abs(f11);
                        int i112 = this.f24644h[pointerId3];
                        if (this.f24637a != 1 || (zM12774c && m12787p(viewM12778g3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            m12783l(motionEvent);
        }
        return this.f24637a == 1;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m12787p(View view, int i11) {
        if (view == this.f24654r && this.f24639c == i11) {
            return true;
        }
        if (view == null || !this.f24653q.mo13198i(view, i11)) {
            return false;
        }
        this.f24639c = i11;
        m12773b(view, i11);
        return true;
    }
}
