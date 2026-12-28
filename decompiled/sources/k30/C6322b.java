package k30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: k30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6322b extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f27942c;

    public C6322b(C6321a c6321a, byte[] bArr) {
        super((Object) c6321a, true);
        if (bArr.length != c6321a.f27941b) {
            throw new IllegalArgumentException("'sk' has invalid length");
        }
        this.f27942c = AbstractC1064d.m2647h(bArr);
    }
}
