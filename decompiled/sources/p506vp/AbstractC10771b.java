package p506vp;

import com.google.gson.JsonElement;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import g10.C5031p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import mu.C7339v;
import p099dq.AbstractC4012c;
import p376pp.C8251j;
import p483up.C10394e;
import p484uq.C10397c;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12458j1;
import p578y9.AbstractC12634sf;
import p610zc.C13109m;
import p610zc.C13113q;
import p610zc.C13115s;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: vp.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10771b {

    /* JADX INFO: renamed from: a */
    public static final Set f42960a = AbstractC7329l.m15683Q(new String[]{"tcg_event", "ima", "event_log"});

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x0216  */
    /* JADX WARN: Code duplicated, block: B:138:0x029d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0314  */
    /* JADX WARN: Code duplicated, block: B:175:0x0337  */
    /* JADX WARN: Code duplicated, block: B:187:0x0364  */
    /* JADX WARN: Code duplicated, block: B:198:0x0395  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v24, types: [mu.v] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: a */
    public static boolean m20107a(C5031p c5031p, String str, List list) throws C8251j {
        byte[] bArrM21980a;
        ?? arrayList;
        String strMo3828t;
        String strMo3828t2;
        Pair pair;
        JsonElement jsonElementM22587A;
        JsonElement jsonElementM22587A2;
        JsonElement jsonElementM22587A3;
        JsonElement jsonElementM22587A4;
        JsonElement jsonElementM22587A5;
        String strM21692m;
        Object next;
        String strM15670D;
        byte[] bArrM15697n;
        byte[] bArrM12496c;
        String string;
        String str2 = null;
        if (AbstractC12165o.m21648C(str)) {
            bArrM21980a = null;
        } else {
            String strM21982c = AbstractC12458j1.m21982c(str);
            if (strM21982c == null) {
                throw new C8251j(null, "canonicalized_log_payload missing artifactManifest");
            }
            bArrM21980a = AbstractC12458j1.m21980a(strM21982c);
        }
        boolean z9 = true;
        if (bArrM21980a != null) {
            C13113q c13113qM3825q = AbstractC12634sf.m22163c(new String(bArrM21980a, AbstractC12151a.f46090a)).m3825q();
            JsonElement jsonElementM22587A6 = c13113qM3825q.m22587A("schema");
            String strMo3828t3 = jsonElementM22587A6 != null ? jsonElementM22587A6.mo3828t() : null;
            if (!AbstractC6405j.m14274b(strMo3828t3, "com.sec.spac-transparency.v1")) {
                throw new C8251j(null, AbstractC2834b.m8492i("unsupported artifact manifest schema ", strMo3828t3));
            }
            C13109m c13109mM22588B = c13113qM3825q.m22588B("artifacts");
            boolean z11 = false;
            if (c13109mM22588B == null && (c13109mM22588B = c13113qM3825q.m22588B("artifact")) == null) {
                arrayList = C7339v.f30921a;
            } else {
                arrayList = new ArrayList(AbstractC7333p.m15774d(c13109mM22588B, 10));
                Iterator it = c13109mM22588B.f48316a.iterator();
                while (it.hasNext()) {
                    C13113q c13113qM3825q2 = ((JsonElement) it.next()).m3825q();
                    C13113q c13113qM22589C = c13113qM3825q2.m22589C(TextConst.KEY_PARAM_SOURCE);
                    JsonElement jsonElementM22587A7 = c13113qM3825q2.m22587A("value");
                    if (jsonElementM22587A7 == null) {
                        throw new C8251j(null, "measurement missing value");
                    }
                    if (jsonElementM22587A7 instanceof C13115s) {
                        String strMo3828t4 = jsonElementM22587A7.mo3828t();
                        AbstractC6405j.m14277e(strMo3828t4, "getAsString(...)");
                        List listM21661P = AbstractC12165o.m21661P(strMo3828t4, new String[]{":"}, 2);
                        if (listM21661P.size() != 2) {
                            throw new C8251j(null, "value must be alg:hex");
                        }
                        Object obj = listM21661P.get(0);
                        String str3 = (String) listM21661P.get(1);
                        Locale locale = Locale.ROOT;
                        String lowerCase = ((String) obj).toLowerCase(locale);
                        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                        String lowerCase2 = str3.toLowerCase(locale);
                        AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
                        pair = new Pair(lowerCase, lowerCase2);
                    } else {
                        C13113q c13113qM3825q3 = jsonElementM22587A7.m3825q();
                        JsonElement jsonElementM22587A8 = c13113qM3825q3.m22587A("algorithm");
                        if (jsonElementM22587A8 == null || (strMo3828t = jsonElementM22587A8.mo3828t()) == null) {
                            throw new C8251j(null, "value.algorithm missing");
                        }
                        JsonElement jsonElementM22587A9 = c13113qM3825q3.m22587A("digest");
                        if (jsonElementM22587A9 == null || (strMo3828t2 = jsonElementM22587A9.mo3828t()) == null) {
                            throw new C8251j(null, "value.digest missing");
                        }
                        Locale locale2 = Locale.ROOT;
                        String lowerCase3 = strMo3828t.toLowerCase(locale2);
                        AbstractC6405j.m14277e(lowerCase3, "toLowerCase(...)");
                        String lowerCase4 = strMo3828t2.toLowerCase(locale2);
                        AbstractC6405j.m14277e(lowerCase4, "toLowerCase(...)");
                        pair = new Pair(lowerCase3, lowerCase4);
                    }
                    String str4 = (String) pair.f28131a;
                    String str5 = (String) pair.f28132b;
                    JsonElement jsonElementM22587A10 = c13113qM3825q2.m22587A("type");
                    String strMo3828t5 = jsonElementM22587A10 != null ? jsonElementM22587A10.mo3828t() : null;
                    String str6 = strMo3828t5 == null ? "" : strMo3828t5;
                    JsonElement jsonElementM22587A11 = c13113qM3825q2.m22587A("name");
                    String strMo3828t6 = jsonElementM22587A11 != null ? jsonElementM22587A11.mo3828t() : null;
                    arrayList.add(new C10770a(str6, strMo3828t6 == null ? "" : strMo3828t6, (c13113qM22589C == null || (jsonElementM22587A5 = c13113qM22589C.m22587A("kind")) == null) ? null : jsonElementM22587A5.mo3828t(), (c13113qM22589C == null || (jsonElementM22587A4 = c13113qM22589C.m22587A("field")) == null) ? null : jsonElementM22587A4.mo3828t(), (c13113qM22589C == null || (jsonElementM22587A3 = c13113qM22589C.m22587A(ScpmApiContract.Method.REGISTER)) == null) ? null : jsonElementM22587A3.mo3828t(), (c13113qM22589C == null || (jsonElementM22587A2 = c13113qM22589C.m22587A("bank")) == null) ? null : jsonElementM22587A2.mo3828t(), ((c13113qM22589C == null || (jsonElementM22587A = c13113qM22589C.m22587A("index")) == null) && (c13113qM22589C == null || (jsonElementM22587A = c13113qM22589C.m22587A("pcrIndex")) == null)) ? null : Integer.valueOf(jsonElementM22587A.mo3823l()), str4, str5));
                }
            }
            for (C10770a c10770a : arrayList) {
                String str7 = c10770a.f42951a;
                String str8 = c10770a.f42959i;
                String str9 = c10770a.f42952b;
                if (str7.equalsIgnoreCase("measurement")) {
                    String str10 = c10770a.f42953c;
                    if (str10 == null || (string = AbstractC12165o.m21669X(str10).toString()) == null) {
                        strM21692m = str2;
                    } else {
                        String lowerCase5 = string.toLowerCase(Locale.ROOT);
                        AbstractC6405j.m14277e(lowerCase5, "toLowerCase(...)");
                        strM21692m = AbstractC12172v.m21692m(AbstractC12172v.m21692m(lowerCase5, '-', '_'), ' ', '_');
                        if (strM21692m.length() <= 0) {
                            strM21692m = str2;
                        }
                    }
                    if (strM21692m == null) {
                        String lowerCase6 = AbstractC12165o.m21669X(str9).toString().toLowerCase(Locale.ROOT);
                        AbstractC6405j.m14277e(lowerCase6, "toLowerCase(...)");
                        strM21692m = (AbstractC12172v.m21694o(lowerCase6, "mr", z11) || AbstractC12172v.m21694o(lowerCase6, "rtmr", z11) || AbstractC12172v.m21694o(lowerCase6, "tdx", z11)) ? "tdx_quote" : AbstractC12172v.m21694o(lowerCase6, "pcr", z11) ? "tpm_pcr" : "";
                    }
                    if (f42960a.contains(strM21692m)) {
                        str2 = null;
                    } else {
                        if (strM21692m.equals("tdx_quote")) {
                            String str11 = c10770a.f42954d;
                            if (str11 == null && (str11 = c10770a.f42955e) == null) {
                                str11 = str9;
                            }
                            byte[] bArr = (byte[]) c5031p.f23750f;
                            String lowerCase7 = str11.toLowerCase(Locale.ROOT);
                            AbstractC6405j.m14277e(lowerCase7, "toLowerCase(...)");
                            switch (lowerCase7.hashCode()) {
                                case -1670165722:
                                    if (lowerCase7.equals("tdxmrowner")) {
                                        bArrM15697n = AbstractC7329l.m15697n(232, 280, bArr);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case -1446657315:
                                    if (lowerCase7.equals("tdxmrtd")) {
                                        bArrM15697n = AbstractC7329l.m15697n(136, LlmServiceConst.Error.Code.DEVICE_WATCH_NOT_SUPPORT_TASK_ERROR, bArr);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case -1107137593:
                                    if (lowerCase7.equals("tdattributes")) {
                                        bArrM15697n = AbstractC7329l.m15697n(MOCRLang.KANNADA, 128, bArr);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case -1065582301:
                                    if (lowerCase7.equals("mrseam")) {
                                        bArrM15697n = AbstractC7329l.m15697n(16, 64, bArr);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case -954091894:
                                    if (lowerCase7.equals("tdxmrconfigid")) {
                                        bArrM15697n = AbstractC7329l.m15697n(LlmServiceConst.Error.Code.DEVICE_WATCH_NOT_SUPPORT_TASK_ERROR, 232, bArr);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case -717100340:
                                    if (lowerCase7.equals("teetcbsvn")) {
                                        bArrM15697n = AbstractC7329l.m15697n(0, 16, bArr);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case -416653182:
                                    if (lowerCase7.equals("mrconfigid")) {
                                        bArrM15697n = AbstractC7329l.m15697n(LlmServiceConst.Error.Code.DEVICE_WATCH_NOT_SUPPORT_TASK_ERROR, 232, bArr);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case -131034667:
                                    if (lowerCase7.equals("seamattributes")) {
                                        bArrM15697n = AbstractC7329l.m15697n(112, MOCRLang.KANNADA, bArr);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case 3360469:
                                    if (lowerCase7.equals("mrtd")) {
                                        bArrM15697n = AbstractC7329l.m15697n(136, LlmServiceConst.Error.Code.DEVICE_WATCH_NOT_SUPPORT_TASK_ERROR, bArr);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case 3676058:
                                    if (lowerCase7.equals("xfam")) {
                                        bArrM15697n = AbstractC7329l.m15697n(128, 136, bArr);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case 108845481:
                                    if (lowerCase7.equals("rtmr0")) {
                                        bArrM12496c = c5031p.m12496c(0);
                                        bArrM15697n = bArrM12496c;
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case 108845482:
                                    if (lowerCase7.equals("rtmr1")) {
                                        bArrM12496c = c5031p.m12496c(1);
                                        bArrM15697n = bArrM12496c;
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case 108845483:
                                    if (lowerCase7.equals("rtmr2")) {
                                        bArrM15697n = c5031p.m12496c(2);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case 108845484:
                                    if (lowerCase7.equals("rtmr3")) {
                                        bArrM15697n = c5031p.m12496c(3);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case 121031920:
                                    if (lowerCase7.equals("mrownerconfig")) {
                                        bArrM15697n = AbstractC7329l.m15697n(280, 328, bArr);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case 1323541550:
                                    if (lowerCase7.equals("mrowner")) {
                                        bArrM15697n = AbstractC7329l.m15697n(232, 280, bArr);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                case 1331698475:
                                    if (lowerCase7.equals("tdxmrseam")) {
                                        bArrM15697n = AbstractC7329l.m15697n(16, 64, bArr);
                                    } else {
                                        bArrM15697n = null;
                                    }
                                    break;
                                default:
                                    bArrM15697n = null;
                                    break;
                            }
                            if (bArrM15697n == null) {
                                throw new C8251j(null, AbstractC2834b.m8494k("unknown TDX quote field '", str11, "' for '", str9, "'"));
                            }
                            strM15670D = AbstractC7329l.m15670D(bArrM15697n, "", new C10397c(2), 30);
                        } else {
                            if (!strM21692m.equals("tpm_pcr")) {
                                AbstractC4012c.m11454f("MeasurementVerifier", AbstractC2834b.m8494k("measurement '", str9, "' kind '", strM21692m, "' not verifiable"), null);
                                return false;
                            }
                            Integer numM21695p = c10770a.f42957g;
                            if (numM21695p == null) {
                                String lowerCase8 = AbstractC12165o.m21669X(str9).toString().toLowerCase(Locale.ROOT);
                                AbstractC6405j.m14277e(lowerCase8, "toLowerCase(...)");
                                numM21695p = AbstractC12172v.m21695p(AbstractC12165o.m21655J(lowerCase8, "pcr"));
                                if (numM21695p == null) {
                                    throw new C8251j(null, AbstractC2834b.m8493j("PCR index is required for measurement '", str9, "'"));
                                }
                            }
                            int iIntValue = numM21695p.intValue();
                            String strM20108b = m20108b(c10770a.f42956f);
                            if (strM20108b == null) {
                                strM20108b = m20108b(c10770a.f42958h);
                            }
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    C10394e c10394e = (C10394e) next;
                                    if (c10394e.f41622b != iIntValue || !AbstractC6405j.m14274b(m20108b(c10394e.f41621a), strM20108b)) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            C10394e c10394e2 = (C10394e) next;
                            if (c10394e2 == null) {
                                throw new C8251j(null, "PCR[" + strM20108b + ":" + iIntValue + "] not present in TPM quote evidence");
                            }
                            strM15670D = AbstractC7329l.m15670D(c10394e2.f41623c, "", new C10397c(3), 30);
                        }
                        if (!AbstractC12172v.m21687h(strM15670D, str8, true)) {
                            StringBuilder sbM17555p = AbstractC8471a.m17555p("measurement '", str9, "' mismatch: got ", strM15670D, " want ");
                            sbM17555p.append(str8);
                            AbstractC4012c.m11454f("MeasurementVerifier", sbM17555p.toString(), null);
                            return false;
                        }
                        str2 = null;
                        z9 = true;
                        z11 = false;
                    }
                }
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: b */
    public static String m20108b(String str) {
        String string;
        if (str == null || (string = AbstractC12165o.m21669X(str).toString()) == null) {
            return null;
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        String strM21691l = AbstractC12172v.m21691l(lowerCase, "-", "", false);
        if (strM21691l.length() > 0) {
            return strM21691l;
        }
        return null;
    }
}
