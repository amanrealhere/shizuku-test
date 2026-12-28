package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import bz.C1227a;
import java.util.ArrayList;
import p257k3.AbstractC6317a;
import p416r6.C8902h;

/* JADX INFO: renamed from: androidx.recyclerview.widget.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0588d {

    /* JADX INFO: renamed from: a */
    public final C0617u f2924a;

    /* JADX INFO: renamed from: e */
    public View f2928e;

    /* JADX INFO: renamed from: d */
    public int f2927d = 0;

    /* JADX INFO: renamed from: b */
    public final C1227a f2925b = new C1227a();

    /* JADX INFO: renamed from: c */
    public final ArrayList f2926c = new ArrayList();

    public C0588d(C0617u c0617u) {
        this.f2924a = c0617u;
    }

    /* JADX INFO: renamed from: a */
    public final void m1936a(View view, int i11, boolean z9) {
        RecyclerView recyclerView = this.f2924a.f3073a;
        int childCount = i11 < 0 ? recyclerView.getChildCount() : m1941f(i11);
        this.f2925b.m2956e(childCount, z9);
        if (z9) {
            m1944i(view);
        }
        recyclerView.addView(view, childCount);
        RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(view);
        RecyclerView.Adapter adapter = recyclerView.f2790i2;
        if (adapter != null && viewHolderM1758Z != null) {
            adapter.onViewAttachedToWindow(viewHolderM1758Z);
        }
        ArrayList arrayList = recyclerView.f2854y2;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((C8902h) recyclerView.f2854y2.get(size)).getClass();
                C0591e0 c0591e0 = (C0591e0) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) c0591e0).width != -1 || ((ViewGroup.MarginLayoutParams) c0591e0).height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1937b(View view, int i11, ViewGroup.LayoutParams layoutParams, boolean z9) {
        RecyclerView recyclerView = this.f2924a.f3073a;
        int childCount = i11 < 0 ? recyclerView.getChildCount() : m1941f(i11);
        this.f2925b.m2956e(childCount, z9);
        if (z9) {
            m1944i(view);
        }
        RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(view);
        if (viewHolderM1758Z != null) {
            if (!viewHolderM1758Z.m1874j() && !viewHolderM1758Z.m1879o()) {
                StringBuilder sb2 = new StringBuilder("Called attach on a child which is not detached: ");
                sb2.append(viewHolderM1758Z);
                throw new IllegalArgumentException(AbstractC6317a.m14165i(recyclerView, sb2));
            }
            if (RecyclerView.f2674y5) {
                Log.d("SeslRecyclerView", "reAttach " + viewHolderM1758Z);
            }
            viewHolderM1758Z.f2870j &= -257;
        } else if (RecyclerView.f2673x5) {
            StringBuilder sb3 = new StringBuilder("No ViewHolder found for child: ");
            sb3.append(view);
            sb3.append(", index: ");
            sb3.append(childCount);
            throw new IllegalArgumentException(AbstractC6317a.m14165i(recyclerView, sb3));
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    /* JADX INFO: renamed from: c */
    public final void m1938c(int i11) {
        int iM1941f = m1941f(i11);
        this.f2925b.m2958g(iM1941f);
        RecyclerView recyclerView = this.f2924a.f3073a;
        View childAt = recyclerView.getChildAt(iM1941f);
        if (childAt != null) {
            RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(childAt);
            if (viewHolderM1758Z != null) {
                if (viewHolderM1758Z.m1874j() && !viewHolderM1758Z.m1879o()) {
                    StringBuilder sb2 = new StringBuilder("called detach on an already detached child ");
                    sb2.append(viewHolderM1758Z);
                    throw new IllegalArgumentException(AbstractC6317a.m14165i(recyclerView, sb2));
                }
                if (RecyclerView.f2674y5) {
                    Log.d("SeslRecyclerView", "tmpDetach " + viewHolderM1758Z);
                }
                viewHolderM1758Z.m1865a(256);
            }
        } else if (RecyclerView.f2673x5) {
            StringBuilder sb3 = new StringBuilder("No view at offset ");
            sb3.append(iM1941f);
            throw new IllegalArgumentException(AbstractC6317a.m14165i(recyclerView, sb3));
        }
        recyclerView.detachViewFromParent(iM1941f);
    }

    /* JADX INFO: renamed from: d */
    public final View m1939d(int i11) {
        return this.f2924a.f3073a.getChildAt(m1941f(i11));
    }

    /* JADX INFO: renamed from: e */
    public final int m1940e() {
        return this.f2924a.f3073a.getChildCount() - this.f2926c.size();
    }

    /* JADX INFO: renamed from: f */
    public final int m1941f(int i11) {
        if (i11 < 0) {
            return -1;
        }
        int childCount = this.f2924a.f3073a.getChildCount();
        int i12 = i11;
        while (i12 < childCount) {
            C1227a c1227a = this.f2925b;
            int iM2953b = i11 - (i12 - c1227a.m2953b(i12));
            if (iM2953b == 0) {
                while (c1227a.m2955d(i12)) {
                    i12++;
                }
                return i12;
            }
            i12 += iM2953b;
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public final View m1942g(int i11) {
        return this.f2924a.f3073a.getChildAt(i11);
    }

    /* JADX INFO: renamed from: h */
    public final int m1943h() {
        return this.f2924a.f3073a.getChildCount();
    }

    /* JADX INFO: renamed from: i */
    public final void m1944i(View view) {
        this.f2926c.add(view);
        RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(view);
        if (viewHolderM1758Z != null) {
            View view2 = viewHolderM1758Z.f2861a;
            RecyclerView recyclerView = this.f2924a.f3073a;
            int i11 = viewHolderM1758Z.f2877q;
            if (i11 != -1) {
                viewHolderM1758Z.f2876p = i11;
            } else {
                viewHolderM1758Z.f2876p = view2.getImportantForAccessibility();
            }
            if (!recyclerView.m1812f0()) {
                view2.setImportantForAccessibility(4);
            } else {
                viewHolderM1758Z.f2877q = 4;
                recyclerView.f2801k5.add(viewHolderM1758Z);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m1945j(int i11) {
        C0617u c0617u = this.f2924a;
        int i12 = this.f2927d;
        if (i12 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i12 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            int iM1941f = m1941f(i11);
            View childAt = c0617u.f3073a.getChildAt(iM1941f);
            if (childAt != null) {
                this.f2927d = 1;
                this.f2928e = childAt;
                if (this.f2925b.m2958g(iM1941f)) {
                    m1946k(childAt);
                }
                c0617u.m2033a(iM1941f);
            }
        } finally {
            this.f2927d = 0;
            this.f2928e = null;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1946k(View view) {
        RecyclerView.ViewHolder viewHolderM1758Z;
        if (!this.f2926c.remove(view) || (viewHolderM1758Z = RecyclerView.m1758Z(view)) == null) {
            return;
        }
        RecyclerView recyclerView = this.f2924a.f3073a;
        int i11 = viewHolderM1758Z.f2876p;
        if (recyclerView.m1812f0()) {
            viewHolderM1758Z.f2877q = i11;
            recyclerView.f2801k5.add(viewHolderM1758Z);
        } else {
            viewHolderM1758Z.f2861a.setImportantForAccessibility(i11);
        }
        viewHolderM1758Z.f2876p = 0;
    }

    public final String toString() {
        return this.f2925b.toString() + ", hidden list:" + this.f2926c.size();
    }
}
