package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import a00.InterfaceC0005c;
import b50.AbstractC1064d;
import b50.AbstractC1068h;
import c10.C1368m1;
import f00.C4469b;
import h00.InterfaceC5263v;
import j10.AbstractC5985a;
import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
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
import l00.C6504p;
import l00.C6506q;
import l00.C6507r;
import l00.C6509t;
import l00.C6511v;
import l00.C6512w;
import l00.C6513x;
import l00.C6515z;
import n00.C7437b;
import o00.C7761z;
import p004a3.AbstractC0073a;
import p410qz.C8737a1;
import p410qz.C8783q;
import p410qz.C8799v0;
import p410qz.C8805x0;
import p536wz.InterfaceC11575d;
import p599yz.InterfaceC12916o;
import w10.InterfaceC10920b;

/* JADX INFO: loaded from: classes2.dex */
public class DigestSignatureSpi extends SignatureSpi {

    /* JADX INFO: renamed from: a */
    public InterfaceC5263v f33247a;

    /* JADX INFO: renamed from: b */
    public C7437b f33248b;

    /* JADX INFO: renamed from: c */
    public C4469b f33249c;

    public static class MD2 extends DigestSignatureSpi {
        public MD2() {
            super(InterfaceC12916o.f47776p1, new C6504p(), new C7437b(new C7761z()));
        }
    }

    public static class MD4 extends DigestSignatureSpi {
        public MD4() {
            super(InterfaceC12916o.f47777q1, new C6506q(), new C7437b(new C7761z()));
        }
    }

    public static class MD5 extends DigestSignatureSpi {
        /* JADX WARN: Illegal instructions before constructor call */
        public MD5() {
            C8783q c8783q = InterfaceC12916o.f47778r1;
            int i11 = AbstractC5985a.f26833a;
            super(c8783q, new C6507r(), new C7437b(new C7761z()));
        }
    }

    public static class RIPEMD128 extends DigestSignatureSpi {
        public RIPEMD128() {
            super(InterfaceC0005c.f9b, new C6511v(), new C7437b(new C7761z()));
        }
    }

    public static class RIPEMD160 extends DigestSignatureSpi {
        public RIPEMD160() {
            super(InterfaceC0005c.f8a, new C6512w(), new C7437b(new C7761z()));
        }
    }

    public static class RIPEMD256 extends DigestSignatureSpi {
        public RIPEMD256() {
            super(InterfaceC0005c.f10c, new C6513x(), new C7437b(new C7761z()));
        }
    }

    public static class SHA1 extends DigestSignatureSpi {
        /* JADX WARN: Illegal instructions before constructor call */
        public SHA1() {
            C8783q c8783q = InterfaceC10920b.f43526f;
            int i11 = AbstractC5985a.f26833a;
            super(c8783q, new C6515z(), new C7437b(new C7761z()));
        }
    }

    public static class SHA224 extends DigestSignatureSpi {
        /* JADX WARN: Illegal instructions before constructor call */
        public SHA224() {
            C8783q c8783q = InterfaceC11575d.f44757d;
            int i11 = AbstractC5985a.f26833a;
            super(c8783q, new C6477b0(), new C7437b(new C7761z()));
        }
    }

    public static class SHA256 extends DigestSignatureSpi {
        /* JADX WARN: Illegal instructions before constructor call */
        public SHA256() {
            C8783q c8783q = InterfaceC11575d.f44751a;
            int i11 = AbstractC5985a.f26833a;
            super(c8783q, new C6479c0(), new C7437b(new C7761z()));
        }
    }

    public static class SHA384 extends DigestSignatureSpi {
        /* JADX WARN: Illegal instructions before constructor call */
        public SHA384() {
            C8783q c8783q = InterfaceC11575d.f44753b;
            int i11 = AbstractC5985a.f26833a;
            super(c8783q, new C6481d0(), new C7437b(new C7761z()));
        }
    }

    public static class SHA3_224 extends DigestSignatureSpi {
        public SHA3_224() {
            super(InterfaceC11575d.f44763g, AbstractC5985a.m13688a(), new C7437b(new C7761z()));
        }
    }

    public static class SHA3_256 extends DigestSignatureSpi {
        public SHA3_256() {
            super(InterfaceC11575d.f44765h, AbstractC5985a.m13689b(), new C7437b(new C7761z()));
        }
    }

    public static class SHA3_384 extends DigestSignatureSpi {
        public SHA3_384() {
            super(InterfaceC11575d.f44767i, AbstractC5985a.m13690c(), new C7437b(new C7761z()));
        }
    }

    public static class SHA3_512 extends DigestSignatureSpi {
        public SHA3_512() {
            super(InterfaceC11575d.f44769j, AbstractC5985a.m13691d(), new C7437b(new C7761z()));
        }
    }

    public static class SHA512 extends DigestSignatureSpi {
        /* JADX WARN: Illegal instructions before constructor call */
        public SHA512() {
            C8783q c8783q = InterfaceC11575d.f44755c;
            int i11 = AbstractC5985a.f26833a;
            super(c8783q, new C6485f0(), new C7437b(new C7761z()));
        }
    }

