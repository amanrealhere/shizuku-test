package org.bouncycastle.jcajce.provider.asymmetric.gost;

import com.samsung.android.ocr.AbstractC2834b;
import f00.C4478f0;
import h20.C5292i;
import h20.C5293j;
import h20.C5294k;
import h20.C5295l;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.KeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8805x0;
import p599yz.C12918q;
import tz.C9933f;
import tz.InterfaceC9928a;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi {
    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) throws IOException {
        C8783q c8783q = c4478f0.f22022a.f21996a;
        if (!c8783q.m18033x(InterfaceC9928a.f40643k)) {
            throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
        }
        BCGOST3410PublicKey bCGOST3410PublicKey = new BCGOST3410PublicKey();
        C9933f c9933fM19189q = C9933f.m19189q(c4478f0.f22022a.f21997b);
        try {
            byte[] bArr = ((C8805x0) c4478f0.m11896r()).f36714a;
            byte[] bArr2 = new byte[bArr.length];
            for (int i11 = 0; i11 != bArr.length; i11++) {
                bArr2[i11] = bArr[(bArr.length - 1) - i11];
            }
            bCGOST3410PublicKey.f33160a = new BigInteger(1, bArr2);
            bCGOST3410PublicKey.f33161b = C5292i.m12757a(c9933fM19189q);
            return bCGOST3410PublicKey;
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in GOST3410 public key");
        }
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) throws IOException {
        BigInteger bigInteger;
        C8783q c8783q = c12918q.f47790b.f21996a;
        if (!c8783q.m18033x(InterfaceC9928a.f40643k)) {
            throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
        }
        BCGOST3410PrivateKey bCGOST3410PrivateKey = new BCGOST3410PrivateKey();
        bCGOST3410PrivateKey.f33159c = new PKCS12BagAttributeCarrierImpl();
        C9933f c9933fM19189q = C9933f.m19189q(c12918q.f47790b.f21997b);
        AbstractC8792t abstractC8792tM22411s = c12918q.m22411s();
        if (abstractC8792tM22411s instanceof C8768l) {
            bigInteger = C8768l.m17994B(abstractC8792tM22411s).m17998C();
        } else {
            byte[] bArr = AbstractC8786r.m18027B(c12918q.m22411s()).f36714a;
            byte[] bArr2 = new byte[bArr.length];
            for (int i11 = 0; i11 != bArr.length; i11++) {
                bArr2[i11] = bArr[(bArr.length - 1) - i11];
            }
            bigInteger = new BigInteger(1, bArr2);
        }
        bCGOST3410PrivateKey.f33157a = bigInteger;
        bCGOST3410PrivateKey.f33158b = C5292i.m12757a(c9933fM19189q);
        return bCGOST3410PrivateKey;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) {
        if (!(keySpec instanceof C5293j)) {
            return super.engineGeneratePrivate(keySpec);
        }
        C5293j c5293j = (C5293j) keySpec;
        BCGOST3410PrivateKey bCGOST3410PrivateKey = new BCGOST3410PrivateKey();
        bCGOST3410PrivateKey.f33159c = new PKCS12BagAttributeCarrierImpl();
        bCGOST3410PrivateKey.f33157a = c5293j.f24534a;
        bCGOST3410PrivateKey.f33158b = new C5292i(new C5294k(c5293j.f24535b, c5293j.f24536c, c5293j.f24537d));
        return bCGOST3410PrivateKey;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) {
        if (!(keySpec instanceof C5295l)) {
            return super.engineGeneratePublic(keySpec);
        }
        C5295l c5295l = (C5295l) keySpec;
        BCGOST3410PublicKey bCGOST3410PublicKey = new BCGOST3410PublicKey();
        bCGOST3410PublicKey.f33160a = c5295l.f24541a;
        bCGOST3410PublicKey.f33161b = new C5292i(new C5294k(c5295l.f24542b, c5295l.f24543c, c5295l.f24544d));
        return bCGOST3410PublicKey;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) {
        if (cls.isAssignableFrom(C5295l.class) && (key instanceof BCGOST3410PublicKey)) {
            BCGOST3410PublicKey bCGOST3410PublicKey = (BCGOST3410PublicKey) key;
            C5294k c5294k = bCGOST3410PublicKey.f33161b.f24530a;
            BigInteger bigInteger = bCGOST3410PublicKey.f33160a;
            BigInteger bigInteger2 = c5294k.f24538a;
            BigInteger bigInteger3 = c5294k.f24539b;
            BigInteger bigInteger4 = c5294k.f24540c;
            C5295l c5295l = new C5295l();
            c5295l.f24541a = bigInteger;
            c5295l.f24542b = bigInteger2;
            c5295l.f24543c = bigInteger3;
            c5295l.f24544d = bigInteger4;
            return c5295l;
        }
        if (!cls.isAssignableFrom(C5293j.class) || !(key instanceof BCGOST3410PrivateKey)) {
            return super.engineGetKeySpec(key, cls);
        }
        BCGOST3410PrivateKey bCGOST3410PrivateKey = (BCGOST3410PrivateKey) key;
        C5294k c5294k2 = bCGOST3410PrivateKey.f33158b.f24530a;
        BigInteger bigInteger5 = bCGOST3410PrivateKey.f33157a;
        BigInteger bigInteger6 = c5294k2.f24538a;
        BigInteger bigInteger7 = c5294k2.f24539b;
        BigInteger bigInteger8 = c5294k2.f24540c;
        C5293j c5293j = new C5293j();
        c5293j.f24534a = bigInteger5;
        c5293j.f24535b = bigInteger6;
        c5293j.f24536c = bigInteger7;
        c5293j.f24537d = bigInteger8;
        return c5293j;
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if (key instanceof BCGOST3410PublicKey) {
            BCGOST3410PublicKey bCGOST3410PublicKey = (BCGOST3410PublicKey) key;
            BCGOST3410PublicKey bCGOST3410PublicKey2 = new BCGOST3410PublicKey();
            bCGOST3410PublicKey2.f33160a = bCGOST3410PublicKey.f33160a;
            bCGOST3410PublicKey2.f33161b = bCGOST3410PublicKey.f33161b;
            return bCGOST3410PublicKey2;
        }
        if (!(key instanceof BCGOST3410PrivateKey)) {
            throw new InvalidKeyException("key type unknown");
        }
        BCGOST3410PrivateKey bCGOST3410PrivateKey = (BCGOST3410PrivateKey) key;
        BCGOST3410PrivateKey bCGOST3410PrivateKey2 = new BCGOST3410PrivateKey();
        bCGOST3410PrivateKey2.f33159c = new PKCS12BagAttributeCarrierImpl();
        bCGOST3410PrivateKey2.f33157a = bCGOST3410PrivateKey.f33157a;
        bCGOST3410PrivateKey2.f33158b = bCGOST3410PrivateKey.f33158b;
        return bCGOST3410PrivateKey2;
    }
}
