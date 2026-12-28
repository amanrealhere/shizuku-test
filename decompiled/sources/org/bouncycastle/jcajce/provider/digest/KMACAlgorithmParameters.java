package org.bouncycastle.jcajce.provider.digest;

import b50.AbstractC1064d;
import c20.C1501m;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;
import p536wz.C11572a;
import p536wz.C11573b;

/* JADX INFO: loaded from: classes2.dex */
abstract class KMACAlgorithmParameters extends AlgorithmParametersSpi {

    /* JADX INFO: renamed from: a */
    public C1501m f33388a;

    public static class KMac128 extends KMACAlgorithmParameters {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.bouncycastle.jcajce.provider.digest.KMACAlgorithmParameters
        /* JADX INFO: renamed from: a */
        public final C1501m mo16815a(byte[] bArr) {
            C11572a c11572a;
            if (bArr instanceof C11572a) {
                c11572a = (C11572a) bArr;
            } else {
                c11572a = bArr != 0 ? new C11572a(AbstractC8801w.m18046D(bArr)) : null;
            }
            return new C1501m(c11572a.f44698a, AbstractC1064d.m2647h(c11572a.f44699b));
        }

        @Override // org.bouncycastle.jcajce.provider.digest.KMACAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final byte[] mo16816b(C1501m c1501m) {
            int i11 = c1501m.f6035a;
            byte[] bArrM2647h = AbstractC1064d.m2647h(AbstractC1064d.m2647h(c1501m.f6036b));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C8756h c8756h = new C8756h();
            if (i11 != 256) {
                c8756h.m17969a(C8768l.m17997K(i11));
            }
            if (bArrM2647h.length != 0) {
                c8756h.m17969a(new C8805x0(AbstractC1064d.m2647h(bArrM2647h)));
            }
            C8737a1 c8737a1 = new C8737a1(c8756h);
            c8737a1.f36616c = -1;
            c8737a1.m18031t(byteArrayOutputStream, "DER");
            return byteArrayOutputStream.toByteArray();
        }
    }

    public static class KMac256 extends KMACAlgorithmParameters {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.bouncycastle.jcajce.provider.digest.KMACAlgorithmParameters
        /* JADX INFO: renamed from: a */
        public final C1501m mo16815a(byte[] bArr) {
            C11573b c11573b;
            if (bArr instanceof C11573b) {
                c11573b = (C11573b) bArr;
            } else {
                c11573b = bArr != 0 ? new C11573b(AbstractC8801w.m18046D(bArr)) : null;
            }
            return new C1501m(c11573b.f44701a, AbstractC1064d.m2647h(c11573b.f44702b));
        }

        @Override // org.bouncycastle.jcajce.provider.digest.KMACAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final byte[] mo16816b(C1501m c1501m) {
            int i11 = c1501m.f6035a;
            byte[] bArrM2647h = AbstractC1064d.m2647h(AbstractC1064d.m2647h(c1501m.f6036b));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C8756h c8756h = new C8756h();
            if (i11 != 512) {
                c8756h.m17969a(C8768l.m17997K(i11));
            }
            if (bArrM2647h.length != 0) {
                c8756h.m17969a(new C8805x0(AbstractC1064d.m2647h(bArrM2647h)));
            }
            C8737a1 c8737a1 = new C8737a1(c8756h);
            c8737a1.f36616c = -1;
            c8737a1.m18031t(byteArrayOutputStream, "DER");
            return byteArrayOutputStream.toByteArray();
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract C1501m mo16815a(byte[] bArr);

    /* JADX INFO: renamed from: b */
    public abstract byte[] mo16816b(C1501m c1501m);

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded() throws IOException {
        C1501m c1501m = this.f33388a;
        if (c1501m != null) {
            return mo16816b(c1501m);
        }
        throw new IOException("no parameter spec available");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls == null) {
            throw new NullPointerException("argument to getParameterSpec must not be null");
        }
        if (cls == C1501m.class || cls == AlgorithmParameterSpec.class) {
            return this.f33388a;
        }
        throw new InvalidParameterSpecException("unknown parameter spec passed to KMAC parameters object");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (!(algorithmParameterSpec instanceof C1501m)) {
            throw new InvalidParameterSpecException("KMACParameterSpec required to initialize a KMAC algorithm parameters object");
        }
        this.f33388a = (C1501m) algorithmParameterSpec;
    }

    @Override // java.security.AlgorithmParametersSpi
    public final String engineToString() {
        return "KMAC Parameters";
    }

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded(String str) {
        if (str == null || str.equals("ASN.1") || str.equalsIgnoreCase("X.509")) {
            return engineGetEncoded();
        }
        return null;
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr) throws IOException {
        try {
            this.f33388a = mo16815a(bArr);
        } catch (RuntimeException e2) {
            throw AbstractC1064d.m2620H(e2, "Not a valid KMAC Parameter encoding.");
        }
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr, String str) throws IOException {
        if (str != null && !str.equals("ASN.1") && !str.equalsIgnoreCase("X.509")) {
            throw new IOException(AbstractC2834b.m8492i("Unknown parameter format ", str));
        }
        engineInit(bArr);
    }
}
