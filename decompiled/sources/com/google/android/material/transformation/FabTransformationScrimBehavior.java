package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {
    public FabTransformationScrimBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, p183h3.AbstractC5299c
    /* JADX INFO: renamed from: b */
    public final boolean mo3658b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return false;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: s */
    public final boolean mo3654s(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return false;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
