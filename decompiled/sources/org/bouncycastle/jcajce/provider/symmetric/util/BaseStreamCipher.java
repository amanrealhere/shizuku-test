package org.bouncycastle.jcajce.provider.symmetric.util;

import b50.AbstractC1064d;
import c10.C1344e1;
import c10.C1388t0;
import com.samsung.android.ocr.AbstractC2834b;
import d20.C3821a;
import h00.AbstractC5254o;
import h00.C5258q;
import h00.InterfaceC5238g;
import h00.InterfaceC5253n0;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import p410qz.C8783q;
import y10.C12233f;

/* JADX INFO: loaded from: classes2.dex */
public class BaseStreamCipher extends BaseWrapCipher implements PBE {

    /* JADX INFO: renamed from: j */
    public final InterfaceC5253n0 f33671j;

    /* JADX INFO: renamed from: k */
    public final int f33672k;

    /* JADX INFO: renamed from: l */
    public final int f33673l;

    /* JADX INFO: renamed from: m */
    public C1344e1 f33674m;

    /* JADX INFO: renamed from: n */
    public final int f33675n;

    /* JADX INFO: renamed from: i */
    public final Class[] f33670i = {RC2ParameterSpec.class, RC5ParameterSpec.class, IvParameterSpec.class, PBEParameterSpec.class};

    /* JADX INFO: renamed from: o */
    public PBEParameterSpec f33676o = null;

    /* JADX INFO: renamed from: p */
    public String f33677p = null;

