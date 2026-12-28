package org.bouncycastle.jcajce.provider.asymmetric.edec;

import b10.C0980c;
import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.AbstractC1393v;
import c10.C1344e1;
import c10.C1382r0;
import c10.C1395v1;
import c10.C1398w1;
import c10.C1404y1;
import com.samsung.android.ocr.AbstractC2834b;
import d10.C3721a;
import d20.C3821a;
import h00.C5236f;
import h00.C5265x;
import h00.InterfaceC5228b;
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
import p005a4.C0099k;
import p191hb.C5383o;
import p306m8.C7238b;
import q00.AbstractC8471a;
import q00.C8473c;
import q00.C8481k;
import q00.C8489s;
import x00.C11592b;
import y00.C12204c;
import z10.InterfaceC12964c;

/* JADX INFO: loaded from: classes2.dex */
public class IESCipher extends BaseCipherSpi {

    /* JADX INFO: renamed from: b */
    public final C3821a f33083b;

    /* JADX INFO: renamed from: c */
    public final int f33084c;

    /* JADX INFO: renamed from: d */
    public final C5383o f33085d;

    /* JADX INFO: renamed from: e */
    public int f33086e;

    /* JADX INFO: renamed from: f */
    public final ByteArrayOutputStream f33087f;

    /* JADX INFO: renamed from: g */
    public AlgorithmParameters f33088g;

    /* JADX INFO: renamed from: h */
    public C5296m f33089h;

    /* JADX INFO: renamed from: i */
    public AbstractC1333b f33090i;

    /* JADX INFO: renamed from: j */
    public SecureRandom f33091j;

    public static class XIESwithAESCBC extends XIESwithCipher {
        public XIESwithAESCBC() {
            super(16, new C12204c(C7716a.m16260e()));
        }
    }

    public static class XIESwithDESedeCBC extends XIESwithCipher {
        public XIESwithDESedeCBC() {
            super(8, new C12204c(new C7740m()));
        }
    }

    public static class XIESwithSHA256 extends XIES {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XIESwithSHA256() {
            super(new C6479c0(), new C6479c0());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class XIESwithSHA256andAESCBC extends XIESwithCipher {
        public XIESwithSHA256andAESCBC() {
            C12204c c12204c = new C12204c(C7716a.m16260e());
            int i11 = AbstractC5985a.f26833a;
            super(c12204c, 16, new C6479c0(), new C6479c0());
        }
    }

    public static class XIESwithSHA256andDESedeCBC extends XIESwithCipher {
        public XIESwithSHA256andDESedeCBC() {
            C12204c c12204c = new C12204c(new C7740m());
            int i11 = AbstractC5985a.f26833a;
            super(c12204c, 8, new C6479c0(), new C6479c0());
        }
    }

    public static class XIESwithSHA384 extends XIES {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XIESwithSHA384() {
            super(new C6481d0(), new C6481d0());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class XIESwithSHA384andAESCBC extends XIESwithCipher {
        public XIESwithSHA384andAESCBC() {
            C12204c c12204c = new C12204c(C7716a.m16260e());
            int i11 = AbstractC5985a.f26833a;
            super(c12204c, 16, new C6481d0(), new C6481d0());
        }
    }

    public static class XIESwithSHA384andDESedeCBC extends XIESwithCipher {
        public XIESwithSHA384andDESedeCBC() {
            C12204c c12204c = new C12204c(new C7740m());
            int i11 = AbstractC5985a.f26833a;
            super(c12204c, 8, new C6481d0(), new C6481d0());
        }
    }

    public static class XIESwithSHA512 extends XIES {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XIESwithSHA512() {
            super(new C6485f0(), new C6485f0());
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class XIESwithSHA512andAESCBC extends XIESwithCipher {
        public XIESwithSHA512andAESCBC() {
            C12204c c12204c = new C12204c(C7716a.m16260e());
            int i11 = AbstractC5985a.f26833a;
            super(c12204c, 16, new C6485f0(), new C6485f0());
        }
    }

    public static class XIESwithSHA512andDESedeCBC extends XIESwithCipher {
        public XIESwithSHA512andDESedeCBC() {
            C12204c c12204c = new C12204c(new C7740m());
            int i11 = AbstractC5985a.f26833a;
            super(c12204c, 8, new C6485f0(), new C6485f0());
        }
    }

    public IESCipher(C5383o c5383o) {
        this.f33083b = new C3821a();
        this.f33086e = -1;
        this.f33087f = new ByteArrayOutputStream();
        this.f33088g = null;
        this.f33089h = null;
        this.f33085d = c5383o;
        this.f33084c = 0;
    }

