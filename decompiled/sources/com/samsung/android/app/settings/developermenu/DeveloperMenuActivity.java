package com.samsung.android.app.settings.developermenu;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0540h1;
import androidx.lifecycle.InterfaceC0537g1;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p024b1.C0972b;
import p039c.AbstractActivityC1250l;
import p039c.AbstractC1252n;
import p039c.C1240c0;
import p039c.C1242d0;
import p039c.C1256r;
import p078d.AbstractC3622e;
import p081d2.C3736d1;
import p474u9.AbstractC10266t6;
import p534wx.AbstractC11564l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/settings/developermenu/DeveloperMenuActivity;", "Lc/l;", "<init>", "()V", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DeveloperMenuActivity extends AbstractActivityC1250l {
    @Override // p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i11 = AbstractC1252n.f5224a;
        C1240c0 c1240c0 = C1240c0.f5176b;
        C1242d0 c1242d0 = new C1242d0(0, 0, c1240c0);
        C1242d0 c1242d1 = new C1242d0(AbstractC1252n.f5224a, AbstractC1252n.f5225b, c1240c0);
        View decorView = getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView, "window.decorView");
        Resources resources = decorView.getResources();
        AbstractC6405j.m14277e(resources, "view.resources");
        boolean zBooleanValue = ((Boolean) c1240c0.invoke(resources)).booleanValue();
        Resources resources2 = decorView.getResources();
        AbstractC6405j.m14277e(resources2, "view.resources");
        boolean zBooleanValue2 = ((Boolean) c1240c0.invoke(resources2)).booleanValue();
        C1256r c1256r = new C1256r();
        Window window = getWindow();
        AbstractC6405j.m14277e(window, "window");
        c1256r.mo2986a(c1242d0, c1242d1, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = getWindow();
        AbstractC6405j.m14277e(window2, "window");
        c1256r.mo2987b(window2);
        ComposableSingletons$DeveloperMenuActivityKt.f10048a.getClass();
        C0972b c0972b = ComposableSingletons$DeveloperMenuActivityKt.f10052e;
        ViewGroup.LayoutParams layoutParams = AbstractC3622e.f19569a;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        C3736d1 c3736d1 = childAt instanceof C3736d1 ? (C3736d1) childAt : null;
        if (c3736d1 != null) {
            c3736d1.setParentCompositionContext(null);
            c3736d1.setContent(c0972b);
            return;
        }
        C3736d1 c3736d2 = new C3736d1(this);
        c3736d2.setParentCompositionContext(null);
        c3736d2.setContent(c0972b);
        View decorView2 = getWindow().getDecorView();
        if (AbstractC0568v0.m1520e(decorView2) == null) {
            AbstractC0568v0.m1525j(decorView2, this);
        }
        if (((InterfaceC0537g1) AbstractC11564l.m20812e(AbstractC11564l.m20818k(AbstractC11564l.m20814g(decorView2, C0540h1.f2153e), C0540h1.f2154f))) == null) {
            AbstractC0568v0.m1526k(decorView2, this);
        }
        if (AbstractC10266t6.m19536a(decorView2) == null) {
            AbstractC10266t6.m19537b(decorView2, this);
        }
        setContentView(c3736d2, AbstractC3622e.f19569a);
    }
}
