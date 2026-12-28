package p416r6;

import android.animation.ValueAnimator;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: renamed from: r6.g */
/* JADX INFO: loaded from: classes.dex */
public final class C8901g extends AbstractC8907m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37087a;

    /* JADX INFO: renamed from: b */
    public final Object f37088b;

    public /* synthetic */ C8901g(ViewPager2 viewPager2, int i11) {
        this.f37087a = i11;
        this.f37088b = viewPager2;
    }

    @Override // p416r6.AbstractC8907m
    /* JADX INFO: renamed from: a */
    public void mo5072a(int i11) {
        int i12 = this.f37087a;
        Object obj = this.f37088b;
        switch (i12) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) obj;
                if (i11 == 0) {
                    viewPager2.m2131h();
                }
                if (viewPager2.f3413t2 != i11) {
                    viewPager2.f3413t2 = i11;
                }
                if (viewPager2.f3412s2 && ValueAnimator.areAnimatorsEnabled() && i11 == 1) {
                    viewPager2.getParent().requestDisallowInterceptTouchEvent(true);
                    if (viewPager2.f3408p2.isRunning()) {
                        viewPager2.f3408p2.cancel();
                    }
                    viewPager2.f3408p2.setFloatValues(1.0f, 0.95f);
                    if (viewPager2.f3409q2.isRunning()) {
                        viewPager2.f3408p2.setFloatValues(viewPager2.f3410r2, 0.95f);
                        viewPager2.f3409q2.cancel();
                    }
                    viewPager2.f3408p2.start();
                    return;
                }
                return;
            case 1:
            default:
                return;
            case 2:
                try {
                    Iterator it = ((ArrayList) obj).iterator();
                    while (it.hasNext()) {
                        ((AbstractC8907m) it.next()).mo5072a(i11);
                    }
                    return;
                } catch (ConcurrentModificationException e2) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e2);
                }
        }
    }

    @Override // p416r6.AbstractC8907m
    /* JADX INFO: renamed from: b */
    public void mo14210b(int i11, float f11, int i12) {
        switch (this.f37087a) {
            case 2:
                try {
                    Iterator it = ((ArrayList) this.f37088b).iterator();
                    while (it.hasNext()) {
                        ((AbstractC8907m) it.next()).mo14210b(i11, f11, i12);
                    }
                    return;
                } catch (ConcurrentModificationException e2) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e2);
                }
            default:
                return;
        }
    }

    @Override // p416r6.AbstractC8907m
    /* JADX INFO: renamed from: c */
    public final void mo5073c(int i11) {
        switch (this.f37087a) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.f37088b;
                if (viewPager2.f3397d != i11) {
                    viewPager2.f3397d = i11;
                    viewPager2.f3407o2.m18181a();
                    return;
                }
                return;
            case 1:
                ViewPager2 viewPager3 = (ViewPager2) this.f37088b;
                viewPager3.clearFocus();
                if (viewPager3.hasFocus()) {
                    viewPager3.f3391M.requestFocus(2);
                    return;
                }
                return;
            default:
                try {
                    Iterator it = ((ArrayList) this.f37088b).iterator();
                    while (it.hasNext()) {
                        ((AbstractC8907m) it.next()).mo5073c(i11);
                    }
                    return;
                } catch (ConcurrentModificationException e2) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e2);
                }
        }
    }

    public C8901g() {
        this.f37087a = 2;
        this.f37088b = new ArrayList(3);
    }
}
