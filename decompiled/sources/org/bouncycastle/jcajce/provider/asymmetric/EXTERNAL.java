package org.bouncycastle.jcajce.provider.asymmetric;

import f00.C4478f0;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.HashMap;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import p257k3.AbstractC6317a;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8783q;
import p599yz.C12918q;
import sz.C9593e;
import sz.InterfaceC9589a;
import y10.C12230c;

/* JADX INFO: loaded from: classes2.dex */
public class EXTERNAL {

    /* JADX INFO: renamed from: a */
    public static AsymmetricKeyInfoConverter f32814a;

    public static class ExternalKeyInfoConverter implements AsymmetricKeyInfoConverter {

        /* JADX INFO: renamed from: a */
        public final ConfigurableProvider f32815a;

        public ExternalKeyInfoConverter(ConfigurableProvider configurableProvider) {
            this.f32815a = configurableProvider;
        }

        @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
        /* JADX INFO: renamed from: a */
        public final PublicKey mo330a(C4478f0 c4478f0) {
            AbstractC8792t abstractC8792tM11896r = c4478f0.m11896r();
            return new C12230c(abstractC8792tM11896r != null ? new C9593e(AbstractC8801w.m18046D(abstractC8792tM11896r)) : null);
        }

        @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
        /* JADX INFO: renamed from: b */
        public final PrivateKey mo331b(C12918q c12918q) {
            throw new UnsupportedOperationException("no support for private key");
        }
    }

    public static class KeyFactory extends BaseKeyFactorySpi {
        @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
        /* JADX INFO: renamed from: a */
        public final PublicKey mo330a(C4478f0 c4478f0) {
            return EXTERNAL.f32814a.mo330a(c4478f0);
        }

        @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
        /* JADX INFO: renamed from: b */
        public final PrivateKey mo331b(C12918q c12918q) {
            return EXTERNAL.f32814a.mo331b(c12918q);
        }

        @Override // java.security.KeyFactorySpi
        public final Key engineTranslateKey(Key key) throws InvalidKeyException {
            try {
                if (key instanceof PrivateKey) {
                    ((ExternalKeyInfoConverter) EXTERNAL.f32814a).mo331b(C12918q.m22409q(key.getEncoded()));
                    throw null;
                }
                if (!(key instanceof PublicKey)) {
                    throw new InvalidKeyException("key not recognized");
                }
                return ((ExternalKeyInfoConverter) EXTERNAL.f32814a).mo330a(C4478f0.m11895q(key.getEncoded()));
            } catch (IOException e2) {
                throw new InvalidKeyException("key could not be parsed: " + e2.getMessage());
            }
        }
    }

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            StringBuilder sbM14174r = AbstractC6317a.m14174r(configurableProvider, "KeyFactory.EXTERNAL", "org.bouncycastle.jcajce.provider.asymmetric.EXTERNAL$KeyFactory", "KeyFactory.");
            C8783q c8783q = InterfaceC9589a.f39388M0;
            StringBuilder sbM14173q = AbstractC6317a.m14173q(sbM14174r, c8783q, configurableProvider, "org.bouncycastle.jcajce.provider.asymmetric.EXTERNAL$KeyFactory", "KeyFactory.OID.");
            sbM14173q.append(c8783q);
            configurableProvider.mo16803e(sbM14173q.toString(), "org.bouncycastle.jcajce.provider.asymmetric.EXTERNAL$KeyFactory");
            ExternalKeyInfoConverter externalKeyInfoConverter = new ExternalKeyInfoConverter(configurableProvider);
            EXTERNAL.f32814a = externalKeyInfoConverter;
            configurableProvider.mo16805g(c8783q, externalKeyInfoConverter);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("SupportedKeyClasses", "org.bouncycastle.jcajce.ExternalPublicKey");
        map.put("SupportedKeyFormats", "X.509");
    }
}
