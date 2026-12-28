package org.bouncycastle.jcajce.provider.asymmetric.p353ec;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.C1347f1;
import d20.C3821a;
import g20.InterfaceC5034a;
import h00.AbstractC5254o;
import h00.InterfaceC5263v;
import h00.InterfaceC5264w;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.CipherSpi;
import javax.crypto.NoSuchPaddingException;
import l00.C6474a;
import l00.C6476b;
import l00.C6477b0;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6485f0;
import l00.C6491i0;
import l00.C6505p0;
import l00.C6507r;
import l00.C6512w;
import l00.C6515z;
import o00.C7721c0;
import o00.EnumC7719b0;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class GMCipherSpi extends CipherSpi {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5264w f32970a;

    /* JADX INFO: renamed from: b */
    public EnumC7719b0 f32971b;

    /* JADX INFO: renamed from: c */
    public C7721c0 f32972c;

    /* JADX INFO: renamed from: d */
    public int f32973d;

    /* JADX INFO: renamed from: e */
    public final ErasableOutputStream f32974e;

    /* JADX INFO: renamed from: f */
    public AbstractC1333b f32975f;

    /* JADX INFO: renamed from: g */
    public SecureRandom f32976g;

    public static final class ErasableOutputStream extends ByteArrayOutputStream {
        /* JADX INFO: renamed from: a */
        public final void m16679a() {
            Arrays.fill(((ByteArrayOutputStream) this).buf, (byte) 0);
            reset();
        }

        /* JADX INFO: renamed from: d */
        public final byte[] m16680d() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public static class SM2 extends GMCipherSpi {
        public SM2() {
            super(new C6491i0());
        }
    }

    public static class SM2withBlake2b extends GMCipherSpi {
        public SM2withBlake2b() {
            super(new C6474a(512));
        }
    }

    public static class SM2withBlake2s extends GMCipherSpi {
        public SM2withBlake2s() {
            super(new C6476b(256));
        }
    }

    public static class SM2withMD5 extends GMCipherSpi {
        public SM2withMD5() {
            super(new C6507r());
        }
    }

    public static class SM2withRMD extends GMCipherSpi {
        public SM2withRMD() {
            super(new C6512w());
        }
    }

    public static class SM2withSha1 extends GMCipherSpi {
        public SM2withSha1() {
            super(new C6515z());
        }
    }

    public static class SM2withSha224 extends GMCipherSpi {
        public SM2withSha224() {
            super(new C6477b0());
        }
    }

    public static class SM2withSha256 extends GMCipherSpi {
        public SM2withSha256() {
            super(new C6479c0());
        }
    }

    public static class SM2withSha384 extends GMCipherSpi {
        public SM2withSha384() {
            super(new C6481d0());
        }
    }

    public static class SM2withSha512 extends GMCipherSpi {
        public SM2withSha512() {
            super(new C6485f0());
        }
    }

    public static class SM2withWhirlpool extends GMCipherSpi {
        public SM2withWhirlpool() {
            super(new C6505p0());
        }
    }

    public GMCipherSpi(InterfaceC5264w interfaceC5264w) {
        new C3821a();
        this.f32971b = EnumC7719b0.C1C2C3;
        this.f32973d = -1;
        this.f32974e = new ErasableOutputStream();
        this.f32970a = interfaceC5264w;
        this.f32972c = new C7721c0(interfaceC5264w, this.f32971b);
    }

    @Override // javax.crypto.CipherSpi
    public final int engineDoFinal(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException {
        byte[] bArrEngineDoFinal = engineDoFinal(bArr, i11, i12);
        System.arraycopy(bArrEngineDoFinal, 0, bArr2, i13, bArrEngineDoFinal.length);
        return bArrEngineDoFinal.length;
    }

    @Override // javax.crypto.CipherSpi
    public final int engineGetBlockSize() {
        return 0;
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineGetIV() {
        return null;
    }

    @Override // javax.crypto.CipherSpi
    public final int engineGetKeySize(Key key) {
        if (key instanceof InterfaceC5034a) {
            return ((InterfaceC5034a) key).getParameters().f24521a.mo13761l();
        }
        throw new IllegalArgumentException("not an EC key");
    }

    @Override // javax.crypto.CipherSpi
    public final int engineGetOutputSize(int i11) {
        int i12 = this.f32973d;
        if (i12 != 1 && i12 != 3 && i12 != 2 && i12 != 4) {
            throw new IllegalStateException("cipher not initialised");
        }
        C7721c0 c7721c0 = this.f32972c;
        return ((InterfaceC5263v) c7721c0.f32251c).mo11228i() + AbstractC10177l0.m19434B(c7721c0.f32249a, 2, 1, i11);
    }

    @Override // javax.crypto.CipherSpi
    public final AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (algorithmParameters != null) {
            throw new InvalidAlgorithmParameterException("cannot recognise parameters: ".concat(algorithmParameters.getClass().getName()));
        }
        engineInit(i11, key, (AlgorithmParameterSpec) null, secureRandom);
    }

    @Override // javax.crypto.CipherSpi
    public final void engineSetMode(String str) throws NoSuchAlgorithmException {
        EnumC7719b0 enumC7719b0;
        String strM2680h = AbstractC1071k.m2680h(str);
        if (strM2680h.equals("NONE") || strM2680h.equals("C1C2C3")) {
            enumC7719b0 = EnumC7719b0.C1C2C3;
        } else {
            if (!strM2680h.equals("C1C3C2")) {
                throw new NoSuchAlgorithmException("can't support mode ".concat(str));
            }
            enumC7719b0 = EnumC7719b0.C1C3C2;
        }
        this.f32971b = enumC7719b0;
        this.f32972c = new C7721c0(this.f32970a, this.f32971b);
    }

    @Override // javax.crypto.CipherSpi
    public final void engineSetPadding(String str) throws NoSuchPaddingException {
        if (!AbstractC1071k.m2680h(str).equals("NOPADDING")) {
            throw new NoSuchPaddingException("padding not available with IESCipher");
        }
    }

    @Override // javax.crypto.CipherSpi
    public final int engineUpdate(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException {
        this.f32974e.write(bArr, i11, i12);
        return 0;
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineDoFinal(byte[] bArr, int i11, int i12) throws IOException {
        ErasableOutputStream erasableOutputStream = this.f32974e;
        if (i12 != 0) {
            erasableOutputStream.write(bArr, i11, i12);
        }
        try {
            int i13 = this.f32973d;
            if (i13 == 1 || i13 == 3) {
                try {
                    this.f32972c.m16278i(true, new C1347f1(this.f32975f, this.f32976g));
                    byte[] bArrM16280l = this.f32972c.m16280l(erasableOutputStream.size(), erasableOutputStream.m16680d());
                    erasableOutputStream.m16679a();
                    return bArrM16280l;
                } catch (Exception e2) {
                    throw new BadBlockException(e2, "unable to process block");
                }
            }
            if (i13 != 2 && i13 != 4) {
                throw new IllegalStateException("cipher not initialised");
            }
            try {
                this.f32972c.m16278i(false, this.f32975f);
                byte[] bArrM16280l2 = this.f32972c.m16280l(erasableOutputStream.size(), erasableOutputStream.m16680d());
                erasableOutputStream.m16679a();
                return bArrM16280l2;
            } catch (Exception e11) {
                throw new BadBlockException(e11, "unable to process block");
            }
        } catch (Throwable th2) {
            erasableOutputStream.m16679a();
            throw th2;
        }
        erasableOutputStream.m16679a();
        throw th2;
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
    public final byte[] engineUpdate(byte[] bArr, int i11, int i12) throws IOException {
        this.f32974e.write(bArr, i11, i12);
        return null;
    }

    @Override // javax.crypto.CipherSpi
    public final void engineInit(int i11, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException {
        AbstractC1333b abstractC1333bM16676b;
        if (i11 == 1 || i11 == 3) {
            if (!(key instanceof PublicKey)) {
                throw new InvalidKeyException("must be passed public EC key for encryption");
            }
            abstractC1333bM16676b = ECUtils.m16676b((PublicKey) key);
        } else {
            if (i11 != 2 && i11 != 4) {
                throw new InvalidKeyException("must be passed EC key");
            }
            if (!(key instanceof PrivateKey)) {
                throw new InvalidKeyException("must be passed private EC key for decryption");
            }
            abstractC1333bM16676b = ECUtil.m16742b((PrivateKey) key);
        }
        this.f32975f = abstractC1333bM16676b;
        if (secureRandom != null) {
            this.f32976g = secureRandom;
        } else {
            this.f32976g = AbstractC5254o.m12722b();
        }
        this.f32973d = i11;
        this.f32974e.reset();
    }
}