    public static class SHA512_224 extends DigestSignatureSpi {
        /* JADX WARN: Illegal instructions before constructor call */
        public SHA512_224() {
            C8783q c8783q = InterfaceC11575d.f44759e;
            int i11 = AbstractC5985a.f26833a;
            super(c8783q, new C6487g0(224, 0), new C7437b(new C7761z()));
        }
    }

    public static class SHA512_256 extends DigestSignatureSpi {
        /* JADX WARN: Illegal instructions before constructor call */
        public SHA512_256() {
            C8783q c8783q = InterfaceC11575d.f44761f;
            int i11 = AbstractC5985a.f26833a;
            super(c8783q, new C6487g0(256, 0), new C7437b(new C7761z()));
        }
    }

    public static class noneRSA extends DigestSignatureSpi {
        public noneRSA() {
            C6509t c6509t = new C6509t();
            C7437b c7437b = new C7437b(new C7761z());
            this.f33247a = c6509t;
            this.f33248b = c7437b;
            this.f33249c = null;
        }
    }

    public DigestSignatureSpi(C8783q c8783q, InterfaceC5263v interfaceC5263v, C7437b c7437b) {
        this.f33247a = interfaceC5263v;
        this.f33248b = c7437b;
        this.f33249c = new C4469b(c8783q, C8799v0.f36735b);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m16719a(byte[] bArr) {
        C4469b c4469b = this.f33249c;
        if (c4469b == null) {
            return bArr;
        }
        byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C8737a1 c8737a1 = new C8737a1(c4469b, new C8805x0(bArrM2647h));
        c8737a1.f36616c = -1;
        c8737a1.m18031t(byteArrayOutputStream, "DER");
        return byteArrayOutputStream.toByteArray();
    }

    @Override // java.security.SignatureSpi
    public final Object engineGetParameter(String str) {
        return null;
    }

    @Override // java.security.SignatureSpi
    public final AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof RSAPrivateKey)) {
            throw new InvalidKeyException(AbstractC0073a.m167s(new StringBuilder("Supplied key ("), privateKey == null ? null : privateKey.getClass().getName(), ") is not a RSAPrivateKey instance"));
        }
        C1368m1 c1368m1M16723c = RSAUtil.m16723c((RSAPrivateKey) privateKey);
        this.f33247a.reset();
        this.f33248b.mo3107a(true, c1368m1M16723c);
    }

    @Override // java.security.SignatureSpi
    public final void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        if (!(publicKey instanceof RSAPublicKey)) {
            throw new InvalidKeyException(AbstractC0073a.m167s(new StringBuilder("Supplied key ("), publicKey == null ? null : publicKey.getClass().getName(), ") is not a RSAPublicKey instance"));
        }
        C1368m1 c1368m1M16724d = RSAUtil.m16724d((RSAPublicKey) publicKey);
        this.f33247a.reset();
        this.f33248b.mo3107a(false, c1368m1M16724d);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        InterfaceC5263v interfaceC5263v = this.f33247a;
        byte[] bArr = new byte[interfaceC5263v.mo11228i()];
        interfaceC5263v.mo11225c(0, bArr);
        try {
            byte[] bArrM16719a = m16719a(bArr);
            return this.f33248b.mo3111e(0, bArrM16719a.length, bArrM16719a);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new SignatureException("key too small for signature type");
        } catch (Exception e2) {
            throw new SignatureException(e2.toString());
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte b9) {
        this.f33247a.mo11226d(b9);
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) {
        InterfaceC5263v interfaceC5263v = this.f33247a;
        byte[] bArr2 = new byte[interfaceC5263v.mo11228i()];
        interfaceC5263v.mo11225c(0, bArr2);
        try {
            byte[] bArrMo3111e = this.f33248b.mo3111e(0, bArr.length, bArr);
            byte[] bArrM16719a = m16719a(bArr2);
            if (bArrMo3111e.length == bArrM16719a.length) {
                return AbstractC1064d.m2657r(bArrMo3111e, bArrM16719a);
            }
            if (bArrMo3111e.length != bArrM16719a.length - 2 || AbstractC1068h.m2669c("org.bouncycastle.pkcs1.strict_digestinfo")) {
                AbstractC1064d.m2657r(bArrM16719a, bArrM16719a);
            } else {
                bArrM16719a[1] = (byte) (bArrM16719a[1] - 2);
                byte b9 = (byte) (bArrM16719a[3] - 2);
                bArrM16719a[3] = b9;
                int i11 = b9 + 4;
                int i12 = b9 + 6;
                int i13 = 0;
                for (int i14 = 0; i14 < bArrM16719a.length - i12; i14++) {
                    i13 |= bArrMo3111e[i11 + i14] ^ bArrM16719a[i12 + i14];
                }
                for (int i15 = 0; i15 < i11; i15++) {
                    i13 |= bArrMo3111e[i15] ^ bArrM16719a[i15];
                }
                if (i13 == 0) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33247a.mo11227e(i11, i12, bArr);
    }
}
