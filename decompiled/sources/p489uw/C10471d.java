package p489uw;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: uw.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C10471d {

    /* JADX INFO: renamed from: e */
    public static final C10473f f41886e = C10473f.m19775g("<root>");

    /* JADX INFO: renamed from: a */
    public final String f41887a;

    /* JADX INFO: renamed from: b */
    public transient C10470c f41888b;

    /* JADX INFO: renamed from: c */
    public transient C10471d f41889c;

    /* JADX INFO: renamed from: d */
    public transient C10473f f41890d;

    static {
        AbstractC6405j.m14277e(Pattern.compile("\\."), "compile(...)");
    }

    public C10471d(String fqName, C10470c c10470c) {
        AbstractC6405j.m14278f(fqName, "fqName");
        this.f41887a = fqName;
        this.f41888b = c10470c;
    }

    /* JADX INFO: renamed from: f */
    public static final List m19762f(C10471d c10471d) {
        if (c10471d.m19765c()) {
            return new ArrayList();
        }
        List listM19762f = m19762f(c10471d.m19767e());
        listM19762f.add(c10471d.m19768g());
        return listM19762f;
    }

    /* JADX INFO: renamed from: a */
    public final C10471d m19763a(C10473f name) {
        String strM19776b;
        AbstractC6405j.m14278f(name, "name");
        if (m19765c()) {
            strM19776b = name.m19776b();
        } else {
            strM19776b = this.f41887a + '.' + name.m19776b();
        }
        AbstractC6405j.m14275c(strM19776b);
        return new C10471d(strM19776b, this, name);
    }

    /* JADX INFO: renamed from: b */
    public final void m19764b() {
        String str = this.f41887a;
        int length = str.length() - 1;
        boolean z9 = false;
        while (true) {
            if (length < 0) {
                length = -1;
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt == '.' && !z9) {
                break;
            }
            if (cCharAt == '`') {
                z9 = !z9;
            } else if (cCharAt == '\\') {
                length--;
            }
            length--;
        }
        if (length < 0) {
            this.f41890d = C10473f.m19772d(str);
            this.f41889c = C10470c.f41883c.f41884a;
            return;
        }
        String strSubstring = str.substring(length + 1);
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        this.f41890d = C10473f.m19772d(strSubstring);
        String strSubstring2 = str.substring(0, length);
        AbstractC6405j.m14277e(strSubstring2, "substring(...)");
        this.f41889c = new C10471d(strSubstring2);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m19765c() {
        return this.f41887a.length() == 0;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m19766d() {
        return this.f41888b != null || AbstractC12165o.m21679z(this.f41887a, '<', 0, 6) < 0;
    }

    /* JADX INFO: renamed from: e */
    public final C10471d m19767e() {
        C10471d c10471d = this.f41889c;
        if (c10471d != null) {
            return c10471d;
        }
        if (m19765c()) {
            throw new IllegalStateException("root");
        }
        m19764b();
        C10471d c10471d2 = this.f41889c;
        AbstractC6405j.m14275c(c10471d2);
        return c10471d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10471d) {
            return AbstractC6405j.m14274b(this.f41887a, ((C10471d) obj).f41887a);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final C10473f m19768g() {
        C10473f c10473f = this.f41890d;
        if (c10473f != null) {
            return c10473f;
        }
        if (m19765c()) {
            throw new IllegalStateException("root");
        }
        m19764b();
        C10473f c10473f2 = this.f41890d;
        AbstractC6405j.m14275c(c10473f2);
        return c10473f2;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m19769h(C10473f segment) {
        AbstractC6405j.m14278f(segment, "segment");
        if (!m19765c()) {
            String str = this.f41887a;
            int iM21679z = AbstractC12165o.m21679z(str, '.', 0, 6);
            if (iM21679z == -1) {
                iM21679z = str.length();
            }
            int i11 = iM21679z;
            String strM19776b = segment.m19776b();
            AbstractC6405j.m14277e(strM19776b, "asString(...)");
            if (i11 == strM19776b.length() && AbstractC12172v.m21689j(0, 0, i11, this.f41887a, strM19776b, false)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f41887a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final C10470c m19770i() {
        C10470c c10470c = this.f41888b;
        if (c10470c != null) {
            return c10470c;
        }
        C10470c c10470c2 = new C10470c(this);
        this.f41888b = c10470c2;
        return c10470c2;
    }

    public final String toString() {
        if (!m19765c()) {
            return this.f41887a;
        }
        String strM19776b = f41886e.m19776b();
        AbstractC6405j.m14277e(strM19776b, "asString(...)");
        return strM19776b;
    }

    public C10471d(String str) {
        this.f41887a = str;
    }

    public C10471d(String str, C10471d c10471d, C10473f c10473f) {
        this.f41887a = str;
        this.f41889c = c10471d;
        this.f41890d = c10473f;
    }
}
