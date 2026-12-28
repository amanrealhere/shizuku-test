package q30;

import b50.AbstractC1064d;
import c10.AbstractC1333b;

/* JADX INFO: renamed from: q30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8505c extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final byte[] f36067b;

    /* JADX INFO: renamed from: c */
    public final C8503a f36068c;

    public C8505c(C8503a c8503a, byte[] bArr) {
        super(false);
        int length = bArr.length;
        int i11 = c8503a.f36063b;
        if (length != (((((i11 * i11) * i11) * c8503a.f36064c) + 1) >>> 1) + 16) {
            throw new IllegalArgumentException("'publicKey' has invalid length");
        }
        this.f36067b = AbstractC1064d.m2647h(bArr);
        this.f36068c = c8503a;
    }
}
