package p475ub;

import cc.C1622d;
import cc.C1623e;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p578y9.AbstractC12315b1;
import r50.C8886s;

/* JADX INFO: renamed from: ub.x */
/* JADX INFO: loaded from: classes.dex */
public final class C10363x {

    /* JADX INFO: renamed from: b */
    public static final Pattern f41538b = Pattern.compile("-----BEGIN ([A-Z ]+)-----");

    /* JADX INFO: renamed from: c */
    public static final Pattern f41539c = Pattern.compile("-----END ([A-Z ]+)-----");

    /* JADX INFO: renamed from: a */
    public BufferedReader f41540a;

    /* JADX INFO: renamed from: a */
    public final C8886s m19625a() throws IOException {
        byte[] bArrM3472a = null;
        StringBuilder sb2 = null;
        String str = null;
        while (true) {
            String line = this.f41540a.readLine();
            if (line == null) {
                AbstractC12315b1.m21845a(str == null, "missing end tag (%s)", str);
                return null;
            }
            if (sb2 == null) {
                Matcher matcher = f41538b.matcher(line);
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    if (strGroup.equals("PRIVATE KEY")) {
                        sb2 = new StringBuilder();
                        str = strGroup;
                    }
                }
            } else {
                Matcher matcher2 = f41539c.matcher(line);
                if (matcher2.matches()) {
                    String strGroup2 = matcher2.group(1);
                    AbstractC12315b1.m21845a(strGroup2.equals(str), "end tag (%s) doesn't match begin tag (%s)", strGroup2, str);
                    String string = sb2.toString();
                    if (string != null) {
                        try {
                            bArrM3472a = C1623e.f6569d.m3472a(string);
                        } catch (IllegalArgumentException e2) {
                            if (!(e2.getCause() instanceof C1622d)) {
                                throw e2;
                            }
                            bArrM3472a = C1623e.f6570e.m3472a(string.trim());
                        }
                    }
                    C8886s c8886s = new C8886s();
                    str.getClass();
                    bArrM3472a.getClass();
                    c8886s.f37036a = bArrM3472a;
                    return c8886s;
                }
                sb2.append(line);
            }
        }
    }
}
