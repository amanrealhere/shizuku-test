package org.bouncycastle.jcajce.provider.asymmetric.compositesignatures;

import a00.InterfaceC0005c;
import b50.AbstractC1064d;
import d20.C3821a;
import d20.InterfaceC3822b;
import f00.C4469b;
import f00.C4478f0;
import g00.C5003g;
import g00.InterfaceC5009m;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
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
import p599yz.InterfaceC12916o;
import p625zz.InterfaceC13231d;
import t10.InterfaceC9705c;
import y10.C12228a;
import y10.C12229b;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi implements AsymmetricKeyInfoConverter {

    /* JADX INFO: renamed from: b */
    public static final HashMap f32858b;

    /* JADX INFO: renamed from: c */
    public static final HashMap f32859c;

    /* JADX INFO: renamed from: a */
    public InterfaceC3822b f32860a;

    static {
        C4469b c4469b = new C4469b(InterfaceC11575d.f44778n0);
        C4469b c4469b2 = new C4469b(InterfaceC11575d.f44780o0);
        C4469b c4469b3 = new C4469b(InterfaceC11575d.f44782p0);
        C4469b c4469b4 = new C4469b(InterfaceC7769a.f32526c);
        C4469b c4469b5 = new C4469b(InterfaceC7769a.f32527d);
        C4469b c4469bM16649c = m16649c(InterfaceC13231d.f48528H);
        C4469b c4469bM16649c2 = m16649c(InterfaceC13231d.f48521A);
        C4469b c4469bM16649c3 = m16649c(InterfaceC13231d.f48522B);
        C4469b c4469bM16649c4 = m16649c(InterfaceC0005c.f22o);
        C4469b c4469bM16649c5 = m16649c(InterfaceC0005c.f26s);
        C4469b c4469b6 = new C4469b(InterfaceC12916o.f47729N0);
        HashMap map = new HashMap();
        f32858b = map;
        HashMap map2 = new HashMap();
        f32859c = map2;
        C8783q c8783q = InterfaceC10888a.f43402h;
        map.put(c8783q, new C4469b[]{c4469b, c4469b6});
        C8783q c8783q2 = InterfaceC10888a.f43403i;
        map.put(c8783q2, new C4469b[]{c4469b, c4469b6});
        C8783q c8783q3 = InterfaceC10888a.f43404j;
        map.put(c8783q3, new C4469b[]{c4469b, c4469b4});
        C8783q c8783q4 = InterfaceC10888a.f43405k;
        map.put(c8783q4, new C4469b[]{c4469b, c4469bM16649c});
        C8783q c8783q5 = InterfaceC10888a.f43406l;
        map.put(c8783q5, new C4469b[]{c4469b2, c4469b6});
        C8783q c8783q6 = InterfaceC10888a.f43407m;
        map.put(c8783q6, new C4469b[]{c4469b2, c4469b6});
        C8783q c8783q7 = InterfaceC10888a.f43408n;
        map.put(c8783q7, new C4469b[]{c4469b2, c4469b6});
        C8783q c8783q8 = InterfaceC10888a.f43409o;
        map.put(c8783q8, new C4469b[]{c4469b2, c4469b6});
        C8783q c8783q9 = InterfaceC10888a.f43410p;
        map.put(c8783q9, new C4469b[]{c4469b2, c4469bM16649c});
        C8783q c8783q10 = InterfaceC10888a.f43411q;
        map.put(c8783q10, new C4469b[]{c4469b2, c4469bM16649c2});
        C8783q c8783q11 = InterfaceC10888a.f43412r;
        map.put(c8783q11, new C4469b[]{c4469b2, c4469bM16649c4});
        C8783q c8783q12 = InterfaceC10888a.f43413s;
        map.put(c8783q12, new C4469b[]{c4469b2, c4469b4});
        C8783q c8783q13 = InterfaceC10888a.f43414t;
        map.put(c8783q13, new C4469b[]{c4469b3, c4469bM16649c2});
        C8783q c8783q14 = InterfaceC10888a.f43415u;
        map.put(c8783q14, new C4469b[]{c4469b3, c4469bM16649c5});
        C8783q c8783q15 = InterfaceC10888a.f43416v;
        map.put(c8783q15, new C4469b[]{c4469b3, c4469b5});
        C8783q c8783q16 = InterfaceC10888a.f43418x;
        map.put(c8783q16, new C4469b[]{c4469b3, c4469b6});
        C8783q c8783q17 = InterfaceC10888a.f43419y;
        map.put(c8783q17, new C4469b[]{c4469b3, c4469bM16649c3});
        C8783q c8783q18 = InterfaceC10888a.f43417w;
        map.put(c8783q18, new C4469b[]{c4469b3, c4469b6});
        map2.put(c8783q, new int[]{1312, 268});
        map2.put(c8783q2, new int[]{1312, 284});
        map2.put(c8783q3, new int[]{1312, 32});
        map2.put(c8783q4, new int[]{1312, 76});
        map2.put(c8783q5, new int[]{1952, 256});
        map2.put(c8783q6, new int[]{1952, 256});
        map2.put(c8783q7, new int[]{1952, 542});
        map2.put(c8783q8, new int[]{1952, 542});
        map2.put(c8783q9, new int[]{1952, 76});
        map2.put(c8783q10, new int[]{1952, 87});
        map2.put(c8783q11, new int[]{1952, 76});
        map2.put(c8783q12, new int[]{1952, 32});
        map2.put(c8783q13, new int[]{2592, 87});
        map2.put(c8783q14, new int[]{2592, 87});
        map2.put(c8783q15, new int[]{2592, 57});
        map2.put(c8783q16, new int[]{2592, 542});
        map2.put(c8783q18, new int[]{2592, 256});
        map2.put(c8783q17, new int[]{2592, 93});
    }

    public KeyFactorySpi() {
        this(null);
    }

    /* JADX INFO: renamed from: c */
    public static C4469b m16649c(C8783q c8783q) {
        return new C4469b(InterfaceC5009m.f23604C, new C5003g(c8783q));
    }

    /* JADX INFO: renamed from: e */
    public static X509EncodedKeySpec[] m16650e(C8783q c8783q, AbstractC8741c[] abstractC8741cArr) throws IOException {
        X509EncodedKeySpec[] x509EncodedKeySpecArr = new X509EncodedKeySpec[abstractC8741cArr.length];
        C4478f0[] c4478f0Arr = new C4478f0[abstractC8741cArr.length];
        C4469b[] c4469bArr = (C4469b[]) f32858b.get(c8783q);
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
        AbstractC8801w abstractC8801wM18046D;
        if (this.f32860a == null) {
            this.f32860a = new C3821a();
        }
        C4469b c4469b = c4478f0.f22022a;
        AbstractC8741c abstractC8741c = c4478f0.f22023b;
        C8783q c8783q = c4469b.f21996a;
        byte[][] bArr = new byte[2][];
        int i11 = 0;
        try {
            abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8741c.m17955E());
        } catch (Exception unused) {
            int[] iArr = (int[]) f32859c.get(c8783q);
            byte[] bArrM17955E = abstractC8741c.m17955E();
            if (iArr != null) {
                int length = bArrM17955E.length;
                int i12 = iArr[0];
                if (length >= i12) {
                    byte[][] bArr2 = {new byte[i12], new byte[bArrM17955E.length - i12]};
                    System.arraycopy(bArrM17955E, 0, bArr2[0], 0, i12);
                    int i13 = iArr[0];
                    byte[] bArr3 = bArr2[1];
                    System.arraycopy(bArrM17955E, i13, bArr3, 0, bArr3.length);
                    abstractC8801wM18046D = null;
                    bArr = bArr2;
                }
            }
            throw new IOException("malformed composite public key: body shorter than the first component");
        }
        if (InterfaceC9705c.f40064u.m18033x(c8783q) || InterfaceC9705c.f40065v.m18033x(c8783q)) {
            if (abstractC8801wM18046D == null) {
                abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8741c.m17955E());
            }
            PublicKey[] publicKeyArr = new PublicKey[abstractC8801wM18046D.size()];
            while (i11 != abstractC8801wM18046D.size()) {
                C4478f0 c4478f0M11895q = C4478f0.m11895q(abstractC8801wM18046D.mo18042F(i11));
                try {
                    publicKeyArr[i11] = this.f32860a.mo11170A(c4478f0M11895q.f22022a.f21996a.m18019E()).generatePublic(new X509EncodedKeySpec(c4478f0M11895q.getEncoded()));
                    i11++;
                } catch (Exception e2) {
                    throw AbstractC1064d.m2620H(e2, "cannot decode generic composite: " + e2.getMessage());
                }
            }
            return new C12229b(InterfaceC9705c.f40065v, publicKeyArr);
        }
        try {
            int length2 = abstractC8801wM18046D == null ? bArr.length : abstractC8801wM18046D.size();
            if (length2 != 2) {
                throw new IOException("malformed composite public key: expected exactly two components");
            }
            List listM16651d = m16651d(c8783q);
            AbstractC8741c[] abstractC8741cArr = new AbstractC8741c[length2];
            for (int i14 = 0; i14 < length2; i14++) {
                if (abstractC8801wM18046D == null) {
                    abstractC8741cArr[i14] = new C8778o0(bArr[i14], 0);
                } else if (abstractC8801wM18046D.mo18042F(i14) instanceof C8805x0) {
                    abstractC8741cArr[i14] = new C8778o0(((C8805x0) abstractC8801wM18046D.mo18042F(i14)).f36714a, 0);
                } else {
                    abstractC8741cArr[i14] = (C8778o0) abstractC8801wM18046D.mo18042F(i14);
                }
            }
            X509EncodedKeySpec[] x509EncodedKeySpecArrM16650e = m16650e(c8783q, abstractC8741cArr);
            PublicKey[] publicKeyArr2 = new PublicKey[length2];
            while (i11 < length2) {
                publicKeyArr2[i11] = ((KeyFactory) listM16651d.get(i11)).generatePublic(x509EncodedKeySpecArrM16650e[i11]);
                i11++;
            }
            return new C12229b(c8783q, publicKeyArr2);
        } catch (GeneralSecurityException e11) {
            throw AbstractC1064d.m2620H(e11, e11.getMessage());
        }
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) throws IOException {
        byte[] bArr;
        C8805x0 c8805x0;
        if (this.f32860a == null) {
            this.f32860a = new C3821a();
        }
        C8783q c8783q = c12918q.f47790b.f21996a;
        int i11 = 0;
        if (InterfaceC9705c.f40064u.m18033x(c8783q) || InterfaceC9705c.f40065v.m18033x(c8783q)) {
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(c12918q.m22411s());
            PrivateKey[] privateKeyArr = new PrivateKey[abstractC8801wM18046D.size()];
            while (i11 != abstractC8801wM18046D.size()) {
                C12918q c12918qM22409q = C12918q.m22409q(AbstractC8801w.m18046D(abstractC8801wM18046D.mo18042F(i11)));
                try {
                    privateKeyArr[i11] = this.f32860a.mo11170A(c12918qM22409q.f47790b.f21996a.m18019E()).generatePrivate(new PKCS8EncodedKeySpec(c12918qM22409q.getEncoded()));
                    i11++;
                } catch (Exception e2) {
                    throw AbstractC1064d.m2620H(e2, "cannot decode generic composite: " + e2.getMessage());
                }
            }
            return new C12228a(InterfaceC9705c.f40065v, privateKeyArr);
        }
        try {
            List listM16651d = m16651d(c8783q);
            C8756h c8756h = new C8756h();
            try {
                bArr = AbstractC8786r.m18027B(c12918q.m22411s()).f36714a;
            } catch (Exception unused) {
                bArr = c12918q.m22410r().f36714a;
            }
            if (bArr.length < 32) {
                throw new IOException("malformed composite private key: body shorter than the ML-DSA seed");
            }
            c8756h.m17969a(new C8805x0(AbstractC1064d.m2659t(0, 32, bArr)));
            String algorithm = ((KeyFactory) listM16651d.get(1)).getAlgorithm();
            if (algorithm.equals("Ed25519")) {
                c8805x0 = new C8805x0(AbstractC1064d.m2652m(new byte[]{4, 32}, AbstractC1064d.m2659t(32, bArr.length, bArr)));
            } else {
                c8805x0 = algorithm.equals("Ed448") ? new C8805x0(AbstractC1064d.m2652m(new byte[]{4, 57}, AbstractC1064d.m2659t(32, bArr.length, bArr))) : new C8805x0(AbstractC1064d.m2659t(32, bArr.length, bArr));
            }
            c8756h.m17969a(c8805x0);
            InterfaceC8753g[] interfaceC8753gArrM17971d = c8756h.m17971d();
            PrivateKey[] privateKeyArr2 = new PrivateKey[interfaceC8753gArrM17971d.length];
            C4469b[] c4469bArr = (C4469b[]) f32858b.get(c8783q);
            while (i11 < interfaceC8753gArrM17971d.length) {
                InterfaceC8753g interfaceC8753g = interfaceC8753gArrM17971d[i11];
                if (interfaceC8753g instanceof AbstractC8786r) {
                    C8756h c8756h2 = new C8756h(3);
                    c8756h2.m17969a(c12918q.f47789a);
                    c8756h2.m17969a(c4469bArr[i11]);
                    c8756h2.m17969a(interfaceC8753gArrM17971d[i11]);
                    C8737a1 c8737a1 = new C8737a1(c8756h2);
                    c8737a1.f36616c = -1;
                    privateKeyArr2[i11] = ((KeyFactory) listM16651d.get(i11)).generatePrivate(new PKCS8EncodedKeySpec(C12918q.m22409q(c8737a1).getEncoded()));
                } else {
                    privateKeyArr2[i11] = ((KeyFactory) listM16651d.get(i11)).generatePrivate(new PKCS8EncodedKeySpec(C12918q.m22409q(AbstractC8801w.m18046D(interfaceC8753g)).getEncoded()));
                }
                i11++;
            }
            return new C12228a(c8783q, privateKeyArr2);
        } catch (GeneralSecurityException e11) {
            throw AbstractC1064d.m2620H(e11, e11.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    public final List m16651d(C8783q c8783q) throws NoSuchAlgorithmException {
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        String[] strArr = (String[]) CompositeIndex.f32855a.get(c8783q);
        if (strArr == null) {
            throw new NoSuchAlgorithmException("Cannot create KeyFactories. Unsupported algorithm identifier.");
        }
        arrayList.add(this.f32860a.mo11170A(CompositeIndex.m16647a(strArr[0])));
        arrayList.add(this.f32860a.mo11170A(CompositeIndex.m16647a(strArr[1])));
        return Collections.unmodifiableList(arrayList);
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if (this.f32860a == null) {
            this.f32860a = new C3821a();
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
        this.f32860a = c4206c;
    }
}