    public BaseStreamCipher(InterfaceC5253n0 interfaceC5253n0, int i11, int i12, int i13) {
        this.f33671j = interfaceC5253n0;
        this.f33675n = i11;
        this.f33672k = i12;
        this.f33673l = i13;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final int engineDoFinal(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws ShortBufferException {
        int i14;
        if (i13 + i12 > bArr2.length) {
            throw new ShortBufferException("output buffer too short for input.");
        }
        if (i12 != 0) {
            i14 = i12;
            this.f33671j.mo12717d(bArr, i11, i14, bArr2, i13);
        } else {
            i14 = i12;
        }
        this.f33671j.reset();
        return i14;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final int engineGetBlockSize() {
        return 0;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final byte[] engineGetIV() {
        C1344e1 c1344e1 = this.f33674m;
        if (c1344e1 != null) {
            return c1344e1.f5515a;
        }
        return null;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final int engineGetKeySize(Key key) {
        return key.getEncoded().length * 8;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final int engineGetOutputSize(int i11) {
        return i11;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final AlgorithmParameters engineGetParameters() {
        if (this.f33679b == null) {
            PBEParameterSpec pBEParameterSpec = this.f33676o;
            C3821a c3821a = this.f33685h;
            if (pBEParameterSpec != null) {
                try {
                    AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(this.f33677p, (Provider) c3821a.f21320b);
                    algorithmParameters.init(this.f33676o);
                    return algorithmParameters;
                } catch (Exception unused) {
                    return null;
                }
            }
            if (this.f33674m != null) {
                String strMo12720b = this.f33671j.mo12720b();
                if (strMo12720b.indexOf(47) >= 0) {
                    strMo12720b = strMo12720b.substring(0, strMo12720b.indexOf(47));
                }
                if (strMo12720b.startsWith("ChaCha7539")) {
                    strMo12720b = "ChaCha7539";
                } else if (strMo12720b.startsWith("Grain")) {
                    strMo12720b = "Grainv1";
                } else if (strMo12720b.startsWith("HC")) {
                    int iIndexOf = strMo12720b.indexOf(45);
                    strMo12720b = strMo12720b.substring(0, iIndexOf) + strMo12720b.substring(iIndexOf + 1);
                }
                try {
                    AlgorithmParameters algorithmParameters2 = AlgorithmParameters.getInstance(strMo12720b, (Provider) c3821a.f21320b);
                    this.f33679b = algorithmParameters2;
                    algorithmParameters2.init(new IvParameterSpec(this.f33674m.f5515a));
                } catch (Exception e2) {
                    throw new RuntimeException(e2.toString());
                }
            }
        }
        return this.f33679b;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec algorithmParameterSpecM16914a;
        if (algorithmParameters != null) {
            algorithmParameterSpecM16914a = SpecUtil.m16914a(algorithmParameters, this.f33670i);
            if (algorithmParameterSpecM16914a == null) {
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmParameters.toString());
            }
        } else {
            algorithmParameterSpecM16914a = null;
        }
        engineInit(i11, key, algorithmParameterSpecM16914a, secureRandom);
        this.f33679b = algorithmParameters;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final void engineSetMode(String str) throws NoSuchAlgorithmException {
        if (!str.equalsIgnoreCase("ECB") && !str.equals("NONE")) {
            throw new NoSuchAlgorithmException("can't support mode ".concat(str));
        }
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final void engineSetPadding(String str) throws NoSuchPaddingException {
        if (!str.equalsIgnoreCase("NoPadding")) {
            throw new NoSuchPaddingException(AbstractC2834b.m8493j("Padding ", str, " unknown."));
        }
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final int engineUpdate(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws ShortBufferException {
        if (i13 + i12 > bArr2.length) {
            throw new ShortBufferException("output buffer too short for input.");
        }
        try {
            this.f33671j.mo12717d(bArr, i11, i12, bArr2, i13);
            return i12;
        } catch (C5258q e2) {
            throw AbstractC1064d.m2614B(e2, e2.getMessage());
        }
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final byte[] engineDoFinal(byte[] bArr, int i11, int i12) {
        InterfaceC5253n0 interfaceC5253n0 = this.f33671j;
        if (i12 == 0) {
            interfaceC5253n0.reset();
            return new byte[0];
        }
        byte[] bArrEngineUpdate = engineUpdate(bArr, i11, i12);
        interfaceC5253n0.reset();
        return bArrEngineUpdate;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i11, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e2) {
            throw new InvalidKeyException(e2.getMessage());
        }
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final byte[] engineUpdate(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        this.f33671j.mo12717d(bArr, i11, i12, bArr2, 0);
        return bArr2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        InterfaceC5238g c1388t0;
        InterfaceC5238g interfaceC5238g;
        String strM18019E;
        PBEParameterSpec pBEParameterSpec;
        InterfaceC5238g interfaceC5238gM16912e;
        this.f33676o = null;
        this.f33677p = null;
        this.f33679b = null;
        if (!(key instanceof SecretKey)) {
            throw new InvalidKeyException("Key for algorithm " + key.getAlgorithm() + " not suitable for symmetric enryption.");
        }
        boolean z9 = key instanceof C12233f;
        int i12 = this.f33675n;
        InterfaceC5253n0 interfaceC5253n0 = this.f33671j;
        if (z9) {
            this.f33676o = (PBEParameterSpec) algorithmParameterSpec;
            c1388t0 = PBE.Util.m16913f(((C12233f) key).getEncoded(), 2, this.f33673l, this.f33672k, i12 * 8, this.f33676o, interfaceC5253n0.mo12720b());
        } else {
            if (key instanceof BCPBEKey) {
                BCPBEKey bCPBEKey = (BCPBEKey) key;
                InterfaceC5238g interfaceC5238g2 = bCPBEKey.f33633Q;
                C8783q c8783q = bCPBEKey.f33636c;
                BCPBEKey.m16885a(bCPBEKey);
                if (c8783q != null) {
                    BCPBEKey.m16885a(bCPBEKey);
                    strM18019E = c8783q.m18019E();
                } else {
                    strM18019E = bCPBEKey.f33635b;
                    BCPBEKey.m16885a(bCPBEKey);
                }
                this.f33677p = strM18019E;
                BCPBEKey.m16885a(bCPBEKey);
                if (interfaceC5238g2 != null) {
                    BCPBEKey.m16885a(bCPBEKey);
                    byte[] salt = bCPBEKey.getSalt();
                    int i13 = bCPBEKey.f33632M;
                    BCPBEKey.m16885a(bCPBEKey);
                    pBEParameterSpec = new PBEParameterSpec(salt, i13);
                    interfaceC5238gM16912e = interfaceC5238g2;
                } else {
                    if (!(algorithmParameterSpec instanceof PBEParameterSpec)) {
                        throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
                    }
                    pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
                    interfaceC5238gM16912e = PBE.Util.m16912e(bCPBEKey, pBEParameterSpec, interfaceC5253n0.mo12720b());
                }
                this.f33676o = pBEParameterSpec;
                int i14 = bCPBEKey.f33640s;
                BCPBEKey.m16885a(bCPBEKey);
                interfaceC5238g = interfaceC5238gM16912e;
                if (i14 != 0) {
                    this.f33674m = (C1344e1) interfaceC5238gM16912e;
                    interfaceC5238g = interfaceC5238gM16912e;
                }
            } else if (algorithmParameterSpec == null) {
                if (this.f33673l > 0) {
                    throw new InvalidKeyException("Algorithm requires a PBE key");
                }
                c1388t0 = new C1388t0(key.getEncoded());
            } else {
                if (!(algorithmParameterSpec instanceof IvParameterSpec)) {
                    throw new InvalidAlgorithmParameterException("unknown parameter type.");
                }
                C1344e1 c1344e1 = new C1344e1(new C1388t0(key.getEncoded()), ((IvParameterSpec) algorithmParameterSpec).getIV());
                this.f33674m = c1344e1;
                interfaceC5238g = c1344e1;
            }
            c1388t0 = interfaceC5238g;
        }
        InterfaceC5238g interfaceC5238g3 = c1388t0;
        if (i12 != 0) {
            boolean z11 = c1388t0 instanceof C1344e1;
            interfaceC5238g3 = c1388t0;
            if (!z11) {
                if (secureRandom == null) {
                    secureRandom = AbstractC5254o.m12722b();
                }
                if (i11 != 1 && i11 != 3) {
                    throw new InvalidAlgorithmParameterException("no IV set when one expected");
                }
                byte[] bArr = new byte[i12];
                secureRandom.nextBytes(bArr);
                C1344e1 c1344e2 = new C1344e1(c1388t0, bArr, 0, i12);
                this.f33674m = c1344e2;
                interfaceC5238g3 = c1344e2;
            }
        }
        try {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            throw new InvalidParameterException("unknown opmode " + i11 + " passed");
                        }
                    }
                }
                interfaceC5253n0.mo12719a(false, interfaceC5238g3);
                return;
            }
            interfaceC5253n0.mo12719a(true, interfaceC5238g3);
        } catch (Exception e2) {
            throw new InvalidKeyException(e2.getMessage());
        }
    }
}
