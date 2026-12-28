package ee;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p004a3.C0080h;

/* JADX INFO: renamed from: ee.o */
/* JADX INFO: loaded from: classes.dex */
public final class C4248o extends AbstractC4254u {

    /* JADX INFO: renamed from: f */
    public static final Pattern f21466f = Pattern.compile("geo:([\\-0-9.]+),([\\-0-9.]+)(?:,([\\-0-9.]+))?(?:\\?(.*))?", 2);

    @Override // ee.AbstractC4254u
    /* JADX INFO: renamed from: e */
    public final AbstractC4251r mo11717e(C0080h c0080h) {
        Matcher matcher = f21466f.matcher(AbstractC4254u.m11728a(c0080h));
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(4);
        try {
            double d11 = Double.parseDouble(matcher.group(1));
            if (d11 <= 90.0d && d11 >= -90.0d) {
                double d12 = Double.parseDouble(matcher.group(2));
                if (d12 <= 180.0d && d12 >= -180.0d) {
                    double d13 = 0.0d;
                    if (matcher.group(3) != null) {
                        double d14 = Double.parseDouble(matcher.group(3));
                        if (d14 < 0.0d) {
                            return null;
                        }
                        d13 = d14;
                    }
                    return new C4247n(d11, d12, d13, strGroup);
                }
                return null;
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
