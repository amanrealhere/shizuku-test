package org.bouncycastle.jcajce.provider.asymmetric;

import a00.InterfaceC0005c;
import b50.AbstractC1068h;
import f00.InterfaceC4496o0;
import g00.InterfaceC5009m;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Vector;
import k10.InterfaceC6280a;
import n10.InterfaceC7458a;
import org.bouncycastle.jcajce.provider.asymmetric.p353ec.KeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p474u9.AbstractC10162j7;
import p522w9.AbstractC11327u0;
import p536wz.InterfaceC11575d;
import p625zz.InterfaceC13231d;

/* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.asymmetric.EC */
/* JADX INFO: loaded from: classes2.dex */
public class C7892EC {

    /* JADX INFO: renamed from: a */
    public static final HashMap f32812a;

    /* JADX INFO: renamed from: b */
    public static final HashMap f32813b;

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.asymmetric.EC$Mappings */
    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16800b("AlgorithmParameters.EC", "org.bouncycastle.jcajce.provider.asymmetric.ec.AlgorithmParametersSpi", C7892EC.f32813b);
            HashMap map = C7892EC.f32812a;
            configurableProvider.mo16800b("KeyAgreement.ECDH", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DH", map);
            configurableProvider.mo16800b("KeyAgreement.ECDHC", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHC", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDH", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHC", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHU", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHUC", map);
            configurableProvider.mo16800b("KeyAgreement.ECDHWITHSHA1KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA1KDFAndSharedInfo", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHWITHSHA1KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$CDHwithSHA1KDFAndSharedInfo", map);
            configurableProvider.mo16800b("KeyAgreement.ECDHWITHSHA224KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA224KDFAndSharedInfo", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHWITHSHA224KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$CDHwithSHA224KDFAndSharedInfo", map);
            configurableProvider.mo16800b("KeyAgreement.ECDHWITHSHA256KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA256KDFAndSharedInfo", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHWITHSHA256KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$CDHwithSHA256KDFAndSharedInfo", map);
            configurableProvider.mo16800b("KeyAgreement.ECDHWITHSHA384KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA384KDFAndSharedInfo", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHWITHSHA384KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$CDHwithSHA384KDFAndSharedInfo", map);
            configurableProvider.mo16800b("KeyAgreement.ECDHWITHSHA512KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA512KDFAndSharedInfo", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHWITHSHA512KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$CDHwithSHA512KDFAndSharedInfo", map);
            C8783q c8783q = InterfaceC5009m.f23637q0;
            configurableProvider.mo16804f("KeyAgreement", c8783q, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA1KDFAndSharedInfo", map);
            C8783q c8783q2 = InterfaceC5009m.f23638r0;
            configurableProvider.mo16804f("KeyAgreement", c8783q2, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$CDHwithSHA1KDFAndSharedInfo", map);
            C8783q c8783q3 = InterfaceC13231d.f48529I;
            configurableProvider.mo16804f("KeyAgreement", c8783q3, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA224KDFAndSharedInfo", map);
            C8783q c8783q4 = InterfaceC13231d.f48533M;
            configurableProvider.mo16804f("KeyAgreement", c8783q4, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$CDHwithSHA224KDFAndSharedInfo", map);
            C8783q c8783q5 = InterfaceC13231d.f48530J;
            configurableProvider.mo16804f("KeyAgreement", c8783q5, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA256KDFAndSharedInfo", map);
            C8783q c8783q6 = InterfaceC13231d.f48534N;
            configurableProvider.mo16804f("KeyAgreement", c8783q6, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$CDHwithSHA256KDFAndSharedInfo", map);
            C8783q c8783q7 = InterfaceC13231d.f48531K;
            configurableProvider.mo16804f("KeyAgreement", c8783q7, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA384KDFAndSharedInfo", map);
            C8783q c8783q8 = InterfaceC13231d.f48535O;
            configurableProvider.mo16804f("KeyAgreement", c8783q8, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$CDHwithSHA384KDFAndSharedInfo", map);
            C8783q c8783q9 = InterfaceC13231d.f48532L;
            configurableProvider.mo16804f("KeyAgreement", c8783q9, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA512KDFAndSharedInfo", map);
            C8783q c8783q10 = InterfaceC13231d.f48536P;
            configurableProvider.mo16804f("KeyAgreement", c8783q10, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$CDHwithSHA512KDFAndSharedInfo", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHWITHSHA1CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA1CKDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHWITHSHA256CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA256CKDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHWITHSHA384CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA384CKDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHWITHSHA512CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHwithSHA512CKDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHUWITHSHA1CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHUwithSHA1CKDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHUWITHSHA224CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHUwithSHA224CKDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHUWITHSHA256CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHUwithSHA256CKDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHUWITHSHA384CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHUwithSHA384CKDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHUWITHSHA512CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHUwithSHA512CKDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHUWITHSHA1KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHUwithSHA1KDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHUWITHSHA224KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHUwithSHA224KDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHUWITHSHA256KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHUwithSHA256KDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHUWITHSHA384KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHUwithSHA384KDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECCDHUWITHSHA512KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$DHUwithSHA512KDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECKAEGWITHSHA1KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$ECKAEGwithSHA1KDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECKAEGWITHSHA224KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$ECKAEGwithSHA224KDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECKAEGWITHSHA256KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$ECKAEGwithSHA256KDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECKAEGWITHSHA384KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$ECKAEGwithSHA384KDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECKAEGWITHSHA512KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$ECKAEGwithSHA512KDF", map);
            configurableProvider.mo16804f("KeyAgreement", InterfaceC6280a.f27758k, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$ECKAEGwithSHA1KDF", map);
            configurableProvider.mo16804f("KeyAgreement", InterfaceC6280a.f27759l, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$ECKAEGwithSHA224KDF", map);
            configurableProvider.mo16804f("KeyAgreement", InterfaceC6280a.f27760m, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$ECKAEGwithSHA256KDF", map);
            configurableProvider.mo16804f("KeyAgreement", InterfaceC6280a.f27761n, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$ECKAEGwithSHA384KDF", map);
            configurableProvider.mo16804f("KeyAgreement", InterfaceC6280a.f27762o, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$ECKAEGwithSHA512KDF", map);
            configurableProvider.mo16804f("KeyAgreement", InterfaceC6280a.f27763p, "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$ECKAEGwithRIPEMD160KDF", map);
            configurableProvider.mo16800b("KeyAgreement.ECKAEGWITHRIPEMD160KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$ECKAEGwithRIPEMD160KDF", map);
            C8783q c8783q11 = InterfaceC5009m.f23604C;
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q11, "EC", new KeyFactorySpi.C7901EC());
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q, "EC", new KeyFactorySpi.C7901EC());
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q2, "EC", new KeyFactorySpi.C7901EC());
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q3, "EC", new KeyFactorySpi.C7901EC());
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q4, "EC", new KeyFactorySpi.C7901EC());
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q5, "EC", new KeyFactorySpi.C7901EC());
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q6, "EC", new KeyFactorySpi.C7901EC());
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q7, "EC", new KeyFactorySpi.C7901EC());
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q8, "EC", new KeyFactorySpi.C7901EC());
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q9, "EC", new KeyFactorySpi.C7901EC());
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q10, "EC", new KeyFactorySpi.C7901EC());
            AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q11);
            AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q);
            AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q2);
            AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q3);
            AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q4);
            AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q5);
            AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q6);
            AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q7);
            AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q8);
            AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q9);
            AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q10);
            if (!AbstractC1068h.m2669c("org.bouncycastle.ec.disable_mqv")) {
                configurableProvider.mo16800b("KeyAgreement.ECMQV", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQV", map);
                configurableProvider.mo16800b("KeyAgreement.ECMQVWITHSHA1CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA1CKDF", map);
                configurableProvider.mo16800b("KeyAgreement.ECMQVWITHSHA224CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA224CKDF", map);
                configurableProvider.mo16800b("KeyAgreement.ECMQVWITHSHA256CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA256CKDF", map);
                configurableProvider.mo16800b("KeyAgreement.ECMQVWITHSHA384CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA384CKDF", map);
                configurableProvider.mo16800b("KeyAgreement.ECMQVWITHSHA512CKDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA512CKDF", map);
                configurableProvider.mo16800b("KeyAgreement.ECMQVWITHSHA1KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA1KDF", map);
                configurableProvider.mo16800b("KeyAgreement.ECMQVWITHSHA224KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA224KDF", map);
                configurableProvider.mo16800b("KeyAgreement.ECMQVWITHSHA256KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA256KDF", map);
                configurableProvider.mo16800b("KeyAgreement.ECMQVWITHSHA384KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA384KDF", map);
                configurableProvider.mo16800b("KeyAgreement.ECMQVWITHSHA512KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA512KDF", map);
                StringBuilder sb2 = new StringBuilder("KeyAgreement.");
                C8783q c8783q12 = InterfaceC5009m.f23639s0;
                sb2.append(c8783q12);
                configurableProvider.mo16800b(sb2.toString(), "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA1KDFAndSharedInfo", map);
                StringBuilder sb3 = new StringBuilder("KeyAgreement.");
                C8783q c8783q13 = InterfaceC13231d.f48537Q;
                sb3.append(c8783q13);
                configurableProvider.mo16800b(sb3.toString(), "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA224KDFAndSharedInfo", map);
                StringBuilder sb4 = new StringBuilder("KeyAgreement.");
                C8783q c8783q14 = InterfaceC13231d.f48538R;
                sb4.append(c8783q14);
                configurableProvider.mo16800b(sb4.toString(), "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA256KDFAndSharedInfo", map);
                StringBuilder sb5 = new StringBuilder("KeyAgreement.");
                C8783q c8783q15 = InterfaceC13231d.f48539S;
                sb5.append(c8783q15);
                configurableProvider.mo16800b(sb5.toString(), "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA384KDFAndSharedInfo", map);
                StringBuilder sb6 = new StringBuilder("KeyAgreement.");
                C8783q c8783q16 = InterfaceC13231d.f48540T;
                sb6.append(c8783q16);
                configurableProvider.mo16800b(sb6.toString(), "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi$MQVwithSHA512KDFAndSharedInfo", map);
                AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q12, "ECMQV", new KeyFactorySpi.ECMQV());
                AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q12);
                AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q13, "ECMQV", new KeyFactorySpi.ECMQV());
                AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q13);
                AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q14, "ECMQV", new KeyFactorySpi.ECMQV());
                AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q14);
                AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q15, "ECMQV", new KeyFactorySpi.ECMQV());
                AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q15);
                AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q16, "ECMQV", new KeyFactorySpi.ECMQV());
                AsymmetricAlgorithmProvider.m16926m("EC", configurableProvider, c8783q16);
                configurableProvider.mo16803e("KeyFactory.ECMQV", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyFactorySpi$ECMQV");
                configurableProvider.mo16803e("KeyPairGenerator.ECMQV", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi$ECMQV");
            }
            configurableProvider.mo16803e("KeyFactory.EC", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyFactorySpi$EC");
            configurableProvider.mo16803e("KeyFactory.ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyFactorySpi$ECDSA");
            configurableProvider.mo16803e("KeyFactory.ECDH", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyFactorySpi$ECDH");
            configurableProvider.mo16803e("KeyFactory.ECDHC", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyFactorySpi$ECDHC");
            configurableProvider.mo16803e("KeyPairGenerator.EC", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi$EC");
            configurableProvider.mo16803e("KeyPairGenerator.ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi$ECDSA");
            configurableProvider.mo16803e("KeyPairGenerator.ECDH", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi$ECDH");
            configurableProvider.mo16803e("KeyPairGenerator.ECDHWITHSHA1KDF", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi$ECDH");
            configurableProvider.mo16803e("KeyPairGenerator.ECDHC", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi$ECDHC");
            configurableProvider.mo16803e("KeyPairGenerator.ECIES", "org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi$ECDH");
            configurableProvider.mo16800b("Cipher.ECIES", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIES", map);
            configurableProvider.mo16800b("Cipher.ECIESwithSHA1", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIES", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHSHA1", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIES", map);
            configurableProvider.mo16800b("Cipher.ECIESwithSHA256", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA256", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHSHA256", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA256", map);
            configurableProvider.mo16800b("Cipher.ECIESwithSHA384", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA384", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHSHA384", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA384", map);
            configurableProvider.mo16800b("Cipher.ECIESwithSHA512", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA512", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHSHA512", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA512", map);
            configurableProvider.mo16800b("Cipher.ECIESwithAES-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithAESCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHAES-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithAESCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESwithSHA1andAES-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithAESCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHSHA1ANDAES-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithAESCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESwithSHA256andAES-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA256andAESCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHSHA256ANDAES-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA256andAESCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESwithSHA384andAES-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA384andAESCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHSHA384ANDAES-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA384andAESCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESwithSHA512andAES-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA512andAESCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHSHA512ANDAES-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA512andAESCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESwithDESEDE-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithDESedeCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHDESEDE-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithDESedeCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESwithSHA1andDESEDE-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithDESedeCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHSHA1ANDDESEDE-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithDESedeCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESwithSHA256andDESEDE-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA256andDESedeCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHSHA256ANDDESEDE-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA256andDESedeCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESwithSHA384andDESEDE-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA384andDESedeCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHSHA384ANDDESEDE-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA384andDESedeCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESwithSHA512andDESEDE-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA512andDESedeCBC", map);
            configurableProvider.mo16800b("Cipher.ECIESWITHSHA512ANDDESEDE-CBC", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher$ECIESwithSHA512andDESedeCBC", map);
            configurableProvider.mo16800b("Cipher.ETSIKEMWITHSHA256", "org.bouncycastle.jcajce.provider.asymmetric.ec.IESKEMCipher$KEMwithSHA256", map);
            configurableProvider.mo16800b("Signature.ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDSA", map);
            configurableProvider.mo16800b("Signature.NONEwithECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDSAnone", map);
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA1withECDSA", "ECDSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.ECDSAwithSHA1", "ECDSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA1WITHECDSA", "ECDSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.ECDSAWITHSHA1", "ECDSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA1WithECDSA", "ECDSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.ECDSAWithSHA1", "ECDSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.1.2.840.10045.4.1", "ECDSA");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.Signature."), InterfaceC0005c.f14g, configurableProvider, "ECDSA");
            configurableProvider.mo16800b("Signature.ECDDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDetDSA", map);
            configurableProvider.mo16800b("Signature.SHA1WITHECDDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDetDSA", map);
            configurableProvider.mo16800b("Signature.SHA224WITHECDDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDetDSA224", map);
            configurableProvider.mo16800b("Signature.SHA256WITHECDDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDetDSA256", map);
            configurableProvider.mo16800b("Signature.SHA384WITHECDDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDetDSA384", map);
            configurableProvider.mo16800b("Signature.SHA512WITHECDDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDetDSA512", map);
            configurableProvider.mo16800b("Signature.SHA3-224WITHECDDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDetDSASha3_224", map);
            configurableProvider.mo16800b("Signature.SHA3-256WITHECDDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDetDSASha3_256", map);
            configurableProvider.mo16800b("Signature.SHA3-384WITHECDDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDetDSASha3_384", map);
            configurableProvider.mo16800b("Signature.SHA3-512WITHECDDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDetDSASha3_512", map);
            configurableProvider.mo16803e("Alg.Alias.Signature.DETECDSA", "ECDDSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA1WITHDETECDSA", "SHA1WITHECDDSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA224WITHDETECDSA", "SHA224WITHECDDSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA256WITHDETECDSA", "SHA256WITHECDDSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA384WITHDETECDSA", "SHA384WITHECDDSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA512WITHDETECDSA", "SHA512WITHECDDSA");
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA224", "ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDSA224", InterfaceC5009m.f23606E, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA256", "ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDSA256", InterfaceC5009m.f23607F, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA384", "ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDSA384", InterfaceC5009m.f23608G, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA512", "ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDSA512", InterfaceC5009m.f23609I, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA3-224", "ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDSASha3_224", InterfaceC11575d.f44762f0, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA3-256", "ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDSASha3_256", InterfaceC11575d.f44764g0, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA3-384", "ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDSASha3_384", InterfaceC11575d.f44766h0, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA3-512", "ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDSASha3_512", InterfaceC11575d.f44768i0, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHAKE128", "ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDSAShake128", InterfaceC4496o0.f22089q, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHAKE256", "ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDSAShake256", InterfaceC4496o0.f22090r, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "RIPEMD160", "ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecDSARipeMD160", InterfaceC0005c.f15h, map);
            configurableProvider.mo16800b("Signature.SHA1WITHECNR", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecNR", map);
            configurableProvider.mo16800b("Signature.SHA224WITHECNR", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecNR224", map);
            configurableProvider.mo16800b("Signature.SHA256WITHECNR", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecNR256", map);
            configurableProvider.mo16800b("Signature.SHA384WITHECNR", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecNR384", map);
            configurableProvider.mo16800b("Signature.SHA512WITHECNR", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecNR512", map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA1", "CVC-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA", InterfaceC7458a.f31213a, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA224", "CVC-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA224", InterfaceC7458a.f31214b, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA256", "CVC-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA256", InterfaceC7458a.f31215c, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA384", "CVC-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA384", InterfaceC7458a.f31216d, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA512", "CVC-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA512", InterfaceC7458a.f31217e, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA1", "PLAIN-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA", InterfaceC6280a.f27748a, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA224", "PLAIN-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA224", InterfaceC6280a.f27749b, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA256", "PLAIN-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA256", InterfaceC6280a.f27750c, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA384", "PLAIN-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA384", InterfaceC6280a.f27751d, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA512", "PLAIN-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA512", InterfaceC6280a.f27752e, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "RIPEMD160", "PLAIN-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecPlainDSARP160", InterfaceC6280a.f27753f, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA3-224", "PLAIN-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA3_224", InterfaceC6280a.f27754g, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA3-256", "PLAIN-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA3_256", InterfaceC6280a.f27755h, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA3-384", "PLAIN-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA3_384", InterfaceC6280a.f27756i, map);
            AsymmetricAlgorithmProvider.m16920g(configurableProvider, "SHA3-512", "PLAIN-ECDSA", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA3_512", InterfaceC6280a.f27757j, map);
            configurableProvider.mo16800b("Signature.NONEwithECDSAinP1363Format", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSANone", map);
            configurableProvider.mo16800b("Signature.SHA1withECDSAinP1363Format", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA", map);
            configurableProvider.mo16800b("Signature.SHA224withECDSAinP1363Format", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA224", map);
            configurableProvider.mo16800b("Signature.SHA256withECDSAinP1363Format", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA256", map);
            configurableProvider.mo16800b("Signature.SHA384withECDSAinP1363Format", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA384", map);
            configurableProvider.mo16800b("Signature.SHA512withECDSAinP1363Format", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA512", map);
            configurableProvider.mo16800b("Signature.SHA3-224withECDSAinP1363Format", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA3_224", map);
            configurableProvider.mo16800b("Signature.SHA3-256withECDSAinP1363Format", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA3_256", map);
            configurableProvider.mo16800b("Signature.SHA3-384withECDSAinP1363Format", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA3_384", map);
            configurableProvider.mo16800b("Signature.SHA3-512withECDSAinP1363Format", "org.bouncycastle.jcajce.provider.asymmetric.ec.SignatureSpi$ecCVCDSA3_512", map);
        }
    }

    static {
        int i11;
        String str;
        C8783q c8783qM20577f;
        HashMap map = new HashMap();
        f32812a = map;
        f32813b = new HashMap();
        map.put("SupportedKeyClasses", "java.security.interfaces.ECPublicKey|java.security.interfaces.ECPrivateKey");
        map.put("SupportedKeyFormats", "PKCS#8|X.509");
        Enumeration enumerationM20576e = AbstractC11327u0.m20576e();
        Hashtable hashtable = new Hashtable();
        while (enumerationM20576e.hasMoreElements()) {
            String str2 = (String) enumerationM20576e.nextElement();
            if (AbstractC10162j7.m19414a(str2) != null && (c8783qM20577f = AbstractC11327u0.m20577f(str2)) != null) {
                String strM18019E = c8783qM20577f.m18019E();
                Vector vector = (Vector) hashtable.get(strM18019E);
                if (vector == null) {
                    vector = new Vector();
                    hashtable.put(strM18019E, vector);
                }
                if (!vector.contains(str2)) {
                    vector.addElement(str2);
                }
            }
        }
        Enumeration enumerationKeys = hashtable.keys();
        Vector vector2 = new Vector();
        while (true) {
            i11 = 0;
            if (!enumerationKeys.hasMoreElements()) {
                break;
            }
            String str3 = (String) enumerationKeys.nextElement();
            Vector vector3 = (Vector) hashtable.get(str3);
            StringBuffer stringBuffer = new StringBuffer("[");
            C8783q c8783q = new C8783q(str3);
            if (InterfaceC5009m.f23634n0.m18033x(c8783q)) {
                str = "secp256r1,NIST P-256,X9.62 prime256v1";
            } else {
                if (InterfaceC5009m.f23628h0.m18033x(c8783q)) {
                    str = "secp192r1,NIST P-192,X9.62 prime192v1";
                } else {
                    if (c8783q.m18021I(InterfaceC5009m.f23627g0) || c8783q.m18021I(InterfaceC5009m.f23610J)) {
                        stringBuffer.append("X9.62 ");
                    }
                    while (i11 < vector3.size()) {
                        if (i11 > 0) {
                            stringBuffer.append(",");
                        }
                        String str4 = (String) vector3.elementAt(i11);
                        if ((c8783q.m18021I(InterfaceC13231d.f48541a) || InterfaceC5009m.f23634n0.m18033x(c8783q) || InterfaceC5009m.f23628h0.m18033x(c8783q)) && (str4.startsWith("K-") || str4.startsWith("B-") || str4.startsWith("P-"))) {
                            stringBuffer.append("NIST ");
                        }
                        stringBuffer.append(str4);
                        i11++;
                    }
                }
                stringBuffer.append(",");
                stringBuffer.append(str3);
                stringBuffer.append("]");
                vector2.addElement(stringBuffer.toString());
            }
            stringBuffer.append(str);
            stringBuffer.append(",");
            stringBuffer.append(str3);
            stringBuffer.append("]");
            vector2.addElement(stringBuffer.toString());
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        while (i11 < vector2.size()) {
            if (i11 > 0) {
                stringBuffer2.append("|");
            }
            stringBuffer2.append((String) vector2.elementAt(i11));
            i11++;
        }
        f32813b.put("SupportedCurves", stringBuffer2.toString());
    }
}
