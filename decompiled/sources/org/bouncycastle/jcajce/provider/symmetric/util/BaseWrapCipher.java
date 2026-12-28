package org.bouncycastle.jcajce.provider.symmetric.util;

import b50.AbstractC1064d;
import c10.C1344e1;
import c10.C1347f1;
import c10.C1388t0;
import c20.AbstractC1496h;
import com.samsung.android.ocr.AbstractC2834b;
import d20.C3821a;
import h00.C5265x;
import h00.InterfaceC5238g;
import h00.InterfaceC5255o0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import o00.C7759x;
import org.bouncycastle.jcajce.provider.util.SecurityExceptions;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p599yz.C12918q;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseWrapCipher extends CipherSpi implements PBE {

    /* JADX INFO: renamed from: a */
    public final Class[] f33678a;

    /* JADX INFO: renamed from: b */
    public AlgorithmParameters f33679b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC5255o0 f33680c;

    /* JADX INFO: renamed from: d */
    public final int f33681d;

    /* JADX INFO: renamed from: e */
    public byte[] f33682e;

    /* JADX INFO: renamed from: f */
    public ErasableOutputStream f33683f;

    /* JADX INFO: renamed from: g */
    public boolean f33684g;

    /* JADX INFO: renamed from: h */
    public final C3821a f33685h;

    public static final class ErasableOutputStream extends ByteArrayOutputStream {
        /* JADX INFO: renamed from: a */
        public final void m16899a() {
            Arrays.fill(((ByteArrayOutputStream) this).buf, (byte) 0);
            reset();
        }

        /* JADX INFO: renamed from: d */
        public final byte[] m16900d() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public static class InvalidKeyOrParametersException extends InvalidKeyException {

        /* JADX INFO: renamed from: a */
        public final Exception f33686a;

        public InvalidKeyOrParametersException(Exception exc, String str) {
            super(str);
            this.f33686a = exc;
        }

        @Override // java.lang.Throwable
        public final Throwable getCause() {
            return this.f33686a;
        }
    }

    public BaseWrapCipher() {
        this.f33678a = new Class[]{AbstractC1496h.class, PBEParameterSpec.class, RC2ParameterSpec.class, RC5ParameterSpec.class, IvParameterSpec.class};
        this.f33679b = null;
        this.f33680c = null;
        this.f33683f = null;
        this.f33685h = new C3821a();
    }

    @Override // javax.crypto.CipherSpi
    public int engineDoFinal(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException {
        byte[] bArrMo12727c;
        ErasableOutputStream erasableOutputStream = this.f33683f;
        if (erasableOutputStream == null) {
            throw new IllegalStateException("not supported in a wrapping mode");
        }
        erasableOutputStream.write(bArr, i11, i12);
        try {
            boolean z9 = this.f33684g;
            InterfaceC5255o0 interfaceC5255o0 = this.f33680c;
            if (z9) {
                try {
                    bArrMo12727c = interfaceC5255o0.mo12727c(this.f33683f.size(), this.f33683f.m16900d());
                } catch (Exception e2) {
                    throw SecurityExceptions.m16930a(e2, e2.getMessage());
                }
            } else {
                try {
                    bArrMo12727c = interfaceC5255o0.mo12728g(0, this.f33683f.size(), this.f33683f.m16900d());
                } catch (C5265x e11) {
                    throw ((BadPaddingException) new BadPaddingException(e11.getMessage()).initCause(e11));
                }
            }
            if (bArrMo12727c.length + i13 > bArr2.length) {
                throw new ShortBufferException("output buffer too short for input.");
            }
            System.arraycopy(bArrMo12727c, 0, bArr2, i13, bArrMo12727c.length);
            int length = bArrMo12727c.length;
            this.f33683f.m16899a();
            return length;
        } catch (Throwable th2) {
            this.f33683f.m16899a();
            throw th2;
        }
    }

    @Override // javax.crypto.CipherSpi
    public int engineGetBlockSize() {
        return 0;
    }

    @Override // javax.crypto.CipherSpi
    public byte[] engineGetIV() {
        return AbstractC1064d.m2647h(this.f33682e);
    }

    @Override // javax.crypto.CipherSpi
    public int engineGetKeySize(Key key) {
        return key.getEncoded().length * 8;
    }

    @Override // javax.crypto.CipherSpi
    public int engineGetOutputSize(int i11) {
        return -1;
    }

    @Override // javax.crypto.CipherSpi
    public AlgorithmParameters engineGetParameters() {
        if (this.f33679b == null && this.f33682e != null) {
            String strMo12726b = this.f33680c.mo12726b();
            if (strMo12726b.indexOf(47) >= 0) {
                strMo12726b = strMo12726b.substring(0, strMo12726b.indexOf(47));
            }
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(strMo12726b, (Provider) this.f33685h.f21320b);
                this.f33679b = algorithmParameters;
                algorithmParameters.init(new IvParameterSpec(this.f33682e));
            } catch (Exception e2) {
                throw new RuntimeException(e2.toString());
            }
        }
        return this.f33679b;
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i11, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyOrParametersException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec algorithmParameterSpecM16914a;
        if (algorithmParameters != null) {
            algorithmParameterSpecM16914a = SpecUtil.m16914a(algorithmParameters, this.f33678a);
            if (algorithmParameterSpecM16914a == null) {
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmParameters.toString());
            }
        } else {
            algorithmParameterSpecM16914a = null;
        }
        this.f33679b = algorithmParameters;
        engineInit(i11, key, algorithmParameterSpecM16914a, secureRandom);
    }

    @Override // javax.crypto.CipherSpi
    public void engineSetMode(String str) throws NoSuchAlgorithmException {
        throw new NoSuchAlgorithmException(AbstractC2834b.m8492i("can't support mode ", str));
    }

    @Override // javax.crypto.CipherSpi
    public void engineSetPadding(String str) throws NoSuchPaddingException {
        throw new NoSuchPaddingException(AbstractC2834b.m8493j("Padding ", str, " unknown."));
    }

    @Override // javax.crypto.CipherSpi
    public final Key engineUnwrap(byte[] bArr, String str, int i11) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            InterfaceC5255o0 interfaceC5255o0 = this.f33680c;
            byte[] bArrEngineDoFinal = interfaceC5255o0 == null ? engineDoFinal(bArr, 0, bArr.length) : interfaceC5255o0.mo12728g(0, bArr.length, bArr);
            if (i11 == 3) {
                return new SecretKeySpec(bArrEngineDoFinal, str);
            }
            if (str.equals("") && i11 == 2) {
                try {
                    C12918q c12918qM22409q = C12918q.m22409q(bArrEngineDoFinal);
                    PrivateKey privateKeyM16934n = BouncyCastleProvider.m16934n(c12918qM22409q);
                    if (privateKeyM16934n != null) {
                        return privateKeyM16934n;
                    }
                    throw new InvalidKeyException("algorithm " + c12918qM22409q.f47790b.f21996a + " not supported");
                } catch (Exception unused) {
                    throw new InvalidKeyException("Invalid key encoding.");
                }
            }
            try {
                KeyFactory keyFactory = KeyFactory.getInstance(str, (Provider) this.f33685h.f21320b);
                if (i11 == 1) {
                    return keyFactory.generatePublic(new X509EncodedKeySpec(bArrEngineDoFinal));
                }
                if (i11 == 2) {
                    return keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrEngineDoFinal));
                }
                throw new InvalidKeyException(AbstractC8471a.m17545f(i11, "Unknown key type "));
            } catch (NoSuchProviderException e2) {
                throw new InvalidKeyException("Unknown key type " + e2.getMessage());
            } catch (InvalidKeySpecException e11) {
                throw new InvalidKeyException("Unknown key type " + e11.getMessage());
            }
        } catch (C5265x e12) {
            throw new InvalidKeyException(e12.getMessage());
        } catch (BadPaddingException e13) {
            throw new InvalidKeyException(e13.getMessage());
        } catch (IllegalBlockSizeException e14) {
            throw new InvalidKeyException(e14.getMessage());
        }
    }

    @Override // javax.crypto.CipherSpi
    public int engineUpdate(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException {
        ErasableOutputStream erasableOutputStream = this.f33683f;
        if (erasableOutputStream == null) {
            throw new IllegalStateException("not supported in a wrapping mode");
        }
        erasableOutputStream.write(bArr, i11, i12);
        return 0;
    }

    @Override // javax.crypto.CipherSpi
    public final byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
        byte[] encoded = key.getEncoded();
        if (encoded == null) {
            throw new InvalidKeyException("Cannot wrap key, null encoding.");
        }
        try {
            InterfaceC5255o0 interfaceC5255o0 = this.f33680c;
            return interfaceC5255o0 == null ? engineDoFinal(encoded, 0, encoded.length) : interfaceC5255o0.mo12727c(encoded.length, encoded);
        } catch (BadPaddingException e2) {
            throw SecurityExceptions.m16930a(e2, e2.getMessage());
        }
    }

    public BaseWrapCipher(InterfaceC5255o0 interfaceC5255o0, int i11) {
        this.f33678a = new Class[]{AbstractC1496h.class, PBEParameterSpec.class, RC2ParameterSpec.class, RC5ParameterSpec.class, IvParameterSpec.class};
        this.f33679b = null;
        this.f33680c = null;
        this.f33683f = null;
        this.f33685h = new C3821a();
        this.f33680c = interfaceC5255o0;
        this.f33681d = i11;
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i11, Key key, SecureRandom secureRandom) throws InvalidKeyOrParametersException {
        try {
            engineInit(i11, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e2) {
            throw new InvalidKeyOrParametersException(e2, e2.getMessage());
        }
    }

    @Override // javax.crypto.CipherSpi
    public byte[] engineUpdate(byte[] bArr, int i11, int i12) throws IOException {
        ErasableOutputStream erasableOutputStream = this.f33683f;
        if (erasableOutputStream == null) {
            throw new IllegalStateException("not supported in a wrapping mode");
        }
        erasableOutputStream.write(bArr, i11, i12);
        return null;
    }

    public BaseWrapCipher(C7759x c7759x) {
        this.f33678a = new Class[]{AbstractC1496h.class, PBEParameterSpec.class, RC2ParameterSpec.class, RC5ParameterSpec.class, IvParameterSpec.class};
        this.f33679b = null;
        this.f33680c = null;
        this.f33683f = null;
        this.f33685h = new C3821a();
        this.f33680c = c7759x;
        this.f33681d = 0;
    }

    @Override // javax.crypto.CipherSpi
    public byte[] engineDoFinal(byte[] bArr, int i11, int i12) throws IOException {
        byte[] bArrMo12727c;
        ErasableOutputStream erasableOutputStream = this.f33683f;
        if (erasableOutputStream == null) {
            throw new IllegalStateException("not supported in a wrapping mode");
        }
        if (bArr != null) {
            erasableOutputStream.write(bArr, i11, i12);
        }
        try {
            boolean z9 = this.f33684g;
            InterfaceC5255o0 interfaceC5255o0 = this.f33680c;
            if (z9) {
                try {
                    bArrMo12727c = interfaceC5255o0.mo12727c(this.f33683f.size(), this.f33683f.m16900d());
                } catch (Exception e2) {
                    throw SecurityExceptions.m16930a(e2, e2.getMessage());
                }
            } else {
                try {
                    bArrMo12727c = interfaceC5255o0.mo12728g(0, this.f33683f.size(), this.f33683f.m16900d());
                } catch (C5265x e11) {
                    throw ((BadPaddingException) new BadPaddingException(e11.getMessage()).initCause(e11));
                }
            }
            this.f33683f.m16899a();
            return bArrMo12727c;
        } catch (Throwable th2) {
            this.f33683f.m16899a();
            throw th2;
        }
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i11, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyOrParametersException, InvalidAlgorithmParameterException {
        InterfaceC5238g c1388t0;
        int i12;
        boolean z9 = key instanceof BCPBEKey;
        InterfaceC5255o0 interfaceC5255o0 = this.f33680c;
        if (z9) {
            BCPBEKey bCPBEKey = (BCPBEKey) key;
            c1388t0 = bCPBEKey.f33633Q;
            if (algorithmParameterSpec instanceof PBEParameterSpec) {
                c1388t0 = PBE.Util.m16912e(bCPBEKey, (PBEParameterSpec) algorithmParameterSpec, interfaceC5255o0.mo12726b());
            } else {
                BCPBEKey.m16885a(bCPBEKey);
                if (c1388t0 == null) {
                    throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
                }
                BCPBEKey.m16885a(bCPBEKey);
            }
        } else {
            c1388t0 = new C1388t0(key.getEncoded());
        }
        if (algorithmParameterSpec instanceof IvParameterSpec) {
            byte[] iv2 = ((IvParameterSpec) algorithmParameterSpec).getIV();
            this.f33682e = iv2;
            c1388t0 = new C1344e1(c1388t0, iv2);
        }
        if ((c1388t0 instanceof C1388t0) && (i12 = this.f33681d) != 0 && (i11 == 3 || i11 == 1)) {
            byte[] bArr = new byte[i12];
            this.f33682e = bArr;
            secureRandom.nextBytes(bArr);
            c1388t0 = new C1344e1(c1388t0, this.f33682e);
        }
        if (secureRandom != null) {
            c1388t0 = new C1347f1(c1388t0, secureRandom);
        }
        try {
            if (i11 != 1) {
                if (i11 == 2) {
                    interfaceC5255o0.mo12725a(false, c1388t0);
                    this.f33683f = new ErasableOutputStream();
                } else if (i11 == 3) {
                    interfaceC5255o0.mo12725a(true, c1388t0);
                    this.f33683f = null;
                } else {
                    if (i11 != 4) {
                        throw new InvalidParameterException("Unknown mode parameter passed to init.");
                    }
                    interfaceC5255o0.mo12725a(false, c1388t0);
                    this.f33683f = null;
                }
                this.f33684g = false;
                return;
            }
            interfaceC5255o0.mo12725a(true, c1388t0);
            this.f33683f = new ErasableOutputStream();
            this.f33684g = true;
        } catch (Exception e2) {
            throw new InvalidKeyOrParametersException(e2, e2.getMessage());
        }
    }
}
