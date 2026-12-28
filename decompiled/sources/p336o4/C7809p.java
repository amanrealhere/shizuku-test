package p336o4;

import android.util.SparseArray;

/* JADX INFO: renamed from: o4.p */
/* JADX INFO: loaded from: classes.dex */
public final class C7809p {

    /* JADX INFO: renamed from: a */
    public final SparseArray f32616a;

    /* JADX INFO: renamed from: b */
    public C7812s f32617b;

    public C7809p(int i11) {
        this.f32616a = new SparseArray(i11);
    }

    /* JADX INFO: renamed from: a */
    public final void m16543a(C7812s c7812s, int i11, int i12) {
        int iM16549a = c7812s.m16549a(i11);
        SparseArray sparseArray = this.f32616a;
        C7809p c7809p = sparseArray == null ? null : (C7809p) sparseArray.get(iM16549a);
        if (c7809p == null) {
            c7809p = new C7809p(1);
            sparseArray.put(c7812s.m16549a(i11), c7809p);
        }
        if (i12 > i11) {
            c7809p.m16543a(c7812s, i11 + 1, i12);
        } else {
            c7809p.f32617b = c7812s;
        }
    }
}
