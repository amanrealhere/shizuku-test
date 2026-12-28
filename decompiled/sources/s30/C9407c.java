package s30;

import b50.AbstractC1064d;
import c10.AbstractC1333b;

/* JADX INFO: renamed from: s30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9407c extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final byte[] f38760b;

    /* JADX INFO: renamed from: c */
    public final C9405a f38761c;

    public C9407c(C9405a c9405a, byte[] bArr) {
        super(false);
        if (bArr.length != c9405a.f38756b) {
            throw new IllegalArgumentException("'publicKey' has invalid length");
        }
        this.f38760b = AbstractC1064d.m2647h(bArr);
        this.f38761c = c9405a;
    }
}
