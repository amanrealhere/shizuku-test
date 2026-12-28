package com.samsung.android.aidrawing.debug;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.InterfaceC0569w;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0006\u0010\nB#\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/aidrawing/debug/DebugCapsuleView;", "Landroid/widget/LinearLayout;", "Landroidx/lifecycle/w;", "Landroidx/lifecycle/LifecycleOwner;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/lifecycle/q;", "a", "Landroidx/lifecycle/q;", "getLifecycle", "()Landroidx/lifecycle/q;", "lifecycle", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DebugCapsuleView extends LinearLayout implements InterfaceC0569w, LifecycleOwner {

    /* JADX INFO: renamed from: a */
    public final C0573y f8923a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DebugCapsuleView(Context context) {
        this(context, null);
        AbstractC6405j.m14278f(context, "context");
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC0557q getLifecycle() {
        return this.f8923a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DebugCapsuleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugCapsuleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.f8923a = new C0573y(this);
    }
}
