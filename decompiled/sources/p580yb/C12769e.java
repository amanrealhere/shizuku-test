package p580yb;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0222h;
import cc.C1623e;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.ocr.AbstractC2834b;
import d30.C3849d;
import ec.C4223b;
import java.io.IOException;
import java.io.StringReader;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import p004a3.AbstractC0073a;
import p009a8.C0175j;
import p088d9.C3977g;
import p193hd.C5412a;
import p257k3.AbstractC6317a;
import p341ob.C7839c;
import p341ob.C7842f;
import p341ob.C7844h;
import p372pb.C8215c;
import p421rb.C8940a;
import p474u9.AbstractC10177l0;
import p474u9.C10205n6;
import p546xa.C11991n0;
import p578y9.AbstractC12436he;
import p609zb.C13081h;
import q00.AbstractC8471a;
import sb.C9433d;
import sn.C9462c;

/* JADX INFO: renamed from: yb.e */
/* JADX INFO: loaded from: classes.dex */
public final class C12769e extends AbstractC12781k {

    /* JADX INFO: renamed from: r2 */
    public final C12765c f47219r2;

    public C12769e(C12767d c12767d) {
        super(c12767d);
        this.f47219r2 = (C12765c) c12767d.f47252H;
    }

    /* JADX INFO: renamed from: s */
    public static C8940a m22274s(String str, String str2) {
        C8940a c8940a = new C8940a();
        c8940a.f37232c = AbstractC12764b0.f47207d;
        c8940a.put(str, "key");
        c8940a.put(str2, "value");
        return c8940a;
    }

