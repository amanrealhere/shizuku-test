package org.bouncycastle.jcajce.provider.asymmetric;

import a00.InterfaceC0005c;
import com.samsung.android.ocr.AbstractC2834b;
import f00.InterfaceC4496o0;
import java.util.HashMap;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.KeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;
import p599yz.InterfaceC12916o;
import r10.InterfaceC8823a;
import w10.InterfaceC10920b;

/* JADX INFO: loaded from: classes2.dex */
public class RSA {

    /* JADX INFO: renamed from: a */
    public static final HashMap f32816a;

    public static class Mappings extends AsymmetricAlgorithmProvider {
        /* JADX INFO: renamed from: o */
        public static void m16629o(ConfigurableProvider configurableProvider, String str, String str2, C8783q c8783q) {
            String strConcat = str.concat("WITHRSA");
            String strConcat2 = str.concat("withRSA");
            String strConcat3 = str.concat("WithRSA");
            String strConcat4 = str.concat("/RSA");
            String strConcat5 = str.concat("WITHRSAENCRYPTION");
            String strConcat6 = str.concat("withRSAEncryption");
            String strConcat7 = str.concat("WithRSAEncryption");
            configurableProvider.mo16803e("Signature." + strConcat, str2);
            configurableProvider.mo16803e("Alg.Alias.Signature." + strConcat2, strConcat);
            configurableProvider.mo16803e("Alg.Alias.Signature." + strConcat3, strConcat);
            configurableProvider.mo16803e("Alg.Alias.Signature." + strConcat5, strConcat);
            configurableProvider.mo16803e("Alg.Alias.Signature." + strConcat6, strConcat);
            configurableProvider.mo16803e("Alg.Alias.Signature." + strConcat7, strConcat);
            configurableProvider.mo16803e("Alg.Alias.Signature." + strConcat4, strConcat);
            if (c8783q != null) {
                configurableProvider.mo16803e("Alg.Alias.Signature." + c8783q, strConcat);
                AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.Signature.OID."), c8783q, configurableProvider, strConcat);
            }
            configurableProvider.mo16801c(AbstractC2834b.m8492i("Signature.", strConcat), RSA.f32816a);
        }

        /* JADX INFO: renamed from: p */
        public static void m16630p(ConfigurableProvider configurableProvider, String str, String str2) {
            StringBuilder sbM14172p = AbstractC6317a.m14172p(str, "WITHRSA/ISO9796-2", configurableProvider, AbstractC0073a.m167s(AbstractC6317a.m14172p(str, "WITHRSA/ISO9796-2", configurableProvider, AbstractC2834b.m8493j("Alg.Alias.Signature.", str, "withRSA/ISO9796-2"), "Alg.Alias.Signature."), str, "WithRSA/ISO9796-2"), "Signature.");
            sbM14172p.append(str);
            sbM14172p.append("WITHRSA/ISO9796-2");
            configurableProvider.mo16803e(sbM14172p.toString(), str2);
            configurableProvider.mo16801c(AbstractC2834b.m8493j("Signature.", str, "WITHRSA/ISO9796-2"), RSA.f32816a);
        }

        /* JADX INFO: renamed from: q */
        public static void m16631q(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
            String strConcat = "WITHRSAAND".concat(str2);
            if (str2.equals("MGF1")) {
                configurableProvider.mo16803e(AbstractC2834b.m8493j("Alg.Alias.Signature.", str, "withRSA/PSS"), str + strConcat);
                configurableProvider.mo16803e(AbstractC0073a.m167s(new StringBuilder("Alg.Alias.Signature."), str, "WithRSA/PSS"), str + strConcat);
                configurableProvider.mo16803e(AbstractC0073a.m167s(new StringBuilder("Alg.Alias.Signature."), str, "WITHRSA/PSS"), str + strConcat);
                configurableProvider.mo16803e(AbstractC0073a.m167s(new StringBuilder("Alg.Alias.Signature."), str, "withRSASSA-PSS"), str + strConcat);
                configurableProvider.mo16803e(AbstractC0073a.m167s(new StringBuilder("Alg.Alias.Signature."), str, "WithRSASSA-PSS"), str + strConcat);
                configurableProvider.mo16803e(AbstractC0073a.m167s(new StringBuilder("Alg.Alias.Signature."), str, "WITHRSASSA-PSS"), str + strConcat);
            }
            configurableProvider.mo16803e(AbstractC0073a.m162n("Alg.Alias.Signature.", str, "withRSAand", str2), str + strConcat);
            configurableProvider.mo16803e(AbstractC6317a.m14170n(new StringBuilder("Alg.Alias.Signature."), str, "WithRSAAnd", str2), str + strConcat);
            configurableProvider.mo16803e(AbstractC6317a.m14170n(new StringBuilder("Signature."), str, "WITHRSAAND", str2), str3);
            StringBuilder sb2 = new StringBuilder("Signature.");
            sb2.append(str);
            configurableProvider.mo16801c(AbstractC0073a.m167s(sb2, "WITHRSAAND", str2), RSA.f32816a);
        }

