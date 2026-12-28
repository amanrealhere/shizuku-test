package com.samsung.android.app.settings;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: classes.dex */
public class DisableableAppBarLayoutBehavior extends AppBarLayout.Behavior {

    /* JADX INFO: renamed from: x2 */
    public boolean f9961x2;

    public DisableableAppBarLayoutBehavior() {
        this.f9961x2 = true;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, p183h3.AbstractC5299c
    /* JADX INFO: renamed from: E */
    public final void mo3648k(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i11, int i12, int[] iArr, int i13) {
        if (this.f9961x2) {
            super.mo3648k(coordinatorLayout, appBarLayout, view, i11, i12, iArr, i13);
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, p183h3.AbstractC5299c
    /* JADX INFO: renamed from: F */
    public final boolean mo3652q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i11, int i12) {
        return this.f9961x2 && super.mo3652q(coordinatorLayout, appBarLayout, view, view2, i11, i12);
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: l */
    public final /* bridge */ /* synthetic */ void mo5479l(View view) {
    }

    public DisableableAppBarLayoutBehavior(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f9961x2 = true;
    }
}
