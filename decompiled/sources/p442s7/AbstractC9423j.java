package p442s7;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.HashMap;
import java.util.Iterator;
import p417r7.C8914b;
import p472u7.C10050d;

/* JADX INFO: renamed from: s7.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9423j {

    /* JADX INFO: renamed from: a */
    public static final HashMap f38809a = new HashMap();

    static {
        C10050d c10050d = new C10050d();
        c10050d.m19314e(512, true);
        f38809a.put("dc:contributor", c10050d);
        f38809a.put("dc:language", c10050d);
        f38809a.put("dc:publisher", c10050d);
        f38809a.put("dc:relation", c10050d);
        f38809a.put("dc:subject", c10050d);
        f38809a.put("dc:type", c10050d);
        C10050d c10050d2 = new C10050d();
        c10050d2.m19314e(512, true);
        c10050d2.m19314e(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, true);
        f38809a.put("dc:creator", c10050d2);
        f38809a.put("dc:date", c10050d2);
        C10050d c10050d3 = new C10050d();
        c10050d3.m19314e(512, true);
        c10050d3.m19314e(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, true);
        c10050d3.m19314e(SpenSettingSelectionInfo.FIND_TYPE_TABLE, true);
        c10050d3.m19314e(SpenSettingSelectionInfo.FIND_TYPE_WEB, true);
        f38809a.put("dc:description", c10050d3);
        f38809a.put("dc:rights", c10050d3);
        f38809a.put("dc:title", c10050d3);
    }

    /* JADX INFO: renamed from: a */
    public static void m18569a(C9422i c9422i, C9422i c9422i2, boolean z9) throws C8914b {
        if (!c9422i.f38803b.equals(c9422i2.f38803b) || c9422i.m18558i() != c9422i2.m18558i()) {
            throw new C8914b("Mismatch between alias and base nodes", 203);
        }
        if (!z9 && (!c9422i.f38802a.equals(c9422i2.f38802a) || !c9422i.m18559j().equals(c9422i2.m18559j()) || c9422i.m18562m() != c9422i2.m18562m())) {
            throw new C8914b("Mismatch between alias and base nodes", 203);
        }
        Iterator itM18565p = c9422i.m18565p();
        Iterator itM18565p2 = c9422i2.m18565p();
        while (itM18565p.hasNext() && itM18565p2.hasNext()) {
            m18569a((C9422i) itM18565p.next(), (C9422i) itM18565p2.next(), false);
        }
        Iterator itM18566q = c9422i.m18566q();
        Iterator itM18566q2 = c9422i2.m18566q();
        while (itM18566q.hasNext() && itM18566q2.hasNext()) {
            m18569a((C9422i) itM18566q.next(), (C9422i) itM18566q2.next(), false);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18570b(C9422i c9422i) throws C8914b {
        if (c9422i.m18559j().m19313c(512)) {
            C10050d c10050dM18559j = c9422i.m18559j();
            c10050dM18559j.m19314e(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, true);
            c10050dM18559j.m19314e(SpenSettingSelectionInfo.FIND_TYPE_TABLE, true);
            c10050dM18559j.m19314e(SpenSettingSelectionInfo.FIND_TYPE_WEB, true);
            Iterator itM18565p = c9422i.m18565p();
            while (itM18565p.hasNext()) {
                C9422i c9422i2 = (C9422i) itM18565p.next();
                if (c9422i2.m18559j().m19315f()) {
                    itM18565p.remove();
                } else if (!c9422i2.m18559j().m19313c(64)) {
                    String str = c9422i2.f38803b;
                    if (str == null || str.length() == 0) {
                        itM18565p.remove();
                    } else {
                        c9422i2.m18553c(new C9422i("xml:lang", "x-repair", null));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m18571c(Iterator it, C9422i c9422i, C9422i c9422i2) throws C8914b {
        if (c9422i2.m18559j().m19313c(SpenSettingSelectionInfo.FIND_TYPE_WEB)) {
            if (c9422i.m18559j().m19313c(64)) {
                throw new C8914b("Alias to x-default already has a language qualifier", 203);
            }
            c9422i.m18553c(new C9422i("xml:lang", "x-default", null));
        }
        it.remove();
        c9422i.f38802a = "[]";
        c9422i2.m18552b(c9422i);
    }
}
