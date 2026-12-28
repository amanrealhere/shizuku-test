package p578y9;

import com.google.gson.JsonElement;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import com.sec.spac.core.domain.model.tuf.TufArtifactFile;
import com.sec.spac.core.infra.transparency.inclusion.model.DsseConfig;
import com.sec.spac.core.infra.transparency.inclusion.model.DsseKey;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7341x;
import p099dq.AbstractC4012c;
import p376pp.C8250i;
import p566xx.AbstractC12165o;
import p610zc.C13109m;
import p610zc.C13112p;
import p610zc.C13113q;

/* JADX INFO: renamed from: y9.sa */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12629sa {
    /* JADX WARN: Code duplicated, block: B:126:0x020b  */
    /* JADX WARN: Code duplicated, block: B:176:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:64:0x0110 A[PHI: r0
      0x0110: PHI (r0v15 zc.q) = (r0v9 zc.q), (r0v9 zc.q), (r0v22 zc.q) binds: [B:56:0x00f9, B:58:0x00fd, B:62:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0116  */
    /* JADX WARN: Code duplicated, block: B:69:0x011d A[PHI: r3
      0x011d: PHI (r3v14 java.lang.String) = (r3v13 java.lang.String), (r3v15 java.lang.String) binds: [B:65:0x0114, B:67:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x013d  */
    /* JADX WARN: Code duplicated, block: B:83:0x015d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [mu.v] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX INFO: renamed from: a */
    public static DsseConfig m22155a(List targetFiles) {
        Object next;
        JsonElement jsonElementM22587A;
        C13113q c13113qM3825q;
        String strM21886a;
        String str;
        String strM21886a2;
        Instant instant;
        JsonElement jsonElementM22587A2;
        String strM21886a3;
        String strM21886a4;
        String upperCase;
        String str2;
        DsseKey dsseKey;
        String strM21886a5;
        String str3;
        C13113q c13113qM3825q2;
        String strM21886a6;
        String path;
        AbstractC6405j.m14278f(targetFiles, "targetFiles");
        Iterator it = targetFiles.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            path = ((TufArtifactFile) next).getPath();
        } while (!AbstractC12165o.m21665T('/', path, path).equalsIgnoreCase("public_key_dsse.json"));
        TufArtifactFile tufArtifactFile = (TufArtifactFile) next;
        if (tufArtifactFile == null) {
            throw new C8250i("Missing public_key_dsse.json in TUF targets", 0);
        }
        try {
            JsonElement jsonElementM22163c = AbstractC12634sf.m22163c(tufArtifactFile.m10331c());
            if (!(jsonElementM22163c instanceof C13113q)) {
                jsonElementM22163c = null;
            }
            if (jsonElementM22163c == null) {
                throw new C8250i("public_key_dsse.json must contain a JSON object", 0);
            }
            C13113q c13113qM3825q3 = jsonElementM22163c.m3825q();
            boolean zContainsKey = c13113qM3825q3.f48318a.containsKey("keys");
            String str4 = "PKIX_ECDSA_P256_SHA_256";
            String str5 = "keyValue";
            ?? arrayList = C7339v.f30921a;
            if (zContainsKey && (jsonElementM22587A = c13113qM3825q3.m22587A("keys")) != null && (jsonElementM22587A instanceof C13109m)) {
                C13109m c13109mM3824m = jsonElementM22587A.m3824m();
                arrayList = new ArrayList();
                String strM21886a7 = AbstractC12362dc.m21886a(c13113qM3825q3, "dssePublicKeyAlgo");
                if (strM21886a7 == null) {
                    strM21886a7 = AbstractC12362dc.m21886a(c13113qM3825q3, "dsseVkAlgo");
                }
                Iterator it2 = c13109mM3824m.f48316a.iterator();
                AbstractC6405j.m14277e(it2, "iterator(...)");
                while (it2.hasNext()) {
                    JsonElement jsonElement = (JsonElement) it2.next();
                    jsonElement.getClass();
                    it2 = it2;
                    if ((jsonElement instanceof C13113q) && (strM21886a = AbstractC12362dc.m21886a((c13113qM3825q = jsonElement.m3825q()), IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS)) != null && strM21886a.equalsIgnoreCase("active")) {
                        try {
                            String strM21886a8 = AbstractC12362dc.m21886a(c13113qM3825q, "validFrom");
                            if (strM21886a8 == null) {
                                try {
                                    strM21886a8 = AbstractC12362dc.m21886a(c13113qM3825q, "valid_from");
                                    if (strM21886a8 == null) {
                                        strM21886a8 = AbstractC12362dc.m21886a(c13113qM3825q, "notBefore");
                                    }
                                    if (strM21886a8 != null) {
                                        try {
                                            instant = Instant.parse(strM21886a8);
                                        } catch (Exception unused) {
                                            str = strM21886a7;
                                            try {
                                                try {
                                                    throw new C8250i("Invalid DSSE timestamp: ".concat(strM21886a8), 0);
                                                } catch (C8250i unused2) {
                                                    strM21886a2 = AbstractC12362dc.m21886a(c13113qM3825q, "keyId");
                                                    if (strM21886a2 == null) {
                                                        strM21886a2 = ModelDownloader.MODEL_FEATURE_UNKNOWN;
                                                    }
                                                    AbstractC4012c.m11454f("TufDsseConfigParser", "Skipping DSSE key entry '" + strM21886a2 + "' because validFrom is invalid", null);
                                                    strM21886a7 = str;
                                                    str4 = str4;
                                                    str5 = str5;
                                                }
                                            } catch (C8250i unused3) {
                                                strM21886a2 = AbstractC12362dc.m21886a(c13113qM3825q, "keyId");
                                                if (strM21886a2 == null) {
                                                    strM21886a2 = ModelDownloader.MODEL_FEATURE_UNKNOWN;
                                                }
                                                AbstractC4012c.m11454f("TufDsseConfigParser", "Skipping DSSE key entry '" + strM21886a2 + "' because validFrom is invalid", null);
                                                strM21886a7 = str;
                                                str4 = str4;
                                                str5 = str5;
                                            }
                                        }
                                    } else {
                                        instant = null;
                                    }
                                    str = strM21886a7;
                                    str4 = str4;
                                    jsonElementM22587A2 = c13113qM3825q.m22587A("key");
                                    if (jsonElementM22587A2 != null || (jsonElementM22587A2 instanceof C13112p)) {
                                        strM21886a3 = AbstractC12362dc.m21886a(c13113qM3825q, "keyRaw");
                                        if (strM21886a3 == null || (strM21886a3 = AbstractC12362dc.m21886a(c13113qM3825q, str5)) != null) {
                                            strM21886a4 = AbstractC12362dc.m21886a(c13113qM3825q, "algorithm");
                                            if (strM21886a4 == null) {
                                                if (str != null) {
                                                    strM21886a4 = str;
                                                }
                                            }
                                            upperCase = strM21886a4.toUpperCase(Locale.ROOT);
                                            AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
                                            if (upperCase.equals("ECDSA_P256_SHA256")) {
                                                strM21886a4 = str4;
                                            }
                                            arrayList.add(new DsseKey(strM21886a3, strM21886a4, instant));
                                            strM21886a7 = str;
                                            str4 = str4;
                                            str5 = str5;
                                        }
                                    } else if (jsonElementM22587A2 instanceof C13113q) {
                                        c13113qM3825q = jsonElementM22587A2.m3825q();
                                        strM21886a3 = AbstractC12362dc.m21886a(c13113qM3825q, "keyRaw");
                                        if (strM21886a3 == null) {
                                            strM21886a4 = AbstractC12362dc.m21886a(c13113qM3825q, "algorithm");
                                            if (strM21886a4 == null) {
                                                if (str != null) {
                                                    strM21886a4 = str;
                                                }
                                            }
                                            upperCase = strM21886a4.toUpperCase(Locale.ROOT);
                                            AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
                                            if (upperCase.equals("ECDSA_P256_SHA256")) {
                                                strM21886a4 = str4;
                                            }
                                            arrayList.add(new DsseKey(strM21886a3, strM21886a4, instant));
                                            strM21886a7 = str;
                                            str4 = str4;
                                            str5 = str5;
                                        } else {
                                            strM21886a4 = AbstractC12362dc.m21886a(c13113qM3825q, "algorithm");
                                            if (strM21886a4 == null) {
                                                if (str != null) {
                                                    strM21886a4 = str;
                                                }
                                            }
                                            upperCase = strM21886a4.toUpperCase(Locale.ROOT);
                                            AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
                                            if (upperCase.equals("ECDSA_P256_SHA256")) {
                                                strM21886a4 = str4;
                                            }
                                            arrayList.add(new DsseKey(strM21886a3, strM21886a4, instant));
                                            strM21886a7 = str;
                                            str4 = str4;
                                            str5 = str5;
                                        }
                                    }
                                    strM21886a7 = str;
                                    str4 = str4;
                                } catch (C8250i unused4) {
                                    str = strM21886a7;
                                    strM21886a2 = AbstractC12362dc.m21886a(c13113qM3825q, "keyId");
                                    if (strM21886a2 == null) {
                                        strM21886a2 = ModelDownloader.MODEL_FEATURE_UNKNOWN;
                                    }
                                    AbstractC4012c.m11454f("TufDsseConfigParser", "Skipping DSSE key entry '" + strM21886a2 + "' because validFrom is invalid", null);
                                    strM21886a7 = str;
                                    str4 = str4;
                                    str5 = str5;
                                }
                            } else {
                                if (strM21886a8 != null) {
                                    instant = Instant.parse(strM21886a8);
                                } else {
                                    instant = null;
                                }
                                str = strM21886a7;
                                str4 = str4;
                                jsonElementM22587A2 = c13113qM3825q.m22587A("key");
                                if (jsonElementM22587A2 != null) {
                                    strM21886a3 = AbstractC12362dc.m21886a(c13113qM3825q, "keyRaw");
                                    if (strM21886a3 == null) {
                                        strM21886a4 = AbstractC12362dc.m21886a(c13113qM3825q, "algorithm");
                                        if (strM21886a4 == null) {
                                            if (str != null) {
                                                strM21886a4 = str;
                                            }
                                        }
                                        upperCase = strM21886a4.toUpperCase(Locale.ROOT);
                                        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
                                        if (upperCase.equals("ECDSA_P256_SHA256")) {
                                            strM21886a4 = str4;
                                        }
                                        arrayList.add(new DsseKey(strM21886a3, strM21886a4, instant));
                                        strM21886a7 = str;
                                        str4 = str4;
                                        str5 = str5;
                                    } else {
                                        strM21886a4 = AbstractC12362dc.m21886a(c13113qM3825q, "algorithm");
                                        if (strM21886a4 == null) {
                                            if (str != null) {
                                                strM21886a4 = str;
                                            }
                                        }
                                        upperCase = strM21886a4.toUpperCase(Locale.ROOT);
                                        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
                                        if (upperCase.equals("ECDSA_P256_SHA256")) {
                                            strM21886a4 = str4;
                                        }
                                        arrayList.add(new DsseKey(strM21886a3, strM21886a4, instant));
                                        strM21886a7 = str;
                                        str4 = str4;
                                        str5 = str5;
                                    }
                                } else {
                                    strM21886a3 = AbstractC12362dc.m21886a(c13113qM3825q, "keyRaw");
                                    if (strM21886a3 == null) {
                                        strM21886a4 = AbstractC12362dc.m21886a(c13113qM3825q, "algorithm");
                                        if (strM21886a4 == null) {
                                            if (str != null) {
                                                strM21886a4 = str;
                                            }
                                        }
                                        upperCase = strM21886a4.toUpperCase(Locale.ROOT);
                                        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
                                        if (upperCase.equals("ECDSA_P256_SHA256")) {
                                            strM21886a4 = str4;
                                        }
                                        arrayList.add(new DsseKey(strM21886a3, strM21886a4, instant));
                                        strM21886a7 = str;
                                        str4 = str4;
                                        str5 = str5;
                                    } else {
                                        strM21886a4 = AbstractC12362dc.m21886a(c13113qM3825q, "algorithm");
                                        if (strM21886a4 == null) {
                                            if (str != null) {
                                                strM21886a4 = str;
                                            }
                                        }
                                        upperCase = strM21886a4.toUpperCase(Locale.ROOT);
                                        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
                                        if (upperCase.equals("ECDSA_P256_SHA256")) {
                                            strM21886a4 = str4;
                                        }
                                        arrayList.add(new DsseKey(strM21886a3, strM21886a4, instant));
                                        strM21886a7 = str;
                                        str4 = str4;
                                        str5 = str5;
                                    }
                                }
                                strM21886a7 = str;
                                str4 = str4;
                            }
                        } catch (C8250i unused5) {
                            str = strM21886a7;
                        }
                    }
                }
            }
            String str6 = str4;
            String str7 = str5;
            String strM21886a9 = AbstractC12362dc.m21886a(c13113qM3825q3, "dssePublicKey");
            if (strM21886a9 == null) {
                strM21886a9 = AbstractC12362dc.m21886a(c13113qM3825q3, "dsseVk");
            }
            String strM21886a10 = AbstractC12362dc.m21886a(c13113qM3825q3, "dssePublicKeyAlgo");
            if (strM21886a10 == null) {
                strM21886a10 = AbstractC12362dc.m21886a(c13113qM3825q3, "dsseVkAlgo");
            }
            if (strM21886a9 == null || strM21886a10 == null) {
                str2 = null;
                dsseKey = null;
            } else {
                String upperCase2 = strM21886a10.toUpperCase(Locale.ROOT);
                AbstractC6405j.m14277e(upperCase2, "toUpperCase(...)");
                String str8 = upperCase2.equals("ECDSA_P256_SHA256") ? str6 : strM21886a10;
                str2 = null;
                dsseKey = new DsseKey(strM21886a9, str8, null);
            }
            JsonElement jsonElementM22587A3 = c13113qM3825q3.m22587A("keys");
            Set setM15711A0 = C7341x.f30923a;
            if (jsonElementM22587A3 != null && (jsonElementM22587A3 instanceof C13109m)) {
                C13109m c13109mM3824m2 = jsonElementM22587A3.m3824m();
                ArrayList arrayList2 = new ArrayList();
                for (JsonElement jsonElement2 : c13109mM3824m2.f48316a) {
                    jsonElement2.getClass();
                    if (!(jsonElement2 instanceof C13113q) || (strM21886a6 = AbstractC12362dc.m21886a((c13113qM3825q2 = jsonElement2.m3825q()), IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS)) == null || strM21886a6.equalsIgnoreCase("active")) {
                        strM21886a5 = str2;
                        str3 = str7;
                    } else {
                        JsonElement jsonElementM22587A4 = c13113qM3825q2.m22587A("key");
                        if (jsonElementM22587A4 != null && !(jsonElementM22587A4 instanceof C13112p)) {
                            if (jsonElementM22587A4 instanceof C13113q) {
                                c13113qM3825q2 = jsonElementM22587A4.m3825q();
                            } else {
                                strM21886a5 = str2;
                                str3 = str7;
                            }
                        }
                        String strM21886a11 = AbstractC12362dc.m21886a(c13113qM3825q2, "keyRaw");
                        str3 = str7;
                        strM21886a5 = strM21886a11 == null ? AbstractC12362dc.m21886a(c13113qM3825q2, str3) : strM21886a11;
                    }
                    if (strM21886a5 != null) {
                        arrayList2.add(strM21886a5);
                    }
                    str7 = str3;
                }
                setM15711A0 = AbstractC7332o.m15711A0(arrayList2);
            }
            List listM15781k = AbstractC7333p.m15781k(dsseKey);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listM15781k) {
                DsseKey dsseKey2 = (DsseKey) obj;
                if (!setM15711A0.contains(dsseKey2.getPublicKey())) {
                    if (!arrayList.isEmpty()) {
                        Iterator it3 = arrayList.iterator();
                        do {
                            if (it3.hasNext()) {
                            }
                        } while (!AbstractC6405j.m14274b(((DsseKey) it3.next()).getPublicKey(), dsseKey2.getPublicKey()));
                    }
                    arrayList3.add(obj);
                    break;
                }
            }
            ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(arrayList, arrayList3);
            if (arrayListM15744f0.isEmpty()) {
                throw new C8250i("public_key_dsse.json missing dssePublicKey or valid keys", 0);
            }
            return new DsseConfig(arrayListM15744f0);
        } catch (C8250i e2) {
            throw e2;
        } catch (Exception e11) {
            throw new C8250i("Invalid public_key_dsse.json", e11);
        }
    }
}
