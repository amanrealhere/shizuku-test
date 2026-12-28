package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1347f1;
import c10.C1368m1;
import com.samsung.android.security.keystore.AttestationUtils;
import d20.C3821a;
import h00.AbstractC5254o;
import h00.C5265x;
import h00.InterfaceC5226a;
import h00.InterfaceC5238g;
import h00.InterfaceC5263v;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.interfaces.RSAKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import n00.C7436a;
import o00.C7761z;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import org.bouncycastle.jcajce.provider.util.DigestFactory;
import p042c2.C1422d1;
import p599yz.InterfaceC12916o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class CipherSpi extends BaseCipherSpi {

    /* JADX INFO: renamed from: b */
    public final C3821a f33233b;

    /* JADX INFO: renamed from: c */
    public InterfaceC5226a f33234c;

    /* JADX INFO: renamed from: d */
    public OAEPParameterSpec f33235d;

    /* JADX INFO: renamed from: e */
    public AlgorithmParameters f33236e;

    /* JADX INFO: renamed from: f */
    public boolean f33237f;

    /* JADX INFO: renamed from: g */
    public boolean f33238g;

    /* JADX INFO: renamed from: h */
    public final BaseCipherSpi.ErasableOutputStream f33239h;

    /* JADX INFO: renamed from: i */
    public InterfaceC5238g f33240i;

    public static class ISO9796d1Padding extends CipherSpi {
        public ISO9796d1Padding() {
            super(new C7436a(new C7761z()));
        }
    }

    public static class NoPadding extends CipherSpi {
        public NoPadding() {
            super(new C7761z());
        }
    }

    public static class OAEPPadding extends CipherSpi {
        public OAEPPadding() {
            OAEPParameterSpec oAEPParameterSpec = OAEPParameterSpec.DEFAULT;
        }
    }

    public static class PKCS1v1_5Padding extends CipherSpi {
        public PKCS1v1_5Padding() {
            super(new CustomPKCS1Encoding(new C7761z()));
        }
    }

    public static class PKCS1v1_5Padding_PrivateOnly extends CipherSpi {
        public PKCS1v1_5Padding_PrivateOnly() {
            super(false, true, new CustomPKCS1Encoding(new C7761z()));
        }
    }

    public static class PKCS1v1_5Padding_PublicOnly extends CipherSpi {
        public PKCS1v1_5Padding_PublicOnly() {
            super(true, false, new CustomPKCS1Encoding(new C7761z()));
        }
    }

    public CipherSpi() {
        OAEPParameterSpec oAEPParameterSpec = OAEPParameterSpec.DEFAULT;
        this.f33233b = new C3821a();
        this.f33237f = false;
        this.f33238g = false;
        this.f33239h = new BaseCipherSpi.ErasableOutputStream();
        this.f33240i = null;
        try {
            m16718a(oAEPParameterSpec);
        } catch (NoSuchPaddingException e2) {
            throw AbstractC1064d.m2613A(e2, e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m16718a(OAEPParameterSpec oAEPParameterSpec) throws NoSuchPaddingException {
        MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters();
        InterfaceC5263v interfaceC5263vM16928a = DigestFactory.m16928a(mGF1ParameterSpec.getDigestAlgorithm());
        if (interfaceC5263vM16928a != null) {
            this.f33234c = new C1422d1(new C7761z(), interfaceC5263vM16928a, interfaceC5263vM16928a, ((PSource.PSpecified) oAEPParameterSpec.getPSource()).getValue());
            this.f33235d = oAEPParameterSpec;
        } else {
            throw new NoSuchPaddingException("no match on OAEP constructor for digest algorithm: " + mGF1ParameterSpec.getDigestAlgorithm());
        }
    }

    @Override // javax.crypto.CipherSpi
    public final int engineDoFinal(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException, ShortBufferException {
        if (i13 > bArr2.length - engineGetOutputSize(bArr == null ? 0 : i12)) {
            throw new ShortBufferException("output buffer too short for input.");
        }
        byte[] bArrEngineDoFinal = engineDoFinal(bArr, i11, i12);
        System.arraycopy(bArrEngineDoFinal, 0, bArr2, i13, bArrEngineDoFinal.length);
        return bArrEngineDoFinal.length;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetBlockSize() {
        try {
            return this.f33234c.mo3110d();
        } catch (NullPointerException e2) {
            throw AbstractC1064d.m2614B(e2, "RSA Cipher not initialised");
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetKeySize(Key key) {
        RSAKey rSAKey;
        if (key instanceof RSAPrivateKey) {
            rSAKey = (RSAPrivateKey) key;
        } else {
            if (!(key instanceof RSAPublicKey)) {
                throw new IllegalArgumentException("not an RSA key!");
            }
            rSAKey = (RSAPublicKey) key;
        }
        return rSAKey.getModulus().bitLength();
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetOutputSize(int i11) {
        try {
            return this.f33234c.mo3112f();
        } catch (NullPointerException e2) {
            throw AbstractC1064d.m2614B(e2, "RSA Cipher not initialised");
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final AlgorithmParameters engineGetParameters() {
        if (this.f33236e == null && this.f33235d != null) {
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("OAEP", (Provider) this.f33233b.f21320b);
                this.f33236e = algorithmParameters;
                algorithmParameters.init(this.f33235d);
            } catch (Exception e2) {
                throw new RuntimeException(e2.toString());
            }
        }
        return this.f33236e;
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec parameterSpec;
        if (algorithmParameters != null) {
            try {
                parameterSpec = algorithmParameters.getParameterSpec(OAEPParameterSpec.class);
            } catch (InvalidParameterSpecException e2) {
                throw new InvalidAlgorithmParameterException("cannot recognise parameters: " + e2.toString(), e2);
            }
        } else {
            parameterSpec = null;
        }
        this.f33236e = algorithmParameters;
        engineInit(i11, key, parameterSpec, secureRandom);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final void engineSetMode(String str) throws NoSuchAlgorithmException {
        String strM2680h = AbstractC1071k.m2680h(str);
        if (strM2680h.equals("NONE") || strM2680h.equals("ECB")) {
            return;
        }
        if (strM2680h.equals("1")) {
            this.f33238g = true;
            this.f33237f = false;
        } else {
            if (!strM2680h.equals("2")) {
                throw new NoSuchAlgorithmException("can't support mode ".concat(str));
            }
            this.f33238g = false;
            this.f33237f = true;
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final void engineSetPadding(String str) throws NoSuchPaddingException {
        String strM2680h = AbstractC1071k.m2680h(str);
        if (strM2680h.equals("NOPADDING")) {
            this.f33234c = new C7761z();
            return;
        }
        if (strM2680h.equals("PKCS1PADDING")) {
            this.f33234c = new CustomPKCS1Encoding(new C7761z());
            return;
        }
        if (strM2680h.equals("ISO9796-1PADDING")) {
            this.f33234c = new C7436a(new C7761z());
            return;
        }
        if (strM2680h.equals("OAEPWITHMD5ANDMGF1PADDING")) {
            m16718a(new OAEPParameterSpec("MD5", "MGF1", new MGF1ParameterSpec("MD5"), PSource.PSpecified.DEFAULT));
            return;
        }
        if (strM2680h.equals("OAEPPADDING")) {
            m16718a(OAEPParameterSpec.DEFAULT);
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA1ANDMGF1PADDING") || strM2680h.equals("OAEPWITHSHA-1ANDMGF1PADDING")) {
            m16718a(OAEPParameterSpec.DEFAULT);
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA224ANDMGF1PADDING") || strM2680h.equals("OAEPWITHSHA-224ANDMGF1PADDING")) {
            m16718a(new OAEPParameterSpec("SHA-224", "MGF1", new MGF1ParameterSpec("SHA-224"), PSource.PSpecified.DEFAULT));
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA256ANDMGF1PADDING") || strM2680h.equals("OAEPWITHSHA-256ANDMGF1PADDING")) {
            m16718a(new OAEPParameterSpec(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA384ANDMGF1PADDING") || strM2680h.equals("OAEPWITHSHA-384ANDMGF1PADDING")) {
            m16718a(new OAEPParameterSpec("SHA-384", "MGF1", MGF1ParameterSpec.SHA384, PSource.PSpecified.DEFAULT));
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA512ANDMGF1PADDING") || strM2680h.equals("OAEPWITHSHA-512ANDMGF1PADDING")) {
            m16718a(new OAEPParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, PSource.PSpecified.DEFAULT));
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA3-224ANDMGF1PADDING")) {
            m16718a(new OAEPParameterSpec("SHA3-224", "MGF1", new MGF1ParameterSpec("SHA3-224"), PSource.PSpecified.DEFAULT));
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA3-256ANDMGF1PADDING")) {
            m16718a(new OAEPParameterSpec("SHA3-256", "MGF1", new MGF1ParameterSpec("SHA3-256"), PSource.PSpecified.DEFAULT));
        } else if (strM2680h.equals("OAEPWITHSHA3-384ANDMGF1PADDING")) {
            m16718a(new OAEPParameterSpec("SHA3-384", "MGF1", new MGF1ParameterSpec("SHA3-384"), PSource.PSpecified.DEFAULT));
        } else {
            if (!strM2680h.equals("OAEPWITHSHA3-512ANDMGF1PADDING")) {
                throw new NoSuchPaddingException(str.concat(" unavailable with RSA."));
            }
            m16718a(new OAEPParameterSpec("SHA3-512", "MGF1", new MGF1ParameterSpec("SHA3-512"), PSource.PSpecified.DEFAULT));
        }
    }

    @Override // javax.crypto.CipherSpi
    public final int engineUpdate(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException {
        engineUpdate(bArr, i11, i12);
        return 0;
    }

    public CipherSpi(InterfaceC5226a interfaceC5226a) {
        this.f33233b = new C3821a();
        this.f33237f = false;
        this.f33238g = false;
        this.f33239h = new BaseCipherSpi.ErasableOutputStream();
        this.f33240i = null;
        this.f33234c = interfaceC5226a;
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineDoFinal(byte[] bArr, int i11, int i12) throws IOException {
        if (bArr != null) {
            engineUpdate(bArr, i11, i12);
        }
        BaseCipherSpi.ErasableOutputStream erasableOutputStream = this.f33239h;
        try {
            try {
                try {
                    byte[] bArrMo3111e = this.f33234c.mo3111e(0, erasableOutputStream.size(), erasableOutputStream.m16727d());
                    if (bArrMo3111e == null) {
                        throw new BadBlockException(null, "unable to decrypt block");
                    }
                    erasableOutputStream.m16726a();
                    return bArrMo3111e;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new BadBlockException(e2, "unable to decrypt block");
                }
            } catch (C5265x e11) {
                throw new BadBlockException(e11, "unable to decrypt block");
            }
        } catch (Throwable th2) {
            erasableOutputStream.m16726a();
            throw th2;
        }
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i11, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e2) {
            throw new InvalidKeyException("Eeeek! " + e2.toString(), e2);
        }
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineUpdate(byte[] bArr, int i11, int i12) throws IOException {
        InterfaceC5226a interfaceC5226a = this.f33234c;
        int iMo3110d = interfaceC5226a instanceof C7761z ? ((C7761z) interfaceC5226a).mo3110d() + 1 : interfaceC5226a.mo3110d();
        BaseCipherSpi.ErasableOutputStream erasableOutputStream = this.f33239h;
        if (i12 > iMo3110d - erasableOutputStream.size()) {
            throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        }
        erasableOutputStream.write(bArr, i11, i12);
        return null;
    }

    public CipherSpi(boolean z9, boolean z11, InterfaceC5226a interfaceC5226a) {
        this.f33233b = new C3821a();
        this.f33237f = false;
        this.f33238g = false;
        this.f33239h = new BaseCipherSpi.ErasableOutputStream();
        this.f33240i = null;
        this.f33237f = z9;
        this.f33238g = z11;
        this.f33234c = interfaceC5226a;
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        C1368m1 c1368m1M16723c;
        if (algorithmParameterSpec != null && !(algorithmParameterSpec instanceof OAEPParameterSpec)) {
            throw new InvalidAlgorithmParameterException("unknown parameter type: ".concat(algorithmParameterSpec.getClass().getName()));
        }
        if (key instanceof RSAPublicKey) {
            if (this.f33238g && i11 == 1) {
                throw new InvalidKeyException("mode 1 requires RSAPrivateKey");
            }
            c1368m1M16723c = RSAUtil.m16724d((RSAPublicKey) key);
        } else {
            if (!(key instanceof RSAPrivateKey)) {
                throw new InvalidKeyException("unknown key type passed to RSA");
            }
            if (this.f33237f && i11 == 1) {
                throw new InvalidKeyException("mode 2 requires RSAPublicKey");
            }
            c1368m1M16723c = RSAUtil.m16723c((RSAPrivateKey) key);
        }
        this.f33240i = c1368m1M16723c;
        if (algorithmParameterSpec instanceof OAEPParameterSpec) {
            OAEPParameterSpec oAEPParameterSpec = (OAEPParameterSpec) algorithmParameterSpec;
            this.f33235d = oAEPParameterSpec;
            if (!oAEPParameterSpec.getMGFAlgorithm().equalsIgnoreCase("MGF1") && !oAEPParameterSpec.getMGFAlgorithm().equals(InterfaceC12916o.f47741T0.m18019E())) {
                throw new InvalidAlgorithmParameterException("unknown mask generation function specified");
            }
            if (!(oAEPParameterSpec.getMGFParameters() instanceof MGF1ParameterSpec)) {
                throw new InvalidAlgorithmParameterException("unkown MGF parameters");
            }
            InterfaceC5263v interfaceC5263vM16928a = DigestFactory.m16928a(oAEPParameterSpec.getDigestAlgorithm());
            if (interfaceC5263vM16928a == null) {
                throw new InvalidAlgorithmParameterException("no match on digest algorithm: " + oAEPParameterSpec.getDigestAlgorithm());
            }
            MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters();
            InterfaceC5263v interfaceC5263vM16928a2 = DigestFactory.m16928a(mGF1ParameterSpec.getDigestAlgorithm());
            if (interfaceC5263vM16928a2 == null) {
                throw new InvalidAlgorithmParameterException("no match on MGF digest algorithm: " + mGF1ParameterSpec.getDigestAlgorithm());
            }
            this.f33234c = new C1422d1(new C7761z(), interfaceC5263vM16928a, interfaceC5263vM16928a2, ((PSource.PSpecified) oAEPParameterSpec.getPSource()).getValue());
        }
        InterfaceC5238g interfaceC5238g = this.f33240i;
        this.f33240i = secureRandom != null ? new C1347f1(interfaceC5238g, secureRandom) : new C1347f1(interfaceC5238g, AbstractC5254o.m12722b());
        this.f33239h.reset();
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new InvalidParameterException(AbstractC8471a.m17546g(i11, "unknown opmode ", " passed to RSA"));
                    }
                }
            }
            this.f33234c.mo3107a(false, this.f33240i);
            return;
        }
        this.f33234c.mo3107a(true, this.f33240i);
    }
}
