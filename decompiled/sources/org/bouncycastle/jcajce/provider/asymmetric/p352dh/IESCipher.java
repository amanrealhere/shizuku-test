package org.bouncycastle.jcajce.provider.asymmetric.p352dh;

import b10.C0980c;
import b50.AbstractC1062b;
import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.AbstractC1354i;
import c10.C1344e1;
import c10.C1351h;
import c10.C1357j;
import c10.C1360k;
import c10.C1363l;
import c10.C1382r0;
import d20.C3821a;
import h00.C5265x;
import h00.InterfaceC5238g;
import h00.InterfaceC5266y;
import h20.C5296m;
import i00.C5586a;
import j10.AbstractC5985a;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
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
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import l00.C6515z;
import o00.C7716a;
import o00.C7740m;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.IESUtil;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import p191hb.C5383o;
import p306m8.C7238b;
import p334o2.C7783n;
import p403qr.C8642l;
import q00.AbstractC8471a;
import q00.C8473c;
import x00.C11592b;
import y00.C12204c;

/* JADX INFO: loaded from: classes2.dex */
public class IESCipher extends BaseCipherSpi {

    /* JADX INFO: renamed from: b */
    public final C3821a f32892b;

    /* JADX INFO: renamed from: c */
    public final int f32893c;

    /* JADX INFO: renamed from: d */
    public final C5383o f32894d;

    /* JADX INFO: renamed from: e */
    public int f32895e;

    /* JADX INFO: renamed from: f */
    public final ByteArrayOutputStream f32896f;

    /* JADX INFO: renamed from: g */
    public AlgorithmParameters f32897g;

    /* JADX INFO: renamed from: h */
    public C5296m f32898h;

    /* JADX INFO: renamed from: i */
    public AbstractC1354i f32899i;

    /* JADX INFO: renamed from: j */
    public SecureRandom f32900j;

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.asymmetric.dh.IESCipher$1 */
    class C78951 implements InterfaceC5266y {
        @Override // h00.InterfaceC5266y
        /* JADX INFO: renamed from: a */
        public final byte[] mo12733a(AbstractC1333b abstractC1333b) {
            int iBitLength = (((AbstractC1354i) abstractC1333b).f5531b.f5535b.bitLength() + 7) / 8;
            byte[] bArr = new byte[iBitLength];
            BigInteger bigInteger = ((C1363l) abstractC1333b).f5563c;
            BigInteger bigInteger2 = AbstractC1062b.f4799a;
            byte[] byteArray = bigInteger.toByteArray();
            if (byteArray[0] == 0 && byteArray.length != 1) {
                int length = byteArray.length - 1;
                byte[] bArr2 = new byte[length];
                System.arraycopy(byteArray, 1, bArr2, 0, length);
                byteArray = bArr2;
            }
            if (byteArray.length > iBitLength) {
                throw new IllegalArgumentException("Senders's public key longer than expected.");
            }
            System.arraycopy(byteArray, 0, bArr, iBitLength - byteArray.length, byteArray.length);
            return bArr;
        }
    }

    public static class IES extends IESCipher {
        public IES() {
            C5586a c5586a = new C5586a();
            int i11 = AbstractC5985a.f26833a;
            super(new C5383o(c5586a, new C7238b(new C6515z()), new C11592b(new C6515z())));
        }
    }

    public static class IESwithAESCBC extends IESCipher {
        public IESwithAESCBC() {
            C5586a c5586a = new C5586a();
            int i11 = AbstractC5985a.f26833a;
            super(new C5383o(c5586a, new C7238b(new C6515z()), new C11592b(new C6515z()), new C0980c(new C12204c(C7716a.m16260e()))), 16);
        }
    }

    public static class IESwithDESedeCBC extends IESCipher {
        public IESwithDESedeCBC() {
            C5586a c5586a = new C5586a();
            int i11 = AbstractC5985a.f26833a;
            super(new C5383o(c5586a, new C7238b(new C6515z()), new C11592b(new C6515z()), new C0980c(new C12204c(new C7740m()))), 8);
        }
    }

