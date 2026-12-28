package org.bouncycastle.jcajce.provider.asymmetric.x509;

import d20.InterfaceC3822b;
import f00.C4475e;
import f00.C4483i;
import java.security.cert.CertificateEncodingException;

/* JADX INFO: loaded from: classes2.dex */
class X509CertificateInternal extends X509CertificateImpl {

    /* JADX INFO: renamed from: H */
    public final CertificateEncodingException f33365H;

    /* JADX INFO: renamed from: s */
    public final byte[] f33366s;

    public X509CertificateInternal(InterfaceC3822b interfaceC3822b, C4483i c4483i, C4475e c4475e, boolean[] zArr, String str, byte[] bArr, byte[] bArr2, CertificateEncodingException certificateEncodingException) {
        super(interfaceC3822b, c4483i, c4475e, zArr, str, bArr);
        this.f33366s = bArr2;
        this.f33365H = certificateEncodingException;
    }

    @Override // java.security.cert.Certificate
    public final byte[] getEncoded() throws CertificateEncodingException {
        CertificateEncodingException certificateEncodingException = this.f33365H;
        if (certificateEncodingException != null) {
            throw certificateEncodingException;
        }
        byte[] bArr = this.f33366s;
        if (bArr != null) {
            return bArr;
        }
        throw new CertificateEncodingException();
    }
}
