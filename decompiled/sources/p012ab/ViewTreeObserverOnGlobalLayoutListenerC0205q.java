package p012ab;

import android.view.View;
import android.view.ViewTreeObserver;
import bb.AbstractC1093b;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.android.material.oneui.floatingdock.FloatingPaneLayout;
import java.util.Iterator;
import p464u.ViewOnKeyListenerC9937b0;
import p495v3.AbstractC10659a;

/* JADX INFO: renamed from: ab.q */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0205q implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f592a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f593b;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0205q(int i11, Object obj) {
        this.f592a = i11;
        this.f593b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f592a) {
            case 0:
                C0214z c0214z = (C0214z) this.f593b;
                FloatingPaneLayout floatingPaneLayout = c0214z.f634a;
                AbstractC10659a.m20000a(floatingPaneLayout, "init parentView(" + floatingPaneLayout.getWidth() + ArcCommonLog.TAG_COMMA + floatingPaneLayout.getHeight() + ") (" + floatingPaneLayout.getLeft() + ArcCommonLog.TAG_COMMA + floatingPaneLayout.getTop() + ArcCommonLog.TAG_COMMA + floatingPaneLayout.getRight() + ArcCommonLog.TAG_COMMA + floatingPaneLayout.getBottom() + ") ");
                Iterator it = c0214z.f644l2.values().iterator();
                while (it.hasNext()) {
                    ((AbstractC1093b) it.next()).mo2725E(floatingPaneLayout);
                }
                c0214z.m503t(c0214z.f647o2);
                floatingPaneLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                break;
            default:
                ViewOnKeyListenerC9937b0 viewOnKeyListenerC9937b0 = (ViewOnKeyListenerC9937b0) this.f593b;
                if (viewOnKeyListenerC9937b0.isShowing()) {
                    View view = viewOnKeyListenerC9937b0.f40702i2;
                    if (view != null && view.isShown()) {
                        viewOnKeyListenerC9937b0.m19208t();
                        viewOnKeyListenerC9937b0.f40688H.show();
                    } else {
                        viewOnKeyListenerC9937b0.dismiss();
                    }
                }
                break;
        }
    }
}
