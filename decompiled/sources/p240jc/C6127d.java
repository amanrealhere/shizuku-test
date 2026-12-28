package p240jc;

import p392qc.AbstractC8564e;

/* JADX INFO: renamed from: jc.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6127d extends AbstractC8564e implements Comparable {

    /* JADX INFO: renamed from: c */
    public static final C6127d f27245c = new C6127d(0);

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C6127d c6127d = (C6127d) obj;
        if (this != c6127d) {
            int length = this.f36185b.length;
            int length2 = c6127d.f36185b.length;
            int iMin = Math.min(length, length2);
            for (int i11 = 0; i11 < iMin; i11++) {
                int iCompareTo = ((C6126c) m17672d(i11)).compareTo((C6126c) c6127d.m17672d(i11));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            if (length < length2) {
                return -1;
            }
            if (length > length2) {
                return 1;
            }
        }
        return 0;
    }
}
