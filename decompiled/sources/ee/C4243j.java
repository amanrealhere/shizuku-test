package ee;

import java.util.regex.Pattern;
import p004a3.C0080h;

/* JADX INFO: renamed from: ee.j */
/* JADX INFO: loaded from: classes.dex */
public final class C4243j extends AbstractC4228a {

    /* JADX INFO: renamed from: f */
    public static final Pattern f21444f = Pattern.compile("[a-zA-Z0-9@.!#$%&'*+\\-/=?^_`{|}~]+");

    @Override // ee.AbstractC4254u
    /* JADX INFO: renamed from: e */
    public final AbstractC4251r mo11717e(C0080h c0080h) {
        String[] strArrM11729b;
        String strM11728a = AbstractC4254u.m11728a(c0080h);
        if (!strM11728a.startsWith("MATMSG:") || (strArrM11729b = AbstractC4254u.m11729b("TO:", strM11728a, ';', true)) == null) {
            return null;
        }
        for (String str : strArrM11729b) {
            if (str == null || !f21444f.matcher(str).matches() || str.indexOf(64) < 0) {
                return null;
            }
        }
        String[] strArrM11729b2 = AbstractC4254u.m11729b("SUB:", strM11728a, ';', false);
        String str2 = strArrM11729b2 == null ? null : strArrM11729b2[0];
        String[] strArrM11729b3 = AbstractC4254u.m11729b("BODY:", strM11728a, ';', false);
        return new C4241h(strArrM11729b, null, null, str2, strArrM11729b3 != null ? strArrM11729b3[0] : null);
    }
}
