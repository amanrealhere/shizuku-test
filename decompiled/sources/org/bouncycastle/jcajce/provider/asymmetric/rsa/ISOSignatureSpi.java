package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import g10.C5023h;
import h00.InterfaceC5263v;
import j10.AbstractC5985a;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import l00.C6477b0;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6485f0;
import l00.C6487g0;
import l00.C6505p0;
import l00.C6507r;
import l00.C6512w;
import l00.C6515z;
import o00.C7761z;

/* JADX INFO: loaded from: classes2.dex */
public class ISOSignatureSpi extends SignatureSpi {

    /* JADX INFO: renamed from: a */
    public final C5023h f33250a;

    public static class MD5WithRSAEncryption extends ISOSignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MD5WithRSAEncryption() {
            super(new C6507r(), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class RIPEMD160WithRSAEncryption extends ISOSignatureSpi {
        public RIPEMD160WithRSAEncryption() {
            super(new C6512w(), new C7761z());
        }
    }

    public static class SHA1WithRSAEncryption extends ISOSignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA1WithRSAEncryption() {
            super(new C6515z(), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class SHA224WithRSAEncryption extends ISOSignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA224WithRSAEncryption() {
            super(new C6477b0(), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class SHA256WithRSAEncryption extends ISOSignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA256WithRSAEncryption() {
            super(new C6479c0(), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class SHA384WithRSAEncryption extends ISOSignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA384WithRSAEncryption() {
            super(new C6481d0(), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class SHA512WithRSAEncryption extends ISOSignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA512WithRSAEncryption() {
            super(new C6485f0(), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class SHA512_224WithRSAEncryption extends ISOSignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA512_224WithRSAEncryption() {
            super(new C6487g0(224, 0), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class SHA512_256WithRSAEncryption extends ISOSignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA512_256WithRSAEncryption() {
            super(new C6487g0(256, 0), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class WhirlpoolWithRSAEncryption extends ISOSignatureSpi {
        public WhirlpoolWithRSAEncryption() {
            super(new C6505p0(), new C7761z());
        }
    }

    public ISOSignatureSpi(InterfaceC5263v interfaceC5263v, C7761z c7761z) {
        C5023h c5023h = new C5023h();
        c5023h.f23688b = c7761z;
        c5023h.f23687a = interfaceC5263v;
        c5023h.f23689c = 188;
        this.f33250a = c5023h;
    }

    @Override // java.security.SignatureSpi
    public final Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey) {
        this.f33250a.mo1363a(true, RSAUtil.m16723c((RSAPrivateKey) privateKey));
    }

    @Override // java.security.SignatureSpi
    public final void engineInitVerify(PublicKey publicKey) {
        this.f33250a.mo1363a(false, RSAUtil.m16724d((RSAPublicKey) publicKey));
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        try {
            return this.f33250a.mo1373k();
        } catch (Exception e2) {
            throw new SignatureException(e2.toString());
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte b9) {
        this.f33250a.mo1366d(b9);
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) {
        return this.f33250a.mo1371i(bArr);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33250a.mo1367e(i11, i12, bArr);
    }
}
