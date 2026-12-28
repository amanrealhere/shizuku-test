package org.bouncycastle.jcajce.provider.asymmetric.p352dh;

import b50.AbstractC1064d;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.DHParameterSpec;
import p410qz.C8768l;
import p599yz.C12905d;

/* JADX INFO: loaded from: classes2.dex */
public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {

    /* JADX INFO: renamed from: a */
    public DHParameterSpec f32883a;

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded() {
        BigInteger p3 = this.f32883a.getP();
        BigInteger g11 = this.f32883a.getG();
        int l11 = this.f32883a.getL();
        C12905d c12905d = new C12905d();
        c12905d.f47691a = new C8768l(p3);
        c12905d.f47692b = new C8768l(g11);
        c12905d.f47693c = l11 != 0 ? C8768l.m17997K(l11) : null;
        try {
            return c12905d.m18007m("DER");
        } catch (IOException unused) {
            throw new RuntimeException("Error encoding DHParameters");
        }
    }

    @Override // java.security.AlgorithmParametersSpi
    public final AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls == null) {
            throw new NullPointerException("argument to getParameterSpec must not be null");
        }
        if (cls == DHParameterSpec.class || cls == AlgorithmParameterSpec.class) {
            return this.f32883a;
        }
        throw new InvalidParameterSpecException("unknown parameter spec passed to DH parameters object.");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (!(algorithmParameterSpec instanceof DHParameterSpec)) {
            throw new InvalidParameterSpecException("DHParameterSpec required to initialise a Diffie-Hellman algorithm parameters object");
        }
        this.f32883a = (DHParameterSpec) algorithmParameterSpec;
    }

    @Override // java.security.AlgorithmParametersSpi
    public final String engineToString() {
        return "Diffie-Hellman Parameters";
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr) throws IOException {
        try {
            C12905d c12905dM22397q = C12905d.m22397q(bArr);
            BigInteger bigIntegerM22398r = c12905dM22397q.m22398r();
            C8768l c8768l = c12905dM22397q.f47692b;
            C8768l c8768l2 = c12905dM22397q.f47691a;
            if (bigIntegerM22398r != null) {
                this.f32883a = new DHParameterSpec(c8768l2.m17998C(), c8768l.m17998C(), c12905dM22397q.m22398r().intValue());
            } else {
                this.f32883a = new DHParameterSpec(c8768l2.m17998C(), c8768l.m17998C());
            }
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw AbstractC1064d.m2620H(e2, "Not a valid DH Parameter encoding.");
        } catch (ClassCastException e11) {
            throw AbstractC1064d.m2620H(e11, "Not a valid DH Parameter encoding.");
        }
    }

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded(String str) {
        if (str == null || str.equals("ASN.1")) {
            return engineGetEncoded();
        }
        return null;
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr, String str) throws IOException {
        if (str != null && !str.equals("ASN.1")) {
            throw new IOException(AbstractC2834b.m8492i("Unknown parameter format ", str));
        }
        engineInit(bArr);
    }
}
