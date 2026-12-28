package p624zy;

import az.C0946a;
import az.C0947b;
import az.C0952g;
import cz.C3608q;
import dz.C4090m;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7337t;
import okhttp3.Call;
import okhttp3.Response;
import p504vm.C10762a;
import p513vy.AbstractC10876o;
import p513vy.C10852a0;
import p513vy.C10874m;
import p513vy.C10882u;
import p513vy.InterfaceC10861f;
import p535wy.AbstractC11571b;
import p567xy.C12174b;
import p598yy.C12900b;
import r00.C8818a;

/* JADX INFO: renamed from: zy.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C13224i implements Call {

    /* JADX INFO: renamed from: H */
    public Throwable f48479H;

    /* JADX INFO: renamed from: L */
    public C13220e f48480L;

    /* JADX INFO: renamed from: M */
    public C13226k f48481M;

    /* JADX INFO: renamed from: Q */
    public boolean f48482Q;

    /* JADX INFO: renamed from: V1 */
    public boolean f48483V1;

    /* JADX INFO: renamed from: X */
    public C13219d f48484X;

    /* JADX INFO: renamed from: Y */
    public boolean f48485Y;

    /* JADX INFO: renamed from: Z */
    public boolean f48486Z;

    /* JADX INFO: renamed from: a */
    public final C10852a0 f48487a;

    /* JADX INFO: renamed from: b */
    public final C10762a f48488b;

    /* JADX INFO: renamed from: c */
    public final boolean f48489c;

    /* JADX INFO: renamed from: d */
    public final C8818a f48490d;

    /* JADX INFO: renamed from: e */
    public final AbstractC10876o f48491e;

    /* JADX INFO: renamed from: f */
    public final C13223h f48492f;

    /* JADX INFO: renamed from: h2 */
    public volatile boolean f48493h2;

    /* JADX INFO: renamed from: i2 */
    public volatile C13219d f48494i2;

    /* JADX INFO: renamed from: j2 */
    public volatile C13226k f48495j2;

    /* JADX INFO: renamed from: s */
    public final AtomicBoolean f48496s;

    public C13224i(C10852a0 c10852a0, C10762a originalRequest, boolean z9) {
        AbstractC6405j.m14278f(originalRequest, "originalRequest");
        this.f48487a = c10852a0;
        this.f48488b = originalRequest;
        this.f48489c = z9;
        this.f48490d = c10852a0.f43202b.f43284a;
        AbstractC10876o this_asFactory = (AbstractC10876o) c10852a0.f43205e.f27184b;
        AbstractC6405j.m14278f(this_asFactory, "$this_asFactory");
        this.f48491e = this_asFactory;
        C13223h c13223h = new C13223h(this);
        c13223h.mo13490g(c10852a0.f43213n2, TimeUnit.MILLISECONDS);
        this.f48492f = c13223h;
        this.f48496s = new AtomicBoolean();
        this.f48483V1 = true;
    }

    /* JADX INFO: renamed from: a */
    public static final String m22681a(C13224i c13224i) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c13224i.f48493h2 ? "canceled " : "");
        sb2.append(c13224i.f48489c ? "web socket" : "call");
        sb2.append(" to ");
        sb2.append(((C10882u) c13224i.f48488b.f42935c).m20276g());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public final void m22682b(C13226k c13226k) {
        byte[] bArr = AbstractC11571b.f44690a;
        if (this.f48481M != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.f48481M = c13226k;
        c13226k.f48512p.add(new C13222g(this, this.f48479H));
    }

    /* JADX INFO: renamed from: c */
    public final IOException m22683c(IOException iOException) {
        IOException interruptedIOException;
        Socket socketM22691n;
        byte[] bArr = AbstractC11571b.f44690a;
        C13226k c13226k = this.f48481M;
        if (c13226k != null) {
            synchronized (c13226k) {
                socketM22691n = m22691n();
            }
            if (this.f48481M == null) {
                if (socketM22691n != null) {
                    AbstractC11571b.m20825e(socketM22691n);
                }
                this.f48491e.mo13999a(this, c13226k);
            } else if (socketM22691n != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (!this.f48482Q && this.f48492f.m13502i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException == null) {
            this.f48491e.getClass();
            return interruptedIOException;
        }
        AbstractC10876o abstractC10876o = this.f48491e;
        AbstractC6405j.m14275c(interruptedIOException);
        abstractC10876o.getClass();
        return interruptedIOException;
    }

    @Override // okhttp3.Call
    public final void cancel() {
        Socket socket;
        if (this.f48493h2) {
            return;
        }
        this.f48493h2 = true;
        C13219d c13219d = this.f48494i2;
        if (c13219d != null) {
            c13219d.f48460d.cancel();
        }
        C13226k c13226k = this.f48495j2;
        if (c13226k != null && (socket = c13226k.f48499c) != null) {
            AbstractC11571b.m20825e(socket);
        }
        this.f48491e.getClass();
    }

    public final Object clone() {
        return new C13224i(this.f48487a, this.f48488b, this.f48489c);
    }

    /* JADX INFO: renamed from: d */
    public final void m22684d() {
        C4090m c4090m = C4090m.f20986a;
        C4090m.f20986a.getClass();
        this.f48479H = C4090m.f20987b.isLoggable(Level.FINE) ? new Throwable("response.body().close()") : null;
        this.f48491e.getClass();
    }

    /* JADX INFO: renamed from: e */
    public final void m22685e(InterfaceC10861f interfaceC10861f) {
        RunnableC13221f runnableC13221f;
        if (!this.f48496s.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        m22684d();
        C10874m c10874m = this.f48487a.f43201a;
        RunnableC13221f runnableC13221f2 = new RunnableC13221f(this, interfaceC10861f);
        c10874m.getClass();
        synchronized (c10874m) {
            ((ArrayDeque) c10874m.f43307d).add(runnableC13221f2);
            if (!this.f48489c) {
                String str = ((C10882u) this.f48488b.f42935c).f43334d;
                Iterator it = ((ArrayDeque) c10874m.f43308e).iterator();
                do {
                    if (!it.hasNext()) {
                        Iterator it2 = ((ArrayDeque) c10874m.f43307d).iterator();
                        do {
                            if (!it2.hasNext()) {
                                runnableC13221f = null;
                                break;
                            }
                            runnableC13221f = (RunnableC13221f) it2.next();
                        } while (!AbstractC6405j.m14274b(((C10882u) runnableC13221f.f48476c.f48488b.f42935c).f43334d, str));
                    } else {
                        runnableC13221f = (RunnableC13221f) it.next();
                    }
                } while (!AbstractC6405j.m14274b(((C10882u) runnableC13221f.f48476c.f48488b.f42935c).f43334d, str));
                if (runnableC13221f != null) {
                    runnableC13221f2.f48475b = runnableC13221f.f48475b;
                }
            }
        }
        c10874m.m20257h();
    }

    /* JADX INFO: renamed from: f */
    public final Response m22686f() {
        if (!this.f48496s.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f48492f.m13501h();
        m22684d();
        try {
            C10874m c10874m = this.f48487a.f43201a;
            synchronized (c10874m) {
                ((ArrayDeque) c10874m.f43309f).add(this);
            }
            Response responseM22688i = m22688i();
            C10874m c10874m2 = this.f48487a.f43201a;
            c10874m2.m20255f((ArrayDeque) c10874m2.f43309f, this);
            return responseM22688i;
        } catch (Throwable th2) {
            C10874m c10874m3 = this.f48487a.f43201a;
            c10874m3.m20255f((ArrayDeque) c10874m3.f43309f, this);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m22687g(boolean z9) {
        C13219d c13219d;
        synchronized (this) {
            if (!this.f48483V1) {
                throw new IllegalStateException("released");
            }
        }
        if (z9 && (c13219d = this.f48494i2) != null) {
            c13219d.f48460d.cancel();
            c13219d.f48457a.m22689k(c13219d, true, true, null);
        }
        this.f48484X = null;
    }

    /* JADX INFO: renamed from: i */
    public final Response m22688i() {
        ArrayList arrayList = new ArrayList();
        AbstractC7337t.m15788r(arrayList, this.f48487a.f43203c);
        arrayList.add(new C0946a(this.f48487a));
        arrayList.add(new C0946a(this.f48487a.f43195M));
        arrayList.add(new C12174b());
        arrayList.add(C13216a.f48444a);
        if (!this.f48489c) {
            AbstractC7337t.m15788r(arrayList, this.f48487a.f43204d);
        }
        arrayList.add(new C0947b(this.f48489c));
        C10762a c10762a = this.f48488b;
        C10852a0 c10852a0 = this.f48487a;
        try {
            try {
                Response responseM2497b = new C0952g(this, arrayList, 0, null, c10762a, c10852a0.f43214o2, c10852a0.f43215p2, c10852a0.f43216q2).m2497b(this.f48488b);
                if (this.f48493h2) {
                    AbstractC11571b.m20824d(responseM2497b);
                    throw new IOException("Canceled");
                }
                m22690m(null);
                return responseM2497b;
            } catch (IOException e2) {
                IOException iOExceptionM22690m = m22690m(e2);
                AbstractC6405j.m14276d(iOExceptionM22690m, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionM22690m;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                m22690m(null);
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0022 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001c), top: B:53:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0026 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001c), top: B:53:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    /* JADX INFO: renamed from: k */
    public final IOException m22689k(C13219d exchange, boolean z9, boolean z11, IOException iOException) {
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        AbstractC6405j.m14278f(exchange, "exchange");
        if (exchange.equals(this.f48494i2)) {
            synchronized (this) {
                z12 = false;
                if (z9) {
                    try {
                        if (this.f48485Y) {
                            if (z9) {
                                this.f48485Y = false;
                            }
                            if (z11) {
                                this.f48486Z = false;
                            }
                            z14 = this.f48485Y;
                            if (z14) {
                                z15 = false;
                            } else {
                                z15 = false;
                            }
                            if (!z14) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        } else if (z11 || !this.f48486Z) {
                            z13 = false;
                        } else {
                            if (z9) {
                                this.f48485Y = false;
                            }
                            if (z11) {
                                this.f48486Z = false;
                            }
                            z14 = this.f48485Y;
                            if (z14 || this.f48486Z) {
                                z15 = false;
                            } else {
                                z15 = true;
                            }
                            if (!z14 && !this.f48486Z && !this.f48483V1) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else {
                    if (z11) {
                    }
                    z13 = false;
                }
            }
            if (z12) {
                this.f48494i2 = null;
                C13226k c13226k = this.f48481M;
                if (c13226k != null) {
                    synchronized (c13226k) {
                        c13226k.f48509m++;
                    }
                }
            }
            if (z13) {
                return m22683c(iOException);
            }
        }
        return iOException;
    }

    /* JADX INFO: renamed from: m */
    public final IOException m22690m(IOException iOException) {
        boolean z9;
        synchronized (this) {
            z9 = false;
            if (this.f48483V1) {
                this.f48483V1 = false;
                if (!this.f48485Y && !this.f48486Z) {
                    z9 = true;
                }
            }
        }
        return z9 ? m22683c(iOException) : iOException;
    }

    /* JADX INFO: renamed from: n */
    public final Socket m22691n() {
        C13226k c13226k = this.f48481M;
        AbstractC6405j.m14275c(c13226k);
        byte[] bArr = AbstractC11571b.f44690a;
        ArrayList arrayList = c13226k.f48512p;
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            if (AbstractC6405j.m14274b(((Reference) it.next()).get(), this)) {
                break;
            }
            i11++;
        }
        if (i11 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayList.remove(i11);
        this.f48481M = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        c13226k.f48513q = System.nanoTime();
        C8818a c8818a = this.f48490d;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) c8818a.f36771d;
        C12900b c12900b = (C12900b) c8818a.f36769b;
        byte[] bArr2 = AbstractC11571b.f44690a;
        if (!c13226k.f48506j) {
            c12900b.m22386c((C3608q) c8818a.f36770c, 0L);
            return null;
        }
        c13226k.f48506j = true;
        concurrentLinkedQueue.remove(c13226k);
        if (concurrentLinkedQueue.isEmpty()) {
            c12900b.m22384a();
        }
        Socket socket = c13226k.f48500d;
        AbstractC6405j.m14275c(socket);
        return socket;
    }
}
