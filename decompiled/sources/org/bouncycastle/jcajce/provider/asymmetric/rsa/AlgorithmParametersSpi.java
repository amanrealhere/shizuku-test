package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import b50.AbstractC1064d;
import d20.AbstractC3823c;
import f00.C4469b;
import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.HashMap;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.bouncycastle.jcajce.provider.util.DigestFactory;
import p410qz.AbstractC8786r;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8799v0;
import p410qz.C8805x0;
import p536wz.InterfaceC11575d;
import p599yz.C12920s;
import p599yz.C12923v;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {

    public static class OAEP extends AlgorithmParametersSpi {

        /* JADX INFO: renamed from: a */
        public OAEPParameterSpec f33214a;

        @Override // org.bouncycastle.jcajce.provider.asymmetric.rsa.AlgorithmParametersSpi
        /* JADX INFO: renamed from: a */
        public final AlgorithmParameterSpec mo16717a(Class cls) throws InvalidParameterSpecException {
            if (cls == OAEPParameterSpec.class || cls == AlgorithmParameterSpec.class) {
                return this.f33214a;
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to OAEP parameters object.");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            String digestAlgorithm = this.f33214a.getDigestAlgorithm();
            HashMap map = DigestFactory.f33718o;
            C8783q c8783q = (C8783q) map.get(digestAlgorithm);
            C8799v0 c8799v0 = C8799v0.f36735b;
            try {
                return new C12920s(new C4469b(c8783q, c8799v0), new C4469b(InterfaceC12916o.f47741T0, new C4469b((C8783q) map.get(((MGF1ParameterSpec) this.f33214a.getMGFParameters()).getDigestAlgorithm()), c8799v0)), new C4469b(InterfaceC12916o.f47743U0, new C8805x0(((PSource.PSpecified) this.f33214a.getPSource()).getValue()))).m18007m("DER");
            } catch (IOException unused) {
                throw new RuntimeException("Error encoding OAEPParameters");
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (!(algorithmParameterSpec instanceof OAEPParameterSpec)) {
                throw new InvalidParameterSpecException("OAEPParameterSpec required to initialise an OAEP algorithm parameters object");
            }
            this.f33214a = (OAEPParameterSpec) algorithmParameterSpec;
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "OAEP Parameters";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) throws IOException {
            try {
                C12920s c12920sM22412q = C12920s.m22412q(bArr);
                C4469b c4469b = c12920sM22412q.f47800b;
                if (c4469b.f21996a.m18033x(InterfaceC12916o.f47741T0)) {
                    this.f33214a = new OAEPParameterSpec(AbstractC3823c.m11179a(c12920sM22412q.f47799a.f21996a), OAEPParameterSpec.DEFAULT.getMGFAlgorithm(), new MGF1ParameterSpec(AbstractC3823c.m11179a(C4469b.m11870q(c4469b.f21997b).f21996a)), new PSource.PSpecified(AbstractC8786r.m18027B(c12920sM22412q.f47801c.f21997b).f36714a));
                } else {
                    throw new IOException("unknown mask generation function: " + c4469b.f21996a);
                }
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw AbstractC1064d.m2620H(e2, "Not a valid OAEP Parameter encoding.");
            } catch (ClassCastException e11) {
                throw AbstractC1064d.m2620H(e11, "Not a valid OAEP Parameter encoding.");
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) {
            if (str == null || str.equals("ASN.1") || str.equalsIgnoreCase("X.509")) {
                return engineGetEncoded();
            }
            return null;
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (!str.equalsIgnoreCase("X.509") && !str.equalsIgnoreCase("ASN.1")) {
                throw new IOException("Unknown parameter format ".concat(str));
            }
            engineInit(bArr);
        }
    }

    public static class PSS extends AlgorithmParametersSpi {

        /* JADX INFO: renamed from: a */
        public PSSParameterSpec f33215a;

        @Override // org.bouncycastle.jcajce.provider.asymmetric.rsa.AlgorithmParametersSpi
        /* JADX INFO: renamed from: a */
        public final AlgorithmParameterSpec mo16717a(Class cls) throws InvalidParameterSpecException {
            if (cls == PSSParameterSpec.class || cls == AlgorithmParameterSpec.class) {
                return this.f33215a;
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to PSS parameters object.");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            PSSParameterSpec pSSParameterSpec = this.f33215a;
            String digestAlgorithm = pSSParameterSpec.getDigestAlgorithm();
            HashMap map = DigestFactory.f33718o;
            C8783q c8783q = (C8783q) map.get(digestAlgorithm);
            C8783q c8783q2 = InterfaceC11575d.f44771k;
            boolean zM18033x = c8783q2.m18033x(c8783q);
            C8799v0 c8799v0 = C8799v0.f36735b;
            C4469b c4469b = (zM18033x || InterfaceC11575d.f44773l.m18033x(c8783q)) ? new C4469b(c8783q) : new C4469b(c8783q, c8799v0);
            MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) pSSParameterSpec.getMGFParameters();
            if (mGF1ParameterSpec != null) {
                return new C12923v(c4469b, new C4469b(InterfaceC12916o.f47741T0, new C4469b((C8783q) map.get(mGF1ParameterSpec.getDigestAlgorithm()), c8799v0)), C8768l.m17997K(pSSParameterSpec.getSaltLength()), C8768l.m17997K(pSSParameterSpec.getTrailerField())).m18007m("DER");
            }
            if (!pSSParameterSpec.getMGFAlgorithm().equals("SHAKE128")) {
                c8783q2 = InterfaceC11575d.f44773l;
            }
            return new C12923v(c4469b, new C4469b(c8783q2), C8768l.m17997K(pSSParameterSpec.getSaltLength()), C8768l.m17997K(pSSParameterSpec.getTrailerField())).m18007m("DER");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (!(algorithmParameterSpec instanceof PSSParameterSpec)) {
                throw new InvalidParameterSpecException("PSSParameterSpec required to initialise an PSS algorithm parameters object");
            }
            this.f33215a = (PSSParameterSpec) algorithmParameterSpec;
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "PSS Parameters";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) throws IOException {
            try {
                C12923v c12923vM22415q = C12923v.m22415q(bArr);
                C4469b c4469b = c12923vM22415q.f47819b;
                C8768l c8768l = c12923vM22415q.f47821d;
                C8768l c8768l2 = c12923vM22415q.f47820c;
                C4469b c4469b2 = c12923vM22415q.f47818a;
                C8783q c8783q = c4469b.f21996a;
                if (c8783q.m18033x(InterfaceC12916o.f47741T0)) {
                    this.f33215a = new PSSParameterSpec(AbstractC3823c.m11179a(c4469b2.f21996a), PSSParameterSpec.DEFAULT.getMGFAlgorithm(), new MGF1ParameterSpec(AbstractC3823c.m11179a(C4469b.m11870q(c4469b.f21997b).f21996a)), c8768l2.m17999D().intValue(), c8768l.m17999D().intValue());
                    return;
                }
                C8783q c8783q2 = InterfaceC11575d.f44771k;
                if (!c8783q.m18033x(c8783q2) && !c8783q.m18033x(InterfaceC11575d.f44773l)) {
                    throw new IOException("unknown mask generation function: " + c4469b.f21996a);
                }
                this.f33215a = new PSSParameterSpec(AbstractC3823c.m11179a(c4469b2.f21996a), c8783q.m18033x(c8783q2) ? "SHAKE128" : "SHAKE256", null, c8768l2.m17999D().intValue(), c8768l.m17999D().intValue());
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw AbstractC1064d.m2620H(e2, "Not a valid PSS Parameter encoding.");
            } catch (ClassCastException e11) {
                throw AbstractC1064d.m2620H(e11, "Not a valid PSS Parameter encoding.");
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) {
            if (str.equalsIgnoreCase("X.509") || str.equalsIgnoreCase("ASN.1")) {
                return engineGetEncoded();
            }
            return null;
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (str != null && !str.equals("ASN.1") && !str.equalsIgnoreCase("X.509")) {
                throw new IOException("Unknown parameter format ".concat(str));
            }
            engineInit(bArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract AlgorithmParameterSpec mo16717a(Class cls);

    @Override // java.security.AlgorithmParametersSpi
    public final AlgorithmParameterSpec engineGetParameterSpec(Class cls) {
        if (cls != null) {
            return mo16717a(cls);
        }
        throw new NullPointerException("argument to getParameterSpec must not be null");
    }
}
