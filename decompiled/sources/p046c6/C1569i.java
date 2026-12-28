package p046c6;

import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10133h0;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12166p;

/* JADX INFO: renamed from: c6.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1569i {

    /* JADX INFO: renamed from: a */
    public final String f6416a;

    /* JADX INFO: renamed from: b */
    public final String f6417b;

    /* JADX INFO: renamed from: c */
    public final boolean f6418c;

    /* JADX INFO: renamed from: d */
    public final int f6419d;

    /* JADX INFO: renamed from: e */
    public final String f6420e;

    /* JADX INFO: renamed from: f */
    public final int f6421f;

    /* JADX INFO: renamed from: g */
    public final int f6422g;

    public C1569i(String name, String type, boolean z9, int i11, String str, int i12) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(type, "type");
        this.f6416a = name;
        this.f6417b = type;
        this.f6418c = z9;
        this.f6419d = i11;
        this.f6420e = str;
        this.f6421f = i12;
        String upperCase = type.toUpperCase(Locale.ROOT);
        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
        this.f6422g = AbstractC12165o.m21672s(upperCase, "INT", false) ? 3 : (AbstractC12165o.m21672s(upperCase, "CHAR", false) || AbstractC12165o.m21672s(upperCase, "CLOB", false) || AbstractC12165o.m21672s(upperCase, "TEXT", false)) ? 2 : AbstractC12165o.m21672s(upperCase, "BLOB", false) ? 5 : (AbstractC12165o.m21672s(upperCase, "REAL", false) || AbstractC12165o.m21672s(upperCase, "FLOA", false) || AbstractC12165o.m21672s(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1569i) {
                boolean z9 = this.f6419d > 0;
                C1569i c1569i = (C1569i) obj;
                int i11 = c1569i.f6421f;
                if (z9 == (c1569i.f6419d > 0) && AbstractC6405j.m14274b(this.f6416a, c1569i.f6416a) && this.f6418c == c1569i.f6418c) {
                    String str = c1569i.f6420e;
                    int i12 = this.f6421f;
                    String str2 = this.f6420e;
                    if ((i12 != 1 || i11 != 2 || str2 == null || AbstractC10133h0.m19378a(str2, str)) && ((i12 != 2 || i11 != 1 || str == null || AbstractC10133h0.m19378a(str, str2)) && ((i12 == 0 || i12 != i11 || (str2 == null ? str == null : AbstractC10133h0.m19378a(str2, str))) && this.f6422g == c1569i.f6422g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.f6416a.hashCode() * 31) + this.f6422g) * 31) + (this.f6418c ? 1231 : 1237)) * 31) + this.f6419d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n            |Column {\n            |   name = '");
        sb2.append(this.f6416a);
        sb2.append("',\n            |   type = '");
        sb2.append(this.f6417b);
        sb2.append("',\n            |   affinity = '");
        sb2.append(this.f6422g);
        sb2.append("',\n            |   notNull = '");
        sb2.append(this.f6418c);
        sb2.append("',\n            |   primaryKeyPosition = '");
        sb2.append(this.f6419d);
        sb2.append("',\n            |   defaultValue = '");
        String str = this.f6420e;
        if (str == null) {
            str = "undefined";
        }
        sb2.append(str);
        sb2.append("'\n            |}\n        ");
        return AbstractC12166p.m21681b(AbstractC12166p.m21683d(sb2.toString()));
    }
}