    @Override // javax.crypto.CipherSpi
    public final int engineDoFinal(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws BadBlockException {
        byte[] bArrEngineDoFinal = engineDoFinal(bArr, i11, i12);
        System.arraycopy(bArrEngineDoFinal, 0, bArr2, i13, bArrEngineDoFinal.length);
        return bArrEngineDoFinal.length;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetBlockSize() {
        C0980c c0980c = (C0980c) this.f33085d.f24981e;
        if (c0980c == null) {
            return 0;
        }
        return c0980c.f24440k.mo11673p();
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final byte[] engineGetIV() {
        C5296m c5296m = this.f33089h;
        if (c5296m != null) {
            return AbstractC1064d.m2647h(c5296m.f24549e);
        }
        return null;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetKeySize(Key key) {
        if (!(key instanceof InterfaceC12964c)) {
            throw new IllegalArgumentException("not an XDH key");
        }
        String algorithm = ((InterfaceC12964c) key).getAlgorithm();
        if ("X25519".equalsIgnoreCase(algorithm)) {
            return 256;
        }
        if ("X448".equalsIgnoreCase(algorithm)) {
            return 448;
        }
        throw new IllegalArgumentException(AbstractC2834b.m8492i("unknown XDH key algorithm ", algorithm));
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetOutputSize(int i11) {
        AbstractC1333b abstractC1333b = this.f33090i;
        if (abstractC1333b == null) {
            throw new IllegalStateException("cipher not initialised");
        }
        C5383o c5383o = this.f33085d;
        int i12 = ((C11592b) c5383o.f24980d).f44851b;
        int iMo13761l = ((((AbstractC1393v) abstractC1333b).f5659b.f5640a.mo13761l() + 7) / 8) * 2;
        int size = this.f33087f.size() + i11;
        C0980c c0980c = (C0980c) c5383o.f24981e;
        if (c0980c != null) {
            int i13 = this.f33086e;
            if (i13 != 1 && i13 != 3) {
                if (i13 != 2 && i13 != 4) {
                    throw new IllegalStateException("cipher not initialised");
                }
                size = (size - i12) - iMo13761l;
            }
            size = c0980c.mo2528c(size);
        }
        int i14 = this.f33086e;
        if (i14 == 1 || i14 == 3) {
            return i12 + iMo13761l + size;
        }
        if (i14 == 2 || i14 == 4) {
            return size;
        }
        throw new IllegalStateException("cipher not initialised");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final AlgorithmParameters engineGetParameters() {
        if (this.f33088g == null && this.f33089h != null) {
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("IES", (Provider) this.f33083b.f21320b);
                this.f33088g = algorithmParameters;
                algorithmParameters.init(this.f33089h);
            } catch (Exception e2) {
                throw AbstractC1064d.m2614B(e2, e2.getMessage());
            }
        }
        return this.f33088g;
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
        this.f33088g = algorithmParameters;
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
        this.f33087f.write(bArr, i11, i12);
        return 0;
    }

    public static class XIES extends IESCipher {
        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public XIES() {
            this(new C6515z(), new C6515z());
            int i11 = AbstractC5985a.f26833a;
        }

        public XIES(InterfaceC5263v interfaceC5263v, InterfaceC5263v interfaceC5263v2) {
            super(new C5383o(new C0099k(4), new C7238b(interfaceC5263v), new C11592b((InterfaceC5264w) interfaceC5263v2)));
        }
    }

    public static class XIESwithCipher extends IESCipher {
        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public XIESwithCipher(int i11, C12204c c12204c) {
            this(c12204c, i11, new C6515z(), new C6515z());
            int i12 = AbstractC5985a.f26833a;
        }

        public XIESwithCipher(C12204c c12204c, int i11, InterfaceC5263v interfaceC5263v, InterfaceC5263v interfaceC5263v2) {
            super(new C5383o(new C0099k(4), new C7238b(interfaceC5263v), new C11592b((InterfaceC5264w) interfaceC5263v2), new C0980c(c12204c)), i11);
        }
    }

    public IESCipher(C5383o c5383o, int i11) {
        this.f33083b = new C3821a();
        this.f33086e = -1;
        this.f33087f = new ByteArrayOutputStream();
        this.f33088g = null;
        this.f33089h = null;
        this.f33085d = c5383o;
        this.f33084c = i11;
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineDoFinal(byte[] bArr, int i11, int i12) throws BadBlockException {
        ByteArrayOutputStream byteArrayOutputStream = this.f33087f;
        if (i12 != 0) {
            byteArrayOutputStream.write(bArr, i11, i12);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.reset();
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f33089h.f24545a);
        byte[] bArrM2647h2 = AbstractC1064d.m2647h(this.f33089h.f24546b);
        C5296m c5296m = this.f33089h;
        InterfaceC5238g c1382r0 = new C1382r0(bArrM2647h, bArrM2647h2, c5296m.f24547c, c5296m.f24548d);
        byte[] bArrM2647h3 = AbstractC1064d.m2647h(this.f33089h.f24549e);
        if (bArrM2647h3 != null) {
            c1382r0 = new C1344e1(c1382r0, bArrM2647h3, 0, bArrM2647h3.length);
        }
        AbstractC1333b abstractC1333b = this.f33090i;
        final boolean z9 = (abstractC1333b instanceof C1398w1) || (abstractC1333b instanceof C1395v1);
        int i13 = z9 ? 256 : 448;
        int i14 = this.f33086e;
        C5383o c5383o = this.f33085d;
        if (i14 == 1 || i14 == 3) {
            InterfaceC5228b c8489s = z9 ? new C8489s() : new C8481k(1);
            c8489s.mo2525K(new C5236f(i13, this.f33091j));
            C8473c c8473c = new C8473c(2, c8489s, new InterfaceC5266y() { // from class: org.bouncycastle.jcajce.provider.asymmetric.edec.IESCipher.1
                @Override // h00.InterfaceC5266y
                /* JADX INFO: renamed from: a */
                public final byte[] mo12733a(AbstractC1333b abstractC1333b2) {
                    return z9 ? AbstractC1064d.m2647h(((C1398w1) abstractC1333b2).f5672b) : AbstractC1064d.m2647h(((C1404y1) abstractC1333b2).f5687b);
                }
            });
            try {
                AbstractC1333b abstractC1333b2 = this.f33090i;
                c5383o.f24977a = true;
                c5383o.f24983g = abstractC1333b2;
                c5383o.f24986j = c8473c;
                c5383o.m12902d(c1382r0);
                return c5383o.m12904f(byteArray.length, byteArray);
            } catch (Exception e2) {
                throw new BadBlockException(e2, "unable to process block");
            }
        }
        if (i14 != 2 && i14 != 4) {
            throw new IllegalStateException("cipher not initialised");
        }
        try {
            C3721a c3721a = new C3721a(z9);
            c5383o.f24977a = false;
            c5383o.f24982f = abstractC1333b;
            c5383o.f24987k = c3721a;
            c5383o.m12902d(c1382r0);
            return c5383o.m12904f(byteArray.length, byteArray);
        } catch (C5265x e11) {
            throw new BadBlockException(e11, "unable to process block");
        }
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33087f.write(bArr, i11, i12);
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
        AbstractC1333b abstractC1333bM16699b;
        int i12 = this.f33084c;
        if (algorithmParameterSpec == null && i12 == 0) {
            c5296mM16754a = IESUtil.m16754a((C0980c) this.f33085d.f24981e);
        } else {
            if (!(algorithmParameterSpec instanceof C5296m)) {
                throw new InvalidAlgorithmParameterException("must be passed IES parameters");
            }
            c5296mM16754a = (C5296m) algorithmParameterSpec;
        }
        this.f33089h = c5296mM16754a;
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f33089h.f24549e);
        if (i12 != 0 && (bArrM2647h == null || bArrM2647h.length != i12)) {
            throw new InvalidAlgorithmParameterException(AbstractC8471a.m17546g(i12, "NONCE in IES Parameters needs to be ", " bytes long"));
        }
        if (i11 == 1 || i11 == 3) {
            if (!(key instanceof PublicKey)) {
                throw new InvalidKeyException("must be passed recipient's public XDH key for encryption");
            }
            abstractC1333bM16699b = EdECUtil.m16699b((PublicKey) key);
        } else {
            if (i11 != 2 && i11 != 4) {
                throw new InvalidKeyException("must be passed XDH key");
            }
            if (!(key instanceof PrivateKey)) {
                throw new InvalidKeyException("must be passed recipient's private XDH key for decryption");
            }
            abstractC1333bM16699b = EdECUtil.m16698a((PrivateKey) key);
        }
        this.f33090i = abstractC1333bM16699b;
        this.f33091j = secureRandom;
        this.f33086e = i11;
        this.f33087f.reset();
    }
}
