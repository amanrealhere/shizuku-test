package a30;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: a30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C0086c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f230c;

    public C0086c(C0085b c0085b, byte[] bArr) {
        super((Object) c0085b, true);
        if (bArr.length != c0085b.f229f) {
            throw new IllegalArgumentException("'seed_sk' has invalid length");
        }
        this.f230c = AbstractC1064d.m2647h(bArr);
    }
}
