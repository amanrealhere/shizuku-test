package p350op;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import ao.C0693b;
import ao.C0695c;
import ao.C0703i;
import ao.C0704j;
import ao.C0708n;
import ao.C0709o;
import ao.C0717w;
import ao.C0718x;
import ao.EnumC0710p;
import co.AbstractC1708a;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestParameterSpec;
import com.samsung.android.security.keystore.AttestationUtils;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.sec.spac.core.domain.model.CertificateContents;
import com.sec.spac.core.domain.model.SakConstants;
import com.sec.spac.core.infra.storage.AbstractC3407d;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3517x1;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import mu.C7339v;
import p083d4.C3905q0;
import p099dq.AbstractC4012c;
import p125eo.AbstractC4283f;
import p257k3.AbstractC6317a;
import p554xk.C12033a;
import p559xq.C12077q;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12327bd;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: op.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7889b {

    /* JADX INFO: renamed from: a */
    public static CertificateContents f32807a;

    static {
        CertificateContents.INSTANCE.getClass();
        f32807a = new CertificateContents();
    }

    /* JADX INFO: renamed from: a */
    public static C0695c m16622a(C12077q userManager) {
        AbstractC6405j.m14278f(userManager, "userManager");
        C0693b c0693bM2152C = C0695c.m2152C();
        String strM21509a = userManager.m21509a();
        c0693bM2152C.m10468c();
        C0695c.m2153s((C0695c) c0693bM2152C.f19181b, strM21509a);
        Context context = userManager.f45975a;
        String packageName = context.getPackageName();
        c0693bM2152C.m10468c();
        C0695c.m2156v((C0695c) c0693bM2152C.f19181b, packageName);
        String str = "";
        String strM10396e = userManager.f45976b.m10396e("app_name", "");
        if (strM10396e == null) {
            strM10396e = "";
        }
        c0693bM2152C.m10468c();
        C0695c.m2157w((C0695c) c0693bM2152C.f19181b, strM10396e);
        try {
            String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (str2 != null) {
                str = str2;
            }
        } catch (Exception unused) {
        }
        c0693bM2152C.m10468c();
        C0695c.m2154t((C0695c) c0693bM2152C.f19181b, str);
        c0693bM2152C.m10468c();
        C0695c.m2155u((C0695c) c0693bM2152C.f19181b);
        return (C0695c) c0693bM2152C.m10466a();
    }

    /* JADX INFO: renamed from: b */
    public static C0704j m16623b(C12077q userManager, EnumC7888a target, boolean z9) {
        AbstractC6405j.m14278f(userManager, "userManager");
        AbstractC6405j.m14278f(target, "target");
        AbstractC6405j.m14278f(f32807a, "<this>");
        C0703i c0703iM2177x = C0704j.m2177x();
        if (!z9 || target == EnumC7888a.f32804b) {
            String str = Build.MODEL;
            if (str == null) {
                str = "";
            }
            c0703iM2177x.m10468c();
            C0704j.m2175s((C0704j) c0703iM2177x.f19181b, str);
            String str2 = Build.DISPLAY;
            String str3 = str2 != null ? str2 : "";
            c0703iM2177x.m10468c();
            C0704j.m2176t((C0704j) c0703iM2177x.f19181b, str3);
        }
        return (C0704j) c0703iM2177x.m10466a();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00cc A[Catch: Exception -> 0x0044, TRY_LEAVE, TryCatch #0 {Exception -> 0x0044, blocks: (B:3:0x0032, B:5:0x003d, B:8:0x0047, B:10:0x0058, B:13:0x0066, B:15:0x006e, B:17:0x0076, B:19:0x007a, B:21:0x0085, B:23:0x009b, B:24:0x00af, B:26:0x00b5, B:20:0x0080, B:28:0x00cc), top: B:37:0x0032 }] */
    /* JADX INFO: renamed from: c */
    public static C0709o m16624c(C12077q userManager, byte[] blindMessage, EnumC7888a target) {
        byte[] bArr;
        AbstractC6405j.m14278f(userManager, "userManager");
        AbstractC6405j.m14278f(blindMessage, "blindMessage");
        AbstractC6405j.m14278f(target, "target");
        C0708n c0708nM2187u = C0709o.m2187u();
        EnumC0710p enumC0710p = EnumC0710p.SAK;
        c0708nM2187u.m10468c();
        C0709o.m2185s((C0709o) c0708nM2187u.f19181b, enumC0710p);
        AbstractC6405j.m14278f(f32807a, "<this>");
        List list = C7339v.f30921a;
        AbstractC4012c.m11453e("SAKUtils", "No certificate contents provided, using real SAK authentication");
        try {
            AbstractC4012c.m11453e("SAKUtils", "Attempting real SAK authentication");
            if (m16627f()) {
                String strM10384b = AbstractC3407d.m10384b("ro.product.first_api_level", "28");
                String strM10384b2 = AbstractC3407d.m10384b("ro.security.keystore.keytype", "");
                Boolean boolValueOf = strM10384b2 != null ? Boolean.valueOf(AbstractC12165o.m21672s(strM10384b2, "sak", false)) : null;
                if (strM10384b == null || Integer.parseInt(strM10384b) < 28 || !AbstractC6405j.m14274b(boolValueOf, Boolean.TRUE)) {
                    AbstractC4012c.m11454f("SAKUtils", "Real SAK not available or validation failed", null);
                } else {
                    if (target == EnumC7888a.f32803a) {
                        bArr = AbstractC12327bd.f46635d;
                        AbstractC6405j.m14275c(bArr);
                    } else {
                        bArr = AbstractC12327bd.f46637f;
                        AbstractC6405j.m14275c(bArr);
                    }
                    List listM16625d = m16625d(userManager, blindMessage, AbstractC7329l.m15670D(bArr, "", new C12033a(2), 30), target);
                    if (listM16625d.isEmpty()) {
                        AbstractC4012c.m11454f("SAKUtils", "Real SAK not available or validation failed", null);
                    } else {
                        AbstractC4012c.m11453e("SAKUtils", "Real SAK certificate chain validated successfully");
                        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM16625d, 10));
                        Iterator it = listM16625d.iterator();
                        while (it.hasNext()) {
                            byte[] encoded = ((X509Certificate) it.next()).getEncoded();
                            C3454h c3454h = AbstractC3458i.f19210b;
                            arrayList.add(AbstractC3458i.m10582h(0, encoded.length, encoded));
                        }
                        list = arrayList;
                    }
                }
            } else {
                AbstractC4012c.m11454f("SAKUtils", "Failed to generate key pair for real SAK", null);
            }
        } catch (Exception e2) {
            AbstractC6317a.m14177u("Real SAK authentication failed: ", e2.getMessage(), "SAKUtils", null);
        }
        if (list.isEmpty()) {
            AbstractC4012c.m11452d("SAKUtils", "Real".concat(" SAK authentication failed - skipping IDS/FDS calls"), null);
            throw new IllegalStateException("Real".concat(" SAK authentication failed - cannot proceed with IDS/FDS calls"));
        }
        C0717w c0717wM2206u = C0718x.m2206u();
        c0717wM2206u.m10468c();
        C0718x.m2204s((C0718x) c0717wM2206u.f19181b, list);
        C3517x1 c3517x1M10761x = C3520y1.m10761x();
        c3517x1M10761x.m10753f(Instant.now().getEpochSecond());
        C3520y1 c3520y1 = (C3520y1) c3517x1M10761x.m10466a();
        c0717wM2206u.m10468c();
        C0718x.m2205t((C0718x) c0717wM2206u.f19181b, c3520y1);
        C0718x c0718x = (C0718x) c0717wM2206u.m10466a();
        c0708nM2187u.m10468c();
        C0709o.m2186t((C0709o) c0708nM2187u.f19181b, c0718x);
        return (C0709o) c0708nM2187u.m10466a();
    }

    /* JADX INFO: renamed from: d */
    public static List m16625d(C12077q c12077q, byte[] bArr, String tokenKeyId, EnumC7888a enumC7888a) throws IOException, KeyStoreException {
        String strSubstring;
        String str;
        String message;
        String str2;
        Throwable th2;
        Certificate[] certificateChain;
        ArrayList arrayList;
        C7339v c7339v = C7339v.f30921a;
        EnumC7888a enumC7888a2 = EnumC7888a.f32804b;
        String strM21511c = enumC7888a == enumC7888a2 ? c12077q.m21511c() : null;
        String packageName = c12077q.f45975a.getPackageName();
        C0695c c0695cM16622a = m16622a(c12077q);
        C0704j c0704jM16623b = m16623b(c12077q, enumC7888a, true);
        String str3 = enumC7888a == enumC7888a2 ? "" : null;
        AbstractC6405j.m14275c(packageName);
        AbstractC6405j.m14278f(tokenKeyId, "tokenKeyId");
        long timeInMillis = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis() / ((long) 1000);
        boolean z9 = (strM21511c == null || str3 == null) ? false : true;
        if (z9) {
            String str4 = AbstractC1708a.m3539c().f31295b;
            AbstractC12580pf.m22112i(str4, "fullMethodName");
            int iLastIndexOf = str4.lastIndexOf(47);
            strSubstring = iLastIndexOf == -1 ? null : str4.substring(iLastIndexOf + 1);
            str = "FraudDetectorGrpc.";
        } else {
            String str5 = AbstractC4283f.m11750a().f31295b;
            AbstractC12580pf.m22112i(str5, "fullMethodName");
            int iLastIndexOf2 = str5.lastIndexOf(47);
            strSubstring = iLastIndexOf2 == -1 ? null : str5.substring(iLastIndexOf2 + 1);
            str = "IdentityServiceGrpc.";
        }
        String strM8492i = AbstractC2834b.m8492i(str, strSubstring);
        String strM2179v = c0704jM16623b.m2179v();
        String strM2180w = z9 ? c0704jM16623b.m2180w() : null;
        String strM2178u = z9 ? c0704jM16623b.m2178u() : null;
        StringBuilder sb2 = new StringBuilder();
        if (strM21511c != null) {
            sb2.append(strM21511c);
        }
        if (strM2179v == null) {
            strM2179v = "";
        }
        sb2.append(strM2179v);
        if (strM2180w == null) {
            strM2180w = "";
        }
        sb2.append(strM2180w);
        if (strM2178u == null) {
            strM2178u = "";
        }
        sb2.append(strM2178u);
        String strM2160x = c0695cM16622a.m2160x();
        if (strM2160x == null) {
            strM2160x = "";
        }
        sb2.append(strM2160x);
        String strM2158A = c0695cM16622a.m2158A();
        if (strM2158A == null) {
            strM2158A = "";
        }
        sb2.append(strM2158A);
        String strM2161y = c0695cM16622a.m2161y();
        if (strM2161y == null) {
            strM2161y = "";
        }
        sb2.append(strM2161y);
        String strM2162z = c0695cM16622a.m2162z();
        if (strM2162z == null) {
            strM2162z = "";
        }
        sb2.append(strM2162z);
        String strM2159B = c0695cM16622a.m2159B();
        sb2.append(strM2159B == null ? "" : strM2159B);
        if (str3 != null) {
            sb2.append(str3);
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(ByteBuffer.allocate(8).putLong(timeInMillis).array());
        Charset charset = AbstractC12151a.f46090a;
        byte[] bytes = strM8492i.getBytes(charset);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        byteArrayOutputStream.write(bytes);
        byte[] bytes2 = tokenKeyId.getBytes(charset);
        AbstractC6405j.m14277e(bytes2, "getBytes(...)");
        byteArrayOutputStream.write(bytes2);
        byteArrayOutputStream.write(bArr);
        byte[] bytes3 = string.getBytes(charset);
        AbstractC6405j.m14277e(bytes3, "getBytes(...)");
        byteArrayOutputStream.write(bytes3);
        byte[] bArrDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(byteArrayOutputStream.toByteArray());
        AbstractC6405j.m14275c(bArrDigest);
        String strEncodeToString = Base64.getEncoder().encodeToString(bArrDigest);
        AbstractC6405j.m14277e(strEncodeToString, "encodeToString(...)");
        byte[] bytes4 = (timeInMillis + ":" + strEncodeToString).getBytes(charset);
        AbstractC6405j.m14277e(bytes4, "getBytes(...)");
        AttestParameterSpec attestParameterSpecBuild = new AttestParameterSpec.Builder(SakConstants.KEY_ALIAS, bytes4).setDeviceAttestation(true).setVerifiableIntegrity(true).setPackageName(packageName).build();
        AbstractC6405j.m14277e(attestParameterSpecBuild, "build(...)");
        try {
            KeyStore.getInstance("AndroidKeyStore").load(null);
            AttestationUtils attestationUtils = new AttestationUtils();
            attestationUtils.storeCertificateChain(SakConstants.KEY_ALIAS, attestationUtils.attestDevice(attestParameterSpecBuild));
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                certificateChain = keyStore.getCertificateChain(SakConstants.KEY_ALIAS);
            } catch (IOException e2) {
                th2 = null;
                message = e2.getMessage();
                str2 = "retrieveCertificateChain IOException occurred while loading KeyStore for alias 'SPAC_SDK'. Error: ";
                AbstractC6317a.m14177u(str2, message, "SAKUtils", th2);
                certificateChain = null;
            } catch (KeyStoreException e11) {
                th2 = null;
                message = e11.getMessage();
                str2 = "retrieveCertificateChain: KeyStoreException occurred while accessing KeyStore for alias 'SPAC_SDK'. Error: ";
                AbstractC6317a.m14177u(str2, message, "SAKUtils", th2);
                certificateChain = null;
            } catch (NoSuchAlgorithmException e12) {
                th2 = null;
                message = e12.getMessage();
                str2 = "retrieveCertificateChain: NoSuchAlgorithmException occurred while loading KeyStore for alias 'SPAC_SDK'. Error: ";
                AbstractC6317a.m14177u(str2, message, "SAKUtils", th2);
                certificateChain = null;
            } catch (CertificateException e13) {
                message = e13.getMessage();
                str2 = "retrieveCertificateChain: CertificateException occurred while retrieving certificate chain for alias 'SPAC_SDK'. Error: ";
                th2 = null;
                AbstractC6317a.m14177u(str2, message, "SAKUtils", th2);
                certificateChain = null;
            }
            if (certificateChain == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                C3905q0 c3905q0M14280h = AbstractC6405j.m14280h(certificateChain);
                while (c3905q0M14280h.hasNext()) {
                    Certificate certificate = (Certificate) c3905q0M14280h.next();
                    AbstractC6405j.m14276d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    arrayList.add((X509Certificate) certificate);
                }
            }
            return (arrayList != null && arrayList.size() == 3) ? arrayList : c7339v;
        } catch (Exception e14) {
            AbstractC6317a.m14177u("attestDevice: Exception occurred while attesting device for alias 'SPAC_SDK'. Error: ", e14.getMessage(), "SAKUtils", null);
            return c7339v;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m16626e(CertificateContents certificateContents) {
        AbstractC6405j.m14278f(certificateContents, "certificateContents");
        if (!certificateContents.m10225d()) {
            f32807a = certificateContents;
            return;
        }
        AbstractC4012c.m11454f("SAKUtils", "Dummy SAK material ignored: dummy SAK is disabled in release builds", null);
        CertificateContents.INSTANCE.getClass();
        f32807a = new CertificateContents();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m16627f() {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
            AbstractC6405j.m14277e(keyPairGenerator, "getInstance(...)");
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(SakConstants.KEY_ALIAS, 12).setDigests(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).setSignaturePaddings("PSS").setKeySize(SpenSettingSelectionInfo.FIND_TYPE_TABLE).build();
            AbstractC6405j.m14277e(keyGenParameterSpecBuild, "build(...)");
            keyPairGenerator.initialize(keyGenParameterSpecBuild);
            keyPairGenerator.generateKeyPair();
            return true;
        } catch (Exception e2) {
            AbstractC6317a.m14177u("retrieveCertificateChain: NoSuchAlgorithmException occurred: ", e2.getMessage(), "SAKUtils", null);
            return false;
        }
    }
}
