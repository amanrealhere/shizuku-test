package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import b50.AbstractC1064d;
import h20.C5291h;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8768l;
import w10.C10919a;

/* JADX INFO: loaded from: classes2.dex */
public class AlgorithmParametersSpi extends BaseAlgorithmParameters {

    /* JADX INFO: renamed from: a */
    public C5291h f33116a;

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
    /* JADX INFO: renamed from: b */
    public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
        if (cls == C5291h.class || cls == AlgorithmParameterSpec.class) {
            return this.f33116a;
        }
        if (cls != DHParameterSpec.class) {
            throw new InvalidParameterSpecException("unknown parameter spec passed to ElGamal parameters object.");
        }
        C5291h c5291h = this.f33116a;
        return new DHParameterSpec(c5291h.f24528a, c5291h.f24529b);
    }

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded() {
        C5291h c5291h = this.f33116a;
        BigInteger bigInteger = c5291h.f24528a;
        BigInteger bigInteger2 = c5291h.f24529b;
        C8768l c8768l = new C8768l(bigInteger);
        C8768l c8768l2 = new C8768l(bigInteger2);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new C8737a1(c8768l, c8768l2).m18031t(byteArrayOutputStream, "DER");
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new RuntimeException("Error encoding ElGamalParameters");
        }
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        boolean z9 = algorithmParameterSpec instanceof C5291h;
        if (!z9 && !(algorithmParameterSpec instanceof DHParameterSpec)) {
            throw new InvalidParameterSpecException("DHParameterSpec required to initialise a ElGamal algorithm parameters object");
        }
        if (z9) {
            this.f33116a = (C5291h) algorithmParameterSpec;
        } else {
            DHParameterSpec dHParameterSpec = (DHParameterSpec) algorithmParameterSpec;
            this.f33116a = new C5291h(dHParameterSpec.getP(), dHParameterSpec.getG());
        }
    }

    @Override // java.security.AlgorithmParametersSpi
    public final String engineToString() {
        return "ElGamal Parameters";
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr) throws IOException {
        try {
            C10919a c10919aM20309q = C10919a.m20309q(AbstractC8792t.m18030y(bArr));
            this.f33116a = new C5291h(c10919aM20309q.f43519a.m17998C(), c10919aM20309q.f43520b.m17998C());
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw AbstractC1064d.m2620H(e2, "Not a valid ElGamal Parameter encoding.");
        } catch (ClassCastException e11) {
            throw AbstractC1064d.m2620H(e11, "Not a valid ElGamal Parameter encoding.");
        }
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr, String str) throws IOException {
        if (!BaseAlgorithmParameters.m16888a(str) && !str.equalsIgnoreCase("X.509")) {
            throw new IOException("Unknown parameter format ".concat(str));
        }
        engineInit(bArr);
    }

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded(String str) {
        if (BaseAlgorithmParameters.m16888a(str) || str.equalsIgnoreCase("X.509")) {
            return engineGetEncoded();
        }
        return null;
    }
}
