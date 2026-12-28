package org.bouncycastle.jcajce.provider.symmetric.util;

import d20.C3821a;
import java.security.AlgorithmParameterGeneratorSpi;
import java.security.AlgorithmParameters;
import java.security.Provider;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAlgorithmParameterGenerator extends AlgorithmParameterGeneratorSpi {

    /* JADX INFO: renamed from: a */
    public final C3821a f33641a = new C3821a();

    /* JADX INFO: renamed from: b */
    public SecureRandom f33642b;

    /* JADX INFO: renamed from: a */
    public final AlgorithmParameters m16887a(String str) {
        return AlgorithmParameters.getInstance(str, (Provider) this.f33641a.f21320b);
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public final void engineInit(int i11, SecureRandom secureRandom) {
        this.f33642b = secureRandom;
    }
}
