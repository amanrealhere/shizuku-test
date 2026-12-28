package za;

import android.graphics.Rect;
import android.view.View;
import androidx.core.widget.InterfaceC0322j0;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import p334o2.C7783n;
import p367p5.C8141j;
import p453t3.EnumC9711a;
import p458ta.InterfaceC9782a;
import p474u9.AbstractC10177l0;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11807m9;
import p546xa.C12004u;

/* JADX INFO: renamed from: za.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13072c implements InterfaceC13073d, InterfaceC9782a {

    /* JADX INFO: renamed from: a */
    public final WeakReference f48244a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f48245b;

    /* JADX INFO: renamed from: c */
    public boolean f48246c;

    /* JADX INFO: renamed from: d */
    public final C8141j f48247d;

    public C13072c(RecyclerView view) {
        AbstractC6405j.m14278f(view, "view");
        this.f48244a = new WeakReference(view);
        this.f48245b = new ArrayList();
        C8141j c8141j = new C8141j(1, this);
        this.f48247d = c8141j;
        C7783n c7783n = new C7783n(this);
        AbstractC10659a.m20000a(this, "init " + this + ", view=" + view);
        view.m1817i(c8141j);
        view.f2815o3 = c7783n;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01af  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:78:0x0225  */
    /* JADX WARN: Code duplicated, block: B:84:0x0239  */
    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: a */
    public final boolean mo22259a(int i11, int i12, int i13, int i14) {
        boolean z9;
        boolean z11;
        int i15;
        RecyclerView recyclerView = (RecyclerView) this.f48244a.get();
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            if (childCount <= 0) {
                m22557e("no attached children");
            } else {
                if (recyclerView.getHeight() < i11) {
                    m22557e("rvHeight=" + recyclerView.getHeight() + " < availHeight=" + i11);
                } else {
                    AbstractC0589d0 layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager != null) {
                        int iM1987w = layoutManager.m1987w();
                        RecyclerView.Adapter adapter = recyclerView.getAdapter();
                        int itemCount = adapter != null ? adapter.getItemCount() : iM1987w;
                        if (iM1987w <= 0) {
                            m22557e("no laid out items, lmChildCount=" + iM1987w + ", itemCount=" + itemCount);
                        } else {
                            int i16 = iM1987w - 1;
                            View viewMo1751r = layoutManager.mo1751r(i16);
                            EnumC9711a enumC9711a = EnumC9711a.FLOATING_LAYOUT;
                            if (AbstractC11807m9.m21113a(enumC9711a)) {
                                StringBuilder sb2 = new StringBuilder("[");
                                StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "isInScreen props: rvHeight=");
                                sbM19446l.append(recyclerView.getHeight());
                                sbM19446l.append(", rvChildCount=");
                                sbM19446l.append(childCount);
                                sbM19446l.append(", lmChildCount=");
                                AbstractC6317a.m14178v(sbM19446l, iM1987w, ", itemCount=", itemCount, ", lastViewPosition=");
                                sbM19446l.append(viewMo1751r != null ? Integer.valueOf(RecyclerView.m1756W(viewMo1751r)) : null);
                                sb2.append(sbM19446l.toString());
                                AbstractC10659a.m20000a(this, sb2.toString());
                            }
                            if (viewMo1751r == null) {
                                m22557e("lastView(position=" + i16 + ") not found");
                            } else {
                                boolean zM1974T = layoutManager.m1974T(viewMo1751r, true);
                                boolean z12 = layoutManager.f2943o == 0;
                                Rect rectSeslGetAvailableBounds = recyclerView.seslGetAvailableBounds();
                                int i17 = rectSeslGetAvailableBounds != null ? rectSeslGetAvailableBounds.bottom : 0;
                                if (AbstractC11807m9.m21113a(enumC9711a)) {
                                    StringBuilder sb3 = new StringBuilder("[");
                                    StringBuilder sbM19446l2 = AbstractC10177l0.m19446l(enumC9711a, sb3, "] ", "isInScreen last view: top=");
                                    sbM19446l2.append(viewMo1751r.getTop());
                                    sbM19446l2.append(", bottom=");
                                    sbM19446l2.append(viewMo1751r.getBottom());
                                    sbM19446l2.append(", isEmptyView=");
                                    sbM19446l2.append(InterfaceC13073d.m22558t(viewMo1751r));
                                    sbM19446l2.append(", completelyVisible=");
                                    sbM19446l2.append(zM1974T);
                                    sbM19446l2.append(", shouldCheckYPosition=");
                                    sbM19446l2.append(z12);
                                    sbM19446l2.append(", availBottom=");
                                    sbM19446l2.append(i17);
                                    sbM19446l2.append(", layoutManager=");
                                    sbM19446l2.append(layoutManager.getClass().getSimpleName());
                                    sbM19446l2.append(", lmHeight=");
                                    sbM19446l2.append(layoutManager.f2943o);
                                    sb3.append(sbM19446l2.toString());
                                    AbstractC10659a.m20000a(this, sb3.toString());
                                }
                                if (layoutManager instanceof StaggeredGridLayoutManager) {
                                    StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                                    int i18 = i17 + i13;
                                    int childCount2 = recyclerView.getChildCount();
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < childCount2) {
                                            View childAt = recyclerView.getChildAt(i19);
                                            if (z12 || staggeredGridLayoutManager.m1974T(childAt, true)) {
                                                AbstractC6405j.m14275c(childAt);
                                                if (InterfaceC13073d.m22558t(childAt)) {
                                                    if (childAt.getTop() <= i18) {
                                                        i19++;
                                                    }
                                                } else if (childAt.getBottom() <= i18) {
                                                    i19++;
                                                }
                                            }
                                            m22557e("staggered children are not all in screen");
                                        } else {
                                            if (!InterfaceC13073d.m22558t(viewMo1751r)) {
                                                if (!zM1974T || z12) {
                                                    i15 = i17 + i13;
                                                    if (recyclerView.canScrollVertically(-1) && viewMo1751r.getBottom() > i15 && ((recyclerView.getMeasuredHeight() - i14) - i17) - i12 == 0) {
                                                        m22557e("empty view bottom=" + viewMo1751r.getBottom() + " > bottomLimit=" + i15 + ", no floating bottom");
                                                    } else {
                                                        z9 = viewMo1751r.getTop() <= i15;
                                                        m22557e("empty view top=" + viewMo1751r.getTop() + ", bottomLimit=" + i15 + ", inScreen=" + z9);
                                                        z11 = z9;
                                                    }
                                                } else {
                                                    m22557e("empty view not visible");
                                                }
                                            } else if (!zM1974T || z12) {
                                                int i21 = i17 + i13;
                                                z9 = viewMo1751r.getBottom() <= i21;
                                                m22557e("content view bottom=" + viewMo1751r.getBottom() + ", limit=" + i21 + ", inScreen=" + z9);
                                                z11 = z9;
                                            } else {
                                                m22557e("content view not visible");
                                            }
                                        }
                                    }
                                } else {
                                    if (!InterfaceC13073d.m22558t(viewMo1751r)) {
                                        if (zM1974T) {
                                        }
                                        int i22 = i17 + i13;
                                        if (viewMo1751r.getBottom() <= i22) {
                                        }
                                        m22557e("content view bottom=" + viewMo1751r.getBottom() + ", limit=" + i22 + ", inScreen=" + z9);
                                        z11 = z9;
                                    } else if (zM1974T) {
                                        i15 = i17 + i13;
                                        if (recyclerView.canScrollVertically(-1)) {
                                        }
                                        if (viewMo1751r.getTop() <= i15) {
                                        }
                                        m22557e("empty view top=" + viewMo1751r.getTop() + ", bottomLimit=" + i15 + ", inScreen=" + z9);
                                        z11 = z9;
                                    } else {
                                        i15 = i17 + i13;
                                        if (recyclerView.canScrollVertically(-1)) {
                                        }
                                        if (viewMo1751r.getTop() <= i15) {
                                        }
                                        m22557e("empty view top=" + viewMo1751r.getTop() + ", bottomLimit=" + i15 + ", inScreen=" + z9);
                                        z11 = z9;
                                    }
                                }
                            }
                        }
                    }
                }
                z11 = false;
            }
            z11 = true;
        } else {
            z11 = false;
        }
        EnumC9711a enumC9711a2 = EnumC9711a.FLOATING_LAYOUT;
        if (AbstractC11807m9.m21113a(enumC9711a2)) {
            StringBuilder sb4 = new StringBuilder("[");
            sb4.append(enumC9711a2.m18994b());
            sb4.append("] ");
            sb4.append("isInScreen=" + z11 + ", availHeight=" + i11 + ", appbarOffset=" + i12 + ", appbarRange=" + i13 + ", windowInsetBottom=" + i14);
            AbstractC10659a.m20000a(this, sb4.toString());
        }
        return z11;
    }

    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: b */
    public final InterfaceC0322j0 mo22260b() {
        return (RecyclerView) this.f48244a.get();
    }

    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: c */
    public final void mo15594c(C12004u listener) {
        AbstractC6405j.m14278f(listener, "listener");
        Iterator it = this.f48245b.iterator();
        while (it.hasNext()) {
            C12004u c12004u = (C12004u) ((WeakReference) it.next()).get();
            if (c12004u == null) {
                it.remove();
            } else if (c12004u == listener) {
                it.remove();
                return;
            }
        }
    }

    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: d */
    public final void mo15595d(C12004u listener) {
        AbstractC6405j.m14278f(listener, "listener");
        ArrayList arrayList = this.f48245b;
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == listener) {
                    return;
                }
            }
        }
        arrayList.add(new WeakReference(listener));
    }

    @Override // za.InterfaceC13073d
    public final void dispose() {
        AbstractC10659a.m20000a(this, "dispose " + this);
        RecyclerView recyclerView = (RecyclerView) this.f48244a.get();
        if (recyclerView != null) {
            ArrayList arrayList = recyclerView.f2768c3;
            if (arrayList != null) {
                arrayList.remove(this.f48247d);
            }
            recyclerView.f2815o3 = null;
        }
        this.f48245b.clear();
        this.f48246c = false;
    }

    /* JADX INFO: renamed from: e */
    public final void m22557e(String str) {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_LAYOUT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("isInScreen reason: " + str);
            AbstractC10659a.m20000a(this, sb2.toString());
        }
    }

    @Override // p458ta.InterfaceC9782a
    public final String getLogTag() {
        return "FloatingRecyclerviewAdapter";
    }
}
