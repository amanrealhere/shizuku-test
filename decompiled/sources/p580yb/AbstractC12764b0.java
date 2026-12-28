package p580yb;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.math.BigDecimal;
import java.net.URI;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Arrays;
import java.util.HashSet;
import p088d9.C3977g;
import p372pb.C8215c;
import p475ub.C10358s;
import p475ub.C10363x;
import r50.C8886s;
import sb.AbstractC9430a;

/* JADX INFO: renamed from: yb.b0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12764b0 {

    /* JADX INFO: renamed from: a */
    public static final URI f47204a = URI.create("https://oauth2.googleapis.com/token");

    /* JADX INFO: renamed from: b */
    public static final C8215c f47205b;

    /* JADX INFO: renamed from: c */
    public static final C12762a0 f47206c;

    /* JADX INFO: renamed from: d */
    public static final C3977g f47207d;

    /* JADX INFO: renamed from: e */
    public static final String f47208e;

    /* JADX INFO: renamed from: f */
    public static final String f47209f;

    /* JADX INFO: renamed from: g */
    public static final HashSet f47210g;

    static {
        URI.create("https://oauth2.googleapis.com/revoke");
        URI.create("https://accounts.google.com/o/oauth2/auth");
        f47205b = new C8215c(null, null);
        f47206c = new C12762a0();
        f47207d = AbstractC9430a.f38824a;
        f47208e = "%sExpected value %s not found.";
        f47209f = "%sExpected %s value %s of wrong type.";
        f47210g = new HashSet(Arrays.asList(500, 503, 408, 429));
    }

    /* JADX INFO: renamed from: a */
    public static PrivateKey m22269a(String str) throws IOException {
        StringReader stringReader = new StringReader(str);
        C10363x c10363x = new C10363x();
        BufferedReader bufferedReader = new BufferedReader(stringReader);
        c10363x.f41540a = bufferedReader;
        try {
            C8886s c8886sM19625a = c10363x.m19625a();
            bufferedReader.close();
            if (c8886sM19625a == null) {
                throw new IOException("Invalid PKCS#8 data.");
            }
            try {
                return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec((byte[]) c8886sM19625a.f37036a));
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e2) {
                throw new IOException("Unexpected exception reading PKCS#8 data", e2);
            }
        } catch (Throwable th2) {
            c10363x.f41540a.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m22270b(C10358s c10358s) throws IOException {
        Object obj = c10358s.get("expires_in");
        if (obj == null) {
            throw new IOException(String.format(f47208e, "Error parsing token refresh response. ", "expires_in"));
        }
        if (obj instanceof BigDecimal) {
            return ((BigDecimal) obj).intValueExact();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        throw new IOException(String.format(f47209f, "Error parsing token refresh response. ", "integer", "expires_in"));
    }

    /* JADX INFO: renamed from: c */
    public static String m22271c(C10358s c10358s, String str) throws IOException {
        Object obj = c10358s.get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new IOException(String.format(f47209f, "Error parsing token refresh response. ", TextConst.KEY_PARAM_STRING, str));
    }

    /* JADX INFO: renamed from: d */
    public static String m22272d(C10358s c10358s, String str, String str2) throws IOException {
        Object obj = c10358s.get(str);
        if (obj == null) {
            throw new IOException(String.format(f47208e, str2, str));
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new IOException(String.format(f47209f, str2, TextConst.KEY_PARAM_STRING, str));
    }
}
