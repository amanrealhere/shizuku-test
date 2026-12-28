package p342oc;

import p392qc.AbstractC8564e;

/* JADX INFO: renamed from: oc.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7854b extends AbstractC8564e implements Comparable {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C7854b c7854b) {
        int length = this.f36185b.length;
        int length2 = c7854b.f36185b.length;
        int i11 = length < length2 ? length : length2;
        for (int i12 = 0; i12 < i11; i12++) {
            int iCompareTo = ((AbstractC7853a) m17672d(i12)).compareTo((AbstractC7853a) c7854b.m17672d(i12));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        if (length < length2) {
            return -1;
        }
        return length > length2 ? 1 : 0;
    }
}
