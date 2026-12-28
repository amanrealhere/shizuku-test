package cd;

import java.io.IOException;
import java.util.Locale;
import java.util.StringTokenizer;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;

/* JADX INFO: renamed from: cd.e1 */
/* JADX INFO: loaded from: classes.dex */
public class C1640e1 extends AbstractC13102g0 {
    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        if (c5412a.mo3509g0() == EnumC5413b.NULL) {
            c5412a.mo3505W();
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(c5412a.mo3507a0(), "_");
        String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        if (strNextToken2 == null && strNextToken3 == null) {
            return new Locale(strNextToken);
        }
        return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        Locale locale = (Locale) obj;
        c5414c.mo3527T(locale == null ? null : locale.toString());
    }
}
