package org.bouncycastle.jcajce.provider.symmetric.util;

import h00.AbstractC5254o;
import h00.C5236f;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public class BaseKeyGenerator extends KeyGeneratorSpi {

    /* JADX INFO: renamed from: a */
    public final String f33663a;

    /* JADX INFO: renamed from: b */
    public final int f33664b;

    /* JADX INFO: renamed from: c */
    public final C5236f f33665c;

    /* JADX INFO: renamed from: d */
    public boolean f33666d = true;

    public BaseKeyGenerator(String str, int i11, C5236f c5236f) {
        this.f33663a = str;
        this.f33664b = i11;
        this.f33665c = c5236f;
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public SecretKey engineGenerateKey() {
        boolean z9 = this.f33666d;
        C5236f c5236f = this.f33665c;
        if (z9) {
            c5236f.mo12713b(new C5236f(this.f33664b, AbstractC5254o.m12722b()));
            this.f33666d = false;
        }
        return new SecretKeySpec(c5236f.mo12712a(), this.f33663a);
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public void engineInit(int i11, SecureRandom secureRandom) {
        if (secureRandom == null) {
            try {
                secureRandom = AbstractC5254o.m12722b();
            } catch (IllegalArgumentException e2) {
                throw new InvalidParameterException(e2.getMessage());
            }
        }
        this.f33665c.mo12713b(new C5236f(i11, secureRandom));
        this.f33666d = false;
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(SecureRandom secureRandom) {
        if (secureRandom != null) {
            this.f33665c.mo12713b(new C5236f(this.f33664b, secureRandom));
            this.f33666d = false;
        }
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("Not Implemented");
    }
}
