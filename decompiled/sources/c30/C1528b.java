package c30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: c30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C1528b extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f6229c;

    public C1528b(C1527a c1527a, byte[] bArr) {
        super(c1527a);
        if (bArr.length != c1527a.f6228c) {
            throw new IllegalArgumentException("'sk' has invalid length");
        }
        this.f6229c = AbstractC1064d.m2647h(bArr);
    }
}
