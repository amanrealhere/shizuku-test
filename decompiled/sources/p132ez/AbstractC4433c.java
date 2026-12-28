package p132ez;

import cz.AbstractC3599h;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import mu.AbstractC7313b0;
import p513vy.C10852a0;
import p598yy.C12901c;

/* JADX INFO: renamed from: ez.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4433c {

    /* JADX INFO: renamed from: a */
    public static final CopyOnWriteArraySet f21951a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b */
    public static final Map f21952b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r5 = C10852a0.class.getPackage();
        String name = r5 != null ? r5.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(C10852a0.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(AbstractC3599h.class.getName(), "okhttp.Http2");
        linkedHashMap.put(C12901c.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f21952b = AbstractC7313b0.m15644k(linkedHashMap);
    }
}
