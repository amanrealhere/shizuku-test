package i40;

import f00.C4478f0;
import h30.C5307b;
import h30.C5308c;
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
import sz.InterfaceC9589a;
import t40.AbstractC9722a;
import u30.AbstractC10021d;

/* JADX INFO: renamed from: i40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5642c extends AbstractC9722a {

    /* JADX INFO: renamed from: c */
    public static final HashSet f25724c;

    static {
        HashSet hashSet = new HashSet();
        f25724c = hashSet;
        hashSet.add(InterfaceC9589a.f39565o3);
        hashSet.add(InterfaceC9589a.f39571p3);
        hashSet.add(InterfaceC9589a.f39577q3);
        hashSet.add(InterfaceC9589a.f39583r3);
        hashSet.add(InterfaceC9589a.f39589s3);
        hashSet.add(InterfaceC9589a.f39595t3);
        hashSet.add(InterfaceC9589a.f39601u3);
        hashSet.add(InterfaceC9589a.f39607v3);
        hashSet.add(InterfaceC9589a.f39613w3);
        hashSet.add(InterfaceC9589a.f39619x3);
        hashSet.add(InterfaceC9589a.f39625y3);
        hashSet.add(InterfaceC9589a.f39631z3);
        hashSet.add(InterfaceC9589a.f39319A3);
        hashSet.add(InterfaceC9589a.f39325B3);
        hashSet.add(InterfaceC9589a.f39331C3);
        hashSet.add(InterfaceC9589a.f39337D3);
        hashSet.add(InterfaceC9589a.f39343E3);
        hashSet.add(InterfaceC9589a.f39349F3);
        hashSet.add(InterfaceC9589a.f39355G3);
        hashSet.add(InterfaceC9589a.f39361H3);
        hashSet.add(InterfaceC9589a.f39367I3);
        hashSet.add(InterfaceC9589a.f39373J3);
        hashSet.add(InterfaceC9589a.f39379K3);
        hashSet.add(InterfaceC9589a.f39385L3);
        hashSet.add(InterfaceC9589a.f39391M3);
        hashSet.add(InterfaceC9589a.f39397N3);
        hashSet.add(InterfaceC9589a.f39403O3);
        hashSet.add(InterfaceC9589a.f39409P3);
        hashSet.add(InterfaceC9589a.f39415Q3);
        hashSet.add(InterfaceC9589a.f39421R3);
        hashSet.add(InterfaceC9589a.f39427S3);
        hashSet.add(InterfaceC9589a.f39433T3);
        hashSet.add(InterfaceC9589a.f39439U3);
        hashSet.add(InterfaceC9589a.f39445V3);
        hashSet.add(InterfaceC9589a.f39451W3);
        hashSet.add(InterfaceC9589a.f39457X3);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        C5641b c5641b = new C5641b();
        c5641b.f25723a = (C5308c) AbstractC10021d.m19289a(c4478f0);
        return c5641b;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C5640a c5640a = new C5640a();
        c5640a.f25722b = c12918q.f47792d;
        c5640a.f25721a = (C5307b) AbstractC12547o0.m22078a(c12918q);
        return c5640a;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C5640a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((C5640a) key).getEncoded());
            }
        } else {
            if (!(key instanceof C5641b)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((C5641b) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C5640a) || (key instanceof C5641b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
