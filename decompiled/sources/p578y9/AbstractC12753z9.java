package p578y9;

import java.util.List;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: y9.z9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12753z9 {
    /* JADX INFO: renamed from: a */
    public static final void m22253a(int i11, List list) {
        int size = list.size();
        if (i11 < 0 || i11 >= size) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14167k("Index ", " is out of bounds. The list has ", " elements.", i11, size));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m22254b(int i11, int i12, List list) {
        int size = list.size();
        if (i11 > i12) {
            throw new IllegalArgumentException(AbstractC6317a.m14167k("Indices are out of order. fromIndex (", ") is greater than toIndex (", ").", i11, i12));
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException(AbstractC8471a.m17546g(i11, "fromIndex (", ") is less than 0."));
        }
        if (i12 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i12 + ") is more than than the list size (" + size + ')');
    }
}
