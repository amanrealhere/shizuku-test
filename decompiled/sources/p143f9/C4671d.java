package p143f9;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import ca.C1610h;
import ca.C1612j;
import ca.C1615m;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC1716a;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p004a3.AbstractC0073a;
import p005a4.ExecutorC0103o;
import p088d9.C3971a;
import p088d9.C3974d;
import p116e9.AbstractC4214f;
import p116e9.InterfaceC4211c;
import p172g9.C5098c;
import p172g9.C5099c0;
import p172g9.C5105h;
import p172g9.C5106i;
import p172g9.C5107j;
import p215i9.C5665b;
import p340o9.AbstractC7835a;
import p419r9.HandlerC8928e;
import p522w9.AbstractC11192mf;
import p600z.C12937f;

/* JADX INFO: renamed from: f9.d */
/* JADX INFO: loaded from: classes.dex */
public final class C4671d implements Handler.Callback {

    /* JADX INFO: renamed from: o */
    public static final Status f22868o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* JADX INFO: renamed from: p */
    public static final Status f22869p = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* JADX INFO: renamed from: q */
    public static final Object f22870q = new Object();

    /* JADX INFO: renamed from: r */
    public static C4671d f22871r;

    /* JADX INFO: renamed from: a */
    public long f22872a;

    /* JADX INFO: renamed from: b */
    public boolean f22873b;

    /* JADX INFO: renamed from: c */
    public C5107j f22874c;

    /* JADX INFO: renamed from: d */
    public C5665b f22875d;

    /* JADX INFO: renamed from: e */
    public final Context f22876e;

    /* JADX INFO: renamed from: f */
    public final C3974d f22877f;

    /* JADX INFO: renamed from: g */
    public final C4679l f22878g;

    /* JADX INFO: renamed from: h */
    public final AtomicInteger f22879h;

    /* JADX INFO: renamed from: i */
    public final AtomicInteger f22880i;

    /* JADX INFO: renamed from: j */
    public final ConcurrentHashMap f22881j;

    /* JADX INFO: renamed from: k */
    public final C12937f f22882k;

    /* JADX INFO: renamed from: l */
    public final C12937f f22883l;

    /* JADX INFO: renamed from: m */
    public final HandlerC8928e f22884m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f22885n;

    public C4671d(Context context, Looper looper) {
        C3974d c3974d = C3974d.f20691d;
        this.f22872a = 10000L;
        this.f22873b = false;
        this.f22879h = new AtomicInteger(1);
        this.f22880i = new AtomicInteger(0);
        this.f22881j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f22882k = new C12937f(null);
        this.f22883l = new C12937f(null);
        this.f22885n = true;
        this.f22876e = context;
        HandlerC8928e handlerC8928e = new HandlerC8928e(looper, this);
        Looper.getMainLooper();
        this.f22884m = handlerC8928e;
        this.f22877f = c3974d;
        this.f22878g = new C4679l(11);
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC11192mf.f44025d == null) {
            AbstractC11192mf.f44025d = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (AbstractC11192mf.f44025d.booleanValue()) {
            this.f22885n = false;
        }
        handlerC8928e.sendMessage(handlerC8928e.obtainMessage(6));
    }

    /* JADX INFO: renamed from: c */
    public static Status m12117c(C4669b c4669b, C3971a c3971a) {
        return new Status(17, AbstractC0073a.m162n("API: ", (String) c4669b.f22860b.f203c, " is not available on this device. Connection failed with: ", String.valueOf(c3971a)), c3971a.f20682c, c3971a);
    }

