package p213i7;

import ai.C0261d;
import android.text.TextUtils;
import androidx.work.Configuration;
import androidx.work.impl.WorkDatabase;
import cg.C1700b;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.AbstractC0141l;
import p008a7.C0120a0;
import p008a7.C0155s;
import p187h7.C5332a;
import p187h7.C5334c;
import p187h7.C5343l;
import p187h7.C5344m;
import p187h7.C5347p;
import p187h7.C5349r;
import p187h7.C5350s;
import p187h7.C5354w;
import p474u9.AbstractC10319z;
import p606z6.AbstractC13055p0;
import p606z6.C13066y;
import p606z6.EnumC13047l0;
import p606z6.EnumC13048m;

/* JADX INFO: renamed from: i7.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5649c {

    /* JADX INFO: renamed from: a */
    public static final String f25744a = C13066y.m22548g("EnqueueRunnable");

    /* JADX INFO: renamed from: a */
    public static void m13173a(C0155s c0155s) {
        C0120a0 c0120a0 = c0155s.f431a;
        if (C0155s.m381b(c0155s, new HashSet())) {
            throw new IllegalStateException("WorkContinuation has cycles (" + c0155s + ")");
        }
        WorkDatabase workDatabase = c0120a0.f315c;
        Configuration configuration = c0120a0.f314b;
        workDatabase.beginTransaction();
        try {
            AbstractC5653g.m13179c(workDatabase, configuration, c0155s);
            boolean zM13174b = m13174b(c0155s);
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (zM13174b) {
                AbstractC0141l.m372b(configuration, c0120a0.f315c, c0120a0.f317e);
            }
        } catch (Throwable th2) {
            workDatabase.endTransaction();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01dc  */
    /* JADX INFO: renamed from: b */
    public static boolean m13174b(C0155s c0155s) {
        boolean zM13174b;
        boolean z9;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        List<C0155s> list = c0155s.f437g;
        String str = f25744a;
        if (list != null) {
            zM13174b = false;
            for (C0155s c0155s2 : list) {
                if (c0155s2.f438h) {
                    C13066y.m22547e().m22554h(str, "Already enqueued work ids (" + TextUtils.join(ArcCommonLog.TAG_COMMA, c0155s2.f435e) + ")");
                } else {
                    zM13174b |= m13174b(c0155s2);
                }
            }
        } else {
            zM13174b = false;
        }
        HashSet hashSetM382c = C0155s.m382c(c0155s);
        C0120a0 c0120a0 = c0155s.f431a;
        List list2 = c0155s.f434d;
        String[] strArr = (String[]) hashSetM382c.toArray(new String[0]);
        String str2 = c0155s.f432b;
        EnumC13048m enumC13048m = c0155s.f433c;
        Configuration configuration = c0120a0.f314b;
        WorkDatabase workDatabase = c0120a0.f315c;
        configuration.f3424d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z18 = strArr != null && strArr.length > 0;
        if (z18) {
            int length = strArr.length;
            int i11 = 0;
            z11 = false;
            z12 = false;
            z9 = true;
            while (true) {
                if (i11 < length) {
                    String str3 = strArr[i11];
                    C5349r c5349rM12828e = workDatabase.mo2143h().m12828e(str3);
                    if (c5349rM12828e == null) {
                        C13066y.m22547e().m22551c(str, "Prerequisite " + str3 + " doesn't exist; not enqueuing");
                    } else {
                        EnumC13047l0 enumC13047l0 = c5349rM12828e.f24771b;
                        z9 &= enumC13047l0 == EnumC13047l0.SUCCEEDED;
                        if (enumC13047l0 == EnumC13047l0.FAILED) {
                            z12 = true;
                        } else if (enumC13047l0 == EnumC13047l0.CANCELLED) {
                            z11 = true;
                        }
                        i11++;
                    }
                }
                z14 = zM13174b;
                z17 = false;
                z16 = true;
                c0155s.f438h = z16;
                return z14 | z17;
            }
        }
        z9 = true;
        z11 = false;
        z12 = false;
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        if (zIsEmpty || z18) {
            z13 = zIsEmpty;
            z14 = zM13174b;
            z15 = false;
        } else {
            List listM12829f = workDatabase.mo2143h().m12829f(str2);
            if (listM12829f.isEmpty()) {
                z13 = zIsEmpty;
                z14 = zM13174b;
            } else if (enumC13048m == EnumC13048m.APPEND || enumC13048m == EnumC13048m.APPEND_OR_REPLACE) {
                C5334c c5334cMo2137b = workDatabase.mo2137b();
                ArrayList arrayList = new ArrayList();
                Iterator it = listM12829f.iterator();
                while (it.hasNext()) {
                    C5347p c5347p = (C5347p) it.next();
                    String id2 = c5347p.f24749a;
                    c5334cMo2137b.getClass();
                    boolean z19 = zIsEmpty;
                    AbstractC6405j.m14278f(id2, "id");
                    Iterator it2 = it;
                    boolean z21 = zM13174b;
                    if (!((Boolean) AbstractC10319z.m19575c(c5334cMo2137b.f24721a, true, false, new C1700b(id2, 17))).booleanValue()) {
                        EnumC13047l0 enumC13047l1 = c5347p.f24750b;
                        boolean z22 = z9 & (enumC13047l1 == EnumC13047l0.SUCCEEDED);
                        if (enumC13047l1 == EnumC13047l0.FAILED) {
                            z12 = true;
                        } else if (enumC13047l1 == EnumC13047l0.CANCELLED) {
                            z11 = true;
                        }
                        arrayList.add(c5347p.f24749a);
                        z9 = z22;
                    }
                    zIsEmpty = z19;
                    it = it2;
                    zM13174b = z21;
                }
                z13 = zIsEmpty;
                z14 = zM13174b;
                List list3 = arrayList;
                list3 = arrayList;
                if (enumC13048m == EnumC13048m.APPEND_OR_REPLACE && (z11 || z12)) {
                    C5354w c5354wMo2143h = workDatabase.mo2143h();
                    Iterator it3 = c5354wMo2143h.m12829f(str2).iterator();
                    while (it3.hasNext()) {
                        c5354wMo2143h.m12826c(((C5347p) it3.next()).f24749a);
                    }
                    z11 = false;
                    z12 = false;
                    list3 = Collections.EMPTY_LIST;
                }
                strArr = (String[]) list3.toArray(strArr);
                z18 = strArr.length > 0;
            } else {
                if (enumC13048m == EnumC13048m.KEEP) {
                    Iterator it4 = listM12829f.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            EnumC13047l0 enumC13047l2 = ((C5347p) it4.next()).f24750b;
                            if (enumC13047l2 == EnumC13047l0.ENQUEUED || enumC13047l2 == EnumC13047l0.RUNNING) {
                                z14 = zM13174b;
                                z17 = false;
                                z16 = true;
                                c0155s.f438h = z16;
                                return z14 | z17;
                            }
                        }
                    }
                }
                AbstractC6405j.m14277e(workDatabase, "getWorkDatabase(...)");
                workDatabase.runInTransaction(new RunnableC5648b(workDatabase, str2, c0120a0, 0));
                C5354w c5354wMo2143h2 = workDatabase.mo2143h();
                Iterator it5 = listM12829f.iterator();
                while (it5.hasNext()) {
                    c5354wMo2143h2.m12826c(((C5347p) it5.next()).f24749a);
                }
                z13 = zIsEmpty;
                z14 = zM13174b;
                z15 = true;
            }
            z15 = false;
        }
        Iterator it6 = list2.iterator();
        boolean z23 = z15;
        while (it6.hasNext()) {
            AbstractC13055p0 abstractC13055p0 = (AbstractC13055p0) it6.next();
            C5349r c5349r = abstractC13055p0.f48213b;
            if (!z18 || z9) {
                c5349r.f24783n = jCurrentTimeMillis;
            } else if (z12) {
                c5349r.f24771b = EnumC13047l0.FAILED;
            } else if (z11) {
                c5349r.f24771b = EnumC13047l0.CANCELLED;
            } else {
                c5349r.f24771b = EnumC13047l0.BLOCKED;
            }
            if (c5349r.f24771b == EnumC13047l0.ENQUEUED) {
                z23 = true;
            }
            C5354w c5354wMo2143h3 = workDatabase.mo2143h();
            C5349r c5349rM13182f = AbstractC5653g.m13182f(c0120a0.f317e, c5349r);
            c5354wMo2143h3.getClass();
            AbstractC10319z.m19575c(c5354wMo2143h3.f24803a, false, true, new C5350s(c5354wMo2143h3, c5349rM13182f, 0));
            if (z18) {
                int length2 = strArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    C5332a c5332a = new C5332a(abstractC13055p0.m22543a(), strArr[i12]);
                    C5334c c5334cMo2137b2 = workDatabase.mo2137b();
                    c5334cMo2137b2.getClass();
                    AbstractC10319z.m19575c(c5334cMo2137b2.f24721a, false, true, new C0261d(14, c5334cMo2137b2, c5332a));
                    i12++;
                    strArr = strArr;
                    it6 = it6;
                }
            }
            String[] strArr2 = strArr;
            Iterator it7 = it6;
            workDatabase.mo2144i().m12835a(abstractC13055p0.m22543a(), abstractC13055p0.f48214c);
            if (!z13) {
                C5344m c5344mMo2141f = workDatabase.mo2141f();
                C5343l c5343l = new C5343l(str2, abstractC13055p0.m22543a());
                c5344mMo2141f.getClass();
                AbstractC10319z.m19575c(c5344mMo2141f.f24743a, false, true, new C0261d(17, c5344mMo2141f, c5343l));
            }
            strArr = strArr2;
            it6 = it7;
        }
        z16 = true;
        z17 = z23;
        c0155s.f438h = z16;
        return z14 | z17;
    }
}
