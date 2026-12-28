package p203hy;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractC6422a;
import p004a3.AbstractC0073a;
import p005a4.RunnableC0089a;
import p021ay.AbstractC0881e0;
import p021ay.C0904m;
import p021ay.InterfaceC0887g0;
import p021ay.InterfaceC0905m0;

/* JADX INFO: renamed from: hy.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5522g extends AbstractC6422a implements InterfaceC0887g0 {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f25373H = AtomicIntegerFieldUpdater.newUpdater(C5522g.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC0887g0 f25374c;

    /* JADX INFO: renamed from: d */
    public final AbstractC6422a f25375d;

    /* JADX INFO: renamed from: e */
    public final int f25376e;

    /* JADX INFO: renamed from: f */
    public final C5525j f25377f;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: renamed from: s */
    public final Object f25378s;

    /* JADX WARN: Multi-variable type inference failed */
    public C5522g(AbstractC6422a abstractC6422a, int i11) {
        InterfaceC0887g0 interfaceC0887g0 = abstractC6422a instanceof InterfaceC0887g0 ? (InterfaceC0887g0) abstractC6422a : null;
        this.f25374c = interfaceC0887g0 == null ? AbstractC0881e0.f3919a : interfaceC0887g0;
        this.f25375d = abstractC6422a;
        this.f25376e = i11;
        this.f25377f = new C5525j();
        this.f25378s = new Object();
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: D */
    public final void mo2478D(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnableM13060i0;
        this.f25377f.m13066a(runnable);
        if (f25373H.get(this) >= this.f25376e || !m13061j0() || (runnableM13060i0 = m13060i0()) == null) {
            return;
        }
        this.f25375d.mo2478D(this, new RunnableC0089a(15, this, runnableM13060i0, false));
    }

    @Override // p021ay.InterfaceC0887g0
    /* JADX INFO: renamed from: d */
    public final void mo2393d(long j11, C0904m c0904m) {
        this.f25374c.mo2393d(j11, c0904m);
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: f0 */
    public final void mo13059f0(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnableM13060i0;
        this.f25377f.m13066a(runnable);
        if (f25373H.get(this) >= this.f25376e || !m13061j0() || (runnableM13060i0 = m13060i0()) == null) {
            return;
        }
        this.f25375d.mo13059f0(this, new RunnableC0089a(15, this, runnableM13060i0, false));
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: h0 */
    public final AbstractC6422a mo2470h0(int i11) {
        AbstractC5516a.m13043a(1);
        return 1 >= this.f25376e ? this : super.mo2470h0(1);
    }

    /* JADX INFO: renamed from: i0 */
    public final Runnable m13060i0() {
        while (true) {
            Runnable runnable = (Runnable) this.f25377f.m13068c();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f25378s) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f25373H;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f25377f.m13067b() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m13061j0() {
        synchronized (this.f25378s) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f25373H;
            if (atomicIntegerFieldUpdater.get(this) >= this.f25376e) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // p021ay.InterfaceC0887g0
    /* JADX INFO: renamed from: s */
    public final InterfaceC0905m0 mo2394s(long j11, Runnable runnable, CoroutineContext coroutineContext) {
        return this.f25374c.mo2394s(j11, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f25375d);
        sb2.append(".limitedParallelism(");
        return AbstractC0073a.m166r(sb2, this.f25376e, ')');
    }
}
