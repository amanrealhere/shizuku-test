package org.bouncycastle.jcajce.provider.asymmetric.x509;

import a20.C0072c;
import b50.AbstractC1064d;
import d00.C3688d;
import d20.InterfaceC3822b;
import e20.C4170a;
import f00.C4469b;
import f00.C4480g0;
import f00.C4483i;
import f00.C4485j;
import f00.C4486j0;
import f00.C4490l0;
import f00.C4498q;
import f00.C4499r;
import f00.C4501t;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import t10.InterfaceC9705c;
import y10.C12229b;

/* JADX INFO: loaded from: classes2.dex */
abstract class X509CRLImpl extends X509CRL {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3822b f33340a;

    /* JADX INFO: renamed from: b */
    public final C4485j f33341b;

    /* JADX INFO: renamed from: c */
    public final String f33342c;

    /* JADX INFO: renamed from: d */
    public final byte[] f33343d;

    /* JADX INFO: renamed from: e */
    public final boolean f33344e;

    public X509CRLImpl(InterfaceC3822b interfaceC3822b, C4485j c4485j, String str, byte[] bArr, boolean z9) {
        this.f33340a = interfaceC3822b;
        this.f33341b = c4485j;
        this.f33342c = str;
        this.f33343d = bArr;
        this.f33344e = z9;
    }

