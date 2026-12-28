package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

import c10.C1347f1;
import f00.C4478f0;
import f00.InterfaceC4496o0;
import g20.InterfaceC5034a;
import g20.InterfaceC5036c;
import g20.InterfaceC5040g;
import h00.InterfaceC5238g;
import h00.InterfaceC5263v;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import l00.C6484f;
import l00.C6509t;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.GOST3410Util;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p143f9.C4679l;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class SignatureSpi extends java.security.SignatureSpi implements InterfaceC12916o, InterfaceC4496o0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5263v f33039a;

    /* JADX INFO: renamed from: b */
    public final C4679l f33040b;

    public static class noneEcGost3410 extends SignatureSpi {
        public noneEcGost3410() {
            super(new C6509t());
        }
    }

    public SignatureSpi() {
        this(new C6484f());
    }

    @Override // java.security.SignatureSpi
    public final Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey) {
        InterfaceC5238g interfaceC5238gM16742b = privateKey instanceof InterfaceC5034a ? ECUtil.m16742b(privateKey) : GOST3410Util.m16752a(privateKey);
        this.f33039a.reset();
        SecureRandom secureRandom = ((java.security.SignatureSpi) this).appRandom;
        C4679l c4679l = this.f33040b;
        if (secureRandom != null) {
            c4679l.mo208a(true, new C1347f1(interfaceC5238gM16742b, secureRandom));
        } else {
            c4679l.mo208a(true, interfaceC5238gM16742b);
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        InterfaceC5238g interfaceC5238gM16743c;
        if (publicKey instanceof InterfaceC5036c) {
            interfaceC5238gM16743c = publicKey instanceof BCECGOST3410PublicKey ? ((BCECGOST3410PublicKey) publicKey).f33027b : ECUtil.m16743c(publicKey);
        } else if (publicKey instanceof InterfaceC5040g) {
            interfaceC5238gM16743c = GOST3410Util.m16753b(publicKey);
        } else {
            try {
                interfaceC5238gM16743c = ECUtil.m16743c(BouncyCastleProvider.m16935o(C4478f0.m11895q(publicKey.getEncoded())));
            } catch (Exception unused) {
                throw new InvalidKeyException("can't recognise key type in DSA based signer");
            }
        }
        this.f33039a.reset();
        this.f33040b.mo208a(false, interfaceC5238gM16743c);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        InterfaceC5263v interfaceC5263v = this.f33039a;
        byte[] bArr = new byte[interfaceC5263v.mo11228i()];
        interfaceC5263v.mo11225c(0, bArr);
        try {
            byte[] bArr2 = new byte[64];
            BigInteger[] bigIntegerArrMo213f = this.f33040b.mo213f(bArr);
            byte[] byteArray = bigIntegerArrMo213f[0].toByteArray();
            byte[] byteArray2 = bigIntegerArrMo213f[1].toByteArray();
            if (byteArray2[0] != 0) {
                System.arraycopy(byteArray2, 0, bArr2, 32 - byteArray2.length, byteArray2.length);
            } else {
                System.arraycopy(byteArray2, 1, bArr2, 32 - (byteArray2.length - 1), byteArray2.length - 1);
            }
            if (byteArray[0] != 0) {
                System.arraycopy(byteArray, 0, bArr2, 64 - byteArray.length, byteArray.length);
                return bArr2;
            }
            System.arraycopy(byteArray, 1, bArr2, 64 - (byteArray.length - 1), byteArray.length - 1);
            return bArr2;
        } catch (Exception e2) {
            throw new SignatureException(e2.toString());
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte b9) {
        this.f33039a.mo11226d(b9);
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) throws SignatureException {
        InterfaceC5263v interfaceC5263v = this.f33039a;
        byte[] bArr2 = new byte[interfaceC5263v.mo11228i()];
        interfaceC5263v.mo11225c(0, bArr2);
        try {
            byte[] bArr3 = new byte[32];
            byte[] bArr4 = new byte[32];
            System.arraycopy(bArr, 0, bArr4, 0, 32);
            System.arraycopy(bArr, 32, bArr3, 0, 32);
            BigInteger[] bigIntegerArr = {new BigInteger(1, bArr3), new BigInteger(1, bArr4)};
            return this.f33040b.mo214g(bigIntegerArr[0], bigIntegerArr[1], bArr2);
        } catch (Exception unused) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }

    public SignatureSpi(InterfaceC5263v interfaceC5263v) {
        this.f33039a = interfaceC5263v;
        this.f33040b = new C4679l(5, false);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33039a.mo11227e(i11, i12, bArr);
    }
}
