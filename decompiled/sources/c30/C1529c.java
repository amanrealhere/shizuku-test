package c30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: c30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C1529c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f6230c;

    public C1529c(C1527a c1527a, byte[] bArr) {
        super(c1527a);
        if (bArr.length != c1527a.f6227b) {
            throw new IllegalArgumentException("'pk' has invalid length");
        }
        this.f6230c = AbstractC1064d.m2647h(bArr);
    }
}
