package p430rr;

import androidx.fragment.app.C0468m0;
import aq.C0726b0;
import bw.C1219i;
import com.google.common.util.concurrent.EnumC1736k;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import ec.C4223b;
import io.grpc.Metadata;
import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import p107e.C4091a;
import p306m8.C7238b;
import p316n5.C7480a;
import p403qr.AbstractC8608a1;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8630h;
import p403qr.C8610b;
import p403qr.C8633i;
import p403qr.C8639k;
import p403qr.C8657q;
import p403qr.C8660r;
import p403qr.C8666t;
import p403qr.C8668t1;
import p403qr.EnumC8623e1;
import p403qr.InterfaceC8620d1;
import p509vt.AbstractC10805b;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C9119v extends AbstractC8618d {

    /* JADX INFO: renamed from: x */
    public static final Logger f37763x = Logger.getLogger(C9119v.class.getName());

    /* JADX INFO: renamed from: y */
    public static final double f37764y;

    /* JADX INFO: renamed from: j */
    public final C7480a f37765j;

    /* JADX INFO: renamed from: k */
    public final Executor f37766k;

    /* JADX INFO: renamed from: l */
    public final boolean f37767l;

    /* JADX INFO: renamed from: m */
    public final C0726b0 f37768m;

    /* JADX INFO: renamed from: n */
    public final C8657q f37769n;

    /* JADX INFO: renamed from: o */
    public RunnableC9091r f37770o;

    /* JADX INFO: renamed from: p */
    public final boolean f37771p;

    /* JADX INFO: renamed from: q */
    public C8610b f37772q;

    /* JADX INFO: renamed from: r */
    public InterfaceC9125w f37773r;

    /* JADX INFO: renamed from: s */
    public boolean f37774s;

    /* JADX INFO: renamed from: t */
    public boolean f37775t;

    /* JADX INFO: renamed from: u */
    public final C4091a f37776u;

    /* JADX INFO: renamed from: v */
    public final ScheduledExecutorService f37777v;

    /* JADX INFO: renamed from: w */
    public C8666t f37778w = C8666t.f36445d;

    static {
        "gzip".getBytes(Charset.forName("US-ASCII"));
        f37764y = TimeUnit.SECONDS.toNanos(1L) * 1.0d;
    }

    public C9119v(C7480a c7480a, Executor executor, C8610b c8610b, C4091a c4091a, ScheduledExecutorService scheduledExecutorService, C0726b0 c0726b0) {
        C8639k c8639k = C8639k.f36388b;
        this.f37765j = c7480a;
        String str = c7480a.f31295b;
        System.identityHashCode(this);
        AbstractC10805b.f43109a.getClass();
        if (executor == EnumC1736k.INSTANCE) {
            this.f37766k = new ExecutorC8985b5();
            this.f37767l = true;
        } else {
            this.f37766k = new ExecutorC9006e5(executor);
            this.f37767l = false;
        }
        this.f37768m = c0726b0;
        this.f37769n = C8657q.m17821b();
        EnumC8623e1 enumC8623e1 = (EnumC8623e1) c7480a.f31297d;
        this.f37771p = enumC8623e1 == EnumC8623e1.UNARY || enumC8623e1 == EnumC8623e1.SERVER_STREAMING;
        this.f37772q = c8610b;
        this.f37776u = c4091a;
        this.f37777v = scheduledExecutorService;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: F */
    public final void mo12612F(int i11) {
        AbstractC10805b.m20142c();
        try {
            AbstractC10805b.m20140a();
            AbstractC12580pf.m22117n("Not started", this.f37773r != null);
            AbstractC12580pf.m22108e(i11 >= 0, "Number requested must be non-negative");
            this.f37773r.mo18302a(i11);
            AbstractC10805b.f43109a.getClass();
        } catch (Throwable th2) {
            try {
                AbstractC10805b.f43109a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: H */
    public final void mo12613H(Object obj) {
        AbstractC10805b.m20142c();
        try {
            AbstractC10805b.m20140a();
            m18416P(obj);
            AbstractC10805b.f43109a.getClass();
        } catch (Throwable th2) {
            try {
                AbstractC10805b.f43109a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: K */
    public final void mo12322K(AbstractC8618d abstractC8618d, Metadata metadata) {
        AbstractC10805b.m20142c();
        try {
            AbstractC10805b.m20140a();
            m18417Q(abstractC8618d, metadata);
            AbstractC10805b.f43109a.getClass();
        } catch (Throwable th2) {
            try {
                AbstractC10805b.f43109a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m18415O(String str, Throwable th2) {
        if (str == null && th2 == null) {
            th2 = new CancellationException("Cancelled without a message or cause");
            f37763x.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", th2);
        }
        if (this.f37774s) {
            return;
        }
        this.f37774s = true;
        try {
            if (this.f37773r != null) {
                C8668t1 c8668t1 = C8668t1.f36450f;
                C8668t1 c8668t1M17841h = str != null ? c8668t1.m17841h(str) : c8668t1.m17841h("Call cancelled without message");
                if (th2 != null) {
                    c8668t1M17841h = c8668t1M17841h.m17840g(th2);
                }
                this.f37773r.mo18275g(c8668t1M17841h);
            }
        } finally {
            RunnableC9091r runnableC9091r = this.f37770o;
            if (runnableC9091r != null) {
                runnableC9091r.m18402b();
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m18416P(Object obj) {
        AbstractC12580pf.m22117n("Not started", this.f37773r != null);
        AbstractC12580pf.m22117n("call was cancelled", !this.f37774s);
        AbstractC12580pf.m22117n("call was half-closed", !this.f37775t);
        try {
            InterfaceC9125w interfaceC9125w = this.f37773r;
            if (interfaceC9125w instanceof C9038j2) {
                ((C9038j2) interfaceC9125w).m18368v(obj);
            } else {
                interfaceC9125w.mo18304d(((InterfaceC8620d1) this.f37765j.f31299f).mo12326b(obj));
            }
            if (this.f37771p) {
                return;
            }
            this.f37773r.flush();
        } catch (Error e2) {
            this.f37773r.mo18275g(C8668t1.f36450f.m17841h("Client sendMessage() failed with Error"));
            throw e2;
        } catch (RuntimeException e11) {
            this.f37773r.mo18275g(C8668t1.f36450f.m17840g(e11).m17841h("Failed to stream message"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0081  */
    /* JADX WARN: Code duplicated, block: B:65:0x018d  */
    /* JADX INFO: renamed from: Q */
    public final void m18417Q(AbstractC8618d abstractC8618d, Metadata metadata) {
        boolean z9;
        InterfaceC9125w c9038j2;
        ScheduledExecutorService scheduledExecutorService;
        C8610b c8610b;
        C8633i c8633i = C8633i.f36378b;
        AbstractC12580pf.m22117n("Already started", this.f37773r == null);
        AbstractC12580pf.m22117n("call was cancelled", !this.f37774s);
        AbstractC12580pf.m22112i(abstractC8618d, "observer");
        AbstractC12580pf.m22112i(metadata, Contract.HEADERS);
        this.f37769n.getClass();
        C8610b c8610b2 = this.f37772q;
        C4223b c4223b = C9146z2.f37995g;
        C9146z2 c9146z2 = (C9146z2) c8610b2.m17684a(c4223b);
        if (c9146z2 != null) {
            Integer num = c9146z2.f37999d;
            Integer num2 = c9146z2.f37998c;
            Long l11 = c9146z2.f37996a;
            if (l11 != null) {
                C8660r c8660rM17824a = C8660r.m17824a(l11.longValue(), TimeUnit.NANOSECONDS);
                C8660r c8660r = this.f37772q.f36305a;
                if (c8660r == null) {
                    this.f37772q = this.f37772q.m17686d(c8660rM17824a);
                } else {
                    C8633i c8633i2 = c8660rM17824a.f36431a;
                    if (c8633i2 != c8660r.f36431a) {
                        throw new AssertionError("Tickers (" + c8633i2 + " and " + c8660r.f36431a + ") don't match. Custom Ticker should only be used in tests!");
                    }
                    if (Long.compare(c8660rM17824a.f36432b, c8660r.f36432b) < 0) {
                        this.f37772q = this.f37772q.m17686d(c8660rM17824a);
                    }
                }
            }
            Boolean bool = c9146z2.f37997b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    C8610b c8610b3 = this.f37772q;
                    c8610b3.getClass();
                    C1219i c1219iM17683c = C8610b.m17683c(c8610b3);
                    c1219iM17683c.f5122e = Boolean.TRUE;
                    c8610b = new C8610b(c1219iM17683c);
                } else {
                    C8610b c8610b4 = this.f37772q;
                    c8610b4.getClass();
                    C1219i c1219iM17683c2 = C8610b.m17683c(c8610b4);
                    c1219iM17683c2.f5122e = Boolean.FALSE;
                    c8610b = new C8610b(c1219iM17683c2);
                }
                this.f37772q = c8610b;
            }
            if (num2 != null) {
                C8610b c8610b5 = this.f37772q;
                Integer num3 = c8610b5.f36310f;
                if (num3 != null) {
                    int iMin = Math.min(num3.intValue(), num2.intValue());
                    AbstractC12580pf.m22105b(iMin, "invalid maxsize %s", iMin >= 0);
                    C1219i c1219iM17683c3 = C8610b.m17683c(c8610b5);
                    c1219iM17683c3.f5124s = Integer.valueOf(iMin);
                    this.f37772q = new C8610b(c1219iM17683c3);
                } else {
                    int iIntValue = num2.intValue();
                    AbstractC12580pf.m22105b(iIntValue, "invalid maxsize %s", iIntValue >= 0);
                    C1219i c1219iM17683c4 = C8610b.m17683c(c8610b5);
                    c1219iM17683c4.f5124s = num2;
                    this.f37772q = new C8610b(c1219iM17683c4);
                }
            }
            if (num != null) {
                C8610b c8610b6 = this.f37772q;
                Integer num4 = c8610b6.f36311g;
                if (num4 != null) {
                    int iMin2 = Math.min(num4.intValue(), num.intValue());
                    AbstractC12580pf.m22105b(iMin2, "invalid maxsize %s", iMin2 >= 0);
                    C1219i c1219iM17683c5 = C8610b.m17683c(c8610b6);
                    c1219iM17683c5.f5117H = Integer.valueOf(iMin2);
                    this.f37772q = new C8610b(c1219iM17683c5);
                } else {
                    int iIntValue2 = num.intValue();
                    AbstractC12580pf.m22105b(iIntValue2, "invalid maxsize %s", iIntValue2 >= 0);
                    C1219i c1219iM17683c6 = C8610b.m17683c(c8610b6);
                    c1219iM17683c6.f5117H = num;
                    this.f37772q = new C8610b(c1219iM17683c6);
                }
            }
        }
        this.f37772q.getClass();
        C8666t c8666t = this.f37778w;
        metadata.m13224a(AbstractC9023h1.f37432h);
        metadata.m13224a(AbstractC9023h1.f37428d);
        AbstractC8608a1 abstractC8608a1 = AbstractC9023h1.f37429e;
        metadata.m13224a(abstractC8608a1);
        byte[] bArr = c8666t.f36447b;
        if (bArr.length != 0) {
            metadata.m13231h(abstractC8608a1, bArr);
        }
        metadata.m13224a(AbstractC9023h1.f37430f);
        metadata.m13224a(AbstractC9023h1.f37431g);
        C8660r c8660r2 = this.f37772q.f36305a;
        this.f37769n.getClass();
        if (c8660r2 == null) {
            c8660r2 = null;
        }
        if (c8660r2 != null) {
            this.f37769n.getClass();
            z9 = c8660r2.equals(null);
        }
        RunnableC9091r runnableC9091r = new RunnableC9091r(this, c8660r2, z9);
        this.f37770o = runnableC9091r;
        if (c8660r2 == null || runnableC9091r.f37695c > 0) {
            C4091a c4091a = this.f37776u;
            C7480a c7480a = this.f37765j;
            C8610b c8610b7 = this.f37772q;
            C8657q c8657q = this.f37769n;
            C9122v2 c9122v2 = (C9122v2) c4091a.f20988a;
            if (c9122v2.f37845i0) {
                C9146z2 c9146z3 = (C9146z2) c8610b7.m17684a(c4223b);
                c9038j2 = new C9038j2(c4091a, c7480a, metadata, c8610b7, c9146z3 == null ? null : c9146z3.f38000e, c9146z3 != null ? c9146z3.f38001f : null, c8657q);
            } else {
                AbstractC8630h[] abstractC8630hArrM18316c = AbstractC9023h1.m18316c(c8610b7, metadata, 0, false, false);
                C8657q c8657qM17822a = c8657q.m17822a();
                try {
                    c9038j2 = c9122v2.f37824N.mo18375c(c7480a, metadata, c8610b7, abstractC8630hArrM18316c);
                    c8657q.m17823c(c8657qM17822a);
                } catch (Throwable th2) {
                    c8657q.m17823c(c8657qM17822a);
                    throw th2;
                }
            }
            this.f37773r = c9038j2;
        } else {
            AbstractC8630h[] abstractC8630hArrM18316c2 = AbstractC9023h1.m18316c(this.f37772q, metadata, 0, false, false);
            String str = z9 ? "Context" : "CallOptions";
            Long l12 = (Long) this.f37772q.m17684a(AbstractC8630h.f36366a);
            double d11 = this.f37770o.f37695c;
            double d12 = f37764y;
            this.f37773r = new C9132x0(C8668t1.f36452h.m17841h(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", str, Double.valueOf(d11 / d12), Double.valueOf(l12 == null ? 0.0d : l12.longValue() / d12))), EnumC9131x.PROCESSED, abstractC8630hArrM18316c2);
        }
        if (this.f37767l) {
            this.f37773r.mo18305e();
        }
        this.f37772q.getClass();
        Integer num5 = this.f37772q.f36310f;
        if (num5 != null) {
            this.f37773r.mo18277i(num5.intValue());
        }
        Integer num6 = this.f37772q.f36311g;
        if (num6 != null) {
            this.f37773r.mo18274f(num6.intValue());
        }
        if (c8660r2 != null) {
            this.f37773r.mo18278j(c8660r2);
        }
        this.f37773r.mo18303b(c8633i);
        this.f37773r.mo18281m(this.f37778w);
        C0726b0 c0726b0 = this.f37768m;
        ((InterfaceC9010f2) c0726b0.f3520c).mo17193i();
        ((InterfaceC9083p5) c0726b0.f3519b).mo18358c();
        this.f37773r.mo18279k(new C7238b(this, abstractC8618d));
        RunnableC9091r runnableC9091r2 = this.f37770o;
        if (runnableC9091r2.f37697e) {
            return;
        }
        if (runnableC9091r2.f37694b && !runnableC9091r2.f37693a && (scheduledExecutorService = runnableC9091r2.f37698f.f37777v) != null) {
            runnableC9091r2.f37696d = scheduledExecutorService.schedule(new RunnableC9003e2(runnableC9091r2), runnableC9091r2.f37695c, TimeUnit.NANOSECONDS);
        }
        C8657q c8657q2 = runnableC9091r2.f37698f.f37769n;
        EnumC1736k enumC1736k = EnumC1736k.INSTANCE;
        c8657q2.getClass();
        Logger logger = C8657q.f36422c;
        if (enumC1736k == null) {
            throw new NullPointerException("executor");
        }
        if (runnableC9091r2.f37697e) {
            runnableC9091r2.m18402b();
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: h */
    public final void mo12614h(String str, Throwable th2) {
        AbstractC10805b.m20142c();
        try {
            AbstractC10805b.m20140a();
            m18415O(str, th2);
            AbstractC10805b.f43109a.getClass();
        } catch (Throwable th3) {
            try {
                AbstractC10805b.f43109a.getClass();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: q */
    public final void mo12615q() {
        AbstractC10805b.m20142c();
        try {
            AbstractC10805b.m20140a();
            AbstractC12580pf.m22117n("Not started", this.f37773r != null);
            AbstractC12580pf.m22117n("call was cancelled", !this.f37774s);
            AbstractC12580pf.m22117n("call already half-closed", !this.f37775t);
            this.f37775t = true;
            this.f37773r.mo18276h();
            AbstractC10805b.f43109a.getClass();
        } catch (Throwable th2) {
            try {
                AbstractC10805b.f43109a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f37765j, "method");
        return c0468m0M22073b.toString();
    }
}
