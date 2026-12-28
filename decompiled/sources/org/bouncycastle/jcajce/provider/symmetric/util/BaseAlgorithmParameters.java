package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAlgorithmParameters extends AlgorithmParametersSpi {
    /* JADX INFO: renamed from: a */
    public static boolean m16888a(String str) {
        return str == null || str.equals("ASN.1");
    }

    /* JADX INFO: renamed from: b */
    public abstract AlgorithmParameterSpec mo16704b(Class cls);

    @Override // java.security.AlgorithmParametersSpi
    public final AlgorithmParameterSpec engineGetParameterSpec(Class cls) {
        if (cls != null) {
            return mo16704b(cls);
        }
        throw new NullPointerException("argument to getParameterSpec must not be null");
    }
}
