package p513vy;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: vy.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C10882u {

    /* JADX INFO: renamed from: k */
    public static final char[] f43330k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public final String f43331a;

    /* JADX INFO: renamed from: b */
    public final String f43332b;

    /* JADX INFO: renamed from: c */
    public final String f43333c;

    /* JADX INFO: renamed from: d */
    public final String f43334d;

    /* JADX INFO: renamed from: e */
    public final int f43335e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f43336f;

    /* JADX INFO: renamed from: g */
    public final List f43337g;

    /* JADX INFO: renamed from: h */
    public final String f43338h;

    /* JADX INFO: renamed from: i */
    public final String f43339i;

    /* JADX INFO: renamed from: j */
    public final boolean f43340j;

    public C10882u(String scheme, String str, String str2, String host, int i11, ArrayList arrayList, ArrayList arrayList2, String str3, String str4) {
        AbstractC6405j.m14278f(scheme, "scheme");
        AbstractC6405j.m14278f(host, "host");
        this.f43331a = scheme;
        this.f43332b = str;
        this.f43333c = str2;
        this.f43334d = host;
        this.f43335e = i11;
        this.f43336f = arrayList;
        this.f43337g = arrayList2;
        this.f43338h = str3;
        this.f43339i = str4;
        this.f43340j = scheme.equals("https");
    }

    /* JADX INFO: renamed from: a */
    public final String m20270a() {
        if (this.f43333c.length() == 0) {
            return "";
        }
        int length = this.f43331a.length() + 3;
        String str = this.f43339i;
        String strSubstring = str.substring(AbstractC12165o.m21679z(str, ':', length, 4) + 1, AbstractC12165o.m21679z(str, '@', 0, 6));
        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: b */
    public final String m20271b() {
        int length = this.f43331a.length() + 3;
        String str = this.f43339i;
        int iM21679z = AbstractC12165o.m21679z(str, '/', length, 4);
        String strSubstring = str.substring(iM21679z, AbstractC11571b.m20826f(iM21679z, str.length(), str, "?#"));
        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m20272c() {
        int length = this.f43331a.length() + 3;
        String str = this.f43339i;
        int iM21679z = AbstractC12165o.m21679z(str, '/', length, 4);
        int iM20826f = AbstractC11571b.m20826f(iM21679z, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iM21679z < iM20826f) {
            int i11 = iM21679z + 1;
            int iM20827g = AbstractC11571b.m20827g(str, '/', i11, iM20826f);
            String strSubstring = str.substring(i11, iM20827g);
            AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iM21679z = iM20827g;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final String m20273d() {
        if (this.f43337g == null) {
            return null;
        }
        String str = this.f43339i;
        int iM21679z = AbstractC12165o.m21679z(str, '?', 0, 6) + 1;
        String strSubstring = str.substring(iM21679z, AbstractC11571b.m20827g(str, '#', iM21679z, str.length()));
        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: e */
    public final String m20274e() {
        if (this.f43332b.length() == 0) {
            return "";
        }
        int length = this.f43331a.length() + 3;
        String str = this.f43339i;
        String strSubstring = str.substring(length, AbstractC11571b.m20826f(length, str.length(), str, ":@"));
        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C10882u) && AbstractC6405j.m14274b(((C10882u) obj).f43339i, this.f43339i);
    }

    /* JADX INFO: renamed from: f */
    public final C10881t m20275f(String link) {
        AbstractC6405j.m14278f(link, "link");
        try {
            C10881t c10881t = new C10881t();
            c10881t.m20269d(this, link);
            return c10881t;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m20276g() {
        C10881t c10881tM20275f = m20275f("/...");
        AbstractC6405j.m14275c(c10881tM20275f);
        c10881tM20275f.f43325e = C10853b.m20229b("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        c10881tM20275f.f43326f = C10853b.m20229b("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        return c10881tM20275f.m20266a().f43339i;
    }

    /* JADX INFO: renamed from: h */
    public final URI m20277h() {
        String strSubstring;
        C10881t c10881t = new C10881t();
        String scheme = this.f43331a;
        c10881t.f43324d = scheme;
        c10881t.f43325e = m20274e();
        c10881t.f43326f = m20270a();
        c10881t.f43327g = this.f43334d;
        AbstractC6405j.m14278f(scheme, "scheme");
        int i11 = scheme.equals("http") ? 80 : scheme.equals("https") ? 443 : -1;
        int i12 = this.f43335e;
        c10881t.f43322b = i12 != i11 ? i12 : -1;
        ArrayList arrayList = c10881t.f43323c;
        arrayList.clear();
        arrayList.addAll(m20272c());
        String strM20273d = m20273d();
        c10881t.f43329i = strM20273d != null ? C10853b.m20232f(C10853b.m20229b(strM20273d, 0, 0, " \"'<>#", 211)) : null;
        if (this.f43338h == null) {
            strSubstring = null;
        } else {
            String str = this.f43339i;
            strSubstring = str.substring(AbstractC12165o.m21679z(str, '#', 0, 6) + 1);
            AbstractC6405j.m14277e(strSubstring, "this as java.lang.String).substring(startIndex)");
        }
        c10881t.f43328h = strSubstring;
        String str2 = (String) c10881t.f43327g;
        c10881t.f43327g = str2 != null ? AbstractC10177l0.m19443i("[\"<>^`{|}]", "compile(...)", str2, "", "replaceAll(...)") : null;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            arrayList.set(i13, C10853b.m20229b((String) arrayList.get(i13), 0, 0, "[]", 227));
        }
        ArrayList arrayList2 = (ArrayList) c10881t.f43329i;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String str3 = (String) arrayList2.get(i14);
                arrayList2.set(i14, str3 != null ? C10853b.m20229b(str3, 0, 0, "\\^`{|}", 195) : null);
            }
        }
        String str4 = (String) c10881t.f43328h;
        c10881t.f43328h = str4 != null ? C10853b.m20229b(str4, 0, 0, " \"#<>\\^`{|}", 163) : null;
        String string = c10881t.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e2) {
            try {
                Pattern patternCompile = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                AbstractC6405j.m14277e(patternCompile, "compile(...)");
                String strReplaceAll = patternCompile.matcher(string).replaceAll("");
                AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
                URI uriCreate = URI.create(strReplaceAll);
                AbstractC6405j.m14277e(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e2);
            }
        }
    }

    public final int hashCode() {
        return this.f43339i.hashCode();
    }

    public final String toString() {
        return this.f43339i;
    }
}
