package p430rr;

import android.app.job.JobParameters;
import android.content.res.Resources;
import android.view.View;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.common.util.concurrent.C1742q;
import com.samsung.android.app.smartcapture.R;
import cz.C3590c0;
import io.grpc.Metadata;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import je.C6146a;
import p261kb.RunnableC6343c;
import p278l5.RunnableC6588f;
import p306m8.C7238b;
import p367p5.RunnableC8139i;
import p403qr.AbstractC8618d;
import p403qr.C8606a;
import p403qr.C8607a0;
import p403qr.C8635i1;
import p403qr.C8638j1;
import p403qr.C8660r;
import p403qr.C8666t;
import p403qr.C8668t1;
import p403qr.C8672v;
import p403qr.C8674v1;
import p403qr.C8676w0;
import p403qr.EnumC8645m;
import p403qr.ExecutorC8686z1;
import p403qr.InterfaceC8636j;
import p464u.InterfaceC9945i;
import p464u.MenuC9947k;
import p474u9.AbstractC10155j0;
import p491v.C10526g;
import p491v.C10551l;
import p495v3.AbstractC10659a;
import p546xa.AbstractC11977g0;
import p546xa.AbstractC12005u0;
import p578y9.AbstractC12580pf;
import p580yb.AbstractC12798z;
import p580yb.C12796x;
import p580yb.RunnableC12797y;
import p581yc.InterfaceC12799a;
import q00.C8473c;
import r50.C8886s;
import sc.C9437d;
import sc.C9446m;
import sc.C9447n;
import sc.C9448o;

