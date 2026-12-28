package p522w9;

import p206i0.C5558h;
import p474u9.AbstractC10177l0;
import p492v0.C10629d;

/* JADX INFO: renamed from: w9.b2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10971b2 {
    /* JADX INFO: renamed from: a */
    public static final int m20338a(int i11, C10629d c10629d) {
        int i12 = c10629d.f42457c - 1;
        int i13 = 0;
        while (i13 < i12) {
            int iM19435a = AbstractC10177l0.m19435a(i12, i13, 2, i13);
            Object[] objArr = c10629d.f42455a;
            int i14 = ((C5558h) objArr[iM19435a]).f25460a;
            if (i14 != i11) {
                if (i14 < i11) {
                    i13 = iM19435a + 1;
                    if (i11 < ((C5558h) objArr[i13]).f25460a) {
                    }
                } else {
                    i12 = iM19435a - 1;
                }
            }
            return iM19435a;
        }
        return i13;
    }
}
