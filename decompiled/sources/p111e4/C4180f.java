package p111e4;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: renamed from: e4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C4180f extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: a */
    public final C4181g f21297a;

    public C4180f(C4181g c4181g) {
        this.f21297a = c4181g;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final void addExtraDataToAccessibilityNodeInfo(int i11, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        this.f21297a.mo11164a(i11, new C4179e(accessibilityNodeInfo), str, bundle);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i11) {
        C4179e c4179eMo11165b = this.f21297a.mo11165b(i11);
        if (c4179eMo11165b == null) {
            return null;
        }
        return c4179eMo11165b.f21294a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i11) {
        this.f21297a.getClass();
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i11) {
        C4179e c4179eMo11166c = this.f21297a.mo11166c(i11);
        if (c4179eMo11166c == null) {
            return null;
        }
        return c4179eMo11166c.f21294a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i11, int i12, Bundle bundle) {
        return this.f21297a.mo11167d(i11, i12, bundle);
    }
}
