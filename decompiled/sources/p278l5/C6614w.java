package p278l5;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import androidx.picker.widget.C0581a;
import lb.C6682o;

/* JADX INFO: renamed from: l5.w */
/* JADX INFO: loaded from: classes.dex */
public final class C6614w extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28917a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f28918b;

    public /* synthetic */ C6614w(int i11, Object obj) {
        this.f28917a = i11;
        this.f28918b = obj;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.f28917a) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                EditText editText = ((C6682o) this.f28918b).f29187h.getEditText();
                if (editText != null) {
                    accessibilityNodeInfo.setLabeledBy(editText);
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
        switch (this.f28917a) {
            case 0:
                C0581a c0581a = (C0581a) this.f28918b;
                if (i11 == 16) {
                    c0581a.f2477f.selectAll();
                    c0581a.m1612Y();
                }
                break;
        }
        return super.performAccessibilityAction(view, i11, bundle);
    }
}
