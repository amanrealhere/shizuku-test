package org.bouncycastle.jcajce.provider.asymmetric.p353ec;

import b10.C0980c;
import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.AbstractC1393v;
import c10.C1344e1;
import c10.C1382r0;
import c10.C1384s;
import c10.C1402y;
import d20.C3821a;
import g20.InterfaceC5034a;
import h00.AbstractC5254o;
import h00.C5248l;
import h00.C5265x;
import h00.InterfaceC5238g;
import h00.InterfaceC5263v;
import h00.InterfaceC5264w;
import h00.InterfaceC5266y;
import h20.C5296m;
import j10.AbstractC5985a;
import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.NoSuchPaddingException;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6485f0;
import l00.C6515z;
import o00.C7716a;
import o00.C7740m;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.IESUtil;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import p115e8.C4208e;
import p191hb.C5383o;
import p306m8.C7238b;
import p522w9.AbstractC11246pc;
import q00.AbstractC8471a;
import q00.C8473c;
import tm.C9809a;
import x00.C11592b;
import y00.C12204c;

/* JADX INFO: loaded from: classes2.dex */
public class IESCipher extends BaseCipherSpi {

    /* JADX INFO: renamed from: b */
    public final C3821a f32987b;

    /* JADX INFO: renamed from: c */
    public final int f32988c;

    /* JADX INFO: renamed from: d */
    public final C5383o f32989d;

    /* JADX INFO: renamed from: e */
    public int f32990e;

    /* JADX INFO: renamed from: f */
    public final ByteArrayOutputStream f32991f;

    /* JADX INFO: renamed from: g */
    public AlgorithmParameters f32992g;

    /* JADX INFO: renamed from: h */
    public C5296m f32993h;

    /* JADX INFO: renamed from: i */
    public AbstractC1333b f32994i;

    /* JADX INFO: renamed from: j */
    public SecureRandom f32995j;

    public static class ECIESwithAESCBC extends ECIESwithCipher {
        public ECIESwithAESCBC() {
            super(16, new C12204c(C7716a.m16260e()));
        }
    }

    public static class ECIESwithDESedeCBC extends ECIESwithCipher {
        public ECIESwithDESedeCBC() {
            super(8, new C12204c(new C7740m()));
        }
    }

    public static class ECIESwithSHA256 extends ECIES {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ECIESwithSHA256() {
            super(new C6479c0(), new C6479c0());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ECIESwithSHA256andAESCBC extends ECIESwithCipher {
        public ECIESwithSHA256andAESCBC() {
            C12204c c12204c = new C12204c(C7716a.m16260e());
            int i11 = AbstractC5985a.f26833a;
            super(c12204c, 16, new C6479c0(), new C6479c0());
        }
    }

    public static class ECIESwithSHA256andDESedeCBC extends ECIESwithCipher {
        public ECIESwithSHA256andDESedeCBC() {
            C12204c c12204c = new C12204c(new C7740m());
            int i11 = AbstractC5985a.f26833a;
            super(c12204c, 8, new C6479c0(), new C6479c0());
        }
    }

    public static class ECIESwithSHA384 extends ECIES {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ECIESwithSHA384() {
            super(new C6481d0(), new C6481d0());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ECIESwithSHA384andAESCBC extends ECIESwithCipher {
        public ECIESwithSHA384andAESCBC() {
            C12204c c12204c = new C12204c(C7716a.m16260e());
            int i11 = AbstractC5985a.f26833a;
            super(c12204c, 16, new C6481d0(), new C6481d0());
        }
    }

    public static class ECIESwithSHA384andDESedeCBC extends ECIESwithCipher {
        public ECIESwithSHA384andDESedeCBC() {
            C12204c c12204c = new C12204c(new C7740m());
            int i11 = AbstractC5985a.f26833a;
            super(c12204c, 8, new C6481d0(), new C6481d0());
        }
    }

    public static class ECIESwithSHA512 extends ECIES {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ECIESwithSHA512() {
            super(new C6485f0(), new C6485f0());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class ECIESwithSHA512andAESCBC extends ECIESwithCipher {
        public ECIESwithSHA512andAESCBC() {
            C12204c c12204c = new C12204c(C7716a.m16260e());
            int i11 = AbstractC5985a.f26833a;
            super(c12204c, 16, new C6485f0(), new C6485f0());
        }
    }

    public static class ECIESwithSHA512andDESedeCBC extends ECIESwithCipher {
        public ECIESwithSHA512andDESedeCBC() {
            C12204c c12204c = new C12204c(new C7740m());
            int i11 = AbstractC5985a.f26833a;
            super(c12204c, 8, new C6485f0(), new C6485f0());
        }
    }

    public IESCipher(C5383o c5383o) {
        this.f32987b = new C3821a();
        this.f32990e = -1;
        this.f32991f = new ByteArrayOutputStream();
        this.f32992g = null;
        this.f32993h = null;
        this.f32989d = c5383o;
        this.f32988c = 0;
    }

