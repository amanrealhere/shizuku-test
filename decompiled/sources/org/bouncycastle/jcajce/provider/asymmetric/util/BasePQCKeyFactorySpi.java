package org.bouncycastle.jcajce.provider.asymmetric.util;

import com.samsung.android.ocr.AbstractC2834b;
import f00.C4478f0;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Set;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import p410qz.C8783q;
import p599yz.C12918q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BasePQCKeyFactorySpi extends KeyFactorySpi implements AsymmetricKeyInfoConverter {

    /* JADX INFO: renamed from: a */
    public final Set f33311a;

    /* JADX INFO: renamed from: b */
    public final C8783q f33312b;

    public BasePQCKeyFactorySpi(Set set) {
        this.f33312b = null;
        this.f33311a = set;
    }

    /* JADX INFO: renamed from: c */
    public final void m16729c(C8783q c8783q) throws InvalidKeySpecException {
        C8783q c8783q2 = this.f33312b;
        if (c8783q2 != null) {
            if (!c8783q2.m18033x(c8783q)) {
                throw new InvalidKeySpecException(AbstractC2834b.m8495l("incorrect algorithm OID for key: ", c8783q));
            }
        } else if (!this.f33311a.contains(c8783q)) {
            throw new InvalidKeySpecException(AbstractC2834b.m8495l("incorrect algorithm OID for key: ", c8783q));
        }
    }

    @Override // java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            C12918q c12918qM22409q = C12918q.m22409q(((PKCS8EncodedKeySpec) keySpec).getEncoded());
            m16729c(c12918qM22409q.f47790b.f21996a);
            return mo331b(c12918qM22409q);
        } catch (IllegalStateException e2) {
            throw new InvalidKeySpecException(e2.getMessage());
        } catch (InvalidKeySpecException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new InvalidKeySpecException(e12.toString());
        }
    }

    @Override // java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof X509EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
        }
        try {
            C4478f0 c4478f0M11895q = C4478f0.m11895q(((X509EncodedKeySpec) keySpec).getEncoded());
            m16729c(c4478f0M11895q.f22022a.f21996a);
            return mo330a(c4478f0M11895q);
        } catch (InvalidKeySpecException e2) {
            throw e2;
        } catch (Exception e11) {
            throw new InvalidKeySpecException(e11.toString());
        }
    }

    public BasePQCKeyFactorySpi(C8783q c8783q) {
        this.f33312b = c8783q;
        this.f33311a = null;
    }
}