    public IESCipher(C5383o c5383o) {
        this.f32892b = new C3821a();
        this.f32895e = -1;
        this.f32896f = new ByteArrayOutputStream();
        this.f32897g = null;
        this.f32898h = null;
        this.f32894d = c5383o;
        this.f32893c = 0;
    }

    @Override // javax.crypto.CipherSpi
    public final int engineDoFinal(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws BadBlockException {
        byte[] bArrEngineDoFinal = engineDoFinal(bArr, i11, i12);
        System.arraycopy(bArrEngineDoFinal, 0, bArr2, i13, bArrEngineDoFinal.length);
        return bArrEngineDoFinal.length;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetBlockSize() {
        C0980c c0980c = (C0980c) this.f32894d.f24981e;
        if (c0980c == null) {
            return 0;
        }
        return c0980c.f24440k.mo11673p();
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final byte[] engineGetIV() {
        C5296m c5296m = this.f32898h;
        if (c5296m != null) {
            return AbstractC1064d.m2647h(c5296m.f24549e);
        }
        return null;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetKeySize(Key key) {
        if (key instanceof DHKey) {
            return ((DHKey) key).getParams().getP().bitLength();
        }
        throw new IllegalArgumentException("not a DH key");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final int engineGetOutputSize(int i11) {
        int size;
        AbstractC1354i abstractC1354i = this.f32899i;
        if (abstractC1354i == null) {
            throw new IllegalStateException("cipher not initialised");
        }
        C5383o c5383o = this.f32894d;
        int i12 = ((C11592b) c5383o.f24980d).f44851b;
        int iBitLength = (((abstractC1354i.f5531b.f5535b.bitLength() + 7) * 2) / 8) + 1;
        C0980c c0980c = (C0980c) c5383o.f24981e;
        if (c0980c != null) {
            int i13 = this.f32895e;
            if (i13 != 1 && i13 != 3) {
                if (i13 != 2 && i13 != 4) {
                    throw new IllegalStateException("cipher not initialised");
                }
                i11 = (i11 - i12) - iBitLength;
            }
            i11 = c0980c.mo2528c(i11);
        }
        int i14 = this.f32895e;
        ByteArrayOutputStream byteArrayOutputStream = this.f32896f;
        if (i14 == 1 || i14 == 3) {
            size = byteArrayOutputStream.size() + i12 + iBitLength;
        } else {
            if (i14 != 2 && i14 != 4) {
                throw new IllegalStateException("IESCipher not initialised");
            }
            size = (byteArrayOutputStream.size() - i12) - iBitLength;
        }
        return size + i11;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public final AlgorithmParameters engineGetParameters() {
        if (this.f32897g == null && this.f32898h != null) {
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("IES", (Provider) this.f32892b.f21320b);
                this.f32897g = algorithmParameters;
                algorithmParameters.init(this.f32898h);
            } catch (Exception e2) {
                throw new RuntimeException(e2.toString());
            }
        }
        return this.f32897g;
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
        this.f32897g = algorithmParameters;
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
        this.f32896f.write(bArr, i11, i12);
        return 0;
    }

    public IESCipher(C5383o c5383o, int i11) {
        this.f32892b = new C3821a();
        this.f32895e = -1;
        this.f32896f = new ByteArrayOutputStream();
        this.f32897g = null;
        this.f32898h = null;
        this.f32894d = c5383o;
        this.f32893c = i11;
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineDoFinal(byte[] bArr, int i11, int i12) throws BadBlockException {
        ByteArrayOutputStream byteArrayOutputStream = this.f32896f;
        if (i12 != 0) {
            byteArrayOutputStream.write(bArr, i11, i12);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.reset();
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f32898h.f24545a);
        byte[] bArrM2647h2 = AbstractC1064d.m2647h(this.f32898h.f24546b);
        C5296m c5296m = this.f32898h;
        InterfaceC5238g c1382r0 = new C1382r0(bArrM2647h, bArrM2647h2, c5296m.f24547c, c5296m.f24548d);
        byte[] bArrM2647h3 = AbstractC1064d.m2647h(this.f32898h.f24549e);
        if (bArrM2647h3 != null) {
            c1382r0 = new C1344e1(c1382r0, bArrM2647h3, 0, bArrM2647h3.length);
        }
        AbstractC1354i abstractC1354i = this.f32899i;
        C1357j c1357j = abstractC1354i.f5531b;
        int i13 = this.f32895e;
        C5383o c5383o = this.f32894d;
        if (i13 == 1 || i13 == 3) {
            C7783n c7783n = new C7783n();
            c7783n.mo2525K(new C1351h(c1357j, this.f32900j));
            C8473c c8473c = new C8473c(2, c7783n, new C78951());
            try {
                AbstractC1354i abstractC1354i2 = this.f32899i;
                c5383o.f24977a = true;
                c5383o.f24983g = abstractC1354i2;
                c5383o.f24986j = c8473c;
                c5383o.m12902d(c1382r0);
                return c5383o.m12904f(byteArray.length, byteArray);
            } catch (Exception e2) {
                throw new BadBlockException(e2, "unable to process block");
            }
        }
        if (i13 != 2 && i13 != 4) {
            throw new IllegalStateException("IESCipher not initialised");
        }
        try {
            C8642l c8642l = new C8642l((char) 0, 9);
            c8642l.f36396b = c1357j;
            c5383o.f24977a = false;
            c5383o.f24982f = abstractC1354i;
            c5383o.f24987k = c8642l;
            c5383o.m12902d(c1382r0);
            return c5383o.m12904f(byteArray.length, byteArray);
        } catch (C5265x e11) {
            throw new BadBlockException(e11, "unable to process block");
        }
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineUpdate(byte[] bArr, int i11, int i12) {
        this.f32896f.write(bArr, i11, i12);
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
        C1363l c1363l;
        int i12 = this.f32893c;
        if (algorithmParameterSpec == null && i12 == 0) {
            c5296mM16754a = IESUtil.m16754a((C0980c) this.f32894d.f24981e);
        } else {
            if (!(algorithmParameterSpec instanceof C5296m)) {
                throw new InvalidAlgorithmParameterException("must be passed IES parameters");
            }
            c5296mM16754a = (C5296m) algorithmParameterSpec;
        }
        this.f32898h = c5296mM16754a;
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f32898h.f24549e);
        if (i12 != 0 && (bArrM2647h == null || bArrM2647h.length != i12)) {
            throw new InvalidAlgorithmParameterException(AbstractC8471a.m17546g(i12, "NONCE in IES Parameters needs to be ", " bytes long"));
        }
        if (i11 == 1 || i11 == 3) {
            if (key instanceof DHPublicKey) {
                PublicKey publicKey = (PublicKey) key;
                if (publicKey instanceof BCDHPublicKey) {
                    c1363l = ((BCDHPublicKey) publicKey).f32889b;
                } else {
                    if (!(publicKey instanceof DHPublicKey)) {
                        throw new InvalidKeyException("can't identify DH public key.");
                    }
                    DHPublicKey dHPublicKey = (DHPublicKey) publicKey;
                    c1363l = new C1363l(dHPublicKey.getY(), new C1357j(dHPublicKey.getParams().getL(), dHPublicKey.getParams().getP(), dHPublicKey.getParams().getG()));
                }
                this.f32899i = c1363l;
            } else {
                throw new InvalidKeyException("must be passed recipient's public DH key for encryption");
            }
        } else {
            if (i11 != 2 && i11 != 4) {
                throw new InvalidKeyException("must be passed EC key");
            }
            if (key instanceof DHPrivateKey) {
                PrivateKey privateKey = (PrivateKey) key;
                if (privateKey instanceof DHPrivateKey) {
                    DHPrivateKey dHPrivateKey = (DHPrivateKey) privateKey;
                    this.f32899i = new C1360k(dHPrivateKey.getX(), new C1357j(dHPrivateKey.getParams().getL(), dHPrivateKey.getParams().getP(), dHPrivateKey.getParams().getG()));
                } else {
                    throw new InvalidKeyException("can't identify DH private key.");
                }
            } else {
                throw new InvalidKeyException("must be passed recipient's private DH key for decryption");
            }
        }
        this.f32900j = secureRandom;
        this.f32895e = i11;
        this.f32896f.reset();
    }
}
