package org.bouncycastle.jcajce.provider.digest;

import h00.InterfaceC5263v;
import java.security.DigestException;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class BCMessageDigest extends MessageDigest {

    /* JADX INFO: renamed from: a */
    public InterfaceC5263v f33380a;

    /* JADX INFO: renamed from: b */
    public final int f33381b;

    public BCMessageDigest(InterfaceC5263v interfaceC5263v) {
        super(interfaceC5263v.mo11224b());
        this.f33380a = interfaceC5263v;
        this.f33381b = interfaceC5263v.mo11228i();
    }

    @Override // java.security.MessageDigestSpi
    public final int engineDigest(byte[] bArr, int i11, int i12) throws DigestException {
        int i13 = this.f33381b;
        if (i12 < i13) {
            throw new DigestException("partial digests not returned");
        }
        if (bArr.length - i11 < i13) {
            throw new DigestException("insufficient space in the output buffer to store the digest");
        }
        this.f33380a.mo11225c(i11, bArr);
        return i13;
    }

    @Override // java.security.MessageDigestSpi
    public final int engineGetDigestLength() {
        return this.f33381b;
    }

    @Override // java.security.MessageDigestSpi
    public final void engineReset() {
        this.f33380a.reset();
    }

    @Override // java.security.MessageDigestSpi
    public final void engineUpdate(byte b9) {
        this.f33380a.mo11226d(b9);
    }

    @Override // java.security.MessageDigestSpi
    public final byte[] engineDigest() {
        byte[] bArr = new byte[this.f33381b];
        this.f33380a.mo11225c(0, bArr);
        return bArr;
    }

    @Override // java.security.MessageDigestSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33380a.mo11227e(i11, i12, bArr);
    }
}
