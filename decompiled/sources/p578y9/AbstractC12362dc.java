package p578y9;

import com.google.gson.JsonElement;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;
import p610zc.C13113q;
import p610zc.C13115s;

/* JADX INFO: renamed from: y9.dc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12362dc {
    /* JADX INFO: renamed from: a */
    public static final String m21886a(C13113q c13113q, String str) {
        String strMo3828t;
        AbstractC6405j.m14278f(c13113q, "<this>");
        JsonElement jsonElementM22587A = c13113q.m22587A(str);
        if (jsonElementM22587A != null) {
            if (!(jsonElementM22587A instanceof C13115s)) {
                jsonElementM22587A = null;
            }
            if (jsonElementM22587A != null && (strMo3828t = jsonElementM22587A.mo3828t()) != null && !AbstractC12165o.m21648C(strMo3828t)) {
                return strMo3828t;
            }
        }
        return null;
    }
}
