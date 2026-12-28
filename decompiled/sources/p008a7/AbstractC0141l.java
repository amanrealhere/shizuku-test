package p008a7;

import androidx.work.Configuration;
import androidx.work.impl.WorkDatabase;
import com.samsung.android.vexfwk.sdk.imagetagger.C3247b;
import java.util.Iterator;
import java.util.List;
import p099dq.C4010a;
import p187h7.C5349r;
import p187h7.C5354w;
import p474u9.AbstractC10319z;
import p606z6.C13042j;
import p606z6.C13066y;

/* JADX INFO: renamed from: a7.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0141l {

    /* JADX INFO: renamed from: a */
    public static final String f399a = C13066y.m22548g("Schedulers");

    /* JADX INFO: renamed from: a */
    public static void m371a(C5354w c5354w, C13042j c13042j, List list) {
        if (list.size() > 0) {
            c13042j.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c5354w.m12830g(jCurrentTimeMillis, ((C5349r) it.next()).f24770a);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m372b(Configuration configuration, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        C5354w c5354wMo2143h = workDatabase.mo2143h();
        workDatabase.beginTransaction();
        try {
            List list2 = (List) AbstractC10319z.m19575c(c5354wMo2143h.f24803a, true, false, new C4010a(15));
            m371a(c5354wMo2143h, configuration.f3424d, list2);
            List list3 = (List) AbstractC10319z.m19575c(c5354wMo2143h.f24803a, true, false, new C3247b(configuration.f3437q, 6));
            m371a(c5354wMo2143h, configuration.f3424d, list3);
            list3.addAll(list2);
            List list4 = (List) AbstractC10319z.m19575c(c5354wMo2143h.f24803a, true, false, new C4010a(18));
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (list3.size() > 0) {
                C5349r[] c5349rArr = (C5349r[]) list3.toArray(new C5349r[list3.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC0135i interfaceC0135i = (InterfaceC0135i) it.next();
                    if (interfaceC0135i.mo356c()) {
                        interfaceC0135i.mo357d(c5349rArr);
                    }
                }
            }
            if (list4.size() > 0) {
                C5349r[] c5349rArr2 = (C5349r[]) list4.toArray(new C5349r[list4.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC0135i interfaceC0135i2 = (InterfaceC0135i) it2.next();
                    if (!interfaceC0135i2.mo356c()) {
                        interfaceC0135i2.mo357d(c5349rArr2);
                    }
                }
            }
        } catch (Throwable th2) {
            workDatabase.endTransaction();
            throw th2;
        }
    }
}
