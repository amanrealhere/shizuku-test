package org.bouncycastle.jcajce.provider.symmetric.util;

import com.samsung.android.ocr.AbstractC2834b;
import java.security.InvalidKeyException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactorySpi;
import javax.crypto.spec.SecretKeySpec;
import p410qz.C8783q;

/* JADX INFO: loaded from: classes2.dex */
public class BaseSecretKeyFactory extends SecretKeyFactorySpi implements PBE {

    /* JADX INFO: renamed from: a */
    public final String f33668a;

    /* JADX INFO: renamed from: b */
    public final C8783q f33669b;

    public BaseSecretKeyFactory(String str, C8783q c8783q) {
        this.f33668a = str;
        this.f33669b = c8783q;
    }

    @Override // javax.crypto.SecretKeyFactorySpi
    public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof SecretKeySpec) {
            return new SecretKeySpec(((SecretKeySpec) keySpec).getEncoded(), this.f33668a);
        }
        throw new InvalidKeySpecException("Invalid KeySpec");
    }

    @Override // javax.crypto.SecretKeyFactorySpi
    public KeySpec engineGetKeySpec(SecretKey secretKey, Class cls) throws InvalidKeySpecException {
        if (cls == null) {
            throw new InvalidKeySpecException("keySpec parameter is null");
        }
        if (secretKey == null) {
            throw new InvalidKeySpecException("key parameter is null");
        }
        if (SecretKeySpec.class.isAssignableFrom(cls)) {
            return new SecretKeySpec(secretKey.getEncoded(), this.f33668a);
        }
        try {
            return (KeySpec) cls.getConstructor(byte[].class).newInstance(secretKey.getEncoded());
        } catch (Exception e2) {
            throw new InvalidKeySpecException(e2.toString());
        }
    }

    @Override // javax.crypto.SecretKeyFactorySpi
    public final SecretKey engineTranslateKey(SecretKey secretKey) throws InvalidKeyException {
        if (secretKey == null) {
            throw new InvalidKeyException("key parameter is null");
        }
        String algorithm = secretKey.getAlgorithm();
        String str = this.f33668a;
        if (algorithm.equalsIgnoreCase(str)) {
            return new SecretKeySpec(secretKey.getEncoded(), str);
        }
        throw new InvalidKeyException(AbstractC2834b.m8493j("Key not of type ", str, "."));
    }
}
