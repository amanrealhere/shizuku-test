package org.bouncycastle.jce.provider;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import d00.C3688d;
import d20.AbstractC3823c;
import d20.InterfaceC3822b;
import e00.C4162a;
import f00.C4467a;
import f00.C4469b;
import f00.C4471c;
import f00.C4478f0;
import f00.C4479g;
import f00.C4483i;
import f00.C4498q;
import f00.C4499r;
import f00.C4500s;
import f00.C4504w;
import f20.C4534b;
import g00.InterfaceC5009m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.Signature;
import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.Extension;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k10.InterfaceC6280a;
import n10.InterfaceC7458a;
import org.tensorflow.lite.C7965d;
import p004a3.AbstractC0073a;
import p334o2.C7783n;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8759i;
import p410qz.C8762j;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8799v0;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p410qz.InterfaceC8806y;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10256s6;
import p536wz.InterfaceC11575d;
import p568xz.C12175a;
import p568xz.C12176b;
import p568xz.C12177c;
import p568xz.C12179e;
import p568xz.C12181g;
import p568xz.C12182h;
import p568xz.C12183i;
import p568xz.C12184j;
import p568xz.C12185k;
import p568xz.C12186l;
import p568xz.InterfaceC12178d;
import p599yz.C12923v;
import p599yz.InterfaceC12916o;
import q00.AbstractC8471a;
import q10.InterfaceC8491a;
import tz.InterfaceC9928a;
import w10.InterfaceC10920b;
import x10.InterfaceC11602a;
import y10.InterfaceC12238k;

/* JADX INFO: loaded from: classes2.dex */
class ProvOcspRevocationChecker implements InterfaceC12238k {

    /* JADX INFO: renamed from: f */
    public static final HashMap f33778f;

    /* JADX INFO: renamed from: a */
    public final ProvRevocationChecker f33779a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3822b f33780b;

    /* JADX INFO: renamed from: c */
    public C7965d f33781c;

    /* JADX INFO: renamed from: d */
    public boolean f33782d;

    /* JADX INFO: renamed from: e */
    public String f33783e;

    static {
        HashMap map = new HashMap();
        f33778f = map;
        map.put(new C8783q("1.2.840.113549.1.1.5"), "SHA1WITHRSA");
        map.put(InterfaceC12916o.f47752Z0, "SHA224WITHRSA");
        map.put(InterfaceC12916o.f47746W0, "SHA256WITHRSA");
        map.put(InterfaceC12916o.f47748X0, "SHA384WITHRSA");
        map.put(InterfaceC12916o.f47750Y0, "SHA512WITHRSA");
        map.put(InterfaceC9928a.f40645m, "GOST3411WITHGOST3410");
        map.put(InterfaceC9928a.f40646n, "GOST3411WITHECGOST3410");
        map.put(InterfaceC11602a.f44924g, "GOST3411-2012-256WITHECGOST3410-2012-256");
        map.put(InterfaceC11602a.f44925h, "GOST3411-2012-512WITHECGOST3410-2012-512");
        map.put(InterfaceC6280a.f27748a, "SHA1WITHPLAIN-ECDSA");
        map.put(InterfaceC6280a.f27749b, "SHA224WITHPLAIN-ECDSA");
        map.put(InterfaceC6280a.f27750c, "SHA256WITHPLAIN-ECDSA");
        map.put(InterfaceC6280a.f27751d, "SHA384WITHPLAIN-ECDSA");
        map.put(InterfaceC6280a.f27752e, "SHA512WITHPLAIN-ECDSA");
        map.put(InterfaceC6280a.f27753f, "RIPEMD160WITHPLAIN-ECDSA");
        map.put(InterfaceC7458a.f31213a, "SHA1WITHCVC-ECDSA");
        map.put(InterfaceC7458a.f31214b, "SHA224WITHCVC-ECDSA");
        map.put(InterfaceC7458a.f31215c, "SHA256WITHCVC-ECDSA");
        map.put(InterfaceC7458a.f31216d, "SHA384WITHCVC-ECDSA");
        map.put(InterfaceC7458a.f31217e, "SHA512WITHCVC-ECDSA");
        map.put(InterfaceC8491a.f36004a, "XMSS");
        map.put(InterfaceC8491a.f36005b, "XMSSMT");
        map.put(new C8783q("1.2.840.113549.1.1.4"), "MD5WITHRSA");
        map.put(new C8783q("1.2.840.113549.1.1.2"), "MD2WITHRSA");
        map.put(new C8783q("1.2.840.10040.4.3"), "SHA1WITHDSA");
        map.put(InterfaceC5009m.f23603B, "SHA1WITHECDSA");
        map.put(InterfaceC5009m.f23606E, "SHA224WITHECDSA");
        map.put(InterfaceC5009m.f23607F, "SHA256WITHECDSA");
        map.put(InterfaceC5009m.f23608G, "SHA384WITHECDSA");
        map.put(InterfaceC5009m.f23609I, "SHA512WITHECDSA");
        map.put(InterfaceC10920b.f43528h, "SHA1WITHRSA");
        map.put(InterfaceC10920b.f43527g, "SHA1WITHDSA");
        map.put(InterfaceC11575d.f44748X, "SHA224WITHDSA");
        map.put(InterfaceC11575d.f44749Y, "SHA256WITHDSA");
    }

