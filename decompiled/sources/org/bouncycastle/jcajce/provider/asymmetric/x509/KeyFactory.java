package org.bouncycastle.jcajce.provider.asymmetric.x509;

import f00.C4478f0;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p599yz.C12918q;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFactory extends KeyFactorySpi {
    @Override // java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unknown KeySpec type: ".concat(keySpec.getClass().getName()));
        }
        try {
            C12918q c12918qM22409q = C12918q.m22409q(((PKCS8EncodedKeySpec) keySpec).getEncoded());
            PrivateKey privateKeyM16934n = BouncyCastleProvider.m16934n(c12918qM22409q);
            if (privateKeyM16934n != null) {
                return privateKeyM16934n;
            }
            throw new InvalidKeySpecException("no factory found for OID: " + c12918qM22409q.f47790b.f21996a);
        } catch (Exception e2) {
            throw new InvalidKeySpecException(e2.toString());
        }
    }

    @Override // java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof X509EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unknown KeySpec type: ".concat(keySpec.getClass().getName()));
        }
        try {
            C4478f0 c4478f0M11895q = C4478f0.m11895q(((X509EncodedKeySpec) keySpec).getEncoded());
            PublicKey publicKeyM16935o = BouncyCastleProvider.m16935o(c4478f0M11895q);
            if (publicKeyM16935o != null) {
                return publicKeyM16935o;
            }
            throw new InvalidKeySpecException("no factory found for OID: " + c4478f0M11895q.f22022a.f21996a);
        } catch (Exception e2) {
            throw new InvalidKeySpecException(e2.toString());
        }
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (cls.isAssignableFrom(PKCS8EncodedKeySpec.class) && key.getFormat().equals("PKCS#8")) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
        }
        if (cls.isAssignableFrom(X509EncodedKeySpec.class) && key.getFormat().equals("X.509")) {
            return new X509EncodedKeySpec(key.getEncoded());
        }
        throw new InvalidKeySpecException("not implemented yet " + key + " " + cls);
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        throw new InvalidKeyException("not implemented yet " + key);
    }
}
