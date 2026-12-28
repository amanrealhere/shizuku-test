package org.bouncycastle.jcajce.provider.asymmetric.x509;

import b50.AbstractC1064d;
import d20.C3821a;
import f00.C4485j;
import f00.C4498q;
import f00.C4499r;
import f00.C4503v;
import java.io.IOException;
import java.security.cert.CRLException;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8786r;
import p410qz.InterfaceC8753g;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
class X509CRLObject extends X509CRLImpl {

    /* JADX INFO: renamed from: H */
    public volatile boolean f33351H;

    /* JADX INFO: renamed from: L */
    public volatile int f33352L;

    /* JADX INFO: renamed from: f */
    public final Object f33353f;

    /* JADX INFO: renamed from: s */
    public X509CRLInternal f33354s;

    public static class X509CRLException extends CRLException {

        /* JADX INFO: renamed from: a */
        public final Exception f33355a;

        public X509CRLException(IOException iOException) {
            this.f33355a = iOException;
        }

        @Override // java.lang.Throwable
        public final Throwable getCause() {
            return this.f33355a;
        }

        public X509CRLException(Exception exc, String str) {
            super(str);
            this.f33355a = exc;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public X509CRLObject(C3821a c3821a, C4485j c4485j) throws CRLException {
        try {
            String strM16794d = X509SignatureUtil.m16794d(c4485j.f22037b);
            try {
                InterfaceC8753g interfaceC8753g = c4485j.f22037b.f21997b;
                byte[] bArr = null;
                byte[] bArrM18007m = interfaceC8753g == null ? null : interfaceC8753g.mo2505f().m18007m("DER");
                try {
                    AbstractC8786r abstractC8786rM11918r = C4499r.m11918r(c4485j.f22036a.f22047s, C4498q.f22100Q);
                    if (abstractC8786rM11918r != null) {
                        bArr = abstractC8786rM11918r.f36714a;
                    }
                    super(c3821a, c4485j, strM16794d, bArrM18007m, bArr == null ? false : C4503v.m11925r(bArr).f22134e);
                    this.f33353f = new Object();
                    try {
                        getIssuerX500Principal();
                    } catch (RuntimeException e2) {
                        throw new CRLException("cannot parse issuer name: " + e2);
                    }
                } catch (Exception e11) {
                    ExtCRLException extCRLException = new ExtCRLException("Exception reading IssuingDistributionPoint");
                    extCRLException.f33330a = e11;
                    throw extCRLException;
                }
            } catch (Exception e12) {
                throw new CRLException(AbstractC10177l0.m19440f(e12, "CRL contents invalid: "));
            }
        } catch (Exception e13) {
            throw new X509CRLException(e13, AbstractC8471a.m17565z(e13, new StringBuilder("CRL contents invalid: ")));
        }
    }

    /* JADX INFO: renamed from: d */
    public final X509CRLInternal m16782d() {
        byte[] bArrM18007m;
        X509CRLException x509CRLException;
        X509CRLInternal x509CRLInternal;
        synchronized (this.f33353f) {
            try {
                X509CRLInternal x509CRLInternal2 = this.f33354s;
                if (x509CRLInternal2 != null) {
                    return x509CRLInternal2;
                }
                try {
                    bArrM18007m = this.f33341b.m18007m("DER");
                    x509CRLException = null;
                } catch (IOException e2) {
                    bArrM18007m = null;
                    x509CRLException = new X509CRLException(e2);
                }
                X509CRLInternal x509CRLInternal3 = new X509CRLInternal(this.f33340a, this.f33341b, this.f33342c, this.f33343d, this.f33344e, bArrM18007m, x509CRLException);
                synchronized (this.f33353f) {
                    try {
                        if (this.f33354s == null) {
                            this.f33354s = x509CRLInternal3;
                        }
                        x509CRLInternal = this.f33354s;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return x509CRLInternal;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // java.security.cert.X509CRL
    public final boolean equals(Object obj) {
        X509CRLInternal x509CRLInternalM16782d;
        AbstractC8741c abstractC8741c;
        if (this == obj) {
            return true;
        }
        if (obj instanceof X509CRLObject) {
            X509CRLObject x509CRLObject = (X509CRLObject) obj;
            if (this.f33351H && x509CRLObject.f33351H) {
                if (this.f33352L != x509CRLObject.f33352L) {
                    return false;
                }
            } else if ((this.f33354s == null || x509CRLObject.f33354s == null) && (abstractC8741c = this.f33341b.f22038c) != null && !abstractC8741c.m18033x(x509CRLObject.f33341b.f22038c)) {
                return false;
            }
            x509CRLInternalM16782d = m16782d();
            obj = x509CRLObject.m16782d();
        } else {
            x509CRLInternalM16782d = m16782d();
        }
        return x509CRLInternalM16782d.equals(obj);
    }

    @Override // java.security.cert.X509CRL
    public final byte[] getEncoded() {
        return AbstractC1064d.m2647h(m16782d().getEncoded());
    }

    @Override // java.security.cert.X509CRL
    public final int hashCode() {
        if (!this.f33351H) {
            this.f33352L = m16782d().hashCode();
            this.f33351H = true;
        }
        return this.f33352L;
    }
}
