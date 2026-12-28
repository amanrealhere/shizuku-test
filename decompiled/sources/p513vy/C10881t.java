package p513vy;

import com.samsung.android.ocr.AbstractC2834b;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import okhttp3.Call;
import p200hv.C5477f;
import p257k3.AbstractC6317a;
import p359ow.C8055d;
import p522w9.AbstractC11346v1;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12595qc;

/* JADX INFO: renamed from: vy.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C10881t {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43321a;

    /* JADX INFO: renamed from: b */
    public int f43322b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f43323c;

    /* JADX INFO: renamed from: d */
    public Object f43324d;

    /* JADX INFO: renamed from: e */
    public Object f43325e;

    /* JADX INFO: renamed from: f */
    public Object f43326f;

    /* JADX INFO: renamed from: g */
    public Object f43327g;

    /* JADX INFO: renamed from: h */
    public Object f43328h;

    /* JADX INFO: renamed from: i */
    public Object f43329i;

    public C10881t(C10851a c10851a, C8055d routeDatabase, Call call, AbstractC10876o eventListener) {
        List listM20832l;
        this.f43321a = 1;
        AbstractC6405j.m14278f(routeDatabase, "routeDatabase");
        AbstractC6405j.m14278f(eventListener, "eventListener");
        this.f43324d = c10851a;
        this.f43325e = routeDatabase;
        this.f43326f = call;
        this.f43327g = eventListener;
        C7339v c7339v = C7339v.f30921a;
        this.f43328h = c7339v;
        this.f43329i = c7339v;
        this.f43323c = new ArrayList();
        C10882u url = c10851a.f43188h;
        AbstractC6405j.m14278f(url, "url");
        URI uriM20277h = url.m20277h();
        if (uriM20277h.getHost() == null) {
            listM20832l = AbstractC11571b.m20832l(Proxy.NO_PROXY);
        } else {
            List<Proxy> listSelect = c10851a.f43187g.select(uriM20277h);
            listM20832l = (listSelect == null || listSelect.isEmpty()) ? AbstractC11571b.m20832l(Proxy.NO_PROXY) : AbstractC11571b.m20844x(listSelect);
        }
        this.f43328h = listM20832l;
        this.f43322b = 0;
    }

    /* JADX INFO: renamed from: a */
    public C10882u m20266a() {
        ArrayList arrayList;
        String str = (String) this.f43324d;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String strM20231e = C10853b.m20231e((String) this.f43325e, 0, 0, 7);
        String strM20231e2 = C10853b.m20231e((String) this.f43326f, 0, 0, 7);
        String str2 = (String) this.f43327g;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int iM20267b = m20267b();
        ArrayList arrayList2 = this.f43323c;
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(C10853b.m20231e((String) it.next(), 0, 0, 7));
        }
        ArrayList<String> arrayList4 = (ArrayList) this.f43329i;
        if (arrayList4 != null) {
            ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(arrayList4, 10));
            for (String str3 : arrayList4) {
                arrayList5.add(str3 != null ? C10853b.m20231e(str3, 0, 0, 3) : null);
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        String str4 = (String) this.f43328h;
        return new C10882u(str, strM20231e, strM20231e2, str2, iM20267b, arrayList3, arrayList, str4 != null ? C10853b.m20231e(str4, 0, 0, 7) : null, toString());
    }

    /* JADX INFO: renamed from: b */
    public int m20267b() {
        int i11 = this.f43322b;
        if (i11 != -1) {
            return i11;
        }
        String str = (String) this.f43324d;
        AbstractC6405j.m14275c(str);
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX INFO: renamed from: c */
    public boolean m20268c() {
        return this.f43322b < ((List) this.f43328h).size() || !this.f43323c.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    /* JADX INFO: renamed from: d */
    public void m20269d(C10882u c10882u, String input) {
        int i11;
        int iM20826f;
        int i12;
        char cCharAt;
        AbstractC6405j.m14278f(input, "input");
        byte[] bArr = AbstractC11571b.f44690a;
        int iM20834n = AbstractC11571b.m20834n(0, input.length(), input);
        int iM20835o = AbstractC11571b.m20835o(iM20834n, input.length(), input);
        if (iM20835o - iM20834n < 2) {
            i11 = -1;
            break;
        }
        char cCharAt2 = input.charAt(iM20834n);
        if ((AbstractC6405j.m14279g(cCharAt2, 97) < 0 || AbstractC6405j.m14279g(cCharAt2, 122) > 0) && (AbstractC6405j.m14279g(cCharAt2, 65) < 0 || AbstractC6405j.m14279g(cCharAt2, 90) > 0)) {
            i11 = -1;
            break;
        }
        i11 = iM20834n + 1;
        while (true) {
            if (i11 < iM20835o) {
                char cCharAt3 = input.charAt(i11);
                if (('a' > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                    if (cCharAt3 != ':') {
                        break;
                    } else {
                        break;
                    }
                }
                i11++;
            }
            i11 = -1;
            break;
        }
        if (i11 == -1) {
            if (c10882u == null) {
                throw new IllegalArgumentException(AbstractC2834b.m8492i("Expected URL scheme 'http' or 'https' but no scheme was found for ", input.length() > 6 ? AbstractC12165o.m21668W(6, input).concat("...") : input));
            }
            this.f43324d = c10882u.f43331a;
        } else if (AbstractC12172v.m21693n(iM20834n, input, "https:", true)) {
            this.f43324d = "https";
            iM20834n += 6;
        } else {
            if (!AbstractC12172v.m21693n(iM20834n, input, "http:", true)) {
                StringBuilder sb2 = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                String strSubstring = input.substring(0, i11);
                AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb2.append(strSubstring);
                sb2.append('\'');
                throw new IllegalArgumentException(sb2.toString());
            }
            this.f43324d = "http";
            iM20834n += 5;
        }
        int i13 = 0;
        for (int i14 = iM20834n; i14 < iM20835o && ((cCharAt = input.charAt(i14)) == '\\' || cCharAt == '/'); i14++) {
            i13++;
        }
        ArrayList arrayList = this.f43323c;
        char c11 = '#';
        if (i13 >= 2 || c10882u == null || !AbstractC6405j.m14274b(c10882u.f43331a, (String) this.f43324d)) {
            int i15 = iM20834n + i13;
            boolean z9 = false;
            boolean z11 = false;
            while (true) {
                iM20826f = AbstractC11571b.m20826f(i15, iM20835o, input, "@/\\?#");
                byte bCharAt = iM20826f != iM20835o ? input.charAt(iM20826f) : (byte) -1;
                if (bCharAt == -1 || bCharAt == c11 || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                    break;
                }
                if (bCharAt == 64) {
                    if (z9) {
                        this.f43326f = ((String) this.f43326f) + "%40" + C10853b.m20229b(input, i15, iM20826f, " \"':;<=>@[]^`{}|/\\?#", 240);
                        z9 = z9;
                    } else {
                        boolean z12 = z9;
                        int iM20827g = AbstractC11571b.m20827g(input, ':', i15, iM20826f);
                        String strM20229b = C10853b.m20229b(input, i15, iM20827g, " \"':;<=>@[]^`{}|/\\?#", 240);
                        if (z11) {
                            strM20229b = AbstractC6317a.m14170n(new StringBuilder(), (String) this.f43325e, "%40", strM20229b);
                        }
                        this.f43325e = strM20229b;
                        if (iM20827g != iM20826f) {
                            this.f43326f = C10853b.m20229b(input, iM20827g + 1, iM20826f, " \"':;<=>@[]^`{}|/\\?#", 240);
                            z9 = true;
                        } else {
                            z9 = z12;
                        }
                        z11 = true;
                    }
                    i15 = iM20826f + 1;
                    c11 = '#';
                }
            }
            int i16 = i15;
            while (true) {
                if (i16 >= iM20826f) {
                    i16 = iM20826f;
                    break;
                }
                char cCharAt4 = input.charAt(i16);
                if (cCharAt4 != '[') {
                    if (cCharAt4 == ':') {
                        break;
                    }
                } else {
                    do {
                        i16++;
                        if (i16 >= iM20826f) {
                            break;
                        }
                    } while (input.charAt(i16) != ']');
                }
                i16++;
            }
            int i17 = i16 + 1;
            if (i17 < iM20826f) {
                this.f43327g = AbstractC12595qc.m22125b(C10853b.m20231e(input, i15, i16, 4));
                try {
                    i12 = Integer.parseInt(C10853b.m20229b(input, i17, iM20826f, "", 248));
                    if (1 > i12 || i12 >= 65536) {
                        i12 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.f43322b = i12;
                if (i12 == -1) {
                    StringBuilder sb3 = new StringBuilder("Invalid URL port: \"");
                    String strSubstring2 = input.substring(i17, iM20826f);
                    AbstractC6405j.m14277e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb3.append(strSubstring2);
                    sb3.append('\"');
                    throw new IllegalArgumentException(sb3.toString().toString());
                }
            } else {
                this.f43327g = AbstractC12595qc.m22125b(C10853b.m20231e(input, i15, i16, 4));
                String str = (String) this.f43324d;
                AbstractC6405j.m14275c(str);
                this.f43322b = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
            }
            if (((String) this.f43327g) == null) {
                StringBuilder sb4 = new StringBuilder("Invalid URL host: \"");
                String strSubstring3 = input.substring(i15, i16);
                AbstractC6405j.m14277e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                sb4.append(strSubstring3);
                sb4.append('\"');
                throw new IllegalArgumentException(sb4.toString().toString());
            }
            iM20834n = iM20826f;
        } else {
            this.f43325e = c10882u.m20274e();
            this.f43326f = c10882u.m20270a();
            this.f43327g = c10882u.f43334d;
            this.f43322b = c10882u.f43335e;
            arrayList.clear();
            arrayList.addAll(c10882u.m20272c());
            if (iM20834n == iM20835o || input.charAt(iM20834n) == '#') {
                String strM20273d = c10882u.m20273d();
                this.f43329i = strM20273d != null ? C10853b.m20232f(C10853b.m20229b(strM20273d, 0, 0, " \"'<>#", 211)) : null;
            }
        }
        int iM20826f2 = AbstractC11571b.m20826f(iM20834n, iM20835o, input, "?#");
        if (iM20834n != iM20826f2) {
            char cCharAt5 = input.charAt(iM20834n);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                arrayList.clear();
                arrayList.add("");
                iM20834n++;
            } else {
                arrayList.set(arrayList.size() - 1, "");
            }
            while (iM20834n < iM20826f2) {
                int iM20826f3 = AbstractC11571b.m20826f(iM20834n, iM20826f2, input, "/\\");
                boolean z13 = iM20826f3 < iM20826f2;
                String strM20229b2 = C10853b.m20229b(input, iM20834n, iM20826f3, " \"<>^`{}|/\\?#", 240);
                if (!strM20229b2.equals(".") && !strM20229b2.equalsIgnoreCase("%2e")) {
                    if (!strM20229b2.equals("..") && !strM20229b2.equalsIgnoreCase("%2e.") && !strM20229b2.equalsIgnoreCase(".%2e") && !strM20229b2.equalsIgnoreCase("%2e%2e")) {
                        if (((CharSequence) AbstractC2834b.m8491h(1, arrayList)).length() == 0) {
                            arrayList.set(arrayList.size() - 1, strM20229b2);
                        } else {
                            arrayList.add(strM20229b2);
                        }
                        if (z13) {
                            arrayList.add("");
                        }
                    } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                        arrayList.add("");
                    } else {
                        arrayList.set(arrayList.size() - 1, "");
                    }
                }
                iM20834n = z13 ? iM20826f3 + 1 : iM20826f3;
            }
        }
        if (iM20826f2 < iM20835o && input.charAt(iM20826f2) == '?') {
            int iM20827g2 = AbstractC11571b.m20827g(input, '#', iM20826f2, iM20835o);
            this.f43329i = C10853b.m20232f(C10853b.m20229b(input, iM20826f2 + 1, iM20827g2, " \"'<>#", 208));
            iM20826f2 = iM20827g2;
        }
        if (iM20826f2 >= iM20835o || input.charAt(iM20826f2) != '#') {
            return;
        }
        this.f43328h = C10853b.m20229b(input, iM20826f2 + 1, iM20835o, "", 176);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    public String toString() {
        switch (this.f43321a) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                String str = (String) this.f43324d;
                if (str != null) {
                    sb2.append(str);
                    sb2.append("://");
                } else {
                    sb2.append("//");
                }
                if (((String) this.f43325e).length() > 0 || ((String) this.f43326f).length() > 0) {
                    sb2.append((String) this.f43325e);
                    if (((String) this.f43326f).length() > 0) {
                        sb2.append(':');
                        sb2.append((String) this.f43326f);
                    }
                    sb2.append('@');
                }
                String str2 = (String) this.f43327g;
                if (str2 != null) {
                    if (AbstractC12165o.m21673t(str2, ':')) {
                        sb2.append('[');
                        sb2.append((String) this.f43327g);
                        sb2.append(']');
                    } else {
                        sb2.append((String) this.f43327g);
                    }
                }
                int i11 = -1;
                if (this.f43322b != -1 || ((String) this.f43324d) != null) {
                    int iM20267b = m20267b();
                    String str3 = (String) this.f43324d;
                    if (str3 == null) {
                        sb2.append(':');
                        sb2.append(iM20267b);
                    } else {
                        if (str3.equals("http")) {
                            i11 = 80;
                        } else if (str3.equals("https")) {
                            i11 = 443;
                        }
                        if (iM20267b != i11) {
                            sb2.append(':');
                            sb2.append(iM20267b);
                        }
                    }
                }
                ArrayList arrayList = this.f43323c;
                AbstractC6405j.m14278f(arrayList, "<this>");
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    sb2.append('/');
                    sb2.append((String) arrayList.get(i12));
                }
                if (((ArrayList) this.f43329i) != null) {
                    sb2.append('?');
                    ArrayList arrayList2 = (ArrayList) this.f43329i;
                    AbstractC6405j.m14275c(arrayList2);
                    C5477f c5477fM20599f = AbstractC11346v1.m20599f(AbstractC11346v1.m20600g(0, arrayList2.size()), 2);
                    int i13 = c5477fM20599f.f25222a;
                    int i14 = c5477fM20599f.f25223b;
                    int i15 = c5477fM20599f.f25224c;
                    if ((i15 > 0 && i13 <= i14) || (i15 < 0 && i14 <= i13)) {
                        while (true) {
                            String str4 = (String) arrayList2.get(i13);
                            String str5 = (String) arrayList2.get(i13 + 1);
                            if (i13 > 0) {
                                sb2.append('&');
                            }
                            sb2.append(str4);
                            if (str5 != null) {
                                sb2.append('=');
                                sb2.append(str5);
                            }
                            if (i13 != i14) {
                                i13 += i15;
                            }
                        }
                    }
                }
                if (((String) this.f43328h) != null) {
                    sb2.append('#');
                    sb2.append((String) this.f43328h);
                }
                String string = sb2.toString();
                AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }

    public C10881t() {
        this.f43321a = 0;
        this.f43325e = "";
        this.f43326f = "";
        this.f43322b = -1;
        ArrayList arrayList = new ArrayList();
        this.f43323c = arrayList;
        arrayList.add("");
    }
}
