package androidx.recyclerview.widget;

import androidx.collection.LongSparseArray;
import p367p5.C8168w0;
import p600z.C12938f0;

/* JADX INFO: renamed from: androidx.recyclerview.widget.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0611o0 {

    /* JADX INFO: renamed from: a */
    public final C12938f0 f3041a = new C12938f0(0);

    /* JADX INFO: renamed from: b */
    public final LongSparseArray f3042b = new LongSparseArray();

    /* JADX INFO: renamed from: a */
    public final void m2021a(RecyclerView.ViewHolder viewHolder, C0583a0 c0583a0) {
        C12938f0 c12938f0 = this.f3041a;
        C8168w0 c8168w0M17296a = (C8168w0) c12938f0.get(viewHolder);
        if (c8168w0M17296a == null) {
            c8168w0M17296a = C8168w0.m17296a();
            c12938f0.put(viewHolder, c8168w0M17296a);
        }
        c8168w0M17296a.f34539c = c0583a0;
        c8168w0M17296a.f34537a |= 8;
    }

    /* JADX INFO: renamed from: b */
    public final C0583a0 m2022b(RecyclerView.ViewHolder viewHolder, int i11) {
        C8168w0 c8168w0;
        C0583a0 c0583a0;
        C12938f0 c12938f0 = this.f3041a;
        int iM22430d = c12938f0.m22430d(viewHolder);
        if (iM22430d >= 0 && (c8168w0 = (C8168w0) c12938f0.m22435i(iM22430d)) != null) {
            int i12 = c8168w0.f34537a;
            if ((i12 & i11) != 0) {
                int i13 = i12 & (~i11);
                c8168w0.f34537a = i13;
                if (i11 == 4) {
                    c0583a0 = c8168w0.f34538b;
                } else {
                    if (i11 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    c0583a0 = c8168w0.f34539c;
                }
                if ((i13 & 12) == 0) {
                    c12938f0.m22433g(iM22430d);
                    c8168w0.f34537a = 0;
                    c8168w0.f34538b = null;
                    c8168w0.f34539c = null;
                    C8168w0.f34536d.mo254c(c8168w0);
                }
                return c0583a0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m2023c(RecyclerView.ViewHolder viewHolder) {
        C8168w0 c8168w0 = (C8168w0) this.f3041a.get(viewHolder);
        if (c8168w0 == null) {
            return;
        }
        c8168w0.f34537a &= -2;
    }

    /* JADX INFO: renamed from: d */
    public final void m2024d(RecyclerView.ViewHolder viewHolder) {
        LongSparseArray longSparseArray = this.f3042b;
        for (int size = longSparseArray.size() - 1; size >= 0; size--) {
            if (viewHolder == longSparseArray.valueAt(size)) {
                longSparseArray.removeAt(size);
                break;
            }
        }
        C8168w0 c8168w0 = (C8168w0) this.f3041a.remove(viewHolder);
        if (c8168w0 != null) {
            c8168w0.f34537a = 0;
            c8168w0.f34538b = null;
            c8168w0.f34539c = null;
            C8168w0.f34536d.mo254c(c8168w0);
        }
    }
}
