package z40;

import b50.AbstractC1064d;
import c10.C1383r1;

/* JADX INFO: renamed from: z40.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12994d extends AbstractC12991a {

    /* JADX INFO: renamed from: c */
    public final C1383r1 f48047c;

    public C12994d(C12992b c12992b, byte[] bArr) {
        super(c12992b, false);
        int iM12096b = c12992b.f48044c.m12096b();
        int i11 = iM12096b * 2;
        if (bArr.length != i11) {
            throw new IllegalArgumentException("public key encoding does not match parameters");
        }
        this.f48047c = new C1383r1(6, AbstractC1064d.m2659t(0, iM12096b, bArr), AbstractC1064d.m2659t(iM12096b, i11, bArr));
    }
}
