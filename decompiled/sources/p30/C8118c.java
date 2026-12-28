package p30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import c10.C1383r1;

/* JADX INFO: renamed from: p30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8118c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final C1383r1 f34366c;

    public C8118c(C8116a c8116a, byte[] bArr) {
        super((Object) c8116a, false);
        int iM12096b = c8116a.f34363a.m12096b();
        int i11 = iM12096b * 2;
        if (bArr.length != i11) {
            throw new IllegalArgumentException("public key encoding does not match parameters");
        }
        this.f34366c = new C1383r1(4, AbstractC1064d.m2659t(0, iM12096b, bArr), AbstractC1064d.m2659t(iM12096b, i11, bArr));
    }
}
