package h30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: h30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5308c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f24616c;

    public C5308c(C5306a c5306a, byte[] bArr) {
        super((Object) c5306a, false);
        if (bArr.length == c5306a.m12761a()) {
            this.f24616c = AbstractC1064d.m2647h(bArr);
            return;
        }
        throw new IllegalArgumentException("public key length wrong for " + c5306a.f24609a + ": expected " + c5306a.m12761a() + " bytes, got " + bArr.length);
    }
}