    /* JADX INFO: renamed from: f */
    public static C4671d m12118f(Context context) {
        C4671d c4671d;
        HandlerThread handlerThread;
        synchronized (f22870q) {
            if (f22871r == null) {
                synchronized (C5099c0.f23965g) {
                    try {
                        handlerThread = C5099c0.f23967i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            C5099c0.f23967i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = C5099c0.f23967i;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = C3974d.f20690c;
                f22871r = new C4671d(applicationContext, looper);
            }
            c4671d = f22871r;
        }
        return c4671d;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12119a() {
        if (this.f22873b) {
            return false;
        }
        C5106i c5106i = (C5106i) C5105h.m12580b().f24004a;
        if (c5106i != null && !c5106i.f24006b) {
            return false;
        }
        int i11 = ((SparseIntArray) this.f22878g.f22897b).get(203400000, -1);
        return i11 == -1 || i11 == 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12120b(C3971a c3971a, int i11) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        C3974d c3974d = this.f22877f;
        Context context = this.f22876e;
        c3974d.getClass();
        synchronized (AbstractC7835a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = AbstractC7835a.f32654a;
            if (context2 == null || (bool = AbstractC7835a.f32655b) == null || context2 != applicationContext) {
                AbstractC7835a.f32655b = null;
                boolean zIsInstantApp = applicationContext.getPackageManager().isInstantApp();
                AbstractC7835a.f32655b = Boolean.valueOf(zIsInstantApp);
                AbstractC7835a.f32654a = applicationContext;
                zBooleanValue = zIsInstantApp;
            } else {
                zBooleanValue = bool.booleanValue();
            }
        }
        if (!zBooleanValue) {
            int i12 = c3971a.f20681b;
            if ((i12 == 0 || c3971a.f20682c == null) ? false : true) {
                activity = c3971a.f20682c;
            } else {
                Intent intentM11412b = c3974d.m11412b(context, i12, null);
                activity = intentM11412b != null ? PendingIntent.getActivity(context, 0, intentM11412b, 201326592) : null;
            }
            if (activity != null) {
                int i13 = c3971a.f20681b;
                int i14 = GoogleApiActivity.f6818b;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i11);
                intent.putExtra("notify_manager", true);
                c3974d.m11409g(context, i13, PendingIntent.getActivity(context, 0, intent, 167772160));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final C4682o m12121d(AbstractC4214f abstractC4214f) {
        C4669b c4669b = abstractC4214f.f21334e;
        ConcurrentHashMap concurrentHashMap = this.f22881j;
        C4682o c4682o = (C4682o) concurrentHashMap.get(c4669b);
        if (c4682o == null) {
            c4682o = new C4682o(this, abstractC4214f);
            concurrentHashMap.put(c4669b, c4682o);
        }
        if (c4682o.f22901h.mo2716m()) {
            this.f22883l.add(c4669b);
        }
        c4682o.m12172k();
        return c4682o;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX INFO: renamed from: e */
    public final void m12122e(C1610h c1610h, int i11, AbstractC4214f abstractC4214f) {
        C4687t c4687t;
        C4671d c4671d;
        if (i11 != 0) {
            C4669b c4669b = abstractC4214f.f21334e;
            if (m12119a()) {
                C5106i c5106i = (C5106i) C5105h.m12580b().f24004a;
                boolean z9 = true;
                if (c5106i != null) {
                    if (c5106i.f24006b) {
                        boolean z11 = c5106i.f24007c;
                        C4682o c4682o = (C4682o) this.f22881j.get(c4669b);
                        if (c4682o != null) {
                            InterfaceC4211c interfaceC4211c = c4682o.f22901h;
                            if (interfaceC4211c instanceof AbstractC1716a) {
                                AbstractC1716a abstractC1716a = (AbstractC1716a) interfaceC4211c;
                                if (abstractC1716a.f6848u == null || abstractC1716a.mo3597d()) {
                                    z9 = z11;
                                } else {
                                    C5098c c5098cM12178b = C4687t.m12178b(c4682o, abstractC1716a, i11);
                                    if (c5098cM12178b != null) {
                                        c4682o.f22911r++;
                                        z9 = c5098cM12178b.f23961c;
                                    }
                                }
                            }
                        } else {
                            z9 = z11;
                        }
                    }
                    c4687t = null;
                    c4671d = this;
                }
                c4671d = this;
                c4687t = new C4687t(c4671d, i11, c4669b, z9 ? System.currentTimeMillis() : 0L, z9 ? SystemClock.elapsedRealtime() : 0L);
            } else {
                c4687t = null;
                c4671d = this;
            }
            if (c4687t != null) {
                C1615m c1615m = c1610h.f6535a;
                HandlerC8928e handlerC8928e = c4671d.f22884m;
                handlerC8928e.getClass();
                ExecutorC0103o executorC0103o = new ExecutorC0103o(handlerC8928e, 1);
                c1615m.getClass();
                c1615m.f6546b.m13933m(new C1612j(executorC0103o, c4687t));
                c1615m.m3467l();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12123g(C3971a c3971a, int i11) {
        if (m12120b(c3971a, i11)) {
            return;
        }
        HandlerC8928e handlerC8928e = this.f22884m;
        handlerC8928e.sendMessage(handlerC8928e.obtainMessage(5, i11, 0, c3971a));
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0344  */
    /* JADX WARN: Code duplicated, block: B:174:0x034a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0368  */
    /* JADX WARN: Code duplicated, block: B:178:0x0372  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v5 f9.o, still in use, count: 2, list:
          (r2v5 f9.o) from 0x033c: IGET (r2v5 f9.o) A[WRAPPED] f9.o.m int
          (r2v5 f9.o) from 0x0342: PHI (r2 I:??) = (r2v2 f9.o), (r2v5 f9.o) binds: [B:170:0x0341, B:228:0x0342] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r11) {
        /*
            Method dump skipped, instruction units count: 1102
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p143f9.C4671d.handleMessage(android.os.Message):boolean");
    }
}
