package org.bouncycastle.jcajce.provider.asymmetric.cmce;

import b50.AbstractC1064d;
import c10.C1339d;
import c20.C1490b;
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
import p359ow.C8056e;
import p474u9.AbstractC10177l0;
import p536wz.InterfaceC11575d;
import q00.C8473c;
import u00.C9994b;
import u30.C10022e;

/* JADX INFO: loaded from: classes2.dex */
public class CMCECipherSpi extends CipherSpi {

    /* JADX INFO: renamed from: a */
    public final C1339d f32821a;

    /* JADX INFO: renamed from: b */
    public final String f32822b;

    /* JADX INFO: renamed from: c */
    public C8056e f32823c;

    /* JADX INFO: renamed from: d */
    public C1502n f32824d;

    /* JADX INFO: renamed from: e */
    public BCCMCEPublicKey f32825e;

    /* JADX INFO: renamed from: f */
    public BCCMCEPrivateKey f32826f;

    /* JADX INFO: renamed from: g */
    public AlgorithmParameters f32827g;

    public static class Base extends CMCECipherSpi {
    }

    public static class Mceliece460896 extends CMCECipherSpi {
        public Mceliece460896() {
            super(C1339d.f5503s);
        }
    }

    public static class Mceliece460896F extends CMCECipherSpi {
        public Mceliece460896F() {
            super(C1339d.f5488H);
        }
    }

    public static class Mceliece460896Pc extends CMCECipherSpi {
        public Mceliece460896Pc() {
            super(C1339d.f5489L);
        }
    }

    public static class Mceliece460896Pcf extends CMCECipherSpi {
        public Mceliece460896Pcf() {
            super(C1339d.f5490M);
        }
    }

    public static class Mceliece6688128 extends CMCECipherSpi {
        public Mceliece6688128() {
            super(C1339d.f5491Q);
        }
    }

    public static class Mceliece6688128F extends CMCECipherSpi {
        public Mceliece6688128F() {
            super(C1339d.f5493X);
        }
    }

    public static class Mceliece6688128Pc extends CMCECipherSpi {
        public Mceliece6688128Pc() {
            super(C1339d.f5494Y);
        }
    }

    public static class Mceliece6688128Pcf extends CMCECipherSpi {
        public Mceliece6688128Pcf() {
            super(C1339d.f5495Z);
        }
    }

    public static class Mceliece6960119 extends CMCECipherSpi {
        public Mceliece6960119() {
            super(C1339d.f5492V1);
        }
    }

    public static class Mceliece6960119F extends CMCECipherSpi {
        public Mceliece6960119F() {
            super(C1339d.f5496h2);
        }
    }

    public static class Mceliece6960119Pc extends CMCECipherSpi {
        public Mceliece6960119Pc() {
            super(C1339d.f5497i2);
        }
    }

    public static class Mceliece6960119Pcf extends CMCECipherSpi {
        public Mceliece6960119Pcf() {
            super(C1339d.f5498j2);
        }
    }

    public static class Mceliece8192128 extends CMCECipherSpi {
        public Mceliece8192128() {
            super(C1339d.f5499k2);
        }
    }

    public static class Mceliece8192128F extends CMCECipherSpi {
        public Mceliece8192128F() {
            super(C1339d.f5500l2);
        }
    }

    public static class Mceliece8192128Pc extends CMCECipherSpi {
        public Mceliece8192128Pc() {
            super(C1339d.f5501m2);
        }
    }

    public static class Mceliece8192128Pcf extends CMCECipherSpi {
        public Mceliece8192128Pcf() {
            super(C1339d.f5502n2);
        }
    }

    public CMCECipherSpi() {
        this.f32821a = null;
        this.f32822b = "CMCE";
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
        if (this.f32827g == null) {
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(this.f32822b, "BC");
                this.f32827g = algorithmParameters;
                algorithmParameters.init(this.f32824d);
            } catch (Exception e2) {
                throw AbstractC1064d.m2614B(e2, e2.toString());
            }
        }
        return this.f32827g;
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
                C8473c c8473c = new C8473c(this.f32826f.f32817a);
                C9994b c9994b = (C9994b) c8473c.f35951b;
                bArrM17576k = c8473c.m17576k(AbstractC1064d.m2659t(0, c9994b.m19275b(), bArr));
                InterfaceC5255o0 interfaceC5255o0M16762a = WrapUtil.m16762a(this.f32824d, bArrM17576k);
                byte[] bArrM2659t = AbstractC1064d.m2659t(c9994b.m19275b(), bArr.length, bArr);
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
                C10022e c10022eM17152P = this.f32823c.m17152P(this.f32825e.f32819a);
                InterfaceC5255o0 interfaceC5255o0M16763b = WrapUtil.m16763b(this.f32824d, c10022eM17152P.m19291b());
                byte[] bArrM19290a = c10022eM17152P.m19290a();
                byte[] encoded = key.getEncoded();
                try {
                    byte[] bArrM2652m = AbstractC1064d.m2652m(bArrM19290a, interfaceC5255o0M16763b.mo12727c(encoded.length, encoded));
                    Arrays.fill(encoded, (byte) 0);
                    try {
                        c10022eM17152P.destroy();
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

    public CMCECipherSpi(C1339d c1339d) {
        this.f32821a = c1339d;
        this.f32822b = c1339d.f5504a;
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
        String str = this.f32822b;
        if (algorithmParameterSpec == null) {
            this.f32824d = new C1502n(new C4469b(InterfaceC5009m.f23642v0, new C4469b(InterfaceC11575d.f44751a)), new byte[0], "AES-KWP");
        } else {
            if (!(algorithmParameterSpec instanceof C1502n)) {
                throw new InvalidAlgorithmParameterException(AbstractC10177l0.m19441g(str, " can only accept KTSParameterSpec"));
            }
            this.f32824d = (C1502n) algorithmParameterSpec;
        }
        if (i11 == 3) {
            if (!(key instanceof BCCMCEPublicKey)) {
                throw new InvalidKeyException(AbstractC2834b.m8493j("Only a ", str, " public key can be used for wrapping"));
            }
            this.f32825e = (BCCMCEPublicKey) key;
            this.f32823c = new C8056e(secureRandom);
        } else {
            if (i11 != 4) {
                throw new InvalidParameterException("Cipher only valid for wrapping/unwrapping");
            }
            if (!(key instanceof BCCMCEPrivateKey)) {
                throw new InvalidKeyException(AbstractC2834b.m8493j("Only a ", str, " private key can be used for unwrapping"));
            }
            this.f32826f = (BCCMCEPrivateKey) key;
        }
        C1339d c1339d = this.f32821a;
        if (c1339d != null) {
            String str2 = C1490b.m3338a(c1339d.f5504a).f6002a;
            if (!str2.equals(key.getAlgorithm())) {
                throw new InvalidKeyException("cipher locked to ".concat(str2));
            }
        }
    }
}
