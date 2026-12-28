package t30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: t30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9714c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f40099c;

    public C9714c(C9712a c9712a, byte[] bArr) {
        int iM18995a;
        super((Object) c9712a, false);
        int length = bArr.length;
        int i11 = c9712a.f40097e;
        int i12 = c9712a.f40096d;
        int i13 = c9712a.f40095c;
        if (i11 != 0) {
            iM18995a = ((((i13 + 1) * i13) / 2) * c9712a.m18995a(i13)) + 16;
        } else {
            iM18995a = ((((i13 + 1) * i13) / 2) * c9712a.m18995a(i13)) + (c9712a.m18995a(i13) * i12 * i13) + ((((i12 + 1) * i12) / 2) * c9712a.m18995a(i13));
        }
        if (length != iM18995a) {
            throw new IllegalArgumentException("public key encoding wrong length for ".concat(c9712a.f40093a));
        }
        this.f40099c = AbstractC1064d.m2647h(bArr);
    }
}
