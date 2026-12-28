package org.bouncycastle.jcajce.provider.symmetric;

import b50.AbstractC1071k;
import j10.AbstractC5985a;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import l00.C6507r;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class OpenSSLPBKDF {

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33589a = OpenSSLPBKDF.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("SecretKeyFactory.PBKDF-OPENSSL", f33589a.concat("$PBKDF"));
        }
    }

    public static class PBKDF extends BaseSecretKeyFactory {
        public PBKDF() {
            super("PBKDF-OpenSSL", null);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
        public final SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            if (!(keySpec instanceof PBEKeySpec)) {
                throw new InvalidKeySpecException("Invalid KeySpec");
            }
            PBEKeySpec pBEKeySpec = (PBEKeySpec) keySpec;
            if (pBEKeySpec.getSalt() == null) {
                throw new InvalidKeySpecException("missing required salt");
            }
            if (pBEKeySpec.getIterationCount() <= 0) {
                throw new InvalidKeySpecException("positive iteration count required: " + pBEKeySpec.getIterationCount());
            }
            if (pBEKeySpec.getKeyLength() <= 0) {
                throw new InvalidKeySpecException("positive key length required: " + pBEKeySpec.getKeyLength());
            }
            if (pBEKeySpec.getPassword().length == 0) {
                throw new IllegalArgumentException("password empty");
            }
            int i11 = AbstractC5985a.f26833a;
            C6507r c6507r = new C6507r();
            byte[] bArrM2679g = AbstractC1071k.m2679g(pBEKeySpec.getPassword());
            byte[] salt = pBEKeySpec.getSalt();
            int keyLength = pBEKeySpec.getKeyLength() / 8;
            byte[] bArr = new byte[16];
            byte[] bArr2 = new byte[keyLength];
            int i12 = keyLength;
            int i13 = 0;
            while (true) {
                c6507r.mo11227e(0, bArrM2679g.length, bArrM2679g);
                c6507r.mo11227e(0, salt.length, salt);
                c6507r.mo11225c(0, bArr);
                int i14 = i12 > 16 ? 16 : i12;
                System.arraycopy(bArr, 0, bArr2, i13, i14);
                i13 += i14;
                i12 -= i14;
                if (i12 == 0) {
                    byte[] bArr3 = new byte[keyLength];
                    System.arraycopy(bArr2, 0, bArr3, 0, keyLength);
                    return new SecretKeySpec(bArr3, "OpenSSLPBKDF");
                }
                c6507r.reset();
                c6507r.mo11227e(0, 16, bArr);
            }
        }
    }
}
