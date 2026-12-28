package e30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: e30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4173b extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f21269c;

    public C4173b(C4172a c4172a, byte[] bArr) {
        super((Object) c4172a, true);
        if (bArr.length != c4172a.f21267b) {
            throw new IllegalArgumentException("'seed_sk' has invalid length");
        }
        this.f21269c = AbstractC1064d.m2647h(bArr);
    }
}
