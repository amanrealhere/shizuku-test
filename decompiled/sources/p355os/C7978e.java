package p355os;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import p081d2.AbstractC3726b;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: os.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C7978e extends AbstractC3726b {

    /* JADX INFO: renamed from: f */
    public static final C7978e f33867f = new C7978e("*", "*", C7339v.f30921a);

    /* JADX INFO: renamed from: d */
    public final String f33868d;

    /* JADX INFO: renamed from: e */
    public final String f33869e;

    public C7978e(String str, String str2, String str3, List list) {
        super(str3, list);
        this.f33868d = str;
        this.f33869e = str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        if (p566xx.AbstractC12172v.m21687h(r1.f33892b, r7, true) != false) goto L21;
     */
    /* JADX INFO: renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C7978e m17050A(String str) {
        List<C7986j> list = (List) this.f19915c;
        int size = list.size();
        if (size != 0) {
            if (size == 1) {
                C7986j c7986j = (C7986j) list.get(0);
                if (AbstractC12172v.m21687h(c7986j.f33891a, "charset", true)) {
                }
            } else if (!list.isEmpty()) {
                for (C7986j c7986j2 : list) {
                    if (AbstractC12172v.m21687h(c7986j2.f33891a, "charset", true) && AbstractC12172v.m21687h(c7986j2.f33892b, str, true)) {
                        return this;
                    }
                }
            }
        }
        return new C7978e(this.f33868d, this.f33869e, (String) this.f19914b, AbstractC7332o.m15745g0(list, new C7986j("charset", str)));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7978e)) {
            return false;
        }
        C7978e c7978e = (C7978e) obj;
        return AbstractC12172v.m21687h(this.f33868d, c7978e.f33868d, true) && AbstractC12172v.m21687h(this.f33869e, c7978e.f33869e, true) && AbstractC6405j.m14274b((List) this.f19915c, (List) c7978e.f19915c);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.f33868d.toLowerCase(locale);
        AbstractC6405j.m14277e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.f33869e.toLowerCase(locale);
        AbstractC6405j.m14277e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int iHashCode2 = lowerCase2.hashCode();
        return (((List) this.f19915c).hashCode() * 31) + iHashCode2 + (iHashCode * 31) + iHashCode;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m17051z(C7978e pattern) {
        boolean zM21687h;
        AbstractC6405j.m14278f(pattern, "pattern");
        String str = pattern.f33869e;
        String str2 = pattern.f33868d;
        if (!AbstractC6405j.m14274b(str2, "*") && !AbstractC12172v.m21687h(str2, this.f33868d, true)) {
            return false;
        }
        if (!AbstractC6405j.m14274b(str, "*") && !AbstractC12172v.m21687h(str, this.f33869e, true)) {
            return false;
        }
        for (C7986j c7986j : (List) pattern.f19915c) {
            String str3 = c7986j.f33891a;
            String str4 = c7986j.f33892b;
            if (!AbstractC6405j.m14274b(str3, "*")) {
                String strM11032w = m11032w(str3);
                zM21687h = AbstractC6405j.m14274b(str4, "*") ? strM11032w != null : AbstractC12172v.m21687h(strM11032w, str4, true);
            } else if (!AbstractC6405j.m14274b(str4, "*")) {
                List list = (List) this.f19915c;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (AbstractC12172v.m21687h(((C7986j) it.next()).f33892b, str4, true)) {
                            }
                        }
                    }
                }
            }
            if (!zM21687h) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7978e(String contentType, String contentSubtype, List parameters) {
        this(contentType, contentSubtype, contentType + '/' + contentSubtype, parameters);
        AbstractC6405j.m14278f(contentType, "contentType");
        AbstractC6405j.m14278f(contentSubtype, "contentSubtype");
        AbstractC6405j.m14278f(parameters, "parameters");
    }
}
