package p502vd;

import androidx.fragment.app.C0468m0;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.InterfaceC0539h0;
import androidx.lifecycle.InterfaceC0569w;
import ca.AbstractC1611i;
import ca.C1610h;
import ca.C1615m;
import id.C5673a;
import java.io.Closeable;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import md.AbstractC7251f;
import p005a4.RunnableC0089a;
import p009a8.C0175j;
import p115e8.C4208e;
import p477ud.C10373a;
import p545x9.AbstractC11832oa;
import p545x9.C11736ga;
import p545x9.C11748ha;
import p545x9.C11844pa;
import tm.C9809a;

/* JADX INFO: renamed from: vd.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10751b implements Closeable, InterfaceC0569w {

    /* JADX INFO: renamed from: e */
    public static final C0175j f42897e = new C0175j("MobileVisionBase", "", 1);

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f42898a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final AbstractC7251f f42899b;

    /* JADX INFO: renamed from: c */
    public final C4208e f42900c;

    /* JADX INFO: renamed from: d */
    public final Executor f42901d;

    public AbstractC10751b(AbstractC7251f abstractC7251f, Executor executor) {
        this.f42899b = abstractC7251f;
        C4208e c4208e = new C4208e(3);
        this.f42900c = c4208e;
        this.f42901d = executor;
        ((AtomicInteger) abstractC7251f.f6033c).incrementAndGet();
        C1615m c1615mM3341a = abstractC7251f.m3341a(executor, CallableC10755f.f42906a, (C9809a) c4208e.f21324b);
        C10753d c10753d = C10753d.f42902a;
        c1615mM3341a.getClass();
        c1615mM3341a.m3456a(AbstractC1611i.f6536a, c10753d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, p393qd.InterfaceC8569a
    @InterfaceC0539h0(EnumC0553o.ON_DESTROY)
    public synchronized void close() {
        if (this.f42898a.getAndSet(true)) {
            return;
        }
        this.f42900c.m11657M();
        AbstractC7251f abstractC7251f = this.f42899b;
        Executor executor = this.f42901d;
        if (((AtomicInteger) abstractC7251f.f6033c).get() <= 0) {
            throw new IllegalStateException();
        }
        ((C0468m0) abstractC7251f.f6032b).m1377p(new RunnableC0089a(22, abstractC7251f, new C1610h()), executor);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized C1615m m20082d(final C10373a c10373a) {
        if (this.f42898a.get()) {
            C5673a c5673a = new C5673a("This detector is already closed!", 14);
            C1615m c1615m = new C1615m();
            c1615m.m3462g(c5673a);
            return c1615m;
        }
        if (c10373a.f41545b >= 32 && c10373a.f41546c >= 32) {
            return this.f42899b.m3341a(this.f42901d, new Callable() { // from class: vd.e
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C11748ha c11748ha;
                    AbstractC10751b abstractC10751b = this.f42904a;
                    C10373a c10373a2 = c10373a;
                    HashMap map = C11748ha.f45325f;
                    C11844pa.m21164b();
                    int i11 = AbstractC11832oa.f45417a;
                    C11844pa.m21164b();
                    if (Boolean.parseBoolean("")) {
                        HashMap map2 = C11748ha.f45325f;
                        if (map2.get("detectorTaskWithResource#run") == null) {
                            map2.put("detectorTaskWithResource#run", new C11748ha("detectorTaskWithResource#run"));
                        }
                        c11748ha = (C11748ha) map2.get("detectorTaskWithResource#run");
                    } else {
                        c11748ha = C11736ga.f45319s;
                    }
                    c11748ha.mo21035a();
                    try {
                        Object objMo15601g = abstractC10751b.f42899b.mo15601g(c10373a2);
                        c11748ha.close();
                        return objMo15601g;
                    } catch (Throwable th2) {
                        try {
                            c11748ha.close();
                        } catch (Throwable th3) {
                            try {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                            } catch (Exception unused) {
                            }
                        }
                        throw th2;
                    }
                }
            }, (C9809a) this.f42900c.f21324b);
        }
        C5673a c5673a2 = new C5673a("InputImage width and height should be at least 32!", 3);
        C1615m c1615m2 = new C1615m();
        c1615m2.m3462g(c5673a2);
        return c1615m2;
    }
}