    public ProvOcspRevocationChecker(ProvRevocationChecker provRevocationChecker, InterfaceC3822b interfaceC3822b) {
        this.f33779a = provRevocationChecker;
        this.f33780b = interfaceC3822b;
    }

    /* JADX INFO: renamed from: d */
    public static String m16975d(C4469b c4469b) {
        InterfaceC8753g interfaceC8753g = c4469b.f21997b;
        C8783q c8783q = c4469b.f21996a;
        if (interfaceC8753g == null || C8799v0.f36735b.m18032w(interfaceC8753g) || !c8783q.m18033x(InterfaceC12916o.f47745V0)) {
            HashMap map = f33778f;
            return map.containsKey(c8783q) ? (String) map.get(c8783q) : c8783q.m18019E();
        }
        C12923v c12923vM22415q = C12923v.m22415q(interfaceC8753g);
        StringBuilder sb2 = new StringBuilder();
        String strM11179a = AbstractC3823c.m11179a(c12923vM22415q.f47818a.f21996a);
        int iIndexOf = strM11179a.indexOf(45);
        if (iIndexOf > 0 && !strM11179a.startsWith("SHA3")) {
            strM11179a = strM11179a.substring(0, iIndexOf) + strM11179a.substring(iIndexOf + 1);
        }
        return AbstractC0073a.m167s(sb2, strM11179a, "WITHRSAANDMGF1");
    }

