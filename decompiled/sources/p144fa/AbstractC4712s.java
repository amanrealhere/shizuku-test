package p144fa;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.protobuf.EnumC1814f0;
import java.lang.ref.WeakReference;
import p005a4.RunnableC0104p;

/* JADX INFO: renamed from: fa.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4712s extends AbstractC4717x {

    /* JADX INFO: renamed from: H */
    public int f23010H;

    /* JADX INFO: renamed from: L */
    public VelocityTracker f23011L;

    /* JADX INFO: renamed from: M */
    public int f23012M;

    /* JADX INFO: renamed from: Q */
    public int f23013Q;

    /* JADX INFO: renamed from: X */
    public boolean f23014X;

    /* JADX INFO: renamed from: c */
    public RunnableC0104p f23015c;

    /* JADX INFO: renamed from: d */
    public OverScroller f23016d;

    /* JADX INFO: renamed from: e */
    public boolean f23017e;

    /* JADX INFO: renamed from: f */
    public int f23018f;

    /* JADX INFO: renamed from: s */
    public int f23019s;

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX WARN: Code duplicated, block: B:38:0x008a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b0  */
    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: g */
    public final boolean mo3678g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int y6;
        AppBarLayout.BaseBehavior baseBehavior;
        boolean z9;
        OverScroller overScroller;
        WeakReference weakReference;
        View view2;
        int iFindPointerIndex;
        if (this.f23010H < 0) {
            this.f23010H = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        this.f23012M = motionEvent.getAction();
        if (motionEvent.getActionMasked() == 2 && this.f23017e) {
            int i11 = this.f23018f;
            if (i11 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i11)) != -1) {
                int y11 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y11 - this.f23019s) > this.f23010H) {
                    this.f23019s = y11;
                    return true;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.f23018f = -1;
                    int x2 = (int) motionEvent.getX();
                    y6 = (int) motionEvent.getY();
                    baseBehavior = (AppBarLayout.BaseBehavior) this;
                    if (baseBehavior.f6909k2 != null) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    this.f23017e = z9;
                    if (z9) {
                        this.f23019s = y6;
                        this.f23018f = motionEvent.getPointerId(0);
                        if (this.f23011L == null) {
                            this.f23011L = VelocityTracker.obtain();
                        }
                        overScroller = this.f23016d;
                        if (overScroller != null) {
                            this.f23016d.abortAnimation();
                            return true;
                        }
                    }
                }
                velocityTracker = this.f23011L;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                this.f23018f = -1;
                int x5 = (int) motionEvent.getX();
                y6 = (int) motionEvent.getY();
                baseBehavior = (AppBarLayout.BaseBehavior) this;
                if (baseBehavior.f6909k2 != null && (((weakReference = baseBehavior.f6908j2) == null || !((view2 = (View) weakReference.get()) == null || !view2.isShown() || view2.canScrollVertically(-1))) && coordinatorLayout.m803i(view, x5, y6))) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                this.f23017e = z9;
                if (z9) {
                    this.f23019s = y6;
                    this.f23018f = motionEvent.getPointerId(0);
                    if (this.f23011L == null) {
                        this.f23011L = VelocityTracker.obtain();
                    }
                    overScroller = this.f23016d;
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.f23016d.abortAnimation();
                        return true;
                    }
                }
            }
            velocityTracker = this.f23011L;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public abstract int mo3655v();

    /* JADX INFO: renamed from: w */
    public final int m12183w(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13) {
        return mo3656x(coordinatorLayout, view, mo3655v() - i11, i12, i13);
    }

    /* JADX INFO: renamed from: x */
    public abstract int mo3656x(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13);

    /* JADX INFO: renamed from: y */
    public final void m12184y(CoordinatorLayout coordinatorLayout, View view, int i11) {
        mo3656x(coordinatorLayout, view, i11, Integer.MIN_VALUE, EnumC1814f0.EDITION_MAX_VALUE);
    }
}
