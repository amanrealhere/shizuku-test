package org.bouncycastle.jcajce.provider.asymmetric.frodokem;

import b50.AbstractC1064d;
import c10.C1358j0;
import c20.C1494f;
import c20.C1502n;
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
import q00.C8473c;
import q00.C8489s;
import u30.C10022e;
import v00.C10632a;

/* JADX INFO: loaded from: classes2.dex */
public class FrodoKEMCipherSpi extends CipherSpi {

    /* JADX INFO: renamed from: a */
    public final C1358j0 f33136a;

    /* JADX INFO: renamed from: b */
    public final String f33137b;

    /* JADX INFO: renamed from: c */
    public C8489s f33138c;

    /* JADX INFO: renamed from: d */
    public C1502n f33139d;

    /* JADX INFO: renamed from: e */
    public BCFrodoKEMPublicKey f33140e;

    /* JADX INFO: renamed from: f */
    public BCFrodoKEMPrivateKey f33141f;

    /* JADX INFO: renamed from: g */
    public AlgorithmParameters f33142g;

    public static class Base extends FrodoKEMCipherSpi {
    }

    public static class EFrodokem1344Aes extends FrodoKEMCipherSpi {
        public EFrodokem1344Aes() {
            super(C1358j0.f5547Z);
        }
    }

    public static class EFrodokem1344Shake extends FrodoKEMCipherSpi {
        public EFrodokem1344Shake() {
            super(C1358j0.f5543M);
        }
    }

    public static class EFrodokem976Aes extends FrodoKEMCipherSpi {
        public EFrodokem976Aes() {
            super(C1358j0.f5546Y);
        }
    }

    public static class EFrodokem976Shake extends FrodoKEMCipherSpi {
        public EFrodokem976Shake() {
            super(C1358j0.f5542L);
        }
    }

    public static class Frodokem1344Aes extends FrodoKEMCipherSpi {
        public Frodokem1344Aes() {
            super(C1358j0.f5545X);
        }
    }

    public static class Frodokem1344Shake extends FrodoKEMCipherSpi {
        public Frodokem1344Shake() {
            super(C1358j0.f5541H);
        }
    }

    public static class Frodokem976Aes extends FrodoKEMCipherSpi {
        public Frodokem976Aes() {
            super(C1358j0.f5544Q);
        }
    }

    public static class Frodokem976Shake extends FrodoKEMCipherSpi {
        public Frodokem976Shake() {
            super(C1358j0.f5548s);
        }
    }

    public FrodoKEMCipherSpi() {
        this.f33136a = null;
        this.f33137b = "FRODOKEM";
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
        if (this.f33142g == null) {
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(this.f33137b, "BC");
                this.f33142g = algorithmParameters;
                algorithmParameters.init(this.f33139d);
            } catch (Exception e2) {
                throw AbstractC1064d.m2614B(e2, e2.toString());
            }
        }
        return this.f33142g;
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
        byte[] bArrM17576k = null;
        try {
            try {
                C8473c c8473c = new C8473c(this.f33141f.f33132a);
                C10632a c10632a = (C10632a) c8473c.f35951b;
                bArrM17576k = c8473c.m17576k(AbstractC1064d.m2659t(0, c10632a.f42476f, bArr));
                InterfaceC5255o0 interfaceC5255o0M16762a = WrapUtil.m16762a(this.f33139d, bArrM17576k);
                byte[] bArrM2659t = AbstractC1064d.m2659t(c10632a.f42476f, bArr.length, bArr);
                SecretKeySpec secretKeySpec = new SecretKeySpec(interfaceC5255o0M16762a.mo12728g(0, bArrM2659t.length, bArrM2659t), str);
                Arrays.fill(bArrM17576k, (byte) 0);
                return secretKeySpec;
            } catch (C5265x e2) {
                throw new InvalidKeyException("unable to extract KTS secret: " + e2.getMessage());
            } catch (IllegalArgumentException e11) {
                throw new NoSuchAlgorithmException("unable to extract KTS secret: " + e11.getMessage());
            }
        } catch (Throwable th2) {
            AbstractC1064d.m2646g(bArrM17576k);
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
                C10022e c10022eM17605a = this.f33138c.m17605a(this.f33140e.f33134a);
                InterfaceC5255o0 interfaceC5255o0M16763b = WrapUtil.m16763b(this.f33139d, c10022eM17605a.m19291b());
                byte[] bArrM19290a = c10022eM17605a.m19290a();
                byte[] encoded = key.getEncoded();
                try {
                    byte[] bArrM2652m = AbstractC1064d.m2652m(bArrM19290a, interfaceC5255o0M16763b.mo12727c(encoded.length, encoded));
                    Arrays.fill(encoded, (byte) 0);
                    try {
                        c10022eM17605a.destroy();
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

    public FrodoKEMCipherSpi(C1358j0 c1358j0) {
        this.f33136a = c1358j0;
        this.f33137b = c1358j0.f5549a;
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
        String str = this.f33137b;
        if (algorithmParameterSpec == null) {
            this.f33139d = new C1502n(new C4469b(InterfaceC5009m.f23642v0, new C4469b(InterfaceC11575d.f44751a)), new byte[0], "AES-KWP");
        } else {
            if (!(algorithmParameterSpec instanceof C1502n)) {
                throw new InvalidAlgorithmParameterException(AbstractC10177l0.m19441g(str, " can only accept KTSParameterSpec"));
            }
            this.f33139d = (C1502n) algorithmParameterSpec;
        }
        if (i11 == 3) {
            if (!(key instanceof BCFrodoKEMPublicKey)) {
                throw new InvalidKeyException(AbstractC2834b.m8493j("Only a ", str, " public key can be used for wrapping"));
            }
            this.f33140e = (BCFrodoKEMPublicKey) key;
            this.f33138c = new C8489s(secureRandom);
        } else {
            if (i11 != 4) {
                throw new InvalidParameterException("Cipher only valid for wrapping/unwrapping");
            }
            if (!(key instanceof BCFrodoKEMPrivateKey)) {
                throw new InvalidKeyException(AbstractC2834b.m8493j("Only a ", str, " private key can be used for unwrapping"));
            }
            this.f33141f = (BCFrodoKEMPrivateKey) key;
        }
        C1358j0 c1358j0 = this.f33136a;
        if (c1358j0 != null) {
            String str2 = C1494f.m3340a(c1358j0.f5549a).f6020a;
            if (!str2.equals(key.getAlgorithm())) {
                throw new InvalidKeyException("cipher locked to ".concat(str2));
            }
        }
    }
}
