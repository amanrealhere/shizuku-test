package p578y9;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: y9.z0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12744z0 {
    /* JADX INFO: renamed from: a */
    public static void m22252a(int i11, Object[] objArr) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (objArr[i12] == null) {
                throw new NullPointerException(AbstractC8471a.m17545f(i12, "at index "));
            }
        }
    }
}
