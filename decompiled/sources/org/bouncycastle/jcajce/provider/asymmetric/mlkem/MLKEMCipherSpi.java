package org.bouncycastle.jcajce.provider.asymmetric.mlkem;

import b50.AbstractC1064d;
import c10.C1332a1;
import c20.C1502n;
import c20.C1506r;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import f00.C4469b;
import g00.InterfaceC5009m;
import h00.C5265x;
import h00.InterfaceC5255o0;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.CipherSpi;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.DestroyFailedException;
import javax.security.auth.Destroyable;
import org.bouncycastle.jcajce.provider.asymmetric.util.WrapUtil;
import org.bouncycastle.jcajce.provider.util.SecurityExceptions;
import p474u9.AbstractC10177l0;
import p536wz.InterfaceC11575d;
import q00.C8481k;
import t00.C9699a;
import u30.C10022e;
import w00.C10894a;

/* JADX INFO: loaded from: classes2.dex */
public class MLKEMCipherSpi extends CipherSpi {

    /* JADX INFO: renamed from: a */
    public final C1332a1 f33196a;

    /* JADX INFO: renamed from: b */
    public final String f33197b;

    /* JADX INFO: renamed from: c */
    public C8481k f33198c;

    /* JADX INFO: renamed from: d */
    public C1502n f33199d;

    /* JADX INFO: renamed from: e */
    public BCMLKEMPublicKey f33200e;

    /* JADX INFO: renamed from: f */
    public BCMLKEMPrivateKey f33201f;

    /* JADX INFO: renamed from: g */
    public AlgorithmParameters f33202g;

    public static class Base extends MLKEMCipherSpi {
    }

    public static class MLKEM1024 extends MLKEMCipherSpi {
        public MLKEM1024() {
            super(C1332a1.f5471e);
        }
    }

    public static class MLKEM512 extends MLKEMCipherSpi {
        public MLKEM512() {
            super(C1332a1.f5469c);
        }
    }

    public static class MLKEM768 extends MLKEMCipherSpi {
        public MLKEM768() {
            super(C1332a1.f5470d);
        }
    }

    public MLKEMCipherSpi() {
        this.f33196a = null;
        this.f33197b = "MLKEM";
    }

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
        return SpenSettingSelectionInfo.FIND_TYPE_TABLE;
    }

    @Override // javax.crypto.CipherSpi
    public final int engineGetOutputSize(int i11) {
        return -1;
    }

    @Override // javax.crypto.CipherSpi
    public final AlgorithmParameters engineGetParameters() {
        if (this.f33202g == null) {
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(this.f33197b, "BCPQC");
                this.f33202g = algorithmParameters;
                algorithmParameters.init(this.f33199d);
            } catch (Exception e2) {
                throw AbstractC1064d.m2614B(e2, e2.toString());
            }
        }
        return this.f33202g;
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
        if (i11 != 3) {
            throw new InvalidKeyException("only SECRET_KEY supported");
        }
        byte[] bArrM18990z0 = null;
        try {
            try {
                C9699a c9699a = new C9699a(this.f33201f.f33190a);
                C10894a c10894a = (C10894a) c9699a.f40027c;
                bArrM18990z0 = c9699a.m18990z0(AbstractC1064d.m2659t(0, c10894a.f43441j, bArr));
                InterfaceC5255o0 interfaceC5255o0M16762a = WrapUtil.m16762a(this.f33199d, bArrM18990z0);
                byte[] bArrM2659t = AbstractC1064d.m2659t(c10894a.f43441j, bArr.length, bArr);
                SecretKeySpec secretKeySpec = new SecretKeySpec(interfaceC5255o0M16762a.mo12728g(0, bArrM2659t.length, bArrM2659t), str);
                Arrays.fill(bArrM18990z0, (byte) 0);
                return secretKeySpec;
            } catch (C5265x e2) {
                throw new InvalidKeyException("unable to extract KTS secret: " + e2.getMessage());
            } catch (IllegalArgumentException e11) {
                throw new NoSuchAlgorithmException("unable to extract KTS secret: " + e11.getMessage());
            }
        } catch (Throwable th2) {
            AbstractC1064d.m2646g(bArrM18990z0);
            throw th2;
        }
    }

    @Override // javax.crypto.CipherSpi
    public final int engineUpdate(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        throw new IllegalStateException("Not supported in a wrapping mode");
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineWrap(Key key) throws InvalidKeyException {
        if (key.getEncoded() == null) {
            throw new InvalidKeyException("Cannot wrap key, null encoding.");
        }
        Destroyable destroyable = null;
        try {
            try {
                C10022e c10022eM17594a = this.f33198c.m17594a(this.f33200e.f33194a);
                InterfaceC5255o0 interfaceC5255o0M16763b = WrapUtil.m16763b(this.f33199d, c10022eM17594a.m19291b());
                byte[] bArrM19290a = c10022eM17594a.m19290a();
                byte[] encoded = key.getEncoded();
                try {
                    byte[] bArrM2652m = AbstractC1064d.m2652m(bArrM19290a, interfaceC5255o0M16763b.mo12727c(encoded.length, encoded));
                    Arrays.fill(encoded, (byte) 0);
                    try {
                        c10022eM17594a.destroy();
                    } catch (DestroyFailedException unused) {
                    }
                    return bArrM2652m;
                } catch (Throwable th2) {
                    AbstractC1064d.m2646g(encoded);
                    throw th2;
                }
            } catch (Throwable th3) {
                if (0 != 0) {
                    try {
                        destroyable.destroy();
                    } catch (DestroyFailedException unused2) {
                    }
                }
                throw th3;
            }
        } catch (IllegalArgumentException e2) {
            throw SecurityExceptions.m16930a(e2, "unable to generate KTS secret: " + e2.getMessage());
        }
    }

    public MLKEMCipherSpi(C1332a1 c1332a1) {
        this.f33196a = c1332a1;
        this.f33197b = c1332a1.f5472a;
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
        String str = this.f33197b;
        if (algorithmParameterSpec == null) {
            this.f33199d = new C1502n(new C4469b(InterfaceC5009m.f23642v0, new C4469b(InterfaceC11575d.f44751a)), new byte[0], "AES-KWP");
        } else {
            if (!(algorithmParameterSpec instanceof C1502n)) {
                throw new InvalidAlgorithmParameterException(AbstractC10177l0.m19441g(str, " can only accept KTSParameterSpec"));
            }
            this.f33199d = (C1502n) algorithmParameterSpec;
        }
        if (i11 == 3) {
            if (!(key instanceof BCMLKEMPublicKey)) {
                throw new InvalidKeyException(AbstractC2834b.m8493j("Only a ", str, " public key can be used for wrapping"));
            }
            this.f33200e = (BCMLKEMPublicKey) key;
            this.f33198c = new C8481k(secureRandom);
        } else {
            if (i11 != 4) {
                throw new InvalidParameterException("Cipher only valid for wrapping/unwrapping");
            }
            if (!(key instanceof BCMLKEMPrivateKey)) {
                throw new InvalidKeyException(AbstractC2834b.m8493j("Only a ", str, " private key can be used for unwrapping"));
            }
            this.f33201f = (BCMLKEMPrivateKey) key;
        }
        C1332a1 c1332a1 = this.f33196a;
        if (c1332a1 != null) {
            String str2 = C1506r.m3348a(c1332a1.f5472a).f6055a;
            if (!str2.equals(key.getAlgorithm())) {
                throw new InvalidKeyException("cipher locked to ".concat(str2));
            }
        }
    }
}
