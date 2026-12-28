package mw;

import cx.EnumC3577c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import mu.C7311a0;
import mu.C7331n;
import mu.C7343z;
import p233j4.C6078q0;
import p271kx.C6455o;

/* JADX INFO: renamed from: mw.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C7388p {

    /* JADX INFO: renamed from: a */
    public final String f31007a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f31008b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public Pair f31009c = new Pair("V", null);

    public C7388p(C6455o c6455o, String str, String str2) {
        this.f31007a = str2;
    }

    /* JADX INFO: renamed from: a */
    public final void m15805a(String type, C7377e... c7377eArr) {
        C7390r c7390r;
        AbstractC6405j.m14278f(type, "type");
        if (c7377eArr.length == 0) {
            c7390r = null;
        } else {
            C7331n c7331n = new C7331n(1, new C6078q0(5, c7377eArr));
            int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(c7331n, 10));
            if (iM15647a < 16) {
                iM15647a = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
            Iterator it = c7331n.iterator();
            while (true) {
                C7311a0 c7311a0 = (C7311a0) it;
                if (!c7311a0.f30896b.hasNext()) {
                    break;
                }
                C7343z c7343z = (C7343z) c7311a0.next();
                linkedHashMap.put(Integer.valueOf(c7343z.f30924a), (C7377e) c7343z.f30925b);
            }
            c7390r = new C7390r(linkedHashMap);
        }
        this.f31008b.add(new Pair(type, c7390r));
    }

    /* JADX INFO: renamed from: b */
    public final void m15806b(EnumC3577c type) {
        AbstractC6405j.m14278f(type, "type");
        String strM10796d = type.m10796d();
        AbstractC6405j.m14277e(strM10796d, "getDesc(...)");
        this.f31009c = new Pair(strM10796d, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m15807c(String type, C7377e... c7377eArr) {
        AbstractC6405j.m14278f(type, "type");
        C7331n c7331n = new C7331n(1, new C6078q0(5, c7377eArr));
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(c7331n, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        Iterator it = c7331n.iterator();
        while (true) {
            C7311a0 c7311a0 = (C7311a0) it;
            if (!c7311a0.f30896b.hasNext()) {
                this.f31009c = new Pair(type, new C7390r(linkedHashMap));
                return;
            } else {
                C7343z c7343z = (C7343z) c7311a0.next();
                linkedHashMap.put(Integer.valueOf(c7343z.f30924a), (C7377e) c7343z.f30925b);
            }
        }
    }
}
