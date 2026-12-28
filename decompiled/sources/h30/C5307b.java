package h30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: h30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5307b extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f24615c;

    public C5307b(C5306a c5306a, byte[] bArr) {
        super((Object) c5306a, true);
        if (bArr == null) {
            throw new NullPointerException("encoded cannot be null");
        }
        int length = bArr.length;
        int iM12761a = c5306a.m12761a();
        int i11 = c5306a.f24611c;
        int i12 = c5306a.f24613e;
        if (length == ((i12 * i11) / 8) + iM12761a) {
            this.f24615c = AbstractC1064d.m2647h(bArr);
            return;
        }
        throw new IllegalArgumentException("private key length wrong for " + c5306a.f24609a + ": expected " + (((i12 * i11) / 8) + c5306a.m12761a()) + " bytes, got " + bArr.length);
    }
}
