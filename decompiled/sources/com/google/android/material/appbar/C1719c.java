package com.google.android.material.appbar;

import android.os.Bundle;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p083d4.C3861b;
import p111e4.C4176b;
import p111e4.C4179e;
import p144fa.C4706m;

/* JADX INFO: renamed from: com.google.android.material.appbar.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1719c extends C3861b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AppBarLayout f6979a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CoordinatorLayout f6980b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AppBarLayout.BaseBehavior f6981c;

    public C1719c(CoordinatorLayout coordinatorLayout, AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout) {
        this.f6981c = baseBehavior;
        this.f6979a = appBarLayout;
        this.f6980b = coordinatorLayout;
    }

    @Override // p083d4.C3861b
    public final void onInitializeAccessibilityNodeInfo(View view, C4179e c4179e) {
        super.onInitializeAccessibilityNodeInfo(view, c4179e);
        c4179e.m11583f("android.widget.ScrollView");
        AppBarLayout appBarLayout = this.f6979a;
        if (appBarLayout.getTotalScrollRange() == 0) {
            return;
        }
        CoordinatorLayout coordinatorLayout = this.f6980b;
        AppBarLayout.BaseBehavior baseBehavior = this.f6981c;
        View viewM3637z = AppBarLayout.BaseBehavior.m3637z(baseBehavior, coordinatorLayout);
        if (viewM3637z == null) {
            return;
        }
        int childCount = appBarLayout.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            if (((C4706m) appBarLayout.getChildAt(i11).getLayoutParams()).f23001a != 0) {
                if (baseBehavior.mo3655v() != (-appBarLayout.getTotalScrollRange())) {
                    c4179e.m11580b(C4176b.f21277h);
                    c4179e.m11586i(true);
                }
                if (baseBehavior.mo3655v() != 0) {
                    if (!viewM3637z.canScrollVertically(-1)) {
                        c4179e.m11580b(C4176b.f21278i);
                        c4179e.m11586i(true);
                        return;
                    } else {
                        if ((-appBarLayout.getDownNestedPreScrollRange()) != 0) {
                            c4179e.m11580b(C4176b.f21278i);
                            c4179e.m11586i(true);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
        }
    }

    @Override // p083d4.C3861b
    public final boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
        AppBarLayout appBarLayout = this.f6979a;
        if (i11 == 4096) {
            if ((appBarLayout.f6872Q2.f22831b & 1) != 0) {
                appBarLayout.setExpanded(false);
            }
            return true;
        }
        if (i11 != 8192) {
            return super.performAccessibilityAction(view, i11, bundle);
        }
        AppBarLayout.BaseBehavior baseBehavior = this.f6981c;
        if (baseBehavior.mo3655v() != 0) {
            View viewM3637z = AppBarLayout.BaseBehavior.m3637z(baseBehavior, this.f6980b);
            if (!viewM3637z.canScrollVertically(-1)) {
                appBarLayout.setExpanded(true);
                return true;
            }
            int i12 = -appBarLayout.getDownNestedPreScrollRange();
            if (i12 != 0) {
                this.f6981c.mo3648k(this.f6980b, this.f6979a, viewM3637z, 0, i12, new int[]{0, 0}, 1);
                return true;
            }
        }
        return false;
    }
}
