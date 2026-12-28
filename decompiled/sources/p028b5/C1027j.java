package p028b5;

import android.util.SparseBooleanArray;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1027j {

    /* JADX INFO: renamed from: a */
    public final SparseBooleanArray f4486a;

    public C1027j(SparseBooleanArray sparseBooleanArray) {
        this.f4486a = sparseBooleanArray;
    }

    /* JADX INFO: renamed from: a */
    public final int m2583a(int i11) {
        SparseBooleanArray sparseBooleanArray = this.f4486a;
        int size = sparseBooleanArray.size();
        if (i11 < 0 || i11 >= size) {
            throw new IndexOutOfBoundsException();
        }
        return sparseBooleanArray.keyAt(i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1027j)) {
            return false;
        }
        C1027j c1027j = (C1027j) obj;
        SparseBooleanArray sparseBooleanArray = c1027j.f4486a;
        int i11 = AbstractC3933g.f20530a;
        SparseBooleanArray sparseBooleanArray2 = this.f4486a;
        if (i11 >= 24) {
            return sparseBooleanArray2.equals(sparseBooleanArray);
        }
        if (sparseBooleanArray2.size() != sparseBooleanArray.size()) {
            return false;
        }
        for (int i12 = 0; i12 < sparseBooleanArray2.size(); i12++) {
            if (m2583a(i12) != c1027j.m2583a(i12)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i11 = AbstractC3933g.f20530a;
        SparseBooleanArray sparseBooleanArray = this.f4486a;
        if (i11 >= 24) {
            return sparseBooleanArray.hashCode();
        }
        int size = sparseBooleanArray.size();
        for (int i12 = 0; i12 < sparseBooleanArray.size(); i12++) {
            size = (size * 31) + m2583a(i12);
        }
        return size;
    }
}
