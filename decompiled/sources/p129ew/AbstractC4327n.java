package p129ew;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import mw.C7381i;
import mw.EnumC7380h;
import p489uw.C10470c;

/* JADX INFO: renamed from: ew.n */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4327n {

    /* JADX INFO: renamed from: a */
    public static final List f21616a;

    /* JADX INFO: renamed from: b */
    public static final List f21617b;

    /* JADX INFO: renamed from: c */
    public static final Object f21618c;

    /* JADX INFO: renamed from: d */
    public static final Object f21619d = null;

    /* JADX INFO: renamed from: e */
    public static final LinkedHashMap f21620e;

    static {
        EnumC4307a enumC4307a = EnumC4307a.FIELD;
        EnumC4307a enumC4307a2 = EnumC4307a.METHOD_RETURN_TYPE;
        EnumC4307a enumC4307a3 = EnumC4307a.VALUE_PARAMETER;
        List listM15780j = AbstractC7333p.m15780j(enumC4307a, enumC4307a2, enumC4307a3, EnumC4307a.TYPE_PARAMETER_BOUNDS, EnumC4307a.TYPE_USE);
        f21616a = listM15780j;
        List listM15779i = AbstractC7333p.m15779i(enumC4307a3);
        f21617b = listM15779i;
        C10470c c10470c = AbstractC4337x.f21659a;
        EnumC7380h enumC7380h = EnumC7380h.NOT_NULL;
        Map mapM15640g = AbstractC7313b0.m15640g(new Pair(c10470c, new C4326m(new C7381i(enumC7380h, false), listM15780j, false, true)), new Pair(AbstractC4337x.f21660b, new C4326m(new C7381i(enumC7380h, false), listM15780j, false, true)), new Pair(AbstractC4337x.f21661c, new C4326m(new C7381i(EnumC7380h.FORCE_FLEXIBILITY, false), listM15780j, 4)));
        f21618c = mapM15640g;
        f21620e = AbstractC7313b0.m15641h(mapM15640g, AbstractC7313b0.m15640g(new Pair(AbstractC4337x.f21666h, new C4326m(new C7381i(enumC7380h, false), listM15779i, 12)), new Pair(AbstractC4337x.f21667i, new C4326m(new C7381i(EnumC7380h.NULLABLE, false), listM15779i, 12))));
    }
}
