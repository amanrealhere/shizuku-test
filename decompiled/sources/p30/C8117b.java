package p30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import c10.C1383r1;

/* JADX INFO: renamed from: p30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8117b extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final C1383r1 f34364c;

    /* JADX INFO: renamed from: d */
    public final C1383r1 f34365d;

    public C8117b(C8116a c8116a, byte[] bArr) {
        super((Object) c8116a, true);
        int iM12096b = c8116a.f34363a.m12096b();
        int i11 = iM12096b * 4;
        if (bArr.length != i11) {
            throw new IllegalArgumentException("private key encoding does not match parameters");
        }
        int i12 = iM12096b * 2;
        this.f34364c = new C1383r1(5, AbstractC1064d.m2659t(0, iM12096b, bArr), AbstractC1064d.m2659t(iM12096b, i12, bArr));
        int i13 = iM12096b * 3;
        this.f34365d = new C1383r1(4, AbstractC1064d.m2659t(i12, i13, bArr), AbstractC1064d.m2659t(i13, i11, bArr));
    }
}
