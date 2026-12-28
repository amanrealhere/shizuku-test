package org.bouncycastle.jcajce.provider.asymmetric.compositekem;

import a00.InterfaceC0005c;
import b50.AbstractC1064d;
import d20.C3821a;
import d20.InterfaceC3822b;
import f00.C4469b;
import f00.C4478f0;
import g00.InterfaceC5009m;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import o10.InterfaceC7769a;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import p115e8.C4206c;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8778o0;
import p410qz.C8783q;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p514vz.InterfaceC10888a;
import p536wz.InterfaceC11575d;
import p599yz.C12918q;
import p599yz.C12920s;
import p599yz.InterfaceC12916o;
import p625zz.InterfaceC13231d;
import y10.C12228a;
import y10.C12229b;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi implements AsymmetricKeyInfoConverter {

    /* JADX INFO: renamed from: b */
    public static final HashMap f32850b;

    /* JADX INFO: renamed from: c */
    public static final HashMap f32851c;

    /* JADX INFO: renamed from: a */
    public InterfaceC3822b f32852a;

    static {
        C4469b c4469b = new C4469b(InterfaceC11575d.f44742S0);
        C4469b c4469b2 = new C4469b(InterfaceC11575d.f44744T0);
        C8783q c8783q = InterfaceC12916o.f47739S0;
        try {
            C4469b c4469b3 = new C4469b(InterfaceC11575d.f44751a);
            C4469b c4469b4 = new C4469b(c8783q, new C12920s(c4469b3, new C4469b(InterfaceC12916o.f47741T0, c4469b3), new C4469b(InterfaceC12916o.f47743U0, new C8805x0(new byte[0]))));
            C4469b c4469b5 = new C4469b(InterfaceC7769a.f32524a);
            C4469b c4469b6 = new C4469b(InterfaceC7769a.f32525b);
            C8783q c8783q2 = InterfaceC13231d.f48528H;
            C8783q c8783q3 = InterfaceC5009m.f23604C;
            C4469b c4469b7 = new C4469b(c8783q3, c8783q2);
            C4469b c4469b8 = new C4469b(c8783q3, InterfaceC13231d.f48521A);
            C4469b c4469b9 = new C4469b(c8783q3, InterfaceC13231d.f48522B);
            C4469b c4469b10 = new C4469b(c8783q3, InterfaceC0005c.f22o);
            C4469b c4469b11 = new C4469b(c8783q3, InterfaceC0005c.f26s);
            HashMap map = new HashMap();
            f32850b = map;
            HashMap map2 = new HashMap();
            f32851c = map2;
            C8783q c8783q4 = InterfaceC10888a.f43420z;
            map.put(c8783q4, new C4469b[]{c4469b, c4469b4});
            C8783q c8783q5 = InterfaceC10888a.f43384A;
            map.put(c8783q5, new C4469b[]{c4469b, c4469b4});
            C8783q c8783q6 = InterfaceC10888a.f43385B;
            map.put(c8783q6, new C4469b[]{c4469b, c4469b4});
            C8783q c8783q7 = InterfaceC10888a.f43386C;
            map.put(c8783q7, new C4469b[]{c4469b, c4469b5});
            C8783q c8783q8 = InterfaceC10888a.f43387D;
            map.put(c8783q8, new C4469b[]{c4469b, c4469b7});
            C8783q c8783q9 = InterfaceC10888a.f43388E;
            map.put(c8783q9, new C4469b[]{c4469b, c4469b8});
            C8783q c8783q10 = InterfaceC10888a.f43389F;
            map.put(c8783q10, new C4469b[]{c4469b, c4469b10});
            C8783q c8783q11 = InterfaceC10888a.f43390G;
            map.put(c8783q11, new C4469b[]{c4469b2, c4469b4});
            C8783q c8783q12 = InterfaceC10888a.f43391H;
            map.put(c8783q12, new C4469b[]{c4469b2, c4469b8});
            C8783q c8783q13 = InterfaceC10888a.f43392I;
            map.put(c8783q13, new C4469b[]{c4469b2, c4469b11});
            C8783q c8783q14 = InterfaceC10888a.f43393J;
            map.put(c8783q14, new C4469b[]{c4469b2, c4469b6});
            C8783q c8783q15 = InterfaceC10888a.f43394K;
            map.put(c8783q15, new C4469b[]{c4469b2, c4469b9});
            map2.put(c8783q4, new int[]{1184, 270});
            map2.put(c8783q5, new int[]{1184, 398});
            map2.put(c8783q6, new int[]{1184, 526});
            map2.put(c8783q7, new int[]{1184, 32});
            map2.put(c8783q8, new int[]{1184, 65});
            map2.put(c8783q9, new int[]{1184, 97});
            map2.put(c8783q10, new int[]{1184, 65});
            map2.put(c8783q11, new int[]{1568, 398});
            map2.put(c8783q12, new int[]{1568, 97});
            map2.put(c8783q13, new int[]{1568, 97});
            map2.put(c8783q14, new int[]{1568, 56});
            map2.put(c8783q15, new int[]{1568, 133});
        } catch (Exception e2) {
            throw new RuntimeException("Failed to create RSA-OAEP parameters", e2);
        }
    }

    public KeyFactorySpi() {
        this(null);
    }

    /* JADX INFO: renamed from: d */
    public static X509EncodedKeySpec[] m16645d(C8783q c8783q, AbstractC8741c[] abstractC8741cArr) throws IOException {
        X509EncodedKeySpec[] x509EncodedKeySpecArr = new X509EncodedKeySpec[abstractC8741cArr.length];
        C4478f0[] c4478f0Arr = new C4478f0[abstractC8741cArr.length];
        C4469b[] c4469bArr = (C4469b[]) f32850b.get(c8783q);
        if (c4469bArr == null) {
            throw new IOException("Cannot create key specs. Unsupported algorithm identifier.");
        }
        c4478f0Arr[0] = new C4478f0(c4469bArr[0], abstractC8741cArr[0]);
        c4478f0Arr[1] = new C4478f0(c4469bArr[1], abstractC8741cArr[1]);
        x509EncodedKeySpecArr[0] = new X509EncodedKeySpec(c4478f0Arr[0].getEncoded());
        x509EncodedKeySpecArr[1] = new X509EncodedKeySpec(c4478f0Arr[1].getEncoded());
        return x509EncodedKeySpecArr;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) throws IOException {
        if (this.f32852a == null) {
            this.f32852a = new C3821a();
        }
        C8783q c8783q = c4478f0.f22022a.f21996a;
        AbstractC8741c abstractC8741c = c4478f0.f22023b;
        int[] iArr = (int[]) f32851c.get(c8783q);
        byte[] bArrM17955E = abstractC8741c.m17955E();
        if (iArr != null) {
            int length = bArrM17955E.length;
            int i11 = iArr[0];
            if (length >= i11) {
                byte[][] bArr = {new byte[i11], new byte[bArrM17955E.length - i11]};
                System.arraycopy(bArrM17955E, 0, bArr[0], 0, i11);
                int i12 = iArr[0];
                byte[] bArr2 = bArr[1];
                System.arraycopy(bArrM17955E, i12, bArr2, 0, bArr2.length);
                try {
                    List listM16646c = m16646c(c8783q);
                    AbstractC8741c[] abstractC8741cArr = new AbstractC8741c[2];
                    for (int i13 = 0; i13 < 2; i13++) {
                        abstractC8741cArr[i13] = new C8778o0(bArr[i13], 0);
                    }
                    X509EncodedKeySpec[] x509EncodedKeySpecArrM16645d = m16645d(c8783q, abstractC8741cArr);
                    C4469b c4469b = new C4469b(c8783q);
                    PublicKey[] publicKeyArr = new PublicKey[2];
                    Provider[] providerArr = new Provider[2];
                    int i14 = 0;
                    int i15 = 0;
                    while (i14 < 2) {
                        PublicKey publicKeyGeneratePublic = ((KeyFactory) listM16646c.get(i14)).generatePublic(x509EncodedKeySpecArrM16645d[i14]);
                        Provider provider = ((KeyFactory) listM16646c.get(i14)).getProvider();
                        if (i15 == 2) {
                            throw new IllegalStateException("only 2 allowed in composite");
                        }
                        publicKeyArr[i15] = publicKeyGeneratePublic;
                        providerArr[i15] = provider;
                        i14++;
                        i15++;
                    }
                    return (providerArr[0] == null && providerArr[1] == null) ? new C12229b(c4469b, publicKeyArr, null) : new C12229b(c4469b, publicKeyArr, providerArr);
                } catch (GeneralSecurityException e2) {
                    throw AbstractC1064d.m2620H(e2, e2.getMessage());
                }
            }
        }
        throw new IOException("malformed composite public key: body shorter than the first component");
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) throws IOException {
        PKCS8EncodedKeySpec pKCS8EncodedKeySpec;
        if (this.f32852a == null) {
            this.f32852a = new C3821a();
        }
        C8783q c8783q = c12918q.f47790b.f21996a;
        try {
            List listM16646c = m16646c(c8783q);
            byte[] bArr = c12918q.m22410r().f36714a;
            if (bArr.length < 64) {
                throw new IOException("malformed composite private key: body shorter than the ML-KEM seed");
            }
            C8756h c8756h = new C8756h();
            c8756h.m17969a(new C8805x0(AbstractC1064d.m2659t(0, 64, bArr)));
            c8756h.m17969a(new C8805x0(AbstractC1064d.m2659t(64, bArr.length, bArr)));
            InterfaceC8753g[] interfaceC8753gArrM17971d = c8756h.m17971d();
            C4469b c4469b = new C4469b(c8783q);
            PrivateKey[] privateKeyArr = new PrivateKey[2];
            Provider[] providerArr = new Provider[2];
            C4469b[] c4469bArr = (C4469b[]) f32850b.get(c8783q);
            int i11 = 0;
            int i12 = 0;
            while (i11 < interfaceC8753gArrM17971d.length) {
                InterfaceC8753g interfaceC8753g = interfaceC8753gArrM17971d[i11];
                if (interfaceC8753g instanceof AbstractC8786r) {
                    C8756h c8756h2 = new C8756h(3);
                    c8756h2.m17969a(c12918q.f47789a);
                    c8756h2.m17969a(c4469bArr[i11]);
                    c8756h2.m17969a(interfaceC8753gArrM17971d[i11]);
                    C8737a1 c8737a1 = new C8737a1(c8756h2);
                    c8737a1.f36616c = -1;
                    pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(C12918q.m22409q(c8737a1).getEncoded());
                } else {
                    pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(C12918q.m22409q(AbstractC8801w.m18046D(interfaceC8753g)).getEncoded());
                }
                PrivateKey privateKeyGeneratePrivate = ((KeyFactory) listM16646c.get(i11)).generatePrivate(pKCS8EncodedKeySpec);
                Provider provider = ((KeyFactory) listM16646c.get(i11)).getProvider();
                if (i12 == 2) {
                    throw new IllegalStateException("only 2 allowed in composite");
                }
                privateKeyArr[i12] = privateKeyGeneratePrivate;
                providerArr[i12] = provider;
                i11++;
                i12++;
            }
            return (providerArr[0] == null && providerArr[1] == null) ? new C12228a(c4469b, privateKeyArr, null) : new C12228a(c4469b, privateKeyArr, providerArr);
        } catch (GeneralSecurityException e2) {
            throw AbstractC1064d.m2620H(e2, e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public final List m16646c(C8783q c8783q) throws NoSuchAlgorithmException {
        ArrayList arrayList = new ArrayList();
        String[] strArr = (String[]) CompositeIndex.f32839a.get(c8783q);
        if (strArr == null) {
            throw new NoSuchAlgorithmException("Cannot create KeyFactories. Unsupported algorithm identifier.");
        }
        arrayList.add(this.f32852a.mo11170A(CompositeIndex.m16634a(strArr[0])));
        arrayList.add(this.f32852a.mo11170A(CompositeIndex.m16634a(strArr[1])));
        return Collections.unmodifiableList(arrayList);
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if (this.f32852a == null) {
            this.f32852a = new C3821a();
        }
        try {
            if (key instanceof PrivateKey) {
                return mo331b(C12918q.m22409q(key.getEncoded()));
            }
            if (key instanceof PublicKey) {
                return mo330a(C4478f0.m11895q(key.getEncoded()));
            }
            throw new InvalidKeyException("Key not recognized");
        } catch (IOException e2) {
            throw new InvalidKeyException("Key could not be parsed: " + e2.getMessage());
        }
    }

    public KeyFactorySpi(C4206c c4206c) {
        this.f32852a = c4206c;
    }
}
