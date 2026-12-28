package p442s7;

import aq.C0726b0;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.jar.Attributes;
import java.util.jar.Manifest;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l00.C6501n0;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p410qz.C8738b;
import p417r7.AbstractC8915c;
import p417r7.C8914b;
import p472u7.C10051e;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11854q8;
import p545x9.AbstractC11867r9;
import p545x9.AbstractC11878s8;

/* JADX INFO: renamed from: s7.l */
/* JADX INFO: loaded from: classes.dex */
public final class C9425l {

    /* JADX INFO: renamed from: g */
    public static final HashSet f38814g = new HashSet(Arrays.asList("xml:lang", "rdf:resource", "rdf:ID", "rdf:bagID", "rdf:nodeID"));

    /* JADX INFO: renamed from: a */
    public C9419f f38815a;

    /* JADX INFO: renamed from: b */
    public C8738b f38816b;

    /* JADX INFO: renamed from: c */
    public OutputStreamWriter f38817c;

    /* JADX INFO: renamed from: d */
    public C10051e f38818d;

    /* JADX INFO: renamed from: e */
    public int f38819e;

    /* JADX INFO: renamed from: f */
    public int f38820f;

    /* JADX INFO: renamed from: c */
    public static boolean m18572c(C9422i c9422i) {
        return (c9422i.m18564o() || c9422i.m18559j().m19313c(2) || c9422i.m18559j().m19315f() || "[]".equals(c9422i.f38802a)) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final void m18573a(int i11) throws IOException, C8914b {
        int i12;
        if (this.f38818d.m19313c(512)) {
            int i13 = (i11 * this.f38819e) + this.f38816b.f36618b;
            int i14 = this.f38820f;
            if (i13 > i14) {
                throw new C8914b("Can't fit into specified packet size", 107);
            }
            this.f38820f = i14 - i13;
        }
        this.f38820f /= this.f38819e;
        int length = this.f38818d.f41092c.length();
        int i15 = this.f38820f;
        if (i15 < length) {
            while (i15 > 0) {
                this.f38817c.write(32);
                i15--;
            }
            return;
        }
        this.f38820f = i15 - length;
        while (true) {
            i12 = this.f38820f;
            int i16 = length + 100;
            if (i12 < i16) {
                break;
            }
            for (int i17 = 100; i17 > 0; i17--) {
                this.f38817c.write(32);
            }
            m18586o();
            this.f38820f -= i16;
        }
        while (i12 > 0) {
            this.f38817c.write(32);
            i12--;
        }
        m18586o();
    }

    /* JADX INFO: renamed from: b */
    public final void m18574b(String str, boolean z9) throws IOException {
        if (str == null) {
            str = "";
        }
        boolean[] zArr = AbstractC9417d.f38781a;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '<' || cCharAt == '>' || cCharAt == '&' || cCharAt == '\t' || cCharAt == '\n' || cCharAt == '\r' || (z9 && cCharAt == '\"')) {
                StringBuffer stringBuffer = new StringBuffer((str.length() * 4) / 3);
                for (int i12 = 0; i12 < str.length(); i12++) {
                    char cCharAt2 = str.charAt(i12);
                    if (cCharAt2 == '\t' || cCharAt2 == '\n' || cCharAt2 == '\r') {
                        stringBuffer.append("&#x");
                        stringBuffer.append(Integer.toHexString(cCharAt2).toUpperCase());
                        stringBuffer.append(';');
                    } else if (cCharAt2 == '\"') {
                        stringBuffer.append(z9 ? "&quot;" : "\"");
                    } else if (cCharAt2 == '&') {
                        stringBuffer.append("&amp;");
                    } else if (cCharAt2 == '<') {
                        stringBuffer.append("&lt;");
                    } else if (cCharAt2 != '>') {
                        stringBuffer.append(cCharAt2);
                    } else {
                        stringBuffer.append("&gt;");
                    }
                }
                str = stringBuffer.toString();
                break;
            }
        }
        m18584m(str);
    }

    /* JADX INFO: renamed from: d */
    public final void m18575d() throws C8914b {
        C10051e c10051e = this.f38818d;
        int i11 = c10051e.f41088a;
        if (((i11 & 3) == 3) | ((i11 & 3) == 2)) {
            this.f38819e = 2;
        }
        if (c10051e.m19313c(512)) {
            if (this.f38818d.m19313c(16) || this.f38818d.m19313c(256)) {
                throw new C8914b("Inconsistent options for exact size serialize", Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER);
            }
            if (((this.f38819e - 1) & this.f38818d.f41091b) != 0) {
                throw new C8914b("Exact size must be a multiple of the Unicode element", Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER);
            }
            return;
        }
        if (this.f38818d.m19313c(32)) {
            if (this.f38818d.m19313c(16) || this.f38818d.m19313c(256)) {
                throw new C8914b("Inconsistent options for read-only packet", Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER);
            }
            this.f38820f = 0;
            return;
        }
        if (this.f38818d.m19313c(16)) {
            if (this.f38818d.m19313c(256)) {
                throw new C8914b("Inconsistent options for non-packet serialize", Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER);
            }
            this.f38820f = 0;
            return;
        }
        if (this.f38820f == 0) {
            this.f38820f = this.f38819e * SpenSettingSelectionInfo.FIND_TYPE_TABLE;
        }
        if (this.f38818d.m19313c(256)) {
            C9419f c9419f = this.f38815a;
            c9419f.getClass();
            try {
                AbstractC11854q8.m21187c("http://ns.adobe.com/xap/1.0/");
                AbstractC11854q8.m21186b("Thumbnails");
                if (AbstractC11878s8.m21251d(c9419f.f38794a, AbstractC11867r9.m21222a("http://ns.adobe.com/xap/1.0/", "Thumbnails"), false, null) != null) {
                    return;
                }
            } catch (C8914b unused) {
            }
            this.f38820f = (this.f38819e * 10000) + this.f38820f;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m18576e(String str, String str2, HashSet hashSet, int i11) throws IOException {
        if (str2 == null) {
            int iIndexOf = str.indexOf(58);
            if (iIndexOf >= 0) {
                String strSubstring = str.substring(0, iIndexOf);
                str.substring(iIndexOf + 1);
                str = strSubstring;
            } else {
                str = "";
            }
            if (str == null || str.length() <= 0) {
                return;
            }
            str2 = AbstractC8915c.f37108a.m2237W(str.concat(":"));
            m18576e(str, str2, hashSet, i11);
        }
        if (hashSet.contains(str)) {
            return;
        }
        m18586o();
        m18585n(i11);
        m18584m("xmlns:");
        m18584m(str);
        m18584m("=\"");
        m18584m(str2);
        m18583l(34);
        hashSet.add(str);
    }

    /* JADX INFO: renamed from: f */
    public final void m18577f(C9422i c9422i, HashSet hashSet, int i11) throws IOException {
        if (c9422i.m18559j().m19313c(Integer.MIN_VALUE)) {
            m18576e(AbstractC6317a.m14162f(1, 0, c9422i.f38803b), c9422i.f38802a, hashSet, i11);
        } else if (c9422i.m18559j().m19313c(256)) {
            Iterator itM18565p = c9422i.m18565p();
            while (itM18565p.hasNext()) {
                m18576e(((C9422i) itM18565p.next()).f38802a, null, hashSet, i11);
            }
        }
        Iterator itM18565p2 = c9422i.m18565p();
        while (itM18565p2.hasNext()) {
            m18577f((C9422i) itM18565p2.next(), hashSet, i11);
        }
        Iterator itM18566q = c9422i.m18566q();
        while (itM18566q.hasNext()) {
            C9422i c9422i2 = (C9422i) itM18566q.next();
            m18576e(c9422i2.f38802a, null, hashSet, i11);
            m18577f(c9422i2, hashSet, i11);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m18578g(C9422i c9422i, boolean z9, int i11) throws IOException {
        if (z9 || c9422i.m18563n()) {
            m18585n(i11);
            m18584m(z9 ? "<rdf:" : "</rdf:");
            if (c9422i.m18559j().m19313c(SpenSettingSelectionInfo.FIND_TYPE_TABLE)) {
                m18584m("Alt");
            } else if (c9422i.m18559j().m19313c(SpenSettingSelectionInfo.FIND_TYPE_FORMULA)) {
                m18584m("Seq");
            } else {
                m18584m("Bag");
            }
            if (!z9 || c9422i.m18563n()) {
                m18584m(">");
            } else {
                m18584m("/>");
            }
            m18586o();
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m18579h() throws IOException, C8914b {
        int i11;
        C6501n0 c6501n0;
        if (!this.f38818d.m19313c(16)) {
            m18585n(0);
            m18584m("<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?>");
            m18586o();
        }
        boolean zM18581j = true;
        if (this.f38818d.m19313c(SpenSettingSelectionInfo.FIND_TYPE_WEB)) {
            i11 = 0;
        } else {
            m18585n(0);
            m18584m("<x:xmpmeta xmlns:x=\"adobe:ns:meta/\" x:xmptk=\"");
            this.f38818d.getClass();
            C0726b0 c0726b0 = AbstractC8915c.f37108a;
            synchronized (AbstractC8915c.class) {
                if (AbstractC8915c.f37109b == null) {
                    String value = "Test.SNAPSHOT";
                    try {
                        Enumeration<URL> resources = AbstractC8915c.class.getClassLoader().getResources("META-INF/MANIFEST.MF");
                        while (resources.hasMoreElements()) {
                            Attributes mainAttributes = new Manifest(resources.nextElement().openStream()).getMainAttributes();
                            if ("com.adobe.xmp.xmpcore".equals(mainAttributes.getValue("Bundle-SymbolicName")) && mainAttributes.getValue("Bundle-Version") != null) {
                                value = mainAttributes.getValue("Bundle-Version");
                                Matcher matcher = Pattern.compile("(\\d+)\\.(\\d+)\\.(\\d+).*").matcher(value);
                                if (matcher.find()) {
                                    Integer.parseInt(matcher.group(1));
                                    Integer.parseInt(matcher.group(2));
                                    Integer.parseInt(matcher.group(3));
                                    break;
                                }
                            }
                        }
                    } catch (IOException unused) {
                    }
                    AbstractC8915c.f37109b = new C6501n0("Adobe XMP Core " + value, 1);
                }
                c6501n0 = AbstractC8915c.f37109b;
            }
            m18584m(c6501n0.f28479b);
            m18584m("\">");
            m18586o();
            i11 = 1;
        }
        m18585n(i11);
        m18584m("<rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\">");
        m18586o();
        if (!this.f38818d.m19313c(128)) {
            int i12 = i11 + 1;
            m18585n(i12);
            m18584m("<rdf:Description rdf:about=");
            m18587p();
            HashSet hashSet = new HashSet();
            hashSet.add("xml");
            hashSet.add("rdf");
            Iterator itM18565p = this.f38815a.f38794a.m18565p();
            while (itM18565p.hasNext()) {
                m18577f((C9422i) itM18565p.next(), hashSet, i11 + 3);
            }
            Iterator itM18565p2 = this.f38815a.f38794a.m18565p();
            while (itM18565p2.hasNext()) {
                zM18581j &= m18581j(i11 + 2, (C9422i) itM18565p2.next());
            }
            if (zM18581j) {
                m18584m("/>");
                m18586o();
            } else {
                m18583l(62);
                m18586o();
                Iterator itM18565p3 = this.f38815a.f38794a.m18565p();
                while (itM18565p3.hasNext()) {
                    m18582k(i11 + 2, (C9422i) itM18565p3.next());
                }
                m18585n(i12);
                m18584m("</rdf:Description>");
                m18586o();
            }
        } else if (this.f38815a.f38794a.m18558i() > 0) {
            C9422i c9422i = this.f38815a.f38794a;
            int i13 = i11 + 1;
            m18585n(i13);
            m18584m("<rdf:Description rdf:about=");
            m18587p();
            HashSet hashSet2 = new HashSet();
            hashSet2.add("xml");
            hashSet2.add("rdf");
            m18577f(c9422i, hashSet2, i11 + 3);
            m18583l(62);
            m18586o();
            Iterator itM18565p4 = this.f38815a.f38794a.m18565p();
            while (itM18565p4.hasNext()) {
                Iterator itM18565p5 = ((C9422i) itM18565p4.next()).m18565p();
                while (itM18565p5.hasNext()) {
                    m18580i((C9422i) itM18565p5.next(), this.f38818d.m19313c(128), false, i11 + 2);
                }
            }
            m18585n(i13);
            m18584m("</rdf:Description>");
            m18586o();
        } else {
            m18585n(i11 + 1);
            m18584m("<rdf:Description rdf:about=");
            m18587p();
            m18584m("/>");
            m18586o();
        }
        m18585n(i11);
        m18584m("</rdf:RDF>");
        m18586o();
        if (!this.f38818d.m19313c(SpenSettingSelectionInfo.FIND_TYPE_WEB)) {
            m18585n(i11 - 1);
            m18584m("</x:xmpmeta>");
            m18586o();
        }
        if (this.f38818d.m19313c(16)) {
            return "";
        }
        this.f38818d.getClass();
        StringBuilder sbM170v = AbstractC0073a.m170v("<?xpacket end=\"");
        sbM170v.append(this.f38818d.m19313c(32) ? 'r' : 'w');
        return AbstractC10177l0.m19441g(sbM170v.toString(), "\"?>");
    }

    /* JADX INFO: renamed from: i */
    public final void m18580i(C9422i c9422i, boolean z9, boolean z11, int i11) throws IOException, C8914b {
        HashSet hashSet;
        boolean z12;
        int i12 = i11;
        String str = c9422i.f38802a;
        if (z11) {
            str = "rdf:value";
        } else if ("[]".equals(str)) {
            str = "rdf:li";
        }
        m18585n(i12);
        m18583l(60);
        m18584m(str);
        Iterator itM18566q = c9422i.m18566q();
        boolean z13 = false;
        boolean z14 = false;
        boolean zEquals = false;
        while (true) {
            boolean zHasNext = itM18566q.hasNext();
            hashSet = f38814g;
            z12 = true;
            if (!zHasNext) {
                break;
            }
            C9422i c9422i2 = (C9422i) itM18566q.next();
            if (hashSet.contains(c9422i2.f38802a)) {
                zEquals = "rdf:resource".equals(c9422i2.f38802a);
                if (!z11) {
                    m18583l(32);
                    m18584m(c9422i2.f38802a);
                    m18584m("=\"");
                    m18574b(c9422i2.f38803b, true);
                    m18583l(34);
                }
            } else {
                z14 = true;
            }
        }
        if (!z14 || z11) {
            if (c9422i.m18559j().m19315f()) {
                if (c9422i.m18559j().m19313c(512)) {
                    m18583l(62);
                    m18586o();
                    int i13 = i12 + 1;
                    m18578g(c9422i, true, i13);
                    if (c9422i.m18559j().m19313c(SpenSettingSelectionInfo.FIND_TYPE_WEB)) {
                        AbstractC11878s8.m21255h(c9422i);
                    }
                    Iterator itM18565p = c9422i.m18565p();
                    while (itM18565p.hasNext()) {
                        m18580i((C9422i) itM18565p.next(), z9, false, i12 + 2);
                    }
                    m18578g(c9422i, false, i13);
                } else if (zEquals) {
                    Iterator itM18565p2 = c9422i.m18565p();
                    while (itM18565p2.hasNext()) {
                        C9422i c9422i3 = (C9422i) itM18565p2.next();
                        if (!m18572c(c9422i3)) {
                            throw new C8914b("Can't mix rdf:resource and complex fields", 202);
                        }
                        m18586o();
                        m18585n(i12 + 1);
                        m18583l(32);
                        m18584m(c9422i3.f38802a);
                        m18584m("=\"");
                        m18574b(c9422i3.f38803b, true);
                        m18583l(34);
                    }
                    m18584m("/>");
                    m18586o();
                } else if (c9422i.m18563n()) {
                    if (z9) {
                        m18584m(">");
                        m18586o();
                        i12++;
                        m18585n(i12);
                        m18584m("<rdf:Description");
                        m18584m(">");
                    } else {
                        m18584m(" rdf:parseType=\"Resource\">");
                    }
                    m18586o();
                    Iterator itM18565p3 = c9422i.m18565p();
                    while (itM18565p3.hasNext()) {
                        m18580i((C9422i) itM18565p3.next(), z9, false, i12 + 1);
                    }
                    if (z9) {
                        m18585n(i12);
                        m18584m("</rdf:Description>");
                        m18586o();
                        i12--;
                    }
                } else {
                    if (z9) {
                        m18584m(">");
                        m18586o();
                        m18585n(i12 + 1);
                        m18584m("<rdf:Description/>");
                        z13 = true;
                    } else {
                        m18584m(" rdf:parseType=\"Resource\"/>");
                    }
                    m18586o();
                }
                z13 = true;
            } else if (c9422i.m18559j().m19313c(2)) {
                m18584m(" rdf:resource=\"");
                m18574b(c9422i.f38803b, true);
                m18584m("\"/>");
                m18586o();
            } else {
                String str2 = c9422i.f38803b;
                if (str2 == null || "".equals(str2)) {
                    m18584m("/>");
                    m18586o();
                } else {
                    m18583l(62);
                    m18574b(c9422i.f38803b, false);
                    z12 = false;
                    z13 = true;
                }
            }
        } else {
            if (zEquals) {
                throw new C8914b("Can't mix rdf:resource and general qualifiers", 202);
            }
            if (z9) {
                m18584m(">");
                m18586o();
                i12++;
                m18585n(i12);
                m18584m("<rdf:Description");
                m18584m(">");
            } else {
                m18584m(" rdf:parseType=\"Resource\">");
            }
            m18586o();
            int i14 = i12 + 1;
            m18580i(c9422i, z9, true, i14);
            Iterator itM18566q2 = c9422i.m18566q();
            while (itM18566q2.hasNext()) {
                C9422i c9422i4 = (C9422i) itM18566q2.next();
                if (!hashSet.contains(c9422i4.f38802a)) {
                    m18580i(c9422i4, z9, false, i14);
                }
            }
            if (z9) {
                m18585n(i12);
                m18584m("</rdf:Description>");
                m18586o();
                i12--;
            }
            z13 = true;
        }
        if (z13) {
            if (z12) {
                m18585n(i12);
            }
            m18584m("</");
            m18584m(str);
            m18583l(62);
            m18586o();
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m18581j(int i11, C9422i c9422i) throws IOException {
        Iterator itM18565p = c9422i.m18565p();
        boolean z9 = true;
        while (itM18565p.hasNext()) {
            C9422i c9422i2 = (C9422i) itM18565p.next();
            if (m18572c(c9422i2)) {
                m18586o();
                m18585n(i11);
                m18584m(c9422i2.f38802a);
                m18584m("=\"");
                m18574b(c9422i2.f38803b, true);
                m18583l(34);
            } else {
                z9 = false;
            }
        }
        return z9;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0004 A[SYNTHETIC] */
    /* JADX INFO: renamed from: k */
    public final void m18582k(int i11, C9422i c9422i) throws IOException, C8914b {
        boolean z9;
        boolean zBooleanValue;
        Boolean bool;
        Boolean bool2;
        Iterator itM18565p = c9422i.m18565p();
        while (itM18565p.hasNext()) {
            C9422i c9422i2 = (C9422i) itM18565p.next();
            if (!m18572c(c9422i2)) {
                String str = c9422i2.f38802a;
                if ("[]".equals(str)) {
                    str = "rdf:li";
                }
                m18585n(i11);
                m18583l(60);
                m18584m(str);
                Iterator itM18566q = c9422i2.m18566q();
                boolean z11 = false;
                boolean z12 = false;
                boolean zEquals = false;
                while (true) {
                    z9 = true;
                    if (!itM18566q.hasNext()) {
                        break;
                    }
                    C9422i c9422i3 = (C9422i) itM18566q.next();
                    if (f38814g.contains(c9422i3.f38802a)) {
                        zEquals = "rdf:resource".equals(c9422i3.f38802a);
                        m18583l(32);
                        m18584m(c9422i3.f38802a);
                        m18584m("=\"");
                        m18574b(c9422i3.f38803b, true);
                        m18583l(34);
                    } else {
                        z12 = true;
                    }
                }
                if (z12) {
                    m18584m(" rdf:parseType=\"Resource\">");
                    m18586o();
                    int i12 = i11 + 1;
                    m18580i(c9422i2, false, true, i12);
                    Iterator itM18566q2 = c9422i2.m18566q();
                    while (itM18566q2.hasNext()) {
                        m18580i((C9422i) itM18566q2.next(), false, false, i12);
                    }
                } else {
                    if (!c9422i2.m18559j().m19315f()) {
                        Boolean bool3 = Boolean.TRUE;
                        if (c9422i2.m18559j().m19313c(2)) {
                            m18584m(" rdf:resource=\"");
                            m18574b(c9422i2.f38803b, true);
                            m18584m("\"/>");
                            m18586o();
                            bool = Boolean.FALSE;
                        } else {
                            String str2 = c9422i2.f38803b;
                            if (str2 == null || str2.length() == 0) {
                                m18584m("/>");
                                m18586o();
                                bool = Boolean.FALSE;
                            } else {
                                m18583l(62);
                                m18574b(c9422i2.f38803b, false);
                                bool2 = Boolean.FALSE;
                            }
                            Object[] objArr = {bool3, bool2};
                            boolean zBooleanValue2 = ((Boolean) objArr[0]).booleanValue();
                            zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                            z9 = zBooleanValue2;
                        }
                        bool3 = bool;
                        bool2 = bool3;
                        Object[] objArr2 = {bool3, bool2};
                        boolean zBooleanValue3 = ((Boolean) objArr2[0]).booleanValue();
                        zBooleanValue = ((Boolean) objArr2[1]).booleanValue();
                        z9 = zBooleanValue3;
                    } else if (c9422i2.m18559j().m19313c(512)) {
                        m18583l(62);
                        m18586o();
                        int i13 = i11 + 1;
                        m18578g(c9422i2, true, i13);
                        if (c9422i2.m18559j().m19313c(SpenSettingSelectionInfo.FIND_TYPE_WEB)) {
                            AbstractC11878s8.m21255h(c9422i2);
                        }
                        m18582k(i11 + 2, c9422i2);
                        m18578g(c9422i2, false, i13);
                    } else {
                        Iterator itM18565p2 = c9422i2.m18565p();
                        boolean z13 = false;
                        boolean z14 = false;
                        while (itM18565p2.hasNext()) {
                            if (m18572c((C9422i) itM18565p2.next())) {
                                z13 = true;
                            } else {
                                z14 = true;
                            }
                            if (z13 && z14) {
                                break;
                            }
                        }
                        if (zEquals && z14) {
                            throw new C8914b("Can't mix rdf:resource qualifier and element fields", 202);
                        }
                        if (!c9422i2.m18563n()) {
                            m18584m(" rdf:parseType=\"Resource\"/>");
                            m18586o();
                        } else if (z14) {
                            if (z13) {
                                m18583l(62);
                                m18586o();
                                int i14 = i11 + 1;
                                m18585n(i14);
                                m18584m("<rdf:Description");
                                m18581j(i11 + 2, c9422i2);
                                m18584m(">");
                                m18586o();
                                m18582k(i14, c9422i2);
                                m18585n(i14);
                                m18584m("</rdf:Description>");
                                m18586o();
                            } else {
                                m18584m(" rdf:parseType=\"Resource\">");
                                m18586o();
                                m18582k(i11 + 1, c9422i2);
                            }
                            z11 = true;
                        } else {
                            m18581j(i11 + 1, c9422i2);
                            m18584m("/>");
                            m18586o();
                        }
                        zBooleanValue = true;
                        z9 = z11;
                    }
                    if (!z9) {
                        if (zBooleanValue) {
                            m18585n(i11);
                        }
                        m18584m("</");
                        m18584m(str);
                        m18583l(62);
                        m18586o();
                    }
                }
                zBooleanValue = true;
                if (!z9) {
                    if (zBooleanValue) {
                        m18585n(i11);
                    }
                    m18584m("</");
                    m18584m(str);
                    m18583l(62);
                    m18586o();
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m18583l(int i11) throws IOException {
        this.f38817c.write(i11);
    }

    /* JADX INFO: renamed from: m */
    public final void m18584m(String str) throws IOException {
        this.f38817c.write(str);
    }

    /* JADX INFO: renamed from: n */
    public final void m18585n(int i11) throws IOException {
        this.f38818d.getClass();
        while (i11 > 0) {
            this.f38817c.write(this.f38818d.f41093d);
            i11--;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m18586o() throws IOException {
        this.f38817c.write(this.f38818d.f41092c);
    }

    /* JADX INFO: renamed from: p */
    public final void m18587p() throws IOException {
        m18583l(34);
        String str = this.f38815a.f38794a.f38802a;
        if (str != null) {
            m18574b(str, true);
        }
        m18583l(34);
    }
}
