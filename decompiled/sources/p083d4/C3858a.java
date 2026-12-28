package p083d4;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;
import java.util.WeakHashMap;
import p111e4.C4176b;
import p111e4.C4179e;
import p111e4.C4181g;

/* JADX INFO: renamed from: d4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3858a extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a */
    public final C3861b f20421a;

    public C3858a(C3861b c3861b) {
        this.f20421a = c3861b;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.f20421a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        C4181g accessibilityNodeProvider = this.f20421a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return accessibilityNodeProvider.f21298a;
        }
        return null;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.f20421a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        C4179e c4179e = new C4179e(accessibilityNodeInfo);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        accessibilityNodeInfo.setScreenReaderFocusable(Boolean.valueOf(AbstractC3889k0.m11299c(view)).booleanValue());
        accessibilityNodeInfo.setHeading(Boolean.valueOf(AbstractC3889k0.m11298b(view)).booleanValue());
        accessibilityNodeInfo.setPaneTitle(AbstractC3889k0.m11297a(view));
        accessibilityNodeInfo.setStateDescription(AbstractC3895m0.m11306b(view));
        this.f20421a.onInitializeAccessibilityNodeInfo(view, c4179e);
        accessibilityNodeInfo.getText();
        List<C4176b> actionList = C3861b.getActionList(view);
        for (int i11 = 0; i11 < actionList.size(); i11++) {
            c4179e.m11580b(actionList.get(i11));
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.f20421a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f20421a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
        return this.f20421a.performAccessibilityAction(view, i11, bundle);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEvent(View view, int i11) {
        this.f20421a.sendAccessibilityEvent(view, i11);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.f20421a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
