package ee;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.regex.Pattern;
import p004a3.C0080h;

/* JADX INFO: renamed from: ee.i */
/* JADX INFO: loaded from: classes.dex */
public final class C4242i extends AbstractC4254u {

    /* JADX INFO: renamed from: f */
    public static final Pattern f21443f = Pattern.compile(",");

    @Override // ee.AbstractC4254u
    /* JADX INFO: renamed from: e */
    public final AbstractC4251r mo11717e(C0080h c0080h) {
        String[] strArr;
        String[] strArr2;
        String str;
        String str2;
        String str3;
        String strM11728a = AbstractC4254u.m11728a(c0080h);
        if (!strM11728a.startsWith("mailto:") && !strM11728a.startsWith("MAILTO:")) {
            if (!C4243j.f21444f.matcher(strM11728a).matches() || strM11728a.indexOf(64) < 0) {
                return null;
            }
            return new C4241h(new String[]{strM11728a}, null, null, null, null);
        }
        String strSubstring = strM11728a.substring(7);
        int iIndexOf = strSubstring.indexOf(63);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        try {
            try {
                String strDecode = URLDecoder.decode(strSubstring, "UTF-8");
                boolean zIsEmpty = strDecode.isEmpty();
                Pattern pattern = f21443f;
                String[] strArrSplit = !zIsEmpty ? pattern.split(strDecode) : null;
                HashMap mapM11733g = AbstractC4254u.m11733g(strM11728a);
                if (mapM11733g != null) {
                    if (strArrSplit == null && (str3 = (String) mapM11733g.get("to")) != null) {
                        strArrSplit = pattern.split(str3);
                    }
                    String str4 = (String) mapM11733g.get("cc");
                    String[] strArrSplit2 = str4 != null ? pattern.split(str4) : null;
                    String str5 = (String) mapM11733g.get("bcc");
                    String[] strArrSplit3 = str5 != null ? pattern.split(str5) : null;
                    String str6 = (String) mapM11733g.get("subject");
                    str2 = (String) mapM11733g.get("body");
                    strArr = strArrSplit2;
                    strArr2 = strArrSplit3;
                    str = str6;
                } else {
                    strArr = null;
                    strArr2 = null;
                    str = null;
                    str2 = null;
                }
                return new C4241h(strArrSplit, strArr, strArr2, str, str2);
            } catch (UnsupportedEncodingException e2) {
                throw new IllegalStateException(e2);
            }
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
