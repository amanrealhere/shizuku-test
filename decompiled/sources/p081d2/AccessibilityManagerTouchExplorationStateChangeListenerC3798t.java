package p081d2;

import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import lb.C6676i;

/* JADX INFO: renamed from: d2.t */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AccessibilityManagerTouchExplorationStateChangeListenerC3798t implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20265a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20266b;

    public /* synthetic */ AccessibilityManagerTouchExplorationStateChangeListenerC3798t(int i11, Object obj) {
        this.f20265a = i11;
        this.f20266b = obj;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z9) {
        int i11 = this.f20265a;
        Object obj = this.f20266b;
        switch (i11) {
            case 0:
                C3739e0 c3739e0 = (C3739e0) obj;
                c3739e0.f19984h = c3739e0.f19980d.getEnabledAccessibilityServiceList(-1);
                break;
            default:
                C6676i c6676i = (C6676i) obj;
                AutoCompleteTextView autoCompleteTextView = c6676i.f29134h;
                if (autoCompleteTextView != null && autoCompleteTextView.getInputType() == 0) {
                    c6676i.f29172d.setImportantForAccessibility(z9 ? 2 : 1);
                    break;
                }
                break;
        }
    }
}
