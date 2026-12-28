package org.bouncycastle.jcajce.provider.asymmetric.x509;

import d20.C3821a;
import f00.C4483i;
import f00.C4485j;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactorySpi;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8804x;
import p410qz.AbstractC8808z;
import p410qz.C8765k;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p474u9.AbstractC10256s6;
import p545x9.AbstractC11793l7;
import p599yz.C12926y;
import p599yz.InterfaceC12916o;
import q00.AbstractC8471a;
import uz.InterfaceC10491b;

/* JADX INFO: loaded from: classes2.dex */
public class CertificateFactory extends CertificateFactorySpi {

    /* JADX INFO: renamed from: h */
    public static final PEMUtil f33320h = new PEMUtil("CERTIFICATE");

    /* JADX INFO: renamed from: i */
    public static final PEMUtil f33321i = new PEMUtil("CRL");

    /* JADX INFO: renamed from: a */
    public final C3821a f33322a = new C3821a();

    /* JADX INFO: renamed from: b */
    public AbstractC8804x f33323b = null;

    /* JADX INFO: renamed from: c */
    public int f33324c = 0;

    /* JADX INFO: renamed from: d */
    public InputStream f33325d = null;

    /* JADX INFO: renamed from: e */
    public AbstractC8804x f33326e = null;

    /* JADX INFO: renamed from: f */
    public int f33327f = 0;

    /* JADX INFO: renamed from: g */
    public InputStream f33328g = null;

    public static class ExCertificateException extends CertificateException {

        /* JADX INFO: renamed from: a */
        public Exception f33329a;

        @Override // java.lang.Throwable
        public final Throwable getCause() {
            return this.f33329a;
        }
    }

    static {
        new PEMUtil("PKCS7");
    }

