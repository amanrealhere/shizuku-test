package p578y9;

import com.google.gson.JsonElement;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.sec.spac.core.domain.model.PublicKey;
import com.sec.spac.shaded.google.protobuf.C3517x1;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import p376pp.C8250i;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p610zc.C13109m;
import p610zc.C13113q;

/* JADX INFO: renamed from: y9.wa */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12701wa {
    /* JADX INFO: renamed from: a */
    public static C3520y1 m22209a(String str) throws C8250i {
        if (str == null || AbstractC12165o.m21648C(str)) {
            return null;
        }
        try {
            Instant instant = Instant.parse(str);
            C3517x1 c3517x1M10761x = C3520y1.m10761x();
            c3517x1M10761x.m10753f(instant.getEpochSecond());
            int nano = instant.getNano();
            c3517x1M10761x.m10468c();
            C3520y1.m10759t((C3520y1) c3517x1M10761x.f19181b, nano);
            return (C3520y1) c3517x1M10761x.m10466a();
        } catch (Exception unused) {
            throw new C8250i("Invalid notBefore timestamp: ".concat(str), 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0066  */
    /* JADX INFO: renamed from: b */
    public static List m22210b(String str) throws C8250i {
        String strMo3828t;
        JsonElement jsonElementM22587A;
        String strMo3828t2;
        JsonElement jsonElementM22587A2;
        String strMo3828t3;
        String strMo3828t4;
        String strMo3828t5;
        PublicKey publicKey;
        JsonElement jsonElementM22163c = AbstractC12634sf.m22163c(str);
        boolean z9 = jsonElementM22163c instanceof C13113q;
        PublicKey publicKey2 = null;
        publicKey2 = null;
        publicKey2 = null;
        publicKey2 = null;
        if (!z9 || !jsonElementM22163c.m3825q().f48318a.containsKey("keys")) {
            if (!z9 || !jsonElementM22163c.m3825q().f48318a.containsKey("keyId")) {
                return C7339v.f30921a;
            }
            C13113q c13113qM3825q = jsonElementM22163c.m3825q();
            JsonElement jsonElementM22587A3 = c13113qM3825q.m22587A("keyId");
            if (jsonElementM22587A3 != null && (strMo3828t = jsonElementM22587A3.mo3828t()) != null && (jsonElementM22587A = c13113qM3825q.m22587A("keyValue")) != null && (strMo3828t2 = jsonElementM22587A.mo3828t()) != null) {
                byte[] bytes = strMo3828t2.getBytes(AbstractC12151a.f46090a);
                AbstractC6405j.m14277e(bytes, "getBytes(...)");
                JsonElement jsonElementM22587A4 = c13113qM3825q.m22587A("algorithm");
                String strMo3828t6 = jsonElementM22587A4 != null ? jsonElementM22587A4.mo3828t() : null;
                String str2 = strMo3828t6 != null ? strMo3828t6 : "";
                JsonElement jsonElementM22587A5 = c13113qM3825q.m22587A("notBefore");
                publicKey2 = new PublicKey(strMo3828t, bytes, str2, m22209a(jsonElementM22587A5 != null ? jsonElementM22587A5.mo3828t() : null));
            }
            return AbstractC7333p.m15781k(publicKey2);
        }
        C13109m c13109mM22588B = jsonElementM22163c.m3825q().m22588B("keys");
        AbstractC6405j.m14277e(c13109mM22588B, "getAsJsonArray(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = c13109mM22588B.f48316a.iterator();
        while (it.hasNext()) {
            C13113q c13113qM3825q2 = ((JsonElement) it.next()).m3825q();
            if ((c13113qM3825q2.f48318a.containsKey(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS) && !AbstractC12172v.m21687h(c13113qM3825q2.m22587A(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS).mo3828t(), "active", true)) || (jsonElementM22587A2 = c13113qM3825q2.m22587A("keyId")) == null || (strMo3828t3 = jsonElementM22587A2.mo3828t()) == null) {
                publicKey = null;
            } else {
                C13113q c13113qM22589C = c13113qM3825q2.m22589C("key");
                if (c13113qM22589C == null) {
                    c13113qM22589C = c13113qM3825q2;
                }
                JsonElement jsonElementM22587A6 = c13113qM22589C.m22587A("algorithm");
                String strMo3828t7 = jsonElementM22587A6 != null ? jsonElementM22587A6.mo3828t() : null;
                if (strMo3828t7 == null) {
                    strMo3828t7 = "";
                }
                JsonElement jsonElementM22587A7 = c13113qM22589C.m22587A("keyRaw");
                if (jsonElementM22587A7 == null || (strMo3828t4 = jsonElementM22587A7.mo3828t()) == null) {
                    JsonElement jsonElementM22587A8 = c13113qM22589C.m22587A("keyValue");
                    strMo3828t4 = jsonElementM22587A8 != null ? jsonElementM22587A8.mo3828t() : null;
                    if (strMo3828t4 == null) {
                        publicKey = null;
                    }
                }
                JsonElement jsonElementM22587A9 = c13113qM3825q2.m22587A("validFrom");
                if (jsonElementM22587A9 == null || (strMo3828t5 = jsonElementM22587A9.mo3828t()) == null) {
                    JsonElement jsonElementM22587A10 = c13113qM3825q2.m22587A("valid_from");
                    strMo3828t5 = jsonElementM22587A10 != null ? jsonElementM22587A10.mo3828t() : null;
                    if (strMo3828t5 == null) {
                        JsonElement jsonElementM22587A11 = c13113qM3825q2.m22587A("notBefore");
                        strMo3828t5 = jsonElementM22587A11 != null ? jsonElementM22587A11.mo3828t() : null;
                    }
                }
                C3520y1 c3520y1M22209a = m22209a(strMo3828t5);
                byte[] bytes2 = strMo3828t4.getBytes(AbstractC12151a.f46090a);
                AbstractC6405j.m14277e(bytes2, "getBytes(...)");
                publicKey = new PublicKey(strMo3828t3, bytes2, strMo3828t7, c3520y1M22209a);
            }
            if (publicKey != null) {
                arrayList.add(publicKey);
            }
        }
        return arrayList;
    }
}
