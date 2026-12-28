package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import c10.AbstractC1393v;
import c10.C1347f1;
import f00.C4478f0;
import f00.InterfaceC4496o0;
import g20.InterfaceC5034a;
import g20.InterfaceC5036c;
import h00.InterfaceC5263v;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import l00.C6488h;
import l00.C6509t;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p143f9.C4679l;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class ECGOST2012SignatureSpi256 extends SignatureSpi implements InterfaceC12916o, InterfaceC4496o0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5263v f33051a;

    /* JADX INFO: renamed from: b */
    public final C4679l f33052b;

    /* JADX INFO: renamed from: c */
    public final int f33053c;

    /* JADX INFO: renamed from: d */
    public final int f33054d;

    public static class noneGost2012_256 extends ECGOST2012SignatureSpi256 {
        public noneGost2012_256() {
            super(new C6509t());
        }
    }

    public ECGOST2012SignatureSpi256() {
        this(new C6488h());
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
    public final void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof InterfaceC5034a)) {
            throw new InvalidKeyException("cannot recognise key type in ECGOST-2012-256 signer");
        }
        AbstractC1393v abstractC1393v = (AbstractC1393v) ECUtil.m16742b(privateKey);
        if (abstractC1393v.f5659b.f5643d.bitLength() > 256) {
            throw new InvalidKeyException("key out of range for ECGOST-2012-256");
        }
        this.f33051a.reset();
        SecureRandom secureRandom = ((SignatureSpi) this).appRandom;
        C4679l c4679l = this.f33052b;
        if (secureRandom != null) {
            c4679l.mo208a(true, new C1347f1(abstractC1393v, secureRandom));
        } else {
            c4679l.mo208a(true, abstractC1393v);
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        AbstractC1393v abstractC1393v;
        if (publicKey instanceof InterfaceC5036c) {
            abstractC1393v = (AbstractC1393v) (publicKey instanceof BCECGOST3410_2012PublicKey ? ((BCECGOST3410_2012PublicKey) publicKey).f33048b : ECUtil.m16743c(publicKey));
        } else {
            try {
                abstractC1393v = (AbstractC1393v) ECUtil.m16743c(BouncyCastleProvider.m16935o(C4478f0.m11895q(publicKey.getEncoded())));
            } catch (Exception unused) {
                throw new InvalidKeyException("cannot recognise key type in ECGOST-2012-256 signer");
            }
        }
        if (abstractC1393v.f5659b.f5643d.bitLength() > 256) {
            throw new InvalidKeyException("key out of range for ECGOST-2012-256");
        }
        this.f33051a.reset();
        this.f33052b.mo208a(false, abstractC1393v);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        int i11 = this.f33053c;
        InterfaceC5263v interfaceC5263v = this.f33051a;
        byte[] bArr = new byte[interfaceC5263v.mo11228i()];
        interfaceC5263v.mo11225c(0, bArr);
        try {
            byte[] bArr2 = new byte[i11];
            BigInteger[] bigIntegerArrMo213f = this.f33052b.mo213f(bArr);
            byte[] byteArray = bigIntegerArrMo213f[0].toByteArray();
            byte[] byteArray2 = bigIntegerArrMo213f[1].toByteArray();
            byte b9 = byteArray2[0];
            int i12 = this.f33054d;
            if (b9 != 0) {
                System.arraycopy(byteArray2, 0, bArr2, i12 - byteArray2.length, byteArray2.length);
            } else {
                System.arraycopy(byteArray2, 1, bArr2, i12 - (byteArray2.length - 1), byteArray2.length - 1);
            }
            if (byteArray[0] != 0) {
                System.arraycopy(byteArray, 0, bArr2, i11 - byteArray.length, byteArray.length);
                return bArr2;
            }
            System.arraycopy(byteArray, 1, bArr2, i11 - (byteArray.length - 1), byteArray.length - 1);
            return bArr2;
        } catch (Exception e2) {
            throw new SignatureException(e2.toString());
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte b9) {
        this.f33051a.mo11226d(b9);
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) throws SignatureException {
        int i11 = this.f33054d;
        InterfaceC5263v interfaceC5263v = this.f33051a;
        byte[] bArr2 = new byte[interfaceC5263v.mo11228i()];
        interfaceC5263v.mo11225c(0, bArr2);
        try {
            byte[] bArr3 = new byte[i11];
            byte[] bArr4 = new byte[i11];
            System.arraycopy(bArr, 0, bArr4, 0, i11);
            System.arraycopy(bArr, i11, bArr3, 0, i11);
            BigInteger[] bigIntegerArr = {new BigInteger(1, bArr3), new BigInteger(1, bArr4)};
            return this.f33052b.mo214g(bigIntegerArr[0], bigIntegerArr[1], bArr2);
        } catch (Exception unused) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }

    public ECGOST2012SignatureSpi256(InterfaceC5263v interfaceC5263v) {
        this.f33053c = 64;
        this.f33054d = 32;
        this.f33051a = interfaceC5263v;
        this.f33052b = new C4679l(5, false);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33051a.mo11227e(i11, i12, bArr);
    }
}
