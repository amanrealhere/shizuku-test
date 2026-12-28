package org.bouncycastle.jcajce.provider.symmetric;

import h00.InterfaceC5263v;
import h00.InterfaceC5264w;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6485f0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p599yz.InterfaceC12916o;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class HKDF {

    public static class HKDFBase extends BaseSecretKeyFactory {
        public HKDFBase(String str, InterfaceC5263v interfaceC5263v, C8783q c8783q) {
            super(str, c8783q);
            new C11592b((InterfaceC5264w) interfaceC5263v);
            interfaceC5263v.mo11228i();
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
        public final SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            throw new InvalidKeySpecException("invalid KeySpec: expected HKDFParameterSpec, but got ".concat(keySpec.getClass().getName()));
        }
    }

    public static class HKDFwithSHA256 extends HKDFBase {
        public HKDFwithSHA256() throws InvalidAlgorithmParameterException {
            super("HKDF-SHA256", new C6479c0(), InterfaceC12916o.f47740S1);
        }
    }

    public static class HKDFwithSHA384 extends HKDFBase {
        public HKDFwithSHA384() throws InvalidAlgorithmParameterException {
            super("HKDF-SHA384", new C6481d0(), InterfaceC12916o.f47742T1);
        }
    }

    public static class HKDFwithSHA512 extends HKDFBase {
        public HKDFwithSHA512() throws InvalidAlgorithmParameterException {
            super("HKDF-SHA512", new C6485f0(), InterfaceC12916o.f47744U1);
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33581a = HKDF.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33581a;
            configurableProvider.mo16803e("SecretKeyFactory.HKDF-SHA384", AbstractC6317a.m14168l(str, "$HKDFwithSHA256", configurableProvider, "SecretKeyFactory.HKDF-SHA256", "$HKDFwithSHA384"));
            configurableProvider.mo16803e("SecretKeyFactory.HKDF-SHA512", str.concat("$HKDFwithSHA512"));
        }
    }
}