        /* JADX INFO: renamed from: r */
        public static void m16632r(ConfigurableProvider configurableProvider, String str, String str2, C8783q c8783q) {
            configurableProvider.mo16803e(AbstractC0073a.m167s(AbstractC6317a.m14172p(str, "WITHRSAPSS", configurableProvider, AbstractC0073a.m167s(AbstractC6317a.m14172p(str, "WITHRSAPSS", configurableProvider, AbstractC0073a.m167s(AbstractC6317a.m14172p(str, "WITHRSAPSS", configurableProvider, AbstractC0073a.m167s(AbstractC6317a.m14172p(str, "WITHRSAPSS", configurableProvider, AbstractC2834b.m8493j("Alg.Alias.Signature.", str, "withRSA/PSS"), "Alg.Alias.Signature."), str, "WithRSA/PSS"), "Alg.Alias.Signature."), str, "withRSASSA-PSS"), "Alg.Alias.Signature."), str, "WithRSASSA-PSS"), "Alg.Alias.Signature."), str, "WITHRSASSA-PSS"), str.concat("WITHRSAPSS"));
            configurableProvider.mo16802d("Signature", c8783q, str2);
            configurableProvider.mo16803e("Signature." + str + "WITHRSAPSS", str2);
            configurableProvider.mo16801c(AbstractC2834b.m8493j("Signature.", str, "WITHRSAPSS"), RSA.f32816a);
        }

