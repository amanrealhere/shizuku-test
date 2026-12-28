package p508vs;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5795l0;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SocketChannel;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.C0873b1;
import p021ay.C0928u;
import p334o2.C7774e;
import p522w9.AbstractC11229oe;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11355va;
import ru.EnumC9174a;
import su.AbstractC9529c;
import us.C10404d;
import us.C10417q;
import us.EnumC10415o;

/* JADX INFO: renamed from: vs.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C10800o extends C10417q implements InterfaceC10798m, InterfaceC10787b, InterfaceC10786a, InterfaceC10788c, CoroutineScope {

    /* JADX INFO: renamed from: H */
    public final AtomicReference f43097H;

    /* JADX INFO: renamed from: L */
    public final AtomicReference f43098L;

    /* JADX INFO: renamed from: M */
    public final C0873b1 f43099M;

    /* JADX INFO: renamed from: Q */
    public final SocketChannel f43100Q;

    /* JADX INFO: renamed from: e */
    public final C10404d f43101e;

    /* JADX INFO: renamed from: f */
    public final C10803r f43102f;

    /* JADX INFO: renamed from: s */
    public final AtomicBoolean f43103s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10800o(SocketChannel socketChannel, C10404d selector, C10803r c10803r) {
        super(socketChannel);
        AbstractC6405j.m14278f(selector, "selector");
        this.f43101e = selector;
        this.f43102f = c10803r;
        this.f43103s = new AtomicBoolean();
        this.f43097H = new AtomicReference();
        this.f43098L = new AtomicReference();
        this.f43099M = AbstractC0878d0.m2362d();
        this.f43100Q = socketChannel;
        if (socketChannel.isBlocking()) {
            throw new IllegalArgumentException("Channel need to be configured as non-blocking.");
        }
    }

    @Override // us.C10417q, us.InterfaceC10416p
    /* JADX INFO: renamed from: B */
    public final SelectableChannel mo19676B() {
        return this.f43100Q;
    }

    @Override // p508vs.InterfaceC10788c
    /* JADX INFO: renamed from: a */
    public final C5795l0 mo20135a(C5743c0 c5743c0) {
        return (C5795l0) m20137r("writing", c5743c0, this.f43097H, new C10797l(this, c5743c0, 1));
    }

    @Override // us.C10417q, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f43103s.compareAndSet(false, true)) {
            C5795l0 c5795l0 = (C5795l0) this.f43097H.get();
            if (c5795l0 != null) {
                AbstractC11355va.m20601a(c5795l0.f26206b);
            }
            C5795l0 c5795l1 = (C5795l0) this.f43098L.get();
            if (c5795l1 != null) {
                c5795l1.mo2419e(null);
            }
            m20138t();
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f43099M;
    }

    @Override // us.C10417q, p021ay.InterfaceC0905m0
    public final void dispose() {
        close();
    }

    @Override // p508vs.InterfaceC10786a
    /* JADX INFO: renamed from: h */
    public final C5795l0 mo20134h(C5743c0 c5743c0) {
        return (C5795l0) m20137r("reading", c5743c0, this.f43098L, new C10797l(this, c5743c0, 0));
    }

    /* JADX INFO: renamed from: r */
    public final Job m20137r(String str, C5743c0 c5743c0, AtomicReference atomicReference, Function0 function0) throws ClosedChannelException {
        AtomicBoolean atomicBoolean = this.f43103s;
        if (atomicBoolean.get()) {
            ClosedChannelException closedChannelException = new ClosedChannelException();
            c5743c0.mo13305b(closedChannelException);
            throw closedChannelException;
        }
        Job job = (Job) function0.invoke();
        if (!atomicReference.compareAndSet(null, job)) {
            IllegalStateException illegalStateException = new IllegalStateException(str.concat(" channel has already been set"));
            job.mo2419e(null);
            throw illegalStateException;
        }
        if (!atomicBoolean.get()) {
            c5743c0.m13314h(job);
            job.mo2405J(new C7774e(6, this));
            return job;
        }
        ClosedChannelException closedChannelException2 = new ClosedChannelException();
        job.mo2419e(null);
        c5743c0.mo13305b(closedChannelException2);
        throw closedChannelException2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX INFO: renamed from: t */
    public final void m20138t() {
        Throwable cause;
        Throwable cause2;
        CancellationException cancellationExceptionMo2432t;
        CancellationException cancellationExceptionMo2432t2;
        if (this.f43103s.get()) {
            AtomicReference atomicReference = this.f43097H;
            Job job = (Job) atomicReference.get();
            if (job == null || job.mo2411T()) {
                AtomicReference atomicReference2 = this.f43098L;
                Job job2 = (Job) atomicReference2.get();
                if (job2 == null || job2.mo2411T()) {
                    Job job3 = (Job) atomicReference.get();
                    Throwable th2 = null;
                    if (job3 == null) {
                        cause = null;
                    } else {
                        if (!job3.isCancelled()) {
                            job3 = null;
                        }
                        if (job3 == null || (cancellationExceptionMo2432t2 = job3.mo2432t()) == null) {
                            cause = null;
                        } else {
                            cause = cancellationExceptionMo2432t2.getCause();
                        }
                    }
                    Job job4 = (Job) atomicReference2.get();
                    if (job4 == null) {
                        cause2 = null;
                    } else {
                        if (!job4.isCancelled()) {
                            job4 = null;
                        }
                        if (job4 == null || (cancellationExceptionMo2432t = job4.mo2432t()) == null) {
                            cause2 = null;
                        } else {
                            cause2 = cancellationExceptionMo2432t.getCause();
                        }
                    }
                    C10404d c10404d = this.f43101e;
                    try {
                        this.f43100Q.close();
                        super.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                    c10404d.m19658x(this);
                    if (cause == null) {
                        cause = cause2;
                    } else if (cause2 != null && cause != cause2) {
                        AbstractC11229oe.m20518a(cause, cause2);
                    }
                    if (cause != null) {
                        if (th2 != null && cause != th2) {
                            AbstractC11229oe.m20518a(cause, th2);
                        }
                        th2 = cause;
                    }
                    C0873b1 c0873b1 = this.f43099M;
                    if (th2 == null) {
                        c0873b1.m2335q0();
                    } else {
                        c0873b1.getClass();
                        c0873b1.m2418d0(new C0928u(th2, false));
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: x */
    public final Object m20139x(InetSocketAddress inetSocketAddress, AbstractC9529c abstractC9529c) throws IOException {
        C10799n c10799n;
        InetAddress address;
        InetAddress address2;
        InetAddress address3;
        if (abstractC9529c instanceof C10799n) {
            c10799n = (C10799n) abstractC9529c;
            int i11 = c10799n.f43093H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10799n.f43093H = i11 - Integer.MIN_VALUE;
            } else {
                c10799n = new C10799n(this, abstractC9529c);
            }
        } else {
            c10799n = new C10799n(this, abstractC9529c);
        }
        Object obj = c10799n.f43095f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10799n.f43093H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (this.f43100Q.connect(inetSocketAddress)) {
                return this;
            }
            EnumC10415o enumC10415o = EnumC10415o.CONNECT;
            m19678l(enumC10415o, true);
            c10799n.f43094e = this;
            c10799n.f43093H = 1;
            if (this.f43101e.m19654J(this, enumC10415o, c10799n) != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 != 1 && i12 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = c10799n.f43094e;
        AbstractC11267qe.m20542b(obj);
        while (true) {
            SocketChannel socketChannel = this.f43100Q;
            if (socketChannel.finishConnect()) {
                boolean z9 = AbstractC10796k.f43089a;
                SocketAddress localAddress = z9 ? socketChannel.getLocalAddress() : socketChannel.socket().getLocalSocketAddress();
                SocketAddress remoteAddress = z9 ? socketChannel.getRemoteAddress() : socketChannel.socket().getRemoteSocketAddress();
                if (localAddress == null || remoteAddress == null) {
                    break;
                }
                InetSocketAddress inetSocketAddress2 = localAddress instanceof InetSocketAddress ? (InetSocketAddress) localAddress : null;
                InetSocketAddress inetSocketAddress3 = remoteAddress instanceof InetSocketAddress ? (InetSocketAddress) remoteAddress : null;
                String hostAddress = (inetSocketAddress2 == null || (address3 = inetSocketAddress2.getAddress()) == null) ? null : address3.getHostAddress();
                if (hostAddress == null) {
                    hostAddress = "";
                }
                String hostAddress2 = (inetSocketAddress3 == null || (address2 = inetSocketAddress3.getAddress()) == null) ? null : address2.getHostAddress();
                String str = hostAddress2 != null ? hostAddress2 : "";
                boolean zIsAnyLocalAddress = (inetSocketAddress3 == null || (address = inetSocketAddress3.getAddress()) == null) ? false : address.isAnyLocalAddress();
                if (!AbstractC6405j.m14274b(inetSocketAddress2 != null ? Integer.valueOf(inetSocketAddress2.getPort()) : null, inetSocketAddress3 != null ? Integer.valueOf(inetSocketAddress3.getPort()) : null) || (!zIsAnyLocalAddress && !hostAddress.equals(str))) {
                    this.m19678l(EnumC10415o.CONNECT, false);
                    return this;
                }
                if (z9) {
                    socketChannel.close();
                } else {
                    socketChannel.socket().close();
                }
            } else {
                EnumC10415o enumC10415o2 = EnumC10415o.CONNECT;
                this.m19678l(enumC10415o2, true);
                C10404d c10404d = this.f43101e;
                c10799n.f43094e = this;
                c10799n.f43093H = 2;
                if (c10404d.m19654J(this, enumC10415o2, c10799n) == enumC9174a) {
                    return enumC9174a;
                }
            }
        }
        throw new IllegalStateException("localAddress and remoteAddress should not be null.");
    }
}
