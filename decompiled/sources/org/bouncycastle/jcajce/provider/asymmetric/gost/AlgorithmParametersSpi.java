package org.bouncycastle.jcajce.provider.asymmetric.gost;

import b50.AbstractC1064d;
import h20.C5292i;
import h20.C5294k;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8783q;
import tz.C9933f;

/* JADX INFO: loaded from: classes2.dex */
public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {

    /* JADX INFO: renamed from: a */
    public C5292i f33156a;

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded() {
        C8783q c8783q = new C8783q(this.f33156a.f24531b);
        C8783q c8783q2 = new C8783q(this.f33156a.f24532c);
        C8783q c8783q3 = new C8783q(this.f33156a.f24533d);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C8756h c8756h = new C8756h(3);
            c8756h.m17969a(c8783q);
            c8756h.m17969a(c8783q2);
            c8756h.m17969a(c8783q3);
            C8737a1 c8737a1 = new C8737a1(c8756h);
            c8737a1.f36616c = -1;
            c8737a1.m18031t(byteArrayOutputStream, "DER");
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new RuntimeException("Error encoding GOST3410Parameters");
        }
    }

    @Override // java.security.AlgorithmParametersSpi
    public final AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls == null) {
            throw new NullPointerException("argument to getParameterSpec must not be null");
        }
        if (cls == C5294k.class || cls == AlgorithmParameterSpec.class) {
            return this.f33156a;
        }
        throw new InvalidParameterSpecException("unknown parameter spec passed to GOST3410 parameters object.");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (!(algorithmParameterSpec instanceof C5292i)) {
            throw new InvalidParameterSpecException("GOST3410ParameterSpec required to initialise a GOST3410 algorithm parameters object");
        }
        this.f33156a = (C5292i) algorithmParameterSpec;
    }

    @Override // java.security.AlgorithmParametersSpi
    public final String engineToString() {
        return "GOST3410 Parameters";
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr) throws IOException {
        try {
            this.f33156a = C5292i.m12757a(C9933f.m19189q((AbstractC8801w) AbstractC8792t.m18030y(bArr)));
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw AbstractC1064d.m2620H(e2, "Not a valid GOST3410 Parameter encoding.");
        } catch (ClassCastException e11) {
            throw AbstractC1064d.m2620H(e11, "Not a valid GOST3410 Parameter encoding.");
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
        if (str == null || str.equals("ASN.1") || str.equalsIgnoreCase("X.509")) {
            return engineGetEncoded();
        }
        return null;
    }
}
