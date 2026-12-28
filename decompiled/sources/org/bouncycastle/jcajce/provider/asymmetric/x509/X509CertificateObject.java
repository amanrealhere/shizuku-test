package org.bouncycastle.jcajce.provider.asymmetric.x509;

import b50.AbstractC1064d;
import d20.C3821a;
import f00.C4469b;
import f00.C4475e;
import f00.C4483i;
import f00.C4498q;
import g20.InterfaceC5041h;
import java.io.IOException;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.util.Date;
import java.util.Enumeration;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p410qz.AbstractC8741c;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
class X509CertificateObject extends X509CertificateImpl implements InterfaceC5041h {

    /* JADX INFO: renamed from: H */
    public X509CertificateInternal f33367H;

    /* JADX INFO: renamed from: L */
    public X500Principal f33368L;

    /* JADX INFO: renamed from: M */
    public PublicKey f33369M;

    /* JADX INFO: renamed from: Q */
    public X500Principal f33370Q;

    /* JADX INFO: renamed from: V1 */
    public final PKCS12BagAttributeCarrierImpl f33371V1;

    /* JADX INFO: renamed from: X */
    public long[] f33372X;

    /* JADX INFO: renamed from: Y */
    public volatile boolean f33373Y;

    /* JADX INFO: renamed from: Z */
    public volatile int f33374Z;

    /* JADX INFO: renamed from: s */
    public final Object f33375s;

    public static class X509CertificateEncodingException extends CertificateEncodingException {

        /* JADX INFO: renamed from: a */
        public final IOException f33376a;

        public X509CertificateEncodingException(IOException iOException) {
            this.f33376a = iOException;
        }

