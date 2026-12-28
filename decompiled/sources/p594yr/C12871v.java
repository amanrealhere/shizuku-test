package p594yr;

import ac.AbstractC0223i;
import gt.C5165g;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p005a4.RunnableC0104p;
import p306m8.C7238b;
import p403qr.AbstractC8618d;
import p403qr.C8649n0;
import p403qr.C8668t1;
import p403qr.C8672v;
import p403qr.EnumC8614c;
import p403qr.ExecutorC8686z1;
import p403qr.RunnableC8680x1;
import p403qr.RunnableC8683y1;
import p578y9.AbstractC12580pf;
import p609zb.C13088o;
import q00.C8473c;
import t00.C9699a;

/* JADX INFO: renamed from: yr.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C12871v extends AbstractC8618d {

    /* JADX INFO: renamed from: s */
    public static final C5165g f47629s = new C5165g("endpointTrackerKey", 2);

    /* JADX INFO: renamed from: j */
    public final C12862m f47630j;

    /* JADX INFO: renamed from: k */
    public final HashMap f47631k = new HashMap();

    /* JADX INFO: renamed from: l */
    public final ExecutorC8686z1 f47632l;

    /* JADX INFO: renamed from: m */
    public final C12855f f47633m;

    /* JADX INFO: renamed from: n */
    public final C13088o f47634n;

    /* JADX INFO: renamed from: o */
    public final ScheduledExecutorService f47635o;

    /* JADX INFO: renamed from: p */
    public C8473c f47636p;

    /* JADX INFO: renamed from: q */
    public Long f47637q;

    /* JADX INFO: renamed from: r */
    public final AbstractC8618d f47638r;

    public C12871v(AbstractC8618d abstractC8618d) {
        AbstractC8618d abstractC8618dMo17711l = abstractC8618d.mo17711l();
        this.f47638r = abstractC8618dMo17711l;
        this.f47633m = new C12855f(new C12853d(this, abstractC8618d));
        this.f47630j = new C12862m();
        ExecutorC8686z1 executorC8686z1Mo17715p = abstractC8618d.mo17715p();
        AbstractC12580pf.m22112i(executorC8686z1Mo17715p, "syncContext");
        this.f47632l = executorC8686z1Mo17715p;
        ScheduledExecutorService scheduledExecutorServiceMo17713n = abstractC8618d.mo17713n();
        AbstractC12580pf.m22112i(scheduledExecutorServiceMo17713n, "timeService");
        this.f47635o = scheduledExecutorServiceMo17713n;
        this.f47634n = C13088o.f48272a;
        abstractC8618dMo17711l.mo17717u(EnumC8614c.DEBUG, "OutlierDetection lb created.");
    }

    /* JADX INFO: renamed from: O */
    public static boolean m22364O(List list) {
        Iterator it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((C8672v) it.next()).f36469a.size();
            if (size > 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: P */
    public static ArrayList m22365P(C12862m c12862m, int i11) {
        ArrayList arrayList = new ArrayList();
        for (C12861l c12861l : c12862m.f47595c.values()) {
            if (c12861l.m22359c() >= i11) {
                arrayList.add(c12861l);
            }
        }
        return arrayList;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: I */
    public final void mo17702I() {
        this.f47633m.mo17702I();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: f */
    public final C8668t1 mo17707f(C8649n0 c8649n0) {
        C12866q c12866q;
        HashMap map = this.f47631k;
        C12862m c12862m = this.f47630j;
        AbstractC8618d abstractC8618d = this.f47638r;
        abstractC8618d.mo17718v(EnumC8614c.DEBUG, "Received resolution result: {0}", c8649n0);
        C12866q c12866q2 = (C12866q) c8649n0.f36417c;
        HashSet<Set> hashSet = new HashSet();
        HashMap map2 = new HashMap();
        for (C8672v c8672v : c8649n0.f36415a) {
            AbstractC0223i abstractC0223iM551s = AbstractC0223i.m551s(c8672v.f36469a);
            hashSet.add(abstractC0223iM551s);
            for (SocketAddress socketAddress : c8672v.f36469a) {
                if (map2.containsKey(socketAddress)) {
                    abstractC8618d.mo17718v(EnumC8614c.WARNING, "Unexpected duplicated address {0} belongs to multiple endpoints", socketAddress);
                }
                map2.put(socketAddress, abstractC0223iM551s);
            }
        }
        c12862m.f47595c.keySet().retainAll(hashSet);
        Iterator it = c12862m.f47595c.values().iterator();
        while (it.hasNext()) {
            ((C12861l) it.next()).f47589a = c12866q2;
        }
        HashMap map3 = c12862m.f47595c;
        for (Set set : hashSet) {
            if (!map3.containsKey(set)) {
                map3.put(set, new C12861l(c12866q2));
            }
        }
        map.clear();
        for (Map.Entry entry : map2.entrySet()) {
            map.put((SocketAddress) entry.getKey(), (C12861l) c12862m.f47595c.get(entry.getValue()));
        }
        C12865p c12865p = c12866q2.f47614e;
        long jMax = c12866q2.f47610a;
        if (c12865p == null && c12866q2.f47615f == null) {
            C8473c c8473c = this.f47636p;
            if (c8473c != null) {
                c8473c.m17574i();
                this.f47637q = null;
                for (C12861l c12861l : c12862m.f47595c.values()) {
                    if (c12861l.m22360d()) {
                        c12861l.m22361e();
                    }
                    c12861l.f47593e = 0;
                }
            }
            c12866q = c12866q2;
        } else {
            if (this.f47637q != null) {
                this.f47634n.getClass();
                jMax = Math.max(0L, jMax - (System.nanoTime() - this.f47637q.longValue()));
            }
            long j11 = jMax;
            C8473c c8473c2 = this.f47636p;
            if (c8473c2 != null) {
                c8473c2.m17574i();
                for (C12861l c12861l2 : c12862m.f47595c.values()) {
                    C9699a c9699a = c12861l2.f47590b;
                    ((AtomicLong) c9699a.f40026b).set(0L);
                    ((AtomicLong) c9699a.f40027c).set(0L);
                    C9699a c9699a2 = c12861l2.f47591c;
                    ((AtomicLong) c9699a2.f40026b).set(0L);
                    ((AtomicLong) c9699a2.f40027c).set(0L);
                }
            }
            ExecutorC8686z1 executorC8686z1 = this.f47632l;
            c12866q = c12866q2;
            RunnableC0104p runnableC0104p = new RunnableC0104p(this, c12866q, abstractC8618d, 9, false);
            long j12 = c12866q.f47610a;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            ScheduledExecutorService scheduledExecutorService = this.f47635o;
            executorC8686z1.getClass();
            RunnableC8683y1 runnableC8683y1 = new RunnableC8683y1(runnableC0104p);
            this.f47636p = new C8473c(runnableC8683y1, scheduledExecutorService.scheduleWithFixedDelay(new RunnableC8680x1(executorC8686z1, runnableC8683y1, runnableC0104p, j12), j11, j12, timeUnit));
        }
        C12855f c12855f = this.f47633m;
        C7238b c7238bM17817a = c8649n0.m17817a();
        c7238bM17817a.f30699d = c12866q.f47616g;
        return c12855f.mo17707f(c7238bM17817a.m15558j());
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: r */
    public final void mo17716r(C8668t1 c8668t1) {
        this.f47633m.mo17716r(c8668t1);
    }
}
