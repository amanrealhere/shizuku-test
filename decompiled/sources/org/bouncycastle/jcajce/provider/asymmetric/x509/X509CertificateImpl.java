package org.bouncycastle.jcajce.provider.asymmetric.x509;

import a20.C0072c;
import b50.AbstractC1064d;
import b50.AbstractC1071k;
import com.google.protobuf.EnumC1814f0;
import d00.C3688d;
import d20.InterfaceC3822b;
import e00.C4164c;
import e20.C4170a;
import f00.C4469b;
import f00.C4475e;
import f00.C4476e0;
import f00.C4483i;
import f00.C4488k0;
import f00.C4498q;
import f00.C4499r;
import f00.C4500s;
import f00.C4505x;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8765k;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8796u0;
import p410qz.InterfaceC8753g;
import p410qz.InterfaceC8806y;
import p474u9.AbstractC10279v;
import t10.C9706d;
import t10.InterfaceC9705c;
import y10.C12229b;
import z10.InterfaceC12963b;

/* JADX INFO: loaded from: classes2.dex */
abstract class X509CertificateImpl extends X509Certificate implements InterfaceC12963b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3822b f33356a;

    /* JADX INFO: renamed from: b */
    public final C4483i f33357b;

    /* JADX INFO: renamed from: c */
    public final C4475e f33358c;

    /* JADX INFO: renamed from: d */
    public final boolean[] f33359d;

    /* JADX INFO: renamed from: e */
    public final String f33360e;

    /* JADX INFO: renamed from: f */
    public final byte[] f33361f;

    public X509CertificateImpl(InterfaceC3822b interfaceC3822b, C4483i c4483i, C4475e c4475e, boolean[] zArr, String str, byte[] bArr) {
        this.f33356a = interfaceC3822b;
        this.f33357b = c4483i;
        this.f33358c = c4475e;
        this.f33359d = zArr;
        this.f33360e = str;
        this.f33361f = bArr;
    }

    /* JADX INFO: renamed from: i */
    public static Collection m16783i(C4483i c4483i, C8783q c8783q) throws CertificateParsingException {
        Object encoded;
        byte[] bArrM16784j = m16784j(c4483i, c8783q);
        if (bArrM16784j == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Enumeration enumerationMo18043G = AbstractC8801w.m18046D(bArrM16784j).mo18043G();
            while (enumerationMo18043G.hasMoreElements()) {
                C4500s c4500sM11921q = C4500s.m11921q(enumerationMo18043G.nextElement());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(c4500sM11921q.f22124b));
                switch (c4500sM11921q.f22124b) {
                    case 0:
                    case 3:
                    case 5:
                        encoded = c4500sM11921q.getEncoded();
                        arrayList2.add(encoded);
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                        break;
                    case 1:
                    case 2:
                    case 6:
                        encoded = ((InterfaceC8806y) c4500sM11921q.f22123a).mo10909h();
                        arrayList2.add(encoded);
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                        break;
                    case 4:
                        C3688d c3688dM10914r = C3688d.m10914r(C4164c.f21253e, c4500sM11921q.f22123a);
                        encoded = c3688dM10914r.f19787c.mo11567c(c3688dM10914r);
                        arrayList2.add(encoded);
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                        break;
                    case 7:
                        try {
                            encoded = InetAddress.getByAddress(AbstractC8786r.m18027B(c4500sM11921q.f22123a).f36714a).getHostAddress();
                            arrayList2.add(encoded);
                            arrayList.add(Collections.unmodifiableList(arrayList2));
                        } catch (UnknownHostException unused) {
                        }
                        break;
                    case 8:
                        encoded = C8783q.m18012F(c4500sM11921q.f22123a).m18019E();
                        arrayList2.add(encoded);
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                        break;
                    default:
                        throw new IOException("Bad tag number: " + c4500sM11921q.f22124b);
                }
            }
            if (arrayList.size() == 0) {
                return null;
            }
            return Collections.unmodifiableCollection(arrayList);
        } catch (Exception e2) {
            throw new CertificateParsingException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: j */
    public static byte[] m16784j(C4483i c4483i, C8783q c8783q) {
        AbstractC8786r abstractC8786rM11918r = C4499r.m11918r(c4483i.f22032b.f22054Q, c8783q);
        if (abstractC8786rM11918r == null) {
            return null;
        }
        return abstractC8786rM11918r.f36714a;
    }

    @Override // z10.InterfaceC12963b
    /* JADX INFO: renamed from: a */
    public final C3688d mo16785a() {
        return this.f33357b.f22032b.f22059e;
    }

    @Override // z10.InterfaceC12963b
    /* JADX INFO: renamed from: b */
    public final C3688d mo16786b() {
        return this.f33357b.f22032b.f22061s;
    }

    @Override // java.security.cert.X509Certificate
    public final void checkValidity() throws CertificateNotYetValidException, CertificateExpiredException {
        checkValidity(new Date());
    }

    @Override // z10.InterfaceC12963b
    /* JADX INFO: renamed from: f */
    public final C4488k0 mo16787f() {
        return this.f33357b.f22032b;
    }

    /* JADX INFO: renamed from: g */
    public final void m16788g(PublicKey publicKey, Signature signature, InterfaceC8753g interfaceC8753g, byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException {
        C4483i c4483i = this.f33357b;
        C4469b c4469b = c4483i.f22033c;
        C4488k0 c4488k0 = c4483i.f22032b;
        if (!X509SignatureUtil.m16791a(c4469b, c4488k0.f22058d)) {
            throw new CertificateException("signature algorithm in TBS cert not same as outer cert");
        }
        X509SignatureUtil.m16798h(signature, interfaceC8753g);
        signature.initVerify(publicKey);
        try {
            C0072c c0072c = new C0072c(0);
            c0072c.f160b = signature;
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(c0072c, 512);
            c4488k0.mo2505f().m18031t(bufferedOutputStream, "DER");
            bufferedOutputStream.close();
            if (!signature.verify(bArr)) {
                throw new SignatureException("certificate does not verify with supplied key");
            }
        } catch (IOException e2) {
            throw new CertificateEncodingException(e2.toString());
        }
    }

    @Override // java.security.cert.X509Certificate
    public final int getBasicConstraints() {
        C4475e c4475e = this.f33358c;
        if (c4475e == null || !c4475e.m11892r()) {
            return -1;
        }
        C8768l c8768l = c4475e.f22019b;
        return c8768l == null ? EnumC1814f0.EDITION_MAX_VALUE : c8768l.m18001F();
    }

    @Override // java.security.cert.X509Extension
    public final Set getCriticalExtensionOIDs() {
        if (getVersion() != 3) {
            return null;
        }
        HashSet hashSet = new HashSet();
        C4499r c4499r = this.f33357b.f22032b.f22054Q;
        if (c4499r == null) {
            return null;
        }
        Enumeration enumerationElements = c4499r.f22122b.elements();
        while (enumerationElements.hasMoreElements()) {
            C8783q c8783q = (C8783q) enumerationElements.nextElement();
            if (c4499r.m11920q(c8783q).f22119b) {
                hashSet.add(c8783q.m18019E());
            }
        }
        return hashSet;
    }

    @Override // java.security.cert.X509Certificate
    public final List getExtendedKeyUsage() throws CertificateParsingException {
        byte[] bArrM16784j = m16784j(this.f33357b, C4498q.f22111k2);
        if (bArrM16784j == null) {
            return null;
        }
        try {
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(bArrM16784j);
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 != abstractC8801wM18046D.size(); i11++) {
                arrayList.add(((C8783q) abstractC8801wM18046D.mo18042F(i11)).m18019E());
            }
            return Collections.unmodifiableList(arrayList);
        } catch (Exception unused) {
            throw new CertificateParsingException("error processing extended key usage extension");
        }
    }

    @Override // java.security.cert.X509Extension
    public final byte[] getExtensionValue(String str) {
        return X509SignatureUtil.m16793c(this.f33357b.f22032b.f22054Q, str);
    }

    @Override // java.security.cert.X509Certificate
    public final Collection getIssuerAlternativeNames() {
        return m16783i(this.f33357b, C4498q.f22107f);
    }

    @Override // java.security.cert.X509Certificate
    public final Principal getIssuerDN() {
        return new C4170a(this.f33357b.f22032b.f22059e);
    }

    @Override // java.security.cert.X509Certificate
    public final boolean[] getIssuerUniqueID() {
        AbstractC8741c abstractC8741c = this.f33357b.f22032b.f22052L;
        if (abstractC8741c == null) {
            return null;
        }
        byte[] bArrM17954C = abstractC8741c.m17954C();
        int length = (bArrM17954C.length * 8) - abstractC8741c.mo17958k();
        boolean[] zArr = new boolean[length];
        for (int i11 = 0; i11 != length; i11++) {
            zArr[i11] = (bArrM17954C[i11 / 8] & (128 >>> (i11 % 8))) != 0;
        }
        return zArr;
    }

    @Override // java.security.cert.X509Certificate
    public X500Principal getIssuerX500Principal() {
        try {
            return new X500Principal(this.f33357b.f22032b.f22059e.m18007m("DER"));
        } catch (IOException e2) {
            throw AbstractC1064d.m2614B(e2, "can't encode issuer DN");
        }
    }

    @Override // java.security.cert.X509Certificate
    public final boolean[] getKeyUsage() {
        boolean[] zArr = this.f33359d;
        if (zArr == null) {
            return null;
        }
        return (boolean[]) zArr.clone();
    }

    @Override // java.security.cert.X509Extension
    public final Set getNonCriticalExtensionOIDs() {
        if (getVersion() != 3) {
            return null;
        }
        HashSet hashSet = new HashSet();
        C4499r c4499r = this.f33357b.f22032b.f22054Q;
        if (c4499r == null) {
            return null;
        }
        Enumeration enumerationElements = c4499r.f22122b.elements();
        while (enumerationElements.hasMoreElements()) {
            C8783q c8783q = (C8783q) enumerationElements.nextElement();
            if (!c4499r.m11920q(c8783q).f22119b) {
                hashSet.add(c8783q.m18019E());
            }
        }
        return hashSet;
    }

    @Override // java.security.cert.X509Certificate
    public final Date getNotAfter() {
        return this.f33357b.f22032b.f22060f.f22069b.m11907q();
    }

    @Override // java.security.cert.X509Certificate
    public final Date getNotBefore() {
        return this.f33357b.f22032b.f22060f.f22068a.m11907q();
    }

    @Override // java.security.cert.Certificate
    public PublicKey getPublicKey() {
        try {
            return BouncyCastleProvider.m16935o(this.f33357b.f22032b.f22051H);
        } catch (IOException e2) {
            throw AbstractC1064d.m2614B(e2, "failed to recover public key: " + e2.getMessage());
        }
    }

    @Override // java.security.cert.X509Certificate
    public final BigInteger getSerialNumber() {
        return this.f33357b.f22032b.f22057c.m17999D();
    }

    @Override // java.security.cert.X509Certificate
    public final String getSigAlgName() {
        return this.f33360e;
    }

    @Override // java.security.cert.X509Certificate
    public final String getSigAlgOID() {
        return this.f33357b.f22033c.f21996a.m18019E();
    }

    @Override // java.security.cert.X509Certificate
    public final byte[] getSigAlgParams() {
        return AbstractC1064d.m2647h(this.f33361f);
    }

    @Override // java.security.cert.X509Certificate
    public final byte[] getSignature() {
        return this.f33357b.f22034d.m17955E();
    }

    @Override // java.security.cert.X509Certificate
    public final Collection getSubjectAlternativeNames() {
        return m16783i(this.f33357b, C4498q.f22106e);
    }

    @Override // java.security.cert.X509Certificate
    public final Principal getSubjectDN() {
        return new C4170a(this.f33357b.f22032b.f22061s);
    }

    @Override // java.security.cert.X509Certificate
    public final boolean[] getSubjectUniqueID() {
        AbstractC8741c abstractC8741c = this.f33357b.f22032b.f22053M;
        if (abstractC8741c == null) {
            return null;
        }
        byte[] bArrM17954C = abstractC8741c.m17954C();
        int length = (bArrM17954C.length * 8) - abstractC8741c.mo17958k();
        boolean[] zArr = new boolean[length];
        for (int i11 = 0; i11 != length; i11++) {
            zArr[i11] = (bArrM17954C[i11 / 8] & (128 >>> (i11 % 8))) != 0;
        }
        return zArr;
    }

    @Override // java.security.cert.X509Certificate
    public X500Principal getSubjectX500Principal() {
        try {
            return new X500Principal(this.f33357b.f22032b.f22061s.m18007m("DER"));
        } catch (IOException e2) {
            throw AbstractC1064d.m2614B(e2, "can't encode subject DN");
        }
    }

    @Override // java.security.cert.X509Certificate
    public final byte[] getTBSCertificate() throws CertificateEncodingException {
        try {
            return this.f33357b.f22032b.m18007m("DER");
        } catch (IOException e2) {
            throw new CertificateEncodingException(e2.toString());
        }
    }

    @Override // java.security.cert.X509Certificate
    public final int getVersion() {
        return this.f33357b.f22032b.f22056b.m18002H() + 1;
    }

    /* JADX INFO: renamed from: h */
    public final void m16789h(PublicKey publicKey, SignatureCreator signatureCreator) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException {
        boolean z9 = publicKey instanceof C12229b;
        int i11 = 0;
        C4483i c4483i = this.f33357b;
        if (z9) {
            C4469b c4469b = c4483i.f22033c;
            HashMap map = X509SignatureUtil.f33377a;
            if (InterfaceC9705c.f40064u.m18033x(c4469b.f21996a)) {
                List list = ((C12229b) publicKey).f46407a;
                AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(c4483i.f22033c.f21997b);
                AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(c4483i.f22034d.m17955E());
                boolean z11 = false;
                while (i11 != list.size()) {
                    if (list.get(i11) != null) {
                        C4469b c4469bM11870q = C4469b.m11870q(abstractC8801wM18046D.mo18042F(i11));
                        try {
                            m16788g((PublicKey) list.get(i11), signatureCreator.mo16777a(X509SignatureUtil.m16794d(c4469bM11870q)), c4469bM11870q.f21997b, AbstractC8741c.m17953D(abstractC8801wM18046D2.mo18042F(i11)).m17955E());
                            e = null;
                            z11 = true;
                        } catch (SignatureException e2) {
                            e = e2;
                        }
                        if (e != null) {
                            throw e;
                        }
                    }
                    i11++;
                }
                if (!z11) {
                    throw new InvalidKeyException("no matching key found");
                }
                return;
            }
        }
        C4469b c4469b2 = c4483i.f22033c;
        C4469b c4469b3 = c4483i.f22033c;
        HashMap map2 = X509SignatureUtil.f33377a;
        if (!InterfaceC9705c.f40064u.m18033x(c4469b2.f21996a)) {
            Signature signatureMo16777a = signatureCreator.mo16777a(this.f33360e);
            if (z9) {
                C12229b c12229b = (C12229b) publicKey;
                if (InterfaceC9705c.f40065v.m18033x(c12229b.f46409c.f21996a)) {
                    List list2 = c12229b.f46407a;
                    while (i11 != list2.size()) {
                        try {
                            m16788g((PublicKey) list2.get(i11), signatureMo16777a, c4469b3.f21997b, getSignature());
                            return;
                        } catch (InvalidKeyException unused) {
                            i11++;
                        }
                    }
                    throw new InvalidKeyException("no matching signature found");
                }
            }
            m16788g(publicKey, signatureMo16777a, c4469b3.f21997b, getSignature());
            return;
        }
        AbstractC8801w abstractC8801wM18046D3 = AbstractC8801w.m18046D(c4469b3.f21997b);
        AbstractC8801w abstractC8801wM18046D4 = AbstractC8801w.m18046D(c4483i.f22034d.m17955E());
        boolean z12 = false;
        while (i11 != abstractC8801wM18046D4.size()) {
            C4469b c4469bM11870q2 = C4469b.m11870q(abstractC8801wM18046D3.mo18042F(i11));
            try {
                m16788g(publicKey, signatureCreator.mo16777a(X509SignatureUtil.m16794d(c4469bM11870q2)), c4469bM11870q2.f21997b, AbstractC8741c.m17953D(abstractC8801wM18046D4.mo18042F(i11)).m17955E());
                e = null;
                z12 = true;
            } catch (InvalidKeyException | NoSuchAlgorithmException unused2) {
                e = null;
            } catch (SignatureException e11) {
                e = e11;
            }
            if (e != null) {
                throw e;
            }
            i11++;
        }
        if (!z12) {
            throw new InvalidKeyException("no matching key found");
        }
    }

    @Override // java.security.cert.X509Extension
    public final boolean hasUnsupportedCriticalExtension() {
        C4499r c4499r;
        if (getVersion() != 3 || (c4499r = this.f33357b.f22032b.f22054Q) == null) {
            return false;
        }
        Enumeration enumerationElements = c4499r.f22122b.elements();
        while (enumerationElements.hasMoreElements()) {
            C8783q c8783q = (C8783q) enumerationElements.nextElement();
            if (!C4498q.f22105d.m18033x(c8783q) && !C4498q.f22101V1.m18033x(c8783q) && !C4498q.f22108h2.m18033x(c8783q) && !C4498q.f22113m2.m18033x(c8783q) && !C4498q.f22104Z.m18033x(c8783q) && !C4498q.f22100Q.m18033x(c8783q) && !C4498q.f22099M.m18033x(c8783q) && !C4498q.f22110j2.m18033x(c8783q) && !C4498q.f22117s.m18033x(c8783q) && !C4498q.f22106e.m18033x(c8783q) && !C4498q.f22103Y.m18033x(c8783q) && !C4498q.f22111k2.m18033x(c8783q) && c4499r.m11920q(c8783q).f22119b) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.cert.Certificate
    public final String toString() {
        Object c9706d;
        C4505x c4505x;
        StringBuilder sb2 = new StringBuilder();
        String str = AbstractC1071k.f4808a;
        sb2.append("  [0]         Version: ");
        sb2.append(getVersion());
        sb2.append(str);
        sb2.append("         SerialNumber: ");
        sb2.append(getSerialNumber());
        sb2.append(str);
        sb2.append("             IssuerDN: ");
        sb2.append(getIssuerDN());
        sb2.append(str);
        sb2.append("           Start Date: ");
        sb2.append(getNotBefore());
        sb2.append(str);
        sb2.append("           Final Date: ");
        sb2.append(getNotAfter());
        sb2.append(str);
        sb2.append("            SubjectDN: ");
        sb2.append(getSubjectDN());
        sb2.append(str);
        sb2.append("           Public Key: ");
        sb2.append(getPublicKey());
        sb2.append(str);
        sb2.append("  Signature Algorithm: ");
        sb2.append(this.f33360e);
        sb2.append(str);
        X509SignatureUtil.m16797g(getSignature(), sb2, str);
        C4499r c4499r = this.f33357b.f22032b.f22054Q;
        if (c4499r != null) {
            Enumeration enumerationElements = c4499r.f22122b.elements();
            if (enumerationElements.hasMoreElements()) {
                sb2.append("       Extensions: \n");
            }
            while (enumerationElements.hasMoreElements()) {
                C8783q c8783q = (C8783q) enumerationElements.nextElement();
                C4498q c4498qM11920q = c4499r.m11920q(c8783q);
                AbstractC8786r abstractC8786r = c4498qM11920q.f22120c;
                if (abstractC8786r != null) {
                    C8765k c8765k = new C8765k(abstractC8786r.f36714a);
                    sb2.append("                       critical(");
                    sb2.append(c4498qM11920q.f22119b);
                    sb2.append(") ");
                    try {
                        if (c8783q.m18033x(C4498q.f22117s)) {
                            c9706d = C4475e.m11891q(c8765k.m17990e());
                        } else {
                            if (c8783q.m18033x(C4498q.f22105d)) {
                                AbstractC8792t abstractC8792tM17990e = c8765k.m17990e();
                                if (abstractC8792tM17990e != null) {
                                    AbstractC8741c abstractC8741cM17953D = AbstractC8741c.m17953D(abstractC8792tM17990e);
                                    c4505x = new C4505x();
                                    c4505x.f22140a = abstractC8741cM17953D;
                                } else {
                                    c4505x = null;
                                }
                                sb2.append(c4505x);
                            } else if (c8783q.m18033x(InterfaceC9705c.f40044a)) {
                                AbstractC8741c abstractC8741cM17953D2 = AbstractC8741c.m17953D(c8765k.m17990e());
                                c9706d = new C4476e0(abstractC8741cM17953D2.m17954C(), abstractC8741cM17953D2.mo17958k());
                            } else if (c8783q.m18033x(InterfaceC9705c.f40045b)) {
                                c9706d = new C9706d(AbstractC1071k.m2673a(C8796u0.m18041B(c8765k.m17990e()).f36730a), 0);
                            } else if (c8783q.m18033x(InterfaceC9705c.f40046c)) {
                                c9706d = new C9706d(AbstractC1071k.m2673a(C8796u0.m18041B(c8765k.m17990e()).f36730a), 1);
                            } else {
                                sb2.append(c8783q.m18019E());
                                sb2.append(" value = ");
                                sb2.append(AbstractC10279v.m19546b(c8765k.m17990e()));
                            }
                            sb2.append(str);
                        }
                        sb2.append(c9706d);
                        sb2.append(str);
                    } catch (Exception unused) {
                        sb2.append(c8783q.m18019E());
                        sb2.append(" value = ");
                        sb2.append("*****");
                        sb2.append(str);
                    }
                }
                sb2.append(str);
            }
        }
        return sb2.toString();
    }

    @Override // java.security.cert.Certificate
    public final void verify(PublicKey publicKey) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException {
        m16789h(publicKey, new SignatureCreator() { // from class: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.1
            @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator
            /* JADX INFO: renamed from: a */
            public final Signature mo16777a(String str) {
                try {
                    return X509CertificateImpl.this.f33356a.mo11171a(str);
                } catch (Exception unused) {
                    return Signature.getInstance(str);
                }
            }
        });
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity(Date date) throws CertificateNotYetValidException, CertificateExpiredException {
        long time = date.getTime();
        long time2 = getNotAfter().getTime();
        C4483i c4483i = this.f33357b;
        if (time > time2) {
            throw new CertificateExpiredException("certificate expired on " + c4483i.f22032b.f22060f.f22069b.m11908s());
        }
        if (date.getTime() >= getNotBefore().getTime()) {
            return;
        }
        throw new CertificateNotYetValidException("certificate not valid till " + c4483i.f22032b.f22060f.f22068a.m11908s());
    }

    @Override // java.security.cert.Certificate
    public final void verify(PublicKey publicKey, final String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException {
        m16789h(publicKey, new SignatureCreator() { // from class: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.2
            @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator
            /* JADX INFO: renamed from: a */
            public final Signature mo16777a(String str2) {
                String str3 = str;
                return str3 != null ? Signature.getInstance(str2, str3) : Signature.getInstance(str2);
            }
        });
    }

    @Override // java.security.cert.X509Certificate, java.security.cert.Certificate
    public final void verify(PublicKey publicKey, final Provider provider) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException {
        try {
            m16789h(publicKey, new SignatureCreator() { // from class: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.3
                @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator
                /* JADX INFO: renamed from: a */
                public final Signature mo16777a(String str) {
                    Provider provider2 = provider;
                    return provider2 != null ? Signature.getInstance(str, provider2) : Signature.getInstance(str);
                }
            });
        } catch (NoSuchProviderException e2) {
            throw new NoSuchAlgorithmException("provider issue: " + e2.getMessage());
        }
    }
}
