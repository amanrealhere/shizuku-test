package p578y9;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;
import p489uw.C10473f;
import p533ww.AbstractC11546r;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: y9.pc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12577pc {
    /* JADX INFO: renamed from: a */
    public static final String m22093a(C10473f c10473f) {
        AbstractC6405j.m14278f(c10473f, "<this>");
        String strM19776b = c10473f.m19776b();
        AbstractC6405j.m14277e(strM19776b, "asString(...)");
        if (!AbstractC11546r.f44654a.contains(strM19776b)) {
            for (int i11 = 0; i11 < strM19776b.length(); i11++) {
                char cCharAt = strM19776b.charAt(i11);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            if (strM19776b.length() != 0 && Character.isJavaIdentifierStart(strM19776b.codePointAt(0))) {
                String strM19776b2 = c10473f.m19776b();
                AbstractC6405j.m14277e(strM19776b2, "asString(...)");
                return strM19776b2;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        String strM19776b3 = c10473f.m19776b();
        AbstractC6405j.m14277e(strM19776b3, "asString(...)");
        sb2.append("`".concat(strM19776b3));
        sb2.append('`');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static final String m22094b(String lowerRendered, String upperRendered, Function0 function0, Function0 function1, Function1 escape) {
        AbstractC6405j.m14278f(lowerRendered, "lowerRendered");
        AbstractC6405j.m14278f(upperRendered, "upperRendered");
        AbstractC6405j.m14278f(escape, "escape");
        String str = (String) function0.invoke();
        String strM22096d = m22096d(lowerRendered, AbstractC10177l0.m19441g(str, "Mutable"), upperRendered, str, AbstractC10177l0.m19441g(str, "(Mutable)"));
        if (strM22096d != null) {
            return strM22096d;
        }
        String strM22096d2 = m22096d(lowerRendered, str.concat("MutableMap.MutableEntry"), upperRendered, str.concat("Map.Entry"), str.concat("(Mutable)Map.(Mutable)Entry"));
        if (strM22096d2 != null) {
            return strM22096d2;
        }
        String str2 = (String) function1.invoke();
        StringBuilder sbM170v = AbstractC0073a.m170v(str2);
        sbM170v.append((String) escape.invoke("Array<"));
        String string = sbM170v.toString();
        StringBuilder sbM170v2 = AbstractC0073a.m170v(str2);
        sbM170v2.append((String) escape.invoke("Array<out "));
        String string2 = sbM170v2.toString();
        StringBuilder sbM170v3 = AbstractC0073a.m170v(str2);
        sbM170v3.append((String) escape.invoke("Array<(out) "));
        String strM22096d3 = m22096d(lowerRendered, string, upperRendered, string2, sbM170v3.toString());
        if (strM22096d3 != null) {
            return strM22096d3;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final String m22095c(List list) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C10473f c10473f = (C10473f) it.next();
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(m22093a(c10473f));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static final String m22096d(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        AbstractC6405j.m14278f(lowerRendered, "lowerRendered");
        AbstractC6405j.m14278f(lowerPrefix, "lowerPrefix");
        AbstractC6405j.m14278f(upperRendered, "upperRendered");
        AbstractC6405j.m14278f(upperPrefix, "upperPrefix");
        AbstractC6405j.m14278f(foldedPrefix, "foldedPrefix");
        if (!AbstractC12172v.m21694o(lowerRendered, lowerPrefix, false) || !AbstractC12172v.m21694o(upperRendered, upperPrefix, false)) {
            return null;
        }
        String strSubstring = lowerRendered.substring(lowerPrefix.length());
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        String strSubstring2 = upperRendered.substring(upperPrefix.length());
        AbstractC6405j.m14277e(strSubstring2, "substring(...)");
        String strConcat = foldedPrefix.concat(strSubstring);
        if (strSubstring.equals(strSubstring2)) {
            return strConcat;
        }
        if (!m22097e(strSubstring, strSubstring2)) {
            return null;
        }
        return strConcat + '!';
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m22097e(String lower, String upper) {
        AbstractC6405j.m14278f(lower, "lower");
        AbstractC6405j.m14278f(upper, "upper");
        if (lower.equals(AbstractC12172v.m21691l(upper, "?", "", false))) {
            return true;
        }
        if (AbstractC12172v.m21686g(upper, "?", false) && AbstractC6405j.m14274b(lower.concat("?"), upper)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(lower);
        sb2.append(")?");
        return AbstractC6405j.m14274b(sb2.toString(), upper);
    }
}