    /* JADX INFO: renamed from: a */
    public final CRL m16766a(InputStream inputStream, boolean z9) throws CRLException {
        InputStream inputStream2 = this.f33328g;
        if (inputStream2 == null || inputStream2 != inputStream) {
            this.f33328g = inputStream;
            this.f33326e = null;
            this.f33327f = 0;
        }
        try {
            AbstractC8804x abstractC8804x = this.f33326e;
            if (abstractC8804x == null) {
                if (!inputStream.markSupported()) {
                    inputStream = new ByteArrayInputStream(AbstractC10256s6.m19524a(inputStream));
                }
                inputStream.mark(1);
                int i11 = inputStream.read();
                if (i11 == -1) {
                    return null;
                }
                inputStream.reset();
                return i11 != 48 ? m16768c(f33321i.m16773c(inputStream, z9)) : m16768c(AbstractC8801w.m18046D(new C8765k(inputStream, AbstractC11793l7.m21099b(inputStream), true).m17990e()));
            }
            int i12 = this.f33327f;
            InterfaceC8753g[] interfaceC8753gArr = abstractC8804x.f36745a;
            if (i12 == interfaceC8753gArr.length) {
                this.f33326e = null;
                this.f33327f = 0;
                return null;
            }
            if (abstractC8804x != null && i12 < interfaceC8753gArr.length) {
                this.f33327f = i12 + 1;
                return new X509CRLObject(this.f33322a, C4485j.m11901q(interfaceC8753gArr[i12]));
            }
            return null;
        } catch (CRLException e2) {
            throw e2;
        } catch (Exception e11) {
            throw new CRLException(e11.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public final Certificate m16767b(InputStream inputStream, boolean z9) throws ExCertificateException {
        InputStream inputStream2 = this.f33325d;
        if (inputStream2 == null || inputStream2 != inputStream) {
            this.f33325d = inputStream;
            this.f33323b = null;
            this.f33324c = 0;
        }
        try {
            AbstractC8804x abstractC8804x = this.f33323b;
            if (abstractC8804x != null) {
                if (this.f33324c != abstractC8804x.f36745a.length) {
                    return m16769d();
                }
                this.f33323b = null;
                this.f33324c = 0;
                return null;
            }
            if (!inputStream.markSupported()) {
                inputStream = new ByteArrayInputStream(AbstractC10256s6.m19524a(inputStream));
            }
            inputStream.mark(1);
            int i11 = inputStream.read();
            if (i11 == -1) {
                return null;
            }
            inputStream.reset();
            return i11 != 48 ? m16770e(f33320h.m16773c(inputStream, z9)) : m16770e(AbstractC8801w.m18046D(new C8765k(inputStream).m17990e()));
        } catch (Exception e2) {
            ExCertificateException exCertificateException = new ExCertificateException(AbstractC8471a.m17565z(e2, new StringBuilder("parsing issue: ")));
            exCertificateException.f33329a = e2;
            throw exCertificateException;
        }
    }

    /* JADX INFO: renamed from: c */
    public final CRL m16768c(AbstractC8801w abstractC8801w) {
        if (abstractC8801w == null) {
            return null;
        }
        int size = abstractC8801w.size();
        C3821a c3821a = this.f33322a;
        if (size > 1 && (abstractC8801w.mo18042F(0) instanceof C8783q)) {
            C8783q c8783q = (C8783q) abstractC8801w.mo18042F(0);
            if (c8783q.m18033x(InterfaceC12916o.f47716A1) || c8783q.m18033x(InterfaceC10491b.f41973y)) {
                AbstractC8804x abstractC8804x = C12926y.m22418q(AbstractC8801w.m18047E((AbstractC8808z) abstractC8801w.mo18042F(1), true)).f47831e;
                this.f33326e = abstractC8804x;
                if (abstractC8804x != null) {
                    int i11 = this.f33327f;
                    InterfaceC8753g[] interfaceC8753gArr = abstractC8804x.f36745a;
                    if (i11 < interfaceC8753gArr.length) {
                        this.f33327f = i11 + 1;
                        return new X509CRLObject(c3821a, C4485j.m11901q(interfaceC8753gArr[i11]));
                    }
                }
                return null;
            }
        }
        return new X509CRLObject(c3821a, C4485j.m11901q(abstractC8801w));
    }

    /* JADX INFO: renamed from: d */
    public final Certificate m16769d() {
        InterfaceC8753g interfaceC8753g;
        if (this.f33323b == null) {
            return null;
        }
        do {
            int i11 = this.f33324c;
            InterfaceC8753g[] interfaceC8753gArr = this.f33323b.f36745a;
            if (i11 >= interfaceC8753gArr.length) {
                return null;
            }
            this.f33324c = i11 + 1;
            interfaceC8753g = interfaceC8753gArr[i11];
        } while (!(interfaceC8753g instanceof AbstractC8801w));
        return new X509CertificateObject(this.f33322a, C4483i.m11900q(interfaceC8753g));
    }

    /* JADX INFO: renamed from: e */
    public final Certificate m16770e(AbstractC8801w abstractC8801w) {
        if (abstractC8801w == null) {
            return null;
        }
        if (abstractC8801w.size() > 1 && (abstractC8801w.mo18042F(0) instanceof C8783q)) {
            C8783q c8783q = (C8783q) abstractC8801w.mo18042F(0);
            if (c8783q.m18033x(InterfaceC12916o.f47716A1) || c8783q.m18033x(InterfaceC10491b.f41973y)) {
                this.f33323b = C12926y.m22418q(AbstractC8801w.m18047E((AbstractC8808z) abstractC8801w.mo18042F(1), true)).f47830d;
                return m16769d();
            }
        }
        return new X509CertificateObject(this.f33322a, C4483i.m11900q(abstractC8801w));
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final CRL engineGenerateCRL(InputStream inputStream) throws CRLException {
        CRL crlM16766a = m16766a(inputStream, true);
        if (crlM16766a != null) {
            return crlM16766a;
        }
        throw new CRLException("could not parse CRL, no recognised CRL data found");
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final Collection engineGenerateCRLs(InputStream inputStream) throws CRLException {
        ArrayList arrayList = new ArrayList();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        while (true) {
            CRL crlM16766a = m16766a(bufferedInputStream, arrayList.isEmpty());
            if (crlM16766a == null) {
                return arrayList;
            }
            arrayList.add(crlM16766a);
        }
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final CertPath engineGenerateCertPath(InputStream inputStream) {
        return new PKIXCertPath(inputStream, "PkiPath");
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final Certificate engineGenerateCertificate(InputStream inputStream) throws CertificateException {
        Certificate certificateM16767b = m16767b(inputStream, true);
        if (certificateM16767b != null) {
            return certificateM16767b;
        }
        throw new CertificateException("could not parse certificate, no recognised certificate data found");
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final Collection engineGenerateCertificates(InputStream inputStream) throws ExCertificateException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ArrayList arrayList = new ArrayList();
        while (true) {
            Certificate certificateM16767b = m16767b(bufferedInputStream, arrayList.isEmpty());
            if (certificateM16767b == null) {
                return arrayList;
            }
            arrayList.add(certificateM16767b);
        }
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final Iterator engineGetCertPathEncodings() {
        return PKIXCertPath.f33334b.iterator();
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final CertPath engineGenerateCertPath(InputStream inputStream, String str) {
        return new PKIXCertPath(inputStream, str);
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final CertPath engineGenerateCertPath(List list) {
        for (Object obj : list) {
            if (obj != null && !(obj instanceof X509Certificate)) {
                throw new CertificateException("list contains non X509Certificate object while creating CertPath\n" + obj.toString());
            }
        }
        return new PKIXCertPath(list);
    }
}