    @Override // javax.crypto.CipherSpi
    public final int engineDoFinal(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws BadBlockException {
        byte[] bArrEngineDoFinal = engineDoFinal(bArr, i11, i12);
        System.arraycopy(bArrEngineDoFinal, 0, bArr2, i13, bArrEngineDoFinal.length);
        return bArrEngineDoFinal.length;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetBlockSize() {
        C0980c c0980c = (C0980c) this.f32989d.f24981e;
        if (c0980c == null) {
            return 0;
        }
        return c0980c.f24440k.mo11673p();
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final byte[] engineGetIV() {
        C5296m c5296m = this.f32993h;
        if (c5296m != null) {
            return AbstractC1064d.m2647h(c5296m.f24549e);
        }
        return null;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetKeySize(Key key) {
        if (key instanceof InterfaceC5034a) {
            return ((InterfaceC5034a) key).getParameters().f24521a.mo13761l();
        }
        throw new IllegalArgumentException("not an EC key");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetOutputSize(int i11) {
        AbstractC1333b abstractC1333b = this.f32994i;
        if (abstractC1333b == null) {
            throw new IllegalStateException("cipher not initialised");
        }
        C5383o c5383o = this.f32989d;
        int i12 = ((C11592b) c5383o.f24980d).f44851b;
        int iMo13761l = (((((AbstractC1393v) abstractC1333b).f5659b.f5640a.mo13761l() + 7) / 8) * 2) + 1;
        int size = this.f32991f.size() + i11;
        C0980c c0980c = (C0980c) c5383o.f24981e;
        if (c0980c == null) {
            int i13 = this.f32990e;
            if (i13 == 2 || i13 == 4) {
                size = (size - i12) - iMo13761l;
            }
        } else {
            int i14 = this.f32990e;
            if (i14 != 1 && i14 != 3) {
                if (i14 != 2 && i14 != 4) {
                    throw new IllegalStateException("cipher not initialised");
                }
                size = (size - i12) - iMo13761l;
            }
            size = c0980c.mo2528c(size);
        }
        int i15 = this.f32990e;
        if (i15 == 1 || i15 == 3) {
            return i12 + iMo13761l + size;
        }
        if (i15 == 2 || i15 == 4) {
            return size;
        }
        throw new IllegalStateException("cipher not initialised");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final AlgorithmParameters engineGetParameters() {
        if (this.f32992g == null && this.f32993h != null) {
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("IES", (Provider) this.f32987b.f21320b);
                this.f32992g = algorithmParameters;
                algorithmParameters.init(this.f32993h);
            } catch (Exception e2) {
                throw new RuntimeException(e2.toString());
            }
        }
        return this.f32992g;
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec parameterSpec;
        if (algorithmParameters != null) {
            try {
                parameterSpec = algorithmParameters.getParameterSpec(C5296m.class);
            } catch (Exception e2) {
                throw new InvalidAlgorithmParameterException(AbstractC8471a.m17548i(e2, new StringBuilder("cannot recognise parameters: ")));
            }
        } else {
            parameterSpec = null;
        }
        this.f32992g = algorithmParameters;
        engineInit(i11, key, parameterSpec, secureRandom);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final void engineSetMode(String str) {
        String strM2680h = AbstractC1071k.m2680h(str);
        if (!strM2680h.equals("NONE") && !strM2680h.equals("DHAES")) {
            throw new IllegalArgumentException("can't support mode ".concat(str));
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final void engineSetPadding(String str) throws NoSuchPaddingException {
        String strM2680h = AbstractC1071k.m2680h(str);
        if (!strM2680h.equals("NOPADDING") && !strM2680h.equals("PKCS5PADDING") && !strM2680h.equals("PKCS7PADDING")) {
            throw new NoSuchPaddingException("padding not available with IESCipher");
        }
    }

    @Override // javax.crypto.CipherSpi
    public final int engineUpdate(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        this.f32991f.write(bArr, i11, i12);
        return 0;
    }

    public static class ECIES extends IESCipher {
        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ECIES() {
            this(new C6515z(), new C6515z());
            int i11 = AbstractC5985a.f26833a;
        }

        public ECIES(InterfaceC5263v interfaceC5263v, InterfaceC5263v interfaceC5263v2) {
            super(new C5383o(new C4208e(16, false), new C7238b(interfaceC5263v), new C11592b((InterfaceC5264w) interfaceC5263v2)));
        }
    }

    public static class ECIESwithCipher extends IESCipher {
        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ECIESwithCipher(int i11, C12204c c12204c) {
            this(c12204c, i11, new C6515z(), new C6515z());
            int i12 = AbstractC5985a.f26833a;
        }

        public ECIESwithCipher(C12204c c12204c, int i11, InterfaceC5263v interfaceC5263v, InterfaceC5263v interfaceC5263v2) {
            super(new C5383o(new C4208e(16, false), new C7238b(interfaceC5263v), new C11592b((InterfaceC5264w) interfaceC5263v2), new C0980c(c12204c)), i11);
        }
    }

    public IESCipher(C5383o c5383o, int i11) {
        this.f32987b = new C3821a();
        this.f32990e = -1;
        this.f32991f = new ByteArrayOutputStream();
        this.f32992g = null;
        this.f32993h = null;
        this.f32989d = c5383o;
        this.f32988c = i11;
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineDoFinal(byte[] bArr, int i11, int i12) throws BadBlockException {
        ByteArrayOutputStream byteArrayOutputStream = this.f32991f;
        if (i12 != 0) {
            byteArrayOutputStream.write(bArr, i11, i12);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.reset();
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f32993h.f24545a);
        byte[] bArrM2647h2 = AbstractC1064d.m2647h(this.f32993h.f24546b);
        C5296m c5296m = this.f32993h;
        InterfaceC5238g c1382r0 = new C1382r0(bArrM2647h, bArrM2647h2, c5296m.f24547c, c5296m.f24548d);
        byte[] bArrM2647h3 = AbstractC1064d.m2647h(this.f32993h.f24549e);
        if (bArrM2647h3 != null) {
            c1382r0 = new C1344e1(c1382r0, bArrM2647h3, 0, bArrM2647h3.length);
        }
        AbstractC1333b abstractC1333b = this.f32994i;
        C1384s c1384s = ((AbstractC1393v) abstractC1333b).f5659b;
        int i13 = this.f32990e;
        C5383o c5383o = this.f32989d;
        if (i13 != 1 && i13 != 3) {
            if (i13 != 2 && i13 != 4) {
                throw new IllegalStateException("cipher not initialised");
            }
            try {
                C9809a c9809a = new C9809a(8, false);
                c9809a.f40245b = c1384s;
                c5383o.f24977a = false;
                c5383o.f24982f = abstractC1333b;
                c5383o.f24987k = c9809a;
                c5383o.m12902d(c1382r0);
                return c5383o.m12904f(byteArray.length, byteArray);
            } catch (C5265x e2) {
                throw new BadBlockException(e2, "unable to process block");
            }
        }
        C8473c c8473c = new C8473c(1);
        SecureRandom secureRandomM12722b = this.f32995j;
        c1384s.f5643d.bitLength();
        if (secureRandomM12722b == null) {
            secureRandomM12722b = AbstractC5254o.m12722b();
        } else {
            ThreadLocal threadLocal = AbstractC5254o.f24432a;
        }
        c8473c.f35951b = secureRandomM12722b;
        c8473c.f35952c = c1384s;
        AbstractC11246pc.m20524a(c1384s.f5640a);
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
        final boolean z9 = this.f32993h.f24550f;
        C8473c c8473c2 = new C8473c(2, c8473c, new InterfaceC5266y() { // from class: org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher.1
            @Override // h00.InterfaceC5266y
            /* JADX INFO: renamed from: a */
            public final byte[] mo12733a(AbstractC1333b abstractC1333b2) {
                return ((C1402y) abstractC1333b2).f5684c.m13810h(z9);
            }
        });
        try {
            AbstractC1333b abstractC1333b2 = this.f32994i;
            c5383o.f24977a = true;
            c5383o.f24983g = abstractC1333b2;
            c5383o.f24986j = c8473c2;
            c5383o.m12902d(c1382r0);
            return c5383o.m12904f(byteArray.length, byteArray);
        } catch (Exception e11) {
            throw new BadBlockException(e11, "unable to process block");
        }
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineUpdate(byte[] bArr, int i11, int i12) {
        this.f32991f.write(bArr, i11, i12);
        return null;
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i11, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e2) {
            throw AbstractC1064d.m2613A(e2, "cannot handle supplied parameter spec");
        }
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        C5296m c5296mM16754a;
        AbstractC1333b abstractC1333bM16676b;
        int i12 = this.f32988c;
        if (algorithmParameterSpec == null && i12 == 0) {
            c5296mM16754a = IESUtil.m16754a((C0980c) this.f32989d.f24981e);
        } else {
            if (!(algorithmParameterSpec instanceof C5296m)) {
                throw new InvalidAlgorithmParameterException("must be passed IES parameters");
            }
            c5296mM16754a = (C5296m) algorithmParameterSpec;
        }
        this.f32993h = c5296mM16754a;
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f32993h.f24549e);
        if (i12 != 0 && (bArrM2647h == null || bArrM2647h.length != i12)) {
            throw new InvalidAlgorithmParameterException(AbstractC8471a.m17546g(i12, "NONCE in IES Parameters needs to be ", " bytes long"));
        }
        if (i11 == 1 || i11 == 3) {
            if (!(key instanceof PublicKey)) {
                throw new InvalidKeyException("must be passed recipient's public EC key for encryption");
            }
            abstractC1333bM16676b = ECUtils.m16676b((PublicKey) key);
        } else {
            if (i11 != 2 && i11 != 4) {
                throw new InvalidKeyException("must be passed EC key");
            }
            if (!(key instanceof PrivateKey)) {
                throw new InvalidKeyException("must be passed recipient's private EC key for decryption");
            }
            abstractC1333bM16676b = ECUtils.m16675a((PrivateKey) key);
        }
        this.f32994i = abstractC1333bM16676b;
        this.f32995j = secureRandom;
        this.f32990e = i11;
        this.f32991f.reset();
    }
}
