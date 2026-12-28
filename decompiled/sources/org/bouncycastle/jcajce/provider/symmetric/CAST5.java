package org.bouncycastle.jcajce.provider.symmetric;

import b50.AbstractC1064d;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.InterfaceC5232d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;
import o00.C7726f;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p334o2.C7783n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8765k;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8805x0;
import t10.C9703a;
import t10.InterfaceC9705c;
import y00.C12204c;

/* JADX INFO: loaded from: classes2.dex */
public final class CAST5 {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[8];
            if (this.f33642b == null) {
                this.f33642b = AbstractC5254o.m12722b();
            }
            this.f33642b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("CAST5");
                algorithmParametersM16887a.init(new IvParameterSpec(bArr));
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for CAST5 parameter generation.");
        }
    }

    public static class AlgParams extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: a */
        public byte[] f33552a;

        /* JADX INFO: renamed from: b */
        public int f33553b = 128;

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls == IvParameterSpec.class || cls == AlgorithmParameterSpec.class) {
                return new IvParameterSpec(this.f33552a);
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to CAST5 parameters object.");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            byte[] bArr = this.f33552a;
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (!(algorithmParameterSpec instanceof IvParameterSpec)) {
                throw new InvalidParameterSpecException("IvParameterSpec required to initialise a CAST5 parameters algorithm parameters object");
            }
            this.f33552a = ((IvParameterSpec) algorithmParameterSpec).getIV();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "CAST5 Parameters";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (!BaseAlgorithmParameters.m16888a(str)) {
                if (str.equals("RAW")) {
                    return engineGetEncoded();
                }
                return null;
            }
            byte[] bArrEngineGetEncoded = engineGetEncoded();
            int i11 = this.f33553b;
            C8805x0 c8805x0 = new C8805x0(AbstractC1064d.m2647h(bArrEngineGetEncoded));
            C8768l c8768lM17997K = C8768l.m17997K(i11);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C8737a1 c8737a1 = new C8737a1(c8805x0, c8768lM17997K);
            c8737a1.f36616c = -1;
            c8737a1.mo17940r(new C7783n(byteArrayOutputStream), true);
            return byteArrayOutputStream.toByteArray();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            byte[] bArr2 = new byte[bArr.length];
            this.f33552a = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            C9703a c9703a;
            if (!BaseAlgorithmParameters.m16888a(str)) {
                if (!str.equals("RAW")) {
                    throw new IOException("Unknown parameters format in IV parameters object");
                }
                engineInit(bArr);
                return;
            }
            AbstractC8792t abstractC8792tM17990e = new C8765k(bArr).m17990e();
            if (abstractC8792tM17990e != null) {
                AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792tM17990e);
                c9703a = new C9703a();
                c9703a.f40031b = (AbstractC8786r) abstractC8801wM18046D.mo18042F(0);
                c9703a.f40030a = (C8768l) abstractC8801wM18046D.mo18042F(1);
            } else {
                c9703a = null;
            }
            this.f33553b = c9703a.f40030a.m18002H();
            this.f33552a = AbstractC1064d.m2647h(c9703a.f40031b.f36714a);
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super((InterfaceC5232d) new C12204c(new C7726f(0)), true, 64);
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new C7726f(0));
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("CAST5", 128, new C5236f());
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33554a = CAST5.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33554a;
            configurableProvider.mo16803e("AlgorithmParameters.CAST5", str.concat("$AlgParams"));
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.1.2.840.113533.7.66.10", "CAST5");
            configurableProvider.mo16803e("AlgorithmParameterGenerator.CAST5", str.concat("$AlgParamGen"));
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameterGenerator.1.2.840.113533.7.66.10", "CAST5");
            configurableProvider.mo16803e("Cipher.CAST5", str.concat("$ECB"));
            C8783q c8783q = InterfaceC9705c.f40048e;
            configurableProvider.mo16802d("Cipher", c8783q, str.concat("$CBC"));
            configurableProvider.mo16803e("KeyGenerator.CAST5", str.concat("$KeyGen"));
            configurableProvider.mo16802d("Alg.Alias.KeyGenerator", c8783q, "CAST5");
        }
    }
}