    /* JADX INFO: renamed from: e */
    public static X509Certificate m16976e(C12175a c12175a, X509Certificate x509Certificate, X509Certificate x509Certificate2, InterfaceC3822b interfaceC3822b) {
        AbstractC8774n abstractC8774n = c12175a.f46121a.f46142c.f46136a;
        byte[] bArr = abstractC8774n instanceof AbstractC8786r ? ((AbstractC8786r) abstractC8774n).f36714a : null;
        if (bArr != null) {
            MessageDigest messageDigestMo11172d = interfaceC3822b.mo11172d("SHA1");
            if (x509Certificate2 != null && Arrays.equals(bArr, messageDigestMo11172d.digest(C4478f0.m11895q(x509Certificate2.getPublicKey().getEncoded()).f22023b.m17954C()))) {
                return x509Certificate2;
            }
            if (x509Certificate != null && Arrays.equals(bArr, messageDigestMo11172d.digest(C4478f0.m11895q(x509Certificate.getPublicKey().getEncoded()).f22023b.m17954C()))) {
                return x509Certificate;
            }
        } else {
            C4162a c4162a = C4162a.f21244f;
            C3688d c3688dM10914r = C3688d.m10914r(c4162a, abstractC8774n instanceof AbstractC8786r ? null : C3688d.m10913q(abstractC8774n));
            if (x509Certificate2 != null && c3688dM10914r.equals(C3688d.m10914r(c4162a, x509Certificate2.getSubjectX500Principal().getEncoded()))) {
                return x509Certificate2;
            }
            if (x509Certificate != null && c3688dM10914r.equals(C3688d.m10914r(c4162a, x509Certificate.getSubjectX500Principal().getEncoded()))) {
                return x509Certificate;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m16977f(C4469b c4469b, C4469b c4469b2) {
        if (c4469b == c4469b2 || c4469b.equals(c4469b2)) {
            return true;
        }
        if (!c4469b.f21996a.m18033x(c4469b2.f21996a)) {
            return false;
        }
        InterfaceC8753g interfaceC8753g = c4469b.f21997b;
        InterfaceC8753g interfaceC8753g2 = c4469b2.f21997b;
        if (interfaceC8753g == interfaceC8753g2) {
            return true;
        }
        C8799v0 c8799v0 = C8799v0.f36735b;
        if (interfaceC8753g == null) {
            return c8799v0.m18032w(interfaceC8753g2);
        }
        if (c8799v0.m18032w(interfaceC8753g) && interfaceC8753g2 == null) {
            return true;
        }
        return interfaceC8753g.equals(interfaceC8753g2);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m16978g(C12181g c12181g, X509Certificate x509Certificate, InterfaceC3822b interfaceC3822b) {
        AbstractC8774n abstractC8774n = c12181g.f46136a;
        byte[] bArr = abstractC8774n instanceof AbstractC8786r ? ((AbstractC8786r) abstractC8774n).f36714a : null;
        if (bArr != null) {
            return Arrays.equals(bArr, interfaceC3822b.mo11172d("SHA1").digest(C4478f0.m11895q(x509Certificate.getPublicKey().getEncoded()).f22023b.m17954C()));
        }
        C4162a c4162a = C4162a.f21244f;
        return C3688d.m10914r(c4162a, abstractC8774n instanceof AbstractC8786r ? null : C3688d.m10913q(abstractC8774n)).equals(C3688d.m10914r(c4162a, x509Certificate.getSubjectX500Principal().getEncoded()));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m16979h(C12175a c12175a, C7965d c7965d, byte[] bArr, X509Certificate x509Certificate, InterfaceC3822b interfaceC3822b) throws CertPathValidatorException {
        try {
            AbstractC8801w abstractC8801w = c12175a.f46124d;
            C12183i c12183i = c12175a.f46121a;
            Signature signatureMo11171a = interfaceC3822b.mo11171a(m16975d(c12175a.f46122b));
            X509Certificate x509Certificate2 = (X509Certificate) c7965d.f33829e;
            int i11 = c7965d.f33825a;
            CertPath certPath = (CertPath) c7965d.f33828d;
            X509Certificate x509CertificateM16976e = m16976e(c12175a, x509Certificate2, x509Certificate, interfaceC3822b);
            if (x509CertificateM16976e == null && abstractC8801w == null) {
                throw new CertPathValidatorException("OCSP responder certificate not found");
            }
            if (x509CertificateM16976e != null) {
                signatureMo11171a.initVerify(x509CertificateM16976e.getPublicKey());
            } else {
                X509Certificate x509Certificate3 = (X509Certificate) interfaceC3822b.mo11176v("X.509").generateCertificate(new ByteArrayInputStream(abstractC8801w.mo18042F(0).mo2505f().getEncoded()));
                x509Certificate3.verify(((X509Certificate) c7965d.f33829e).getPublicKey());
                x509Certificate3.checkValidity(c7965d.m17033b());
                if (!m16978g(c12183i.f46142c, x509Certificate3, interfaceC3822b)) {
                    throw new CertPathValidatorException("responder certificate does not match responderID", null, certPath, i11);
                }
                List<String> extendedKeyUsage = x509Certificate3.getExtendedKeyUsage();
                if (extendedKeyUsage == null || !extendedKeyUsage.contains(C4504w.f22138c.f22139a.m18019E())) {
                    throw new CertPathValidatorException("responder certificate not valid for signing OCSP responses", null, certPath, i11);
                }
                signatureMo11171a.initVerify(x509Certificate3);
            }
            signatureMo11171a.update(c12183i.m18007m("DER"));
            if (!signatureMo11171a.verify(c12175a.f46123c.m17955E())) {
                return false;
            }
            if (bArr != null && !Arrays.equals(bArr, c12183i.f46145f.m11920q(InterfaceC12178d.f46132b).f22120c.f36714a)) {
                throw new CertPathValidatorException("nonce mismatch in OCSP response", null, certPath, i11);
            }
            return true;
        } catch (IOException e2) {
            throw new CertPathValidatorException("OCSP response failure: " + e2.getMessage(), e2, (CertPath) c7965d.f33828d, c7965d.f33825a);
        } catch (CertPathValidatorException e11) {
            throw e11;
        } catch (GeneralSecurityException e12) {
            throw new CertPathValidatorException("OCSP response failure: " + e12.getMessage(), e12, (CertPath) c7965d.f33828d, c7965d.f33825a);
        }
    }

    @Override // y10.InterfaceC12238k
    /* JADX INFO: renamed from: a */
    public final void mo16974a(C7965d c7965d) {
        this.f33781c = c7965d;
        this.f33782d = AbstractC1068h.m2669c("ocsp.enable");
        this.f33783e = AbstractC1068h.m2668b("ocsp.responderURL");
    }

    /* JADX INFO: renamed from: b */
    public final C12176b m16980b(C4469b c4469b, C4483i c4483i, C8768l c8768l) throws CertPathValidatorException {
        try {
            MessageDigest messageDigestMo11172d = this.f33780b.mo11172d(AbstractC3823c.m11179a(c4469b.f21996a));
            C8805x0 c8805x0 = new C8805x0(messageDigestMo11172d.digest(c4483i.f22032b.f22061s.m18007m("DER")));
            C8805x0 c8805x1 = new C8805x0(messageDigestMo11172d.digest(c4483i.f22032b.f22051H.f22023b.m17954C()));
            C12176b c12176b = new C12176b();
            c12176b.f46125a = c4469b;
            c12176b.f46126b = c8805x0;
            c12176b.f46127c = c8805x1;
            c12176b.f46128d = c8768l;
            return c12176b;
        } catch (Exception e2) {
            throw new CertPathValidatorException(AbstractC10177l0.m19440f(e2, "problem creating ID: "), e2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final C4483i m16981c() throws CertPathValidatorException {
        try {
            return C4483i.m11900q(((X509Certificate) this.f33781c.f33829e).getEncoded());
        } catch (Exception e2) {
            String strM17565z = AbstractC8471a.m17565z(e2, new StringBuilder("cannot process signing cert: "));
            C7965d c7965d = this.f33781c;
            throw new CertPathValidatorException(strM17565z, e2, (CertPath) c7965d.f33828d, c7965d.f33825a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02dc A[Catch: all -> 0x0170, IOException -> 0x02e4, TryCatch #3 {IOException -> 0x02e4, blocks: (B:87:0x0232, B:90:0x0296, B:92:0x02a8, B:94:0x02b8, B:96:0x02c8, B:98:0x02d2, B:100:0x02dc, B:104:0x02e8, B:105:0x02ed, B:112:0x031b, B:113:0x0329, B:114:0x032a, B:115:0x0355), top: B:193:0x0232, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x02e8 A[Catch: all -> 0x0170, IOException -> 0x02e4, TryCatch #3 {IOException -> 0x02e4, blocks: (B:87:0x0232, B:90:0x0296, B:92:0x02a8, B:94:0x02b8, B:96:0x02c8, B:98:0x02d2, B:100:0x02dc, B:104:0x02e8, B:105:0x02ed, B:112:0x031b, B:113:0x0329, B:114:0x032a, B:115:0x0355), top: B:193:0x0232, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02ed A[Catch: all -> 0x0170, IOException -> 0x02e4, TRY_LEAVE, TryCatch #3 {IOException -> 0x02e4, blocks: (B:87:0x0232, B:90:0x0296, B:92:0x02a8, B:94:0x02b8, B:96:0x02c8, B:98:0x02d2, B:100:0x02dc, B:104:0x02e8, B:105:0x02ed, B:112:0x031b, B:113:0x0329, B:114:0x032a, B:115:0x0355), top: B:193:0x0232, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x032a A[Catch: all -> 0x0170, IOException -> 0x02e4, TryCatch #3 {IOException -> 0x02e4, blocks: (B:87:0x0232, B:90:0x0296, B:92:0x02a8, B:94:0x02b8, B:96:0x02c8, B:98:0x02d2, B:100:0x02dc, B:104:0x02e8, B:105:0x02ed, B:112:0x031b, B:113:0x0329, B:114:0x032a, B:115:0x0355), top: B:193:0x0232, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x01bf A[Catch: all -> 0x0170, TryCatch #1 {all -> 0x0170, blocks: (B:61:0x015f, B:63:0x0169, B:68:0x0176, B:70:0x0180, B:74:0x019b, B:75:0x019e, B:76:0x01a2, B:77:0x01b9, B:79:0x01bf, B:81:0x01e7, B:82:0x01eb, B:83:0x0206, B:85:0x020d, B:87:0x0232, B:90:0x0296, B:92:0x02a8, B:94:0x02b8, B:96:0x02c8, B:98:0x02d2, B:100:0x02dc, B:104:0x02e8, B:105:0x02ed, B:112:0x031b, B:113:0x0329, B:114:0x032a, B:115:0x0355, B:116:0x0356, B:117:0x0376, B:86:0x0225, B:119:0x0378, B:120:0x0393), top: B:190:0x015f, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01e7 A[Catch: all -> 0x0170, TryCatch #1 {all -> 0x0170, blocks: (B:61:0x015f, B:63:0x0169, B:68:0x0176, B:70:0x0180, B:74:0x019b, B:75:0x019e, B:76:0x01a2, B:77:0x01b9, B:79:0x01bf, B:81:0x01e7, B:82:0x01eb, B:83:0x0206, B:85:0x020d, B:87:0x0232, B:90:0x0296, B:92:0x02a8, B:94:0x02b8, B:96:0x02c8, B:98:0x02d2, B:100:0x02dc, B:104:0x02e8, B:105:0x02ed, B:112:0x031b, B:113:0x0329, B:114:0x032a, B:115:0x0355, B:116:0x0356, B:117:0x0376, B:86:0x0225, B:119:0x0378, B:120:0x0393), top: B:190:0x015f, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x020d A[Catch: all -> 0x0170, TryCatch #1 {all -> 0x0170, blocks: (B:61:0x015f, B:63:0x0169, B:68:0x0176, B:70:0x0180, B:74:0x019b, B:75:0x019e, B:76:0x01a2, B:77:0x01b9, B:79:0x01bf, B:81:0x01e7, B:82:0x01eb, B:83:0x0206, B:85:0x020d, B:87:0x0232, B:90:0x0296, B:92:0x02a8, B:94:0x02b8, B:96:0x02c8, B:98:0x02d2, B:100:0x02dc, B:104:0x02e8, B:105:0x02ed, B:112:0x031b, B:113:0x0329, B:114:0x032a, B:115:0x0355, B:116:0x0356, B:117:0x0376, B:86:0x0225, B:119:0x0378, B:120:0x0393), top: B:190:0x015f, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0225 A[Catch: all -> 0x0170, TRY_LEAVE, TryCatch #1 {all -> 0x0170, blocks: (B:61:0x015f, B:63:0x0169, B:68:0x0176, B:70:0x0180, B:74:0x019b, B:75:0x019e, B:76:0x01a2, B:77:0x01b9, B:79:0x01bf, B:81:0x01e7, B:82:0x01eb, B:83:0x0206, B:85:0x020d, B:87:0x0232, B:90:0x0296, B:92:0x02a8, B:94:0x02b8, B:96:0x02c8, B:98:0x02d2, B:100:0x02dc, B:104:0x02e8, B:105:0x02ed, B:112:0x031b, B:113:0x0329, B:114:0x032a, B:115:0x0355, B:116:0x0356, B:117:0x0376, B:86:0x0225, B:119:0x0378, B:120:0x0393), top: B:190:0x015f, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0293  */
    /* JADX WARN: Code duplicated, block: B:92:0x02a8 A[Catch: all -> 0x0170, IOException -> 0x02e4, TryCatch #3 {IOException -> 0x02e4, blocks: (B:87:0x0232, B:90:0x0296, B:92:0x02a8, B:94:0x02b8, B:96:0x02c8, B:98:0x02d2, B:100:0x02dc, B:104:0x02e8, B:105:0x02ed, B:112:0x031b, B:113:0x0329, B:114:0x032a, B:115:0x0355), top: B:193:0x0232, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x02b8 A[Catch: all -> 0x0170, IOException -> 0x02e4, TryCatch #3 {IOException -> 0x02e4, blocks: (B:87:0x0232, B:90:0x0296, B:92:0x02a8, B:94:0x02b8, B:96:0x02c8, B:98:0x02d2, B:100:0x02dc, B:104:0x02e8, B:105:0x02ed, B:112:0x031b, B:113:0x0329, B:114:0x032a, B:115:0x0355), top: B:193:0x0232, outer: #1 }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // y10.InterfaceC12238k
    public final void check(Certificate certificate) {
        byte[] bArr;
        boolean z9;
        URL url;
        C8756h c8756h;
        C8756h c8756h2;
        byte[] bArrM2647h;
        int i11;
        C12186l c12186l;
        int contentLength;
        C12179e c12179eM21701q;
        C12182h c12182hM21702q;
        C12175a c12175aM21699q;
        Map map;
        WeakReference weakReference;
        C8783q c8783q;
        byte[] value;
        C4471c c4471c;
        C4467a c4467a;
        X509Certificate x509Certificate = (X509Certificate) certificate;
        Map<X509Certificate, byte[]> ocspResponses = this.f33779a.getOcspResponses();
        URI ocspResponder = this.f33779a.getOcspResponder();
        if (ocspResponder == null) {
            if (this.f33783e == null) {
                byte[] extensionValue = x509Certificate.getExtensionValue(C4498q.f22114n2.m18019E());
                if (extensionValue == null) {
                    ocspResponder = null;
                    break;
                }
                byte[] bArr2 = AbstractC8786r.m18027B(extensionValue).f36714a;
                if (bArr2 instanceof C4471c) {
                    c4471c = (C4471c) bArr2;
                } else if (bArr2 != 0) {
                    AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(bArr2);
                    C4471c c4471c2 = new C4471c();
                    if (abstractC8801wM18046D.size() < 1) {
                        throw new IllegalArgumentException("sequence may not be empty");
                    }
                    c4471c2.f22010a = new C4467a[abstractC8801wM18046D.size()];
                    for (int i12 = 0; i12 != abstractC8801wM18046D.size(); i12++) {
                        C4467a[] c4467aArr = c4471c2.f22010a;
                        InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(i12);
                        C8783q c8783q2 = C4467a.f21991c;
                        if (interfaceC8753gMo18042F instanceof C4467a) {
                            c4467a = (C4467a) interfaceC8753gMo18042F;
                        } else if (interfaceC8753gMo18042F != null) {
                            AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(interfaceC8753gMo18042F);
                            C4467a c4467a2 = new C4467a();
                            c4467a2.f21992a = null;
                            c4467a2.f21993b = null;
                            if (abstractC8801wM18046D2.size() != 2) {
                                throw new IllegalArgumentException("wrong number of elements in sequence");
                            }
                            c4467a2.f21992a = C8783q.m18012F(abstractC8801wM18046D2.mo18042F(0));
                            c4467a2.f21993b = C4500s.m11921q(abstractC8801wM18046D2.mo18042F(1));
                            c4467a = c4467a2;
                        } else {
                            c4467a = null;
                        }
                        c4467aArr[i12] = c4467a;
                    }
                    c4471c = c4471c2;
                } else {
                    c4471c = null;
                }
                C4467a[] c4467aArr2 = c4471c.f22010a;
                int length = c4467aArr2.length;
                C4467a[] c4467aArr3 = new C4467a[length];
                System.arraycopy(c4467aArr2, 0, c4467aArr3, 0, c4467aArr2.length);
                int i13 = 0;
                while (true) {
                    if (i13 == length) {
                        ocspResponder = null;
                        break;
                    }
                    C4467a c4467a3 = c4467aArr3[i13];
                    if (C4467a.f21991c.m18033x(c4467a3.f21992a)) {
                        C4500s c4500s = c4467a3.f21993b;
                        if (c4500s.f22124b == 6) {
                            try {
                                ocspResponder = new URI(((InterfaceC8806y) c4500s.f22123a).mo10909h());
                                break;
                            } catch (URISyntaxException unused) {
                                continue;
                                i13++;
                            }
                        } else {
                            continue;
                        }
                    }
                    i13++;
                }
            } else {
                try {
                    ocspResponder = new URI(this.f33783e);
                } catch (URISyntaxException e2) {
                    String str = "configuration error: " + e2.getMessage();
                    C7965d c7965d = this.f33781c;
                    throw new CertPathValidatorException(str, e2, (CertPath) c7965d.f33828d, c7965d.f33825a);
                }
            }
        }
        if (ocspResponses.get(x509Certificate) != null || ocspResponder == null) {
            List<Extension> ocspExtensions = this.f33779a.getOcspExtensions();
            bArr = null;
            for (int i14 = 0; i14 != ocspExtensions.size(); i14++) {
                Extension extension = ocspExtensions.get(i14);
                byte[] value2 = extension.getValue();
                if (InterfaceC12178d.f46132b.m18019E().equals(extension.getId())) {
                    bArr = value2;
                }
            }
            z9 = false;
        } else {
            if (this.f33783e == null && this.f33779a.getOcspResponder() == null && !this.f33782d) {
                C7965d c7965d2 = this.f33781c;
                throw new RecoverableCertPathValidatorException("OCSP disabled by \"ocsp.enable\" setting", null, (CertPath) c7965d2.f33828d, c7965d2.f33825a);
            }
            C12176b c12176bM16980b = m16980b(new C4469b(InterfaceC10920b.f43526f), m16981c(), new C8768l(x509Certificate.getSerialNumber()));
            C7965d c7965d3 = this.f33781c;
            X509Certificate ocspResponderCert = this.f33779a.getOcspResponderCert();
            List<Extension> ocspExtensions2 = this.f33779a.getOcspExtensions();
            InterfaceC3822b interfaceC3822b = this.f33780b;
            Map map2 = OcspCache.f33756a;
            synchronized (OcspCache.class) {
                try {
                    WeakReference weakReference2 = (WeakReference) OcspCache.f33756a.get(ocspResponder);
                    Map map3 = weakReference2 != null ? (Map) weakReference2.get() : null;
                    if (map3 == null || (c12179eM21701q = (C12179e) map3.get(c12176bM16980b)) == null) {
                        try {
                            url = ocspResponder.toURL();
                            c8756h = new C8756h();
                            C4479g c4479g = new C4479g();
                            c4479g.f22025b = c12176bM16980b;
                            c8756h.m17969a(c4479g);
                            c8756h2 = new C8756h();
                            bArrM2647h = null;
                            i11 = 0;
                            while (i11 != ocspExtensions2.size()) {
                                Extension extension2 = ocspExtensions2.get(i11);
                                URL url2 = url;
                                c8783q = new C8783q(extension2.getId());
                                List<Extension> list = ocspExtensions2;
                                value = extension2.getValue();
                                C8805x0 c8805x0 = new C8805x0(value);
                                if (InterfaceC12178d.f46132b.m18033x(c8783q)) {
                                    bArrM2647h = AbstractC1064d.m2647h(value);
                                }
                                int i15 = i11;
                                boolean zIsCritical = extension2.isCritical();
                                C4498q c4498q = new C4498q();
                                c4498q.f22118a = c8783q;
                                c4498q.f22119b = zIsCritical;
                                c4498q.f22120c = c8805x0;
                                c8756h2.m17969a(c4498q);
                                i11 = i15 + 1;
                                url = url2;
                                ocspExtensions2 = list;
                            }
                            URL url3 = url;
                            if (c8756h2.f36649b != 0) {
                                C8737a1 c8737a1 = new C8737a1(c8756h);
                                c8737a1.f36616c = -1;
                                C8737a1 c8737a2 = new C8737a1(c8756h2);
                                c8737a2.f36616c = -1;
                                c12186l = new C12186l(c8737a1, C4499r.m11919s(c8737a2));
                            } else {
                                C8737a1 c8737a3 = new C8737a1(c8756h);
                                c8737a3.f36616c = -1;
                                c12186l = new C12186l(c8737a3, null);
                            }
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                C8756h c8756h3 = new C8756h(2);
                                c8756h3.m17969a(c12186l);
                                C8737a1 c8737a4 = new C8737a1(c8756h3);
                                c8737a4.f36616c = -1;
                                c8737a4.mo17940r(new C7783n(byteArrayOutputStream), true);
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                HttpURLConnection httpURLConnection = (HttpURLConnection) url3.openConnection();
                                httpURLConnection.setConnectTimeout(15000);
                                httpURLConnection.setReadTimeout(15000);
                                httpURLConnection.setDoOutput(true);
                                httpURLConnection.setDoInput(true);
                                httpURLConnection.setRequestMethod("POST");
                                httpURLConnection.setRequestProperty("Content-type", "application/ocsp-request");
                                httpURLConnection.setRequestProperty("Content-length", String.valueOf(byteArray.length));
                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                outputStream.write(byteArray);
                                outputStream.flush();
                                InputStream inputStream = httpURLConnection.getInputStream();
                                contentLength = httpURLConnection.getContentLength();
                                if (contentLength < 0) {
                                    contentLength = SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
                                }
                                c12179eM21701q = C12179e.m21701q(AbstractC10256s6.m19525b(inputStream, contentLength));
                                if (c12179eM21701q.f46133a.f46135a.m17975D() == 0) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("OCSP responder failed: ");
                                    C8759i c8759i = c12179eM21701q.f46133a.f46135a;
                                    c8759i.getClass();
                                    sb2.append(new BigInteger(c8759i.f36657a));
                                    throw new CertPathValidatorException(sb2.toString(), null, (CertPath) c7965d3.f33828d, c7965d3.f33825a);
                                }
                                c12182hM21702q = C12182h.m21702q(c12179eM21701q.f46134b);
                                if (c12182hM21702q.f46137a.m18033x(InterfaceC12178d.f46131a)) {
                                    c12175aM21699q = C12175a.m21699q(c12182hM21702q.f46138b.f36714a);
                                    if (m16979h(c12175aM21699q, c7965d3, bArrM2647h, ocspResponderCert, interfaceC3822b) && OcspCache.m16958a(c12175aM21699q, c7965d3.m17033b(), c12176bM16980b)) {
                                        map = OcspCache.f33756a;
                                        weakReference = (WeakReference) map.get(ocspResponder);
                                        if (weakReference != null) {
                                            map3 = (Map) weakReference.get();
                                        }
                                        if (map3 != null) {
                                            map3.put(c12176bM16980b, c12179eM21701q);
                                        } else {
                                            HashMap map4 = new HashMap();
                                            map4.put(c12176bM16980b, c12179eM21701q);
                                            map.put(ocspResponder, new WeakReference(map4));
                                        }
                                    }
                                }
                                throw new CertPathValidatorException("OCSP response failed to validate", null, (CertPath) c7965d3.f33828d, c7965d3.f33825a);
                            } catch (IOException e11) {
                                throw new CertPathValidatorException("configuration error: " + e11.getMessage(), e11, (CertPath) c7965d3.f33828d, c7965d3.f33825a);
                            }
                        } catch (MalformedURLException e12) {
                            throw new CertPathValidatorException("configuration error: " + e12.getMessage(), e12, (CertPath) c7965d3.f33828d, c7965d3.f33825a);
                        }
                    }
                    if (!OcspCache.m16958a(C12175a.m21699q(AbstractC8786r.m18027B(c12179eM21701q.f46134b.f46138b).f36714a), c7965d3.m17033b(), c12176bM16980b)) {
                        map3.remove(c12176bM16980b);
                        url = ocspResponder.toURL();
                        c8756h = new C8756h();
                        C4479g c4479g2 = new C4479g();
                        c4479g2.f22025b = c12176bM16980b;
                        c8756h.m17969a(c4479g2);
                        c8756h2 = new C8756h();
                        bArrM2647h = null;
                        i11 = 0;
                        while (i11 != ocspExtensions2.size()) {
                            Extension extension3 = ocspExtensions2.get(i11);
                            URL url4 = url;
                            c8783q = new C8783q(extension3.getId());
                            List<Extension> list2 = ocspExtensions2;
                            value = extension3.getValue();
                            C8805x0 c8805x1 = new C8805x0(value);
                            if (InterfaceC12178d.f46132b.m18033x(c8783q)) {
                                bArrM2647h = AbstractC1064d.m2647h(value);
                            }
                            int i16 = i11;
                            boolean zIsCritical2 = extension3.isCritical();
                            C4498q c4498q2 = new C4498q();
                            c4498q2.f22118a = c8783q;
                            c4498q2.f22119b = zIsCritical2;
                            c4498q2.f22120c = c8805x1;
                            c8756h2.m17969a(c4498q2);
                            i11 = i16 + 1;
                            url = url4;
                            ocspExtensions2 = list2;
                        }
                        URL url5 = url;
                        if (c8756h2.f36649b != 0) {
                            C8737a1 c8737a5 = new C8737a1(c8756h);
                            c8737a5.f36616c = -1;
                            C8737a1 c8737a6 = new C8737a1(c8756h2);
                            c8737a6.f36616c = -1;
                            c12186l = new C12186l(c8737a5, C4499r.m11919s(c8737a6));
                        } else {
                            C8737a1 c8737a7 = new C8737a1(c8756h);
                            c8737a7.f36616c = -1;
                            c12186l = new C12186l(c8737a7, null);
                        }
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        C8756h c8756h4 = new C8756h(2);
                        c8756h4.m17969a(c12186l);
                        C8737a1 c8737a8 = new C8737a1(c8756h4);
                        c8737a8.f36616c = -1;
                        c8737a8.mo17940r(new C7783n(byteArrayOutputStream2), true);
                        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) url5.openConnection();
                        httpURLConnection2.setConnectTimeout(15000);
                        httpURLConnection2.setReadTimeout(15000);
                        httpURLConnection2.setDoOutput(true);
                        httpURLConnection2.setDoInput(true);
                        httpURLConnection2.setRequestMethod("POST");
                        httpURLConnection2.setRequestProperty("Content-type", "application/ocsp-request");
                        httpURLConnection2.setRequestProperty("Content-length", String.valueOf(byteArray2.length));
                        OutputStream outputStream2 = httpURLConnection2.getOutputStream();
                        outputStream2.write(byteArray2);
                        outputStream2.flush();
                        InputStream inputStream2 = httpURLConnection2.getInputStream();
                        contentLength = httpURLConnection2.getContentLength();
                        if (contentLength < 0) {
                            contentLength = SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
                        }
                        c12179eM21701q = C12179e.m21701q(AbstractC10256s6.m19525b(inputStream2, contentLength));
                        if (c12179eM21701q.f46133a.f46135a.m17975D() == 0) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("OCSP responder failed: ");
                            C8759i c8759i2 = c12179eM21701q.f46133a.f46135a;
                            c8759i2.getClass();
                            sb3.append(new BigInteger(c8759i2.f36657a));
                            throw new CertPathValidatorException(sb3.toString(), null, (CertPath) c7965d3.f33828d, c7965d3.f33825a);
                        }
                        c12182hM21702q = C12182h.m21702q(c12179eM21701q.f46134b);
                        if (c12182hM21702q.f46137a.m18033x(InterfaceC12178d.f46131a)) {
                            c12175aM21699q = C12175a.m21699q(c12182hM21702q.f46138b.f36714a);
                            if (m16979h(c12175aM21699q, c7965d3, bArrM2647h, ocspResponderCert, interfaceC3822b)) {
                                map = OcspCache.f33756a;
                                weakReference = (WeakReference) map.get(ocspResponder);
                                if (weakReference != null) {
                                    map3 = (Map) weakReference.get();
                                }
                                if (map3 != null) {
                                    map3.put(c12176bM16980b, c12179eM21701q);
                                } else {
                                    HashMap map5 = new HashMap();
                                    map5.put(c12176bM16980b, c12179eM21701q);
                                    map.put(ocspResponder, new WeakReference(map5));
                                }
                            }
                        }
                        throw new CertPathValidatorException("OCSP response failed to validate", null, (CertPath) c7965d3.f33828d, c7965d3.f33825a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            try {
                ocspResponses.put(x509Certificate, c12179eM21701q.getEncoded());
                bArr = null;
                z9 = true;
            } catch (IOException e13) {
                C7965d c7965d4 = this.f33781c;
                throw new CertPathValidatorException("unable to encode OCSP response", e13, (CertPath) c7965d4.f33828d, c7965d4.f33825a);
            }
        }
        if (ocspResponses.isEmpty()) {
            C7965d c7965d5 = this.f33781c;
            throw new RecoverableCertPathValidatorException("no OCSP response found for any certificate", null, (CertPath) c7965d5.f33828d, c7965d5.f33825a);
        }
        C12179e c12179eM21701q2 = C12179e.m21701q(ocspResponses.get(x509Certificate));
        C8768l c8768l = new C8768l(x509Certificate.getSerialNumber());
        if (c12179eM21701q2 == null) {
            C7965d c7965d6 = this.f33781c;
            throw new RecoverableCertPathValidatorException("no OCSP response found for certificate", null, (CertPath) c7965d6.f33828d, c7965d6.f33825a);
        }
        if (c12179eM21701q2.f46133a.f46135a.m17975D() != 0) {
            StringBuilder sb4 = new StringBuilder("OCSP response failed: ");
            C8759i c8759i3 = c12179eM21701q2.f46133a.f46135a;
            c8759i3.getClass();
            sb4.append(new BigInteger(c8759i3.f36657a));
            String string = sb4.toString();
            C7965d c7965d7 = this.f33781c;
            throw new CertPathValidatorException(string, null, (CertPath) c7965d7.f33828d, c7965d7.f33825a);
        }
        C12182h c12182hM21702q2 = C12182h.m21702q(c12179eM21701q2.f46134b);
        if (c12182hM21702q2.f46137a.m18033x(InterfaceC12178d.f46131a)) {
            try {
                C12175a c12175aM21699q2 = C12175a.m21699q(c12182hM21702q2.f46138b.f36714a);
                if (!z9 && !m16979h(c12175aM21699q2, this.f33781c, bArr, this.f33779a.getOcspResponderCert(), this.f33780b)) {
                    C7965d c7965d8 = this.f33781c;
                    throw new CertPathValidatorException("OCSP response failed to validate", null, (CertPath) c7965d8.f33828d, c7965d8.f33825a);
                }
                AbstractC8801w abstractC8801w = C12183i.m21703q(c12175aM21699q2.f46121a).f46144e;
                C12176b c12176bM16980b2 = null;
                for (int i17 = 0; i17 != abstractC8801w.size(); i17++) {
                    C12185k c12185kM21705q = C12185k.m21705q(abstractC8801w.mo18042F(i17));
                    if (c8768l.m18033x(c12185kM21705q.f46148a.f46128d)) {
                        C8762j c8762j = c12185kM21705q.f46151d;
                        if (c8762j != null && this.f33781c.m17033b().after(c8762j.m17981E())) {
                            throw new C4534b("OCSP response expired");
                        }
                        if (c12176bM16980b2 == null || !m16977f(c12176bM16980b2.f46125a, c12185kM21705q.f46148a.f46125a)) {
                            c12176bM16980b2 = m16980b(c12185kM21705q.f46148a.f46125a, m16981c(), c8768l);
                        }
                        if (c12176bM16980b2.equals(c12185kM21705q.f46148a)) {
                            C12177c c12177c = c12185kM21705q.f46149b;
                            int i18 = c12177c.f46129a;
                            if (i18 == 0) {
                                return;
                            }
                            if (i18 != 1) {
                                C7965d c7965d9 = this.f33781c;
                                throw new CertPathValidatorException("certificate revoked, details unknown", null, (CertPath) c7965d9.f33828d, c7965d9.f33825a);
                            }
                            C12184j c12184jM21704q = C12184j.m21704q(c12177c.f46130b);
                            String str2 = "certificate revoked, reason=(" + c12184jM21704q.f46147b + "), date=" + c12184jM21704q.f46146a.m17981E();
                            C7965d c7965d10 = this.f33781c;
                            throw new CertPathValidatorException(str2, null, (CertPath) c7965d10.f33828d, c7965d10.f33825a);
                        }
                    }
                }
                C7965d c7965d11 = this.f33781c;
                throw new RecoverableCertPathValidatorException("no OCSP response found for certificate", null, (CertPath) c7965d11.f33828d, c7965d11.f33825a);
            } catch (CertPathValidatorException e14) {
                throw e14;
            } catch (Exception e15) {
                C7965d c7965d12 = this.f33781c;
                throw new CertPathValidatorException("unable to process OCSP response", e15, (CertPath) c7965d12.f33828d, c7965d12.f33825a);
            }
        }
    }
}
