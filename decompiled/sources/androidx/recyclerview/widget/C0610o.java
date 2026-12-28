package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.recyclerview.widget.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0610o extends AbstractC0607m0 {

    /* JADX INFO: renamed from: r */
    public static TimeInterpolator f3026r;

    /* JADX INFO: renamed from: s */
    public static final PathInterpolator f3027s = new PathInterpolator(0.4f, 0.6f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: e */
    public final ArrayList f3028e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f3029f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f3030g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f3031h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f3032i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f3033j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f3034k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f3035l;

    /* JADX INFO: renamed from: m */
    public final ArrayList f3036m;

    /* JADX INFO: renamed from: n */
    public final ArrayList f3037n;

    /* JADX INFO: renamed from: o */
    public final ArrayList f3038o;

    /* JADX INFO: renamed from: p */
    public int f3039p;

    /* JADX INFO: renamed from: q */
    public int f3040q;

    public C0610o() {
        this.f2912a = null;
        this.f2913b = new ArrayList();
        this.f2914c = null;
        this.f3018d = true;
        this.f3028e = new ArrayList();
        this.f3029f = new ArrayList();
        this.f3030g = new ArrayList();
        this.f3031h = new ArrayList();
        this.f3032i = new ArrayList();
        this.f3033j = new ArrayList();
        this.f3034k = new ArrayList();
        this.f3035l = new ArrayList();
        this.f3036m = new ArrayList();
        this.f3037n = new ArrayList();
        this.f3038o = new ArrayList();
        this.f3039p = 0;
        this.f3040q = 0;
    }

    /* JADX INFO: renamed from: h */
    public static void m2016h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((RecyclerView.ViewHolder) arrayList.get(size)).f2861a.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0585b0
    /* JADX INFO: renamed from: d */
    public final void mo1932d(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.f2861a;
        view.animate().cancel();
        ArrayList arrayList = this.f3030g;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((C0608n) arrayList.get(size)).f3019a == viewHolder) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m1931c(viewHolder);
                arrayList.remove(size);
            }
        }
        m2018j(this.f3031h, viewHolder);
        if (this.f3028e.remove(viewHolder)) {
            view.setAlpha(1.0f);
            m1931c(viewHolder);
        }
        if (this.f3029f.remove(viewHolder)) {
            view.setAlpha(1.0f);
            m1931c(viewHolder);
        }
        ArrayList arrayList2 = this.f3034k;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            m2018j(arrayList3, viewHolder);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f3033j;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (((C0608n) arrayList5.get(size4)).f3019a == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m1931c(viewHolder);
                    arrayList5.remove(size4);
                    if (!arrayList5.isEmpty()) {
                        break;
                    }
                    arrayList4.remove(size3);
                    break;
                }
            }
        }
        ArrayList arrayList6 = this.f3032i;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(viewHolder)) {
                view.setAlpha(1.0f);
                m1931c(viewHolder);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f3037n.remove(viewHolder);
        this.f3035l.remove(viewHolder);
        this.f3038o.remove(viewHolder);
        this.f3036m.remove(viewHolder);
        m2017i();
    }

    @Override // androidx.recyclerview.widget.AbstractC0585b0
    /* JADX INFO: renamed from: e */
    public final void mo1933e() {
        ArrayList arrayList = this.f3030g;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0608n c0608n = (C0608n) arrayList.get(size);
            View view = c0608n.f3019a.f2861a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m1931c(c0608n.f3019a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f3028e;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            m1931c((RecyclerView.ViewHolder) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f3029f;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) arrayList3.get(size3);
            viewHolder.f2861a.setAlpha(1.0f);
            m1931c(viewHolder);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f3031h;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C0606m c0606m = (C0606m) arrayList4.get(size4);
            RecyclerView.ViewHolder viewHolder2 = c0606m.f3012a;
            if (viewHolder2 != null) {
                m2019k(c0606m, viewHolder2);
            }
            RecyclerView.ViewHolder viewHolder3 = c0606m.f3013b;
            if (viewHolder3 != null) {
                m2019k(c0606m, viewHolder3);
            }
        }
        arrayList4.clear();
        if (mo1934f()) {
            ArrayList arrayList5 = this.f3033j;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    C0608n c0608n2 = (C0608n) arrayList6.get(size6);
                    View view2 = c0608n2.f3019a.f2861a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m1931c(c0608n2.f3019a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f3032i;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.ViewHolder viewHolder4 = (RecyclerView.ViewHolder) arrayList8.get(size8);
                    viewHolder4.f2861a.setAlpha(1.0f);
                    m1931c(viewHolder4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.f3034k;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    C0606m c0606m2 = (C0606m) arrayList10.get(size10);
                    RecyclerView.ViewHolder viewHolder5 = c0606m2.f3012a;
                    if (viewHolder5 != null) {
                        m2019k(c0606m2, viewHolder5);
                    }
                    RecyclerView.ViewHolder viewHolder6 = c0606m2.f3013b;
                    if (viewHolder6 != null) {
                        m2019k(c0606m2, viewHolder6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            m2016h(this.f3037n);
            m2016h(this.f3036m);
            m2016h(this.f3035l);
            m2016h(this.f3038o);
            ArrayList arrayList11 = this.f2913b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0585b0
    /* JADX INFO: renamed from: f */
    public final boolean mo1934f() {
        return (this.f3029f.isEmpty() && this.f3031h.isEmpty() && this.f3030g.isEmpty() && this.f3028e.isEmpty() && this.f3036m.isEmpty() && this.f3037n.isEmpty() && this.f3035l.isEmpty() && this.f3038o.isEmpty() && this.f3033j.isEmpty() && this.f3032i.isEmpty() && this.f3034k.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0607m0
    /* JADX INFO: renamed from: g */
    public final boolean mo2012g(RecyclerView.ViewHolder viewHolder, int i11, int i12, int i13, int i14) {
        View view = viewHolder.f2861a;
        int translationX = i11 + ((int) view.getTranslationX());
        int translationY = i12 + ((int) viewHolder.f2861a.getTranslationY());
        m2020l(viewHolder);
        int i15 = i13 - translationX;
        int i16 = i14 - translationY;
        if (i15 == 0 && i16 == 0) {
            m1931c(viewHolder);
            return false;
        }
        if (i15 != 0) {
            view.setTranslationX(-i15);
        }
        if (i16 != 0) {
            view.setTranslationY(-i16);
        }
        C0608n c0608n = new C0608n();
        c0608n.f3019a = viewHolder;
        c0608n.f3020b = translationX;
        c0608n.f3021c = translationY;
        c0608n.f3022d = i13;
        c0608n.f3023e = i14;
        this.f3030g.add(c0608n);
        int i17 = this.f3039p;
        if ((i17 & 2) != 0) {
            return true;
        }
        this.f3039p = i17 | 2;
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m2017i() {
        if (mo1934f()) {
            return;
        }
        ArrayList arrayList = this.f2913b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m2018j(ArrayList arrayList, RecyclerView.ViewHolder viewHolder) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0606m c0606m = (C0606m) arrayList.get(size);
            if (m2019k(c0606m, viewHolder) && c0606m.f3012a == null && c0606m.f3013b == null) {
                arrayList.remove(c0606m);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m2019k(C0606m c0606m, RecyclerView.ViewHolder viewHolder) {
        if (c0606m.f3013b == viewHolder) {
            c0606m.f3013b = null;
        } else {
            if (c0606m.f3012a != viewHolder) {
                return false;
            }
            c0606m.f3012a = null;
        }
        View view = viewHolder.f2861a;
        View view2 = viewHolder.f2861a;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        m1931c(viewHolder);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final void m2020l(RecyclerView.ViewHolder viewHolder) {
        if (f3026r == null) {
            f3026r = new ValueAnimator().getInterpolator();
        }
        viewHolder.f2861a.animate().setInterpolator(f3026r);
        mo1932d(viewHolder);
    }
}
