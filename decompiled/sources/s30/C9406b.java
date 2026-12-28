package s30;

import b50.AbstractC1064d;
import c10.AbstractC1333b;

/* JADX INFO: renamed from: s30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9406b extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final byte[] f38758b;

    /* JADX INFO: renamed from: c */
    public final C9405a f38759c;

    public C9406b(C9405a c9405a, byte[] bArr) {
        super(true);
        if (bArr.length != c9405a.f38757c) {
            throw new IllegalArgumentException("'privateKey' has invalid length");
        }
        this.f38758b = AbstractC1064d.m2647h(bArr);
        this.f38759c = c9405a;
    }
}
