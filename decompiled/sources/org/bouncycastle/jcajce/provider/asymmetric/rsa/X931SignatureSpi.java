package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import g10.AbstractC5024i;
import g10.C5031p;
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
import l00.C6511v;
import l00.C6512w;
import l00.C6515z;
import o00.C7761z;

/* JADX INFO: loaded from: classes2.dex */
public class X931SignatureSpi extends SignatureSpi {

    /* JADX INFO: renamed from: a */
    public final C5031p f33281a;

    public static class RIPEMD128WithRSAEncryption extends X931SignatureSpi {
        public RIPEMD128WithRSAEncryption() {
            super(new C6511v(), new C7761z());
        }
    }

    public static class RIPEMD160WithRSAEncryption extends X931SignatureSpi {
        public RIPEMD160WithRSAEncryption() {
            super(new C6512w(), new C7761z());
        }
    }

    public static class SHA1WithRSAEncryption extends X931SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA1WithRSAEncryption() {
            super(new C6515z(), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class SHA224WithRSAEncryption extends X931SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA224WithRSAEncryption() {
            super(new C6477b0(), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class SHA256WithRSAEncryption extends X931SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA256WithRSAEncryption() {
            super(new C6479c0(), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class SHA384WithRSAEncryption extends X931SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA384WithRSAEncryption() {
            super(new C6481d0(), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class SHA512WithRSAEncryption extends X931SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA512WithRSAEncryption() {
            super(new C6485f0(), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class SHA512_224WithRSAEncryption extends X931SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA512_224WithRSAEncryption() {
            super(new C6487g0(224, 0), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class SHA512_256WithRSAEncryption extends X931SignatureSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SHA512_256WithRSAEncryption() {
            super(new C6487g0(256, 0), new C7761z());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class WhirlpoolWithRSAEncryption extends X931SignatureSpi {
        public WhirlpoolWithRSAEncryption() {
            super(new C6505p0(), new C7761z());
        }
    }

    public X931SignatureSpi(InterfaceC5263v interfaceC5263v, C7761z c7761z) {
        C5031p c5031p = new C5031p(0);
        c5031p.f23748d = c7761z;
        c5031p.f23747c = interfaceC5263v;
        Integer num = (Integer) AbstractC5024i.f23694a.get(interfaceC5263v.mo11224b());
        if (num != null) {
            c5031p.f23746b = num.intValue();
            this.f33281a = c5031p;
        } else {
            throw new IllegalArgumentException("no valid trailer for digest: " + interfaceC5263v.mo11224b());
        }
    }

    @Override // java.security.SignatureSpi
    public final Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey) {
        this.f33281a.mo1363a(true, RSAUtil.m16723c((RSAPrivateKey) privateKey));
    }

    @Override // java.security.SignatureSpi
    public final void engineInitVerify(PublicKey publicKey) {
        this.f33281a.mo1363a(false, RSAUtil.m16724d((RSAPublicKey) publicKey));
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        try {
            return this.f33281a.mo1373k();
        } catch (Exception e2) {
            throw new SignatureException(e2.toString());
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte b9) {
        this.f33281a.mo1366d(b9);
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) {
        return this.f33281a.mo1371i(bArr);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33281a.mo1367e(i11, i12, bArr);
    }
}
