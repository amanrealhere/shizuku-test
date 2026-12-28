package ee;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p004a3.C0080h;

/* JADX INFO: renamed from: ee.y */
/* JADX INFO: loaded from: classes.dex */
public final class C4258y extends AbstractC4254u {

    /* JADX INFO: renamed from: f */
    public static final Pattern f21494f = Pattern.compile("[-._~:/?#\\[\\]@!$&'()*+,;=%A-Za-z0-9]+");

    /* JADX INFO: renamed from: g */
    public static final Pattern f21495g = Pattern.compile(":/*([^/@]+)@[^/]+");

    /* JADX INFO: renamed from: h */
    public static final Pattern f21496h = Pattern.compile("[a-zA-Z][a-zA-Z0-9+-.]+:");

    /* JADX INFO: renamed from: i */
    public static final Pattern f21497i = Pattern.compile("([a-zA-Z0-9\\-]+\\.){1,6}[a-zA-Z]{2,}(:\\d{1,5})?(/|\\?|$)");

    /* JADX INFO: renamed from: h */
    public static boolean m11734h(String str) {
        if (str.contains(" ")) {
            return false;
        }
        Matcher matcher = f21496h.matcher(str);
        if (matcher.find() && matcher.start() == 0) {
            return true;
        }
        Matcher matcher2 = f21497i.matcher(str);
        return matcher2.find() && matcher2.start() == 0;
    }

    @Override // ee.AbstractC4254u
    /* JADX INFO: renamed from: e */
    public final AbstractC4251r mo11717e(C0080h c0080h) {
        String strEncode;
        String strM11728a = AbstractC4254u.m11728a(c0080h);
        if (strM11728a.startsWith("URL:") || strM11728a.startsWith("URI:")) {
            return new C4257x(strM11728a.substring(4).trim(), null);
        }
        if (strM11728a.startsWith("rcsbot:") || strM11728a.startsWith("RCSBOT:")) {
            return new C4257x(strM11728a.trim(), null);
        }
        if (strM11728a.startsWith("FIDO:") || strM11728a.startsWith("fido:")) {
            return null;
        }
        String strTrim = strM11728a.trim();
        if (!m11734h(strTrim) || f21495g.matcher(strTrim).find()) {
            return null;
        }
        Pattern pattern = f21494f;
        if (!pattern.matcher(strTrim).matches()) {
            try {
                strEncode = URLEncoder.encode(strTrim, "UTF-8");
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
                strEncode = null;
            }
            if (strEncode == null || !pattern.matcher(strEncode).matches()) {
                return null;
            }
        }
        return new C4257x(strTrim, null);
    }
}
