package a30;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: a30.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C0087d extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f231c;

    public C0087d(C0085b c0085b, byte[] bArr) {
        super((Object) c0085b, false);
        if (bArr.length != c0085b.f228e) {
            throw new IllegalArgumentException("'p' has invalid length");
        }
        this.f231c = AbstractC1064d.m2647h(bArr);
    }
}