        /* JADX INFO: renamed from: s */
        public static void m16633s(ConfigurableProvider configurableProvider, String str, String str2) {
            StringBuilder sbM14172p = AbstractC6317a.m14172p(str, "WITHRSA/X9.31", configurableProvider, AbstractC0073a.m167s(AbstractC6317a.m14172p(str, "WITHRSA/X9.31", configurableProvider, AbstractC2834b.m8493j("Alg.Alias.Signature.", str, "withRSA/X9.31"), "Alg.Alias.Signature."), str, "WithRSA/X9.31"), "Signature.");
            sbM14172p.append(str);
            sbM14172p.append("WITHRSA/X9.31");
            configurableProvider.mo16803e(sbM14172p.toString(), str2);
            configurableProvider.mo16801c(AbstractC2834b.m8493j("Signature.", str, "WITHRSA/X9.31"), RSA.f32816a);
        }

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("AlgorithmParameters.OAEP", "org.bouncycastle.jcajce.provider.asymmetric.rsa.AlgorithmParametersSpi$OAEP");
            configurableProvider.mo16803e("AlgorithmParameters.PSS", "org.bouncycastle.jcajce.provider.asymmetric.rsa.AlgorithmParametersSpi$PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.RSAPSS", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.RSASSA-PSS", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA224withRSA/PSS", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA256withRSA/PSS", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA384withRSA/PSS", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA512withRSA/PSS", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA224WITHRSAANDMGF1", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA256WITHRSAANDMGF1", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA384WITHRSAANDMGF1", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA512WITHRSAANDMGF1", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA3-224WITHRSAANDMGF1", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA3-256WITHRSAANDMGF1", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA3-384WITHRSAANDMGF1", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA3-512WITHRSAANDMGF1", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.RAWRSAPSS", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.NONEWITHRSAPSS", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.NONEWITHRSASSA-PSS", "PSS");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.NONEWITHRSAANDMGF1", "PSS");
            HashMap map = RSA.f32816a;
            configurableProvider.mo16801c("Cipher.RSA", map);
            configurableProvider.mo16803e("Cipher.RSA", "org.bouncycastle.jcajce.provider.asymmetric.rsa.CipherSpi$NoPadding");
            configurableProvider.mo16803e("Cipher.RSA/RAW", "org.bouncycastle.jcajce.provider.asymmetric.rsa.CipherSpi$NoPadding");
            configurableProvider.mo16803e("Cipher.RSA/PKCS1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.CipherSpi$PKCS1v1_5Padding");
            C8783q c8783q = InterfaceC12916o.f47729N0;
            configurableProvider.mo16804f("Cipher", c8783q, "org.bouncycastle.jcajce.provider.asymmetric.rsa.CipherSpi$PKCS1v1_5Padding", map);
            C8783q c8783q2 = InterfaceC4496o0.f22085m;
            configurableProvider.mo16804f("Cipher", c8783q2, "org.bouncycastle.jcajce.provider.asymmetric.rsa.CipherSpi$PKCS1v1_5Padding", map);
            configurableProvider.mo16803e("Cipher.RSA/1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.CipherSpi$PKCS1v1_5Padding_PrivateOnly");
            configurableProvider.mo16803e("Cipher.RSA/2", "org.bouncycastle.jcajce.provider.asymmetric.rsa.CipherSpi$PKCS1v1_5Padding_PublicOnly");
            configurableProvider.mo16800b("Cipher.RSA/OAEP", "org.bouncycastle.jcajce.provider.asymmetric.rsa.CipherSpi$OAEPPadding", map);
            C8783q c8783q3 = InterfaceC12916o.f47739S0;
            configurableProvider.mo16804f("Cipher", c8783q3, "org.bouncycastle.jcajce.provider.asymmetric.rsa.CipherSpi$OAEPPadding", map);
            configurableProvider.mo16800b("Cipher.RSA/ISO9796-1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.CipherSpi$ISO9796d1Padding", map);
            configurableProvider.mo16803e("Alg.Alias.Cipher.RSA//RAW", "RSA");
            configurableProvider.mo16803e("Alg.Alias.Cipher.RSA//NOPADDING", "RSA");
            configurableProvider.mo16803e("Alg.Alias.Cipher.RSA//PKCS1PADDING", "RSA/PKCS1");
            configurableProvider.mo16803e("Alg.Alias.Cipher.RSA//OAEPPADDING", "RSA/OAEP");
            configurableProvider.mo16803e("Alg.Alias.Cipher.RSA//ISO9796-1PADDING", "RSA/ISO9796-1");
            configurableProvider.mo16801c("Cipher.RSA-KTS-KEM-KWS", map);
            configurableProvider.mo16803e("Cipher.RSA-KTS-KEM-KWS", "org.bouncycastle.jcajce.provider.asymmetric.rsa.RSAKEMCipherSpi");
            StringBuilder sb2 = new StringBuilder("Alg.Alias.Cipher.");
            C8783q c8783q4 = InterfaceC8823a.f36793d;
            StringBuilder sbM14173q = AbstractC6317a.m14173q(AbstractC6317a.m14173q(sb2, c8783q4, configurableProvider, "RSA-KTS-KEM-KWS", "Alg.Alias.Cipher.OID."), c8783q4, configurableProvider, "RSA-KTS-KEM-KWS", "Alg.Alias.Cipher.");
            C8783q c8783q5 = InterfaceC12916o.f47728M1;
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(sbM14173q, c8783q5, configurableProvider, "RSA-KTS-KEM-KWS", "Alg.Alias.Cipher.OID."), c8783q5, configurableProvider, "RSA-KTS-KEM-KWS");
            configurableProvider.mo16803e("KeyFactory.RSA", "org.bouncycastle.jcajce.provider.asymmetric.rsa.KeyFactorySpi");
            configurableProvider.mo16803e("KeyPairGenerator.RSA", "org.bouncycastle.jcajce.provider.asymmetric.rsa.KeyPairGeneratorSpi");
            configurableProvider.mo16803e("KeyFactory.RSASSA-PSS", "org.bouncycastle.jcajce.provider.asymmetric.rsa.KeyFactorySpi$PSS");
            configurableProvider.mo16803e("KeyPairGenerator.RSASSA-PSS", "org.bouncycastle.jcajce.provider.asymmetric.rsa.KeyPairGeneratorSpi$PSS");
            KeyFactorySpi keyFactorySpi = new KeyFactorySpi();
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q, "RSA", keyFactorySpi);
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q2, "RSA", keyFactorySpi);
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q3, "RSA", keyFactorySpi);
            C8783q c8783q6 = InterfaceC12916o.f47745V0;
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q6, "RSA", keyFactorySpi);
            AsymmetricAlgorithmProvider.m16926m("RSA", configurableProvider, c8783q);
            AsymmetricAlgorithmProvider.m16926m("RSA", configurableProvider, c8783q2);
            AsymmetricAlgorithmProvider.m16926m("OAEP", configurableProvider, c8783q3);
            AsymmetricAlgorithmProvider.m16926m("PSS", configurableProvider, c8783q6);
            configurableProvider.mo16800b("Signature.RSASSA-PSS", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$PSSwithRSA", map);
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(new StringBuilder("Alg.Alias.Signature."), c8783q6, configurableProvider, "RSASSA-PSS", "Alg.Alias.Signature.OID."), c8783q6, configurableProvider, "RSASSA-PSS");
            configurableProvider.mo16800b("Signature.RSA", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$noneRSA", map);
            configurableProvider.mo16800b("Signature.RAWRSASSA-PSS", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$nonePSS", map);
            configurableProvider.mo16803e("Alg.Alias.Signature.RAWRSA", "RSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.NONEWITHRSA", "RSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.RAWRSAPSS", "RAWRSASSA-PSS");
            configurableProvider.mo16803e("Alg.Alias.Signature.NONEWITHRSAPSS", "RAWRSASSA-PSS");
            configurableProvider.mo16803e("Alg.Alias.Signature.NONEWITHRSASSA-PSS", "RAWRSASSA-PSS");
            configurableProvider.mo16803e("Alg.Alias.Signature.NONEWITHRSAANDMGF1", "RAWRSASSA-PSS");
            configurableProvider.mo16803e("Alg.Alias.Signature.RSAPSS", "RSASSA-PSS");
            m16631q(configurableProvider, "SHA224", "MGF1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA224withRSA");
            m16631q(configurableProvider, "SHA256", "MGF1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA256withRSA");
            m16631q(configurableProvider, "SHA384", "MGF1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA384withRSA");
            m16631q(configurableProvider, "SHA512", "MGF1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA512withRSA");
            m16631q(configurableProvider, "SHA512(224)", "MGF1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA512_224withRSA");
            m16631q(configurableProvider, "SHA512(256)", "MGF1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA512_256withRSA");
            m16631q(configurableProvider, "SHA3-224", "MGF1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA3_224withRSA");
            m16631q(configurableProvider, "SHA3-256", "MGF1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA3_256withRSA");
            m16631q(configurableProvider, "SHA3-384", "MGF1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA3_384withRSA");
            m16631q(configurableProvider, "SHA3-512", "MGF1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA3_512withRSA");
            m16632r(configurableProvider, "SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHAKE128WithRSAPSS", InterfaceC4496o0.f22087o);
            m16632r(configurableProvider, "SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHAKE256WithRSAPSS", InterfaceC4496o0.f22088p);
            m16631q(configurableProvider, "SHA224", "SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA224withRSAandSHAKE128");
            m16631q(configurableProvider, "SHA256", "SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA256withRSAandSHAKE128");
            m16631q(configurableProvider, "SHA384", "SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA384withRSAandSHAKE128");
            m16631q(configurableProvider, "SHA512", "SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA512withRSAandSHAKE128");
            m16631q(configurableProvider, "SHA512(224)", "SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA512_224withRSAandSHAKE128");
            m16631q(configurableProvider, "SHA512(256)", "SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA512_256withRSAandSHAKE128");
            m16631q(configurableProvider, "SHA224", "SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA224withRSAandSHAKE256");
            m16631q(configurableProvider, "SHA256", "SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA256withRSAandSHAKE256");
            m16631q(configurableProvider, "SHA384", "SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA384withRSAandSHAKE256");
            m16631q(configurableProvider, "SHA512", "SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA512withRSAandSHAKE256");
            m16631q(configurableProvider, "SHA512(224)", "SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA512_224withRSAandSHAKE256");
            m16631q(configurableProvider, "SHA512(256)", "SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA512_256withRSAandSHAKE256");
            m16631q(configurableProvider, "SHA3-224", "SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA3_224withRSAandSHAKE128");
            m16631q(configurableProvider, "SHA3-256", "SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA3_256withRSAandSHAKE128");
            m16631q(configurableProvider, "SHA3-384", "SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA3_384withRSAandSHAKE128");
            m16631q(configurableProvider, "SHA3-512", "SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA3_512withRSAandSHAKE128");
            m16631q(configurableProvider, "SHA3-224", "SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA3_224withRSAandSHAKE256");
            m16631q(configurableProvider, "SHA3-256", "SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA3_256withRSAandSHAKE256");
            m16631q(configurableProvider, "SHA3-384", "SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA3_384withRSAandSHAKE256");
            m16631q(configurableProvider, "SHA3-512", "SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA3_512withRSAandSHAKE256");
            if (configurableProvider.mo16799a("MD2")) {
                m16629o(configurableProvider, "MD2", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$MD2", InterfaceC12916o.f47731O0);
            }
            if (configurableProvider.mo16799a("MD4")) {
                m16629o(configurableProvider, "MD4", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$MD4", InterfaceC12916o.f47733P0);
            }
            if (configurableProvider.mo16799a("MD5")) {
                m16629o(configurableProvider, "MD5", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$MD5", InterfaceC12916o.f47735Q0);
                m16630p(configurableProvider, "MD5", "org.bouncycastle.jcajce.provider.asymmetric.rsa.ISOSignatureSpi$MD5WithRSAEncryption");
            }
            if (configurableProvider.mo16799a("SHA1")) {
                configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA1withRSA/PSS", "PSS");
                configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.SHA1WITHRSAANDMGF1", "PSS");
                m16631q(configurableProvider, "SHA1", "MGF1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA1withRSA");
                m16631q(configurableProvider, "SHA1", "SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA1withRSAandSHAKE128");
                m16631q(configurableProvider, "SHA1", "SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA1withRSAandSHAKE256");
                m16629o(configurableProvider, "SHA1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$SHA1", InterfaceC12916o.f47737R0);
                m16630p(configurableProvider, "SHA1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.ISOSignatureSpi$SHA1WithRSAEncryption");
                StringBuilder sb3 = new StringBuilder("Alg.Alias.Signature.");
                C8783q c8783q7 = InterfaceC10920b.f43528h;
                AbstractC6317a.m14179w(AbstractC6317a.m14173q(sb3, c8783q7, configurableProvider, "SHA1WITHRSA", "Alg.Alias.Signature.OID."), c8783q7, configurableProvider, "SHA1WITHRSA");
                m16633s(configurableProvider, "SHA1", "org.bouncycastle.jcajce.provider.asymmetric.rsa.X931SignatureSpi$SHA1WithRSAEncryption");
            }
            m16629o(configurableProvider, "SHA224", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$SHA224", InterfaceC12916o.f47752Z0);
            m16629o(configurableProvider, "SHA256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$SHA256", InterfaceC12916o.f47746W0);
            m16629o(configurableProvider, "SHA384", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$SHA384", InterfaceC12916o.f47748X0);
            m16629o(configurableProvider, "SHA512", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$SHA512", InterfaceC12916o.f47750Y0);
            m16629o(configurableProvider, "SHA512(224)", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$SHA512_224", InterfaceC12916o.f47754a1);
            m16629o(configurableProvider, "SHA512(256)", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$SHA512_256", InterfaceC12916o.f47756b1);
            m16629o(configurableProvider, "SHA3-224", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$SHA3_224", InterfaceC11575d.f44770j0);
            m16629o(configurableProvider, "SHA3-256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$SHA3_256", InterfaceC11575d.f44772k0);
            m16629o(configurableProvider, "SHA3-384", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$SHA3_384", InterfaceC11575d.f44774l0);
            m16629o(configurableProvider, "SHA3-512", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$SHA3_512", InterfaceC11575d.f44776m0);
            m16630p(configurableProvider, "SHA224", "org.bouncycastle.jcajce.provider.asymmetric.rsa.ISOSignatureSpi$SHA224WithRSAEncryption");
            m16630p(configurableProvider, "SHA256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.ISOSignatureSpi$SHA256WithRSAEncryption");
            m16630p(configurableProvider, "SHA384", "org.bouncycastle.jcajce.provider.asymmetric.rsa.ISOSignatureSpi$SHA384WithRSAEncryption");
            m16630p(configurableProvider, "SHA512", "org.bouncycastle.jcajce.provider.asymmetric.rsa.ISOSignatureSpi$SHA512WithRSAEncryption");
            m16630p(configurableProvider, "SHA512(224)", "org.bouncycastle.jcajce.provider.asymmetric.rsa.ISOSignatureSpi$SHA512_224WithRSAEncryption");
            m16630p(configurableProvider, "SHA512(256)", "org.bouncycastle.jcajce.provider.asymmetric.rsa.ISOSignatureSpi$SHA512_256WithRSAEncryption");
            m16633s(configurableProvider, "SHA224", "org.bouncycastle.jcajce.provider.asymmetric.rsa.X931SignatureSpi$SHA224WithRSAEncryption");
            m16633s(configurableProvider, "SHA256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.X931SignatureSpi$SHA256WithRSAEncryption");
            m16633s(configurableProvider, "SHA384", "org.bouncycastle.jcajce.provider.asymmetric.rsa.X931SignatureSpi$SHA384WithRSAEncryption");
            m16633s(configurableProvider, "SHA512", "org.bouncycastle.jcajce.provider.asymmetric.rsa.X931SignatureSpi$SHA512WithRSAEncryption");
            m16633s(configurableProvider, "SHA512(224)", "org.bouncycastle.jcajce.provider.asymmetric.rsa.X931SignatureSpi$SHA512_224WithRSAEncryption");
            m16633s(configurableProvider, "SHA512(256)", "org.bouncycastle.jcajce.provider.asymmetric.rsa.X931SignatureSpi$SHA512_256WithRSAEncryption");
            if (configurableProvider.mo16799a("RIPEMD128")) {
                m16629o(configurableProvider, "RIPEMD128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$RIPEMD128", InterfaceC0005c.f12e);
                m16629o(configurableProvider, "RMD128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$RIPEMD128", null);
                m16633s(configurableProvider, "RMD128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.X931SignatureSpi$RIPEMD128WithRSAEncryption");
                m16633s(configurableProvider, "RIPEMD128", "org.bouncycastle.jcajce.provider.asymmetric.rsa.X931SignatureSpi$RIPEMD128WithRSAEncryption");
            }
            if (configurableProvider.mo16799a("RIPEMD160")) {
                m16629o(configurableProvider, "RIPEMD160", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$RIPEMD160", InterfaceC0005c.f11d);
                m16629o(configurableProvider, "RMD160", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$RIPEMD160", null);
                configurableProvider.mo16803e("Alg.Alias.Signature.RIPEMD160WithRSA/ISO9796-2", "RIPEMD160withRSA/ISO9796-2");
                configurableProvider.mo16803e("Signature.RIPEMD160withRSA/ISO9796-2", "org.bouncycastle.jcajce.provider.asymmetric.rsa.ISOSignatureSpi$RIPEMD160WithRSAEncryption");
                m16633s(configurableProvider, "RMD160", "org.bouncycastle.jcajce.provider.asymmetric.rsa.X931SignatureSpi$RIPEMD160WithRSAEncryption");
                m16633s(configurableProvider, "RIPEMD160", "org.bouncycastle.jcajce.provider.asymmetric.rsa.X931SignatureSpi$RIPEMD160WithRSAEncryption");
            }
            if (configurableProvider.mo16799a("RIPEMD256")) {
                m16629o(configurableProvider, "RIPEMD256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$RIPEMD256", InterfaceC0005c.f13f);
                m16629o(configurableProvider, "RMD256", "org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi$RIPEMD256", null);
            }
            if (configurableProvider.mo16799a("WHIRLPOOL")) {
                m16630p(configurableProvider, "Whirlpool", "org.bouncycastle.jcajce.provider.asymmetric.rsa.ISOSignatureSpi$WhirlpoolWithRSAEncryption");
                m16630p(configurableProvider, "WHIRLPOOL", "org.bouncycastle.jcajce.provider.asymmetric.rsa.ISOSignatureSpi$WhirlpoolWithRSAEncryption");
                m16633s(configurableProvider, "Whirlpool", "org.bouncycastle.jcajce.provider.asymmetric.rsa.X931SignatureSpi$WhirlpoolWithRSAEncryption");
                m16633s(configurableProvider, "WHIRLPOOL", "org.bouncycastle.jcajce.provider.asymmetric.rsa.X931SignatureSpi$WhirlpoolWithRSAEncryption");
            }
        }
    }

    static {
        HashMap map = new HashMap();
        f32816a = map;
        map.put("SupportedKeyClasses", "java.security.interfaces.RSAPublicKey|java.security.interfaces.RSAPrivateKey");
        map.put("SupportedKeyFormats", "PKCS#8|X.509");
    }
}
