package org.bouncycastle.jce.provider;

import ac.C0222h;
import b50.AbstractC1068h;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import d00.C3685a;
import d00.C3687c;
import d00.C3688d;
import d20.InterfaceC3822b;
import e00.C4163b;
import e00.C4164c;
import f00.C4470b0;
import f00.C4472c0;
import f00.C4473d;
import f00.C4475e;
import f00.C4476e0;
import f00.C4477f;
import f00.C4491m;
import f00.C4493n;
import f00.C4498q;
import f00.C4500s;
import f00.C4501t;
import f00.C4502u;
import f00.C4503v;
import f00.C4506y;
import f00.C4507z;
import f20.C4534b;
import java.io.IOException;
import java.net.URI;
import java.security.AccessControlException;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CRLSelector;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXParameters;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import n00.C7437b;
import org.bouncycastle.jcajce.provider.symmetric.util.ClassUtil;
import org.tensorflow.lite.C7965d;
import p192hc.C5395b;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8804x;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p410qz.InterfaceC8806y;
import p545x9.AbstractC11757i7;
import q00.AbstractC8471a;
import y10.C12237j;
import y10.C12240m;
import y10.C12241n;
import y10.C12242o;
import y10.InterfaceC12235h;
import y10.InterfaceC12238k;

/* JADX INFO: loaded from: classes2.dex */
class RFC3280CertPathUtilities {

    /* JADX INFO: renamed from: a */
    public static final Class f33786a = ClassUtil.m16901a("java.security.cert.PKIXRevocationChecker", RFC3280CertPathUtilities.class);

    /* JADX INFO: renamed from: b */
    public static final String f33787b = C4498q.f22101V1.m18019E();

    /* JADX INFO: renamed from: c */
    public static final String f33788c = C4498q.f22108h2.m18019E();

    /* JADX INFO: renamed from: d */
    public static final String f33789d = C4498q.f22113m2.m18019E();

    /* JADX INFO: renamed from: e */
    public static final String f33790e = C4498q.f22100Q.m18019E();

    /* JADX INFO: renamed from: f */
    public static final String f33791f;

    /* JADX INFO: renamed from: g */
    public static final String f33792g;

    /* JADX INFO: renamed from: h */
    public static final String f33793h;

    /* JADX INFO: renamed from: i */
    public static final String f33794i;

    /* JADX INFO: renamed from: j */
    public static final String f33795j;

    /* JADX INFO: renamed from: k */
    public static final String f33796k;

    /* JADX INFO: renamed from: l */
    public static final String f33797l;

    /* JADX INFO: renamed from: m */
    public static final ThreadLocal f33798m;

    /* JADX INFO: renamed from: n */
    public static final String[] f33799n;

