package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0617u {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f3073a;

    public C0617u(RecyclerView recyclerView) {
        this.f3073a = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public final void m2033a(int i11) {
        RecyclerView recyclerView = this.f3073a;
        View childAt = recyclerView.getChildAt(i11);
        if (childAt != null) {
            recyclerView.m1839u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i11);
    }
}
