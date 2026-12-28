package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0622z {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f3078a;

    public C0622z(RecyclerView recyclerView) {
        this.f3078a = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public final void m2044a(RecyclerView.ViewHolder viewHolder, C0583a0 c0583a0, C0583a0 c0583a1) {
        boolean zMo2012g;
        int i11;
        int i12;
        viewHolder.m1878n(false);
        RecyclerView recyclerView = this.f3078a;
        AbstractC0607m0 abstractC0607m0 = (AbstractC0607m0) recyclerView.f2701I2;
        abstractC0607m0.getClass();
        if (c0583a0 == null || ((i11 = c0583a0.f2909a) == (i12 = c0583a1.f2909a) && c0583a0.f2910b == c0583a1.f2910b)) {
            C0610o c0610o = (C0610o) abstractC0607m0;
            c0610o.m2020l(viewHolder);
            viewHolder.f2861a.setAlpha(0.0f);
            c0610o.f3029f.add(viewHolder);
            int i13 = c0610o.f3039p;
            if ((i13 & 8) == 0) {
                c0610o.f3039p = i13 | 8;
            }
            zMo2012g = true;
        } else {
            zMo2012g = abstractC0607m0.mo2012g(viewHolder, i11, c0583a0.f2910b, i12, c0583a1.f2910b);
        }
        if (zMo2012g) {
            recyclerView.m1836s0();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2045b(RecyclerView.ViewHolder viewHolder, C0583a0 c0583a0, C0583a0 c0583a1) {
        boolean zMo2012g;
        RecyclerView recyclerView = this.f3078a;
        recyclerView.f2771d.m2004m(viewHolder);
        recyclerView.m1813g(viewHolder);
        viewHolder.m1878n(false);
        AbstractC0607m0 abstractC0607m0 = (AbstractC0607m0) recyclerView.f2701I2;
        abstractC0607m0.getClass();
        int i11 = c0583a0.f2909a;
        int i12 = c0583a0.f2910b;
        View view = viewHolder.f2861a;
        int left = c0583a1 == null ? view.getLeft() : c0583a1.f2909a;
        int top = c0583a1 == null ? view.getTop() : c0583a1.f2910b;
        if (viewHolder.m1872h() || (i11 == left && i12 == top)) {
            C0610o c0610o = (C0610o) abstractC0607m0;
            c0610o.m2020l(viewHolder);
            c0610o.f3028e.add(viewHolder);
            if (view.getBottom() > c0610o.f3040q) {
                c0610o.f3040q = view.getBottom();
            }
            int i13 = c0610o.f3039p;
            if ((i13 & 1) == 0) {
                c0610o.f3039p = i13 | 1;
            }
            zMo2012g = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zMo2012g = abstractC0607m0.mo2012g(viewHolder, i11, i12, left, top);
        }
        if (zMo2012g) {
            recyclerView.m1836s0();
        }
    }
}
