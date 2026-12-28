package p416r6;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: renamed from: r6.q */
/* JADX INFO: loaded from: classes.dex */
public final class C8911q extends RecyclerView {

    /* JADX INFO: renamed from: H5 */
    public final boolean f37099H5;

    /* JADX INFO: renamed from: I5 */
    public long f37100I5;

    /* JADX INFO: renamed from: J5 */
    public boolean f37101J5;

    /* JADX INFO: renamed from: K5 */
    public final /* synthetic */ ViewPager2 f37102K5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8911q(ViewPager2 viewPager2, Context context) {
        super(context);
        this.f37102K5 = viewPager2;
        this.f37099H5 = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* JADX INFO: renamed from: G0 */
    public final boolean mo1781G0(int i11) {
        if (!this.f37099H5) {
            return this.f37101J5;
        }
        if (this.f2814o2 && isShown()) {
            ViewPager2 viewPager2 = this.f37102K5;
            if (viewPager2.f3405m2) {
                Object obj = viewPager2.f3401i2.f32546a;
                if (getScrollState() == 0 && viewPager2.getScrollState() == 0 && SystemClock.uptimeMillis() >= this.f37100I5) {
                    RecyclerView.Adapter adapter = getAdapter();
                    boolean z9 = viewPager2.getOrientation() == 0 && viewPager2.f3411s.m1966I() == 1;
                    int i12 = viewPager2.f3397d;
                    if (z9) {
                        i11 = -i11;
                    }
                    int i13 = i12 + i11;
                    if (adapter != null && i13 >= 0 && i13 < adapter.getItemCount()) {
                        this.f37101J5 = true;
                        viewPager2.m2129f(i13, true);
                    }
                }
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final CharSequence getAccessibilityClassName() {
        this.f37102K5.f3407o2.getClass();
        return super.getAccessibilityClassName();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        ViewPager2 viewPager2 = this.f37102K5;
        accessibilityEvent.setFromIndex(viewPager2.f3397d);
        accessibilityEvent.setToIndex(viewPager2.f3397d);
        accessibilityEvent.setSource(viewPager2.f3407o2.f37095d);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f37102K5.f3405m2 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked;
        ViewPager2 viewPager2 = this.f37102K5;
        if (viewPager2.f3412s2 && ValueAnimator.areAnimatorsEnabled() && (((actionMasked = motionEvent.getActionMasked()) == 1 || actionMasked == 3) && viewPager2.f3413t2 == 1)) {
            viewPager2.f3409q2.setFloatValues(0.95f, 1.0f);
            if (viewPager2.f3408p2.isRunning()) {
                viewPager2.f3409q2.setFloatValues(viewPager2.f3410r2, 1.0f);
                viewPager2.f3408p2.cancel();
            }
            if (viewPager2.f3409q2.isRunning()) {
                viewPager2.f3409q2.cancel();
            }
            viewPager2.f3409q2.start();
        }
        return viewPager2.f3405m2 && super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* JADX INFO: renamed from: q0 */
    public final void mo1833q0(int i11) {
        if (this.f37101J5 && i11 == 0) {
            this.f37101J5 = false;
            this.f37100I5 = SystemClock.uptimeMillis() + 300;
        }
    }
}
