package p580yb;

import androidx.datastore.preferences.protobuf.C0374l;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p004a3.AbstractC0073a;
import p271kx.C6455o;
import p372pb.C8215c;
import p421rb.C8940a;
import q00.C8473c;
import t00.C9699a;

/* JADX INFO: renamed from: yb.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12787o extends AbstractC12798z {

    /* JADX INFO: renamed from: L */
    public final String f47322L;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC12787o(C9699a c9699a) {
        C12761a c12761a = (C12761a) c9699a.f40026b;
        String str = (String) c9699a.f40027c;
        super(c12761a);
        this.f47322L = str;
    }

    /* JADX INFO: renamed from: j */
    public static Map m22289j(String str, Map map) {
        map.getClass();
        HashMap map2 = new HashMap(map);
        if (str != null && !map.containsKey("x-goog-user-project")) {
            map2.put("x-goog-user-project", Collections.singletonList(str));
        }
        return Collections.unmodifiableMap(map2);
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC12787o m22290l(InputStream inputStream) throws IOException {
        AbstractC12787o abstractC12787oM22282o;
        C12762a0 c12762a0 = AbstractC12764b0.f47206c;
        inputStream.getClass();
        c12762a0.getClass();
        C8940a c8940a = (C8940a) new C8473c(AbstractC12764b0.f47207d).m17586x(inputStream, StandardCharsets.UTF_8, C8940a.class);
        String str = (String) c8940a.get("type");
        if (str == null) {
            throw new IOException("Error reading credentials from stream, 'type' field not specified.");
        }
        if ("authorized_user".equals(str)) {
            return C12784l0.m22287n(c8940a, c12762a0);
        }
        if ("service_account".equals(str)) {
            return C12778i0.m22282o(c8940a, c12762a0);
        }
        if ("gdch_service_account".equals(str)) {
            String str2 = (String) c8940a.get("ca_cert_path");
            C12785m c12785m = new C12785m();
            if (str2 == null || str2.isEmpty()) {
                c12785m.f47313a = new C8215c(null, null);
            } else {
                try {
                    FileInputStream fileInputStream = new FileInputStream(new File(str2));
                    C6455o c6455o = new C6455o(28, false);
                    c6455o.m14345B(fileInputStream);
                    c12785m.f47313a = c6455o.m14353h();
                } catch (IOException e2) {
                    throw new IOException(AbstractC0073a.m162n("Error reading certificate file from CA cert path, value '", str2, "': ", e2.getMessage()), e2);
                } catch (GeneralSecurityException e11) {
                    throw new IOException("Error initiating transport with certificate stream.", e11);
                }
            }
            String str3 = (String) c8940a.get("format_version");
            C12786n.m22288n(str3, "format_version");
            String str4 = (String) c8940a.get("project");
            C12786n.m22288n(str4, "project");
            String str5 = (String) c8940a.get("private_key_id");
            C12786n.m22288n(str5, "private_key_id");
            String str6 = (String) c8940a.get("private_key");
            C12786n.m22288n(str6, "private_key");
            String str7 = (String) c8940a.get("name");
            C12786n.m22288n(str7, "name");
            String str8 = (String) c8940a.get("token_uri");
            C12786n.m22288n(str8, "token_uri");
            String str9 = (String) c8940a.get("ca_cert_path");
            if (!"1".equals(str3)) {
                throw new IOException("Only format version 1 is supported.");
            }
            try {
                URI uri = new URI(str8);
                C12783l c12783l = new C12783l(0);
                c12783l.f47303d = str4;
                c12783l.f47304e = str5;
                c12783l.f47300H = uri;
                c12783l.f47306s = str7;
                c12783l.f47302M = str9;
                c12783l.f47301L = c12785m;
                c12783l.f47305f = AbstractC12764b0.m22269a(str6);
                return new C12786n(c12783l);
            } catch (URISyntaxException unused) {
                throw new IOException("Token server URI specified in 'token_uri' could not be parsed.");
            }
        }
        if (!"external_account".equals(str)) {
            if ("external_account_authorized_user".equals(str)) {
                String str10 = (String) c8940a.get("audience");
                String str11 = (String) c8940a.get("refresh_token");
                String str12 = (String) c8940a.get("token_url");
                String str13 = (String) c8940a.get("token_info_url");
                String str14 = (String) c8940a.get("revoke_url");
                String str15 = (String) c8940a.get("client_id");
                String str16 = (String) c8940a.get("client_secret");
                String str17 = (String) c8940a.get("quota_project_id");
                C12773g c12773g = new C12773g(0);
                c12773g.f47230e = str10;
                c12773g.f47232s = str12;
                c12773g.f47225H = str13;
                c12773g.f47226L = str14;
                c12773g.f47227M = str15;
                c12773g.f47228Q = str16;
                c12773g.f47231f = str11;
                c12773g.f47229d = c12762a0;
                c12773g.f40027c = str17;
                return new C12775h(c12773g);
            }
            if (!"impersonated_service_account".equals(str)) {
                throw new IOException(AbstractC2834b.m8493j("Error reading credentials from stream, 'type' value '", str, "' not recognized. Expecting 'authorized_user' or 'service_account'."));
            }
            try {
                String str18 = (String) c8940a.get("service_account_impersonation_url");
                List list = c8940a.containsKey("delegates") ? (List) c8940a.get("delegates") : null;
                Map map = (Map) c8940a.get("source_credentials");
                String str19 = (String) map.get("type");
                String str20 = (String) c8940a.get("quota_project_id");
                String strM22292n = C12793u.m22292n(str18);
                if ("authorized_user".equals(str19)) {
                    abstractC12787oM22282o = C12784l0.m22287n(map, c12762a0);
                } else {
                    if (!"service_account".equals(str19)) {
                        throw new IOException(AbstractC2834b.m8493j("A credential of type ", str19, " is not supported as source credential for impersonation."));
                    }
                    abstractC12787oM22282o = C12778i0.m22282o(map, c12762a0);
                }
                C12792t c12792t = new C12792t(0);
                c12792t.f47329H = 3600;
                c12792t.f47332Q = Calendar.getInstance();
                c12792t.f47333d = abstractC12787oM22282o;
                c12792t.f47334e = strM22292n;
                c12792t.f47335f = list;
                c12792t.f47336s = new ArrayList();
                c12792t.f47329H = 3600;
                c12792t.f47330L = c12762a0;
                c12792t.f40027c = str20;
                c12792t.f47331M = str18;
                return new C12793u(c12792t);
            } catch (ClassCastException | IllegalArgumentException | NullPointerException e12) {
                throw new C0374l("An invalid input stream was provided.", e12);
            }
        }
        String str21 = (String) c8940a.get("audience");
        String str22 = (String) c8940a.get("subject_token_type");
        String str23 = (String) c8940a.get("token_url");
        Map map2 = (Map) c8940a.get("credential_source");
        String str24 = (String) c8940a.get("service_account_impersonation_url");
        String str25 = (String) c8940a.get("token_info_url");
        String str26 = (String) c8940a.get("client_id");
        String str27 = (String) c8940a.get("client_secret");
        String str28 = (String) c8940a.get("quota_project_id");
        String str29 = (String) c8940a.get("workforce_pool_user_project");
        String str30 = (String) c8940a.get("universe_domain");
        Map map3 = (Map) c8940a.get("service_account_impersonation");
        if (map3 == null) {
            map3 = new HashMap();
        }
        if (map2.containsKey("environment_id") && ((String) map2.get("environment_id")).startsWith("aws")) {
            C12767d c12767d = new C12767d(0);
            c12767d.f47254M = c12762a0;
            c12767d.f47260d = str21;
            c12767d.f47261e = str22;
            c12767d.f47262f = str23;
            c12767d.f47265s = str25;
            c12767d.f47252H = new C12765c(map2);
            c12767d.f47255Q = str24;
            c12767d.f40027c = str28;
            c12767d.f47257X = str26;
            c12767d.f47258Y = str27;
            c12767d.f47263h2 = new C12779j(map3);
            c12767d.f47264i2 = str30;
            return new C12769e(c12767d);
        }
        if (map2.containsKey("executable")) {
            C12768d0 c12768d0 = new C12768d0(0);
            c12768d0.f47254M = c12762a0;
            c12768d0.f47260d = str21;
            c12768d0.f47261e = str22;
            c12768d0.f47262f = str23;
            c12768d0.f47265s = str25;
            c12768d0.f47252H = new C12770e0(map2);
            c12768d0.f47255Q = str24;
            c12768d0.f40027c = str28;
            c12768d0.f47257X = str26;
            c12768d0.f47258Y = str27;
            c12768d0.f47256V1 = str29;
            c12768d0.f47263h2 = new C12779j(map3);
            c12768d0.f47264i2 = str30;
            return new C12772f0(c12768d0);
        }
        C12767d c12767d2 = new C12767d(0);
        c12767d2.f47254M = c12762a0;
        c12767d2.f47260d = str21;
        c12767d2.f47261e = str22;
        c12767d2.f47262f = str23;
        c12767d2.f47265s = str25;
        C12790r c12790r = new C12790r();
        if (map2.containsKey("file") && map2.containsKey("url")) {
            throw new IllegalArgumentException("Only one credential source type can be set, either file or url.");
        }
        if (map2.containsKey("file")) {
            c12790r.f47325c = (String) map2.get("file");
            c12790r.f47323a = EnumC12789q.FILE;
        } else {
            if (!map2.containsKey("url")) {
                throw new IllegalArgumentException("Missing credential source file location or URL. At least one must be specified.");
            }
            c12790r.f47325c = (String) map2.get("url");
            c12790r.f47323a = EnumC12789q.URL;
        }
        Map map4 = (Map) map2.get(Contract.HEADERS);
        if (map4 != null && !map4.isEmpty()) {
            HashMap map5 = new HashMap();
            c12790r.f47327e = map5;
            map5.putAll(map4);
        }
        EnumC12788p enumC12788p = EnumC12788p.TEXT;
        c12790r.f47324b = enumC12788p;
        Map map6 = (Map) map2.get("format");
        if (map6 != null && map6.containsKey("type")) {
            String str31 = (String) map6.get("type");
            if (str31 == null || !OCRServiceConstant.KEY_PARAM_JSON.equals(str31.toLowerCase(Locale.US))) {
                if (str31 == null || !"text".equals(str31.toLowerCase(Locale.US))) {
                    throw new IllegalArgumentException(AbstractC2834b.m8493j("Invalid credential source format type: ", str31, "."));
                }
                c12790r.f47324b = enumC12788p;
            } else {
                if (!map6.containsKey("subject_token_field_name")) {
                    throw new IllegalArgumentException("When specifying a JSON credential type, the subject_token_field_name must be set.");
                }
                c12790r.f47324b = EnumC12788p.JSON;
                c12790r.f47326d = (String) map6.get("subject_token_field_name");
            }
        }
        c12767d2.f47252H = c12790r;
        c12767d2.f47255Q = str24;
        c12767d2.f40027c = str28;
        c12767d2.f47257X = str26;
        c12767d2.f47258Y = str27;
        c12767d2.f47256V1 = str29;
        c12767d2.f47263h2 = new C12779j(map3);
        c12767d2.f47264i2 = str30;
        return new C12791s(c12767d2);
    }

    /* JADX INFO: renamed from: k */
    public AbstractC12787o mo22276k(List list) {
        return this;
    }
}
