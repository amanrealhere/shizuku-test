package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import java.io.IOException;
import java.security.SignatureException;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.C8805x0;

/* JADX INFO: loaded from: classes2.dex */
public class SignatureSpiLe extends SignatureSpi {
    /* JADX INFO: renamed from: b */
    public static void m16671b(byte[] bArr) {
        for (int i11 = 0; i11 < bArr.length / 2; i11++) {
            byte b9 = bArr[i11];
            bArr[i11] = bArr[(bArr.length - 1) - i11];
            bArr[(bArr.length - 1) - i11] = b9;
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpi, java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        byte[] bArr = AbstractC8786r.m18027B(super.engineSign()).f36714a;
        m16671b(bArr);
        try {
            return new C8805x0(bArr).getEncoded();
        } catch (Exception e2) {
            throw new SignatureException(e2.toString());
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpi, java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) throws SignatureException {
        try {
            byte[] bArr2 = ((AbstractC8786r) AbstractC8792t.m18030y(bArr)).f36714a;
            m16671b(bArr2);
            try {
                return super.engineVerify(new C8805x0(bArr2).getEncoded());
            } catch (SignatureException e2) {
                throw e2;
            } catch (Exception e11) {
                throw new SignatureException(e11.toString());
            }
        } catch (IOException unused) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }
}
