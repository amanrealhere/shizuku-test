package p303m5;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import p083d4.C3861b;
import p111e4.C4179e;

/* JADX INFO: renamed from: m5.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7167d0 extends C3861b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7169e0 f30465a;

    public C7167d0(C7169e0 c7169e0) {
        this.f30465a = c7169e0;
    }

    @Override // p083d4.C3861b
    public final void onInitializeAccessibilityNodeInfo(View view, C4179e c4179e) {
        C7169e0 c7169e0 = this.f30465a;
        c7169e0.f30471d.onInitializeAccessibilityNodeInfo(view, c4179e);
        RecyclerView recyclerView = c7169e0.f30470c;
        recyclerView.getClass();
        int iM1756W = RecyclerView.m1756W(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof C7195z) {
            ((C7195z) adapter).getItem(iM1756W);
        }
    }

    @Override // p083d4.C3861b
    public final boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
        return this.f30465a.f30471d.performAccessibilityAction(view, i11, bundle);
    }
}
