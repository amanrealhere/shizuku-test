package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import aq.C0726b0;
import c10.C1347f1;
import c10.C1372o;
import c10.C1375p;
import c10.C1378q;
import f00.C4478f0;
import f00.InterfaceC4496o0;
import g10.C5027l;
import h00.InterfaceC5238g;
import h00.InterfaceC5263v;
import j10.AbstractC5985a;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import l00.C6477b0;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6485f0;
import l00.C6509t;
import l00.C6512w;
import l00.C6515z;
import p004a3.C0076d;
import p410qz.C8783q;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class DSASigner extends SignatureSpi implements InterfaceC12916o, InterfaceC4496o0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5263v f32925a;

    /* JADX INFO: renamed from: b */
    public final C0076d f32926b;

    /* JADX INFO: renamed from: c */
    public final C5027l f32927c = C5027l.f23721c;

    /* JADX INFO: renamed from: d */
    public SecureRandom f32928d;

    public static class detDSA extends DSASigner {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public detDSA() {
            super(new C6515z(), new C0076d(new C0726b0(new C6515z()), 16));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class detDSA224 extends DSASigner {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public detDSA224() {
            super(new C6477b0(), new C0076d(new C0726b0(new C6477b0()), 16));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class detDSA256 extends DSASigner {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public detDSA256() {
            super(new C6479c0(), new C0076d(new C0726b0(new C6479c0()), 16));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class detDSA384 extends DSASigner {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public detDSA384() {
            super(new C6481d0(), new C0076d(new C0726b0(new C6481d0()), 16));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class detDSA512 extends DSASigner {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public detDSA512() {
            super(new C6485f0(), new C0076d(new C0726b0(new C6485f0()), 16));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class detDSASha3_224 extends DSASigner {
        public detDSASha3_224() {
            super(AbstractC5985a.m13688a(), new C0076d(new C0726b0(AbstractC5985a.m13688a()), 16));
        }
    }

    public static class detDSASha3_256 extends DSASigner {
        public detDSASha3_256() {
            super(AbstractC5985a.m13689b(), new C0076d(new C0726b0(AbstractC5985a.m13689b()), 16));
        }
    }

    public static class detDSASha3_384 extends DSASigner {
        public detDSASha3_384() {
            super(AbstractC5985a.m13690c(), new C0076d(new C0726b0(AbstractC5985a.m13690c()), 16));
        }
    }

    public static class detDSASha3_512 extends DSASigner {
        public detDSASha3_512() {
            super(AbstractC5985a.m13691d(), new C0076d(new C0726b0(AbstractC5985a.m13691d()), 16));
        }
    }

    public static class dsa224 extends DSASigner {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public dsa224() {
            super(new C6477b0(), new C0076d(16));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class dsa256 extends DSASigner {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public dsa256() {
            super(new C6479c0(), new C0076d(16));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class dsa384 extends DSASigner {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public dsa384() {
            super(new C6481d0(), new C0076d(16));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class dsa512 extends DSASigner {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public dsa512() {
            super(new C6485f0(), new C0076d(16));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class dsaRMD160 extends DSASigner {
        public dsaRMD160() {
            super(new C6512w(), new C0076d(16));
        }
    }

    public static class dsaSha3_224 extends DSASigner {
        public dsaSha3_224() {
            super(AbstractC5985a.m13688a(), new C0076d(16));
        }
    }

    public static class dsaSha3_256 extends DSASigner {
        public dsaSha3_256() {
            super(AbstractC5985a.m13689b(), new C0076d(16));
        }
    }

    public static class dsaSha3_384 extends DSASigner {
        public dsaSha3_384() {
            super(AbstractC5985a.m13690c(), new C0076d(16));
        }
    }

    public static class dsaSha3_512 extends DSASigner {
        public dsaSha3_512() {
            super(AbstractC5985a.m13691d(), new C0076d(16));
        }
    }

    public static class noneDSA extends DSASigner {
        public noneDSA() {
            super(new C6509t(), new C0076d(16));
        }
    }

    public static class stdDSA extends DSASigner {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public stdDSA() {
            super(new C6515z(), new C0076d(16));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public DSASigner(InterfaceC5263v interfaceC5263v, C0076d c0076d) {
        this.f32925a = interfaceC5263v;
        this.f32926b = c0076d;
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
        C8783q[] c8783qArr = DSAUtil.f32929a;
        if (!(privateKey instanceof DSAPrivateKey)) {
            throw new InvalidKeyException("can't identify DSA private key.");
        }
        DSAPrivateKey dSAPrivateKey = (DSAPrivateKey) privateKey;
        InterfaceC5238g c1375p = new C1375p(dSAPrivateKey.getX(), new C1372o(dSAPrivateKey.getParams().getP(), dSAPrivateKey.getParams().getQ(), dSAPrivateKey.getParams().getG()));
        SecureRandom secureRandom = this.f32928d;
        if (secureRandom != null) {
            c1375p = new C1347f1(c1375p, secureRandom);
        }
        this.f32925a.reset();
        this.f32926b.mo208a(true, c1375p);
    }

    @Override // java.security.SignatureSpi
    public final void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        C1378q c1378q;
        C8783q[] c8783qArr = DSAUtil.f32929a;
        if (publicKey instanceof BCDSAPublicKey) {
            c1378q = ((BCDSAPublicKey) publicKey).f32923b;
        } else if (publicKey instanceof DSAPublicKey) {
            c1378q = new BCDSAPublicKey((DSAPublicKey) publicKey).f32923b;
        } else {
            try {
                c1378q = new BCDSAPublicKey(C4478f0.m11895q(publicKey.getEncoded())).f32923b;
            } catch (Exception unused) {
                throw new InvalidKeyException("can't identify DSA public key: ".concat(publicKey.getClass().getName()));
            }
        }
        this.f32925a.reset();
        this.f32926b.mo208a(false, c1378q);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        C0076d c0076d = this.f32926b;
        InterfaceC5263v interfaceC5263v = this.f32925a;
        byte[] bArr = new byte[interfaceC5263v.mo11228i()];
        interfaceC5263v.mo11225c(0, bArr);
        try {
            BigInteger[] bigIntegerArrMo213f = c0076d.mo213f(bArr);
            return this.f32927c.mo12440b(c0076d.getOrder(), bigIntegerArrMo213f[0], bigIntegerArrMo213f[1]);
        } catch (Exception e2) {
            throw new SignatureException(e2.toString());
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte b9) {
        this.f32925a.mo11226d(b9);
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) throws SignatureException {
        C0076d c0076d = this.f32926b;
        InterfaceC5263v interfaceC5263v = this.f32925a;
        byte[] bArr2 = new byte[interfaceC5263v.mo11228i()];
        interfaceC5263v.mo11225c(0, bArr2);
        try {
            BigInteger[] bigIntegerArrMo12439a = this.f32927c.mo12439a(c0076d.getOrder(), bArr);
            return c0076d.mo214g(bigIntegerArrMo12439a[0], bigIntegerArrMo12439a[1], bArr2);
        } catch (Exception unused) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f32925a.mo11227e(i11, i12, bArr);
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        this.f32928d = secureRandom;
        engineInitSign(privateKey);
    }
}