    /* JADX INFO: renamed from: a */
    public final void m16779a(PublicKey publicKey, Signature signature, InterfaceC8753g interfaceC8753g, byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException {
        C4485j c4485j = this.f33341b;
        C4469b c4469b = c4485j.f22037b;
        C4486j0 c4486j0 = c4485j.f22036a;
        if (!X509SignatureUtil.m16791a(c4469b, c4486j0.f22042b)) {
            throw new CRLException("Signature algorithm on CertificateList does not match TbsCertList.");
        }
        X509SignatureUtil.m16798h(signature, interfaceC8753g);
        signature.initVerify(publicKey);
        try {
            C0072c c0072c = new C0072c(0);
            c0072c.f160b = signature;
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(c0072c, 512);
            c4486j0.mo2505f().m18031t(bufferedOutputStream, "DER");
            bufferedOutputStream.close();
            if (!signature.verify(bArr)) {
                throw new SignatureException("CRL does not verify with supplied public key.");
            }
        } catch (IOException e2) {
            throw new CRLException(e2.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m16780b(PublicKey publicKey, SignatureCreator signatureCreator) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException {
        C4485j c4485j = this.f33341b;
        C4469b c4469b = c4485j.f22037b;
        AbstractC8741c abstractC8741c = c4485j.f22038c;
        C4469b c4469b2 = c4485j.f22037b;
        if (!c4469b.equals(c4485j.f22036a.f22042b)) {
            throw new CRLException("Signature algorithm on CertificateList does not match TBSCertList.");
        }
        int i11 = 0;
        if (publicKey instanceof C12229b) {
            HashMap map = X509SignatureUtil.f33377a;
            if (InterfaceC9705c.f40064u.m18033x(c4469b2.f21996a)) {
                List list = ((C12229b) publicKey).f46407a;
                AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(c4469b2.f21997b);
                AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(abstractC8741c.m17955E());
                boolean z9 = false;
                while (i11 != list.size()) {
                    if (list.get(i11) != null) {
                        C4469b c4469bM11870q = C4469b.m11870q(abstractC8801wM18046D.mo18042F(i11));
                        try {
                            m16779a((PublicKey) list.get(i11), signatureCreator.mo16777a(X509SignatureUtil.m16794d(c4469bM11870q)), c4469bM11870q.f21997b, AbstractC8741c.m17953D(abstractC8801wM18046D2.mo18042F(i11)).m17955E());
                            e = null;
                            z9 = true;
                        } catch (SignatureException e2) {
                            e = e2;
                        }
                        if (e != null) {
                            throw e;
                        }
                    }
                    i11++;
                }
                if (!z9) {
                    throw new InvalidKeyException("no matching key found");
                }
                return;
            }
        }
        HashMap map2 = X509SignatureUtil.f33377a;
        if (!InterfaceC9705c.f40064u.m18033x(c4469b2.f21996a)) {
            Signature signatureMo16777a = signatureCreator.mo16777a(this.f33342c);
            byte[] bArr = this.f33343d;
            if (bArr == null) {
                m16779a(publicKey, signatureMo16777a, null, getSignature());
                return;
            }
            try {
                m16779a(publicKey, signatureMo16777a, AbstractC8792t.m18030y(bArr), getSignature());
                return;
            } catch (IOException e11) {
                throw new SignatureException("cannot decode signature parameters: " + e11.getMessage());
            }
        }
        AbstractC8801w abstractC8801wM18046D3 = AbstractC8801w.m18046D(c4469b2.f21997b);
        AbstractC8801w abstractC8801wM18046D4 = AbstractC8801w.m18046D(abstractC8741c.m17955E());
        boolean z11 = false;
        while (i11 != abstractC8801wM18046D4.size()) {
            C4469b c4469bM11870q2 = C4469b.m11870q(abstractC8801wM18046D3.mo18042F(i11));
            try {
                m16779a(publicKey, signatureCreator.mo16777a(X509SignatureUtil.m16794d(c4469bM11870q2)), c4469bM11870q2.f21997b, AbstractC8741c.m17953D(abstractC8801wM18046D4.mo18042F(i11)).m17955E());
                e = null;
                z11 = true;
            } catch (InvalidKeyException | NoSuchAlgorithmException unused) {
                e = null;
            } catch (SignatureException e12) {
                e = e12;
            }
            if (e != null) {
                throw e;
            }
            i11++;
        }
        if (!z11) {
            throw new InvalidKeyException("no matching key found");
        }
    }

    /* JADX INFO: renamed from: c */
    public final HashSet m16781c(boolean z9) {
        C4499r c4499r;
        if (getVersion() != 2 || (c4499r = this.f33341b.f22036a.f22047s) == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Enumeration enumerationElements = c4499r.f22122b.elements();
        while (enumerationElements.hasMoreElements()) {
            C8783q c8783q = (C8783q) enumerationElements.nextElement();
            if (z9 == c4499r.m11920q(c8783q).f22119b) {
                hashSet.add(c8783q.m18019E());
            }
        }
        return hashSet;
    }

    @Override // java.security.cert.X509Extension
    public final Set getCriticalExtensionOIDs() {
        return m16781c(true);
    }

    @Override // java.security.cert.X509Extension
    public final byte[] getExtensionValue(String str) {
        return X509SignatureUtil.m16793c(this.f33341b.f22036a.f22047s, str);
    }

    @Override // java.security.cert.X509CRL
    public final Principal getIssuerDN() {
        return new C4170a(C3688d.m10913q(this.f33341b.f22036a.f22043c.f19789e));
    }

    @Override // java.security.cert.X509CRL
    public final X500Principal getIssuerX500Principal() {
        try {
            return new X500Principal(this.f33341b.f22036a.f22043c.getEncoded());
        } catch (IOException e2) {
            throw AbstractC1064d.m2614B(e2, "can't encode issuer DN");
        }
    }

    @Override // java.security.cert.X509CRL
    public final Date getNextUpdate() {
        C4490l0 c4490l0 = this.f33341b.f22036a.f22045e;
        if (c4490l0 == null) {
            return null;
        }
        return c4490l0.m11907q();
    }

    @Override // java.security.cert.X509Extension
    public final Set getNonCriticalExtensionOIDs() {
        return m16781c(false);
    }

    @Override // java.security.cert.X509CRL
    public final X509CRLEntry getRevokedCertificate(BigInteger bigInteger) {
        C4498q c4498qM11920q;
        Enumeration enumerationM11902r = this.f33341b.m11902r();
        C3688d c3688dM10913q = null;
        while (enumerationM11902r.hasMoreElements()) {
            C4480g0 c4480g0 = (C4480g0) enumerationM11902r.nextElement();
            C8768l c8768lM17994B = C8768l.m17994B(c4480g0.f22026a.mo18042F(0));
            boolean z9 = this.f33344e;
            if (bigInteger == null) {
                c8768lM17994B.getClass();
            } else if (C8768l.m17995G(c8768lM17994B.f36678b, -1, c8768lM17994B.f36677a) == bigInteger.intValue() && c8768lM17994B.m17999D().equals(bigInteger)) {
                return new X509CRLEntryObject(c4480g0, z9, c3688dM10913q);
            }
            if (z9 && c4480g0.f22026a.size() == 3 && (c4498qM11920q = c4480g0.m11898q().m11920q(C4498q.f22102X)) != null) {
                c3688dM10913q = C3688d.m10913q(C4501t.m11922q(c4498qM11920q.m11917q()).m11923r()[0].f22123a);
            }
        }
        return null;
    }

    @Override // java.security.cert.X509CRL
    public final Set getRevokedCertificates() {
        C4498q c4498qM11920q;
        HashSet hashSet = new HashSet();
        Enumeration enumerationM11902r = this.f33341b.m11902r();
        C3688d c3688dM10913q = null;
        while (enumerationM11902r.hasMoreElements()) {
            C4480g0 c4480g0 = (C4480g0) enumerationM11902r.nextElement();
            boolean z9 = this.f33344e;
            hashSet.add(new X509CRLEntryObject(c4480g0, z9, c3688dM10913q));
            if (z9 && c4480g0.f22026a.size() == 3 && (c4498qM11920q = c4480g0.m11898q().m11920q(C4498q.f22102X)) != null) {
                c3688dM10913q = C3688d.m10913q(C4501t.m11922q(c4498qM11920q.m11917q()).m11923r()[0].f22123a);
            }
        }
        if (hashSet.isEmpty()) {
            return null;
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // java.security.cert.X509CRL
    public final String getSigAlgName() {
        return this.f33342c;
    }

    @Override // java.security.cert.X509CRL
    public final String getSigAlgOID() {
        return this.f33341b.f22037b.f21996a.m18019E();
    }

    @Override // java.security.cert.X509CRL
    public final byte[] getSigAlgParams() {
        return AbstractC1064d.m2647h(this.f33343d);
    }

    @Override // java.security.cert.X509CRL
    public final byte[] getSignature() {
        return this.f33341b.f22038c.m17955E();
    }

    @Override // java.security.cert.X509CRL
    public final byte[] getTBSCertList() throws CRLException {
        try {
            return this.f33341b.f22036a.m18007m("DER");
        } catch (IOException e2) {
            throw new CRLException(e2.toString());
        }
    }

    @Override // java.security.cert.X509CRL
    public final Date getThisUpdate() {
        return this.f33341b.f22036a.f22044d.m11907q();
    }

    @Override // java.security.cert.X509CRL
    public final int getVersion() {
        C8768l c8768l = this.f33341b.f22036a.f22041a;
        if (c8768l == null) {
            return 1;
        }
        return c8768l.m18002H() + 1;
    }

    @Override // java.security.cert.X509Extension
    public final boolean hasUnsupportedCriticalExtension() {
        C4499r c4499r;
        if (getVersion() != 2 || (c4499r = this.f33341b.f22036a.f22047s) == null) {
            return false;
        }
        Enumeration enumerationElements = c4499r.f22122b.elements();
        while (enumerationElements.hasMoreElements()) {
            C8783q c8783q = (C8783q) enumerationElements.nextElement();
            if (!C4498q.f22100Q.m18033x(c8783q) && !C4498q.f22099M.m18033x(c8783q) && c4499r.m11920q(c8783q).f22119b) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.cert.CRL
    public final boolean isRevoked(Certificate certificate) {
        C3688d c3688dM10913q;
        C4498q c4498qM11920q;
        if (!certificate.getType().equals("X.509")) {
            throw new IllegalArgumentException("X.509 CRL used with non X.509 Cert");
        }
        C4485j c4485j = this.f33341b;
        Enumeration enumerationM11902r = c4485j.m11902r();
        C3688d c3688dM10913q2 = c4485j.f22036a.f22043c;
        if (enumerationM11902r.hasMoreElements()) {
            X509Certificate x509Certificate = (X509Certificate) certificate;
            BigInteger serialNumber = x509Certificate.getSerialNumber();
            while (enumerationM11902r.hasMoreElements()) {
                C4480g0 c4480g0M11897r = C4480g0.m11897r(enumerationM11902r.nextElement());
                if (this.f33344e && c4480g0M11897r.f22026a.size() == 3 && (c4498qM11920q = c4480g0M11897r.m11898q().m11920q(C4498q.f22102X)) != null) {
                    c3688dM10913q2 = C3688d.m10913q(C4501t.m11922q(c4498qM11920q.m11917q()).m11923r()[0].f22123a);
                }
                C8768l c8768lM17994B = C8768l.m17994B(c4480g0M11897r.f22026a.mo18042F(0));
                if (serialNumber == null) {
                    c8768lM17994B.getClass();
                } else if (C8768l.m17995G(c8768lM17994B.f36678b, -1, c8768lM17994B.f36677a) == serialNumber.intValue() && c8768lM17994B.m17999D().equals(serialNumber)) {
                    if (certificate instanceof X509Certificate) {
                        c3688dM10913q = C3688d.m10913q(x509Certificate.getIssuerX500Principal().getEncoded());
                    } else {
                        try {
                            c3688dM10913q = C4483i.m11900q(certificate.getEncoded()).f22032b.f22059e;
                        } catch (CertificateEncodingException e2) {
                            throw AbstractC1064d.m2613A(e2, "Cannot process certificate");
                        }
                    }
                    if (!c3688dM10913q2.equals(c3688dM10913q)) {
                        break;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x007b  */
    /* JADX WARN: Code duplicated, block: B:16:0x00a7 A[Catch: Exception -> 0x0133, TryCatch #0 {Exception -> 0x0133, blocks: (B:14:0x009f, B:16:0x00a7, B:17:0x00b8, B:18:0x00bb, B:19:0x00bf, B:21:0x00c7, B:22:0x00e9, B:23:0x00ed, B:25:0x00f5, B:26:0x00fe, B:28:0x0106, B:29:0x010f, B:31:0x0117, B:32:0x0120), top: B:43:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:19:0x00bf A[Catch: Exception -> 0x0133, TryCatch #0 {Exception -> 0x0133, blocks: (B:14:0x009f, B:16:0x00a7, B:17:0x00b8, B:18:0x00bb, B:19:0x00bf, B:21:0x00c7, B:22:0x00e9, B:23:0x00ed, B:25:0x00f5, B:26:0x00fe, B:28:0x0106, B:29:0x010f, B:31:0x0117, B:32:0x0120), top: B:43:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:21:0x00c7 A[Catch: Exception -> 0x0133, TryCatch #0 {Exception -> 0x0133, blocks: (B:14:0x009f, B:16:0x00a7, B:17:0x00b8, B:18:0x00bb, B:19:0x00bf, B:21:0x00c7, B:22:0x00e9, B:23:0x00ed, B:25:0x00f5, B:26:0x00fe, B:28:0x0106, B:29:0x010f, B:31:0x0117, B:32:0x0120), top: B:43:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00ed A[Catch: Exception -> 0x0133, TryCatch #0 {Exception -> 0x0133, blocks: (B:14:0x009f, B:16:0x00a7, B:17:0x00b8, B:18:0x00bb, B:19:0x00bf, B:21:0x00c7, B:22:0x00e9, B:23:0x00ed, B:25:0x00f5, B:26:0x00fe, B:28:0x0106, B:29:0x010f, B:31:0x0117, B:32:0x0120), top: B:43:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00f5 A[Catch: Exception -> 0x0133, TryCatch #0 {Exception -> 0x0133, blocks: (B:14:0x009f, B:16:0x00a7, B:17:0x00b8, B:18:0x00bb, B:19:0x00bf, B:21:0x00c7, B:22:0x00e9, B:23:0x00ed, B:25:0x00f5, B:26:0x00fe, B:28:0x0106, B:29:0x010f, B:31:0x0117, B:32:0x0120), top: B:43:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00fe A[Catch: Exception -> 0x0133, TryCatch #0 {Exception -> 0x0133, blocks: (B:14:0x009f, B:16:0x00a7, B:17:0x00b8, B:18:0x00bb, B:19:0x00bf, B:21:0x00c7, B:22:0x00e9, B:23:0x00ed, B:25:0x00f5, B:26:0x00fe, B:28:0x0106, B:29:0x010f, B:31:0x0117, B:32:0x0120), top: B:43:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0089 A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:34:0x0133
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // java.security.cert.CRL
    public final java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLImpl.toString():java.lang.String");
    }

    @Override // java.security.cert.X509CRL
    public final void verify(PublicKey publicKey) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException {
        m16780b(publicKey, new SignatureCreator() { // from class: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLImpl.1
            @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator
            /* JADX INFO: renamed from: a */
            public final Signature mo16777a(String str) {
                try {
                    return X509CRLImpl.this.f33340a.mo11171a(str);
                } catch (Exception unused) {
                    return Signature.getInstance(str);
                }
            }
        });
    }

    @Override // java.security.cert.X509CRL
    public final void verify(PublicKey publicKey, final String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException {
        m16780b(publicKey, new SignatureCreator() { // from class: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLImpl.2
            @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator
            /* JADX INFO: renamed from: a */
            public final Signature mo16777a(String str2) {
                String str3 = str;
                return str3 != null ? Signature.getInstance(str2, str3) : Signature.getInstance(str2);
            }
        });
    }

    @Override // java.security.cert.X509CRL
    public final void verify(PublicKey publicKey, final Provider provider) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException {
        try {
            m16780b(publicKey, new SignatureCreator(this) { // from class: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLImpl.3

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ X509CRLImpl f33348b;

                {
                    this.f33348b = this;
                }

                @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator
                /* JADX INFO: renamed from: a */
                public final Signature mo16777a(String str) {
                    X509CRLImpl x509CRLImpl = this.f33348b;
                    Provider provider2 = provider;
                    return provider2 != null ? Signature.getInstance(x509CRLImpl.f33342c, provider2) : Signature.getInstance(x509CRLImpl.f33342c);
                }
            });
        } catch (NoSuchProviderException e2) {
            throw new NoSuchAlgorithmException("provider issue: " + e2.getMessage());
        }
    }
}
