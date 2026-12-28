package p534wx;

import androidx.room.C0636e0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import p233j4.C6078q0;
import p484uq.C10397c;
import p566xx.AbstractC12166p;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: wx.l */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11564l extends AbstractC11565m {
    /* JADX INFO: renamed from: b */
    public static int m20809b(InterfaceC11562j interfaceC11562j) {
        Iterator it = interfaceC11562j.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            it.next();
            i11++;
            if (i11 < 0) {
                AbstractC7333p.m15784n();
                throw null;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC11562j m20810c(InterfaceC11562j interfaceC11562j, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Requested element count ", " is less than zero.").toString());
        }
        if (i11 == 0) {
            return interfaceC11562j;
        }
        return interfaceC11562j instanceof InterfaceC11555c ? ((InterfaceC11555c) interfaceC11562j).mo20802a(i11) : new C11554b(interfaceC11562j, i11);
    }

    /* JADX INFO: renamed from: d */
    public static C11558f m20811d(InterfaceC11562j interfaceC11562j, Function1 predicate) {
        AbstractC6405j.m14278f(predicate, "predicate");
        return new C11558f(interfaceC11562j, true, predicate);
    }

    /* JADX INFO: renamed from: e */
    public static Object m20812e(InterfaceC11562j interfaceC11562j) {
        Iterator it = interfaceC11562j.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final C11559g m20813f(InterfaceC11562j interfaceC11562j) {
        C10397c c10397c = new C10397c(8);
        if (!(interfaceC11562j instanceof C11569q)) {
            return new C11559g(interfaceC11562j, new C10397c(9), c10397c);
        }
        C11569q c11569q = (C11569q) interfaceC11562j;
        return new C11559g(c11569q.f44686a, c11569q.f44687b, c10397c);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC11562j m20814g(Object obj, Function1 function1) {
        if (obj == null) {
            return C11556d.f44658a;
        }
        return new C11561i(0, new C6078q0(18, obj), function1);
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC11562j m20815h(Function0 function0) {
        return new C11553a(new C11561i(0, function0, new C0636e0(21, function0)));
    }

    /* JADX INFO: renamed from: i */
    public static String m20816i(InterfaceC11562j interfaceC11562j, String str) throws IOException {
        AbstractC6405j.m14278f(interfaceC11562j, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int i11 = 0;
        for (Object obj : interfaceC11562j) {
            i11++;
            if (i11 > 1) {
                sb2.append((CharSequence) str);
            }
            AbstractC12166p.m21680a(sb2, obj, null);
        }
        sb2.append((CharSequence) "");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: j */
    public static C11569q m20817j(InterfaceC11562j interfaceC11562j, Function1 transform) {
        AbstractC6405j.m14278f(transform, "transform");
        return new C11569q(interfaceC11562j, transform);
    }

    /* JADX INFO: renamed from: k */
    public static C11558f m20818k(InterfaceC11562j interfaceC11562j, Function1 function1) {
        return new C11558f(new C11569q(interfaceC11562j, function1), false, new C10397c(10));
    }

    /* JADX INFO: renamed from: l */
    public static List m20819l(InterfaceC11562j interfaceC11562j) {
        Iterator it = interfaceC11562j.iterator();
        if (!it.hasNext()) {
            return C7339v.f30921a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC7333p.m15779i(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
