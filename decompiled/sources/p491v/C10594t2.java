package p491v;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: v.t2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10594t2 extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10599u2 f42334a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10589s2 f42335b;

    public C10594t2(C10599u2 c10599u2, C10589s2 c10589s2) {
        this.f42334a = c10599u2;
        this.f42335b = c10589s2;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
        AbstractC6405j.m14278f(host, "host");
        AbstractC6405j.m14278f(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        C10599u2 c10599u2 = this.f42334a;
        info.setContentDescription(c10599u2.getResources().getString(R.string.sesl_appbar_suggest_pagination, Integer.valueOf(c10599u2.f42341a.indexOf(this.f42335b) + 1), Integer.valueOf(c10599u2.getSize())));
    }
}
