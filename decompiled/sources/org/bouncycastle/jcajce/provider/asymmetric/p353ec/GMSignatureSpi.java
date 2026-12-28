package org.bouncycastle.jcajce.provider.asymmetric.p353ec;

import c10.C1347f1;
import d20.C3821a;
import g10.C5030o;
import h00.C5240h;
import h00.InterfaceC5238g;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import l00.C6479c0;
import l00.C6491i0;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;

/* JADX INFO: loaded from: classes2.dex */
public class GMSignatureSpi extends SignatureSpi {

    /* JADX INFO: renamed from: a */
    public final C5030o f32986a;

    public static class sha256WithSM2 extends GMSignatureSpi {
        public sha256WithSM2() {
            super(new C5030o(new C6479c0()));
        }
    }

    public static class sm3WithSM2 extends GMSignatureSpi {
        public sm3WithSM2() {
            super(new C5030o(new C6491i0()));
        }
    }

    public GMSignatureSpi(C5030o c5030o) {
        new C3821a();
        this.f32986a = c5030o;
    }

    @Override // java.security.SignatureSpi
    public final Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineGetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        InterfaceC5238g interfaceC5238gM16742b = ECUtil.m16742b(privateKey);
        SecureRandom secureRandom = ((SignatureSpi) this).appRandom;
        if (secureRandom != null) {
            interfaceC5238gM16742b = new C1347f1(interfaceC5238gM16742b, secureRandom);
        }
        this.f32986a.mo1363a(true, interfaceC5238gM16742b);
    }

    @Override // java.security.SignatureSpi
    public final void engineInitVerify(PublicKey publicKey) {
        this.f32986a.mo1363a(false, ECUtils.m16676b(publicKey));
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        try {
            return this.f32986a.mo1373k();
        } catch (C5240h e2) {
            throw new SignatureException("unable to create signature: " + e2.getMessage());
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte b9) {
        this.f32986a.mo1366d(b9);
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) {
        return this.f32986a.mo1371i(bArr);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("only SM2ParameterSpec supported");
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f32986a.mo1367e(i11, i12, bArr);
    }
}
