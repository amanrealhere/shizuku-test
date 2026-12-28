package o40;

import f00.C4478f0;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p578y9.AbstractC12547o0;
import p599yz.C12918q;
import q30.C8504b;
import q30.C8505c;
import sz.InterfaceC9589a;
import t40.AbstractC9722a;
import u30.AbstractC10021d;

/* JADX INFO: renamed from: o40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7817c extends AbstractC9722a {

    /* JADX INFO: renamed from: c */
    public static final HashSet f32636c;

    static {
        HashSet hashSet = new HashSet();
        f32636c = hashSet;
        hashSet.add(InterfaceC9589a.f39534j2);
        hashSet.add(InterfaceC9589a.f39540k2);
        hashSet.add(InterfaceC9589a.f39546l2);
        hashSet.add(InterfaceC9589a.f39552m2);
        hashSet.add(InterfaceC9589a.f39558n2);
        hashSet.add(InterfaceC9589a.f39564o2);
        hashSet.add(InterfaceC9589a.f39570p2);
        hashSet.add(InterfaceC9589a.f39576q2);
        hashSet.add(InterfaceC9589a.f39582r2);
        hashSet.add(InterfaceC9589a.f39588s2);
        hashSet.add(InterfaceC9589a.f39594t2);
        hashSet.add(InterfaceC9589a.f39600u2);
        hashSet.add(InterfaceC9589a.f39606v2);
        hashSet.add(InterfaceC9589a.f39612w2);
        hashSet.add(InterfaceC9589a.f39618x2);
        hashSet.add(InterfaceC9589a.f39624y2);
        hashSet.add(InterfaceC9589a.f39630z2);
        hashSet.add(InterfaceC9589a.f39318A2);
        hashSet.add(InterfaceC9589a.f39324B2);
        hashSet.add(InterfaceC9589a.f39330C2);
        hashSet.add(InterfaceC9589a.f39336D2);
        hashSet.add(InterfaceC9589a.f39342E2);
        hashSet.add(InterfaceC9589a.f39348F2);
        hashSet.add(InterfaceC9589a.f39354G2);
        hashSet.add(InterfaceC9589a.f39360H2);
        hashSet.add(InterfaceC9589a.f39366I2);
        hashSet.add(InterfaceC9589a.f39372J2);
        hashSet.add(InterfaceC9589a.f39378K2);
        hashSet.add(InterfaceC9589a.f39384L2);
        hashSet.add(InterfaceC9589a.f39390M2);
        hashSet.add(InterfaceC9589a.f39396N2);
        hashSet.add(InterfaceC9589a.f39402O2);
        hashSet.add(InterfaceC9589a.f39408P2);
        hashSet.add(InterfaceC9589a.f39414Q2);
        hashSet.add(InterfaceC9589a.f39420R2);
        hashSet.add(InterfaceC9589a.f39426S2);
        hashSet.add(InterfaceC9589a.f39432T2);
        hashSet.add(InterfaceC9589a.f39438U2);
        hashSet.add(InterfaceC9589a.f39444V2);
        hashSet.add(InterfaceC9589a.f39450W2);
        hashSet.add(InterfaceC9589a.f39456X2);
        hashSet.add(InterfaceC9589a.f39462Y2);
        hashSet.add(InterfaceC9589a.f39468Z2);
        hashSet.add(InterfaceC9589a.f39475a3);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        C7816b c7816b = new C7816b();
        c7816b.f32635a = (C8505c) AbstractC10021d.m19289a(c4478f0);
        return c7816b;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C7815a c7815a = new C7815a();
        c7815a.f32634b = c12918q.f47792d;
        c7815a.f32633a = (C8504b) AbstractC12547o0.m22078a(c12918q);
        return c7815a;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C7815a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((C7815a) key).getEncoded());
            }
        } else {
            if (!(key instanceof C7816b)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((C7816b) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C7815a) || (key instanceof C7816b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