    static {
        C4498q.f22112l2.m18019E();
        f33791f = C4498q.f22099M.m18019E();
        f33792g = C4498q.f22110j2.m18019E();
        f33793h = C4498q.f22117s.m18019E();
        f33794i = C4498q.f22104Z.m18019E();
        f33795j = C4498q.f22106e.m18019E();
        f33796k = C4498q.f22103Y.m18019E();
        C4498q.f22109i2.m18019E();
        f33797l = C4498q.f22105d.m18019E();
        C4498q.f22097H.m18019E();
        C4498q.f22098L.m18019E();
        f33798m = new ThreadLocal();
        f33799n = new String[]{"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", ModelDownloader.MODEL_FEATURE_UNKNOWN, "removeFromCRL", "privilegeWithdrawn", "aACompromise"};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v24, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: a */
    public static void m16982a(C7965d c7965d, C4491m c4491m, C12242o c12242o, Date date, Date date2, X509Certificate x509Certificate, X509Certificate x509Certificate2, PublicKey publicKey, CertStatus certStatus, ReasonsMask reasonsMask, List list, InterfaceC3822b interfaceC3822b) throws AnnotatedException, RecoverableCertPathValidatorException {
        Iterator it;
        int size;
        C12242o c12242o2 = c12242o;
        Exception exc = null;
        if (date2.getTime() > date.getTime()) {
            throw new AnnotatedException(null, "Validation time is in future.");
        }
        String str = CertPathValidatorUtilities.f33744a;
        PKIXParameters pKIXParameters = c12242o2.f46436a;
        X509CRLSelector x509CRLSelector = new X509CRLSelector();
        try {
            HashSet hashSet = new HashSet();
            hashSet.add(PrincipalUtils.m16969a(x509Certificate));
            CertPathValidatorUtilities.m16946i(c4491m, hashSet, x509CRLSelector);
            x509CRLSelector.setCertificateChecking(x509Certificate);
            C7437b c7437b = new C7437b();
            c7437b.f31125a = false;
            c7437b.f31126b = false;
            c7437b.f31129e = null;
            c7437b.f31130f = null;
            c7437b.f31127c = false;
            c7437b.f31128d = (CRLSelector) x509CRLSelector.clone();
            c7437b.f31126b = true;
            C12237j c12237j = new C12237j(c7437b);
            List list2 = c12242o2.f46442s;
            List<CertStore> certStores = pKIXParameters.getCertStores();
            HashSet<X509CRL> hashSet2 = new HashSet();
            try {
                PKIXCRLUtil.m16960a(hashSet2, c12237j, list2);
                PKIXCRLUtil.m16960a(hashSet2, c12237j, certStores);
                HashSet hashSet3 = new HashSet();
                for (X509CRL x509crl : hashSet2) {
                    Date nextUpdate = x509crl.getNextUpdate();
                    if (nextUpdate == null || nextUpdate.after(date2)) {
                        CRLSelector cRLSelector = c12237j.f46422a;
                        X509Certificate certificateChecking = cRLSelector instanceof X509CRLSelector ? ((X509CRLSelector) cRLSelector).getCertificateChecking() : null;
                        if (certificateChecking == null || x509crl.getThisUpdate().before(certificateChecking.getNotAfter())) {
                            hashSet3.add(x509crl);
                        }
                    }
                }
                if (hashSet3.isEmpty()) {
                    StringBuilder sbM8501r = AbstractC2834b.m8501r("No CRLs found for issuer \"", C4164c.f21253e.mo11567c(PrincipalUtils.m16971c(x509Certificate)), "\"");
                    ?? arrayList = Collections.EMPTY_LIST;
                    try {
                        AbstractC8792t abstractC8792tM16948k = CertPathValidatorUtilities.m16948k(x509Certificate, CertPathValidatorUtilities.f33746c);
                        if (abstractC8792tM16948k != null) {
                            arrayList = new ArrayList();
                            try {
                                for (C4491m c4491m2 : C4477f.m11893r(abstractC8792tM16948k).m11894q()) {
                                    C4493n c4493n = c4491m2.f22065a;
                                    if (c4493n != null && c4493n.f22071b == 0) {
                                        for (C4500s c4500s : C4501t.m11922q(c4493n.f22070a).m11923r()) {
                                            if (c4500s.f22124b == 6) {
                                                try {
                                                    arrayList.add(new URI(((InterfaceC8806y) c4500s.f22123a).mo10909h()));
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception unused2) {
                            }
                        }
                    } catch (AnnotatedException unused3) {
                        arrayList = Collections.EMPTY_LIST;
                    }
                    if (!arrayList.isEmpty()) {
                        sbM8501r.append(". CRL Distribution Points listed by the certificate: ");
                        for (int i11 = 0; i11 < arrayList.size(); i11++) {
                            if (i11 > 0) {
                                sbM8501r.append(ArcCommonLog.TAG_COMMA);
                            }
                            sbM8501r.append(arrayList.get(i11));
                        }
                    }
                    sbM8501r.append(". Searched ");
                    sbM8501r.append(list2.size());
                    sbM8501r.append(" PKIXCRLStore(s) and ");
                    sbM8501r.append(pKIXParameters.getCertStores().size());
                    sbM8501r.append(" CertStore(s)");
                    sbM8501r.append(AbstractC1068h.m2669c("org.bouncycastle.x509.enableCRLDP") ? ". -Dorg.bouncycastle.x509.enableCRLDP is set, so the validator attempted to download CRLs over the network but did not find a usable CRL (per-URI fetch failures, if any, would have been reported earlier in the cause chain)" : ". Bouncy Castle does not fetch CRLs over the network by default; set -Dorg.bouncycastle.x509.enableCRLDP=true to enable, or pre-populate a CertStore / PKIXCRLStore on the PKIXParameters");
                    throw new RecoverableCertPathValidatorException(sbM8501r.toString(), null, (CertPath) c7965d.f33828d, c7965d.f33825a);
                }
                Iterator it2 = hashSet3.iterator();
                AnnotatedException annotatedException = null;
                boolean z9 = false;
                while (it2.hasNext() && certStatus.f33748a == 11 && !reasonsMask.m17008a()) {
                    try {
                        X509CRL x509crl2 = (X509CRL) it2.next();
                        if (x509crl2.hasUnsupportedCriticalExtension()) {
                            throw new AnnotatedException(null, "CRL contains unsupported critical extensions.");
                        }
                        Set<String> criticalExtensionOIDs = x509crl2.getCriticalExtensionOIDs();
                        if (criticalExtensionOIDs != null && (size = criticalExtensionOIDs.size()) > 0) {
                            if (criticalExtensionOIDs.contains(CertPathValidatorUtilities.f33744a)) {
                                size--;
                            }
                            if (criticalExtensionOIDs.contains(CertPathValidatorUtilities.f33745b)) {
                                size--;
                            }
                            if (size > 0) {
                                throw new AnnotatedException(exc, "CRL contains unsupported critical extensions.");
                            }
                        }
                        ReasonsMask reasonsMaskM16999r = m16999r(x509crl2, c4491m);
                        int i12 = reasonsMaskM16999r.f33801a;
                        if ((i12 | (reasonsMask.f33801a ^ i12)) != 0) {
                            it = it2;
                            try {
                                Iterator it3 = m17000s(x509crl2, x509Certificate2, publicKey, c12242o2, list, interfaceC3822b).iterator();
                                Exception e2 = null;
                                while (true) {
                                    if (!it3.hasNext()) {
                                        throw new AnnotatedException(e2, "Cannot verify CRL.");
                                    }
                                    try {
                                        x509crl2.verify((PublicKey) it3.next());
                                        if (x509Certificate.getNotAfter().getTime() < x509crl2.getThisUpdate().getTime()) {
                                            throw new AnnotatedException(null, "No valid CRL for current time found.");
                                        }
                                        m16997p(c4491m, x509Certificate, x509crl2);
                                        m16998q(c4491m, x509Certificate, x509crl2);
                                        if (certStatus.f33748a == 11) {
                                            CertPathValidatorUtilities.m16947j(date2, x509crl2, x509Certificate, certStatus);
                                        }
                                        if (certStatus.f33748a == 8) {
                                            certStatus.f33748a = 11;
                                        }
                                        reasonsMask.f33801a |= reasonsMaskM16999r.f33801a;
                                        it2 = it;
                                        c12242o2 = c12242o;
                                        exc = null;
                                        z9 = true;
                                        break;
                                    } catch (Exception e11) {
                                        e2 = e11;
                                    }
                                }
                            } catch (AnnotatedException e12) {
                                e = e12;
                                annotatedException = e;
                                it2 = it;
                                c12242o2 = c12242o;
                                exc = null;
                            }
                        } else {
                            continue;
                        }
                    } catch (AnnotatedException e13) {
                        e = e13;
                        it = it2;
                    }
                    annotatedException = e;
                    it2 = it;
                    c12242o2 = c12242o;
                    exc = null;
                }
                if (!z9) {
                    throw annotatedException;
                }
            } catch (AnnotatedException e14) {
                throw new AnnotatedException(e14, "Exception obtaining complete CRLs.");
            }
        } catch (AnnotatedException e15) {
            throw new AnnotatedException(e15, "Could not get issuer information from distribution point.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX INFO: renamed from: b */
    public static void m16983b(C7965d c7965d, C12242o c12242o, Date date, Date date2, X509Certificate x509Certificate, X509Certificate x509Certificate2, PublicKey publicKey, List list, InterfaceC3822b interfaceC3822b) throws AnnotatedException, RecoverableCertPathValidatorException {
        AnnotatedException e2;
        boolean z9;
        CertStatus certStatus;
        int i11;
        C4491m[] c4491mArr;
        List list2;
        ReasonsMask reasonsMask;
        ReasonsMask reasonsMask2;
        ReasonsMask reasonsMask3;
        ?? r13;
        List list3;
        ?? r14;
        ?? r15;
        try {
            X509Certificate x509Certificate3 = x509Certificate;
            C4477f c4477fM11893r = C4477f.m11893r(CertPathValidatorUtilities.m16948k(x509Certificate3, f33794i));
            Date date3 = date2;
            try {
                List listM16944g = CertPathValidatorUtilities.m16944g(c4477fM11893r, c12242o, date3, interfaceC3822b);
                C5395b c5395b = new C5395b(c12242o);
                Iterator it = listM16944g.iterator();
                while (it.hasNext()) {
                    c5395b.f25014b.add((InterfaceC12235h) it.next());
                }
                C12242o c12242o2 = new C12242o(c5395b);
                CertStatus certStatus2 = new CertStatus();
                certStatus2.f33748a = 11;
                certStatus2.f33749b = null;
                int i12 = 0;
                ReasonsMask reasonsMask4 = new ReasonsMask(0);
                boolean z11 = true;
                if (c4477fM11893r != null) {
                    try {
                        C4491m[] c4491mArrM11894q = c4477fM11893r.m11894q();
                        e2 = null;
                        z9 = false;
                        ReasonsMask reasonsMask5 = reasonsMask4;
                        while (i12 < c4491mArrM11894q.length && certStatus2.f33748a == 11 && !reasonsMask5.m17008a()) {
                            C4491m[] c4491mArr2 = c4491mArrM11894q;
                            try {
                                list2 = list;
                                i11 = i12;
                                c4491mArr = c4491mArr2;
                                reasonsMask = reasonsMask5;
                                try {
                                    m16982a(c7965d, c4491mArr2[i12], c12242o2, date, date3, x509Certificate3, x509Certificate2, publicKey, certStatus2, reasonsMask, list2, interfaceC3822b);
                                    reasonsMask2 = reasonsMask;
                                    z9 = true;
                                } catch (AnnotatedException e11) {
                                    e2 = e11;
                                    reasonsMask2 = reasonsMask;
                                    reasonsMask = reasonsMask;
                                    list2 = list2;
                                }
                            } catch (AnnotatedException e12) {
                                e2 = e12;
                                i11 = i12;
                                c4491mArr = c4491mArr2;
                                reasonsMask2 = reasonsMask5;
                                reasonsMask = reasonsMask;
                                list2 = list2;
                            }
                            i12 = i11 + 1;
                            date3 = date2;
                            certStatus2 = certStatus2;
                            c4491mArrM11894q = c4491mArr;
                            x509Certificate3 = x509Certificate;
                            reasonsMask5 = reasonsMask2;
                        }
                        certStatus = certStatus2;
                        reasonsMask3 = reasonsMask5;
                    } catch (Exception e13) {
                        throw new AnnotatedException(e13, "Distribution points could not be read.");
                    }
                } else {
                    certStatus = certStatus2;
                    e2 = null;
                    z9 = false;
                    reasonsMask3 = reasonsMask4;
                }
                if (certStatus.f33748a != 11 || reasonsMask3.m17008a()) {
                    r13 = 11;
                    list3 = null;
                    z11 = z9;
                    r15 = r13;
                    r14 = list3;
                } else {
                    try {
                        try {
                            try {
                                C4493n c4493n = new C4493n(new C4501t(new C4500s(4, PrincipalUtils.m16971c(x509Certificate))));
                                C4491m c4491m = new C4491m();
                                c4491m.f22065a = c4493n;
                                c4491m.f22066b = null;
                                c4491m.f22067c = null;
                                r15 = 11;
                                r14 = 0;
                                m16982a(c7965d, c4491m, c12242o, date, date2, x509Certificate, x509Certificate2, publicKey, certStatus, reasonsMask3, list, interfaceC3822b);
                            } catch (RuntimeException e14) {
                                throw new AnnotatedException(e14, "Issuer from certificate for CRL could not be reencoded.");
                            }
                        } catch (AnnotatedException e15) {
                            e2 = e15;
                            r13 = reasonsMask;
                            list3 = list2;
                            z11 = z9;
                            r15 = r13;
                            r14 = list3;
                        }
                    } catch (AnnotatedException e16) {
                        e2 = e16;
                        r13 = 11;
                        list3 = null;
                        z11 = z9;
                        r15 = r13;
                        r14 = list3;
                    }
                }
                if (!z11) {
                    if (e2 == null) {
                        throw new AnnotatedException(e2, "No valid CRL found.");
                    }
                    throw e2;
                }
                if (certStatus.f33748a == r15) {
                    if (!reasonsMask3.m17008a() && certStatus.f33748a == r15) {
                        certStatus.f33748a = 12;
                    }
                    if (certStatus.f33748a == 12) {
                        throw new AnnotatedException(r14, "Certificate status could not be determined.");
                    }
                    return;
                }
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                StringBuilder sbM8500q = AbstractC2834b.m8500q("Certificate revocation after " + simpleDateFormat.format(certStatus.f33749b), ", reason: ");
                sbM8500q.append(f33799n[certStatus.f33748a]);
                throw new AnnotatedException(r14, sbM8500q.toString());
            } catch (AnnotatedException e17) {
                throw new AnnotatedException(e17, "No additional CRL locations could be decoded from CRL distribution point extension.");
            }
        } catch (Exception e18) {
            throw new AnnotatedException(e18, "CRL distribution point extension could not be read.");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m16984c(X509Certificate x509Certificate) {
        ThreadLocal threadLocal = f33798m;
        Set set = (Set) threadLocal.get();
        if (set != null) {
            set.remove(x509Certificate);
            if (set.isEmpty()) {
                threadLocal.remove();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m16985d(HashSet hashSet) {
        ArrayList arrayList = new ArrayList(hashSet);
        Collections.sort(arrayList);
        StringBuilder sb2 = new StringBuilder("Certificate has unsupported critical extension: [");
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb2.append((String) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e */
    public static PKIXPolicyNode m16986e(CertPath certPath, int i11, List[] listArr, PKIXPolicyNode pKIXPolicyNode, int i12) throws CertPathValidatorException {
        HashSet hashSetM16950m;
        PKIXPolicyNode pKIXPolicyNode2;
        String str = f33787b;
        List<? extends Certificate> certificates = certPath.getCertificates();
        X509Certificate x509Certificate = (X509Certificate) certificates.get(i11);
        int size = certificates.size() - i11;
        try {
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(CertPathValidatorUtilities.m16948k(x509Certificate, f33788c));
            if (abstractC8801wM18046D == null) {
                return pKIXPolicyNode;
            }
            HashMap map = new HashMap();
            for (int i13 = 0; i13 < abstractC8801wM18046D.size(); i13++) {
                AbstractC8801w abstractC8801w = (AbstractC8801w) abstractC8801wM18046D.mo18042F(i13);
                String strM18019E = ((C8783q) abstractC8801w.mo18042F(0)).m18019E();
                String strM18019E2 = ((C8783q) abstractC8801w.mo18042F(1)).m18019E();
                HashSet hashSet = (HashSet) map.get(strM18019E);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(strM18019E, hashSet);
                }
                hashSet.add(strM18019E2);
            }
            PKIXPolicyNode pKIXPolicyNodeM16953p = pKIXPolicyNode;
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                HashSet hashSet2 = (HashSet) entry.getValue();
                if (i12 <= 0) {
                    List list = listArr[size];
                    int size2 = list.size();
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        PKIXPolicyNode pKIXPolicyNode3 = (PKIXPolicyNode) list.get(size2);
                        if (pKIXPolicyNode3.f33773f.equals(str2)) {
                            ((PKIXPolicyNode) pKIXPolicyNode3.f33771d).f33768a.remove(pKIXPolicyNode3);
                            list.remove(size2);
                        }
                    }
                    pKIXPolicyNodeM16953p = CertPathValidatorUtilities.m16953p(pKIXPolicyNodeM16953p, listArr, size);
                } else {
                    PKIXPolicyNode pKIXPolicyNodeM16942e = CertPathValidatorUtilities.m16942e(listArr[size].iterator(), str2);
                    if (pKIXPolicyNodeM16942e != null) {
                        pKIXPolicyNodeM16942e.f33770c = hashSet2;
                    } else {
                        PKIXPolicyNode pKIXPolicyNodeM16942e2 = CertPathValidatorUtilities.m16942e(listArr[size].iterator(), "2.5.29.32.0");
                        if (pKIXPolicyNodeM16942e2 != null) {
                            try {
                                Enumeration enumerationMo18043G = AbstractC8801w.m18046D(CertPathValidatorUtilities.m16948k(x509Certificate, str)).mo18043G();
                                while (true) {
                                    if (!enumerationMo18043G.hasMoreElements()) {
                                        hashSetM16950m = null;
                                        break;
                                    }
                                    try {
                                        C4472c0 c4472c0M11889q = C4472c0.m11889q(enumerationMo18043G.nextElement());
                                        if ("2.5.29.32.0".equals(c4472c0M11889q.f22011a.m18019E())) {
                                            try {
                                                hashSetM16950m = CertPathValidatorUtilities.m16950m(c4472c0M11889q.f22012b);
                                                break;
                                            } catch (CertPathValidatorException e2) {
                                                throw new C4534b("Policy qualifier info set could not be decoded.", e2, certPath, i11);
                                            }
                                        }
                                    } catch (Exception e11) {
                                        throw new CertPathValidatorException("Policy information could not be decoded.", e11, certPath, i11);
                                    }
                                }
                                Set<String> criticalExtensionOIDs = x509Certificate.getCriticalExtensionOIDs();
                                boolean z9 = criticalExtensionOIDs != null && criticalExtensionOIDs.contains(str);
                                PKIXPolicyNode pKIXPolicyNode4 = (PKIXPolicyNode) pKIXPolicyNodeM16942e2.f33771d;
                                if ("2.5.29.32.0".equals(pKIXPolicyNode4.f33773f)) {
                                    pKIXPolicyNode2 = pKIXPolicyNodeM16953p;
                                    PKIXPolicyNode pKIXPolicyNode5 = new PKIXPolicyNode(new ArrayList(), size, hashSet2, pKIXPolicyNode4, hashSetM16950m, str2, z9);
                                    pKIXPolicyNode4.f33768a.add(pKIXPolicyNode5);
                                    pKIXPolicyNode5.f33771d = pKIXPolicyNode4;
                                    listArr[size].add(pKIXPolicyNode5);
                                }
                            } catch (AnnotatedException e12) {
                                throw new C4534b("Certificate policies extension could not be decoded.", e12, certPath, i11);
                            }
                        }
                        pKIXPolicyNodeM16953p = pKIXPolicyNode2;
                    }
                    pKIXPolicyNode2 = pKIXPolicyNodeM16953p;
                    pKIXPolicyNodeM16953p = pKIXPolicyNode2;
                }
            }
            return pKIXPolicyNodeM16953p;
        } catch (AnnotatedException e13) {
            throw new C4534b("Policy mappings extension could not be decoded.", e13, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m16987f(CertPath certPath, int i11) throws CertPathValidatorException {
        try {
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(CertPathValidatorUtilities.m16948k((X509Certificate) certPath.getCertificates().get(i11), f33788c));
            if (abstractC8801wM18046D != null) {
                for (int i12 = 0; i12 < abstractC8801wM18046D.size(); i12++) {
                    try {
                        AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(abstractC8801wM18046D.mo18042F(i12));
                        C8783q c8783qM18012F = C8783q.m18012F(abstractC8801wM18046D2.mo18042F(0));
                        C8783q c8783qM18012F2 = C8783q.m18012F(abstractC8801wM18046D2.mo18042F(1));
                        if ("2.5.29.32.0".equals(c8783qM18012F.m18019E())) {
                            throw new CertPathValidatorException("IssuerDomainPolicy is anyPolicy", null, certPath, i11);
                        }
                        if ("2.5.29.32.0".equals(c8783qM18012F2.m18019E())) {
                            throw new CertPathValidatorException("SubjectDomainPolicy is anyPolicy", null, certPath, i11);
                        }
                    } catch (Exception e2) {
                        throw new C4534b("Policy mappings extension contents could not be decoded.", e2, certPath, i11);
                    }
                }
            }
        } catch (AnnotatedException e11) {
            throw new C4534b("Policy mappings extension could not be decoded.", e11, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m16988g(CertPath certPath, int i11, PKIXNameConstraintValidator pKIXNameConstraintValidator) throws C4534b {
        C4502u[] c4502uArr;
        try {
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(CertPathValidatorUtilities.m16948k((X509Certificate) certPath.getCertificates().get(i11), f33796k));
            C4502u[] c4502uArr2 = null;
            C4507z c4507zM11927r = abstractC8801wM18046D != null ? C4507z.m11927r(abstractC8801wM18046D) : null;
            if (c4507zM11927r == null) {
                return;
            }
            C4502u[] c4502uArr3 = c4507zM11927r.f22141a;
            if (c4502uArr3 != null) {
                int length = c4502uArr3.length;
                c4502uArr = new C4502u[length];
                System.arraycopy(c4502uArr3, 0, c4502uArr, 0, length);
            } else {
                c4502uArr = null;
            }
            if (c4502uArr != null) {
                try {
                    pKIXNameConstraintValidator.m16966b(c4502uArr);
                } catch (Exception e2) {
                    throw new C4534b("Permitted subtrees could not be built from name constraints extension.", e2, certPath, i11);
                }
            }
            C4502u[] c4502uArr4 = c4507zM11927r.f22142b;
            if (c4502uArr4 != null) {
                int length2 = c4502uArr4.length;
                C4502u[] c4502uArr5 = new C4502u[length2];
                System.arraycopy(c4502uArr4, 0, c4502uArr5, 0, length2);
                c4502uArr2 = c4502uArr5;
            }
            if (c4502uArr2 != null) {
                for (int i12 = 0; i12 != c4502uArr2.length; i12++) {
                    try {
                        pKIXNameConstraintValidator.m16965a(c4502uArr2[i12]);
                    } catch (Exception e11) {
                        throw new C4534b("Excluded subtrees could not be built from name constraints extension.", e11, certPath, i11);
                    }
                }
            }
        } catch (Exception e12) {
            throw new C4534b("Name constraints extension could not be decoded.", e12, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m16989h(CertPath certPath, int i11, int i12) throws C4534b {
        try {
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(CertPathValidatorUtilities.m16948k((X509Certificate) certPath.getCertificates().get(i11), f33792g));
            if (abstractC8801wM18046D != null) {
                Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
                while (enumerationMo18043G.hasMoreElements()) {
                    try {
                        AbstractC8808z abstractC8808zM18056F = AbstractC8808z.m18056F(enumerationMo18043G.nextElement());
                        if (abstractC8808zM18056F.f36750c == 0) {
                            C8735a c8735a = C8768l.f36672c;
                            AbstractC11757i7.m21070a(abstractC8808zM18056F);
                            AbstractC8792t abstractC8792tM18058C = abstractC8808zM18056F.m18058C(false, c8735a);
                            c8735a.m2700J0(abstractC8792tM18058C);
                            int iM18002H = ((C8768l) abstractC8792tM18058C).m18002H();
                            if (iM18002H < i12) {
                                return iM18002H;
                            }
                        }
                    } catch (IllegalArgumentException e2) {
                        throw new C4534b("Policy constraints extension contents cannot be decoded.", e2, certPath, i11);
                    }
                }
            }
            return i12;
        } catch (Exception e11) {
            throw new C4534b("Policy constraints extension cannot be decoded.", e11, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m16990i(CertPath certPath, int i11, int i12) throws C4534b {
        try {
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(CertPathValidatorUtilities.m16948k((X509Certificate) certPath.getCertificates().get(i11), f33792g));
            if (abstractC8801wM18046D != null) {
                Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
                while (enumerationMo18043G.hasMoreElements()) {
                    try {
                        AbstractC8808z abstractC8808zM18056F = AbstractC8808z.m18056F(enumerationMo18043G.nextElement());
                        if (abstractC8808zM18056F.f36750c == 1) {
                            C8735a c8735a = C8768l.f36672c;
                            AbstractC11757i7.m21070a(abstractC8808zM18056F);
                            AbstractC8792t abstractC8792tM18058C = abstractC8808zM18056F.m18058C(false, c8735a);
                            c8735a.m2700J0(abstractC8792tM18058C);
                            int iM18002H = ((C8768l) abstractC8792tM18058C).m18002H();
                            if (iM18002H < i12) {
                                return iM18002H;
                            }
                        }
                    } catch (IllegalArgumentException e2) {
                        throw new C4534b("Policy constraints extension contents cannot be decoded.", e2, certPath, i11);
                    }
                }
            }
            return i12;
        } catch (Exception e11) {
            throw new C4534b("Policy constraints extension cannot be decoded.", e11, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m16991j(CertPath certPath, int i11, int i12) throws C4534b {
        int iM18002H;
        try {
            C8768l c8768lM17994B = C8768l.m17994B(CertPathValidatorUtilities.m16948k((X509Certificate) certPath.getCertificates().get(i11), f33789d));
            return (c8768lM17994B == null || (iM18002H = c8768lM17994B.m18002H()) >= i12) ? i12 : iM18002H;
        } catch (Exception e2) {
            throw new C4534b("Inhibit any-policy extension cannot be decoded.", e2, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m16992k(CertPath certPath, int i11) throws CertPathValidatorException {
        try {
            C4475e c4475eM11891q = C4475e.m11891q(CertPathValidatorUtilities.m16948k((X509Certificate) certPath.getCertificates().get(i11), f33793h));
            if (c4475eM11891q == null) {
                throw new CertPathValidatorException("Intermediate certificate lacks BasicConstraints", null, certPath, i11);
            }
            if (!c4475eM11891q.m11892r()) {
                throw new CertPathValidatorException("Not a CA certificate", null, certPath, i11);
            }
        } catch (Exception e2) {
            throw new C4534b("Basic constraints extension cannot be decoded.", e2, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m16993l(CertPath certPath, int i11, int i12) throws C4534b {
        if (CertPathValidatorUtilities.m16952o((X509Certificate) certPath.getCertificates().get(i11))) {
            return i12;
        }
        if (i12 > 0) {
            return i12 - 1;
        }
        throw new C4534b("Max path length not greater than zero", null, certPath, i11);
    }

    /* JADX INFO: renamed from: m */
    public static int m16994m(CertPath certPath, int i11, int i12) throws C4534b {
        C8768l c8768l;
        try {
            C4475e c4475eM11891q = C4475e.m11891q(CertPathValidatorUtilities.m16948k((X509Certificate) certPath.getCertificates().get(i11), f33793h));
            return (c4475eM11891q == null || !c4475eM11891q.m11892r() || (c8768l = c4475eM11891q.f22019b) == null) ? i12 : Math.min(i12, c8768l.m18001F());
        } catch (Exception e2) {
            throw new C4534b("Basic constraints extension cannot be decoded.", e2, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m16995n(CertPath certPath, int i11) throws C4534b {
        boolean[] keyUsage = ((X509Certificate) certPath.getCertificates().get(i11)).getKeyUsage();
        if (keyUsage != null) {
            if (keyUsage.length <= 5 || !keyUsage[5]) {
                throw new C4534b("Issuer certificate keyusage extension is critical and does not permit key signing.", null, certPath, i11);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m16996o(int i11, CertPath certPath, HashSet hashSet, List list) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i11);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((PKIXCertPathChecker) it.next()).check(x509Certificate, hashSet);
            } catch (CertPathValidatorException e2) {
                throw new CertPathValidatorException(e2.getMessage(), e2.getCause(), certPath, i11);
            }
        }
        if (!hashSet.isEmpty()) {
            throw new C4534b(m16985d(hashSet), null, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m16997p(C4491m c4491m, X509Certificate x509Certificate, X509CRL x509crl) throws AnnotatedException {
        AbstractC8792t abstractC8792tM16948k = CertPathValidatorUtilities.m16948k(x509crl, f33790e);
        boolean z9 = true;
        boolean z11 = abstractC8792tM16948k != null && C4503v.m11925r(abstractC8792tM16948k).f22134e;
        try {
            byte[] encoded = PrincipalUtils.m16970b(x509crl).getEncoded();
            C4501t c4501t = c4491m.f22067c;
            if (c4501t != null) {
                boolean z12 = false;
                for (C4500s c4500s : c4501t.m11923r()) {
                    if (c4500s.f22124b == 4) {
                        try {
                            if (Arrays.equals(c4500s.f22123a.mo2505f().getEncoded(), encoded)) {
                                z12 = true;
                            }
                        } catch (IOException e2) {
                            throw new AnnotatedException(e2, "CRL issuer information from distribution point cannot be decoded.");
                        }
                    }
                }
                if (z12 && !z11) {
                    throw new AnnotatedException(null, "Distribution point contains cRLIssuer field but CRL is not indirect.");
                }
                if (!z12) {
                    throw new AnnotatedException(null, "CRL issuer of CRL does not match CRL issuer of distribution point.");
                }
                z9 = z12;
            } else if (!PrincipalUtils.m16970b(x509crl).equals(PrincipalUtils.m16969a(x509Certificate))) {
                z9 = false;
            }
            if (!z9) {
                throw new AnnotatedException(null, "Cannot find matching CRL issuer for certificate.");
            }
        } catch (IOException e11) {
            throw new AnnotatedException(e11, "Exception encoding CRL issuer: " + e11.getMessage());
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m16998q(C4491m c4491m, X509Certificate x509Certificate, X509CRL x509crl) throws AnnotatedException {
        C4500s[] c4500sArrM11923r;
        try {
            C4503v c4503vM11925r = C4503v.m11925r(CertPathValidatorUtilities.m16948k(x509crl, f33790e));
            if (c4503vM11925r != null) {
                if (c4503vM11925r.f22130a == null) {
                    break;
                }
                C4493n c4493n = C4503v.m11925r(c4503vM11925r).f22130a;
                ArrayList arrayList = new ArrayList();
                int i11 = c4493n.f22071b;
                AbstractC8774n abstractC8774n = c4493n.f22070a;
                int i12 = 0;
                if (i11 == 0) {
                    for (C4500s c4500s : C4501t.m11922q(abstractC8774n).m11923r()) {
                        arrayList.add(c4500s);
                    }
                }
                if (c4493n.f22071b == 1) {
                    try {
                        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(PrincipalUtils.m16970b(x509crl));
                        int size = abstractC8801wM18046D.size();
                        C8756h c8756h = new C8756h(size + 1);
                        for (int i13 = 0; i13 < size; i13++) {
                            c8756h.m17969a(abstractC8801wM18046D.mo18042F(i13));
                        }
                        c8756h.m17969a(abstractC8774n);
                        C8737a1 c8737a1 = new C8737a1(c8756h);
                        c8737a1.f36616c = -1;
                        arrayList.add(new C4500s(C3688d.m10913q(c8737a1)));
                    } catch (Exception e2) {
                        throw new AnnotatedException(e2, "Could not read CRL issuer.");
                    }
                }
                C4493n c4493n2 = c4491m.f22065a;
                C4501t c4501t = c4491m.f22067c;
                if (c4493n2 != null) {
                    int i14 = c4493n2.f22071b;
                    AbstractC8774n abstractC8774n2 = c4493n2.f22070a;
                    C4500s[] c4500sArrM11923r2 = i14 == 0 ? C4501t.m11922q(abstractC8774n2).m11923r() : null;
                    if (i14 == 1) {
                        if (c4501t != null) {
                            c4500sArrM11923r = c4501t.m11923r();
                        } else {
                            c4500sArrM11923r = new C4500s[1];
                            try {
                                c4500sArrM11923r[0] = new C4500s(PrincipalUtils.m16969a(x509Certificate));
                            } catch (Exception e11) {
                                throw new AnnotatedException(e11, "Could not read certificate issuer.");
                            }
                        }
                        c4500sArrM11923r2 = c4500sArrM11923r;
                        for (int i15 = 0; i15 < c4500sArrM11923r2.length; i15++) {
                            Enumeration enumerationMo18043G = AbstractC8801w.m18046D(c4500sArrM11923r2[i15].f22123a.mo2505f()).mo18043G();
                            C8756h c8756h2 = new C8756h();
                            while (enumerationMo18043G.hasMoreElements()) {
                                c8756h2.m17969a((InterfaceC8753g) enumerationMo18043G.nextElement());
                            }
                            c8756h2.m17969a(abstractC8774n2);
                            C8737a1 c8737a2 = new C8737a1(c8756h2);
                            c8737a2.f36616c = -1;
                            c4500sArrM11923r2[i15] = new C4500s(C3688d.m10913q(c8737a2));
                        }
                    }
                    if (c4500sArrM11923r2 != null) {
                        while (true) {
                            if (i12 < c4500sArrM11923r2.length) {
                                if (arrayList.contains(c4500sArrM11923r2[i12])) {
                                    break;
                                } else {
                                    i12++;
                                }
                            }
                        }
                    }
                    throw new AnnotatedException(null, "No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point. cert DP names: " + Arrays.asList(c4500sArrM11923r2) + "; CRL IDP names: " + arrayList);
                }
                if (c4501t == null) {
                    throw new AnnotatedException(null, "Either the cRLIssuer or the distributionPoint field must be contained in DistributionPoint.");
                }
                C4500s[] c4500sArrM11923r3 = c4501t.m11923r();
                while (true) {
                    if (i12 >= c4500sArrM11923r3.length) {
                        throw new AnnotatedException(null, "No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point. cert cRLIssuer names: " + Arrays.asList(c4500sArrM11923r3) + "; CRL IDP names: " + arrayList);
                    }
                    if (arrayList.contains(c4500sArrM11923r3[i12])) {
                        break;
                    } else {
                        i12++;
                    }
                }
                try {
                    C4475e c4475eM11891q = C4475e.m11891q(CertPathValidatorUtilities.m16948k(x509Certificate, f33793h));
                    if (x509Certificate != null) {
                        if (c4503vM11925r.f22131b && c4475eM11891q != null && c4475eM11891q.m11892r()) {
                            throw new AnnotatedException(null, "CA Cert CRL only contains user certificates.");
                        }
                        if (c4503vM11925r.f22132c && (c4475eM11891q == null || !c4475eM11891q.m11892r())) {
                            throw new AnnotatedException(null, "End CRL only contains CA certificates.");
                        }
                    }
                    if (c4503vM11925r.f22135f) {
                        throw new AnnotatedException(null, "onlyContainsAttributeCerts boolean is asserted.");
                    }
                } catch (Exception e12) {
                    throw new AnnotatedException(e12, "Basic constraints extension could not be decoded.");
                }
            }
        } catch (Exception e13) {
            throw new AnnotatedException(e13, "Issuing distribution point extension could not be decoded.");
        }
    }

    /* JADX INFO: renamed from: r */
    public static ReasonsMask m16999r(X509CRL x509crl, C4491m c4491m) throws AnnotatedException {
        ReasonsMask reasonsMask;
        C4476e0 c4476e0;
        C4476e0 c4476e1;
        try {
            C4503v c4503vM11925r = C4503v.m11925r(CertPathValidatorUtilities.m16948k(x509crl, f33790e));
            if (c4503vM11925r != null && (c4476e0 = c4503vM11925r.f22133d) != null && (c4476e1 = c4491m.f22066b) != null) {
                ReasonsMask reasonsMask2 = new ReasonsMask();
                reasonsMask2.f33801a = c4476e1.m17956F();
                int iM17956F = c4476e0.m17956F();
                ReasonsMask reasonsMask3 = new ReasonsMask(0);
                reasonsMask3.f33801a = reasonsMask2.f33801a & iM17956F;
                return reasonsMask3;
            }
            ReasonsMask reasonsMask4 = ReasonsMask.f33800b;
            if ((c4503vM11925r == null || c4503vM11925r.f22133d == null) && c4491m.f22066b == null) {
                return reasonsMask4;
            }
            C4476e0 c4476e2 = c4491m.f22066b;
            if (c4476e2 == null) {
                reasonsMask = reasonsMask4;
            } else {
                reasonsMask = new ReasonsMask();
                reasonsMask.f33801a = c4476e2.m17956F();
            }
            if (c4503vM11925r != null) {
                C4476e0 c4476e3 = c4503vM11925r.f22133d;
                reasonsMask4 = new ReasonsMask();
                reasonsMask4.f33801a = c4476e3.m17956F();
            }
            ReasonsMask reasonsMask5 = new ReasonsMask(0);
            reasonsMask5.f33801a = reasonsMask.f33801a & reasonsMask4.f33801a;
            return reasonsMask5;
        } catch (Exception e2) {
            throw new AnnotatedException(e2, "Issuing distribution point extension could not be decoded.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0192  */
    /* JADX INFO: renamed from: s */
    public static HashSet m17000s(X509CRL x509crl, X509Certificate x509Certificate, PublicKey publicKey, C12242o c12242o, List list, InterfaceC3822b interfaceC3822b) throws AnnotatedException {
        boolean zM2671e;
        AnnotatedException annotatedException;
        AbstractC8786r abstractC8786r;
        X509CertSelector x509CertSelector = new X509CertSelector();
        try {
            x509CertSelector.setSubject(PrincipalUtils.m16970b(x509crl).getEncoded());
            byte[] extensionValue = x509crl.getExtensionValue(C4498q.f22109i2.m18019E());
            if (extensionValue != null && (abstractC8786r = C4473d.m11890q(AbstractC8786r.m18027B(extensionValue).f36714a).f22013a) != null) {
                x509CertSelector.setSubjectKeyIdentifier(abstractC8786r.m18007m("DER"));
            }
            C12240m c12240m = new C12240m((CertSelector) x509CertSelector.clone());
            LinkedHashSet<X509Certificate> linkedHashSet = new LinkedHashSet();
            try {
                CertPathValidatorUtilities.m16938a(linkedHashSet, c12240m, c12242o.f46440e);
                CertPathValidatorUtilities.m16938a(linkedHashSet, c12240m, c12242o.f46436a.getCertStores());
                linkedHashSet.add(x509Certificate);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                AnnotatedException annotatedException2 = null;
                for (X509Certificate x509Certificate2 : linkedHashSet) {
                    if (x509Certificate2.equals(x509Certificate)) {
                        arrayList.add(x509Certificate2);
                        arrayList2.add(publicKey);
                    } else {
                        ThreadLocal threadLocal = f33798m;
                        Set set = (Set) threadLocal.get();
                        if (set == null || !set.contains(x509Certificate2)) {
                            Set hashSet = (Set) threadLocal.get();
                            if (hashSet == null) {
                                hashSet = new HashSet();
                                threadLocal.set(hashSet);
                            }
                            hashSet.add(x509Certificate2);
                            try {
                                try {
                                    CertPathBuilderSpi pKIXCertPathBuilderSpi_8 = f33786a != null ? new PKIXCertPathBuilderSpi_8(true) : new PKIXCertPathBuilderSpi(true);
                                    X509CertSelector x509CertSelector2 = new X509CertSelector();
                                    x509CertSelector2.setCertificate(x509Certificate2);
                                    C5395b c5395b = new C5395b(c12242o);
                                    c5395b.f25019g = new C12240m((CertSelector) x509CertSelector2.clone());
                                    try {
                                        if (list.contains(x509Certificate2)) {
                                            c5395b.f25015c = false;
                                        } else {
                                            c5395b.f25015c = true;
                                        }
                                        List<? extends Certificate> certificates = pKIXCertPathBuilderSpi_8.engineBuild(new C12241n(new C0222h(new C12242o(c5395b)))).getCertPath().getCertificates();
                                        arrayList.add(x509Certificate2);
                                        try {
                                            arrayList2.add(CertPathValidatorUtilities.m16949l(certificates, 0, interfaceC3822b));
                                            m16984c(x509Certificate2);
                                        } catch (CertPathBuilderException e2) {
                                            e = e2;
                                            annotatedException = new AnnotatedException(e, "CertPath for CRL signer failed to validate.");
                                            m16984c(x509Certificate2);
                                            annotatedException2 = annotatedException;
                                        } catch (CertPathValidatorException e11) {
                                            e = e11;
                                            annotatedException = new AnnotatedException(e, "Public key of issuer certificate of CRL could not be retrieved.");
                                            m16984c(x509Certificate2);
                                            annotatedException2 = annotatedException;
                                        } catch (Exception e12) {
                                            e = e12;
                                            annotatedException = new AnnotatedException(null, e.getMessage());
                                            m16984c(x509Certificate2);
                                            annotatedException2 = annotatedException;
                                        }
                                    } catch (CertPathBuilderException e13) {
                                        e = e13;
                                        annotatedException = new AnnotatedException(e, "CertPath for CRL signer failed to validate.");
                                        m16984c(x509Certificate2);
                                        annotatedException2 = annotatedException;
                                    } catch (CertPathValidatorException e14) {
                                        e = e14;
                                        annotatedException = new AnnotatedException(e, "Public key of issuer certificate of CRL could not be retrieved.");
                                        m16984c(x509Certificate2);
                                        annotatedException2 = annotatedException;
                                    } catch (Exception e15) {
                                        e = e15;
                                        annotatedException = new AnnotatedException(null, e.getMessage());
                                        m16984c(x509Certificate2);
                                        annotatedException2 = annotatedException;
                                    }
                                } catch (Throwable th2) {
                                    m16984c(x509Certificate2);
                                    throw th2;
                                }
                            } catch (CertPathBuilderException e16) {
                                e = e16;
                            } catch (CertPathValidatorException e17) {
                                e = e17;
                            } catch (Exception e18) {
                                e = e18;
                            }
                        } else {
                            arrayList.add(x509Certificate2);
                            arrayList2.add(x509Certificate2.getPublicKey());
                        }
                    }
                }
                if (arrayList.isEmpty() && annotatedException2 != null) {
                    throw annotatedException2;
                }
                HashSet hashSet2 = new HashSet();
                AnnotatedException annotatedException3 = null;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    boolean[] keyUsage = ((X509Certificate) arrayList.get(i11)).getKeyUsage();
                    if (keyUsage == null) {
                        try {
                            String strM2668b = AbstractC1068h.m2668b("org.bouncycastle.x509.allow_ca_without_crl_sign");
                            zM2671e = strM2668b == null ? true : AbstractC1068h.m2671e(strM2668b);
                        } catch (AccessControlException unused) {
                            zM2671e = false;
                        }
                        if (zM2671e) {
                            hashSet2.add(arrayList2.get(i11));
                        } else {
                            annotatedException3 = new AnnotatedException(null, "No key usage extension on CRL issuer certificate.");
                        }
                    } else if (keyUsage.length <= 6 || !keyUsage[6]) {
                        annotatedException3 = new AnnotatedException(null, "Issuer certificate key usage extension does not permit CRL signing.");
                    } else {
                        hashSet2.add(arrayList2.get(i11));
                    }
                }
                if (hashSet2.isEmpty() && annotatedException3 == null) {
                    throw new AnnotatedException(null, "Cannot find a valid issuer certificate.");
                }
                if (!hashSet2.isEmpty() || annotatedException3 == null) {
                    return hashSet2;
                }
                throw annotatedException3;
            } catch (AnnotatedException e19) {
                throw new AnnotatedException(e19, "Issuer certificate for CRL cannot be searched.");
            }
        } catch (IOException e21) {
            throw new AnnotatedException(e21, "Subject criteria for certificate selector to find issuer certificate for CRL could not be set.");
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m17001t(CertPath certPath, C12242o c12242o, Date date, InterfaceC12238k interfaceC12238k, int i11, PublicKey publicKey, boolean z9, C3688d c3688d, X509Certificate x509Certificate) throws C4534b {
        X509Certificate x509Certificate2 = (X509Certificate) certPath.getCertificates().get(i11);
        if (!z9) {
            try {
                String sigProvider = c12242o.f46436a.getSigProvider();
                String str = CertPathValidatorUtilities.f33744a;
                if (sigProvider == null) {
                    x509Certificate2.verify(publicKey);
                } else {
                    x509Certificate2.verify(publicKey, sigProvider);
                }
            } catch (GeneralSecurityException e2) {
                throw new C4534b("Could not validate certificate signature.", e2, certPath, i11);
            }
        }
        try {
            String str2 = CertPathValidatorUtilities.f33744a;
            try {
                x509Certificate2.checkValidity(date);
                if (interfaceC12238k != null) {
                    interfaceC12238k.mo16974a(new C7965d(c12242o, date, certPath, i11, x509Certificate, publicKey));
                    interfaceC12238k.check(x509Certificate2);
                }
                C3688d c3688dM16971c = PrincipalUtils.m16971c(x509Certificate2);
                if (c3688dM16971c.equals(c3688d)) {
                    return;
                }
                throw new C4534b("IssuerName(" + c3688dM16971c + ") does not match SubjectName(" + c3688d + ") of signing certificate.", null, certPath, i11);
            } catch (CertificateExpiredException e11) {
                throw new C4534b("Could not validate certificate: " + e11.getMessage(), e11, certPath, i11);
            } catch (CertificateNotYetValidException e12) {
                throw new C4534b("Could not validate certificate: " + e12.getMessage(), e12, certPath, i11);
            }
        } catch (AnnotatedException e13) {
            throw new C4534b("Could not validate time of certificate.", e13, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m17002u(CertPath certPath, int i11, PKIXNameConstraintValidator pKIXNameConstraintValidator, boolean z9) throws CertPathValidatorException {
        String[] strArr;
        List<? extends Certificate> certificates = certPath.getCertificates();
        X509Certificate x509Certificate = (X509Certificate) certificates.get(i11);
        int size = certificates.size();
        if ((size - i11 < size || z9) && CertPathValidatorUtilities.m16952o(x509Certificate)) {
            return;
        }
        try {
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(PrincipalUtils.m16972d(x509Certificate));
            try {
                try {
                    C4470b0 c4470b0 = pKIXNameConstraintValidator.f33766a;
                    c4470b0.m11887c(C3688d.m10913q(abstractC8801wM18046D));
                    try {
                        C3688d c3688dM10913q = C3688d.m10913q(abstractC8801wM18046D);
                        Set set = c4470b0.f21998a;
                        AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(c3688dM10913q);
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            if (C4470b0.m11883q(abstractC8801wM18046D2, (AbstractC8801w) it.next())) {
                                throw new C4506y("Subject distinguished name is from an excluded subtree");
                            }
                        }
                        try {
                            C4501t c4501tM11922q = C4501t.m11922q(CertPathValidatorUtilities.m16948k(x509Certificate, f33795j));
                            C3688d c3688dM10913q2 = C3688d.m10913q(abstractC8801wM18046D);
                            int i12 = 0;
                            if (c3688dM10913q2 == null) {
                                strArr = new String[0];
                            } else {
                                ArrayList arrayList = new ArrayList();
                                C8783q c8783q = C4163b.f21245b;
                                C3687c[] c3687cArr = c3688dM10913q2.f19788d;
                                int length = c3687cArr.length;
                                C3687c[] c3687cArr2 = new C3687c[length];
                                int i13 = 0;
                                int i14 = 0;
                                while (i13 != c3687cArr.length) {
                                    C3687c c3687c = c3687cArr[i13];
                                    AbstractC8804x abstractC8804x = c3687c.f19783a;
                                    int length2 = abstractC8804x.f36745a.length;
                                    for (int i15 = i12; i15 < length2; i15++) {
                                        if (C3685a.m10907q(abstractC8804x.f36745a[i15]).f19780a.m18033x(c8783q)) {
                                            c3687cArr2[i14] = c3687c;
                                            i14++;
                                            break;
                                        }
                                    }
                                    i13++;
                                    i12 = 0;
                                }
                                if (i14 < length) {
                                    C3687c[] c3687cArr3 = new C3687c[i14];
                                    i12 = 0;
                                    System.arraycopy(c3687cArr2, 0, c3687cArr3, 0, i14);
                                    c3687cArr2 = c3687cArr3;
                                } else {
                                    i12 = 0;
                                }
                                for (int i16 = i12; i16 != c3687cArr2.length; i16++) {
                                    C3685a[] c3685aArrM10912s = c3687cArr2[i16].m10912s();
                                    for (int i17 = i12; i17 != c3685aArrM10912s.length; i17++) {
                                        C3685a c3685a = c3685aArrM10912s[i17];
                                        if (C4163b.f21245b.m18033x(c3685a.f19780a)) {
                                            InterfaceC8753g interfaceC8753g = c3685a.f19781b;
                                            if (interfaceC8753g instanceof InterfaceC8806y) {
                                                arrayList.add(((InterfaceC8806y) interfaceC8753g).mo10909h());
                                            }
                                        }
                                    }
                                }
                                strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                            }
                            for (int i18 = i12; i18 != strArr.length; i18++) {
                                try {
                                    try {
                                        c4470b0.m11888d(strArr[i18]);
                                        String str = strArr[i18];
                                        try {
                                            Set set2 = c4470b0.f22000c;
                                            if (!set2.isEmpty()) {
                                                if (str.indexOf(64) != str.lastIndexOf(64) && !AbstractC1068h.m2669c("org.bouncycastle.x509.allow_lenient_rfc822_name")) {
                                                    throw new C4506y("Subject email address is ambiguous (multiple '@').");
                                                }
                                                if (C4470b0.m11876j(str, set2)) {
                                                    throw new C4506y("Email address is from an excluded subtree.");
                                                }
                                            }
                                        } catch (C4506y e2) {
                                            throw new PKIXNameConstraintValidatorException(e2.getMessage(), e2);
                                        }
                                    } catch (C4506y e11) {
                                        throw new PKIXNameConstraintValidatorException(e11.getMessage(), e11);
                                    }
                                } catch (PKIXNameConstraintValidatorException e12) {
                                    throw new CertPathValidatorException("Subtree check for certificate subject alternative email failed.", e12, certPath, i11);
                                }
                            }
                            if (c4501tM11922q != null) {
                                try {
                                    C4500s[] c4500sArrM11923r = c4501tM11922q.m11923r();
                                    while (i12 < c4500sArrM11923r.length) {
                                        try {
                                            try {
                                                c4470b0.m11886b(c4500sArrM11923r[i12]);
                                                try {
                                                    c4470b0.m11885a(c4500sArrM11923r[i12]);
                                                    i12++;
                                                } catch (C4506y e13) {
                                                    throw new PKIXNameConstraintValidatorException(e13.getMessage(), e13);
                                                }
                                            } catch (C4506y e14) {
                                                throw new PKIXNameConstraintValidatorException(e14.getMessage(), e14);
                                            }
                                        } catch (PKIXNameConstraintValidatorException e15) {
                                            throw new CertPathValidatorException("Subtree check for certificate subject alternative name failed.", e15, certPath, i11);
                                        }
                                    }
                                } catch (Exception e16) {
                                    throw new CertPathValidatorException("Subject alternative name contents could not be decoded.", e16, certPath, i11);
                                }
                            }
                        } catch (Exception e17) {
                            throw new CertPathValidatorException("Subject alternative name extension could not be decoded.", e17, certPath, i11);
                        }
                    } catch (C4506y e18) {
                        throw new PKIXNameConstraintValidatorException(e18.getMessage(), e18);
                    }
                } catch (C4506y e19) {
                    throw new PKIXNameConstraintValidatorException(e19.getMessage(), e19);
                }
            } catch (PKIXNameConstraintValidatorException e21) {
                throw new CertPathValidatorException("Subtree check for certificate subject failed.", e21, certPath, i11);
            }
        } catch (Exception e22) {
            throw new CertPathValidatorException("Exception extracting subject name when checking subtrees.", e22, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: v */
    public static PKIXPolicyNode m17003v(CertPath certPath, int i11, HashSet hashSet, PKIXPolicyNode pKIXPolicyNode, List[] listArr, int i12, boolean z9) throws CertPathValidatorException {
        int i13;
        String strM18019E;
        X509Certificate x509Certificate;
        HashSet hashSet2;
        String str = f33787b;
        List<? extends Certificate> certificates = certPath.getCertificates();
        X509Certificate x509Certificate2 = (X509Certificate) certificates.get(i11);
        int size = certificates.size();
        int i14 = size - i11;
        try {
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(CertPathValidatorUtilities.m16948k(x509Certificate2, str));
            if (abstractC8801wM18046D == null || pKIXPolicyNode == null) {
                return null;
            }
            Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
            HashSet hashSet3 = new HashSet();
            while (true) {
                i13 = 0;
                if (!enumerationMo18043G.hasMoreElements()) {
                    break;
                }
                C4472c0 c4472c0M11889q = C4472c0.m11889q(enumerationMo18043G.nextElement());
                C8783q c8783q = c4472c0M11889q.f22011a;
                hashSet3.add(c8783q.m18019E());
                if ("2.5.29.32.0".equals(c8783q.m18019E())) {
                    x509Certificate = x509Certificate2;
                    hashSet2 = hashSet3;
                } else {
                    try {
                        HashSet hashSetM16950m = CertPathValidatorUtilities.m16950m(c4472c0M11889q.f22012b);
                        int i15 = i14 - 1;
                        List list = listArr[i15];
                        x509Certificate = x509Certificate2;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= list.size()) {
                                hashSet2 = hashSet3;
                                PKIXPolicyNode pKIXPolicyNodeM16942e = CertPathValidatorUtilities.m16942e(listArr[i15].iterator(), "2.5.29.32.0");
                                if (pKIXPolicyNodeM16942e == null) {
                                    break;
                                }
                                String strM18019E2 = c8783q.m18019E();
                                HashSet hashSet4 = new HashSet();
                                hashSet4.add(strM18019E2);
                                PKIXPolicyNode pKIXPolicyNode2 = new PKIXPolicyNode(new ArrayList(), i14, hashSet4, pKIXPolicyNodeM16942e, hashSetM16950m, strM18019E2, false);
                                pKIXPolicyNodeM16942e.f33768a.add(pKIXPolicyNode2);
                                pKIXPolicyNode2.f33771d = pKIXPolicyNodeM16942e;
                                listArr[i14].add(pKIXPolicyNode2);
                                break;
                            }
                            PKIXPolicyNode pKIXPolicyNode3 = (PKIXPolicyNode) list.get(i16);
                            HashSet hashSet5 = hashSet3;
                            if (pKIXPolicyNode3.f33770c.contains(c8783q.m18019E())) {
                                HashSet hashSet6 = new HashSet();
                                hashSet6.add(c8783q.m18019E());
                                hashSet2 = hashSet5;
                                PKIXPolicyNode pKIXPolicyNode4 = new PKIXPolicyNode(new ArrayList(), i14, hashSet6, pKIXPolicyNode3, hashSetM16950m, c8783q.m18019E(), false);
                                pKIXPolicyNode3.f33768a.add(pKIXPolicyNode4);
                                pKIXPolicyNode4.f33771d = pKIXPolicyNode3;
                                listArr[i14].add(pKIXPolicyNode4);
                                break;
                            }
                            i16++;
                            hashSet3 = hashSet5;
                        }
                    } catch (CertPathValidatorException e2) {
                        throw new C4534b("Policy qualifier info set could not be built.", e2, certPath, i11);
                    }
                }
                hashSet3 = hashSet2;
                x509Certificate2 = x509Certificate;
            }
            X509Certificate x509Certificate3 = x509Certificate2;
            HashSet hashSet7 = hashSet3;
            if (hashSet.isEmpty() || hashSet.contains("2.5.29.32.0")) {
                hashSet.clear();
                hashSet.addAll(hashSet7);
            } else {
                HashSet hashSet8 = new HashSet();
                for (Object obj : hashSet) {
                    if (hashSet7.contains(obj)) {
                        hashSet8.add(obj);
                    }
                }
                hashSet.clear();
                hashSet.addAll(hashSet8);
            }
            if (i12 > 0 || ((i14 < size || z9) && x509Certificate3.getSubjectDN().equals(x509Certificate3.getIssuerDN()))) {
                Enumeration enumerationMo18043G2 = abstractC8801wM18046D.mo18043G();
                while (enumerationMo18043G2.hasMoreElements()) {
                    C4472c0 c4472c0M11889q2 = C4472c0.m11889q(enumerationMo18043G2.nextElement());
                    if ("2.5.29.32.0".equals(c4472c0M11889q2.f22011a.m18019E())) {
                        HashSet hashSetM16950m2 = CertPathValidatorUtilities.m16950m(c4472c0M11889q2.f22012b);
                        List list2 = listArr[i14 - 1];
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            PKIXPolicyNode pKIXPolicyNode5 = (PKIXPolicyNode) list2.get(i17);
                            Set set = pKIXPolicyNode5.f33770c;
                            ArrayList arrayList = pKIXPolicyNode5.f33768a;
                            for (Object obj2 : set) {
                                if (obj2 instanceof String) {
                                    strM18019E = (String) obj2;
                                } else if (obj2 instanceof C8783q) {
                                    strM18019E = ((C8783q) obj2).m18019E();
                                }
                                String str2 = strM18019E;
                                if (CertPathValidatorUtilities.m16942e(arrayList.iterator(), str2) == null) {
                                    HashSet hashSet9 = new HashSet();
                                    hashSet9.add(str2);
                                    PKIXPolicyNode pKIXPolicyNode6 = new PKIXPolicyNode(new ArrayList(), i14, hashSet9, pKIXPolicyNode5, hashSetM16950m2, str2, false);
                                    arrayList.add(pKIXPolicyNode6);
                                    pKIXPolicyNode6.f33771d = pKIXPolicyNode5;
                                    listArr[i14].add(pKIXPolicyNode6);
                                }
                            }
                        }
                        break;
                    }
                }
            }
            PKIXPolicyNode pKIXPolicyNodeM16953p = CertPathValidatorUtilities.m16953p(pKIXPolicyNode, listArr, i14);
            Set<String> criticalExtensionOIDs = x509Certificate3.getCriticalExtensionOIDs();
            if (criticalExtensionOIDs != null && criticalExtensionOIDs.contains(str)) {
                List list3 = listArr[i14];
                for (int i18 = 0; i18 < list3.size(); i18++) {
                    ((PKIXPolicyNode) list3.get(i18)).f33774g = true;
                }
            }
            int iM2667a = AbstractC1068h.m2667a(SpenSettingSelectionInfo.FIND_TYPE_PAINTING, "org.bouncycastle.x509.max_policy_nodes");
            int i19 = 0;
            while (i19 != listArr.length) {
                int size2 = listArr[i19].size() + i13;
                if (size2 > iM2667a) {
                    throw new CertPathValidatorException(AbstractC8471a.m17546g(iM2667a, "certificate policy tree exceeds ", " nodes (org.bouncycastle.x509.max_policy_nodes)"));
                }
                i19++;
                i13 = size2;
            }
            return pKIXPolicyNodeM16953p;
        } catch (AnnotatedException e11) {
            throw new C4534b("Could not read certificate policies extension from certificate.", e11, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: w */
    public static PKIXPolicyNode m17004w(CertPath certPath, int i11, PKIXPolicyNode pKIXPolicyNode) throws C4534b {
        try {
            if (AbstractC8801w.m18046D(CertPathValidatorUtilities.m16948k((X509Certificate) certPath.getCertificates().get(i11), f33787b)) == null) {
                return null;
            }
            return pKIXPolicyNode;
        } catch (AnnotatedException e2) {
            throw new C4534b("Could not read certificate policies extension from certificate.", e2, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: x */
    public static int m17005x(CertPath certPath, int i11, int i12) throws C4534b {
        try {
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(CertPathValidatorUtilities.m16948k((X509Certificate) certPath.getCertificates().get(i11), f33792g));
            if (abstractC8801wM18046D != null) {
                Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
                while (enumerationMo18043G.hasMoreElements()) {
                    AbstractC8808z abstractC8808z = (AbstractC8808z) enumerationMo18043G.nextElement();
                    if (abstractC8808z.f36750c == 0) {
                        try {
                            C8735a c8735a = C8768l.f36672c;
                            AbstractC11757i7.m21070a(abstractC8808z);
                            AbstractC8792t abstractC8792tM18058C = abstractC8808z.m18058C(false, c8735a);
                            c8735a.m2700J0(abstractC8792tM18058C);
                            if (((C8768l) abstractC8792tM18058C).m18002H() == 0) {
                                return 0;
                            }
                        } catch (Exception e2) {
                            throw new C4534b("Policy constraints requireExplicitPolicy field could not be decoded.", e2, certPath, i11);
                        }
                    }
                }
            }
            return i12;
        } catch (AnnotatedException e11) {
            throw new C4534b("Policy constraints could not be decoded.", e11, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m17006y(int i11, CertPath certPath, HashSet hashSet, List list) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i11);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((PKIXCertPathChecker) it.next()).check(x509Certificate, hashSet);
            } catch (CertPathValidatorException e2) {
                throw new C4534b(e2.getMessage(), e2, certPath, i11);
            } catch (Exception e11) {
                throw new CertPathValidatorException("Additional certificate path checker failed.", e11, certPath, i11);
            }
        }
        if (!hashSet.isEmpty()) {
            throw new C4534b(m16985d(hashSet), null, certPath, i11);
        }
    }

    /* JADX INFO: renamed from: z */
    public static PKIXPolicyNode m17007z(CertPath certPath, C12242o c12242o, Set set, int i11, List[] listArr, PKIXPolicyNode pKIXPolicyNode, HashSet hashSet) throws C4534b {
        PKIXParameters pKIXParameters = c12242o.f46436a;
        int size = certPath.getCertificates().size();
        if (pKIXPolicyNode == null) {
            if (pKIXParameters.isExplicitPolicyRequired()) {
                throw new C4534b("Explicit policy requested but none available.", null, certPath, i11);
            }
            return null;
        }
        String str = CertPathValidatorUtilities.f33744a;
        if (set == null || set.contains("2.5.29.32.0") || set.isEmpty()) {
            if (!pKIXParameters.isExplicitPolicyRequired()) {
                return pKIXPolicyNode;
            }
            if (hashSet.isEmpty()) {
                throw new C4534b("Explicit policy requested but none available.", null, certPath, i11);
            }
            HashSet hashSet2 = new HashSet();
            for (List list : listArr) {
                for (int i12 = 0; i12 < list.size(); i12++) {
                    PKIXPolicyNode pKIXPolicyNode2 = (PKIXPolicyNode) list.get(i12);
                    if ("2.5.29.32.0".equals(pKIXPolicyNode2.f33773f)) {
                        Iterator it = pKIXPolicyNode2.f33768a.iterator();
                        while (it.hasNext()) {
                            hashSet2.add(it.next());
                        }
                    }
                }
            }
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                hashSet.contains(((PKIXPolicyNode) it2.next()).f33773f);
            }
            return CertPathValidatorUtilities.m16953p(pKIXPolicyNode, listArr, size);
        }
        HashSet<PKIXPolicyNode> hashSet3 = new HashSet();
        for (List list2 : listArr) {
            for (int i13 = 0; i13 < list2.size(); i13++) {
                PKIXPolicyNode pKIXPolicyNode3 = (PKIXPolicyNode) list2.get(i13);
                if ("2.5.29.32.0".equals(pKIXPolicyNode3.f33773f)) {
                    for (PKIXPolicyNode pKIXPolicyNode4 : pKIXPolicyNode3.f33768a) {
                        if (!"2.5.29.32.0".equals(pKIXPolicyNode4.f33773f)) {
                            hashSet3.add(pKIXPolicyNode4);
                        }
                    }
                }
            }
        }
        for (PKIXPolicyNode pKIXPolicyNode5 : hashSet3) {
            if (!set.contains(pKIXPolicyNode5.f33773f)) {
                if (pKIXPolicyNode != null) {
                    PKIXPolicyNode pKIXPolicyNode6 = (PKIXPolicyNode) pKIXPolicyNode5.f33771d;
                    if (pKIXPolicyNode6 == null) {
                        for (List list3 : listArr) {
                            list3.clear();
                        }
                    } else {
                        pKIXPolicyNode6.f33768a.remove(pKIXPolicyNode5);
                        CertPathValidatorUtilities.m16954q(listArr, pKIXPolicyNode5);
                    }
                }
                pKIXPolicyNode = null;
            }
        }
        return CertPathValidatorUtilities.m16953p(pKIXPolicyNode, listArr, size);
    }
}
