package p578y9;

import com.google.gson.JsonElement;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.io.Serializable;
import java.math.BigDecimal;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p004a3.C0079g;
import p376pp.C8250i;
import p484uq.C10397c;
import p610zc.C13109m;
import p610zc.C13112p;
import p610zc.C13113q;
import p610zc.C13115s;

/* JADX INFO: renamed from: y9.ra */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12611ra {
    /* JADX INFO: renamed from: a */
    public static String m22136a(String str) {
        StringBuilder sb2 = new StringBuilder(str.length() + 2);
        sb2.append('\"');
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '\"') {
                sb2.append("\\\"");
            } else if (cCharAt != '\\') {
                sb2.append(cCharAt);
            } else {
                sb2.append("\\\\");
            }
        }
        sb2.append('\"');
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static String m22137b(JsonElement jsonElement) throws C8250i {
        jsonElement.getClass();
        if (jsonElement instanceof C13112p) {
            return "null";
        }
        if (!(jsonElement instanceof C13115s)) {
            if (jsonElement instanceof C13109m) {
                return AbstractC2834b.m8493j("[", AbstractC7332o.m15727O(jsonElement.m3824m(), ",", null, null, new C10397c(5), 30), "]");
            }
            if (jsonElement instanceof C13113q) {
                return AbstractC2834b.m8493j("{", AbstractC7332o.m15727O(AbstractC7332o.m15754p0(jsonElement.m3825q().f48318a.entrySet(), new C0079g(24)), ",", null, null, new C10397c(4), 30), ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
            }
            throw new C8250i("Unsupported JSON element for TUF canonicalization", 0);
        }
        C13115s c13115sM3826r = jsonElement.m3826r();
        Serializable serializable = c13115sM3826r.f48319a;
        if (serializable instanceof Boolean) {
            return String.valueOf(c13115sM3826r.mo3820h());
        }
        if (!(serializable instanceof Number)) {
            if (!(serializable instanceof String)) {
                return "null";
            }
            String strMo3828t = c13115sM3826r.mo3828t();
            AbstractC6405j.m14277e(strMo3828t, "getAsString(...)");
            return m22136a(strMo3828t);
        }
        BigDecimal bigDecimalMo3819f = c13115sM3826r.mo3819f();
        if (bigDecimalMo3819f.scale() <= 0) {
            String string = bigDecimalMo3819f.toBigInteger().toString();
            AbstractC6405j.m14275c(string);
            return string;
        }
        String plainString = bigDecimalMo3819f.stripTrailingZeros().toPlainString();
        AbstractC6405j.m14275c(plainString);
        return plainString;
    }
}
