package p035bp;

import java.util.Iterator;
import java.util.List;
import mu.AbstractC7332o;
import p474u9.AbstractC10288v8;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: bp.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C1186c {

    /* JADX INFO: renamed from: a */
    public String f5040a;

    /* JADX INFO: renamed from: b */
    public String f5041b;

    /* JADX INFO: renamed from: c */
    public List f5042c;

    /* JADX INFO: renamed from: d */
    public EnumC1185b f5043d;

    /* JADX INFO: renamed from: e */
    public C1188e f5044e;

    /* JADX INFO: renamed from: f */
    public C1184a f5045f;

    /* JADX INFO: renamed from: g */
    public boolean f5046g;

    /* JADX INFO: renamed from: h */
    public C1189f f5047h;

    /* JADX INFO: renamed from: i */
    public List f5048i;

    /* JADX INFO: renamed from: a */
    public final C1187d m2862a() {
        String str = this.f5040a;
        AbstractC10288v8.m19551a(str, "appName");
        String str2 = this.f5041b;
        AbstractC10288v8.m19551a(str2, "appId");
        List list = this.f5042c;
        AbstractC10288v8.m19551a(list, "policyEndpoints");
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC12165o.m21648C((String) it.next())) {
                    throw new IllegalStateException("`policyEndpoints` must not contain blank entries");
                }
            }
        }
        if (AbstractC7332o.m15712B(list).size() != list.size()) {
            throw new IllegalStateException("`policyEndpoints` must not contain duplicate entries");
        }
        if (!this.f5046g && list.size() < 2) {
            throw new IllegalStateException("`policyEndpoints` must contain at least 2 entries (primary + backup)");
        }
        List list2 = this.f5048i;
        AbstractC10288v8.m19551a(list2, "models");
        if (list2.isEmpty()) {
            throw new IllegalStateException("`models` must not be empty");
        }
        if (!list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (AbstractC12165o.m21648C((String) it2.next())) {
                    throw new IllegalStateException("`models` must not contain blank entries");
                }
            }
        }
        if (AbstractC7332o.m15712B(list2).size() == list2.size()) {
            return new C1187d(str, str2, list, this.f5043d, this.f5044e, this.f5045f, this.f5047h, list2);
        }
        throw new IllegalStateException("`models` must not contain duplicate entries");
    }
}
