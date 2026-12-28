package org.bouncycastle.jcajce.provider.asymmetric.x509;

import d20.InterfaceC3822b;
import f00.C4485j;
import java.security.cert.CRLException;

/* JADX INFO: loaded from: classes2.dex */
class X509CRLInternal extends X509CRLImpl {

    /* JADX INFO: renamed from: f */
    public final byte[] f33349f;

    /* JADX INFO: renamed from: s */
    public final CRLException f33350s;

    public X509CRLInternal(InterfaceC3822b interfaceC3822b, C4485j c4485j, String str, byte[] bArr, boolean z9, byte[] bArr2, CRLException cRLException) {
        super(interfaceC3822b, c4485j, str, bArr, z9);
        this.f33349f = bArr2;
        this.f33350s = cRLException;
    }

    @Override // java.security.cert.X509CRL
    public final byte[] getEncoded() throws CRLException {
        CRLException cRLException = this.f33350s;
        if (cRLException != null) {
            throw cRLException;
        }
        byte[] bArr = this.f33349f;
        if (bArr != null) {
            return bArr;
        }
        throw new CRLException();
    }
}
