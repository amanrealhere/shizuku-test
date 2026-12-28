package org.bouncycastle.jce.provider;

import b40.C1002c;
import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c40.C1550e;
import com.samsung.android.ocr.AbstractC2834b;
import d40.C3926c;
import e40.C4192c;
import f00.C4478f0;
import f40.C4565c;
import g40.C5053c;
import h00.AbstractC5254o;
import h00.InterfaceC5242i;
import h40.C5316c;
import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import m40.C7159c;
import n40.C7479c;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jcajce.provider.symmetric.util.ClassUtil;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p474u9.AbstractC10177l0;
import p514vz.InterfaceC10888a;
import p599yz.C12918q;
import p599yz.InterfaceC12916o;
import q10.InterfaceC8491a;
import r40.C8849c;
import s20.InterfaceC9395e;
import s40.C9411c;
import sz.InterfaceC9589a;
import x30.C11608a;

/* JADX INFO: loaded from: classes2.dex */
public final class BouncyCastleProvider extends Provider implements ConfigurableProvider {

    /* JADX INFO: renamed from: H */
    public static final InterfaceC5242i[] f33720H;

    /* JADX INFO: renamed from: L */
    public static final String[] f33721L;

    /* JADX INFO: renamed from: M */
    public static final String[] f33722M;

    /* JADX INFO: renamed from: Q */
    public static final String[] f33723Q;

    /* JADX INFO: renamed from: X */
    public static final String[] f33724X;

    /* JADX INFO: renamed from: Y */
    public static final String[] f33725Y;

    /* JADX INFO: renamed from: Z */
    public static final String[] f33726Z;

    /* JADX INFO: renamed from: b */
    public static final String f33727b;

    /* JADX INFO: renamed from: c */
    public static final ProviderConfiguration f33728c;

    /* JADX INFO: renamed from: d */
    public static final HashMap f33729d;

    /* JADX INFO: renamed from: e */
    public static final Class f33730e;

    /* JADX INFO: renamed from: f */
    public static final String[] f33731f;

    /* JADX INFO: renamed from: s */
    public static final String[] f33732s;

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f33733a;

    public static class JcaCryptoService implements InterfaceC5242i {

        /* JADX INFO: renamed from: a */
        public final String f33739a;

        public JcaCryptoService(String str) {
            this.f33739a = str;
        }

        @Override // h00.InterfaceC5242i
        /* JADX INFO: renamed from: a */
        public final String mo2767a() {
            return this.f33739a;
        }
    }

    static {
        Logger.getLogger(BouncyCastleProvider.class.getName());
        f33727b = "BouncyCastle Security Provider v1.85";
        BouncyCastleProviderConfiguration bouncyCastleProviderConfiguration = new BouncyCastleProviderConfiguration();
        bouncyCastleProviderConfiguration.f33740a = new ThreadLocal();
        bouncyCastleProviderConfiguration.f33741b = new ThreadLocal();
        bouncyCastleProviderConfiguration.f33742c = new HashSet();
        bouncyCastleProviderConfiguration.f33743d = new HashMap();
        f33728c = bouncyCastleProviderConfiguration;
        f33729d = new HashMap();
        f33730e = ClassUtil.m16901a("java.security.cert.PKIXRevocationChecker", BouncyCastleProvider.class);
        f33731f = new String[]{"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT", "ARGON2", "HKDF"};
        f33732s = new String[]{"SipHash", "SipHash128", "Poly1305"};
        f33720H = new InterfaceC5242i[]{new JcaCryptoService("AES"), new JcaCryptoService("ARC4"), new JcaCryptoService("ARIA"), new JcaCryptoService("Blowfish"), new JcaCryptoService("Camellia"), new JcaCryptoService("CAST5"), new JcaCryptoService("CAST6"), new JcaCryptoService("ChaCha"), new JcaCryptoService("DES"), new JcaCryptoService("DESede"), new JcaCryptoService("GOST28147"), new JcaCryptoService("Grainv1"), new JcaCryptoService("Grain128"), new JcaCryptoService("HC128"), new JcaCryptoService("HC256"), new JcaCryptoService("IDEA"), new JcaCryptoService("LEA"), new JcaCryptoService("Noekeon"), new JcaCryptoService("RC2"), new JcaCryptoService("RC5"), new JcaCryptoService("RC6"), new JcaCryptoService("Rijndael"), new JcaCryptoService("Salsa20"), new JcaCryptoService("SEED"), new JcaCryptoService("Serpent"), new JcaCryptoService("Shacal2"), new JcaCryptoService("Skipjack"), new JcaCryptoService("SM4"), new JcaCryptoService("TEA"), new JcaCryptoService("Twofish"), new JcaCryptoService("Threefish"), new JcaCryptoService("VMPC"), new JcaCryptoService("VMPCKSA3"), new JcaCryptoService("XTEA"), new JcaCryptoService("XSalsa20"), new JcaCryptoService("XChaCha"), new JcaCryptoService("OpenSSLPBKDF"), new JcaCryptoService("DSTU7624"), new JcaCryptoService("GOST3412_2015"), new JcaCryptoService("Zuc")};
        f33721L = new String[]{"X509", "IES", "COMPOSITE", "EXTERNAL", "CompositeSignatures", "NoSig"};
        f33722M = new String[]{"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM", "EdEC", "LMS", "NTRU", "Falcon", "CONTEXT", "SLHDSA", "MLDSA", "MLKEM", "CMCE", "FrodoKEM", "CompositeKEMs"};
        f33723Q = new String[]{"GOST3411", "Keccak", "MD2", "MD4", "MD5", "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564", "Haraka", "Blake3"};
        f33724X = new String[]{"BC", "BCFKS", "PKCS12"};
        f33725Y = new String[]{"DRBG"};
        f33726Z = new String[]{"HKDF", "PBKDF2", "SCRYPT"};
    }

