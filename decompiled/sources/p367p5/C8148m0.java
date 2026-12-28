package p367p5;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.C0597h0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
import p083d4.C3861b;
import p111e4.C4179e;
import p111e4.C4181g;

/* JADX INFO: renamed from: p5.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8148m0 extends C3861b {

    /* JADX INFO: renamed from: a */
    public final C8150n0 f34458a;

    /* JADX INFO: renamed from: b */
    public final WeakHashMap f34459b = new WeakHashMap();

    public C8148m0(C8150n0 c8150n0) {
        this.f34458a = c8150n0;
    }

    @Override // p083d4.C3861b
    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C3861b c3861b = (C3861b) this.f34459b.get(view);
        return c3861b != null ? c3861b.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // p083d4.C3861b
    public final C4181g getAccessibilityNodeProvider(View view) {
        C3861b c3861b = (C3861b) this.f34459b.get(view);
        return c3861b != null ? c3861b.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
    }

    @Override // p083d4.C3861b
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C3861b c3861b = (C3861b) this.f34459b.get(view);
        if (c3861b != null) {
            c3861b.onInitializeAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // p083d4.C3861b
    public final void onInitializeAccessibilityNodeInfo(View view, C4179e c4179e) {
        C8150n0 c8150n0 = this.f34458a;
        RecyclerView recyclerView = c8150n0.f34462a;
        RecyclerView recyclerView2 = c8150n0.f34462a;
        if (recyclerView.m1810d0() || recyclerView2.getLayoutManager() == null) {
            super.onInitializeAccessibilityNodeInfo(view, c4179e);
            return;
        }
        recyclerView2.getLayoutManager().m1978d0(view, c4179e);
        C3861b c3861b = (C3861b) this.f34459b.get(view);
        if (c3861b != null) {
            c3861b.onInitializeAccessibilityNodeInfo(view, c4179e);
        } else {
            super.onInitializeAccessibilityNodeInfo(view, c4179e);
        }
    }

    @Override // p083d4.C3861b
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C3861b c3861b = (C3861b) this.f34459b.get(view);
        if (c3861b != null) {
            c3861b.onPopulateAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // p083d4.C3861b
    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C3861b c3861b = (C3861b) this.f34459b.get(viewGroup);
        return c3861b != null ? c3861b.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // p083d4.C3861b
    public final boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
        C8150n0 c8150n0 = this.f34458a;
        RecyclerView recyclerView = c8150n0.f34462a;
        RecyclerView recyclerView2 = c8150n0.f34462a;
        if (recyclerView.m1810d0() || recyclerView2.getLayoutManager() == null) {
            return super.performAccessibilityAction(view, i11, bundle);
        }
        C3861b c3861b = (C3861b) this.f34459b.get(view);
        if (c3861b != null) {
            if (c3861b.performAccessibilityAction(view, i11, bundle)) {
                return true;
            }
        } else if (super.performAccessibilityAction(view, i11, bundle)) {
            return true;
        }
        C0597h0 c0597h0 = recyclerView2.getLayoutManager().f2930b.f2771d;
        return false;
    }

    @Override // p083d4.C3861b
    public final void sendAccessibilityEvent(View view, int i11) {
        C3861b c3861b = (C3861b) this.f34459b.get(view);
        if (c3861b != null) {
            c3861b.sendAccessibilityEvent(view, i11);
        } else {
            super.sendAccessibilityEvent(view, i11);
        }
    }

    @Override // p083d4.C3861b
    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        C3861b c3861b = (C3861b) this.f34459b.get(view);
        if (c3861b != null) {
            c3861b.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        } else {
            super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        }
    }
}
