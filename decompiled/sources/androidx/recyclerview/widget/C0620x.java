package androidx.recyclerview.widget;

import android.view.View;
import p044c4.InterfaceC1534e;

/* JADX INFO: renamed from: androidx.recyclerview.widget.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0620x implements InterfaceC1534e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f3076a;

    public C0620x(RecyclerView recyclerView) {
        this.f3076a = recyclerView;
    }

    @Override // p044c4.InterfaceC1534e
    /* JADX INFO: renamed from: a */
    public final boolean mo2039a() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.f3076a;
        AbstractC0589d0 abstractC0589d0 = recyclerView.f2794j2;
        if (abstractC0589d0 == null) {
            return false;
        }
        return ((abstractC0589d0 instanceof LinearLayoutManager) || (abstractC0589d0 instanceof StaggeredGridLayoutManager)) && (adapter = recyclerView.getAdapter()) != null && adapter.getItemCount() > 1;
    }

    @Override // p044c4.InterfaceC1534e
    /* JADX INFO: renamed from: b */
    public final int mo2040b() {
        return this.f3076a.computeVerticalScrollRange();
    }

    @Override // p044c4.InterfaceC1534e
    /* JADX INFO: renamed from: e */
    public final float mo2041e() {
        int itemCount;
        AbstractC0589d0 layoutManager;
        View viewMo1751r;
        RecyclerView recyclerView = this.f3076a;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter == null || (itemCount = adapter.getItemCount() - 1) < 0 || (layoutManager = recyclerView.getLayoutManager()) == null || (viewMo1751r = layoutManager.mo1751r(itemCount)) == null) {
            return -1.0f;
        }
        int height = recyclerView.getHeight();
        int iM1952G = AbstractC0589d0.m1952G(viewMo1751r);
        int iM1947A = AbstractC0589d0.m1947A(viewMo1751r);
        for (int i11 = 0; i11 < layoutManager.m1987w(); i11++) {
            View viewM1985v = layoutManager.m1985v(i11);
            if (viewM1985v != null) {
                iM1947A = Math.max(iM1947A, AbstractC0589d0.m1947A(viewM1985v));
            }
        }
        int iMax = Math.max(recyclerView.getPaddingBottom(), 0);
        int iMax2 = Math.max(Math.min(iM1947A + iMax, height) - (iMax > 0 ? Math.max(iM1947A, 0) : iM1952G), 0);
        if (iMax <= 0) {
            iMax = iM1947A - iM1952G;
        }
        if (iMax2 <= 0 || iMax <= 0) {
            return -1.0f;
        }
        return iMax2 / iMax;
    }

    @Override // p044c4.InterfaceC1534e
    /* JADX INFO: renamed from: f */
    public final int mo2042f() {
        return this.f3076a.computeVerticalScrollExtent();
    }

    @Override // p044c4.InterfaceC1534e
    /* JADX INFO: renamed from: q */
    public final int mo2043q() {
        return this.f3076a.computeVerticalScrollOffset();
    }
}
