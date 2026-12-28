package p012ab;

import android.content.res.Configuration;
import android.view.ViewTreeObserver;
import bb.AbstractC1093b;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.android.material.oneui.floatingdock.FloatingPaneLayout;
import p495v3.AbstractC10659a;

/* JADX INFO: renamed from: ab.w */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0211w implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0214z f601a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f602b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Configuration f603c;

    public ViewTreeObserverOnGlobalLayoutListenerC0211w(C0214z c0214z, int i11, Configuration configuration) {
        this.f601a = c0214z;
        this.f602b = i11;
        this.f603c = configuration;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        C0214z c0214z = this.f601a;
        FloatingPaneLayout floatingPaneLayout = c0214z.f634a;
        AbstractC10659a.m20000a(floatingPaneLayout, "onConfigurationChanged parentView(" + floatingPaneLayout.getWidth() + ArcCommonLog.TAG_COMMA + floatingPaneLayout.getHeight() + ") (" + floatingPaneLayout.getLeft() + ArcCommonLog.TAG_COMMA + floatingPaneLayout.getTop() + ArcCommonLog.TAG_COMMA + floatingPaneLayout.getRight() + ArcCommonLog.TAG_COMMA + floatingPaneLayout.getBottom() + ") ");
        for (AbstractC1093b abstractC1093b : c0214z.f644l2.values()) {
            abstractC1093b.mo2725E(floatingPaneLayout);
            abstractC1093b.mo2754w(floatingPaneLayout);
        }
        C0214z.m485b(c0214z, this.f602b, true, 20);
        c0214z.f655v2 = new Configuration(this.f603c);
        floatingPaneLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
