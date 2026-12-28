package p367p5;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.RecyclerView;
import p083d4.C3861b;
import p111e4.C4179e;

/* JADX INFO: renamed from: p5.n0 */
/* JADX INFO: loaded from: classes.dex */
public class C8150n0 extends C3861b {

    /* JADX INFO: renamed from: a */
    public final RecyclerView f34462a;

    /* JADX INFO: renamed from: b */
    public final C8148m0 f34463b;

    public C8150n0(RecyclerView recyclerView) {
        this.f34462a = recyclerView;
        C3861b c3861bMo15508a = mo15508a();
        if (c3861bMo15508a == null || !(c3861bMo15508a instanceof C8148m0)) {
            this.f34463b = new C8148m0(this);
        } else {
            this.f34463b = (C8148m0) c3861bMo15508a;
        }
    }

    /* JADX INFO: renamed from: a */
    public C3861b mo15508a() {
        return this.f34463b;
    }

    @Override // p083d4.C3861b
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f34462a.m1810d0()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo1728b0(accessibilityEvent);
        }
    }

    @Override // p083d4.C3861b
    public final void onInitializeAccessibilityNodeInfo(View view, C4179e c4179e) {
        super.onInitializeAccessibilityNodeInfo(view, c4179e);
        RecyclerView recyclerView = this.f34462a;
        if (recyclerView.m1810d0() || recyclerView.getLayoutManager() == null) {
            return;
        }
        AbstractC0589d0 layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f2930b;
        layoutManager.mo1679c0(recyclerView2.f2771d, recyclerView2.f2760a3, c4179e);
    }

    @Override // p083d4.C3861b
    public final boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
        if (super.performAccessibilityAction(view, i11, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f34462a;
        if (recyclerView.m1810d0() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        return recyclerView.getLayoutManager().mo1696q0(i11, bundle);
    }
}
