package com.google.android.material.oneui.floatingactioncontainer;

import android.view.ViewTreeObserver;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.jvm.internal.AbstractC6405j;
import p183h3.AbstractC5299c;

/* JADX INFO: renamed from: com.google.android.material.oneui.floatingactioncontainer.a */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1725a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FloatingToolbarLayout f7115a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewTreeObserver f7116b;

    public ViewTreeObserverOnGlobalLayoutListenerC1725a(FloatingToolbarLayout floatingToolbarLayout, ViewTreeObserver viewTreeObserver) {
        this.f7115a = floatingToolbarLayout;
        this.f7116b = viewTreeObserver;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        FloatingToolbarLayout floatingToolbarLayout = this.f7115a;
        if (floatingToolbarLayout.getToolbar$material_release() != null) {
            AbstractC5299c behavior = floatingToolbarLayout.getBehavior();
            AbstractC6405j.m14276d(behavior, "null cannot be cast to non-null type com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout.FloatingToolbarBehavior<*>");
            AppBarLayout appBarLayout = ((FloatingToolbarLayout.FloatingToolbarBehavior) behavior).f7112a;
            if (appBarLayout != null) {
                floatingToolbarLayout.m3710C(appBarLayout, true);
            }
        }
        this.f7116b.removeOnGlobalLayoutListener(this);
    }
}