    @Override // p580yb.AbstractC12798z
    /* JADX INFO: renamed from: h */
    public final C12761a mo22275h() throws IOException {
        String strM14162f;
        C9462c c9462c;
        String str;
        C0175j c0175j;
        HashMap map = new HashMap();
        boolean zM22277q = m22277q();
        C12765c c12765c = this.f47219r2;
        if (!zM22277q || !m22278r()) {
            map = new HashMap();
            if (c12765c.f47214d != null) {
                C3849d c3849d = new C3849d();
                c3849d.put("x-aws-ec2-metadata-token-ttl-seconds", "300");
                map.put("x-aws-ec2-metadata-token", m22279t(c12765c.f47214d, "Session Token", "PUT", c3849d));
            }
        }
        boolean zM22277q2 = m22277q();
        C12780j0 c12780j0 = this.f47295q2;
        if (zM22277q2) {
            c12780j0.getClass();
            strM14162f = System.getenv("AWS_REGION");
            if (strM14162f == null || strM14162f.trim().length() <= 0) {
                strM14162f = System.getenv("AWS_DEFAULT_REGION");
            }
        } else {
            String str2 = c12765c.f47211a;
            if (str2 == null || str2.isEmpty()) {
                throw new IOException("Unable to determine the AWS region. The credential source does not contain the region URL.");
            }
            strM14162f = AbstractC6317a.m14162f(1, 0, m22279t(c12765c.f47211a, "region", "GET", map));
        }
        if (m22278r()) {
            c12780j0.getClass();
            c9462c = new C9462c(System.getenv("AWS_ACCESS_KEY_ID"), System.getenv("AWS_SECRET_ACCESS_KEY"), System.getenv("AWS_SESSION_TOKEN"));
        } else {
            String str3 = c12765c.f47212b;
            if (str3 == null || str3.isEmpty()) {
                throw new IOException("Unable to determine the AWS IAM role name. The credential source does not contain the url field.");
            }
            String strM22279t = m22279t(AbstractC10177l0.m19442h(str3, "/", m22279t(str3, "IAM role", "GET", map)), "credentials", "GET", map);
            C3977g c3977g = AbstractC12764b0.f47207d;
            c3977g.getClass();
            C8940a c8940a = (C8940a) new C9433d(c3977g, new C5412a(new StringReader(strM22279t))).m18244j();
            c9462c = new C9462c((String) c8940a.get("AccessKeyId"), (String) c8940a.get("SecretAccessKey"), (String) c8940a.get("Token"));
        }
        String str4 = c9462c.f38892c;
        HashMap map2 = new HashMap();
        String str5 = this.f47280M;
        map2.put("x-goog-cloud-target-resource", str5);
        String strReplace = c12765c.f47213c.replace("{region}", strM14162f);
        if (map2.containsKey("date") && map2.containsKey("x-amz-date")) {
            throw new IllegalArgumentException("One of {date, x-amz-date} can be specified, not both.");
        }
        try {
            if (map2.containsKey("date")) {
                String str6 = (String) map2.get("date");
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'");
                str = "UTC";
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone(str));
                c0175j = new C0175j(simpleDateFormat.format(new SimpleDateFormat("E, dd MMM yyyy HH:mm:ss z").parse(str6)), str6, 2);
            } else {
                str = "UTC";
                c0175j = null;
            }
            if (map2.containsKey("x-amz-date")) {
                String str7 = (String) map2.get("x-amz-date");
                new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'").parse(str7);
                c0175j = new C0175j(str7);
            }
            URI uriNormalize = URI.create(strReplace).normalize();
            strM14162f.getClass();
            HashMap map3 = new HashMap(map2);
            if (c0175j == null) {
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'");
                simpleDateFormat2.setTimeZone(TimeZone.getTimeZone(str));
                c0175j = new C0175j(simpleDateFormat2.format(new Date(System.currentTimeMillis())));
            }
            String str8 = c0175j.f505b;
            C0222h c0222hM529q = C0222h.m529q(".");
            String host = uriNormalize.getHost();
            host.getClass();
            String str9 = (String) ((C13081h) ((C11991n0) c0222hM529q.f678d).m21398a(c0222hM529q, host)).next();
            String str10 = c0175j.f506c;
            HashMap map4 = new HashMap();
            map4.put("host", uriNormalize.getHost());
            if (!map3.containsKey("date")) {
                map4.put("x-amz-date", str10);
            }
            if (str4 != null && !str4.isEmpty()) {
                map4.put("x-amz-security-token", str4);
            }
            for (String str11 : map3.keySet()) {
                map4.put(str11.toLowerCase(Locale.US), map3.get(str11));
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = map4.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(((String) it.next()).toLowerCase(Locale.US));
            }
            Collections.sort(arrayList);
            StringBuilder sb2 = new StringBuilder("POST\n");
            sb2.append(uriNormalize.getRawPath().isEmpty() ? "/" : uriNormalize.getRawPath());
            sb2.append("\n");
            sb2.append(uriNormalize.getRawQuery() != null ? uriNormalize.getRawQuery() : "");
            sb2.append("\n");
            StringBuilder sb3 = new StringBuilder();
            for (Iterator it2 = arrayList.iterator(); it2.hasNext(); it2 = it2) {
                String str12 = (String) it2.next();
                sb3.append(str12);
                sb3.append(":");
                sb3.append((String) map4.get(str12));
                sb3.append("\n");
            }
            sb2.append((CharSequence) sb3);
            sb2.append("\n");
            sb2.append(new C4223b(String.valueOf(';')).m11691a(arrayList));
            sb2.append("\n");
            Charset charset = StandardCharsets.UTF_8;
            sb2.append(AbstractC12436he.m21949a("".getBytes(charset)));
            String strM21949a = AbstractC12436he.m21949a(sb2.toString().getBytes(charset));
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str8.substring(0, 8));
            sb4.append("/");
            String strM168t = AbstractC0073a.m168t(sb4, strM14162f, "/", str9, "/aws4_request");
            StringBuilder sbM17555p = AbstractC8471a.m17555p("AWS4-HMAC-SHA256\n", str8, "\n", strM168t, "\n");
            sbM17555p.append(strM21949a);
            String string = sbM17555p.toString();
            String strM14170n = AbstractC6317a.m14170n(AbstractC8471a.m17555p("AWS4-HMAC-SHA256 Credential=", c9462c.f38890a, "/", strM168t, ", SignedHeaders="), new C4223b(String.valueOf(';')).m11691a(arrayList), ", Signature=", C1623e.f6571f.m3475f().m3473c(AbstractC12436he.m21950b(AbstractC12436he.m21950b(AbstractC12436he.m21950b(AbstractC12436he.m21950b(AbstractC12436he.m21950b(("AWS4" + c9462c.f38891b).getBytes(charset), str8.substring(0, 8).getBytes(charset)), strM14162f.getBytes(charset)), str9.getBytes(charset)), "aws4_request".getBytes(charset)), string.getBytes(charset))));
            HashMap map5 = new HashMap(map4);
            uriNormalize.toString();
            HashMap map6 = new HashMap(map5);
            ArrayList arrayList2 = new ArrayList();
            for (String str13 : map6.keySet()) {
                arrayList2.add(m22274s(str13, (String) map6.get(str13)));
            }
            arrayList2.add(m22274s("Authorization", strM14170n));
            arrayList2.add(m22274s("x-goog-cloud-target-resource", str5));
            C8940a c8940a2 = new C8940a();
            c8940a2.f37232c = AbstractC12764b0.f47207d;
            c8940a2.put(arrayList2, Contract.HEADERS);
            c8940a2.put("POST", "method");
            c8940a2.put(c12765c.f47213c.replace("{region}", strM14162f), "url");
            String strEncode = URLEncoder.encode(c8940a2.toString(), "UTF-8");
            Collection collection = this.f47285Z;
            return m22286o(new C10205n6(strEncode, this.f47281Q, (collection == null || collection.isEmpty()) ? null : new ArrayList(collection), str5));
        } catch (ParseException e2) {
            throw new IllegalArgumentException("The provided date header value is invalid.", e2);
        }
    }

    @Override // p580yb.AbstractC12787o
    /* JADX INFO: renamed from: k */
    public final AbstractC12787o mo22276k(List list) {
        C12767d c12767d = new C12767d(this);
        c12767d.f47259Z = list;
        return new C12769e(c12767d);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m22277q() {
        C0216b c0216bListIterator = AbstractC0220f.m521r("AWS_REGION", "AWS_DEFAULT_REGION").listIterator(0);
        while (c0216bListIterator.hasNext()) {
            String str = (String) c0216bListIterator.next();
            this.f47295q2.getClass();
            String str2 = System.getenv(str);
            if (str2 != null && str2.trim().length() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m22278r() {
        C0216b c0216bListIterator = AbstractC0220f.m521r("AWS_ACCESS_KEY_ID", "AWS_SECRET_ACCESS_KEY").listIterator(0);
        while (c0216bListIterator.hasNext()) {
            String str = (String) c0216bListIterator.next();
            this.f47295q2.getClass();
            String str2 = System.getenv(str);
            if (str2 == null || str2.trim().length() == 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final String m22279t(String str, String str2, String str3, HashMap map) throws IOException {
        try {
            C8215c c8215cCreate = this.f47292n2.create();
            c8215cCreate.getClass();
            C7839c c7839c = new C7839c(str);
            C7844h c7844h = new C7844h(c8215cCreate);
            c7844h.f32689j = c7839c;
            c7844h.m16594d(str3);
            C7842f c7842f = c7844h.f32680a;
            for (Map.Entry entry : map.entrySet()) {
                c7842f.m16580n(entry.getValue(), (String) entry.getKey());
            }
            return c7844h.m16592b().m16599e();
        } catch (IOException e2) {
            throw new IOException(AbstractC2834b.m8493j("Failed to retrieve AWS ", str2, "."), e2);
        }
    }
}
