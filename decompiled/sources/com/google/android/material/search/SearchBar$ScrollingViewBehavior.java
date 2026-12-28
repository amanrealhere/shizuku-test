package com.google.android.material.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: classes.dex */
public class SearchBar$ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

    /* JADX INFO: renamed from: s */
    public boolean f7144s;

    public SearchBar$ScrollingViewBehavior() {
        this.f7144s = false;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, p183h3.AbstractC5299c
    /* JADX INFO: renamed from: d */
    public final boolean mo3659d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        super.mo3659d(coordinatorLayout, view, view2);
        if (!this.f7144s && (view2 instanceof AppBarLayout)) {
            this.f7144s = true;
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            appBarLayout.setBackgroundColor(0);
            appBarLayout.setTargetElevation(0.0f);
        }
        return false;
    }

    public SearchBar$ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7144s = false;
    }
}
