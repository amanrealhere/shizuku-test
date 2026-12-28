package p474u9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p227iz.C5906g;
import p513vy.EnumC10856c0;

/* JADX INFO: renamed from: u9.c7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10085c7 {
    /* JADX INFO: renamed from: a */
    public static ArrayList m19335a(List protocols) {
        AbstractC6405j.m14278f(protocols, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : protocols) {
            if (((EnumC10856c0) obj) != EnumC10856c0.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((EnumC10856c0) it.next()).toString());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m19336b(List protocols) {
        AbstractC6405j.m14278f(protocols, "protocols");
        C5906g c5906g = new C5906g();
        for (String str : m19335a(protocols)) {
            c5906g.m13524a0(str.length());
            c5906g.m13537k0(str);
        }
        return c5906g.mo13514N(c5906g.f26512b);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m19337c() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }
}
