package p578y9;

import com.google.gson.JsonElement;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.sec.spac.core.domain.model.tuf.TufArtifactFile;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorConfig;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorKey;
import java.net.URI;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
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
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import p610zc.C13109m;
import p610zc.C13112p;
import p610zc.C13113q;

/* JADX INFO: renamed from: y9.xa */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12719xa {
    /* JADX WARN: Code duplicated, block: B:71:0x0188  */
    /* JADX INFO: renamed from: a */
    public static RekorConfig m22231a(List targetFiles) {
        Object next;
        Collection collection;
        Iterator it;
        String str;
        String str2;
        RekorKey rekorKey;
        C13113q c13113qM3825q;
        String strM21886a;
        C13113q c13113qM3825q2;
        String strM21886a2;
        String str3;
        String path;
        AbstractC6405j.m14278f(targetFiles, "targetFiles");
        Iterator it2 = targetFiles.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            path = ((TufArtifactFile) next).getPath();
        } while (!AbstractC12165o.m21665T('/', path, path).equalsIgnoreCase("public_key_rekor.json"));
        TufArtifactFile tufArtifactFile = (TufArtifactFile) next;
        if (tufArtifactFile == null) {
            throw new C8250i("Missing public_key_rekor.json in TUF targets", 0);
        }
        C13113q c13113qM3825q3 = AbstractC12634sf.m22163c(tufArtifactFile.m10331c()).m3825q();
        String str4 = "PKIX_ECDSA_P256_SHA_256";
        String str5 = "active";
        if (c13113qM3825q3.f48318a.containsKey("keys")) {
            JsonElement jsonElementM22587A = c13113qM3825q3.m22587A("keys");
            jsonElementM22587A.getClass();
            if (!(jsonElementM22587A instanceof C13109m)) {
                throw new C8250i("Rekor config keys must be a JsonArray", 0);
            }
            C13109m c13109mM3824m = jsonElementM22587A.m3824m();
            ArrayList arrayList = new ArrayList();
            String strM21886a3 = AbstractC12362dc.m21886a(c13113qM3825q3, "rekorVkAlgo");
            Iterator it3 = c13109mM3824m.f48316a.iterator();
            AbstractC6405j.m14277e(it3, "iterator(...)");
            while (it3.hasNext()) {
                JsonElement jsonElement = (JsonElement) it3.next();
                jsonElement.getClass();
                if (!(jsonElement instanceof C13113q)) {
                    throw new C8250i("Rekor config key entry must be a JsonObject", 0);
                }
                C13113q c13113qM3825q4 = jsonElement.m3825q();
                String strM21886a4 = AbstractC12362dc.m21886a(c13113qM3825q4, IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS);
                if (strM21886a4 != null && strM21886a4.equalsIgnoreCase(str5)) {
                    try {
                        Instant instantM22234d = m22234d(c13113qM3825q4);
                        C13113q c13113qM22589C = c13113qM3825q4.m22589C("key");
                        it = it3;
                        C13113q c13113q = c13113qM22589C == null ? c13113qM3825q4 : c13113qM22589C;
                        String strM21886a5 = AbstractC12362dc.m21886a(c13113q, "keyRaw");
                        if (strM21886a5 == null && (strM21886a5 = AbstractC12362dc.m21886a(c13113q, "keyValue")) == null) {
                            it3 = it;
                        } else {
                            str = str4;
                            String str6 = strM21886a5;
                            String str7 = strM21886a3;
                            String strM21886a6 = AbstractC12362dc.m21886a(c13113q, "algorithm");
                            if (strM21886a6 == null) {
                                if (str7 == null) {
                                    strM21886a3 = str7;
                                    it3 = it;
                                    str4 = str;
                                } else {
                                    strM21886a6 = str7;
                                }
                            }
                            String str8 = str5;
                            String upperCase = strM21886a6.toUpperCase(Locale.ROOT);
                            AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
                            if (upperCase.equals("ECDSA_P256_SHA256")) {
                                strM21886a6 = str;
                            }
                            arrayList.add(new RekorKey(str6, strM21886a6, m22233c(c13113qM3825q3, c13113qM3825q4), instantM22234d));
                            strM21886a3 = str7;
                            it3 = it;
                            str4 = str;
                            str5 = str8;
                        }
                    } catch (C8250i e2) {
                        it = it3;
                        str = str4;
                        AbstractC2834b.m8480A("Skipping Rekor key entry with malformed timestamp: ", e2.getMessage(), "TufRekorConfigParser", null);
                    }
                }
            }
            collection = arrayList;
        } else {
            collection = C7339v.f30921a;
        }
        String str9 = str4;
        String str10 = str5;
        String strM21886a7 = AbstractC12362dc.m21886a(c13113qM3825q3, "rekorVk");
        String strM21886a8 = AbstractC12362dc.m21886a(c13113qM3825q3, "rekorVkAlgo");
        if (strM21886a7 == null || strM21886a8 == null) {
            str2 = null;
            rekorKey = null;
        } else {
            String upperCase2 = strM21886a8.toUpperCase(Locale.ROOT);
            AbstractC6405j.m14277e(upperCase2, "toUpperCase(...)");
            if (upperCase2.equals("ECDSA_P256_SHA256")) {
                strM21886a8 = str9;
            }
            str2 = null;
            rekorKey = new RekorKey(strM21886a7, strM21886a8, m22233c(c13113qM3825q3, null), null);
        }
        JsonElement jsonElementM22587A2 = c13113qM3825q3.m22587A("keys");
        Set setM15711A0 = C7341x.f30923a;
        if (jsonElementM22587A2 != null && (jsonElementM22587A2 instanceof C13109m)) {
            C13109m c13109mM3824m2 = jsonElementM22587A2.m3824m();
            ArrayList arrayList2 = new ArrayList();
            for (JsonElement jsonElement2 : c13109mM3824m2.f48316a) {
                jsonElement2.getClass();
                if ((jsonElement2 instanceof C13113q) && (strM21886a = AbstractC12362dc.m21886a((c13113qM3825q = jsonElement2.m3825q()), IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS)) != null) {
                    JsonElement jsonElementM22587A3 = c13113qM3825q.m22587A("key");
                    if (jsonElementM22587A3 == null || (jsonElementM22587A3 instanceof C13112p)) {
                        c13113qM3825q2 = c13113qM3825q;
                    } else {
                        if (jsonElementM22587A3 instanceof C13113q) {
                            c13113qM3825q2 = jsonElementM22587A3.m3825q();
                        } else {
                            str3 = str10;
                        }
                        strM21886a2 = str2;
                    }
                    String strM21886a9 = AbstractC12362dc.m21886a(c13113qM3825q2, "keyRaw");
                    strM21886a2 = strM21886a9 == null ? AbstractC12362dc.m21886a(c13113qM3825q2, "keyValue") : strM21886a9;
                    if (strM21886a2 == null) {
                        str3 = str10;
                    } else {
                        str3 = str10;
                        if (strM21886a.equalsIgnoreCase(str3)) {
                            try {
                                m22234d(c13113qM3825q);
                            } catch (C8250i unused) {
                            }
                        }
                    }
                    strM21886a2 = str2;
                } else {
                    str3 = str10;
                    strM21886a2 = str2;
                }
                if (strM21886a2 != null) {
                    arrayList2.add(strM21886a2);
                }
                str10 = str3;
            }
            setM15711A0 = AbstractC7332o.m15711A0(arrayList2);
        }
        List listM15781k = AbstractC7333p.m15781k(rekorKey);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listM15781k) {
            RekorKey rekorKey2 = (RekorKey) obj;
            if (!setM15711A0.contains(rekorKey2.getRekorVk())) {
                if (!collection.isEmpty()) {
                    Iterator it4 = collection.iterator();
                    do {
                        if (it4.hasNext()) {
                        }
                    } while (!AbstractC6405j.m14274b(((RekorKey) it4.next()).getRekorVk(), rekorKey2.getRekorVk()));
                }
                arrayList3.add(obj);
                break;
            }
        }
        ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(collection, arrayList3);
        if (arrayListM15744f0.isEmpty()) {
            throw new C8250i("public_key_rekor.json missing rekorVk or valid keys", 0);
        }
        return new RekorConfig(arrayListM15744f0);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d A[Catch: Exception -> 0x0032, TRY_LEAVE, TryCatch #0 {Exception -> 0x0032, blocks: (B:8:0x0018, B:10:0x0023, B:15:0x002d), top: B:27:0x0018 }] */
    /* JADX INFO: renamed from: b */
    public static String m22232b(String str, String str2) {
        String strM21667V;
        if (str != null) {
            return str;
        }
        if (str2 == null) {
            return RekorConfig.DEFAULT_ORIGIN;
        }
        String string = AbstractC12165o.m21669X(str2).toString();
        if (string.length() == 0) {
            throw new C8250i("public_key_rekor.json origin must be non-blank", 0);
        }
        try {
            strM21667V = new URI(string).getHost();
            if (strM21667V == null) {
                strM21667V = AbstractC12165o.m21667V(string, '/');
            } else {
                if (AbstractC12165o.m21648C(strM21667V)) {
                    strM21667V = null;
                }
                if (strM21667V == null) {
                    strM21667V = AbstractC12165o.m21667V(string, '/');
                }
            }
        } catch (Exception unused) {
            strM21667V = AbstractC12165o.m21667V(string, '/');
        }
        if (AbstractC12165o.m21648C(strM21667V)) {
            throw new C8250i("public_key_rekor.json origin must be non-blank", 0);
        }
        return strM21667V;
    }

    /* JADX INFO: renamed from: c */
    public static String m22233c(C13113q c13113q, C13113q c13113q2) throws C8250i {
        String strM21886a;
        if (c13113q2 == null || (strM21886a = AbstractC12362dc.m21886a(c13113q2, "origin")) == null) {
            strM21886a = AbstractC12362dc.m21886a(c13113q, "origin");
        }
        String strM21886a2 = AbstractC12362dc.m21886a(c13113q, "rekorUrl");
        if (strM21886a == null && strM21886a2 == null) {
            try {
                AbstractC4012c.m11454f("TufRekorConfigParser", "public_key_rekor.json missing origin; using rekor-server", null);
            } catch (Throwable th2) {
                AbstractC11267qe.m20541a(th2);
            }
        }
        String strM22232b = m22232b(strM21886a, strM21886a2);
        for (int i11 = 0; i11 < strM22232b.length(); i11++) {
            char cCharAt = strM22232b.charAt(i11);
            if (cCharAt == '+' || AbstractC12524md.m22042c(cCharAt) || Character.isISOControl(cCharAt)) {
                throw new C8250i("public_key_rekor.json origin must not contain whitespace, control characters, or '+'", 0);
            }
        }
        return strM22232b;
    }

    /* JADX INFO: renamed from: d */
    public static Instant m22234d(C13113q c13113q) throws C8250i {
        String strM21886a = AbstractC12362dc.m21886a(c13113q, "validFrom");
        if (strM21886a == null && (strM21886a = AbstractC12362dc.m21886a(c13113q, "valid_from")) == null) {
            strM21886a = AbstractC12362dc.m21886a(c13113q, "notBefore");
        }
        if (strM21886a == null) {
            return null;
        }
        try {
            return Instant.parse(strM21886a);
        } catch (Exception unused) {
            throw new C8250i("Invalid Rekor timestamp: ".concat(strM21886a), 0);
        }
    }
}
