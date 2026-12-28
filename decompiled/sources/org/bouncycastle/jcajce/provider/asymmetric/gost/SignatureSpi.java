package org.bouncycastle.jcajce.provider.asymmetric.gost;

import c10.C1347f1;
import f00.C4478f0;
import f00.InterfaceC4496o0;
import g20.InterfaceC5034a;
import g20.InterfaceC5036c;
import g20.InterfaceC5040g;
import h00.InterfaceC5238g;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import l00.C6484f;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.GOST3410Util;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p143f9.C4679l;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class SignatureSpi extends java.security.SignatureSpi implements InterfaceC12916o, InterfaceC4496o0 {

    /* JADX INFO: renamed from: a */
    public final C6484f f33165a = new C6484f();

    /* JADX INFO: renamed from: b */
    public final C4679l f33166b = new C4679l(6, false);

    /* JADX INFO: renamed from: c */
    public SecureRandom f33167c;

    @Override // java.security.SignatureSpi
    public final Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey) {
        InterfaceC5238g interfaceC5238gM16742b = privateKey instanceof InterfaceC5034a ? ECUtil.m16742b(privateKey) : GOST3410Util.m16752a(privateKey);
        this.f33165a.reset();
        SecureRandom secureRandom = this.f33167c;
        C4679l c4679l = this.f33166b;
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
            interfaceC5238gM16743c = ECUtil.m16743c(publicKey);
        } else if (publicKey instanceof InterfaceC5040g) {
            interfaceC5238gM16743c = GOST3410Util.m16753b(publicKey);
        } else {
            try {
                PublicKey publicKeyM16935o = BouncyCastleProvider.m16935o(C4478f0.m11895q(publicKey.getEncoded()));
                if (!(publicKeyM16935o instanceof InterfaceC5036c)) {
                    throw new InvalidKeyException("can't recognise key type in DSA based signer");
                }
                interfaceC5238gM16743c = ECUtil.m16743c(publicKeyM16935o);
            } catch (Exception unused) {
                throw new InvalidKeyException("can't recognise key type in DSA based signer");
            }
        }
        this.f33165a.reset();
        this.f33166b.mo208a(false, interfaceC5238gM16743c);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        C6484f c6484f = this.f33165a;
        c6484f.getClass();
        byte[] bArr = new byte[32];
        c6484f.mo11225c(0, bArr);
        try {
            byte[] bArr2 = new byte[64];
            BigInteger[] bigIntegerArrMo213f = this.f33166b.mo213f(bArr);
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
        this.f33165a.mo11226d(b9);
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) throws SignatureException {
        C6484f c6484f = this.f33165a;
        c6484f.getClass();
        byte[] bArr2 = new byte[32];
        c6484f.mo11225c(0, bArr2);
        try {
            byte[] bArr3 = new byte[32];
            byte[] bArr4 = new byte[32];
            System.arraycopy(bArr, 0, bArr4, 0, 32);
            System.arraycopy(bArr, 32, bArr3, 0, 32);
            BigInteger[] bigIntegerArr = {new BigInteger(1, bArr3), new BigInteger(1, bArr4)};
            return this.f33166b.mo214g(bigIntegerArr[0], bigIntegerArr[1], bArr2);
        } catch (Exception unused) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) {
        this.f33167c = secureRandom;
        engineInitSign(privateKey);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33165a.mo11227e(i11, i12, bArr);
    }
}
