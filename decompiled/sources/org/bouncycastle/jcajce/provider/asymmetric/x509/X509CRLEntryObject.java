package org.bouncycastle.jcajce.provider.asymmetric.x509;

import b50.AbstractC1071k;
import d00.C3688d;
import f00.C4480g0;
import f00.C4481h;
import f00.C4490l0;
import f00.C4498q;
import f00.C4499r;
import f00.C4500s;
import f00.C4501t;
import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CRLException;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import java.util.Vector;
import javax.security.auth.x500.X500Principal;
import p410qz.AbstractC8786r;
import p410qz.C8759i;
import p410qz.C8765k;
import p410qz.C8768l;
import p410qz.C8783q;
import p474u9.AbstractC10279v;

/* JADX INFO: loaded from: classes2.dex */
class X509CRLEntryObject extends X509CRLEntry {

    /* JADX INFO: renamed from: a */
    public final C4480g0 f33336a;

    /* JADX INFO: renamed from: b */
    public final C3688d f33337b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f33338c;

    /* JADX INFO: renamed from: d */
    public volatile int f33339d;

    public X509CRLEntryObject(C4480g0 c4480g0, boolean z9, C3688d c3688d) {
        this.f33336a = c4480g0;
        if (z9) {
            AbstractC8786r abstractC8786rM11918r = C4499r.m11918r(c4480g0.m11898q(), C4498q.f22102X);
            if (abstractC8786rM11918r != null) {
                try {
                    for (C4500s c4500s : C4501t.m11922q(abstractC8786rM11918r.f36714a).m11923r()) {
                        if (c4500s.f22124b == 4) {
                            c3688d = C3688d.m10913q(c4500s.f22123a);
                        }
                    }
                } catch (Exception unused) {
                }
                c3688d = null;
            }
        } else {
            c3688d = null;
        }
        this.f33337b = c3688d;
    }

    /* JADX INFO: renamed from: a */
    public final HashSet m16778a(boolean z9) {
        C4499r c4499rM11898q = this.f33336a.m11898q();
        if (c4499rM11898q == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Enumeration enumerationElements = c4499rM11898q.f22122b.elements();
        while (enumerationElements.hasMoreElements()) {
            C8783q c8783q = (C8783q) enumerationElements.nextElement();
            if (z9 == c4499rM11898q.m11920q(c8783q).f22119b) {
                hashSet.add(c8783q.m18019E());
            }
        }
        return hashSet;
    }

    @Override // java.security.cert.X509CRLEntry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X509CRLEntryObject)) {
            return super.equals(this);
        }
        X509CRLEntryObject x509CRLEntryObject = (X509CRLEntryObject) obj;
        if (this.f33338c && x509CRLEntryObject.f33338c && this.f33339d != x509CRLEntryObject.f33339d) {
            return false;
        }
        return this.f33336a.equals(x509CRLEntryObject.f33336a);
    }

    @Override // java.security.cert.X509CRLEntry
    public final X500Principal getCertificateIssuer() {
        C3688d c3688d = this.f33337b;
        if (c3688d == null) {
            return null;
        }
        try {
            return new X500Principal(c3688d.getEncoded());
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.cert.X509Extension
    public final Set getCriticalExtensionOIDs() {
        return m16778a(true);
    }

    @Override // java.security.cert.X509CRLEntry
    public final byte[] getEncoded() throws CRLException {
        try {
            return this.f33336a.m18007m("DER");
        } catch (IOException e2) {
            throw new CRLException(e2.toString());
        }
    }

    @Override // java.security.cert.X509Extension
    public final byte[] getExtensionValue(String str) {
        return X509SignatureUtil.m16793c(this.f33336a.m11898q(), str);
    }

    @Override // java.security.cert.X509Extension
    public final Set getNonCriticalExtensionOIDs() {
        return m16778a(false);
    }

    @Override // java.security.cert.X509CRLEntry
    public final Date getRevocationDate() {
        return C4490l0.m11906r(this.f33336a.f22026a.mo18042F(1)).m11907q();
    }

    @Override // java.security.cert.X509CRLEntry
    public final BigInteger getSerialNumber() {
        return C8768l.m17994B(this.f33336a.f22026a.mo18042F(0)).m17999D();
    }

    @Override // java.security.cert.X509CRLEntry
    public final boolean hasExtensions() {
        return this.f33336a.m11898q() != null;
    }

    @Override // java.security.cert.X509Extension
    public final boolean hasUnsupportedCriticalExtension() {
        C4499r c4499rM11898q = this.f33336a.m11898q();
        if (c4499rM11898q == null) {
            return false;
        }
        Vector vector = c4499rM11898q.f22122b;
        boolean z9 = false;
        for (int i11 = 0; i11 != vector.size(); i11++) {
            if (((C4498q) c4499rM11898q.f22121a.get(vector.elementAt(i11))).f22119b) {
                z9 = true;
                break;
            }
        }
        return z9;
    }

    @Override // java.security.cert.X509CRLEntry
    public final int hashCode() {
        if (!this.f33338c) {
            this.f33339d = super.hashCode();
            this.f33338c = true;
        }
        return this.f33339d;
    }

    @Override // java.security.cert.X509CRLEntry
    public final String toString() {
        Object objM11922q;
        StringBuilder sb2 = new StringBuilder("      userCertificate: ");
        String str = AbstractC1071k.f4808a;
        sb2.append(getSerialNumber());
        sb2.append(str);
        sb2.append("       revocationDate: ");
        sb2.append(getRevocationDate());
        sb2.append(str);
        sb2.append("       certificateIssuer: ");
        sb2.append(getCertificateIssuer());
        sb2.append(str);
        C4499r c4499rM11898q = this.f33336a.m11898q();
        if (c4499rM11898q != null) {
            Enumeration enumerationElements = c4499rM11898q.f22122b.elements();
            if (enumerationElements.hasMoreElements()) {
                String str2 = "   crlEntryExtensions:";
                loop0: while (true) {
                    sb2.append(str2);
                    while (true) {
                        sb2.append(str);
                        while (true) {
                            if (!enumerationElements.hasMoreElements()) {
                                break loop0;
                            }
                            C8783q c8783q = (C8783q) enumerationElements.nextElement();
                            C4498q c4498qM11920q = c4499rM11898q.m11920q(c8783q);
                            AbstractC8786r abstractC8786r = c4498qM11920q.f22120c;
                            if (abstractC8786r != null) {
                                C8765k c8765k = new C8765k(abstractC8786r.f36714a);
                                sb2.append("                       critical(");
                                sb2.append(c4498qM11920q.f22119b);
                                sb2.append(") ");
                                try {
                                    if (c8783q.m18033x(C4498q.f22098L)) {
                                        objM11922q = C4481h.m11899q(C8759i.m17974C(c8765k.m17990e()));
                                    } else {
                                        if (c8783q.m18033x(C4498q.f22102X)) {
                                            sb2.append("Certificate issuer: ");
                                            objM11922q = C4501t.m11922q(c8765k.m17990e());
                                        } else {
                                            sb2.append(c8783q.m18019E());
                                            sb2.append(" value = ");
                                            sb2.append(AbstractC10279v.m19546b(c8765k.m17990e()));
                                        }
                                        sb2.append(str);
                                    }
                                    sb2.append(objM11922q);
                                    sb2.append(str);
                                } catch (Exception unused) {
                                    sb2.append(c8783q.m18019E());
                                    str2 = " value = *****";
                                }
                            }
                        }
                    }
                }
            }
        }
        return sb2.toString();
    }
}
