package org.bouncycastle.jcajce.provider.symmetric;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c20.C1495g;
import com.samsung.android.ocr.AbstractC2834b;
import h00.AbstractC5254o;
import h00.C5234e;
import h00.C5236f;
import h00.InterfaceC5232d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import javax.crypto.spec.IvParameterSpec;
import o00.C7721c0;
import o00.C7723d0;
import o00.C7734j;
import o00.C7746p;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import p334o2.C7783n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8783q;
import p410qz.C8805x0;
import tz.C9930c;
import tz.InterfaceC9928a;
import x10.InterfaceC11602a;
import y00.C12204c;
import y00.C12213l;

/* JADX INFO: loaded from: classes2.dex */
public final class GOST28147 {

    /* JADX INFO: renamed from: a */
    public static final HashMap f33568a;

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {

        /* JADX INFO: renamed from: c */
        public final byte[] f33569c = new byte[8];

        /* JADX INFO: renamed from: d */
        public byte[] f33570d = C7746p.m16384f("E-A");

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            if (this.f33642b == null) {
                this.f33642b = AbstractC5254o.m12722b();
            }
            SecureRandom secureRandom = this.f33642b;
            byte[] bArr = this.f33569c;
            secureRandom.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("GOST28147");
                byte[] bArr2 = this.f33570d;
                C1495g c1495g = new C1495g();
                c1495g.f6022a = null;
                c1495g.f6023b = null;
                byte[] bArr3 = new byte[bArr2.length];
                c1495g.f6023b = bArr3;
                System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                byte[] bArr4 = new byte[bArr.length];
                c1495g.f6022a = bArr4;
                System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
                algorithmParametersM16887a.init(c1495g);
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            if (!(algorithmParameterSpec instanceof C1495g)) {
                throw new InvalidAlgorithmParameterException("parameter spec not supported");
            }
            this.f33570d = AbstractC1064d.m2647h(((C1495g) algorithmParameterSpec).f6023b);
        }
    }

    public static class AlgParams extends BaseAlgParams {

        /* JADX INFO: renamed from: c */
        public C8783q f33571c = InterfaceC9928a.f40639g;

        /* JADX INFO: renamed from: d */
        public byte[] f33572d;

        @Override // org.bouncycastle.jcajce.provider.symmetric.GOST28147.BaseAlgParams, org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.f33572d);
            }
            if (cls == C1495g.class || cls == AlgorithmParameterSpec.class) {
                return new C1495g(this.f33571c, this.f33572d);
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: ".concat(cls.getName()));
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.GOST28147.BaseAlgParams
        /* JADX INFO: renamed from: d */
        public final byte[] mo16879d() {
            byte[] bArr = this.f33572d;
            C8783q c8783q = this.f33571c;
            C8805x0 c8805x0 = new C8805x0(AbstractC1064d.m2647h(bArr));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new C8737a1(c8805x0, c8783q).mo17940r(new C7783n(byteArrayOutputStream), true);
            return byteArrayOutputStream.toByteArray();
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.GOST28147.BaseAlgParams
        /* JADX INFO: renamed from: e */
        public final void mo16880e(byte[] bArr) throws IOException {
            AbstractC8792t abstractC8792tM18030y = AbstractC8792t.m18030y(bArr);
            if (abstractC8792tM18030y instanceof AbstractC8786r) {
                this.f33572d = AbstractC8786r.m18027B(abstractC8792tM18030y).f36714a;
            } else {
                if (!(abstractC8792tM18030y instanceof AbstractC8801w)) {
                    throw new IOException("Unable to recognize parameters");
                }
                C9930c c9930cM19188q = C9930c.m19188q(abstractC8792tM18030y);
                this.f33571c = c9930cM19188q.f40662b;
                this.f33572d = AbstractC1064d.m2647h(c9930cM19188q.f40661a.f36714a);
            }
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.GOST28147.BaseAlgParams, java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (algorithmParameterSpec instanceof IvParameterSpec) {
                this.f33572d = ((IvParameterSpec) algorithmParameterSpec).getIV();
            } else {
                if (!(algorithmParameterSpec instanceof C1495g)) {
                    throw new InvalidParameterSpecException("IvParameterSpec required to initialise a IV parameters algorithm parameters object");
                }
                this.f33572d = AbstractC1064d.m2647h(((C1495g) algorithmParameterSpec).f6022a);
                try {
                    this.f33571c = BaseAlgParams.m16881c(AbstractC1064d.m2647h(((C1495g) algorithmParameterSpec).f6023b));
                } catch (IllegalArgumentException e2) {
                    throw new InvalidParameterSpecException(e2.getMessage());
                }
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "GOST 28147 IV Parameters";
        }
    }

    public static abstract class BaseAlgParams extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: a */
        public C8783q f33573a = InterfaceC9928a.f40639g;

        /* JADX INFO: renamed from: b */
        public byte[] f33574b;

        /* JADX INFO: renamed from: c */
        public static C8783q m16881c(byte[] bArr) {
            Hashtable hashtable = C7746p.f32416e;
            Enumeration enumerationKeys = hashtable.keys();
            while (enumerationKeys.hasMoreElements()) {
                String str = (String) enumerationKeys.nextElement();
                if (Arrays.equals((byte[]) hashtable.get(str), bArr)) {
                    C8783q c8783q = str != null ? (C8783q) GOST28147.f33568a.get(AbstractC1071k.m2680h(str)) : null;
                    if (c8783q != null) {
                        return c8783q;
                    }
                    throw new IllegalArgumentException(AbstractC2834b.m8492i("Unknown SBOX name: ", str));
                }
            }
            throw new IllegalArgumentException("SBOX provided did not map to a known one");
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.f33574b);
            }
            if (cls == C1495g.class || cls == AlgorithmParameterSpec.class) {
                return new C1495g(this.f33573a, this.f33574b);
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: ".concat(cls.getName()));
        }

        /* JADX INFO: renamed from: d */
        public byte[] mo16879d() {
            byte[] bArr = this.f33574b;
            C8783q c8783q = this.f33573a;
            C8805x0 c8805x0 = new C8805x0(AbstractC1064d.m2647h(bArr));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new C8737a1(c8805x0, c8783q).mo17940r(new C7783n(byteArrayOutputStream), true);
            return byteArrayOutputStream.toByteArray();
        }

        /* JADX INFO: renamed from: e */
        public abstract void mo16880e(byte[] bArr);

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            return engineGetEncoded("ASN.1");
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (algorithmParameterSpec instanceof IvParameterSpec) {
                this.f33574b = ((IvParameterSpec) algorithmParameterSpec).getIV();
            } else {
                if (!(algorithmParameterSpec instanceof C1495g)) {
                    throw new InvalidParameterSpecException("IvParameterSpec required to initialise a IV parameters algorithm parameters object");
                }
                this.f33574b = AbstractC1064d.m2647h(((C1495g) algorithmParameterSpec).f6022a);
                try {
                    this.f33573a = m16881c(AbstractC1064d.m2647h(((C1495g) algorithmParameterSpec).f6023b));
                } catch (IllegalArgumentException e2) {
                    throw new InvalidParameterSpecException(e2.getMessage());
                }
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (BaseAlgorithmParameters.m16888a(str)) {
                return mo16879d();
            }
            throw new IOException(AbstractC2834b.m8492i("Unknown parameter format: ", str));
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) throws IOException {
            engineInit(bArr, "ASN.1");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (bArr == null) {
                throw new NullPointerException("Encoded parameters cannot be null");
            }
            if (!BaseAlgorithmParameters.m16888a(str)) {
                throw new IOException(AbstractC2834b.m8492i("Unknown parameter format: ", str));
            }
            try {
                mo16880e(bArr);
            } catch (IOException e2) {
                throw e2;
            } catch (Exception e11) {
                throw AbstractC1064d.m2620H(e11, "Parameter parsing failed: " + e11.getMessage());
            }
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super((InterfaceC5232d) new C12204c(new C7746p()), true, 64);
        }
    }

    public static class CryptoProWrap extends BaseWrapCipher {
        public CryptoProWrap() {
            super(new C7734j(1), 0);
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new C7746p());
        }
    }

    public static class GCFB extends BaseBlockCipher {
        public GCFB() {
            super(new C5234e(new C12213l(new C7746p())), true, 64);
        }
    }

    public static class GostWrap extends BaseWrapCipher {
        public GostWrap() {
            super(new C7723d0(1), 0);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("GOST28147", 256, new C5236f());
        }
    }

    public static class Mac extends BaseMac {
        public Mac() {
            super(new C7721c0());
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33575a = GOST28147.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33575a;
            configurableProvider.mo16803e("Cipher.GOST28147", str.concat("$ECB"));
            configurableProvider.mo16803e("Alg.Alias.Cipher.GOST", "GOST28147");
            configurableProvider.mo16803e("Alg.Alias.Cipher.GOST-28147", "GOST28147");
            StringBuilder sb2 = new StringBuilder("Cipher.");
            C8783q c8783q = InterfaceC9928a.f40637e;
            sb2.append(c8783q);
            configurableProvider.mo16803e("KeyGenerator.GOST28147", AbstractC6317a.m14168l(str, "$GCFB", configurableProvider, sb2.toString(), "$KeyGen"));
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.GOST", "GOST28147");
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.GOST-28147", "GOST28147");
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator." + c8783q, "GOST28147");
            configurableProvider.mo16803e("AlgorithmParameterGenerator.GOST28147", AbstractC6317a.m14168l(str, "$AlgParams", configurableProvider, "AlgorithmParameters.GOST28147", "$AlgParamGen"));
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters." + c8783q, "GOST28147");
            StringBuilder sbM14174r = AbstractC6317a.m14174r(configurableProvider, "Alg.Alias.AlgorithmParameterGenerator." + c8783q, "GOST28147", "Cipher.");
            sbM14174r.append(InterfaceC9928a.f40636d);
            StringBuilder sbM14172p = AbstractC6317a.m14172p(str, "$CryptoProWrap", configurableProvider, sbM14174r.toString(), "Cipher.");
            sbM14172p.append(InterfaceC9928a.f40635c);
            configurableProvider.mo16803e("Mac.GOST28147MAC", AbstractC6317a.m14168l(str, "$GostWrap", configurableProvider, sbM14172p.toString(), "$Mac"));
            configurableProvider.mo16803e("Alg.Alias.Mac.GOST28147", "GOST28147MAC");
        }
    }

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        f33568a = map2;
        map.put(InterfaceC9928a.f40638f, "E-TEST");
        C8783q c8783q = InterfaceC9928a.f40639g;
        map.put(c8783q, "E-A");
        C8783q c8783q2 = InterfaceC9928a.f40640h;
        map.put(c8783q2, "E-B");
        C8783q c8783q3 = InterfaceC9928a.f40641i;
        map.put(c8783q3, "E-C");
        C8783q c8783q4 = InterfaceC9928a.f40642j;
        map.put(c8783q4, "E-D");
        C8783q c8783q5 = InterfaceC11602a.f44935r;
        map.put(c8783q5, "PARAM-Z");
        map2.put("E-A", c8783q);
        map2.put("E-B", c8783q2);
        map2.put("E-C", c8783q3);
        map2.put("E-D", c8783q4);
        map2.put("PARAM-Z", c8783q5);
    }
}
