package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0433d1 implements InterfaceC0429c1 {

    /* JADX INFO: renamed from: a */
    public final int f1843a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC0441f1 f1844b;

    public C0433d1(AbstractC0441f1 abstractC0441f1, int i11) {
        this.f1844b = abstractC0441f1;
        this.f1843a = i11;
    }

    @Override // androidx.fragment.app.InterfaceC0429c1
    /* JADX INFO: renamed from: a */
    public final boolean mo1249a(ArrayList arrayList, ArrayList arrayList2) {
        AbstractC0441f1 abstractC0441f1 = this.f1844b;
        Fragment fragment = abstractC0441f1.f1895z;
        int i11 = this.f1843a;
        if (fragment == null || i11 >= 0 || !fragment.getChildFragmentManager().m1292Q(-1, 0)) {
            return abstractC0441f1.m1293R(arrayList, arrayList2, i11, 1);
        }
        return false;
    }
}
