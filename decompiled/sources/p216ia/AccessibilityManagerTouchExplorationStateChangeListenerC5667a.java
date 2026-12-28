package p216ia;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import p183h3.AbstractC5299c;

/* JADX INFO: renamed from: ia.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AccessibilityManagerTouchExplorationStateChangeListenerC5667a implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25789a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f25790b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC5299c f25791c;

    public /* synthetic */ AccessibilityManagerTouchExplorationStateChangeListenerC5667a(AbstractC5299c abstractC5299c, View view, int i11) {
        this.f25789a = i11;
        this.f25791c = abstractC5299c;
        this.f25790b = view;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z9) {
        switch (this.f25789a) {
            case 0:
                HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = (HideBottomViewOnScrollBehavior) this.f25791c;
                if (z9 && hideBottomViewOnScrollBehavior.f7001M == 1) {
                    hideBottomViewOnScrollBehavior.m3675t(this.f25790b);
                    break;
                }
                break;
            default:
                HideViewOnScrollBehavior hideViewOnScrollBehavior = (HideViewOnScrollBehavior) this.f25791c;
                if (z9 && hideViewOnScrollBehavior.f7012M == 1) {
                    hideViewOnScrollBehavior.m3677u(this.f25790b);
                    break;
                }
                break;
        }
    }
}
