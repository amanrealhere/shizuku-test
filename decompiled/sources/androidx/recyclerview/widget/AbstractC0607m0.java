package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.m0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0607m0 extends AbstractC0585b0 {

    /* JADX INFO: renamed from: d */
    public boolean f3018d;

    @Override // androidx.recyclerview.widget.AbstractC0585b0
    /* JADX INFO: renamed from: a */
    public final boolean mo1930a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, C0583a0 c0583a0, C0583a0 c0583a1) {
        int i11;
        int i12;
        int i13 = c0583a0.f2909a;
        int i14 = c0583a0.f2910b;
        if (viewHolder2.m1879o()) {
            int i15 = c0583a0.f2909a;
            i12 = c0583a0.f2910b;
            i11 = i15;
        } else {
            i11 = c0583a1.f2909a;
            i12 = c0583a1.f2910b;
        }
        C0610o c0610o = (C0610o) this;
        if (viewHolder == viewHolder2) {
            return c0610o.mo2012g(viewHolder, i13, i14, i11, i12);
        }
        View view = viewHolder.f2861a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        c0610o.m2020l(viewHolder);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = viewHolder2.f2861a;
        c0610o.m2020l(viewHolder2);
        view2.setTranslationX(-((int) ((i11 - i13) - translationX)));
        view2.setTranslationY(-((int) ((i12 - i14) - translationY)));
        view2.setAlpha(0.0f);
        C0606m c0606m = new C0606m();
        c0606m.f3012a = viewHolder;
        c0606m.f3013b = viewHolder2;
        c0606m.f3014c = i13;
        c0606m.f3015d = i14;
        c0606m.f3016e = i11;
        c0606m.f3017f = i12;
        c0610o.f3031h.add(c0606m);
        int i16 = c0610o.f3039p;
        if ((i16 & 4) != 0) {
            return true;
        }
        c0610o.f3039p = i16 | 4;
        return true;
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo2012g(RecyclerView.ViewHolder viewHolder, int i11, int i12, int i13, int i14);
}
