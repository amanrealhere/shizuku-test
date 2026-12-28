package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p183h3.AbstractC5299c;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends AbstractC5299c {
    public ExpandableBehavior() {
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: b */
    public abstract boolean mo3658b(CoordinatorLayout coordinatorLayout, View view, View view2);

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: d */
    public final boolean mo3659d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        view2.getClass();
        throw new ClassCastException();
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: h */
    public final boolean mo3645h(CoordinatorLayout coordinatorLayout, View view, int i11) {
        if (!view.isLaidOut()) {
            List listM800d = coordinatorLayout.m800d(view);
            int size = listM800d.size();
            for (int i12 = 0; i12 < size; i12++) {
                mo3658b(coordinatorLayout, view, (View) listM800d.get(i12));
            }
        }
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}
