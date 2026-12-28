package com.google.android.material.oneui.floatingactioncontainer;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.oneui.floatingactioncontainer.behavior.AppBarScrollBehavior;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p458ta.InterfaceC9782a;
import p546xa.AbstractC11977g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004B\u001b\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m14256d2 = {"com/google/android/material/oneui/floatingactioncontainer/FloatingGroupLayout$FloatingActionBehavior", "Lxa/g0;", "T", "Lcom/google/android/material/oneui/floatingactioncontainer/behavior/AppBarScrollBehavior;", "Lta/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class FloatingGroupLayout$FloatingActionBehavior<T extends AbstractC11977g0> extends AppBarScrollBehavior<T> implements InterfaceC9782a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingGroupLayout$FloatingActionBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        new Rect();
    }

    @Override // p458ta.InterfaceC9782a
    public final String getLogTag() {
        return "FloatingActionBehavior";
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public boolean mo3645h(CoordinatorLayout coordinatorLayout, AbstractC11977g0 abstractC11977g0, int i11) {
        if (abstractC11977g0.getShowBackgroundAtFirst$material_release()) {
            if (abstractC11977g0.f45537A2) {
                abstractC11977g0.m21395q(true, false);
                return false;
            }
            if (abstractC11977g0.getProjectionView$material_release().getParent() != null) {
                abstractC11977g0.getProjectionView$material_release().m21440H(true);
                abstractC11977g0.getProjectionView$material_release().m21439G(1.0f, true);
            }
        }
        return false;
    }
}
