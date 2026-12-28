package org.bouncycastle.jcajce.provider.asymmetric.ies;

import b50.AbstractC1064d;
import h20.C5296m;
import java.io.IOException;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.Enumeration;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8747e;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p545x9.AbstractC11757i7;

/* JADX INFO: loaded from: classes2.dex */
public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {

    /* JADX INFO: renamed from: a */
    public C5296m f33168a;

    @Override // java.security.AlgorithmParametersSpi
    public final byte[] engineGetEncoded() {
        try {
            C8756h c8756h = new C8756h();
            if (AbstractC1064d.m2647h(this.f33168a.f24545a) != null) {
                c8756h.m17969a(new C8746d1(false, 0, new C8805x0(AbstractC1064d.m2647h(this.f33168a.f24545a))));
            }
            if (AbstractC1064d.m2647h(this.f33168a.f24546b) != null) {
                c8756h.m17969a(new C8746d1(false, 1, new C8805x0(AbstractC1064d.m2647h(this.f33168a.f24546b))));
            }
            c8756h.m17969a(C8768l.m17997K(this.f33168a.f24547c));
            byte[] bArrM2647h = AbstractC1064d.m2647h(this.f33168a.f24549e);
            if (bArrM2647h != null) {
                C8756h c8756h2 = new C8756h();
                c8756h2.m17969a(C8768l.m17997K(this.f33168a.f24548d));
                c8756h2.m17969a(new C8805x0(bArrM2647h));
                C8737a1 c8737a1 = new C8737a1(c8756h2);
                c8737a1.f36616c = -1;
                c8756h.m17969a(c8737a1);
            }
            c8756h.m17969a(this.f33168a.f24550f ? C8747e.f36634d : C8747e.f36633c);
            C8737a1 c8737a2 = new C8737a1(c8756h);
            c8737a2.f36616c = -1;
            return c8737a2.m18007m("DER");
        } catch (IOException unused) {
            throw new RuntimeException("Error encoding IESParameters");
        }
    }

    @Override // java.security.AlgorithmParametersSpi
    public final AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls == null) {
            throw new NullPointerException("argument to getParameterSpec must not be null");
        }
        if (cls == C5296m.class || cls == AlgorithmParameterSpec.class) {
            return this.f33168a;
        }
        throw new InvalidParameterSpecException("unknown parameter spec passed to ElGamal parameters object.");
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (!(algorithmParameterSpec instanceof C5296m)) {
            throw new InvalidParameterSpecException("IESParameterSpec required to initialise a IES algorithm parameters object");
        }
        this.f33168a = (C5296m) algorithmParameterSpec;
    }

    @Override // java.security.AlgorithmParametersSpi
    public final String engineToString() {
        return "IES Parameters";
    }

    @Override // java.security.AlgorithmParametersSpi
    public final void engineInit(byte[] bArr) throws IOException {
        try {
            AbstractC8801w abstractC8801w = (AbstractC8801w) AbstractC8792t.m18030y(bArr);
            if (abstractC8801w.size() > 5) {
                throw new IOException("sequence too big");
            }
            Enumeration enumerationMo18043G = abstractC8801w.mo18043G();
            BigInteger bigInteger = null;
            boolean zM17963C = false;
            BigInteger bigIntegerM17999D = null;
            byte[] bArr2 = null;
            byte[] bArr3 = null;
            byte[] bArr4 = null;
            while (enumerationMo18043G.hasMoreElements()) {
                Object objNextElement = enumerationMo18043G.nextElement();
                if (objNextElement instanceof AbstractC8808z) {
                    AbstractC8808z abstractC8808zM18056F = AbstractC8808z.m18056F(objNextElement);
                    int i11 = abstractC8808zM18056F.f36750c;
                    C8735a c8735a = AbstractC8786r.f36712b;
                    if (i11 == 0) {
                        AbstractC11757i7.m21070a(abstractC8808zM18056F);
                        AbstractC8792t abstractC8792tM18058C = abstractC8808zM18056F.m18058C(false, c8735a);
                        c8735a.m2700J0(abstractC8792tM18058C);
                        bArr2 = ((AbstractC8786r) abstractC8792tM18058C).f36714a;
                    } else if (i11 == 1) {
                        AbstractC11757i7.m21070a(abstractC8808zM18056F);
                        AbstractC8792t abstractC8792tM18058C2 = abstractC8808zM18056F.m18058C(false, c8735a);
                        c8735a.m2700J0(abstractC8792tM18058C2);
                        bArr3 = ((AbstractC8786r) abstractC8792tM18058C2).f36714a;
                    }
                } else if (objNextElement instanceof C8768l) {
                    bigIntegerM17999D = C8768l.m17994B(objNextElement).m17999D();
                } else if (objNextElement instanceof AbstractC8801w) {
                    AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(objNextElement);
                    BigInteger bigIntegerM17999D2 = C8768l.m17994B(abstractC8801wM18046D.mo18042F(0)).m17999D();
                    bArr4 = AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(1)).f36714a;
                    bigInteger = bigIntegerM17999D2;
                } else if (objNextElement instanceof C8747e) {
                    zM17963C = C8747e.m17962B((InterfaceC8753g) objNextElement).m17963C();
                }
            }
            BigInteger bigInteger2 = bigIntegerM17999D;
            this.f33168a = bigInteger != null ? new C5296m(bArr2, bArr3, bigInteger2.intValue(), bigInteger.intValue(), bArr4, zM17963C) : new C5296m(bArr2, bArr3, bigInteger2.intValue(), -1, null, zM17963C);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw AbstractC1064d.m2620H(e2, "Not a valid IES Parameter encoding.");
        } catch (ClassCastException e11) {
            throw AbstractC1064d.m2620H(e11, "Not a valid IES Parameter encoding.");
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
