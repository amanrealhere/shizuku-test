package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.util.Set;

/* JADX INFO: renamed from: androidx.recyclerview.widget.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0595g0 {

    /* JADX INFO: renamed from: a */
    public SparseArray f2960a;

    /* JADX INFO: renamed from: b */
    public int f2961b;

    /* JADX INFO: renamed from: c */
    public Set f2962c;

    /* JADX INFO: renamed from: a */
    public final C0593f0 m1991a(int i11) {
        SparseArray sparseArray = this.f2960a;
        C0593f0 c0593f0 = (C0593f0) sparseArray.get(i11);
        if (c0593f0 != null) {
            return c0593f0;
        }
        C0593f0 c0593f1 = new C0593f0();
        sparseArray.put(i11, c0593f1);
        return c0593f1;
    }
}
