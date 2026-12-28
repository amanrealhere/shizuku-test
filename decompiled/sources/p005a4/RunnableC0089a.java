package p005a4;

import android.graphics.Typeface;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import androidx.fragment.app.C0468m0;
import androidx.recyclerview.widget.C0584b;
import androidx.recyclerview.widget.C0586c;
import androidx.recyclerview.widget.C0602k;
import androidx.recyclerview.widget.C0604l;
import androidx.recyclerview.widget.C0606m;
import androidx.recyclerview.widget.C0610o;
import androidx.recyclerview.widget.C0612p;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.ExecutorC0625a1;
import ba.C1091g;
import c20.AbstractC1500l;
import ca.AbstractC1611i;
import ca.C1608f;
import ca.C1610h;
import ca.C1612j;
import ca.C1615m;
import ca.ExecutorC1613k;
import ca.InterfaceC1604b;
import ca.InterfaceC1605c;
import ca.InterfaceC1606d;
import ca.InterfaceC1607e;
import ca.InterfaceC1609g;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.common.util.concurrent.InterfaceC1738m;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.solutionadapter.mlkit.MlkitModelDownloadRequester;
import cu.C3563b;
import cy.C3583d;
import id.C5673a;
import io.grpc.Metadata;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import ky.C6458b;
import ky.C6461e;
import ky.InterfaceC6462f;
import md.C7257l;
import p008a7.C0131g;
import p008a7.C0156s0;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import p021ay.C0929u0;
import p030b7.C1074a;
import p084d5.C3929c;
import p086d7.AbstractC3954l;
import p088d9.C3971a;
import p115e8.C4206c;
import p116e9.InterfaceC4211c;
import p143f9.BinderC4692y;
import p143f9.C4669b;
import p143f9.C4671d;
import p143f9.C4674g;
import p143f9.C4675h;
import p143f9.C4682o;
import p170g7.C5090b;
import p172g9.AbstractBinderC5094a;
import p172g9.AbstractC5116s;
import p172g9.C5101d0;
import p172g9.C5112o;
import p172g9.InterfaceC5102e;
import p173gc.AbstractC5129a;
import p184h4.C5313e;
import p187h7.C5349r;
import p203hy.C5522g;
import p238j9.C6121e;
import p238j9.C6122f;
import p238j9.InterfaceC6117a;
import p257k3.AbstractC6317a;
import p259k9.C6337j;
import p276l3.AbstractC6550b;
import p305m7.InterfaceC7218g;
import p305m7.RunnableC7219h;
import p318n7.C7498d;
import p359ow.C8055d;
import p367p5.C8129d;
import p367p5.C8131e;
import p367p5.C8133f;
import p367p5.RunnableC8127c;
import p403qr.AbstractC8618d;
import p403qr.C8668t1;
import p405qu.C8703g;
import p430rr.C9050l0;
import p430rr.C9087q2;
import p457t9.AbstractC9773n;
import p457t9.AbstractC9780u;
import p474u9.AbstractC10155j0;
import p499v8.C10725d;
import p522w9.AbstractC11061fg;
import p522w9.AbstractC11103i1;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import p578y9.AbstractC12469jc;
import p578y9.AbstractC12544nf;
import p606z6.C13032e;
import p606z6.C13050n;
import p606z6.C13066y;
import q00.AbstractC8471a;
import r50.C8888t;
import tm.C9809a;