/* JADX INFO: renamed from: rr.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9043k0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37546a;

    /* JADX INFO: renamed from: b */
    public final Object f37547b;

    /* JADX INFO: renamed from: c */
    public final Object f37548c;

    public /* synthetic */ RunnableC9043k0(int i11, Object obj, Object obj2) {
        this.f37546a = i11;
        this.f37548c = obj;
        this.f37547b = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0226 A[Catch: all -> 0x0223, TryCatch #3 {all -> 0x0223, blocks: (B:107:0x01c8, B:128:0x0259, B:110:0x01d6, B:112:0x01f6, B:114:0x0202, B:119:0x0210, B:123:0x0226, B:127:0x024c, B:126:0x0235), top: B:235:0x01c8 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0234  */
    /* JADX WARN: Code duplicated, block: B:126:0x0235 A[Catch: all -> 0x0223, TryCatch #3 {all -> 0x0223, blocks: (B:107:0x01c8, B:128:0x0259, B:110:0x01d6, B:112:0x01f6, B:114:0x0202, B:119:0x0210, B:123:0x0226, B:127:0x024c, B:126:0x0235), top: B:235:0x01c8 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // java.lang.Runnable
    public final void run() {
        C9107t1 c9107t1;
        C9110t4 c9110t4;
        C9447n c9447n;
        InterfaceC9945i interfaceC9945i;
        int i11 = 15;
        int i12 = 14;
        C8638j1 c8638j1M18420O = null;
        c6146a = null;
        C6146a c6146a = null;
        c8638j1M18420O = null;
        boolean z9 = true;
        boolean z11 = true;
        boolean z12 = true;
        ?? r11 = 0;
        switch (this.f37546a) {
            case 0:
                C9050l0 c9050l0 = (C9050l0) this.f37548c;
                Object obj = this.f37547b;
                if (c9050l0.f37575m != null) {
                    return;
                }
                try {
                    c9050l0.f37573k.mo12318A(obj);
                    return;
                } catch (Throwable th2) {
                    c9050l0.f37575m = C8668t1.f36450f.m17840g(th2).m17841h("Failed to read message.");
                    c9050l0.f37572j.mo12614h("Failed to read message.", th2);
                    return;
                }
            case 1:
                AbstractC12580pf.m22117n("Channel must have been shut down", ((C9122v2) ((C9071o0) this.f37548c).f37637h.f34309b).f37826P.get());
                return;
            case 2:
                ((C9064n0) this.f37548c).f37603d.mo18303b((InterfaceC8636j) this.f37547b);
                return;
            case 3:
                ((C9064n0) this.f37548c).f37603d.mo18281m((C8666t) this.f37547b);
                return;
            case 4:
                ((C9064n0) this.f37548c).f37603d.mo18278j((C8660r) this.f37547b);
                return;
            case 5:
                ((C9064n0) this.f37548c).f37603d.mo18304d((InputStream) this.f37547b);
                return;
            case 6:
                ((C9064n0) this.f37548c).f37603d.mo18275g((C8668t1) this.f37547b);
                return;
            case 7:
                ((C9092r0) this.f37548c).f37699a.mo15552a((C8886s) this.f37547b);
                return;
            case 8:
                ((C9092r0) this.f37548c).f37699a.mo15553b((Metadata) this.f37547b);
                return;
            case 9:
                C9120v0 c9120v0 = (C9120v0) this.f37548c;
                String str = c9120v0.f37790o;
                ExecutorC8686z1 executorC8686z1 = c9120v0.f37794s;
                Logger logger = C9120v0.f37779A;
                Level level = Level.FINER;
                if (logger.isLoggable(level)) {
                    logger.finer("Attempting DNS resolution of " + str);
                }
                try {
                    try {
                        C8607a0 c8607a0Mo17820a = c9120v0.f37785j.mo17820a(InetSocketAddress.createUnresolved(str, c9120v0.f37791p));
                        C8672v c8672v = c8607a0Mo17820a != null ? new C8672v(c8607a0Mo17820a) : null;
                        if (c8672v != null) {
                            if (logger.isLoggable(level)) {
                                logger.finer("Using proxy address " + c8672v);
                            }
                            C7238b c7238bM17776a = C8638j1.m17776a();
                            C8674v1 c8674v1 = new C8674v1(null, Collections.singletonList(c8672v));
                            c7238bM17776a.f30697b = c8674v1;
                            c8638j1M18420O = new C8638j1(c8674v1, (C8606a) c7238bM17776a.f30698c, (C8635i1) c7238bM17776a.f30699d);
                        } else {
                            c8638j1M18420O = c9120v0.m18420O();
                        }
                        executorC8686z1.execute(new RunnableC6343c(i12, this, c8638j1M18420O));
                        executorC8686z1.execute(new RunnableC6588f(this, c8638j1M18420O.f36385a.m17842a()));
                        return;
                    } catch (IOException e2) {
                        executorC8686z1.execute(new RunnableC6343c(i11, this, e2));
                        executorC8686z1.execute(new RunnableC6588f(this, c8638j1M18420O != null && c8638j1M18420O.f36385a.m17842a()));
                        return;
                    }
                } catch (Throwable th3) {
                    executorC8686z1.execute(new RunnableC6588f(this, c8638j1M18420O != null && c8638j1M18420O.f36385a.m17842a()));
                    throw th3;
                }
            case 10:
                C3590c0 c3590c0 = ((C9127w1) this.f37548c).f37908n;
                SocketAddress socketAddress = (SocketAddress) ((C8672v) ((List) c3590c0.f19439c).get(c3590c0.f19437a)).f36469a.get(c3590c0.f19438b);
                C3590c0 c3590c1 = ((C9127w1) this.f37548c).f37908n;
                c3590c1.f19439c = (List) this.f37547b;
                c3590c1.m10823b();
                ((C9127w1) this.f37548c).f37909o = (List) this.f37547b;
                if (((C9127w1) this.f37548c).f37919y.f36413a == EnumC8645m.READY || ((C9127w1) this.f37548c).f37919y.f36413a == EnumC8645m.CONNECTING) {
                    C3590c0 c3590c2 = ((C9127w1) this.f37548c).f37908n;
                    while (true) {
                        if (r11 < ((List) c3590c2.f19439c).size()) {
                            int iIndexOf = ((C8672v) ((List) c3590c2.f19439c).get(r11)).f36469a.indexOf(socketAddress);
                            if (iIndexOf == -1) {
                                r11++;
                            } else {
                                c3590c2.f19437a = r11;
                                c3590c2.f19438b = iIndexOf;
                            }
                        } else if (((C9127w1) this.f37548c).f37919y.f36413a == EnumC8645m.READY) {
                            c9107t1 = ((C9127w1) this.f37548c).f37918x;
                            ((C9127w1) this.f37548c).f37918x = null;
                            ((C9127w1) this.f37548c).f37908n.m10823b();
                            C9127w1.m18439f((C9127w1) this.f37548c, EnumC8645m.IDLE);
                        } else {
                            ((C9127w1) this.f37548c).f37917w.mo18266a(C8668t1.f36457m.m17841h("InternalSubchannel closed pending transport due to address change"));
                            C9127w1 c9127w1 = (C9127w1) this.f37548c;
                            c9127w1.f37917w = null;
                            c9127w1.f37908n.m10823b();
                            C9127w1.m18440g((C9127w1) this.f37548c);
                        }
                        c9107t1 = null;
                    }
                } else {
                    c9107t1 = null;
                }
                if (c9107t1 != null) {
                    C9127w1 c9127w2 = (C9127w1) this.f37548c;
                    if (c9127w2.f37913s != null) {
                        c9127w2.f37914t.mo18266a(C8668t1.f36457m.m17841h("InternalSubchannel closed transport early due to address change"));
                        ((C9127w1) this.f37548c).f37913s.m17574i();
                        C9127w1 c9127w3 = (C9127w1) this.f37548c;
                        c9127w3.f37913s = null;
                        c9127w3.f37914t = null;
                    }
                    C9127w1 c9127w4 = (C9127w1) this.f37548c;
                    c9127w4.f37914t = c9107t1;
                    c9127w4.f37913s = c9127w4.f37907m.m17847c(new RunnableC8139i(6, this), 5L, TimeUnit.SECONDS, c9127w4.f37900f);
                    return;
                }
                return;
            case 11:
                ((C9066n2) this.f37548c).m18389O((C8668t1) this.f37547b);
                return;
            case 12:
                C9087q2 c9087q2 = (C9087q2) this.f37547b;
                C9094r2 c9094r2 = (C9094r2) this.f37548c;
                C9122v2 c9122v2 = c9094r2.f37708m;
                if (c9094r2.f37705j.get() != C9122v2.f37808t0) {
                    c9087q2.m18399R();
                    return;
                }
                if (c9122v2.f37822L == null) {
                    c9122v2.f37822L = new LinkedHashSet();
                    c9122v2.f37849k0.m2710T0(c9122v2.f37823M, true);
                }
                c9122v2.f37822L.add(c9087q2);
                return;
            case 13:
                ((C9112u) this.f37547b).run();
                C9087q2 c9087q3 = (C9087q2) this.f37548c;
                c9087q3.f37688y.f37708m.f37865x.execute(new RunnableC9022h0(c9087q3, z9 ? 1 : 0));
                return;
            case 14:
                synchronized (((C9038j2) ((RunnableC9043k0) this.f37548c).f37548c).f37511i) {
                    try {
                        RunnableC9043k0 runnableC9043k0 = (RunnableC9043k0) this.f37548c;
                        if (!((C6146a) runnableC9043k0.f37547b).f27438a) {
                            C9038j2 c9038j2 = (C9038j2) runnableC9043k0.f37548c;
                            c9038j2.f37517o = c9038j2.f37517o.m18410a((C9124v4) this.f37547b);
                            C9038j2 c9038j3 = (C9038j2) ((RunnableC9043k0) this.f37548c).f37548c;
                            if (c9038j3.m18366t(c9038j3.f37517o)) {
                                C9130w4 c9130w4 = ((C9038j2) ((RunnableC9043k0) this.f37548c).f37548c).f37515m;
                                if (c9130w4 != null) {
                                    if (c9130w4.f37960d.get() <= c9130w4.f37958b) {
                                        z12 = false;
                                    }
                                    if (!z12) {
                                        C9038j2 c9038j4 = (C9038j2) ((RunnableC9043k0) this.f37548c).f37548c;
                                        c9110t4 = c9038j4.f37517o;
                                        if (c9110t4.f37743h) {
                                            c9110t4 = new C9110t4(c9110t4.f37737b, c9110t4.f37738c, c9110t4.f37739d, c9110t4.f37741f, c9110t4.f37742g, c9110t4.f37736a, true, c9110t4.f37740e);
                                        }
                                        c9038j4.f37517o = c9110t4;
                                        ((C9038j2) ((RunnableC9043k0) this.f37548c).f37548c).f37525w = null;
                                    }
                                }
                                C9038j2 c9038j5 = (C9038j2) ((RunnableC9043k0) this.f37548c).f37548c;
                                c6146a = new C6146a(c9038j5.f37511i);
                                c9038j5.f37525w = c6146a;
                            } else {
                                C9038j2 c9038j6 = (C9038j2) ((RunnableC9043k0) this.f37548c).f37548c;
                                c9110t4 = c9038j6.f37517o;
                                if (c9110t4.f37743h) {
                                    c9110t4 = new C9110t4(c9110t4.f37737b, c9110t4.f37738c, c9110t4.f37739d, c9110t4.f37741f, c9110t4.f37742g, c9110t4.f37736a, true, c9110t4.f37740e);
                                }
                                c9038j6.f37517o = c9110t4;
                                ((C9038j2) ((RunnableC9043k0) this.f37548c).f37548c).f37525w = null;
                            }
                            z11 = false;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                if (z11) {
                    C9124v4 c9124v4 = (C9124v4) this.f37547b;
                    c9124v4.f37884a.mo18279k(new C8473c(22, (C9038j2) ((RunnableC9043k0) this.f37548c).f37548c, c9124v4, r11));
                    ((C9124v4) this.f37547b).f37884a.mo18275g(C8668t1.f36450f.m17841h("Unneeded hedging"));
                    return;
                } else {
                    if (c6146a != null) {
                        C9038j2 c9038j7 = (C9038j2) ((RunnableC9043k0) this.f37548c).f37548c;
                        c6146a.m13932l(c9038j7.f37506d.schedule(new RunnableC9043k0(i11, c9038j7, c6146a), c9038j7.f37509g.f37550b, TimeUnit.NANOSECONDS));
                    }
                    ((C9038j2) ((RunnableC9043k0) this.f37548c).f37548c).m18364r((C9124v4) this.f37547b);
                    return;
                }
            case 15:
                C9038j2 c9038j8 = (C9038j2) this.f37548c;
                C9124v4 c9124v4M18362p = c9038j8.m18362p(c9038j8.f37517o.f37740e, false, true);
                if (c9124v4M18362p == null) {
                    return;
                }
                ((C9038j2) this.f37548c).f37504b.execute(new RunnableC9043k0(i12, this, c9124v4M18362p));
                return;
            case 16:
                ((C9038j2) ((C8473c) this.f37548c).f35951b).f37523u.mo15553b((Metadata) this.f37547b);
                return;
            case 17:
                C9038j2 c9038j9 = (C9038j2) ((C8473c) this.f37548c).f35951b;
                C9124v4 c9124v5 = (C9124v4) this.f37547b;
                C8676w0 c8676w0 = C9038j2.f37494E;
                c9038j9.m18364r(c9124v5);
                return;
            case 18:
                ((C9038j2) ((C8473c) this.f37548c).f35951b).f37523u.mo15552a((C8886s) this.f37547b);
                return;
            case 19:
                C9448o c9448o = (C9448o) this.f37547b;
                InterfaceC12799a interfaceC12799a = (InterfaceC12799a) this.f37548c;
                if (c9448o.f38865b != C9437d.f38841c) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (c9448o) {
                    c9447n = c9448o.f38864a;
                    c9448o.f38864a = null;
                    c9448o.f38865b = interfaceC12799a;
                    break;
                }
                c9447n.getClass();
                return;
            case 20:
                C9446m c9446m = (C9446m) this.f37547b;
                InterfaceC12799a interfaceC12799a2 = (InterfaceC12799a) this.f37548c;
                synchronized (c9446m) {
                    try {
                        if (c9446m.f38862b == null) {
                            c9446m.f38861a.add(interfaceC12799a2);
                        } else {
                            c9446m.f38862b.add(interfaceC12799a2.get());
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                return;
            case 21:
                try {
                    ((CyclicBarrier) this.f37547b).await(1000L, TimeUnit.MILLISECONDS);
                    ((CountDownLatch) this.f37548c).await();
                    return;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                } catch (BrokenBarrierException | TimeoutException unused2) {
                    return;
                }
            case 22:
                C10526g c10526g = (C10526g) this.f37547b;
                C10551l c10551l = (C10551l) this.f37548c;
                MenuC9947k menuC9947k = c10551l.f42126c;
                if (menuC9947k != null && (interfaceC9945i = menuC9947k.f40736e) != null) {
                    interfaceC9945i.mo13587a(menuC9947k);
                }
                View view = (View) c10551l.f42116H;
                Resources resources = c10551l.f42125b.getResources();
                boolean z13 = view != null && view.getLayoutDirection() == 1;
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.sesl_action_menu_view_padding_end);
                if (z13) {
                    dimensionPixelSize = -dimensionPixelSize;
                }
                int dimensionPixelSize2 = resources.getConfiguration().screenHeightDp <= 441 ? resources.getDimensionPixelSize(R.dimen.sesl_action_bar_overflow_popup_offset_y_small_height) : 0;
                if (view != null && view.getWindowToken() != null) {
                    if (c10526g.m19246b()) {
                        c10551l.f42133k2 = c10526g;
                        c10526g.f42059t.f42137o2 = true;
                        C10551l.m19824n(c10526g.f42058s, true);
                    } else if (c10526g.f40804e != null) {
                        c10526g.m19248d(dimensionPixelSize, dimensionPixelSize2, true, true);
                        c10551l.f42133k2 = c10526g;
                        c10526g.f42059t.f42137o2 = true;
                        C10551l.m19824n(c10526g.f42058s, true);
                    }
                }
                c10551l.f42135m2 = null;
                return;
            case 23:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.f37547b;
                JobParameters jobParameters = (JobParameters) this.f37548c;
                int i13 = JobInfoSchedulerService.f6779a;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 24:
                AbstractC12005u0 abstractC12005u0 = (AbstractC12005u0) this.f37548c;
                for (View view2 : (ArrayList) this.f37547b) {
                    if (AbstractC11977g0.m21382n(view2)) {
                        AbstractC10659a.m20000a(abstractC12005u0, "onPreDraw position Change invalidateBlurTargetView " + view2.getClass().getSimpleName() + ' ' + view2.getTag());
                        AbstractC11977g0.m21380e(view2).invalidate();
                    }
                }
                abstractC12005u0.f45553N2 = false;
                return;
            default:
                AbstractC12798z abstractC12798z = (AbstractC12798z) this.f37548c;
                C1742q c1742q = (C1742q) this.f37547b;
                synchronized (abstractC12798z.f47364c) {
                    try {
                        try {
                            try {
                                abstractC12798z.f47365d = (C12796x) AbstractC10155j0.m19407a(c1742q);
                                throw null;
                            } catch (Throwable th6) {
                                throw th6;
                            }
                        } catch (Throwable th7) {
                            RunnableC12797y runnableC12797y = abstractC12798z.f47366e;
                            if (runnableC12797y != null && runnableC12797y.f47358a == c1742q) {
                                abstractC12798z.f47366e = null;
                            }
                            throw th7;
                        }
                    } catch (Exception unused3) {
                        RunnableC12797y runnableC12797y2 = abstractC12798z.f47366e;
                        if (runnableC12797y2 != null && runnableC12797y2.f47358a == c1742q) {
                            abstractC12798z.f47366e = null;
                        }
                        return;
                    }
                }
        }
    }

    public /* synthetic */ RunnableC9043k0(int i11, Object obj, Object obj2, boolean z9) {
        this.f37546a = i11;
        this.f37547b = obj;
        this.f37548c = obj2;
    }

    public RunnableC9043k0(C9120v0 c9120v0, AbstractC8618d abstractC8618d) {
        this.f37546a = 9;
        this.f37548c = c9120v0;
        AbstractC12580pf.m22112i(abstractC8618d, "savedListener");
        this.f37547b = abstractC8618d;
    }
}