        @Override // java.lang.Throwable
        public final Throwable getCause() {
            return this.f33376a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public X509CertificateObject(C3821a c3821a, C4483i c4483i) throws CertificateParsingException {
        boolean[] zArr;
        try {
            byte[] bArrM16784j = X509CertificateImpl.m16784j(c4483i, C4498q.f22117s);
            C4469b c4469b = c4483i.f22033c;
            C4475e c4475eM11891q = bArrM16784j == null ? null : C4475e.m11891q(bArrM16784j);
            try {
                byte[] bArrM16784j2 = X509CertificateImpl.m16784j(c4483i, C4498q.f22105d);
                if (bArrM16784j2 == null) {
                    zArr = null;
                } else {
                    AbstractC8741c abstractC8741cM17953D = AbstractC8741c.m17953D(bArrM16784j2);
                    byte[] bArrM17954C = abstractC8741cM17953D.m17954C();
                    int length = (bArrM17954C.length * 8) - abstractC8741cM17953D.mo17958k();
                    int i11 = 9;
                    if (length >= 9) {
                        i11 = length;
                    }
                    boolean[] zArr2 = new boolean[i11];
                    for (int i12 = 0; i12 != length; i12++) {
                        zArr2[i12] = (bArrM17954C[i12 / 8] & (128 >>> (i12 % 8))) != 0;
                    }
                    zArr = zArr2;
                }
                try {
                    String strM16794d = X509SignatureUtil.m16794d(c4469b);
                    try {
                        InterfaceC8753g interfaceC8753g = c4469b.f21997b;
                        super(c3821a, c4483i, c4475eM11891q, zArr, strM16794d, interfaceC8753g != null ? interfaceC8753g.mo2505f().m18007m("DER") : null);
                        this.f33375s = new Object();
                        this.f33371V1 = new PKCS12BagAttributeCarrierImpl();
                        try {
                            getIssuerX500Principal();
                            getSubjectX500Principal();
                        } catch (RuntimeException e2) {
                            throw new CertificateParsingException("cannot parse subject/issuer name: " + e2);
                        }
                    } catch (Exception e11) {
                        throw new CertificateParsingException(AbstractC10177l0.m19440f(e11, "cannot construct SigAlgParams: "));
                    }
                } catch (Exception e12) {
                    throw new CertificateParsingException(AbstractC10177l0.m19440f(e12, "cannot construct SigAlgName: "));
                }
            } catch (Exception e13) {
                throw new CertificateParsingException(AbstractC10177l0.m19440f(e13, "cannot construct KeyUsage: "));
            }
        } catch (Exception e14) {
            throw new CertificateParsingException(AbstractC10177l0.m19440f(e14, "cannot construct BasicConstraints: "));
        }
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g mo12515c(C8783q c8783q) {
        return this.f33371V1.mo12515c(c8783q);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl, java.security.cert.X509Certificate
    public final void checkValidity(Date date) throws CertificateNotYetValidException, CertificateExpiredException {
        long[] jArr;
        long[] jArr2;
        long time = date.getTime();
        synchronized (this.f33375s) {
            try {
                jArr = this.f33372X;
                if (jArr == null) {
                    long[] jArr3 = {getNotBefore().getTime(), getNotAfter().getTime()};
                    synchronized (this.f33375s) {
                        try {
                            if (this.f33372X == null) {
                                this.f33372X = jArr3;
                            }
                            jArr2 = this.f33372X;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    jArr = jArr2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (time > jArr[1]) {
            throw new CertificateExpiredException("certificate expired on " + this.f33357b.f22032b.f22060f.f22069b.m11908s());
        }
        if (time >= jArr[0]) {
            return;
        }
        throw new CertificateNotYetValidException("certificate not valid till " + this.f33357b.f22032b.f22060f.f22068a.m11908s());
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: d */
    public final void mo12516d(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        this.f33371V1.mo12516d(c8783q, interfaceC8753g);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: e */
    public final Enumeration mo12517e() {
        return this.f33371V1.f33319b.elements();
    }

    @Override // java.security.cert.Certificate
    public final boolean equals(Object obj) {
        X509CertificateInternal x509CertificateInternalM16790k;
        AbstractC8741c abstractC8741c;
        if (obj == this) {
            return true;
        }
        if (obj instanceof X509CertificateObject) {
            X509CertificateObject x509CertificateObject = (X509CertificateObject) obj;
            if (this.f33373Y && x509CertificateObject.f33373Y) {
                if (this.f33374Z != x509CertificateObject.f33374Z) {
                    return false;
                }
            } else if ((this.f33367H == null || x509CertificateObject.f33367H == null) && (abstractC8741c = this.f33357b.f22034d) != null && !abstractC8741c.m18033x(x509CertificateObject.f33357b.f22034d)) {
                return false;
            }
            x509CertificateInternalM16790k = m16790k();
            obj = x509CertificateObject.m16790k();
        } else {
            x509CertificateInternalM16790k = m16790k();
        }
        return x509CertificateInternalM16790k.equals(obj);
    }

    @Override // java.security.cert.Certificate
    public final byte[] getEncoded() {
        return AbstractC1064d.m2647h(m16790k().getEncoded());
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl, java.security.cert.X509Certificate
    public final X500Principal getIssuerX500Principal() {
        X500Principal x500Principal;
        synchronized (this.f33375s) {
            try {
                X500Principal x500Principal2 = this.f33368L;
                if (x500Principal2 != null) {
                    return x500Principal2;
                }
                X500Principal issuerX500Principal = super.getIssuerX500Principal();
                synchronized (this.f33375s) {
                    try {
                        if (this.f33368L == null) {
                            this.f33368L = issuerX500Principal;
                        }
                        x500Principal = this.f33368L;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return x500Principal;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl, java.security.cert.Certificate
    public final PublicKey getPublicKey() {
        PublicKey publicKey;
        synchronized (this.f33375s) {
            try {
                PublicKey publicKey2 = this.f33369M;
                if (publicKey2 != null) {
                    return publicKey2;
                }
                PublicKey publicKey3 = super.getPublicKey();
                if (publicKey3 == null) {
                    return null;
                }
                synchronized (this.f33375s) {
                    try {
                        if (this.f33369M == null) {
                            this.f33369M = publicKey3;
                        }
                        publicKey = this.f33369M;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return publicKey;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl, java.security.cert.X509Certificate
    public final X500Principal getSubjectX500Principal() {
        X500Principal x500Principal;
        synchronized (this.f33375s) {
            try {
                X500Principal x500Principal2 = this.f33370Q;
                if (x500Principal2 != null) {
                    return x500Principal2;
                }
                X500Principal subjectX500Principal = super.getSubjectX500Principal();
                synchronized (this.f33375s) {
                    try {
                        if (this.f33370Q == null) {
                            this.f33370Q = subjectX500Principal;
                        }
                        x500Principal = this.f33370Q;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return x500Principal;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // java.security.cert.Certificate
    public final int hashCode() {
        if (!this.f33373Y) {
            this.f33374Z = m16790k().hashCode();
            this.f33373Y = true;
        }
        return this.f33374Z;
    }

    /* JADX INFO: renamed from: k */
    public final X509CertificateInternal m16790k() {
        byte[] bArrM18007m;
        X509CertificateEncodingException x509CertificateEncodingException;
        X509CertificateInternal x509CertificateInternal;
        synchronized (this.f33375s) {
            try {
                X509CertificateInternal x509CertificateInternal2 = this.f33367H;
                if (x509CertificateInternal2 != null) {
                    return x509CertificateInternal2;
                }
                try {
                    bArrM18007m = this.f33357b.m18007m("DER");
                    x509CertificateEncodingException = null;
                } catch (IOException e2) {
                    bArrM18007m = null;
                    x509CertificateEncodingException = new X509CertificateEncodingException(e2);
                }
                X509CertificateInternal x509CertificateInternal3 = new X509CertificateInternal(this.f33356a, this.f33357b, this.f33358c, this.f33359d, this.f33360e, this.f33361f, bArrM18007m, x509CertificateEncodingException);
                synchronized (this.f33375s) {
                    try {
                        if (this.f33367H == null) {
                            this.f33367H = x509CertificateInternal3;
                        }
                        x509CertificateInternal = this.f33367H;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return x509CertificateInternal;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
