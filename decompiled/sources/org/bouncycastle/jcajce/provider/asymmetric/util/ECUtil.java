package org.bouncycastle.jcajce.provider.asymmetric.util;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.C1384s;
import c10.C1396w;
import c10.C1399x;
import c10.C1402y;
import f00.C4478f0;
import g00.AbstractC5006j;
import g00.C5003g;
import g00.C5005i;
import g20.InterfaceC5035b;
import g20.InterfaceC5036c;
import h20.C5286c;
import h20.C5288e;
import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.C6014q;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import l00.C6489h0;
import m00.AbstractC7036b;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p410qz.AbstractC8771m;
import p410qz.AbstractC8792t;
import p410qz.C8783q;
import p522w9.AbstractC11327u0;
import p599yz.C12918q;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class ECUtil {
    /* JADX INFO: renamed from: a */
    public static String m16741a(AbstractC6013p abstractC6013p, C5288e c5288e) {
        AbstractC6005h abstractC6005h = c5288e.f24521a;
        AbstractC6013p abstractC6013p2 = c5288e.f24523c;
        char[] cArr = AbstractC1064d.f4804a;
        int i11 = 0;
        byte[] bArrM13810h = abstractC6013p.m13810h(false);
        if (abstractC6005h == null) {
            C6489h0 c6489h0 = new C6489h0(256);
            c6489h0.m14448k(0, bArrM13810h.length, bArrM13810h);
            byte[] bArr = new byte[20];
            c6489h0.mo12729h(0, 20, bArr);
            StringBuilder sb2 = new StringBuilder();
            while (i11 != 20) {
                if (i11 > 0) {
                    sb2.append(":");
                }
                sb2.append(cArr[(bArr[i11] >>> 4) & 15]);
                sb2.append(cArr[bArr[i11] & 15]);
                i11++;
            }
            return sb2.toString();
        }
        AbstractC5996a0 abstractC5996a0 = abstractC6005h.f26891b;
        byte[] bArr2 = new byte[abstractC5996a0.mo13735j()];
        abstractC5996a0.mo13734g(0, bArr2);
        AbstractC5996a0 abstractC5996a1 = abstractC6005h.f26892c;
        byte[] bArr3 = new byte[abstractC5996a1.mo13735j()];
        abstractC5996a1.mo13734g(0, bArr3);
        byte[] bArrM2654o = AbstractC1064d.m2654o(bArrM13810h, bArr2, bArr3, abstractC6013p2.m13810h(false));
        C6489h0 c6489h1 = new C6489h0(256);
        c6489h1.m14448k(0, bArrM2654o.length, bArrM2654o);
        byte[] bArr4 = new byte[20];
        c6489h1.mo12729h(0, 20, bArr4);
        StringBuilder sb3 = new StringBuilder();
        while (i11 != 20) {
            if (i11 > 0) {
                sb3.append(":");
            }
            sb3.append(cArr[(bArr4[i11] >>> 4) & 15]);
            sb3.append(cArr[bArr4[i11] & 15]);
            i11++;
        }
        return sb3.toString();
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC1333b m16742b(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof InterfaceC5035b) {
            InterfaceC5035b interfaceC5035b = (InterfaceC5035b) privateKey;
            C5288e parameters = interfaceC5035b.getParameters();
            if (parameters == null) {
                parameters = BouncyCastleProvider.f33728c.mo16807b();
            }
            if (!(interfaceC5035b.getParameters() instanceof C5286c)) {
                return new C1399x(interfaceC5035b.mo12514m(), new C1384s(parameters.f24521a, parameters.f24523c, parameters.f24524d, parameters.f24525e, parameters.f24522b));
            }
            return new C1399x(interfaceC5035b.mo12514m(), new C1396w(AbstractC11327u0.m20577f(((C5286c) interfaceC5035b.getParameters()).f24519f), parameters.f24521a, parameters.f24523c, parameters.f24524d, parameters.f24525e, parameters.f24522b));
        }
        if (privateKey instanceof ECPrivateKey) {
            ECPrivateKey eCPrivateKey = (ECPrivateKey) privateKey;
            C5288e c5288eM16735f = EC5Util.m16735f(eCPrivateKey.getParams());
            return new C1399x(eCPrivateKey.getS(), new C1384s(c5288eM16735f.f24521a, c5288eM16735f.f24523c, c5288eM16735f.f24524d, c5288eM16735f.f24525e, c5288eM16735f.f24522b));
        }
        try {
            byte[] encoded = privateKey.getEncoded();
            if (encoded == null) {
                throw new InvalidKeyException("no encoding for EC private key");
            }
            PrivateKey privateKeyM16934n = BouncyCastleProvider.m16934n(C12918q.m22409q(encoded));
            if (privateKeyM16934n instanceof ECPrivateKey) {
                return m16742b(privateKeyM16934n);
            }
            throw new InvalidKeyException("can't identify EC private key.");
        } catch (Exception e2) {
            throw new InvalidKeyException(AbstractC8471a.m17548i(e2, new StringBuilder("cannot identify EC private key: ")));
        }
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC1333b m16743c(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof InterfaceC5036c) {
            InterfaceC5036c interfaceC5036c = (InterfaceC5036c) publicKey;
            C5288e parameters = interfaceC5036c.getParameters();
            return new C1402y(interfaceC5036c.getQ(), new C1384s(parameters.f24521a, parameters.f24523c, parameters.f24524d, parameters.f24525e, parameters.f24522b));
        }
        if (publicKey instanceof ECPublicKey) {
            ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
            C5288e c5288eM16735f = EC5Util.m16735f(eCPublicKey.getParams());
            return new C1402y(EC5Util.m16733d(eCPublicKey.getParams(), eCPublicKey.getW()), new C1384s(c5288eM16735f.f24521a, c5288eM16735f.f24523c, c5288eM16735f.f24524d, c5288eM16735f.f24525e, c5288eM16735f.f24522b));
        }
        try {
            byte[] encoded = publicKey.getEncoded();
            if (encoded == null) {
                throw new InvalidKeyException("no encoding for EC public key");
            }
            PublicKey publicKeyM16935o = BouncyCastleProvider.m16935o(C4478f0.m11895q(encoded));
            if (publicKeyM16935o instanceof ECPublicKey) {
                return m16743c(publicKeyM16935o);
            }
            throw new InvalidKeyException("cannot identify EC public key.");
        } catch (Exception e2) {
            throw new InvalidKeyException(AbstractC8471a.m17548i(e2, new StringBuilder("cannot identify EC public key: ")));
        }
    }

    /* JADX INFO: renamed from: d */
    public static C1384s m16744d(ProviderConfiguration providerConfiguration, C5003g c5003g) {
        AbstractC8792t abstractC8792t = c5003g.f23585a;
        if (abstractC8792t instanceof C8783q) {
            C8783q c8783qM18012F = C8783q.m18012F(abstractC8792t);
            C5005i c5005iM16746f = m16746f(c8783qM18012F);
            if (c5005iM16746f == null) {
                c5005iM16746f = (C5005i) providerConfiguration.mo16806a().get(c8783qM18012F);
            }
            return new C1396w(c8783qM18012F, c5005iM16746f);
        }
        if (abstractC8792t instanceof AbstractC8771m) {
            C5288e c5288eMo16807b = providerConfiguration.mo16807b();
            return new C1384s(c5288eMo16807b.f24521a, c5288eMo16807b.f24523c, c5288eMo16807b.f24524d, c5288eMo16807b.f24525e, c5288eMo16807b.f24522b);
        }
        C5005i c5005iM12419q = C5005i.m12419q(abstractC8792t);
        return new C1384s(c5005iM12419q.f23591b.f23586a, c5005iM12419q.f23592c.m12423q(), c5005iM12419q.f23593d, c5005iM12419q.f23594e, c5005iM12419q.m12420r());
    }

    /* JADX INFO: renamed from: e */
    public static C1384s m16745e(ProviderConfiguration providerConfiguration, C5288e c5288e) {
        if (c5288e instanceof C5286c) {
            C5286c c5286c = (C5286c) c5288e;
            return new C1396w(m16747g(c5286c.f24519f), c5286c.f24521a, c5286c.f24523c, c5286c.f24524d, c5286c.f24525e, c5286c.f24522b);
        }
        if (c5288e != null) {
            return new C1384s(c5288e.f24521a, c5288e.f24523c, c5288e.f24524d, c5288e.f24525e, c5288e.f24522b);
        }
        C5288e c5288eMo16807b = providerConfiguration.mo16807b();
        return new C1384s(c5288eMo16807b.f24521a, c5288eMo16807b.f24523c, c5288eMo16807b.f24524d, c5288eMo16807b.f24525e, c5288eMo16807b.f24522b);
    }

    /* JADX INFO: renamed from: f */
    public static C5005i m16746f(C8783q c8783q) {
        AbstractC5006j abstractC5006j = (AbstractC5006j) AbstractC7036b.f30146c.get(c8783q);
        C5005i c5005iM12422d = abstractC5006j == null ? null : abstractC5006j.m12422d();
        return c5005iM12422d == null ? AbstractC11327u0.m20574c(c8783q) : c5005iM12422d;
    }

    /* JADX INFO: renamed from: g */
    public static C8783q m16747g(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return null;
        }
        int iIndexOf = strTrim.indexOf(32);
        if (iIndexOf > 0) {
            strTrim = strTrim.substring(iIndexOf + 1);
        }
        C8783q c8783qM18016L = C8783q.m18016L(strTrim);
        return c8783qM18016L != null ? c8783qM18016L : AbstractC11327u0.m20577f(strTrim);
    }

    /* JADX INFO: renamed from: h */
    public static int m16748h(ProviderConfiguration providerConfiguration, BigInteger bigInteger, BigInteger bigInteger2) {
        C5288e c5288eMo16807b;
        if (bigInteger != null) {
            return bigInteger.bitLength();
        }
        if (providerConfiguration != null && (c5288eMo16807b = providerConfiguration.mo16807b()) != null) {
            return c5288eMo16807b.f24524d.bitLength();
        }
        return bigInteger2.bitLength();
    }

    /* JADX INFO: renamed from: i */
    public static int m16749i(BigInteger bigInteger, C5288e c5288e) {
        if (c5288e == null) {
            return 0;
        }
        return c5288e.f24523c.m13815n(bigInteger).m13816p().hashCode() ^ c5288e.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public static String m16750j(String str, BigInteger bigInteger, C5288e c5288e) {
        StringBuilder sb2 = new StringBuilder();
        String str2 = AbstractC1071k.f4808a;
        AbstractC6013p abstractC6013pM13816p = new C6014q(0).m13743w(c5288e.f24523c, bigInteger).m13816p();
        sb2.append(str);
        sb2.append(" Private Key [");
        sb2.append(m16741a(abstractC6013pM13816p, c5288e));
        sb2.append("]");
        sb2.append(str2);
        sb2.append("            X: ");
        abstractC6013pM13816p.m13806b();
        sb2.append(abstractC6013pM13816p.f26912b.mo13729L().toString(16));
        sb2.append(str2);
        sb2.append("            Y: ");
        sb2.append(abstractC6013pM13816p.m13808e().mo13729L().toString(16));
        sb2.append(str2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: k */
    public static String m16751k(String str, AbstractC6013p abstractC6013p, C5288e c5288e) {
        StringBuilder sb2 = new StringBuilder();
        String str2 = AbstractC1071k.f4808a;
        sb2.append(str);
        sb2.append(" Public Key [");
        sb2.append(m16741a(abstractC6013p, c5288e));
        sb2.append("]");
        sb2.append(str2);
        sb2.append("            X: ");
        abstractC6013p.m13806b();
        sb2.append(abstractC6013p.f26912b.mo13729L().toString(16));
        sb2.append(str2);
        sb2.append("            Y: ");
        sb2.append(abstractC6013p.m13808e().mo13729L().toString(16));
        sb2.append(str2);
        return sb2.toString();
    }
}
