package t30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: t30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9713b extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f40098c;

    public C9713b(C9712a c9712a, byte[] bArr) {
        int iM18995a;
        super((Object) c9712a, true);
        if (bArr == null) {
            throw new NullPointerException("encoded cannot be null");
        }
        int length = bArr.length;
        int i11 = c9712a.f40097e;
        int i12 = c9712a.f40095c;
        int i13 = c9712a.f40096d;
        if (i11 == 2) {
            iM18995a = 32;
        } else {
            iM18995a = (c9712a.m18995a(i12) * i13 * i12) + ((((i13 + 1) * i13) / 2) * c9712a.m18995a(i12)) + (c9712a.m18995a(i13) * i12) + 32;
        }
        if (length != iM18995a) {
            throw new IllegalArgumentException("secret key encoding wrong length for ".concat(c9712a.f40093a));
        }
        this.f40098c = AbstractC1064d.m2647h(bArr);
        AbstractC1064d.m2659t(0, 32, bArr);
    }
}