/* JADX INFO: renamed from: a4.a */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0089a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f234a;

    /* JADX INFO: renamed from: b */
    public Object f235b;

    /* JADX INFO: renamed from: c */
    public final Object f236c;

    public /* synthetic */ RunnableC0089a(int i11, Object obj, Object obj2) {
        this.f234a = i11;
        this.f235b = obj;
        this.f236c = obj2;
    }

    /* JADX INFO: renamed from: a */
    private final void m298a() {
        C5349r c5349r;
        C0131g c0131g = ((C5090b) this.f236c).f23929a.f318f;
        String str = (String) this.f235b;
        synchronized (c0131g.f363k) {
            try {
                C0156s0 c0156s0M355c = c0131g.m355c(str);
                c5349r = c0156s0M355c != null ? c0156s0M355c.f440a : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c5349r == null || AbstractC6405j.m14274b(C13032e.f48162j, c5349r.f24779j)) {
            return;
        }
        synchronized (((C5090b) this.f236c).f23931c) {
            ((C5090b) this.f236c).f23934f.put(AbstractC11103i1.m20407a(c5349r), c5349r);
            C5090b c5090b = (C5090b) this.f236c;
            ((C5090b) this.f236c).f23935s.put(AbstractC11103i1.m20407a(c5349r), AbstractC3954l.m11381a(c5090b.f23927H, c5349r, (AbstractC6422a) c5090b.f23930b.f3520c, c5090b));
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m299b() {
        try {
            ((Runnable) this.f236c).run();
            synchronized (((ExecutorC0625a1) this.f235b).f3130e) {
                ((ExecutorC0625a1) this.f235b).m2048a();
            }
        } catch (Throwable th2) {
            synchronized (((ExecutorC0625a1) this.f235b).f3130e) {
                ((ExecutorC0625a1) this.f235b).m2048a();
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thTryInternalFastPathGetFailure;
        InterfaceC5102e interfaceC5102e;
        int i11;
        InterfaceC5102e c5101d0;
        C0612p c0612p;
        C0586c c0586c;
        int i12;
        int[] iArr;
        int i13 = 1;
        switch (this.f234a) {
            case 0:
                C9809a c9809a = (C9809a) this.f235b;
                Typeface typeface = (Typeface) this.f236c;
                AbstractC6550b abstractC6550b = (AbstractC6550b) c9809a.f40245b;
                if (abstractC6550b != null) {
                    abstractC6550b.mo12207i(typeface);
                    return;
                }
                return;
            case 1:
                ((C0096h) this.f235b).accept(this.f236c);
                return;
            case 2:
                ((C0904m) this.f236c).m2450C((C0929u0) this.f235b);
                return;
            case 3:
                C13066y c13066yM22547e = C13066y.m22547e();
                String str = C1074a.f4809e;
                StringBuilder sb2 = new StringBuilder("Scheduling work ");
                C5349r c5349r = (C5349r) this.f235b;
                sb2.append(c5349r.f24770a);
                c13066yM22547e.m22549a(str, sb2.toString());
                ((C1074a) this.f236c).f4810a.mo357d(c5349r);
                return;
            case 4:
                synchronized (((C1612j) this.f236c).f6540c) {
                    ((InterfaceC1605c) ((C1612j) this.f236c).f6541d).mo267a((C1615m) this.f235b);
                    break;
                }
                return;
            case 5:
                synchronized (((C1612j) this.f236c).f6540c) {
                    InterfaceC1606d interfaceC1606d = (InterfaceC1606d) ((C1612j) this.f236c).f6541d;
                    Exception excM3458c = ((C1615m) this.f235b).m3458c();
                    AbstractC5116s.m12595e(excM3458c);
                    interfaceC1606d.mo2961p(excM3458c);
                    break;
                }
                return;
            case 6:
                synchronized (((C1612j) this.f236c).f6540c) {
                    ((InterfaceC1607e) ((C1612j) this.f236c).f6541d).onSuccess(((C1615m) this.f235b).m3459d());
                    break;
                }
                return;
            case 7:
                C1612j c1612j = (C1612j) this.f236c;
                try {
                    C1615m c1615mMo33b = ((InterfaceC1609g) c1612j.f6540c).mo33b(((C1615m) this.f235b).m3459d());
                    ExecutorC1613k executorC1613k = AbstractC1611i.f6537b;
                    c1615mMo33b.m3457b(executorC1613k, c1612j);
                    c1615mMo33b.m3456a(executorC1613k, c1612j);
                    c1615mMo33b.f6546b.m13933m(new C1612j((Executor) executorC1613k, (InterfaceC1604b) c1612j));
                    c1615mMo33b.m3467l();
                    return;
                } catch (C1608f e2) {
                    if (e2.getCause() instanceof Exception) {
                        c1612j.mo2961p((Exception) e2.getCause());
                        return;
                    } else {
                        c1612j.mo2961p(e2);
                        return;
                    }
                } catch (CancellationException unused) {
                    c1612j.mo3453n();
                    return;
                } catch (Exception e11) {
                    c1612j.mo2961p(e11);
                    return;
                }
            case 8:
                InterfaceC1738m interfaceC1738m = (InterfaceC1738m) this.f236c;
                ListenableFuture listenableFuture = (ListenableFuture) this.f235b;
                if ((listenableFuture instanceof AbstractC5129a) && (thTryInternalFastPathGetFailure = ((AbstractC5129a) listenableFuture).tryInternalFastPathGetFailure()) != null) {
                    interfaceC1738m.onFailure(thTryInternalFastPathGetFailure);
                    return;
                }
                try {
                    interfaceC1738m.onSuccess(AbstractC10155j0.m19407a(listenableFuture));
                    return;
                } catch (ExecutionException e12) {
                    interfaceC1738m.onFailure(e12.getCause());
                    return;
                } catch (Throwable th2) {
                    interfaceC1738m.onFailure(th2);
                    return;
                }
            case 9:
                ((C0904m) this.f235b).m2450C((C3583d) this.f236c);
                return;
            case 10:
                ((AbstractC12469jc) this.f236c).m21984a((C3563b) this.f235b);
                return;
            case 11:
                C3971a c3971a = (C3971a) this.f235b;
                C3929c c3929c = (C3929c) this.f236c;
                InterfaceC4211c interfaceC4211c = (InterfaceC4211c) c3929c.f20520b;
                C4682o c4682o = (C4682o) ((C4671d) c3929c.f20524f).f22881j.get((C4669b) c3929c.f20521c);
                if (c4682o == null) {
                    return;
                }
                if (c3971a.f20681b != 0) {
                    c4682o.m12174n(c3971a, null);
                    return;
                }
                c3929c.f20519a = true;
                if (interfaceC4211c.mo2716m()) {
                    if (!c3929c.f20519a || (interfaceC5102e = (InterfaceC5102e) c3929c.f20522d) == null) {
                        return;
                    }
                    interfaceC4211c.mo3601h(interfaceC5102e, (Set) c3929c.f20523e);
                    return;
                }
                try {
                    interfaceC4211c.mo3601h(null, interfaceC4211c.mo3595b());
                    return;
                } catch (SecurityException e13) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e13);
                    interfaceC4211c.mo3596c("Failed to get service from broker.");
                    c4682o.m12174n(new C3971a(10), null);
                    return;
                }
            case 12:
                C4675h c4675h = (C4675h) this.f235b;
                C4206c c4206c = (C4206c) this.f236c;
                Object obj = c4675h.f22889b;
                if (obj == null) {
                    return;
                }
                c4206c.getClass();
                C6122f update = (C6122f) c4206c.f21320b;
                MlkitModelDownloadRequester.ModuleInstallProgressListener moduleInstallProgressListener = (MlkitModelDownloadRequester.ModuleInstallProgressListener) ((InterfaceC6117a) obj);
                LoggerBase loggerBase = MlkitModelDownloadRequester.this.f17064a;
                AbstractC6405j.m14278f(update, "update");
                int i14 = update.f27233b;
                C6121e c6121e = update.f27237f;
                if (c6121e != null) {
                    i11 = 0;
                    loggerBase.mo6511c(AbstractC8471a.m17545f((int) ((c6121e.f27230a * ((long) 100)) / c6121e.f27231b), "model download progress - "), new Object[0]);
                } else {
                    i11 = 0;
                }
                loggerBase.mo6511c(AbstractC6317a.m14163g(i14, update.f27236e, "model installState: ", ", errorCode: "), new Object[i11]);
                if (i14 == 3 || i14 == 4 || i14 == 5) {
                    C6337j c6337j = moduleInstallProgressListener.f17065a;
                    String simpleName = InterfaceC6117a.class.getSimpleName();
                    AbstractC5116s.m12594d(simpleName, "Listener type must not be empty");
                    c6337j.m11681b(new C4674g(moduleInstallProgressListener, simpleName));
                    return;
                }
                return;
            case 13:
                BinderC4692y binderC4692y = (BinderC4692y) this.f236c;
                C1091g c1091g = (C1091g) this.f235b;
                C3971a c3971a2 = c1091g.f4864b;
                if (c3971a2.f20681b == 0) {
                    C5112o c5112o = c1091g.f4865c;
                    AbstractC5116s.m12595e(c5112o);
                    C3971a c3971a3 = c5112o.f24025c;
                    if (c3971a3.f20681b != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(c3971a3)), new Exception());
                        binderC4692y.f22940o.m11365g(c3971a3);
                        binderC4692y.f22939n.mo3600g();
                        return;
                    }
                    C3929c c3929c2 = binderC4692y.f22940o;
                    IBinder iBinder = c5112o.f24024b;
                    if (iBinder == null) {
                        c5101d0 = null;
                    } else {
                        int i15 = AbstractBinderC5094a.f23950i;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        c5101d0 = iInterfaceQueryLocalInterface instanceof InterfaceC5102e ? (InterfaceC5102e) iInterfaceQueryLocalInterface : new C5101d0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                    }
                    Set set = binderC4692y.f22937l;
                    c3929c2.getClass();
                    if (c5101d0 == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        c3929c2.m11365g(new C3971a(4));
                    } else {
                        c3929c2.f20522d = c5101d0;
                        c3929c2.f20523e = set;
                        if (c3929c2.f20519a) {
                            ((InterfaceC4211c) c3929c2.f20520b).mo3601h(c5101d0, set);
                        }
                    }
                } else {
                    binderC4692y.f22940o.m11365g(c3971a2);
                }
                binderC4692y.f22939n.mo3600g();
                return;
            case 14:
                m298a();
                return;
            case 15:
                C5522g c5522g = (C5522g) this.f236c;
                AbstractC6422a abstractC6422a = c5522g.f25375d;
                int i16 = 0;
                while (true) {
                    try {
                        ((Runnable) this.f235b).run();
                    } catch (Throwable th3) {
                        AbstractC0878d0.m2381w(th3, C8703g.f36530a);
                    }
                    Runnable runnableM13060i0 = c5522g.m13060i0();
                    if (runnableM13060i0 == null) {
                        return;
                    }
                    this.f235b = runnableM13060i0;
                    i16++;
                    if (i16 >= 16 && abstractC6422a.mo10800g0(c5522g)) {
                        abstractC6422a.mo2478D(c5522g, this);
                        return;
                    }
                    break;
                }
                break;
            case 16:
                m299b();
                return;
            case 17:
                C5313e c5313e = ((SwipeDismissBehavior) this.f236c).f7021a;
                if (c5313e == null || !c5313e.m12777f()) {
                    return;
                }
                ((View) this.f235b).postOnAnimation(this);
                return;
            case 18:
                ((C6461e) ((InterfaceC6462f) this.f235b)).m14372g((C6458b) this.f236c, Unit.f28134a);
                return;
            case 19:
                RunnableC0104p runnableC0104p = (RunnableC0104p) this.f236c;
                try {
                    RunnableC7219h.m15531b((InterfaceC7218g) runnableC0104p.f281c, AbstractC11061fg.m20385a(new C7498d((C13050n) ((ListenableFuture) this.f235b).get())));
                    return;
                } catch (Throwable th4) {
                    RunnableC7219h.m15530a((InterfaceC7218g) runnableC0104p.f281c, th4);
                    return;
                }
            case 20:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.f235b;
                while (!((Set) this.f236c).isEmpty()) {
                    try {
                        C7257l c7257l = (C7257l) referenceQueue.remove();
                        if (c7257l.f30733a.remove(c7257l)) {
                            c7257l.clear();
                            c7257l.f30734b.getClass();
                        }
                    } catch (InterruptedException unused2) {
                    }
                }
                return;
            case 21:
                Callable callable = (Callable) this.f235b;
                C1615m c1615m = ((C1610h) this.f236c).f6535a;
                try {
                    c1615m.m3463h(callable.call());
                    return;
                } catch (C5673a e14) {
                    c1615m.m3462g(e14);
                    return;
                } catch (Exception e15) {
                    c1615m.m3462g(new C5673a(13, e15, "Internal error has occurred when executing ML Kit tasks"));
                    return;
                }
            case 22:
                AbstractC1500l abstractC1500l = (AbstractC1500l) this.f235b;
                C1610h c1610h = (C1610h) this.f236c;
                int iDecrementAndGet = ((AtomicInteger) abstractC1500l.f6033c).decrementAndGet();
                if (iDecrementAndGet < 0) {
                    throw new IllegalStateException();
                }
                if (iDecrementAndGet == 0) {
                    abstractC1500l.mo3345e();
                    ((AtomicBoolean) abstractC1500l.f6034d).set(false);
                }
                AbstractC9773n.f40166a.clear();
                AbstractC9780u.f40175a.clear();
                c1610h.f6535a.m3463h(null);
                return;
            case 23:
                C0468m0 c0468m0 = (C0468m0) this.f235b;
                AtomicReference atomicReference = (AtomicReference) c0468m0.f1983e;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    throw new IllegalStateException();
                }
                try {
                    ((Runnable) this.f236c).run();
                    atomicReference.set(null);
                    c0468m0.mo1370h();
                    return;
                } catch (Throwable th5) {
                    try {
                        atomicReference.set(null);
                        c0468m0.mo1370h();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            case 24:
                RunnableC8127c runnableC8127c = (RunnableC8127c) this.f236c;
                C0586c c0586c2 = (C0586c) runnableC8127c.f34383e;
                if (c0586c2.f2922g == runnableC8127c.f34380b) {
                    List list = (List) runnableC8127c.f34382d;
                    C0612p c0612p2 = (C0612p) this.f235b;
                    c0586c2.f2920e = list;
                    c0586c2.f2921f = Collections.unmodifiableList(list);
                    C0584b c0584b = c0586c2.f2916a;
                    int[] iArr2 = c0612p2.f3044b;
                    ArrayList arrayList = c0612p2.f3043a;
                    int i17 = c0612p2.f3047e;
                    C8055d c8055d = c0612p2.f3046d;
                    C8129d c8129d = new C8129d(c0584b);
                    ArrayDeque arrayDeque = new ArrayDeque();
                    int i18 = c0612p2.f3048f;
                    int size = arrayList.size() - 1;
                    int i19 = i18;
                    int i21 = i17;
                    while (size >= 0) {
                        C8131e c8131e = (C8131e) arrayList.get(size);
                        int i22 = c8131e.f34393a;
                        int i23 = i13;
                        int i24 = c8131e.f34395c;
                        int i25 = i22 + i24;
                        int i26 = c8131e.f34394b;
                        int i27 = i26 + i24;
                        while (i21 > i25) {
                            i21--;
                            int i28 = iArr2[i21];
                            if ((i28 & 12) != 0) {
                                c0586c = c0586c2;
                                int i29 = i28 >> 4;
                                i12 = i25;
                                iArr = iArr2;
                                C8133f c8133fM2025a = C0612p.m2025a(arrayDeque, i29, false);
                                if (c8133fM2025a != null) {
                                    int i31 = (i17 - c8133fM2025a.f34397b) - 1;
                                    c8129d.mo1925a(i21, i31);
                                    if ((i28 & 4) != 0) {
                                        c8055d.m17143p(i21, i29);
                                        c8129d.mo1928d(i31, i23, null);
                                    }
                                } else {
                                    boolean z9 = i23;
                                    arrayDeque.add(new C8133f(i21, (i17 - i21) - (z9 ? 1 : 0), z9));
                                }
                            } else {
                                c0586c = c0586c2;
                                i12 = i25;
                                iArr = iArr2;
                                c8129d.mo1927c(i21, i23);
                                i17--;
                            }
                            i25 = i12;
                            c0586c2 = c0586c;
                            iArr2 = iArr;
                            i23 = 1;
                        }
                        C0586c c0586c3 = c0586c2;
                        int[] iArr3 = iArr2;
                        while (i19 > i27) {
                            i19--;
                            int i32 = c0612p2.f3045c[i19];
                            if ((i32 & 12) != 0) {
                                int i33 = i32 >> 4;
                                c0612p = c0612p2;
                                C8133f c8133fM2025a2 = C0612p.m2025a(arrayDeque, i33, true);
                                if (c8133fM2025a2 == null) {
                                    arrayDeque.add(new C8133f(i19, i17 - i21, false));
                                } else {
                                    c8129d.mo1925a((i17 - c8133fM2025a2.f34397b) - 1, i21);
                                    if ((i32 & 4) != 0) {
                                        c8055d.m17143p(i33, i19);
                                        c8129d.mo1928d(i21, 1, null);
                                    }
                                }
                            } else {
                                c0612p = c0612p2;
                                c8129d.mo1926b(i21, 1);
                                i17++;
                            }
                            c0612p2 = c0612p;
                        }
                        C0612p c0612p3 = c0612p2;
                        int i34 = i26;
                        int i35 = i22;
                        for (int i36 = 0; i36 < i24; i36++) {
                            if ((iArr3[i35] & 15) == 2) {
                                c8055d.m17143p(i35, i34);
                                c8129d.mo1928d(i35, 1, null);
                            }
                            i35++;
                            i34++;
                        }
                        size--;
                        c0612p2 = c0612p3;
                        i19 = i26;
                        i21 = i22;
                        c0586c2 = c0586c3;
                        iArr2 = iArr3;
                        i13 = 1;
                    }
                    c8129d.m17260e();
                    c0586c2.m1935a();
                    return;
                }
                return;
            case 25:
                C0610o c0610o = (C0610o) this.f236c;
                ArrayList<C0606m> arrayList2 = (ArrayList) this.f235b;
                for (C0606m c0606m : arrayList2) {
                    PathInterpolator pathInterpolator = C0610o.f3027s;
                    ArrayList arrayList3 = c0610o.f3038o;
                    RecyclerView.ViewHolder viewHolder = c0606m.f3012a;
                    View view = viewHolder == null ? null : viewHolder.f2861a;
                    RecyclerView.ViewHolder viewHolder2 = c0606m.f3013b;
                    View view2 = viewHolder2 != null ? viewHolder2.f2861a : null;
                    if (view != null) {
                        ViewPropertyAnimator duration = view.animate().setDuration(400L);
                        arrayList3.add(c0606m.f3012a);
                        duration.translationX(c0606m.f3016e - c0606m.f3014c);
                        duration.translationY(c0606m.f3017f - c0606m.f3015d);
                        duration.alpha(0.0f).setDuration(400L).setInterpolator(pathInterpolator).setListener(new C0602k(c0610o, c0606m, duration, view)).start();
                    }
                    if (view2 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                        arrayList3.add(c0606m.f3013b);
                        viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(400L).alpha(1.0f).setInterpolator(pathInterpolator).setListener(new C0604l(c0610o, c0606m, viewPropertyAnimatorAnimate, view2)).start();
                    }
                }
                arrayList2.clear();
                c0610o.f3034k.remove(arrayList2);
                return;
            case 26:
                AbstractC11698d8.m20977b((C8888t) this.f235b).resumeWith(AbstractC11267qe.m20541a((Throwable) this.f236c));
                return;
            case 27:
                AbstractC8618d abstractC8618d = ((C9087q2) this.f236c).f37680q;
                C8668t1 c8668t1 = (C8668t1) this.f235b;
                abstractC8618d.mo12614h(c8668t1.f36461b, c8668t1.f36462c);
                return;
            case 28:
                ((C9087q2) this.f236c).f37680q.mo12613H(this.f235b);
                return;
            default:
                C9050l0 c9050l0 = (C9050l0) this.f236c;
                Metadata metadata = (Metadata) this.f235b;
                if (c9050l0.f37575m != null) {
                    return;
                }
                try {
                    c9050l0.f37573k.mo12321z(metadata);
                    return;
                } catch (Throwable th7) {
                    c9050l0.f37575m = C8668t1.f36450f.m17840g(th7).m17841h("Failed to read headers");
                    c9050l0.f37572j.mo12614h("Failed to read headers", th7);
                    return;
                }
        }
    }

    public String toString() {
        switch (this.f234a) {
            case 8:
                C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
                InterfaceC1738m interfaceC1738m = (InterfaceC1738m) this.f236c;
                C10725d c10725d = new C10725d(15, false);
                ((C10725d) c0468m0M22073b.f1983e).f42841d = c10725d;
                c0468m0M22073b.f1983e = c10725d;
                c10725d.f42840c = interfaceC1738m;
                return c0468m0M22073b.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ RunnableC0089a(int i11, Object obj, Object obj2, boolean z9) {
        this.f234a = i11;
        this.f236c = obj;
        this.f235b = obj2;
    }

    public RunnableC0089a(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z9) {
        this.f234a = 17;
        this.f236c = swipeDismissBehavior;
        this.f235b = view;
    }
}
