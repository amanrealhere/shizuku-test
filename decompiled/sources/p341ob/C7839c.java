package p341ob;

import java.io.IOException;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import p475ub.C10355p;
import p475ub.C10356q;
import p475ub.C10358s;
import p501vb.AbstractC10746a;
import p501vb.C10747b;
import p609zb.AbstractC13087n;

/* JADX INFO: renamed from: ob.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7839c extends C10358s {

    /* JADX INFO: renamed from: L */
    public static final C10747b f32661L = new C10747b("=&-_.!~*'()@:$,;/?:", false);

    /* JADX INFO: renamed from: H */
    public final String f32662H;

    /* JADX INFO: renamed from: c */
    public final String f32663c;

    /* JADX INFO: renamed from: d */
    public final String f32664d;

    /* JADX INFO: renamed from: e */
    public final String f32665e;

    /* JADX INFO: renamed from: f */
    public final int f32666f;

    /* JADX INFO: renamed from: s */
    public ArrayList f32667s;

    public C7839c(URI uri) {
        this(uri.getScheme(), uri.getHost(), uri.getPort(), uri.getRawPath(), uri.getRawFragment(), uri.getRawQuery(), uri.getRawUserInfo());
    }

    /* JADX INFO: renamed from: d */
    public static boolean m16568d(boolean z9, StringBuilder sb2, String str, Object obj) {
        if (z9) {
            sb2.append('?');
            z9 = false;
        } else {
            sb2.append('&');
        }
        sb2.append(str);
        String strM20080a = AbstractC10746a.f42888d.m20080a(obj.toString());
        if (strM20080a.length() != 0) {
            sb2.append('=');
            sb2.append(strM20080a);
        }
        return z9;
    }

    /* JADX INFO: renamed from: e */
    public final void m16570e(StringBuilder sb2) {
        int size = this.f32667s.size();
        for (int i11 = 0; i11 < size; i11++) {
            String str = (String) this.f32667s.get(i11);
            if (i11 != 0) {
                sb2.append('/');
            }
            if (str.length() != 0) {
                sb2.append(AbstractC10746a.f42886b.m20080a(str));
            }
        }
    }

    @Override // p475ub.C10358s, java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (super.equals(obj) && (obj instanceof C7839c)) {
            return m16571f().equals(((C7839c) obj).m16571f());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final String m16571f() {
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        String str = this.f32663c;
        str.getClass();
        sb3.append(str);
        sb3.append("://");
        String str2 = this.f32665e;
        if (str2 != null) {
            sb3.append(AbstractC10746a.f42887c.m20080a(str2));
            sb3.append('@');
        }
        String str3 = this.f32664d;
        str3.getClass();
        sb3.append(str3);
        int i11 = this.f32666f;
        if (i11 != -1) {
            sb3.append(':');
            sb3.append(i11);
        }
        sb2.append(sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        if (this.f32667s != null) {
            m16570e(sb4);
        }
        Iterator it = new C10356q(this).iterator();
        boolean zM16568d = true;
        while (true) {
            C10355p c10355p = (C10355p) it;
            if (!c10355p.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c10355p.next();
            Object value = entry.getValue();
            if (value != null) {
                String strM20080a = AbstractC10746a.f42888d.m20080a((String) entry.getKey());
                if (value instanceof Collection) {
                    Iterator it2 = ((Collection) value).iterator();
                    while (it2.hasNext()) {
                        zM16568d = m16568d(zM16568d, sb4, strM20080a, it2.next());
                    }
                } else {
                    zM16568d = m16568d(zM16568d, sb4, strM20080a, value);
                }
            }
        }
        String str4 = this.f32662H;
        if (str4 != null) {
            sb4.append('#');
            sb4.append(f32661L.m20080a(str4));
        }
        sb2.append(sb4.toString());
        return sb2.toString();
    }

    @Override // p475ub.C10358s, java.util.AbstractMap
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final C7839c clone() {
        C7839c c7839c = (C7839c) super.clone();
        if (this.f32667s != null) {
            c7839c.f32667s = new ArrayList(this.f32667s);
        }
        return c7839c;
    }

    @Override // p475ub.C10358s, java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return m16571f().hashCode();
    }

    @Override // p475ub.C10358s, java.util.AbstractMap
    public final String toString() {
        return m16571f();
    }

    public C7839c(URL url) {
        this(url.getProtocol(), url.getHost(), url.getPort(), url.getPath(), url.getRef(), url.getQuery(), url.getUserInfo());
    }

    public C7839c(String str, String str2, int i11, String str3, String str4, String str5, String str6) {
        ArrayList arrayList;
        String strSubstring;
        String strDecode;
        this.f32666f = -1;
        this.f32663c = str.toLowerCase(Locale.US);
        this.f32664d = str2;
        this.f32666f = i11;
        if (str3 == null || str3.length() == 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            boolean z9 = true;
            int i12 = 0;
            while (z9) {
                int iIndexOf = str3.indexOf(47, i12);
                boolean z11 = iIndexOf != -1;
                if (z11) {
                    strSubstring = str3.substring(i12, iIndexOf);
                } else {
                    strSubstring = str3.substring(i12);
                }
                C10747b c10747b = AbstractC10746a.f42885a;
                if (strSubstring == null) {
                    strDecode = null;
                } else {
                    try {
                        strDecode = URLDecoder.decode(strSubstring.replace("+", "%2B"), StandardCharsets.UTF_8.name());
                    } catch (UnsupportedEncodingException e2) {
                        throw new RuntimeException(e2);
                    }
                }
                arrayList.add(strDecode);
                i12 = iIndexOf + 1;
                z9 = z11;
            }
        }
        this.f32667s = arrayList;
        this.f32662H = str4 != null ? AbstractC10746a.m20079a(str4) : null;
        if (str5 != null) {
            String str7 = AbstractC7852p.f32723a;
            try {
                AbstractC7852p.m16603a(new StringReader(str5), this, true);
            } catch (IOException e11) {
                AbstractC13087n.m22561a(e11);
                throw new RuntimeException(e11);
            }
        }
        this.f32665e = str6 != null ? AbstractC10746a.m20079a(str6) : null;
    }

    public C7839c(String str) {
        try {
            this(new URL(str));
        } catch (MalformedURLException e2) {
            throw new IllegalArgumentException(e2);
        }
    }
}
