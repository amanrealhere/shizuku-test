package com.google.android.material.oneui.floatingactioncontainer.behavior;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p183h3.AbstractC5299c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/google/android/material/oneui/floatingactioncontainer/behavior/AppBarScrollBehavior;", "Landroid/view/View;", "T", "Lh3/c;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class AppBarScrollBehavior<T extends View> extends AbstractC5299c {
    public AppBarScrollBehavior(Context context, AttributeSet attributeSet) {
        AbstractC6405j.m14278f(context, "context");
        new Rect();
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: b */
    public final boolean mo3658b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof AppBarLayout;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: d */
    public final boolean mo3659d(CoordinatorLayout coordinatorLayout, View view, View dependency) {
        AbstractC6405j.m14278f(dependency, "dependency");
        return dependency instanceof AppBarLayout;
    }
}
