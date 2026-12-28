package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0583a0 {

    /* JADX INFO: renamed from: a */
    public int f2909a;

    /* JADX INFO: renamed from: b */
    public int f2910b;

    /* JADX INFO: renamed from: a */
    public final void m1924a(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.f2861a;
        this.f2909a = view.getLeft();
        this.f2910b = view.getTop();
        view.getRight();
        view.getBottom();
    }
}
