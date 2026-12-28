package p491v;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SeslToggleSwitch;
import p083d4.C3861b;
import p111e4.C4179e;

/* JADX INFO: renamed from: v.k3 */
/* JADX INFO: loaded from: classes.dex */
public final class C10550k3 extends C3861b {

    /* JADX INFO: renamed from: a */
    public String f42113a;

    /* JADX INFO: renamed from: b */
    public SeslToggleSwitch f42114b;

    /* JADX INFO: renamed from: c */
    public TextView f42115c;

    @Override // p083d4.C3861b
    public final void onInitializeAccessibilityNodeInfo(View view, C4179e c4179e) {
        super.onInitializeAccessibilityNodeInfo(view, c4179e);
        this.f42114b.setContentDescription(this.f42115c.getText());
        if (TextUtils.isEmpty(this.f42113a)) {
            return;
        }
        c4179e.m11587j(this.f42113a);
    }
}
