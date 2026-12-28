package p430rr;

import io.grpc.Metadata;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import p403qr.AbstractC8631h0;
import p403qr.C8612b1;
import p403qr.C8668t1;

/* JADX INFO: renamed from: rr.l1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9051l1 extends AbstractC8979b {

    /* JADX INFO: renamed from: v */
    public static final C8612b1 f37577v = AbstractC8631h0.m17766a(":status", new C9035j(12));

    /* JADX INFO: renamed from: r */
    public C8668t1 f37578r;

    /* JADX INFO: renamed from: s */
    public Metadata f37579s;

    /* JADX INFO: renamed from: t */
    public Charset f37580t;

    /* JADX INFO: renamed from: u */
    public boolean f37581u;

    /* JADX INFO: renamed from: i */
    public static Charset m18377i(Metadata metadata) {
        String str = (String) metadata.m13226c(AbstractC9023h1.f37433i);
        if (str != null) {
            String[] strArrSplit = str.split("charset=", 2);
            try {
                return Charset.forName(strArrSplit[strArrSplit.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return StandardCharsets.UTF_8;
    }

    /* JADX INFO: renamed from: j */
    public static C8668t1 m18378j(Metadata metadata) {
        char cCharAt;
        Integer num = (Integer) metadata.m13226c(f37577v);
        if (num == null) {
            return C8668t1.f36456l.m17841h("Missing HTTP status code");
        }
        String str = (String) metadata.m13226c(AbstractC9023h1.f37433i);
        if (str != null && 16 <= str.length()) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.startsWith("application/grpc") && (lowerCase.length() == 16 || (cCharAt = lowerCase.charAt(16)) == '+' || cCharAt == ';')) {
                return null;
            }
        }
        C8668t1 c8668t1M18319f = AbstractC9023h1.m18319f(num.intValue());
        return str == null ? c8668t1M18319f.m17838b("missing content-type in response headers") : c8668t1M18319f.m17838b("invalid content-type: ".concat(str));
    }
}
