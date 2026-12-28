package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import p410qz.C8783q;

/* JADX INFO: loaded from: classes2.dex */
public class PBESecretKeyFactory extends BaseSecretKeyFactory implements PBE {

    /* JADX INFO: renamed from: c */
    public final boolean f33698c;

    /* JADX INFO: renamed from: d */
    public final int f33699d;

    /* JADX INFO: renamed from: e */
    public final int f33700e;

    /* JADX INFO: renamed from: f */
    public final int f33701f;

    /* JADX INFO: renamed from: g */
    public final int f33702g;

    public PBESecretKeyFactory(String str, C8783q c8783q, boolean z9, int i11, int i12, int i13, int i14) {
        super(str, c8783q);
        this.f33698c = z9;
        this.f33699d = i11;
        this.f33700e = i12;
        this.f33701f = i13;
        this.f33702g = i14;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
    public final SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof PBEKeySpec)) {
            throw new InvalidKeySpecException("Invalid KeySpec");
        }
        PBEKeySpec pBEKeySpec = (PBEKeySpec) keySpec;
        if (pBEKeySpec.getSalt() == null) {
            return new BCPBEKey(this.f33668a, this.f33669b, this.f33699d, this.f33700e, this.f33701f, this.f33702g, pBEKeySpec, null);
        }
        boolean z9 = this.f33698c;
        int i11 = this.f33701f;
        int i12 = this.f33700e;
        int i13 = this.f33699d;
        return new BCPBEKey(this.f33668a, this.f33669b, this.f33699d, this.f33700e, this.f33701f, this.f33702g, pBEKeySpec, z9 ? PBE.Util.m16911d(pBEKeySpec, i13, i12, i11, this.f33702g) : PBE.Util.m16910c(pBEKeySpec, i13, i12, i11));
    }
}
