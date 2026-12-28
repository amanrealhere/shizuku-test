package org.bouncycastle.jcajce.provider.symmetric;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8801w;
import p410qz.C8768l;
import p410qz.C8805x0;
import p599yz.C12911j;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class PBEPBKDF1 {

    public static class AlgParams extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: a */
        public C12911j f33590a;

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls != PBEParameterSpec.class && cls != AlgorithmParameterSpec.class) {
                throw new InvalidParameterSpecException("unknown parameter spec passed to PBKDF1 PBE parameters object.");
            }
            C12911j c12911j = this.f33590a;
            return new PBEParameterSpec(c12911j.f47704b.f36714a, c12911j.f47703a.m17999D().intValue());
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            try {
                return this.f33590a.m18007m("DER");
            } catch (IOException e2) {
                throw new RuntimeException("Oooops! " + e2.toString());
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (!(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new InvalidParameterSpecException("PBEParameterSpec required to initialise a PBKDF1 PBE parameters algorithm parameters object");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            byte[] salt = pBEParameterSpec.getSalt();
            int iterationCount = pBEParameterSpec.getIterationCount();
            C12911j c12911j = new C12911j();
            if (salt.length != 8) {
                throw new IllegalArgumentException("salt length must be 8");
            }
            c12911j.f47704b = new C8805x0(salt);
            c12911j.f47703a = C8768l.m17997K(iterationCount);
            this.f33590a = c12911j;
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "PBKDF1 Parameters";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) {
            if (BaseAlgorithmParameters.m16888a(str)) {
                return engineGetEncoded();
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            C12911j c12911j;
            if (bArr instanceof C12911j) {
                c12911j = (C12911j) bArr;
            } else if (bArr != 0) {
                AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(bArr);
                C12911j c12911j2 = new C12911j();
                c12911j2.f47704b = (AbstractC8786r) abstractC8801wM18046D.mo18042F(0);
                c12911j2.f47703a = (C8768l) abstractC8801wM18046D.mo18042F(1);
                c12911j = c12911j2;
            } else {
                c12911j = null;
            }
            this.f33590a = c12911j;
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (!BaseAlgorithmParameters.m16888a(str)) {
                throw new IOException("Unknown parameters format in PBKDF2 parameters object");
            }
            engineInit(bArr);
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33591a = PBEPBKDF1.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(AbstractC6317a.m14173q(AbstractC6317a.m14173q(AbstractC6317a.m14173q(AbstractC6317a.m14172p(f33591a, "$AlgParams", configurableProvider, "AlgorithmParameters.PBKDF1", "Alg.Alias.AlgorithmParameters."), InterfaceC12916o.f47760d1, configurableProvider, "PBKDF1", "Alg.Alias.AlgorithmParameters."), InterfaceC12916o.f47764f1, configurableProvider, "PBKDF1", "Alg.Alias.AlgorithmParameters."), InterfaceC12916o.f47766g1, configurableProvider, "PBKDF1", "Alg.Alias.AlgorithmParameters."), InterfaceC12916o.f47768h1, configurableProvider, "PBKDF1", "Alg.Alias.AlgorithmParameters."), InterfaceC12916o.f47769i1, configurableProvider, "PBKDF1");
        }
    }
}
