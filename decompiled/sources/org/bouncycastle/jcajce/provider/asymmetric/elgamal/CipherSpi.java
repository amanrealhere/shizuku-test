package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import b50.AbstractC1071k;
import c10.C1346f0;
import c10.C1347f1;
import c10.C1349g0;
import c10.C1352h0;
import com.samsung.android.security.keystore.AttestationUtils;
import g20.InterfaceC5037d;
import g20.InterfaceC5038e;
import g20.InterfaceC5039f;
import h00.C5265x;
import h00.InterfaceC5226a;
import h00.InterfaceC5238g;
import h00.InterfaceC5263v;
import java.io.IOException;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import n00.C7436a;
import n00.C7437b;
import o00.C7744o;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import org.bouncycastle.jcajce.provider.util.DigestFactory;
import p042c2.C1422d1;
import p599yz.InterfaceC12916o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class CipherSpi extends BaseCipherSpi {

    /* JADX INFO: renamed from: b */
    public InterfaceC5226a f33122b;

    /* JADX INFO: renamed from: c */
    public OAEPParameterSpec f33123c;

    /* JADX INFO: renamed from: d */
    public AlgorithmParameters f33124d;

    /* JADX INFO: renamed from: e */
    public final BaseCipherSpi.ErasableOutputStream f33125e = new BaseCipherSpi.ErasableOutputStream();

    public static class NoPadding extends CipherSpi {
        public NoPadding() {
            super(new C7744o());
        }
    }

    public static class PKCS1v1_5Padding extends CipherSpi {
        public PKCS1v1_5Padding() {
            super(new C7437b(new C7744o()));
        }
    }

    public CipherSpi(InterfaceC5226a interfaceC5226a) {
        this.f33122b = interfaceC5226a;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m16705a() {
        BaseCipherSpi.ErasableOutputStream erasableOutputStream = this.f33125e;
        try {
            try {
                try {
                    byte[] bArrMo3111e = this.f33122b.mo3111e(0, erasableOutputStream.size(), erasableOutputStream.m16727d());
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

    /* JADX INFO: renamed from: b */
    public final void m16706b(OAEPParameterSpec oAEPParameterSpec) throws NoSuchPaddingException {
        MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters();
        InterfaceC5263v interfaceC5263vM16928a = DigestFactory.m16928a(mGF1ParameterSpec.getDigestAlgorithm());
        if (interfaceC5263vM16928a != null) {
            this.f33122b = new C1422d1(new C7744o(), interfaceC5263vM16928a, interfaceC5263vM16928a, ((PSource.PSpecified) oAEPParameterSpec.getPSource()).getValue());
            this.f33123c = oAEPParameterSpec;
        } else {
            throw new NoSuchPaddingException("no match on OAEP constructor for digest algorithm: " + mGF1ParameterSpec.getDigestAlgorithm());
        }
    }

    @Override // javax.crypto.CipherSpi
    public final int engineDoFinal(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException, ShortBufferException {
        if (this.f33122b.mo3112f() + i13 > bArr2.length) {
            throw new ShortBufferException("output buffer too short for input.");
        }
        BaseCipherSpi.ErasableOutputStream erasableOutputStream = this.f33125e;
        if (bArr != null) {
            erasableOutputStream.write(bArr, i11, i12);
        }
        if (this.f33122b instanceof C7744o) {
            if (erasableOutputStream.size() > this.f33122b.mo3110d() + 1) {
                throw new ArrayIndexOutOfBoundsException("too much data for ElGamal block");
            }
        } else if (erasableOutputStream.size() > this.f33122b.mo3110d()) {
            throw new ArrayIndexOutOfBoundsException("too much data for ElGamal block");
        }
        byte[] bArrM16705a = m16705a();
        for (int i14 = 0; i14 != bArrM16705a.length; i14++) {
            bArr2[i13 + i14] = bArrM16705a[i14];
        }
        return bArrM16705a.length;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetBlockSize() {
        return this.f33122b.mo3110d();
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetKeySize(Key key) {
        BigInteger p3;
        if (key instanceof InterfaceC5037d) {
            p3 = ((InterfaceC5037d) key).getParameters().f24528a;
        } else {
            if (!(key instanceof DHKey)) {
                throw new IllegalArgumentException("not an ElGamal key!");
            }
            p3 = ((DHKey) key).getParams().getP();
        }
        return p3.bitLength();
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetOutputSize(int i11) {
        return this.f33122b.mo3112f();
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final AlgorithmParameters engineGetParameters() {
        if (this.f33124d == null && this.f33123c != null) {
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("OAEP", (Provider) this.f33303a.f21320b);
                this.f33124d = algorithmParameters;
                algorithmParameters.init(this.f33123c);
            } catch (Exception e2) {
                throw new RuntimeException(e2.toString());
            }
        }
        return this.f33124d;
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("can't handle parameters in ElGamal");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final void engineSetMode(String str) throws NoSuchAlgorithmException {
        String strM2680h = AbstractC1071k.m2680h(str);
        if (!strM2680h.equals("NONE") && !strM2680h.equals("ECB")) {
            throw new NoSuchAlgorithmException("can't support mode ".concat(str));
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final void engineSetPadding(String str) throws NoSuchPaddingException {
        String strM2680h = AbstractC1071k.m2680h(str);
        if (strM2680h.equals("NOPADDING")) {
            this.f33122b = new C7744o();
            return;
        }
        if (strM2680h.equals("PKCS1PADDING")) {
            this.f33122b = new C7437b(new C7744o());
            return;
        }
        if (strM2680h.equals("ISO9796-1PADDING")) {
            this.f33122b = new C7436a(new C7744o());
            return;
        }
        if (strM2680h.equals("OAEPPADDING")) {
            m16706b(OAEPParameterSpec.DEFAULT);
            return;
        }
        if (strM2680h.equals("OAEPWITHMD5ANDMGF1PADDING")) {
            m16706b(new OAEPParameterSpec("MD5", "MGF1", new MGF1ParameterSpec("MD5"), PSource.PSpecified.DEFAULT));
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA1ANDMGF1PADDING")) {
            m16706b(OAEPParameterSpec.DEFAULT);
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA224ANDMGF1PADDING")) {
            m16706b(new OAEPParameterSpec("SHA-224", "MGF1", new MGF1ParameterSpec("SHA-224"), PSource.PSpecified.DEFAULT));
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA256ANDMGF1PADDING")) {
            m16706b(new OAEPParameterSpec(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA384ANDMGF1PADDING")) {
            m16706b(new OAEPParameterSpec("SHA-384", "MGF1", MGF1ParameterSpec.SHA384, PSource.PSpecified.DEFAULT));
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA512ANDMGF1PADDING")) {
            m16706b(new OAEPParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, PSource.PSpecified.DEFAULT));
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA3-224ANDMGF1PADDING")) {
            m16706b(new OAEPParameterSpec("SHA3-224", "MGF1", new MGF1ParameterSpec("SHA3-224"), PSource.PSpecified.DEFAULT));
            return;
        }
        if (strM2680h.equals("OAEPWITHSHA3-256ANDMGF1PADDING")) {
            m16706b(new OAEPParameterSpec("SHA3-256", "MGF1", new MGF1ParameterSpec("SHA3-256"), PSource.PSpecified.DEFAULT));
        } else if (strM2680h.equals("OAEPWITHSHA3-384ANDMGF1PADDING")) {
            m16706b(new OAEPParameterSpec("SHA3-384", "MGF1", new MGF1ParameterSpec("SHA3-384"), PSource.PSpecified.DEFAULT));
        } else {
            if (!strM2680h.equals("OAEPWITHSHA3-512ANDMGF1PADDING")) {
                throw new NoSuchPaddingException(str.concat(" unavailable with ElGamal."));
            }
            m16706b(new OAEPParameterSpec("SHA3-512", "MGF1", new MGF1ParameterSpec("SHA3-512"), PSource.PSpecified.DEFAULT));
        }
    }

    @Override // javax.crypto.CipherSpi
    public final int engineUpdate(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException {
        this.f33125e.write(bArr, i11, i12);
        return 0;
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
        this.f33125e.write(bArr, i11, i12);
        return null;
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineDoFinal(byte[] bArr, int i11, int i12) throws IOException {
        BaseCipherSpi.ErasableOutputStream erasableOutputStream = this.f33125e;
        if (bArr != null) {
            erasableOutputStream.write(bArr, i11, i12);
        }
        if (this.f33122b instanceof C7744o) {
            if (erasableOutputStream.size() > this.f33122b.mo3110d() + 1) {
                throw new ArrayIndexOutOfBoundsException("too much data for ElGamal block");
            }
        } else if (erasableOutputStream.size() > this.f33122b.mo3110d()) {
            throw new ArrayIndexOutOfBoundsException("too much data for ElGamal block");
        }
        return m16705a();
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        InterfaceC5238g c1349g0;
        if (key instanceof DHPublicKey) {
            PublicKey publicKey = (PublicKey) key;
            if (publicKey instanceof InterfaceC5039f) {
                InterfaceC5039f interfaceC5039f = (InterfaceC5039f) publicKey;
                c1349g0 = new C1352h0(interfaceC5039f.getY(), new C1346f0(0, interfaceC5039f.getParameters().f24528a, interfaceC5039f.getParameters().f24529b));
            } else {
                if (!(publicKey instanceof DHPublicKey)) {
                    throw new InvalidKeyException("can't identify public key for El Gamal.");
                }
                DHPublicKey dHPublicKey = (DHPublicKey) publicKey;
                c1349g0 = new C1352h0(dHPublicKey.getY(), new C1346f0(0, dHPublicKey.getParams().getP(), dHPublicKey.getParams().getG()));
            }
        } else if (key instanceof DHPrivateKey) {
            PrivateKey privateKey = (PrivateKey) key;
            if (privateKey instanceof InterfaceC5038e) {
                InterfaceC5038e interfaceC5038e = (InterfaceC5038e) privateKey;
                c1349g0 = new C1349g0(interfaceC5038e.getX(), new C1346f0(0, interfaceC5038e.getParameters().f24528a, interfaceC5038e.getParameters().f24529b));
            } else if (privateKey instanceof DHPrivateKey) {
                DHPrivateKey dHPrivateKey = (DHPrivateKey) privateKey;
                c1349g0 = new C1349g0(dHPrivateKey.getX(), new C1346f0(0, dHPrivateKey.getParams().getP(), dHPrivateKey.getParams().getG()));
            } else {
                throw new InvalidKeyException("can't identify private key for El Gamal.");
            }
        } else {
            throw new InvalidKeyException("unknown key type passed to ElGamal");
        }
        if (algorithmParameterSpec instanceof OAEPParameterSpec) {
            OAEPParameterSpec oAEPParameterSpec = (OAEPParameterSpec) algorithmParameterSpec;
            this.f33123c = oAEPParameterSpec;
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
            this.f33122b = new C1422d1(new C7744o(), interfaceC5263vM16928a, interfaceC5263vM16928a2, ((PSource.PSpecified) oAEPParameterSpec.getPSource()).getValue());
        } else if (algorithmParameterSpec != null) {
            throw new InvalidAlgorithmParameterException("unknown parameter type.");
        }
        if (secureRandom != null) {
            c1349g0 = new C1347f1(c1349g0, secureRandom);
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new InvalidParameterException(AbstractC8471a.m17546g(i11, "unknown opmode ", " passed to ElGamal"));
                    }
                }
            }
            this.f33122b.mo3107a(false, c1349g0);
            return;
        }
        this.f33122b.mo3107a(true, c1349g0);
    }
}
