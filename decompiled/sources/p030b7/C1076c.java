package p030b7;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.work.Configuration;
import aq.C0726b0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import kotlinx.coroutines.Job;
import p001a0.C0002b;
import p004a3.C0080h;
import p005a4.RunnableC0089a;
import p008a7.C0131g;
import p008a7.C0143m;
import p008a7.InterfaceC0121b;
import p008a7.InterfaceC0135i;
import p008a7.RunnableC0127e;
import p010a9.C0179d;
import p086d7.AbstractC3945c;
import p086d7.AbstractC3954l;
import p086d7.C3943a;
import p086d7.C3944b;
import p086d7.C3953k;
import p086d7.InterfaceC3948f;
import p187h7.C5342k;
import p187h7.C5349r;
import p213i7.AbstractC5655i;
import p522w9.AbstractC11103i1;
import p606z6.C13032e;
import p606z6.C13066y;
import p606z6.EnumC13047l0;
import tm.C9809a;

/* JADX INFO: renamed from: b7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1076c implements InterfaceC0135i, InterfaceC3948f, InterfaceC0121b {

    /* JADX INFO: renamed from: V1 */
    public static final String f4816V1 = C13066y.m22548g("GreedyScheduler");

    /* JADX INFO: renamed from: H */
    public final C0080h f4817H;

    /* JADX INFO: renamed from: L */
    public final Configuration f4818L;

    /* JADX INFO: renamed from: Q */
    public Boolean f4820Q;

    /* JADX INFO: renamed from: X */
    public final C3953k f4821X;

    /* JADX INFO: renamed from: Y */
    public final C0726b0 f4822Y;

    /* JADX INFO: renamed from: Z */
    public final C1077d f4823Z;

    /* JADX INFO: renamed from: a */
    public final Context f4824a;

    /* JADX INFO: renamed from: c */
    public final C1074a f4826c;

    /* JADX INFO: renamed from: d */
    public boolean f4827d;

    /* JADX INFO: renamed from: s */
    public final C0131g f4830s;

    /* JADX INFO: renamed from: b */
    public final HashMap f4825b = new HashMap();

    /* JADX INFO: renamed from: e */
    public final Object f4828e = new Object();

    /* JADX INFO: renamed from: f */
    public final C0080h f4829f = new C0080h(new C0002b(1));

    /* JADX INFO: renamed from: M */
    public final HashMap f4819M = new HashMap();

    public C1076c(Context context, Configuration configuration, C0179d c0179d, C0131g c0131g, C0080h c0080h, C0726b0 c0726b0) {
        this.f4824a = context;
        C9809a c9809a = configuration.f3427g;
        this.f4826c = new C1074a(this, c9809a, configuration.f3424d);
        this.f4823Z = new C1077d(c9809a, c0080h);
        this.f4822Y = c0726b0;
        this.f4821X = new C3953k(c0179d);
        this.f4818L = configuration;
        this.f4830s = c0131g;
        this.f4817H = c0080h;
    }

    @Override // p008a7.InterfaceC0121b
    /* JADX INFO: renamed from: a */
    public final void mo348a(C5342k c5342k, boolean z9) {
        Job job;
        C0143m c0143mM262F = this.f4829f.m262F(c5342k);
        if (c0143mM262F != null) {
            this.f4823Z.m2682a(c0143mM262F);
        }
        synchronized (this.f4828e) {
            job = (Job) this.f4825b.remove(c5342k);
        }
        if (job != null) {
            C13066y.m22547e().m22549a(f4816V1, "Stopping tracking for " + c5342k);
            job.mo2419e(null);
        }
        if (z9) {
            return;
        }
        synchronized (this.f4828e) {
            this.f4819M.remove(c5342k);
        }
    }

    @Override // p086d7.InterfaceC3948f
    /* JADX INFO: renamed from: b */
    public final void mo2681b(C5349r c5349r, AbstractC3945c abstractC3945c) {
        C5342k c5342kM20407a = AbstractC11103i1.m20407a(c5349r);
        boolean z9 = abstractC3945c instanceof C3943a;
        C0080h c0080h = this.f4817H;
        C1077d c1077d = this.f4823Z;
        String str = f4816V1;
        C0080h c0080h2 = this.f4829f;
        if (z9) {
            if (c0080h2.m288x(c5342kM20407a)) {
                return;
            }
            C13066y.m22547e().m22549a(str, "Constraints met: Scheduling work ID " + c5342kM20407a);
            C0143m c0143mM266J = c0080h2.m266J(c5342kM20407a);
            c1077d.m2683b(c0143mM266J);
            ((C0726b0) c0080h.f203c).m2228N(new RunnableC0127e(c0080h, c0143mM266J, null, 1));
            return;
        }
        C13066y.m22547e().m22549a(str, "Constraints not met: Cancelling work ID " + c5342kM20407a);
        C0143m c0143mM262F = c0080h2.m262F(c5342kM20407a);
        if (c0143mM262F != null) {
            c1077d.m2682a(c0143mM262F);
            int i11 = ((C3944b) abstractC3945c).f20554a;
            c0080h.getClass();
            c0080h.m265I(c0143mM262F, i11);
        }
    }

    @Override // p008a7.InterfaceC0135i
    /* JADX INFO: renamed from: c */
    public final boolean mo356c() {
        return false;
    }

    @Override // p008a7.InterfaceC0135i
    public final void cancel(String workSpecId) {
        List<C0143m> listM7b;
        Runnable runnable;
        String str = f4816V1;
        if (this.f4820Q == null) {
            this.f4820Q = Boolean.valueOf(AbstractC5655i.m13184a(this.f4824a, this.f4818L));
        }
        if (!this.f4820Q.booleanValue()) {
            C13066y.m22547e().m22553f(str, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.f4827d) {
            this.f4830s.m353a(this);
            this.f4827d = true;
        }
        C13066y.m22547e().m22549a(str, "Cancelling work ID " + workSpecId);
        C1074a c1074a = this.f4826c;
        if (c1074a != null && (runnable = (Runnable) c1074a.f4813d.remove(workSpecId)) != null) {
            ((Handler) c1074a.f4811b.f40245b).removeCallbacks(runnable);
        }
        C0080h c0080h = this.f4829f;
        c0080h.getClass();
        AbstractC6405j.m14278f(workSpecId, "workSpecId");
        synchronized (c0080h.f203c) {
            listM7b = ((C0002b) c0080h.f202b).m7b(workSpecId);
        }
        for (C0143m c0143m : listM7b) {
            this.f4823Z.m2682a(c0143m);
            C0080h c0080h2 = this.f4817H;
            c0080h2.getClass();
            c0080h2.m265I(c0143m, -512);
        }
    }

    @Override // p008a7.InterfaceC0135i
    /* JADX INFO: renamed from: d */
    public final void mo357d(C5349r... c5349rArr) {
        long jMax;
        if (this.f4820Q == null) {
            this.f4820Q = Boolean.valueOf(AbstractC5655i.m13184a(this.f4824a, this.f4818L));
        }
        if (!this.f4820Q.booleanValue()) {
            C13066y.m22547e().m22553f(f4816V1, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.f4827d) {
            this.f4830s.m353a(this);
            this.f4827d = true;
        }
        HashSet<C5349r> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (C5349r c5349r : c5349rArr) {
            if (!this.f4829f.m288x(AbstractC11103i1.m20407a(c5349r))) {
                synchronized (this.f4828e) {
                    try {
                        C5342k c5342kM20407a = AbstractC11103i1.m20407a(c5349r);
                        C1075b c1075b = (C1075b) this.f4819M.get(c5342kM20407a);
                        if (c1075b == null) {
                            int i11 = c5349r.f24780k;
                            this.f4818L.f3424d.getClass();
                            c1075b = new C1075b(i11, System.currentTimeMillis());
                            this.f4819M.put(c5342kM20407a, c1075b);
                        }
                        jMax = (((long) Math.max((c5349r.f24780k - c1075b.f4814a) - 5, 0)) * 30000) + c1075b.f4815b;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                long jMax2 = Math.max(c5349r.m12821a(), jMax);
                this.f4818L.f3424d.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c5349r.f24771b == EnumC13047l0.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax2) {
                        C1074a c1074a = this.f4826c;
                        if (c1074a != null) {
                            C9809a c9809a = c1074a.f4811b;
                            HashMap map = c1074a.f4813d;
                            Runnable runnable = (Runnable) map.remove(c5349r.f24770a);
                            if (runnable != null) {
                                ((Handler) c9809a.f40245b).removeCallbacks(runnable);
                            }
                            RunnableC0089a runnableC0089a = new RunnableC0089a(3, c1074a, c5349r, false);
                            map.put(c5349r.f24770a, runnableC0089a);
                            c1074a.f4812c.getClass();
                            ((Handler) c9809a.f40245b).postDelayed(runnableC0089a, jMax2 - System.currentTimeMillis());
                        }
                    } else if (!AbstractC6405j.m14274b(C13032e.f48162j, c5349r.f24779j)) {
                        C13032e c13032e = c5349r.f24779j;
                        if (c13032e.f48166d) {
                            C13066y.m22547e().m22549a(f4816V1, "Ignoring " + c5349r + ". Requires device idle.");
                        } else if (c13032e.m22533b()) {
                            C13066y.m22547e().m22549a(f4816V1, "Ignoring " + c5349r + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(c5349r);
                            hashSet2.add(c5349r.f24770a);
                        }
                    } else if (!this.f4829f.m288x(AbstractC11103i1.m20407a(c5349r))) {
                        C13066y.m22547e().m22549a(f4816V1, "Starting work for " + c5349r.f24770a);
                        C0080h c0080h = this.f4829f;
                        c0080h.getClass();
                        C0143m c0143mM266J = c0080h.m266J(AbstractC11103i1.m20407a(c5349r));
                        this.f4823Z.m2683b(c0143mM266J);
                        C0080h c0080h2 = this.f4817H;
                        ((C0726b0) c0080h2.f203c).m2228N(new RunnableC0127e(c0080h2, c0143mM266J, null, 1));
                    }
                }
            }
        }
        synchronized (this.f4828e) {
            try {
                if (!hashSet.isEmpty()) {
                    C13066y.m22547e().m22549a(f4816V1, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (C5349r c5349r2 : hashSet) {
                        C5342k c5342kM20407a2 = AbstractC11103i1.m20407a(c5349r2);
                        if (!this.f4825b.containsKey(c5342kM20407a2)) {
                            this.f4825b.put(c5342kM20407a2, AbstractC3954l.m11381a(this.f4821X, c5349r2, (AbstractC6422a) this.f4822Y.f3520c, this));
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
