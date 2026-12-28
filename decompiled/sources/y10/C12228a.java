package y10;

import b50.AbstractC1064d;
import f00.C4469b;
import java.io.IOException;
import java.security.PrivateKey;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.jcajce.provider.asymmetric.compositesignatures.CompositeIndex;
import org.bouncycastle.jcajce.provider.asymmetric.mldsa.BCMLDSAPrivateKey;
import org.bouncycastle.jcajce.provider.asymmetric.mlkem.BCMLKEMPrivateKey;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8804x;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8783q;
import p514vz.InterfaceC10888a;
import p599yz.C12918q;
import p625zz.C13228a;
import t10.InterfaceC9705c;

/* JADX INFO: renamed from: y10.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12228a implements PrivateKey {

    /* JADX INFO: renamed from: a */
    public final List f46404a;

    /* JADX INFO: renamed from: b */
    public final List f46405b;

    /* JADX INFO: renamed from: c */
    public final C4469b f46406c;

    public C12228a(C4469b c4469b, PrivateKey[] privateKeyArr, Provider[] providerArr) {
        List listUnmodifiableList;
        this.f46406c = c4469b;
        if (privateKeyArr.length != 2) {
            throw new IllegalArgumentException("two keys required for composite private key");
        }
        ArrayList arrayList = new ArrayList(privateKeyArr.length);
        int i11 = 0;
        if (providerArr == null) {
            while (i11 < privateKeyArr.length) {
                arrayList.add(m21788b(privateKeyArr[i11]));
                i11++;
            }
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(providerArr.length);
            while (i11 < privateKeyArr.length) {
                arrayList2.add(providerArr[i11]);
                arrayList.add(m21788b(privateKeyArr[i11]));
                i11++;
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList2);
        }
        this.f46405b = listUnmodifiableList;
        this.f46404a = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m21787a(PrivateKey privateKey) throws IOException {
        String algorithm = privateKey.getAlgorithm();
        if (algorithm.contains("RSA")) {
            return C12918q.m22409q(privateKey.getEncoded()).m22410r().f36714a;
        }
        if (algorithm.contains("EC")) {
            C13228a c13228aM22702q = C13228a.m22702q(C12918q.m22409q(privateKey.getEncoded()).m22411s());
            if (c13228aM22702q.m22705t() != null) {
                c13228aM22702q = new C13228a((AbstractC8786r) c13228aM22702q.f48516a.mo18042F(1), c13228aM22702q.m22704s(0, -1));
            }
            return c13228aM22702q.m18007m("DER");
        }
        if (algorithm.contains("X25519") || algorithm.contains("X448")) {
            return AbstractC8786r.m18027B(C12918q.m22409q(privateKey.getEncoded()).m22411s()).f36714a;
        }
        throw new IOException("Unsupported traditional algorithm: ".concat(algorithm));
    }

    /* JADX INFO: renamed from: b */
    public static PrivateKey m21788b(PrivateKey privateKey) {
        if (privateKey instanceof BCMLDSAPrivateKey) {
            try {
                BCMLDSAPrivateKey bCMLDSAPrivateKey = (BCMLDSAPrivateKey) privateKey;
                return AbstractC1064d.m2647h(bCMLDSAPrivateKey.f33169a.f5676M) != null ? new BCMLDSAPrivateKey(bCMLDSAPrivateKey.f33169a.m3062a(1)) : new BCMLDSAPrivateKey(bCMLDSAPrivateKey.f33169a.m3062a(2));
            } catch (Exception unused) {
            }
        }
        return privateKey;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C12228a) {
            C12228a c12228a = (C12228a) obj;
            if (c12228a.f46406c.equals(this.f46406c) && this.f46404a.equals(c12228a.f46404a)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return (String) CompositeIndex.f32857c.get(this.f46406c.f21996a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        byte[] bArrM2647h;
        byte[] bArrM18007m;
        C4469b c4469b = this.f46406c;
        C8783q c8783q = c4469b.f21996a;
        boolean zContainsKey = org.bouncycastle.jcajce.provider.asymmetric.compositekem.CompositeIndex.f32839a.containsKey(c8783q);
        int i11 = 0;
        List list = this.f46404a;
        if (zContainsKey) {
            try {
                PrivateKey privateKey = (PrivateKey) list.get(0);
                PrivateKey privateKey2 = (PrivateKey) list.get(1);
                if (privateKey instanceof BCMLKEMPrivateKey) {
                    bArrM2647h = AbstractC1064d.m2647h(((BCMLKEMPrivateKey) privateKey).f33190a.f5477H);
                    if (bArrM2647h == null || bArrM2647h.length != 64) {
                        throw new IllegalStateException("ML-KEM private key must provide a 64-byte seed");
                    }
                } else {
                    bArrM2647h = C12918q.m22409q(privateKey.getEncoded()).m22410r().f36714a;
                    if (bArrM2647h.length != 64) {
                        throw new IllegalStateException("ML-KEM private key must be 64-byte seed");
                    }
                }
                return new C12918q(c4469b, AbstractC1064d.m2652m(bArrM2647h, m21787a(privateKey2)), (AbstractC8804x) null, (byte[]) null).getEncoded();
            } catch (IOException e2) {
                throw new IllegalStateException("unable to encode composite private key: " + e2.getMessage(), e2);
            }
        }
        if (c8783q.m18021I(InterfaceC10888a.f43399e)) {
            try {
                PrivateKey privateKey3 = (PrivateKey) list.get(0);
                PrivateKey privateKey4 = (PrivateKey) list.get(1);
                byte[] bArrM2647h2 = AbstractC1064d.m2647h(((BCMLDSAPrivateKey) privateKey3).f33169a.f5676M);
                C12918q c12918qM22409q = C12918q.m22409q(privateKey4.getEncoded());
                String algorithm = privateKey4.getAlgorithm();
                if (algorithm.contains("Ed")) {
                    bArrM18007m = AbstractC8786r.m18027B(c12918qM22409q.m22411s()).f36714a;
                } else if (algorithm.contains("EC")) {
                    C13228a c13228aM22702q = C13228a.m22702q(c12918qM22409q.m22411s());
                    if (c13228aM22702q.m22705t() != null) {
                        c13228aM22702q = new C13228a((AbstractC8786r) c13228aM22702q.f48516a.mo18042F(1), c13228aM22702q.m22704s(0, -1));
                    }
                    bArrM18007m = c13228aM22702q.m18007m("DER");
                } else {
                    bArrM18007m = c12918qM22409q.m22410r().f36714a;
                }
                return new C12918q(c4469b, AbstractC1064d.m2652m(bArrM2647h2, bArrM18007m), (AbstractC8804x) null, (byte[]) null).getEncoded();
            } catch (IOException e11) {
                throw AbstractC1064d.m2614B(e11, "unable to encode composite public key");
            }
        }
        C8756h c8756h = new C8756h();
        if (!InterfaceC9705c.f40065v.m18033x(c8783q)) {
            byte[] bArrM2652m = null;
            while (i11 < list.size()) {
                bArrM2652m = AbstractC1064d.m2652m(bArrM2652m, C12918q.m22409q(((PrivateKey) list.get(i11)).getEncoded()).m22410r().f36714a);
                i11++;
            }
            try {
                return new C12918q(c4469b, bArrM2652m, (AbstractC8804x) null, (byte[]) null).m18007m("DER");
            } catch (IOException e12) {
                throw AbstractC1064d.m2614B(e12, "unable to encode composite private key");
            }
        }
        while (i11 < list.size()) {
            c8756h.m17969a(C12918q.m22409q(((PrivateKey) list.get(i11)).getEncoded()));
            i11++;
        }
        try {
            C8737a1 c8737a1 = new C8737a1(c8756h);
            c8737a1.f36616c = -1;
            return new C12918q(c4469b, c8737a1, (AbstractC8804x) null, (byte[]) null).m18007m("DER");
        } catch (IOException e13) {
            throw AbstractC1064d.m2614B(e13, "unable to encode composite private key");
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return this.f46404a.hashCode();
    }

    public C12228a(C8783q c8783q, PrivateKey... privateKeyArr) {
        this.f46406c = new C4469b(c8783q);
        if (privateKeyArr.length == 0) {
            throw new IllegalArgumentException("at least one private key must be provided for the composite private key");
        }
        ArrayList arrayList = new ArrayList(privateKeyArr.length);
        for (PrivateKey privateKey : privateKeyArr) {
            arrayList.add(m21788b(privateKey));
        }
        this.f46404a = Collections.unmodifiableList(arrayList);
        this.f46405b = null;
    }
}
