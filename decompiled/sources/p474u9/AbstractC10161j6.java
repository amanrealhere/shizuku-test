package p474u9;

import d30.C3850e;
import d30.C3854i;
import d30.C3857l;

/* JADX INFO: renamed from: u9.j6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10161j6 {
    /* JADX INFO: renamed from: a */
    public static C3854i m19413a(C3857l c3857l, C3850e c3850e, int i11, byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr2.length >= c3857l.f20418b) {
            return new C3854i(c3857l, c3850e, i11, bArr, 1 << c3857l.f20419c, bArr2);
        }
        throw new IllegalArgumentException("root seed is less than " + c3857l.f20418b);
    }
}
