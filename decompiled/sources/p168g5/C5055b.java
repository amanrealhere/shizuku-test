package p168g5;

import android.util.SparseIntArray;

/* JADX INFO: renamed from: g5.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5055b {

    /* JADX INFO: renamed from: a */
    public final C5054a f23784a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public C5055b(C5054a c5054a) {
        this.f23784a = c5054a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5055b)) {
            return false;
        }
        return this.f23784a.equals(((C5055b) obj).f23784a);
    }

    public final int hashCode() {
        return this.f23784a.hashCode();
    }

    public final String toString() {
        return this.f23784a.toString();
    }
}