    public BouncyCastleProvider() {
        super("BC", 1.85d, f33727b);
        this.f33733a = new ConcurrentHashMap();
        AccessController.doPrivileged(new PrivilegedAction() { // from class: org.bouncycastle.jce.provider.BouncyCastleProvider.1
            @Override // java.security.PrivilegedAction
            public final Object run() {
                String str;
                String str2;
                String[] strArr = BouncyCastleProvider.f33723Q;
                BouncyCastleProvider bouncyCastleProvider = BouncyCastleProvider.this;
                bouncyCastleProvider.m16936p("org.bouncycastle.jcajce.provider.digest.", strArr);
                bouncyCastleProvider.m16936p("org.bouncycastle.jcajce.provider.symmetric.", BouncyCastleProvider.f33731f);
                bouncyCastleProvider.m16936p("org.bouncycastle.jcajce.provider.symmetric.", BouncyCastleProvider.f33732s);
                InterfaceC5242i[] interfaceC5242iArr = BouncyCastleProvider.f33720H;
                for (int i11 = 0; i11 != interfaceC5242iArr.length; i11++) {
                    InterfaceC5242i interfaceC5242i = interfaceC5242iArr[i11];
                    AbstractC5254o.m12721a();
                    bouncyCastleProvider.m16937q("org.bouncycastle.jcajce.provider.symmetric.", interfaceC5242i.mo2767a());
                }
                bouncyCastleProvider.m16936p("org.bouncycastle.jcajce.provider.asymmetric.", BouncyCastleProvider.f33721L);
                bouncyCastleProvider.m16936p("org.bouncycastle.jcajce.provider.asymmetric.", BouncyCastleProvider.f33722M);
                bouncyCastleProvider.m16936p("org.bouncycastle.jcajce.provider.keystore.", BouncyCastleProvider.f33724X);
                bouncyCastleProvider.m16936p("org.bouncycastle.jcajce.provider.drbg.", BouncyCastleProvider.f33725Y);
                bouncyCastleProvider.m16936p("org.bouncycastle.jcajce.provider.kdf.", BouncyCastleProvider.f33726Z);
                bouncyCastleProvider.mo16805g(InterfaceC9395e.f38713a, new C5053c(4));
                bouncyCastleProvider.mo16805g(InterfaceC9395e.f38714b, new C5053c(1));
                int i12 = 6;
                bouncyCastleProvider.mo16805g(InterfaceC9395e.f38715c, new C5053c(i12));
                bouncyCastleProvider.mo16805g(InterfaceC8491a.f36004a, new C5053c(i12));
                bouncyCastleProvider.mo16805g(InterfaceC10888a.f43400f, new C5053c(i12));
                int i13 = 7;
                bouncyCastleProvider.mo16805g(InterfaceC9395e.f38716d, new C5053c(i13));
                bouncyCastleProvider.mo16805g(InterfaceC8491a.f36005b, new C5053c(i13));
                bouncyCastleProvider.mo16805g(InterfaceC10888a.f43401g, new C5053c(i13));
                bouncyCastleProvider.mo16805g(InterfaceC12916o.f47730N1, new C5053c(0));
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39526i0, new C5053c(3));
                C8783q c8783q = InterfaceC9589a.f39610w0;
                bouncyCastleProvider.mo16805g(c8783q, new C1550e(c8783q));
                C8783q c8783q2 = InterfaceC9589a.f39616x0;
                bouncyCastleProvider.mo16805g(c8783q2, new C1550e(c8783q2));
                C8783q c8783q3 = InterfaceC9589a.f39622y0;
                bouncyCastleProvider.mo16805g(c8783q3, new C1550e(c8783q3));
                C8783q c8783q4 = InterfaceC9589a.f39628z0;
                bouncyCastleProvider.mo16805g(c8783q4, new C1550e(c8783q4));
                int i14 = 9;
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39400O0, new C5053c(i14));
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39412Q0, new C5053c(i14));
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39424S0, new C5053c(i14));
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39436U0, new C5053c(i14));
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39448W0, new C5053c(i14));
                int i15 = 8;
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39455X1, new C5053c(i15));
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39461Y1, new C5053c(i15));
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39467Z1, new C5053c(i15));
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39481b2, new C4565c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39488c2, new C4565c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39495d2, new C4565c());
                int i16 = 2;
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39629z1, new C5053c(i16));
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39317A1, new C5053c(i16));
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39323B1, new C5053c(i16));
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39329C1, new C5053c(i16));
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39502e2, new C5316c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39509f2, new C5316c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39516g2, new C5316c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39522h2, new C5316c());
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39534j2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39540k2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39546l2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39552m2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39558n2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39564o2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39570p2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39576q2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39582r2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39588s2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39594t2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39600u2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39630z2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39318A2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39324B2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39330C2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39336D2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39342E2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39348F2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39354G2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39360H2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39366I2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39372J2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39378K2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39384L2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39390M2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39396N2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39402O2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39408P2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39414Q2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39420R2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39426S2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39432T2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39438U2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39444V2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39450W2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39456X2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39462Y2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39468Z2);
                AbstractC6317a.m14154B(bouncyCastleProvider, InterfaceC9589a.f39475a3);
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39320A4, new C7479c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39326B4, new C7479c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39332C4, new C7479c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39338D4, new C7479c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39344E4, new C7479c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39350F4, new C7479c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39356G4, new C7479c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39362H4, new C7479c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39368I4, new C7479c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39374J4, new C7479c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39380K4, new C7479c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39386L4, new C7479c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39489c3, new C1002c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39496d3, new C1002c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39503e3, new C1002c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39510f3, new C1002c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39517g3, new C1002c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39523h3, new C1002c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39529i3, new C1002c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39535j3, new C1002c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39541k3, new C1002c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39547l3, new C1002c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39553m3, new C1002c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39559n3, new C1002c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39398N4, new C7159c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39404O4, new C7159c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39410P4, new C7159c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39416Q4, new C7159c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39422R4, new C7159c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39428S4, new C7159c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39434T4, new C7159c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39440U4, new C7159c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39446V4, new C7159c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39452W4, new C7159c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39458X4, new C7159c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39464Y4, new C7159c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39572p4, new C3926c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39578q4, new C3926c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39584r4, new C3926c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39463Y3, new C9411c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39469Z3, new C9411c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39476a4, new C9411c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39483b4, new C9411c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39490c4, new C9411c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39497d4, new C9411c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39504e4, new C9411c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39511f4, new C9411c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39518g4, new C9411c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39524h4, new C9411c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39530i4, new C9411c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39536j4, new C9411c());
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39565o3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39571p3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39577q3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39583r3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39589s3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39595t3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39601u3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39607v3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39613w3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39619x3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39625y3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39631z3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39319A3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39325B3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39331C3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39337D3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39343E3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39349F3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39355G3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39361H3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39367I3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39373J3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39379K3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39385L3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39391M3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39397N3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39403O3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39409P3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39415Q3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39421R3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39427S3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39433T3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39439U3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39445V3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39451W3);
                AbstractC6317a.m14181y(bouncyCastleProvider, InterfaceC9589a.f39457X3);
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39548l4, new C8849c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39554m4, new C8849c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39560n4, new C8849c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39620x4, new C4192c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39626y4, new C4192c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39632z4, new C4192c());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39477a5, new C11608a());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39484b5, new C11608a());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39491c5, new C11608a());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39498d5, new C11608a());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39505e5, new C11608a());
                bouncyCastleProvider.mo16805g(InterfaceC9589a.f39512f5, new C11608a());
                bouncyCastleProvider.put("X509Store.CERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertCollection");
                bouncyCastleProvider.put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreAttrCertCollection");
                bouncyCastleProvider.put("X509Store.CRL/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCRLCollection");
                bouncyCastleProvider.put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertPairCollection");
                bouncyCastleProvider.put("X509Store.CERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCerts");
                bouncyCastleProvider.put("X509Store.CRL/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCRLs");
                bouncyCastleProvider.put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
                bouncyCastleProvider.put("X509Store.CERTIFICATEPAIR/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
                bouncyCastleProvider.put("X509StreamParser.CERTIFICATE", "org.bouncycastle.jce.provider.X509CertParser");
                bouncyCastleProvider.put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.bouncycastle.jce.provider.X509AttrCertParser");
                bouncyCastleProvider.put("X509StreamParser.CRL", "org.bouncycastle.jce.provider.X509CRLParser");
                bouncyCastleProvider.put("X509StreamParser.CERTIFICATEPAIR", "org.bouncycastle.jce.provider.X509CertPairParser");
                bouncyCastleProvider.put("Cipher.BROKENPBEWITHMD5ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
                bouncyCastleProvider.put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
                bouncyCastleProvider.put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
                Class cls = BouncyCastleProvider.f33730e;
                bouncyCastleProvider.put("CertPathValidator.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
                bouncyCastleProvider.put("CertPathBuilder.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
                if (cls != null) {
                    str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8";
                    bouncyCastleProvider.put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8");
                    str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8";
                } else {
                    str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi";
                    bouncyCastleProvider.put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
                    str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi";
                }
                bouncyCastleProvider.put("CertPathBuilder.RFC3280", str2);
                bouncyCastleProvider.put("CertPathValidator.PKIX", str);
                bouncyCastleProvider.put("CertPathBuilder.PKIX", str2);
                bouncyCastleProvider.put("CertStore.Collection", "org.bouncycastle.jce.provider.CertStoreCollectionSpi");
                bouncyCastleProvider.put("CertStore.LDAP", "org.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
                bouncyCastleProvider.put("CertStore.Multi", "org.bouncycastle.jce.provider.MultiCertStoreSpi");
                bouncyCastleProvider.put("Alg.Alias.CertStore.X509LDAP", "LDAP");
                return null;
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public static PrivateKey m16934n(C12918q c12918q) throws IOException {
        AsymmetricKeyInfoConverter asymmetricKeyInfoConverter;
        try {
            C8783q c8783q = c12918q.f47790b.f21996a;
            HashMap map = f33729d;
            synchronized (map) {
                asymmetricKeyInfoConverter = (AsymmetricKeyInfoConverter) map.get(c8783q);
            }
            if (asymmetricKeyInfoConverter == null) {
                return null;
            }
            return asymmetricKeyInfoConverter.mo331b(c12918q);
        } catch (IOException e2) {
            throw e2;
        } catch (RuntimeException e11) {
            throw AbstractC1064d.m2620H(e11, "malformed private key");
        }
    }

    /* JADX INFO: renamed from: o */
    public static PublicKey m16935o(C4478f0 c4478f0) throws IOException {
        AsymmetricKeyInfoConverter asymmetricKeyInfoConverter;
        try {
            if (c4478f0.f22022a.f21996a.m18021I(InterfaceC9589a.f39526i0)) {
                return new C5053c(3).mo330a(c4478f0);
            }
            C8783q c8783q = c4478f0.f22022a.f21996a;
            HashMap map = f33729d;
            synchronized (map) {
                asymmetricKeyInfoConverter = (AsymmetricKeyInfoConverter) map.get(c8783q);
            }
            if (asymmetricKeyInfoConverter == null) {
                return null;
            }
            return asymmetricKeyInfoConverter.mo330a(c4478f0);
        } catch (IOException e2) {
            throw e2;
        } catch (RuntimeException e11) {
            throw AbstractC1064d.m2620H(e11, "malformed public key");
        }
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: a */
    public final boolean mo16799a(String str) {
        return containsKey("MessageDigest.".concat(str)) || containsKey("Alg.Alias.MessageDigest.".concat(str));
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: b */
    public final void mo16800b(String str, String str2, Map map) {
        mo16803e(str, str2);
        mo16801c(str, map);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: c */
    public final void mo16801c(String str, Map map) {
        put(str + " ImplementedIn", "Software");
        for (String str2 : map.keySet()) {
            String strM19442h = AbstractC10177l0.m19442h(str, " ", str2);
            if (containsKey(strM19442h)) {
                throw new IllegalStateException(AbstractC2834b.m8493j("duplicate provider attribute key (", strM19442h, ") found"));
            }
            put(strM19442h, map.get(str2));
        }
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: d */
    public final void mo16802d(String str, C8783q c8783q, String str2) {
        mo16803e(str + "." + c8783q, str2);
        mo16803e(str + ".OID." + c8783q, str2);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: e */
    public final void mo16803e(String str, String str2) {
        if (containsKey(str)) {
            throw new IllegalStateException(AbstractC2834b.m8493j("duplicate provider key (", str, ") found"));
        }
        put(str, str2);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: f */
    public final void mo16804f(String str, C8783q c8783q, String str2, Map map) {
        mo16802d(str, c8783q, str2);
        mo16801c(str + "." + c8783q, map);
        mo16801c(str + ".OID." + c8783q, map);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    /* JADX INFO: renamed from: g */
    public final void mo16805g(C8783q c8783q, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter) {
        HashMap map = f33729d;
        synchronized (map) {
            map.put(c8783q, asymmetricKeyInfoConverter);
        }
    }

    @Override // java.security.Provider
    public final Provider.Service getService(final String str, final String str2) {
        Provider.Service service;
        final String strM19442h = AbstractC10177l0.m19442h(str, ".", AbstractC1071k.m2680h(str2));
        Provider.Service service2 = (Provider.Service) this.f33733a.get(strM19442h);
        if (service2 != null) {
            return service2;
        }
        synchronized (this) {
            try {
                service = (Provider.Service) (!this.f33733a.containsKey(strM19442h) ? AccessController.doPrivileged(new PrivilegedAction<Provider.Service>(this) { // from class: org.bouncycastle.jce.provider.BouncyCastleProvider.2

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ BouncyCastleProvider f33738d;

                    {
                        this.f33738d = this;
                    }

                    @Override // java.security.PrivilegedAction
                    public final Provider.Service run() {
                        String str3 = str;
                        String str4 = str2;
                        BouncyCastleProvider bouncyCastleProvider = this.f33738d;
                        Provider.Service service3 = BouncyCastleProvider.super.getService(str3, str4);
                        if (service3 == null || service3.getClassName() == null) {
                            return null;
                        }
                        bouncyCastleProvider.f33733a.put(strM19442h, service3);
                        bouncyCastleProvider.remove(service3.getType() + "." + service3.getAlgorithm());
                        bouncyCastleProvider.putService(service3);
                        return service3;
                    }
                }) : this.f33733a.get(strM19442h));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return service;
    }

    /* JADX INFO: renamed from: p */
    public final void m16936p(String str, String[] strArr) {
        for (int i11 = 0; i11 != strArr.length; i11++) {
            m16937q(str, strArr[i11]);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m16937q(String str, String str2) {
        Class clsM16901a = ClassUtil.m16901a(str + str2 + "$Mappings", BouncyCastleProvider.class);
        if (clsM16901a != null) {
            try {
                ((AlgorithmProvider) clsM16901a.newInstance()).mo16628a(this);
            } catch (Exception e2) {
                throw new InternalError("cannot create instance of " + str + str2 + "$Mappings : " + e2);
            }
        }
    }
}
