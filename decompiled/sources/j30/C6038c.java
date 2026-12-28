package j30;

import a30.AbstractC0084a;
import a50.AbstractC0117d;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: j30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6038c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f26981c;

    public C6038c(C6036a c6036a, byte[] bArr) {
        super((Object) c6036a, false);
        int length = bArr.length;
        AbstractC0117d abstractC0117d = c6036a.f26979a;
        if (length != (((abstractC0117d.f303a - 1) * abstractC0117d.f304b) + 7) / 8) {
            throw new IllegalArgumentException("'key' has invalid length");
        }
        this.f26981c = AbstractC1064d.m2647h(bArr);
    }
}
