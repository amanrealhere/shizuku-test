package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p089da.AbstractC3985a;
import p183h3.AbstractC5299c;
import p183h3.C5302f;

/* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior */
/* JADX INFO: loaded from: classes.dex */
public class C1724xe6e79f6<T> extends AbstractC5299c {
    public C1724xe6e79f6() {
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean mo3704a(View view) {
        throw new ClassCastException();
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: c */
    public final void mo3693c(C5302f c5302f) {
        if (c5302f.f24559h == 0) {
            c5302f.f24559h = 80;
        }
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: d */
    public final boolean mo3659d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        throw new ClassCastException();
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: h */
    public final boolean mo3645h(CoordinatorLayout coordinatorLayout, View view, int i11) {
        throw new ClassCastException();
    }

    public C1724xe6e79f6(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3985a.f20723h);
        typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.getBoolean(1, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
