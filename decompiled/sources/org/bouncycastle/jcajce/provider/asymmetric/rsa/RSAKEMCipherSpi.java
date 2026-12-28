package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import b50.AbstractC1062b;
import b50.AbstractC1064d;
import c20.C1502n;
import com.samsung.android.ocr.AbstractC2834b;
import h00.AbstractC5254o;
import h00.C5265x;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.interfaces.RSAKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.WrapUtil;

/* JADX INFO: loaded from: classes2.dex */
public class RSAKEMCipherSpi extends javax.crypto.CipherSpi {

    /* JADX INFO: renamed from: e */
    public static final BigInteger f33274e = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: f */
    public static final BigInteger f33275f = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a */
    public RSAPublicKey f33276a;

    /* JADX INFO: renamed from: b */
    public RSAPrivateKey f33277b;

    /* JADX INFO: renamed from: c */
    public C1502n f33278c;

    /* JADX INFO: renamed from: d */
    public SecureRandom f33279d;

    @Override // javax.crypto.CipherSpi
    public final int engineDoFinal(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        throw new IllegalStateException("Not supported in a wrapping mode");
    }

    @Override // javax.crypto.CipherSpi
    public final int engineGetBlockSize() {
        return 0;
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineGetIV() {
        return null;
    }

    @Override // javax.crypto.CipherSpi
    public final int engineGetKeySize(Key key) {
        RSAKey rSAKey;
        if (key instanceof RSAPublicKey) {
            rSAKey = (RSAPublicKey) key;
        } else {
            if (!(key instanceof RSAPrivateKey)) {
                throw new IllegalArgumentException("not an RSA key");
            }
            rSAKey = (RSAPrivateKey) key;
        }
        return rSAKey.getModulus().bitLength();
    }

    @Override // javax.crypto.CipherSpi
    public final int engineGetOutputSize(int i11) {
        return -1;
    }

    @Override // javax.crypto.CipherSpi
    public final AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec parameterSpec;
        if (algorithmParameters != null) {
            try {
                parameterSpec = algorithmParameters.getParameterSpec(C1502n.class);
            } catch (Exception unused) {
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmParameters.toString());
            }
        } else {
            parameterSpec = null;
        }
        engineInit(i11, key, parameterSpec, secureRandom);
    }

    @Override // javax.crypto.CipherSpi
    public final void engineSetMode(String str) throws NoSuchAlgorithmException {
        throw new NoSuchAlgorithmException(AbstractC2834b.m8492i("Cannot support mode ", str));
    }

    @Override // javax.crypto.CipherSpi
    public final void engineSetPadding(String str) throws NoSuchPaddingException {
        throw new NoSuchPaddingException(AbstractC2834b.m8493j("Padding ", str, " unknown"));
    }

    @Override // javax.crypto.CipherSpi
    public final Key engineUnwrap(byte[] bArr, String str, int i11) throws InvalidKeyException {
        RSAPrivateKey rSAPrivateKey = this.f33277b;
        if (rSAPrivateKey == null) {
            throw new IllegalStateException("Cipher not initialised for unwrapping");
        }
        if (i11 != 3) {
            throw new InvalidKeyException("only SECRET_KEY supported");
        }
        BigInteger modulus = rSAPrivateKey.getModulus();
        BigInteger privateExponent = this.f33277b.getPrivateExponent();
        int iBitLength = (modulus.bitLength() + 7) / 8;
        if (bArr.length < iBitLength) {
            throw new InvalidKeyException("wrapped key too short for modulus");
        }
        byte[] bArrM2605c = null;
        try {
            try {
                bArrM2605c = AbstractC1062b.m2605c(iBitLength, AbstractC1062b.m2608f(0, iBitLength, bArr).modPow(privateExponent, modulus));
                SecretKeySpec secretKeySpec = new SecretKeySpec(WrapUtil.m16762a(this.f33278c, bArrM2605c).mo12728g(iBitLength, bArr.length - iBitLength, bArr), str);
                Arrays.fill(bArrM2605c, (byte) 0);
                return secretKeySpec;
            } catch (C5265x e2) {
                throw new InvalidKeyException("unable to extract KTS secret: " + e2.getMessage());
            } catch (IllegalArgumentException e11) {
                throw new NoSuchAlgorithmException("unable to extract KTS secret: " + e11.getMessage());
            }
        } catch (Throwable th2) {
            if (bArrM2605c != null) {
                Arrays.fill(bArrM2605c, (byte) 0);
            }
            throw th2;
        }
    }

    @Override // javax.crypto.CipherSpi
    public final int engineUpdate(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        throw new IllegalStateException("Not supported in a wrapping mode");
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineWrap(Key key) throws InvalidKeyException {
        if (this.f33276a == null) {
            throw new IllegalStateException("Cipher not initialised for wrapping");
        }
        byte[] encoded = key.getEncoded();
        if (encoded == null) {
            throw new InvalidKeyException("Cannot wrap key, null encoding.");
        }
        BigInteger modulus = this.f33276a.getModulus();
        BigInteger publicExponent = this.f33276a.getPublicExponent();
        int iBitLength = (modulus.bitLength() + 7) / 8;
        try {
            try {
                BigInteger bigIntegerM2607e = AbstractC1062b.m2607e(f33274e, modulus.subtract(f33275f), this.f33279d);
                BigInteger bigIntegerModPow = bigIntegerM2607e.modPow(publicExponent, modulus);
                byte[] bArrM2605c = AbstractC1062b.m2605c(iBitLength, bigIntegerM2607e);
                try {
                    byte[] bArrMo12727c = WrapUtil.m16763b(this.f33278c, bArrM2605c).mo12727c(encoded.length, encoded);
                    byte[] bArr = new byte[bArrMo12727c.length + iBitLength];
                    AbstractC1062b.m2604b(0, iBitLength, bigIntegerModPow, bArr);
                    System.arraycopy(bArrMo12727c, 0, bArr, iBitLength, bArrMo12727c.length);
                    Arrays.fill(encoded, (byte) 0);
                    Arrays.fill(bArrM2605c, (byte) 0);
                    return bArr;
                } catch (Throwable th2) {
                    Arrays.fill(encoded, (byte) 0);
                    throw th2;
                }
            } catch (Throwable th3) {
                if (0 != 0) {
                    Arrays.fill((byte[]) null, (byte) 0);
                }
                throw th3;
            }
        } catch (IllegalArgumentException e2) {
            throw new IllegalBlockSizeException("unable to generate KTS secret: " + e2.getMessage());
        }
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineDoFinal(byte[] bArr, int i11, int i12) {
        throw new IllegalStateException("Not supported in a wrapping mode");
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i11, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e2) {
            throw AbstractC1064d.m2613A(e2, e2.getMessage());
        }
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineUpdate(byte[] bArr, int i11, int i12) {
        throw new IllegalStateException("Not supported in a wrapping mode");
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (algorithmParameterSpec == null) {
            throw new InvalidAlgorithmParameterException("RSA-KTS-KEM-KWS requires a KTSParameterSpec");
        }
        if (!(algorithmParameterSpec instanceof C1502n)) {
            throw new InvalidAlgorithmParameterException("RSA-KTS-KEM-KWS can only accept KTSParameterSpec");
        }
        this.f33278c = (C1502n) algorithmParameterSpec;
        if (i11 != 3) {
            if (i11 != 4) {
                throw new InvalidParameterException("Cipher only valid for wrapping/unwrapping");
            }
            if (!(key instanceof RSAPrivateKey)) {
                throw new InvalidKeyException("Only an RSA private key can be used for unwrapping");
            }
            this.f33277b = (RSAPrivateKey) key;
            this.f33276a = null;
            this.f33279d = null;
            return;
        }
        if (!(key instanceof RSAPublicKey)) {
            throw new InvalidKeyException("Only an RSA public key can be used for wrapping");
        }
        this.f33276a = (RSAPublicKey) key;
        this.f33277b = null;
        if (secureRandom == null) {
            secureRandom = AbstractC5254o.m12722b();
        } else {
            ThreadLocal threadLocal = AbstractC5254o.f24432a;
        }
        this.f33279d = secureRandom;
    }
}
