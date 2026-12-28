package p598yy;

import com.google.protobuf.EnumC1814f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.jvm.internal.AbstractC6405j;
import p367p5.RunnableC8139i;
import p535wy.AbstractC11571b;
import p535wy.ThreadFactoryC11570a;
import q00.AbstractC8471a;
import r50.C8886s;

/* JADX INFO: renamed from: yy.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12901c {

    /* JADX INFO: renamed from: h */
    public static final C12901c f47675h;

    /* JADX INFO: renamed from: i */
    public static final Logger f47676i;

    /* JADX INFO: renamed from: a */
    public final C8886s f47677a;

    /* JADX INFO: renamed from: c */
    public boolean f47679c;

    /* JADX INFO: renamed from: d */
    public long f47680d;

    /* JADX INFO: renamed from: b */
    public int f47678b = 10000;

    /* JADX INFO: renamed from: e */
    public final ArrayList f47681e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final ArrayList f47682f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final RunnableC8139i f47683g = new RunnableC8139i(17, this);

    static {
        String name = AbstractC11571b.f44696g + " TaskRunner";
        AbstractC6405j.m14278f(name, "name");
        ThreadFactoryC11570a threadFactoryC11570a = new ThreadFactoryC11570a(name, true);
        C8886s c8886s = new C8886s();
        c8886s.f37036a = new ThreadPoolExecutor(0, EnumC1814f0.EDITION_MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactoryC11570a);
        f47675h = new C12901c(c8886s);
        Logger logger = Logger.getLogger(C12901c.class.getName());
        AbstractC6405j.m14277e(logger, "getLogger(TaskRunner::class.java.name)");
        f47676i = logger;
    }

    public C12901c(C8886s c8886s) {
        this.f47677a = c8886s;
    }

    /* JADX INFO: renamed from: a */
    public static final void m22389a(C12901c c12901c, AbstractC12899a abstractC12899a) {
        byte[] bArr = AbstractC11571b.f44690a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(abstractC12899a.f47665a);
        try {
            long jMo10841a = abstractC12899a.mo10841a();
            synchronized (c12901c) {
                c12901c.m22390b(abstractC12899a, jMo10841a);
            }
        } finally {
            synchronized (c12901c) {
                c12901c.m22390b(abstractC12899a, -1L);
                threadCurrentThread.setName(name);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m22390b(AbstractC12899a abstractC12899a, long j11) {
        byte[] bArr = AbstractC11571b.f44690a;
        C12900b c12900b = abstractC12899a.f47667c;
        AbstractC6405j.m14275c(c12900b);
        if (c12900b.f47672d != abstractC12899a) {
            throw new IllegalStateException("Check failed.");
        }
        boolean z9 = c12900b.f47674f;
        c12900b.f47674f = false;
        c12900b.f47672d = null;
        this.f47681e.remove(c12900b);
        if (j11 != -1 && !z9 && !c12900b.f47671c) {
            c12900b.m22387d(abstractC12899a, j11, true);
        }
        if (c12900b.f47673e.isEmpty()) {
            return;
        }
        this.f47682f.add(c12900b);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC12899a m22391c() {
        boolean z9;
        byte[] bArr = AbstractC11571b.f44690a;
        while (true) {
            ArrayList arrayList = this.f47682f;
            if (arrayList.isEmpty()) {
                break;
            }
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            AbstractC12899a abstractC12899a = null;
            while (true) {
                if (!it.hasNext()) {
                    z9 = false;
                    break;
                }
                AbstractC12899a abstractC12899a2 = (AbstractC12899a) ((C12900b) it.next()).f47673e.get(0);
                long jMax = Math.max(0L, abstractC12899a2.f47668d - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (abstractC12899a != null) {
                        z9 = true;
                        break;
                    }
                    abstractC12899a = abstractC12899a2;
                }
            }
            ArrayList arrayList2 = this.f47681e;
            if (abstractC12899a != null) {
                byte[] bArr2 = AbstractC11571b.f44690a;
                abstractC12899a.f47668d = -1L;
                C12900b c12900b = abstractC12899a.f47667c;
                AbstractC6405j.m14275c(c12900b);
                c12900b.f47673e.remove(abstractC12899a);
                arrayList.remove(c12900b);
                c12900b.f47672d = abstractC12899a;
                arrayList2.add(c12900b);
                if (z9 || (!this.f47679c && !arrayList.isEmpty())) {
                    RunnableC8139i runnable = this.f47683g;
                    AbstractC6405j.m14278f(runnable, "runnable");
                    ((ThreadPoolExecutor) this.f47677a.f37036a).execute(runnable);
                }
                return abstractC12899a;
            }
            if (this.f47679c) {
                if (jMin >= this.f47680d - jNanoTime) {
                    break;
                }
                notify();
                break;
            }
            this.f47679c = true;
            this.f47680d = jNanoTime + jMin;
            try {
                try {
                    long j11 = jMin / 1000000;
                    long j12 = jMin - (1000000 * j11);
                    if (j11 > 0 || jMin > 0) {
                        wait(j11, (int) j12);
                    }
                } catch (InterruptedException unused) {
                    for (int size = arrayList2.size() - 1; -1 < size; size--) {
                        ((C12900b) arrayList2.get(size)).m22385b();
                    }
                    for (int size2 = arrayList.size() - 1; -1 < size2; size2--) {
                        C12900b c12900b2 = (C12900b) arrayList.get(size2);
                        c12900b2.m22385b();
                        if (c12900b2.f47673e.isEmpty()) {
                            arrayList.remove(size2);
                        }
                    }
                }
                this.f47679c = false;
            } catch (Throwable th2) {
                this.f47679c = false;
                throw th2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m22392d(C12900b taskQueue) {
        AbstractC6405j.m14278f(taskQueue, "taskQueue");
        byte[] bArr = AbstractC11571b.f44690a;
        if (taskQueue.f47672d == null) {
            boolean zIsEmpty = taskQueue.f47673e.isEmpty();
            ArrayList arrayList = this.f47682f;
            if (zIsEmpty) {
                arrayList.remove(taskQueue);
            } else {
                AbstractC6405j.m14278f(arrayList, "<this>");
                if (!arrayList.contains(taskQueue)) {
                    arrayList.add(taskQueue);
                }
            }
        }
        if (this.f47679c) {
            notify();
            return;
        }
        RunnableC8139i runnable = this.f47683g;
        AbstractC6405j.m14278f(runnable, "runnable");
        ((ThreadPoolExecutor) this.f47677a.f37036a).execute(runnable);
    }

    /* JADX INFO: renamed from: e */
    public final C12900b m22393e() {
        int i11;
        synchronized (this) {
            i11 = this.f47678b;
            this.f47678b = i11 + 1;
        }
        return new C12900b(this, AbstractC8471a.m17545f(i11, "Q"));
    }
}
