package p378pv;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p489uw.C10470c;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: pv.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C8286n {

    /* JADX INFO: renamed from: c */
    public static final C8286n f34865c = new C8286n(AbstractC7333p.m15780j(C8280h.f34857c, C8283k.f34860c, C8281i.f34858c, C8282j.f34859c));

    /* JADX INFO: renamed from: a */
    public final List f34866a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f34867b;

    public C8286n(List list) {
        this.f34866a = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            C10470c c10470c = ((AbstractC8284l) obj).f34861a;
            Object arrayList = linkedHashMap.get(c10470c);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(c10470c, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f34867b = linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public final C8285m m17375a(String className, C10470c packageFqName) {
        Integer numValueOf;
        AbstractC6405j.m14278f(packageFqName, "packageFqName");
        AbstractC6405j.m14278f(className, "className");
        List<AbstractC8284l> list = (List) this.f34867b.get(packageFqName);
        if (list != null) {
            for (AbstractC8284l abstractC8284l : list) {
                int i11 = 0;
                if (AbstractC12172v.m21694o(className, abstractC8284l.f34862b, false)) {
                    String strSubstring = className.substring(abstractC8284l.f34862b.length());
                    AbstractC6405j.m14277e(strSubstring, "substring(...)");
                    if (strSubstring.length() == 0) {
                        numValueOf = null;
                        break;
                    }
                    int length = strSubstring.length();
                    int i12 = 0;
                    while (true) {
                        if (i11 >= length) {
                            numValueOf = Integer.valueOf(i12);
                            break;
                        }
                        int iCharAt = strSubstring.charAt(i11) - '0';
                        if (iCharAt < 0 || iCharAt >= 10) {
                            numValueOf = null;
                            break;
                        }
                        i12 = (i12 * 10) + iCharAt;
                        i11++;
                    }
                    if (numValueOf != null) {
                        return new C8285m(abstractC8284l, numValueOf.intValue());
                    }
                }
            }
        }
        return null;
    }
}
