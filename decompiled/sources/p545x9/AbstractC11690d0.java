package p545x9;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p027b4.C0998f;
import p355os.C7973b0;
import p355os.C7977d0;
import p355os.C7983g0;
import p355os.C7990n;
import p474u9.AbstractC10295w5;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: x9.d0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11690d0 {
    /* JADX INFO: renamed from: a */
    public static final C7983g0 m20969a(C7973b0 builder) {
        AbstractC6405j.m14278f(builder, "builder");
        C7973b0 c7973b0 = new C7973b0();
        m20972d(c7973b0, builder);
        return c7973b0.m17046b();
    }

    /* JADX INFO: renamed from: b */
    public static final String m20970b(C7983g0 c7983g0) {
        StringBuilder sb2 = new StringBuilder();
        String encodedPath = (String) c7983g0.f33882i.getValue();
        String encodedQuery = (String) c7983g0.f33883j.getValue();
        boolean z9 = c7983g0.f33880g;
        AbstractC6405j.m14278f(encodedPath, "encodedPath");
        AbstractC6405j.m14278f(encodedQuery, "encodedQuery");
        if (!AbstractC12165o.m21648C(encodedPath) && !AbstractC12172v.m21694o(encodedPath, "/", false)) {
            sb2.append('/');
        }
        sb2.append((CharSequence) encodedPath);
        if (encodedQuery.length() > 0 || z9) {
            sb2.append((CharSequence) "?");
        }
        sb2.append((CharSequence) encodedQuery);
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static final String m20971c(C7983g0 c7983g0) {
        return c7983g0.f33875b + ':' + c7983g0.m17052a();
    }

    /* JADX INFO: renamed from: d */
    public static final void m20972d(C7973b0 c7973b0, C7973b0 url) {
        AbstractC6405j.m14278f(c7973b0, "<this>");
        AbstractC6405j.m14278f(url, "url");
        C7977d0 c7977d0 = url.f33849a;
        AbstractC6405j.m14278f(c7977d0, "<set-?>");
        c7973b0.f33849a = c7977d0;
        String str = url.f33850b;
        AbstractC6405j.m14278f(str, "<set-?>");
        c7973b0.f33850b = str;
        c7973b0.f33851c = url.f33851c;
        List list = url.f33856h;
        AbstractC6405j.m14278f(list, "<set-?>");
        c7973b0.f33856h = list;
        c7973b0.f33853e = url.f33853e;
        c7973b0.f33854f = url.f33854f;
        C7990n c7990n = new C7990n(1);
        AbstractC10295w5.m19554a(c7990n, url.f33857i);
        c7973b0.f33857i = c7990n;
        c7973b0.f33858j = new C0998f(c7990n);
        String str2 = url.f33855g;
        AbstractC6405j.m14278f(str2, "<set-?>");
        c7973b0.f33855g = str2;
        c7973b0.f33852d = url.f33852d;
    }

    /* JADX INFO: renamed from: e */
    public static final void m20973e(C7973b0 c7973b0, C7983g0 c7983g0) {
        AbstractC6405j.m14278f(c7973b0, "<this>");
        C7977d0 c7977d0 = c7983g0.f33874a;
        AbstractC6405j.m14278f(c7977d0, "<set-?>");
        c7973b0.f33849a = c7977d0;
        String str = c7983g0.f33875b;
        AbstractC6405j.m14278f(str, "<set-?>");
        c7973b0.f33850b = str;
        c7973b0.f33851c = c7983g0.m17052a();
        AbstractC11666b0.m20956d(c7973b0, (String) c7983g0.f33882i.getValue());
        c7973b0.f33853e = (String) c7983g0.f33884k.getValue();
        c7973b0.f33854f = (String) c7983g0.f33885l.getValue();
        C7990n c7990n = new C7990n(1);
        c7990n.m2698H0(AbstractC11654a0.m20943b((String) c7983g0.f33883j.getValue()));
        c7973b0.f33857i = c7990n;
        c7973b0.f33858j = new C0998f(c7990n);
        String str2 = (String) c7983g0.f33886m.getValue();
        AbstractC6405j.m14278f(str2, "<set-?>");
        c7973b0.f33855g = str2;
        c7973b0.f33852d = c7983g0.f33880g;
    }
}
