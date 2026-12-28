package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p367p5.RunnableC8169x;

/* JADX INFO: renamed from: androidx.recyclerview.widget.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0601j0 extends RecyclerView.AdapterDataObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f2982a;

    public C0601j0(RecyclerView recyclerView) {
        this.f2982a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    /* JADX INFO: renamed from: a */
    public final void mo1858a() {
        RecyclerView recyclerView = this.f2982a;
        recyclerView.m1823l(null);
        recyclerView.f2760a3.f2992f = true;
        recyclerView.m1840u0(true);
        if (!recyclerView.f2779f.m1918g()) {
            recyclerView.requestLayout();
        }
        recyclerView.getClass();
        recyclerView.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    /* JADX INFO: renamed from: c */
    public final void mo1860c(int i11, int i12, Object obj) {
        RecyclerView recyclerView = this.f2982a;
        recyclerView.m1823l(null);
        C0582a c0582a = recyclerView.f2779f;
        ArrayList arrayList = c0582a.f2904b;
        if (i12 < 1) {
            return;
        }
        arrayList.add(c0582a.m1919h(obj, 4, i11, i12));
        c0582a.f2908f |= 4;
        if (arrayList.size() == 1) {
            m2006h();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    /* JADX INFO: renamed from: d */
    public final void mo1861d(int i11, int i12) {
        RecyclerView recyclerView = this.f2982a;
        recyclerView.m1823l(null);
        C0582a c0582a = recyclerView.f2779f;
        ArrayList arrayList = c0582a.f2904b;
        if (i12 < 1) {
            return;
        }
        arrayList.add(c0582a.m1919h(null, 1, i11, i12));
        c0582a.f2908f |= 1;
        if (arrayList.size() == 1) {
            m2006h();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    /* JADX INFO: renamed from: e */
    public final void mo1862e(int i11, int i12) {
        RecyclerView recyclerView = this.f2982a;
        recyclerView.m1823l(null);
        C0582a c0582a = recyclerView.f2779f;
        ArrayList arrayList = c0582a.f2904b;
        if (i11 == i12) {
            return;
        }
        arrayList.add(c0582a.m1919h(null, 8, i11, i12));
        c0582a.f2908f |= 8;
        if (arrayList.size() == 1) {
            m2006h();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    /* JADX INFO: renamed from: f */
    public final void mo1863f(int i11, int i12) {
        RecyclerView recyclerView = this.f2982a;
        recyclerView.m1823l(null);
        C0582a c0582a = recyclerView.f2779f;
        ArrayList arrayList = c0582a.f2904b;
        if (i12 < 1) {
            return;
        }
        arrayList.add(c0582a.m1919h(null, 2, i11, i12));
        c0582a.f2908f |= 2;
        if (arrayList.size() == 1) {
            m2006h();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    /* JADX INFO: renamed from: g */
    public final void mo1864g() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.f2982a;
        if (recyclerView.f2775e == null || (adapter = recyclerView.f2790i2) == null || !adapter.canRestoreState()) {
            return;
        }
        recyclerView.requestLayout();
    }

    /* JADX INFO: renamed from: h */
    public final void m2006h() {
        RecyclerView recyclerView = this.f2982a;
        if (!recyclerView.f2818p2 || !recyclerView.f2814o2) {
            recyclerView.f2847w2 = true;
            recyclerView.requestLayout();
        } else {
            RunnableC8169x runnableC8169x = recyclerView.f2714M;
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            recyclerView.postOnAnimation(runnableC8169x);
        }
    }
}
