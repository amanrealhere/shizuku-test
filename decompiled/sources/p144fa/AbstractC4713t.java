package p144fa;

import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.search.SearchBar$ScrollingViewBehavior;
import p083d4.C3896m1;
import p183h3.AbstractC5299c;
import p183h3.C5302f;
import p545x9.AbstractC11660a6;

/* JADX INFO: renamed from: fa.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4713t extends AbstractC4717x {

    /* JADX INFO: renamed from: c */
    public final Rect f23020c;

    /* JADX INFO: renamed from: d */
    public final Rect f23021d;

    /* JADX INFO: renamed from: e */
    public int f23022e;

    /* JADX INFO: renamed from: f */
    public int f23023f;

    public AbstractC4713t() {
        this.f23020c = new Rect();
        this.f23021d = new Rect();
        this.f23022e = 0;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: i */
    public final boolean mo3646i(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13) {
        AppBarLayout appBarLayoutM3657w;
        C3896m1 lastWindowInsets;
        int i14 = view.getLayoutParams().height;
        if ((i14 != -1 && i14 != -2) || (appBarLayoutM3657w = AppBarLayout.ScrollingViewBehavior.m3657w(coordinatorLayout.m800d(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i13);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (appBarLayoutM3657w.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.m11309a() + lastWindowInsets.m11312d();
        }
        int totalScrollRange = appBarLayoutM3657w.getTotalScrollRange() + size;
        int measuredHeight = appBarLayoutM3657w.getMeasuredHeight();
        if (this instanceof SearchBar$ScrollingViewBehavior) {
            view.setTranslationY(-measuredHeight);
            size = totalScrollRange;
        } else if (appBarLayoutM3657w.f6873R2) {
            view.setTranslationY(0.0f);
        } else {
            view.setTranslationY(0.0f);
            size = totalScrollRange - measuredHeight;
        }
        coordinatorLayout.m806l(i11, i12, View.MeasureSpec.makeMeasureSpec(size >= 0 ? size : 0, i14 == -1 ? 1073741824 : Integer.MIN_VALUE), view);
        return true;
    }

    @Override // p144fa.AbstractC4717x
    /* JADX INFO: renamed from: u */
    public final void mo12185u(CoordinatorLayout coordinatorLayout, View view, int i11) {
        AppBarLayout appBarLayoutM3657w = AppBarLayout.ScrollingViewBehavior.m3657w(coordinatorLayout.m800d(view));
        if (appBarLayoutM3657w == null) {
            coordinatorLayout.m805k(view, i11);
            this.f23022e = 0;
            return;
        }
        C5302f c5302f = (C5302f) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c5302f).leftMargin;
        int bottom = appBarLayoutM3657w.getBottom() + ((ViewGroup.MarginLayoutParams) c5302f).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c5302f).rightMargin;
        int bottom2 = ((appBarLayoutM3657w.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c5302f).bottomMargin;
        Rect rect = this.f23020c;
        rect.set(paddingLeft, bottom, width, bottom2);
        C3896m1 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            rect.left = lastWindowInsets.m11310b() + rect.left;
            rect.right -= lastWindowInsets.m11311c();
        }
        int i12 = c5302f.f24554c;
        if (i12 == 0) {
            i12 = 8388659;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Rect rect2 = this.f23021d;
        Gravity.apply(i12, measuredWidth, measuredHeight, rect, rect2, i11);
        int iM12186v = m12186v(appBarLayoutM3657w);
        view.layout(rect2.left, rect2.top - iM12186v, rect2.right, rect2.bottom - iM12186v);
        this.f23022e = rect2.top - appBarLayoutM3657w.getBottom();
    }

    /* JADX INFO: renamed from: v */
    public final int m12186v(View view) {
        int i11;
        if (this.f23023f == 0) {
            return 0;
        }
        float f11 = 0.0f;
        if (view instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
            AbstractC5299c abstractC5299c = ((C5302f) appBarLayout.getLayoutParams()).f24552a;
            int iMo3655v = abstractC5299c instanceof AppBarLayout.BaseBehavior ? ((AppBarLayout.BaseBehavior) abstractC5299c).mo3655v() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + iMo3655v > downNestedPreScrollRange) && (i11 = totalScrollRange - downNestedPreScrollRange) != 0) {
                f11 = (iMo3655v / i11) + 1.0f;
            }
        }
        int i12 = this.f23023f;
        return AbstractC11660a6.m20947b((int) (f11 * i12), 0, i12);
    }

    public AbstractC4713t(int i11) {
        super(0);
        this.f23020c = new Rect();
        this.f23021d = new Rect();
        this.f23022e = 0;
    }
}
