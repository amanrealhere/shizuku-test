package p127eq;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p099dq.AbstractC4012c;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: eq.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4289a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f21542a = 0;

    static {
        AbstractC7329l.m15683Q(new String[]{"localhost", "127.0.0.1", "::1", "10.0.2.2", "10.0.3.2"});
    }

    /* JADX INFO: renamed from: a */
    public static List m11759a(String context, List endpoints) {
        AbstractC6405j.m14278f(endpoints, "endpoints");
        AbstractC6405j.m14278f(context, "context");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(endpoints, 10));
        Iterator it = endpoints.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC12165o.m21669X((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        List listM15712B = AbstractC7332o.m15712B(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listM15712B) {
            if (m11760b((String) obj2)) {
                arrayList3.add(obj2);
            } else {
                arrayList4.add(obj2);
            }
        }
        if (!arrayList4.isEmpty()) {
            AbstractC4012c.m11452d("EndpointSecurity", "Rejected " + arrayList4.size() + " non-TLS " + context + " endpoint(s); plaintext transport is not permitted", null);
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m11760b(String endpoint) {
        AbstractC6405j.m14278f(endpoint, "endpoint");
        String string = AbstractC12165o.m21669X(endpoint).toString();
        if (string.length() > 0 && !AbstractC12172v.m21694o(string, "http://", true)) {
            return true;
        }
        AbstractC12172v.m21694o(AbstractC12165o.m21669X(endpoint).toString(), "http://", true);
        return false;
    }
}
