package p430rr;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import g10.C5020e;
import io.grpc.Metadata;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import p040c0.C1308v0;
import p227iz.C5906g;
import p321nd.C7539a;
import p359ow.C8055d;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p403qr.C8660r;
import p403qr.C8666t;
import p403qr.C8668t1;
import p403qr.C8676w0;
import p509vt.AbstractC10805b;
import p578y9.AbstractC12580pf;
import sr.C9493k;
import sr.C9494l;
import sr.C9506x;

/* JADX INFO: renamed from: rr.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8986c extends AbstractC9000e implements InterfaceC9125w {

    /* JADX INFO: renamed from: h */
    public static final Logger f37348h = Logger.getLogger(AbstractC8986c.class.getName());

    /* JADX INFO: renamed from: b */
    public final C9097r5 f37349b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8995d1 f37350c;

    /* JADX INFO: renamed from: d */
    public final boolean f37351d;

    /* JADX INFO: renamed from: e */
    public final boolean f37352e;

    /* JADX INFO: renamed from: f */
    public Metadata f37353f;

    /* JADX INFO: renamed from: g */
    public volatile boolean f37354g;

    public AbstractC8986c(C7539a c7539a, C9062m5 c9062m5, C9097r5 c9097r5, Metadata metadata, C8610b c8610b, boolean z9) {
        AbstractC12580pf.m22112i(metadata, Contract.HEADERS);
        AbstractC12580pf.m22112i(c9097r5, "transportTracer");
        this.f37349b = c9097r5;
        this.f37351d = !Boolean.TRUE.equals(c8610b.m17684a(AbstractC9023h1.f37438n));
        this.f37352e = z9;
        if (z9) {
            this.f37350c = new C5020e(this, metadata, c9062m5);
        } else {
            this.f37350c = new C9039j3(this, c7539a, c9062m5);
            this.f37353f = metadata;
        }
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: c */
    public final boolean mo18273c() {
        return ((C9494l) this).f39020m.m18260e() && !this.f37354g;
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: f */
    public final void mo18274f(int i11) {
        this.f37350c.mo12451f(i11);
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: g */
    public final void mo18275g(C8668t1 c8668t1) {
        AbstractC12580pf.m22108e(!c8668t1.m17839f(), "Should not cancel with OK status");
        this.f37354g = true;
        C8055d c8055d = ((C9494l) this).f39021n;
        c8055d.getClass();
        AbstractC10805b.m20142c();
        try {
            synchronized (((C9494l) c8055d.f34114a).f39020m.f39012x) {
                ((C9494l) c8055d.f34114a).f39020m.m18638m(c8668t1, true, null);
            }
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

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: h */
    public final void mo18276h() {
        C9494l c9494l = (C9494l) this;
        if (c9494l.f39020m.f37330o) {
            return;
        }
        c9494l.f39020m.f37330o = true;
        this.f37350c.close();
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: i */
    public final void mo18277i(int i11) {
        ((C9494l) this).f39020m.f37316a.f37454b = i11;
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: j */
    public final void mo18278j(C8660r c8660r) {
        Metadata metadata = this.f37353f;
        C8676w0 c8676w0 = AbstractC9023h1.f37427c;
        metadata.m13224a(c8676w0);
        Metadata metadata2 = this.f37353f;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        metadata2.m13231h(c8676w0, Long.valueOf(c8660r.m17826c()));
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: k */
    public final void mo18279k(InterfaceC9137y interfaceC9137y) {
        C9494l c9494l = (C9494l) this;
        C9493k c9493k = c9494l.f39020m;
        AbstractC12580pf.m22117n("Already called setListener", c9493k.f37326k == null);
        AbstractC12580pf.m22112i(interfaceC9137y, "listener");
        c9493k.f37326k = interfaceC9137y;
        if (this.f37352e) {
            return;
        }
        c9494l.f39021n.m17131Q(this.f37353f, null);
        this.f37353f = null;
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: l */
    public final void mo18280l(C1308v0 c1308v0) {
        c1308v0.m3029b(((C9494l) this).f39022o.f36291a.get(AbstractC8618d.f36335a), "remote_addr");
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: m */
    public final void mo18281m(C8666t c8666t) {
        C9493k c9493k = ((C9494l) this).f39020m;
        AbstractC12580pf.m22117n("Already called start", c9493k.f37326k == null);
        AbstractC12580pf.m22112i(c8666t, "decompressorRegistry");
        c9493k.f37327l = c8666t;
    }

    /* JADX INFO: renamed from: n */
    public final void m18282n(C9506x c9506x, boolean z9, boolean z11, int i11) {
        C5906g c5906g;
        AbstractC12580pf.m22108e(c9506x != null || z9, "null frame before EOS");
        C8055d c8055d = ((C9494l) this).f39021n;
        c8055d.getClass();
        AbstractC10805b.m20142c();
        try {
            if (c9506x == null) {
                c5906g = C9494l.f39015q;
            } else {
                c5906g = c9506x.f39096a;
                int i12 = (int) c5906g.f26512b;
                if (i12 > 0) {
                    C9493k c9493k = ((C9494l) c8055d.f34114a).f39020m;
                    synchronized (c9493k.f37317b) {
                        c9493k.f37320e += i12;
                    }
                }
            }
            synchronized (((C9494l) c8055d.f34114a).f39020m.f39012x) {
                C9493k.m18637l(((C9494l) c8055d.f34114a).f39020m, c5906g, z9, z11);
                C9097r5 c9097r5 = ((C9494l) c8055d.f34114a).f37349b;
                if (i11 == 0) {
                    c9097r5.getClass();
                } else {
                    c9097r5.getClass();
                    c9097r5.f37714a.mo18358c();
                }
            }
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
}
