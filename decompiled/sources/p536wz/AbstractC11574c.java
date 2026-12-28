package p536wz;

import g00.AbstractC5006j;
import g00.C5005i;
import java.util.Hashtable;
import p410qz.C8783q;
import p625zz.AbstractC13230c;
import p625zz.InterfaceC13231d;

/* JADX INFO: renamed from: wz.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11574c {

    /* JADX INFO: renamed from: a */
    public static final Hashtable f44703a = new Hashtable();

    /* JADX INFO: renamed from: b */
    public static final Hashtable f44704b = new Hashtable();

    static {
        m20847a("B-571", InterfaceC13231d.f48526F);
        m20847a("B-409", InterfaceC13231d.f48524D);
        m20847a("B-283", InterfaceC13231d.f48554n);
        m20847a("B-233", InterfaceC13231d.f48560t);
        m20847a("B-163", InterfaceC13231d.f48552l);
        m20847a("K-571", InterfaceC13231d.f48525E);
        m20847a("K-409", InterfaceC13231d.f48523C);
        m20847a("K-283", InterfaceC13231d.f48553m);
        m20847a("K-233", InterfaceC13231d.f48559s);
        m20847a("K-163", InterfaceC13231d.f48542b);
        m20847a("P-521", InterfaceC13231d.f48522B);
        m20847a("P-384", InterfaceC13231d.f48521A);
        m20847a("P-256", InterfaceC13231d.f48528H);
        m20847a("P-224", InterfaceC13231d.f48566z);
        m20847a("P-192", InterfaceC13231d.f48527G);
    }

    /* JADX INFO: renamed from: a */
    public static void m20847a(String str, C8783q c8783q) {
        f44703a.put(str, c8783q);
        f44704b.put(c8783q, str);
    }

    /* JADX INFO: renamed from: b */
    public static C5005i m20848b(C8783q c8783q) {
        AbstractC5006j abstractC5006j;
        if (!f44704b.containsKey(c8783q) || (abstractC5006j = (AbstractC5006j) AbstractC13230c.f48519b.get(c8783q)) == null) {
            return null;
        }
        return abstractC5006j.m12422d();
    }
}
