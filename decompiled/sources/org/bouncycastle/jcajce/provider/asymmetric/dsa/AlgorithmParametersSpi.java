package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import b50.AbstractC1064d;
import f00.C4487k;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;

/* JADX INFO: loaded from: classes2.dex */
public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {

    /* JADX INFO: renamed from: a */
    public DSAParameterSpec f32918a;

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded() {
        BigInteger p3 = this.f32918a.getP();
        BigInteger q5 = this.f32918a.getQ();
        BigInteger g11 = this.f32918a.getG();
        C8768l c8768l = new C8768l(p3);
        C8768l c8768l2 = new C8768l(q5);
        C8768l c8768l3 = new C8768l(g11);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C8756h c8756h = new C8756h(3);
            c8756h.m17969a(c8768l);
            c8756h.m17969a(c8768l2);
            c8756h.m17969a(c8768l3);
            C8737a1 c8737a1 = new C8737a1(c8756h);
            c8737a1.f36616c = -1;
            c8737a1.m18031t(byteArrayOutputStream, "DER");
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new RuntimeException("Error encoding DSAParameters");
        }
    }

    @Override // java.security.AlgorithmParametersSpi
    public final AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls == null) {
            throw new NullPointerException("argument to getParameterSpec must not be null");
        }
        if (cls == DSAParameterSpec.class || cls == AlgorithmParameterSpec.class) {
            return this.f32918a;
        }
        throw new InvalidParameterSpecException("unknown parameter spec passed to DSA parameters object.");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (!(algorithmParameterSpec instanceof DSAParameterSpec)) {
            throw new InvalidParameterSpecException("DSAParameterSpec required to initialise a DSA algorithm parameters object");
        }
        this.f32918a = (DSAParameterSpec) algorithmParameterSpec;
    }

    @Override // java.security.AlgorithmParametersSpi
    public final String engineToString() {
        return "DSA Parameters";
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr) throws IOException {
        try {
            C4487k c4487kM11903q = C4487k.m11903q(AbstractC8792t.m18030y(bArr));
            this.f32918a = new DSAParameterSpec(c4487kM11903q.f22048a.m17998C(), c4487kM11903q.f22049b.m17998C(), c4487kM11903q.f22050c.m17998C());
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw AbstractC1064d.m2620H(e2, "Not a valid DSA Parameter encoding.");
        } catch (ClassCastException e11) {
            throw AbstractC1064d.m2620H(e11, "Not a valid DSA Parameter encoding.");
        }
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr, String str) throws IOException {
        if (str != null && !str.equals("ASN.1") && !str.equalsIgnoreCase("X.509")) {
            throw new IOException("Unknown parameter format ".concat(str));
        }
        engineInit(bArr);
    }

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded(String str) {
        if (str == null || str.equals("ASN.1")) {
            return engineGetEncoded();
        }
        return null;
    }
}
