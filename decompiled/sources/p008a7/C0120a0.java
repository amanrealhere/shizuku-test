package p008a7;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Trace;
import androidx.room.C0637e1;
import androidx.room.C0668p;
import androidx.room.ExecutorC0625a1;
import androidx.work.Configuration;
import androidx.work.impl.WorkDatabase;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import aq.C0726b0;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import p010a9.C0179d;
import p015ak.C0270e;
import p021ay.AbstractC0878d0;
import p099dq.C4010a;
import p131ey.AbstractC4374e1;
import p131ey.C4427y;
import p187h7.C5342k;
import p203hy.C5518c;
import p213i7.AbstractC5655i;
import p213i7.C5647a;
import p213i7.RunnableC5650d;
import p258k6.AbstractC6327a;
import p305m7.AbstractC7230s;
import p403qr.C8642l;
import p522w9.AbstractC11001cd;
import p578y9.AbstractC12311af;
import p578y9.AbstractC12419gf;
import p578y9.AbstractC12490kf;
import p606z6.C13035f0;
import p606z6.C13042j;
import p606z6.C13066y;
import p606z6.InterfaceC13026b;

/* JADX INFO: renamed from: a7.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0120a0 extends AbstractC12490kf {

    /* JADX INFO: renamed from: l */
    public static final String f309l = C13066y.m22548g("WorkManagerImpl");

    /* JADX INFO: renamed from: m */
    public static C0120a0 f310m = null;

    /* JADX INFO: renamed from: n */
    public static C0120a0 f311n = null;

    /* JADX INFO: renamed from: o */
    public static final Object f312o = new Object();

    /* JADX INFO: renamed from: a */
    public final Context f313a;

    /* JADX INFO: renamed from: b */
    public final Configuration f314b;

    /* JADX INFO: renamed from: c */
    public final WorkDatabase f315c;

    /* JADX INFO: renamed from: d */
    public final C0726b0 f316d;

    /* JADX INFO: renamed from: e */
    public final List f317e;

    /* JADX INFO: renamed from: f */
    public final C0131g f318f;

    /* JADX INFO: renamed from: g */
    public final C8642l f319g;

    /* JADX INFO: renamed from: h */
    public boolean f320h = false;

    /* JADX INFO: renamed from: i */
    public BroadcastReceiver.PendingResult f321i;

    /* JADX INFO: renamed from: j */
    public volatile AbstractC7230s f322j;

    /* JADX INFO: renamed from: k */
    public final C0179d f323k;

    public C0120a0(Context context, final Configuration configuration, C0726b0 c0726b0, final WorkDatabase workDatabase, final List list, C0131g c0131g, C0179d c0179d) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        C13066y c13066y = new C13066y(configuration.f3434n);
        synchronized (C13066y.f48230b) {
            try {
                if (C13066y.f48231c == null) {
                    C13066y.f48231c = c13066y;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f313a = applicationContext;
        this.f316d = c0726b0;
        this.f315c = workDatabase;
        this.f318f = c0131g;
        this.f323k = c0179d;
        this.f314b = configuration;
        this.f317e = list;
        AbstractC6422a abstractC6422a = (AbstractC6422a) c0726b0.f3520c;
        AbstractC6405j.m14277e(abstractC6422a, "getTaskCoroutineDispatcher(...)");
        C5518c c5518cM2361c = AbstractC0878d0.m2361c(abstractC6422a);
        this.f319g = new C8642l(18, workDatabase);
        final ExecutorC0625a1 executorC0625a1 = (ExecutorC0625a1) c0726b0.f3519b;
        String str = AbstractC0141l.f399a;
        c0131g.m353a(new InterfaceC0121b() { // from class: a7.j
            @Override // p008a7.InterfaceC0121b
            /* JADX INFO: renamed from: a */
            public final void mo348a(C5342k c5342k, boolean z9) {
                executorC0625a1.execute(new RunnableC0139k(list, c5342k, configuration, workDatabase, 0));
            }
        });
        c0726b0.m2228N(new RunnableC5650d(applicationContext, this));
        String str2 = AbstractC0151q.f417a;
        if (AbstractC5655i.m13184a(applicationContext, configuration)) {
            AbstractC0878d0.m2345C(c5518cM2361c, null, null, new C0637e1(new C4427y(AbstractC4374e1.m11844k(AbstractC4374e1.m11840g(new C0668p(AbstractC12311af.m21843a(workDatabase.mo2143h().f24803a, new String[]{"workspec"}, new C4010a(17)), new C0147o(4, null), 2), -1)), new C0149p(applicationContext, null), 1), null, 3), 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static C0120a0 m341d(Context context) {
        C0120a0 c0120a0M341d;
        Object obj = f312o;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    try {
                        c0120a0M341d = f310m;
                        if (c0120a0M341d == null) {
                            c0120a0M341d = f311n;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return c0120a0M341d;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (c0120a0M341d == null) {
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof InterfaceC13026b)) {
                throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            }
            m342e(applicationContext, ((InterfaceC13026b) applicationContext).getWorkManagerConfiguration());
            c0120a0M341d = m341d(applicationContext);
        }
        return c0120a0M341d;
    }

    /* JADX INFO: renamed from: e */
    public static void m342e(Context context, Configuration configuration) {
        synchronized (f312o) {
            try {
                C0120a0 c0120a0 = f310m;
                if (c0120a0 != null && f311n != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (c0120a0 == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f311n == null) {
                        f311n = AbstractC0124c0.m351c(applicationContext, configuration);
                    }
                    f310m = f311n;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C13035f0 m343b(String name) {
        AbstractC6405j.m14278f(name, "name");
        C13042j c13042j = this.f314b.f3439s;
        String strConcat = "CancelWorkByName_".concat(name);
        ExecutorC0625a1 executorC0625a1 = (ExecutorC0625a1) this.f316d.f3519b;
        AbstractC6405j.m14277e(executorC0625a1, "getSerialTaskExecutor(...)");
        return AbstractC12419gf.m21939a(c13042j, strConcat, executorC0625a1, new C5647a(name, this));
    }

    /* JADX INFO: renamed from: c */
    public final C13035f0 m344c(UUID id2) {
        AbstractC6405j.m14278f(id2, "id");
        C13042j c13042j = this.f314b.f3439s;
        ExecutorC0625a1 executorC0625a1 = (ExecutorC0625a1) this.f316d.f3519b;
        AbstractC6405j.m14277e(executorC0625a1, "getSerialTaskExecutor(...)");
        return AbstractC12419gf.m21939a(c13042j, "CancelWorkById", executorC0625a1, new C0270e(11, this, id2));
    }

    /* JADX INFO: renamed from: f */
    public final void m345f() {
        synchronized (f312o) {
            try {
                this.f320h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f321i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f321i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m346g() {
        C13042j c13042j = this.f314b.f3439s;
        C0165z c0165z = new C0165z(this, 0);
        AbstractC6405j.m14278f(c13042j, "<this>");
        boolean zM14184a = AbstractC6327a.m14184a();
        if (zM14184a) {
            try {
                Trace.beginSection(AbstractC11001cd.m20352a("ReschedulingWork"));
            } finally {
                if (zM14184a) {
                    Trace.endSection();
                }
            }
        }
        c0165z.invoke();
    }

    /* JADX INFO: renamed from: h */
    public final void m347h() {
        try {
            String str = RemoteWorkManagerClient.f3477j;
            this.f322j = (AbstractC7230s) RemoteWorkManagerClient.class.getConstructor(Context.class, C0120a0.class).newInstance(this.f313a, this);
        } catch (Throwable th2) {
            C13066y.m22547e().m22550b(f309l, "Unable to initialize multi-process support", th2);
        }
    }
}
