package j30;

import a30.AbstractC0084a;
import a50.AbstractC0117d;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: j30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6037b extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f26980c;

    public C6037b(C6036a c6036a, byte[] bArr) {
        super((Object) c6036a, true);
        int length = bArr.length;
        AbstractC0117d abstractC0117d = c6036a.f26979a;
        int i11 = abstractC0117d.f303a;
        if (length != ((((i11 - 1) * abstractC0117d.f304b) + 7) / 8) + (((i11 + 3) / 5) * 2) + 32) {
            throw new IllegalArgumentException("'key' has invalid length");
        }
        this.f26980c = AbstractC1064d.m2647h(bArr);
    }
}
