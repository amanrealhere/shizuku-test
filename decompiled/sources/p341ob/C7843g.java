package p341ob;

import com.samsung.android.ocr.AbstractC2834b;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ob.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7843g {

    /* JADX INFO: renamed from: e */
    public static final Pattern f32671e = Pattern.compile("[\\w!#$&.+\\-\\^_]+|[*]");

    /* JADX INFO: renamed from: f */
    public static final Pattern f32672f = Pattern.compile("[\\p{ASCII}&&[^\\p{Cntrl} ;/=\\[\\]\\(\\)\\<\\>\\@\\,\\:\\\"\\?\\=]]+");

    /* JADX INFO: renamed from: g */
    public static final Pattern f32673g = Pattern.compile("\\s*([^\\s/=;\"]+)/([^\\s/=;\"]+)\\s*(;.*)?", 32);

    /* JADX INFO: renamed from: h */
    public static final Pattern f32674h = Pattern.compile("\\s*;\\s*([^\\s/=;\"]+)=(\"([^\"]*)\"|[^\\s;\"]*)");

    /* JADX INFO: renamed from: a */
    public final String f32675a;

    /* JADX INFO: renamed from: b */
    public final String f32676b;

    /* JADX INFO: renamed from: c */
    public final TreeMap f32677c = new TreeMap();

    /* JADX INFO: renamed from: d */
    public String f32678d;

    public C7843g(String str) {
        this.f32675a = "application";
        this.f32676b = "octet-stream";
        Matcher matcher = f32673g.matcher(str);
        AbstractC12580pf.m22108e(matcher.matches(), "Type must be in the 'maintype/subtype; parameter=value' format");
        String strGroup = matcher.group(1);
        Pattern pattern = f32671e;
        AbstractC12580pf.m22108e(pattern.matcher(strGroup).matches(), "Type contains reserved characters");
        this.f32675a = strGroup;
        this.f32678d = null;
        String strGroup2 = matcher.group(2);
        AbstractC12580pf.m22108e(pattern.matcher(strGroup2).matches(), "Subtype contains reserved characters");
        this.f32676b = strGroup2;
        this.f32678d = null;
        String strGroup3 = matcher.group(3);
        if (strGroup3 != null) {
            Matcher matcher2 = f32674h.matcher(strGroup3);
            while (matcher2.find()) {
                String strGroup4 = matcher2.group(1);
                String strGroup5 = matcher2.group(3);
                if (strGroup5 == null) {
                    strGroup5 = matcher2.group(2);
                }
                m16590c(strGroup4, strGroup5);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m16588a() {
        String str = this.f32678d;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f32675a);
        sb2.append('/');
        sb2.append(this.f32676b);
        TreeMap treeMap = this.f32677c;
        if (treeMap != null) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String strM8493j = (String) entry.getValue();
                sb2.append("; ");
                sb2.append((String) entry.getKey());
                sb2.append("=");
                if (!f32672f.matcher(strM8493j).matches()) {
                    strM8493j = AbstractC2834b.m8493j("\"", strM8493j.replace("\\", "\\\\").replace("\"", "\\\""), "\"");
                }
                sb2.append(strM8493j);
            }
        }
        String string = sb2.toString();
        this.f32678d = string;
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final Charset m16589b() {
        String str = (String) this.f32677c.get("charset".toLowerCase(Locale.US));
        if (str == null) {
            return null;
        }
        return Charset.forName(str);
    }

    /* JADX INFO: renamed from: c */
    public final void m16590c(String str, String str2) {
        TreeMap treeMap = this.f32677c;
        if (str2 == null) {
            this.f32678d = null;
            treeMap.remove(str.toLowerCase(Locale.US));
        } else {
            AbstractC12580pf.m22108e(f32672f.matcher(str).matches(), "Name contains reserved characters");
            this.f32678d = null;
            treeMap.put(str.toLowerCase(Locale.US), str2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7843g)) {
            return false;
        }
        C7843g c7843g = (C7843g) obj;
        return this.f32675a.equalsIgnoreCase(c7843g.f32675a) && this.f32676b.equalsIgnoreCase(c7843g.f32676b) && this.f32677c.equals(c7843g.f32677c);
    }

    public final int hashCode() {
        return m16588a().hashCode();
    }

    public final String toString() {
        return m16588a();
    }
}
