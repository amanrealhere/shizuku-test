package ws;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ws.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C11477h {

    /* JADX INFO: renamed from: b */
    public static final C11477h f44446b;

    /* JADX INFO: renamed from: c */
    public static final C11477h f44447c;

    /* JADX INFO: renamed from: d */
    public static final C11477h f44448d;

    /* JADX INFO: renamed from: e */
    public static final C11477h f44449e;

    /* JADX INFO: renamed from: f */
    public static final C11477h f44450f;

    /* JADX INFO: renamed from: g */
    public static final C11477h f44451g;

    /* JADX INFO: renamed from: a */
    public final String f44452a;

    static {
        new C11477h("2.5.4.10");
        new C11477h("2.5.4.11");
        new C11477h("2.5.4.6");
        new C11477h("2.5.4.3");
        new C11477h("2.5.29.17");
        new C11477h("2.5.29.19");
        new C11477h("2.5.29.15");
        new C11477h("2.5.29.37");
        new C11477h("1.3.6.1.5.5.7.3.1");
        new C11477h("1.3.6.1.5.5.7.3.2");
        new C11477h("1 2 840 113549 1 1 1");
        new C11477h("1.2.840.10045.2.1");
        f44446b = new C11477h("1.2.840.10045.4.3.3");
        f44447c = new C11477h("1.2.840.10045.4.3.2");
        f44448d = new C11477h("1.2.840.113549.1.1.13");
        f44449e = new C11477h("1.2.840.113549.1.1.12");
        f44450f = new C11477h("1.2.840.113549.1.1.11");
        f44451g = new C11477h("1.2.840.113549.1.1.5");
        new C11477h("1.2.840.10045.3.1.7");
    }

    public C11477h(String str) {
        this.f44452a = str;
        List listM21661P = AbstractC12165o.m21661P(str, new String[]{".", " "}, 6);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM21661P, 10));
        Iterator it = listM21661P.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt(AbstractC12165o.m21669X((String) it.next()).toString())));
        }
        AbstractC7332o.m15760u0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11477h) && AbstractC6405j.m14274b(this.f44452a, ((C11477h) obj).f44452a);
    }

    public final int hashCode() {
        return this.f44452a.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("OID(identifier="), this.f44452a, ')');
    }
}
