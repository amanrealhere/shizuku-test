package p430rr;

import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import io.grpc.Metadata;
import java.util.logging.Level;
import java.util.logging.Logger;
import p403qr.AbstractC8630h;
import p403qr.C8610b;
import p403qr.C8633i;
import p403qr.C8663s;
import p403qr.C8666t;
import p403qr.C8668t1;
import p403qr.InterfaceC8636j;
import p578y9.AbstractC12580pf;
import sr.C9493k;

/* JADX INFO: renamed from: rr.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8979b {

    /* JADX INFO: renamed from: a */
    public C9025h3 f37316a;

    /* JADX INFO: renamed from: b */
    public final Object f37317b = new Object();

    /* JADX INFO: renamed from: c */
    public final C9097r5 f37318c;

    /* JADX INFO: renamed from: d */
    public final C9025h3 f37319d;

    /* JADX INFO: renamed from: e */
    public int f37320e;

    /* JADX INFO: renamed from: f */
    public boolean f37321f;

    /* JADX INFO: renamed from: g */
    public boolean f37322g;

    /* JADX INFO: renamed from: h */
    public final int f37323h;

    /* JADX INFO: renamed from: i */
    public final C9062m5 f37324i;

    /* JADX INFO: renamed from: j */
    public boolean f37325j;

    /* JADX INFO: renamed from: k */
    public InterfaceC9137y f37326k;

    /* JADX INFO: renamed from: l */
    public C8666t f37327l;

    /* JADX INFO: renamed from: m */
    public boolean f37328m;

    /* JADX INFO: renamed from: n */
    public RunnableC8972a f37329n;

    /* JADX INFO: renamed from: o */
    public volatile boolean f37330o;

    /* JADX INFO: renamed from: p */
    public boolean f37331p;

    /* JADX INFO: renamed from: q */
    public boolean f37332q;

    public AbstractC8979b(int i11, C9062m5 c9062m5, C9097r5 c9097r5, C8610b c8610b) {
        AbstractC12580pf.m22112i(c9097r5, "transportTracer");
        this.f37318c = c9097r5;
        C9025h3 c9025h3 = new C9025h3(this, i11, c9062m5, c9097r5);
        this.f37319d = c9025h3;
        this.f37316a = c9025h3;
        this.f37323h = SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
        this.f37327l = C8666t.f36445d;
        this.f37328m = false;
        this.f37324i = c9062m5;
        c8610b.getClass();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo18256a(int i11);

    /* JADX INFO: renamed from: b */
    public final void m18257b(C8668t1 c8668t1, EnumC9131x enumC9131x, Metadata metadata) {
        if (this.f37325j) {
            return;
        }
        this.f37325j = true;
        C9062m5 c9062m5 = this.f37324i;
        if (c9062m5.f37597b.compareAndSet(false, true)) {
            for (AbstractC8630h abstractC8630h : c9062m5.f37596a) {
                abstractC8630h.mo17764q(c8668t1);
            }
        }
        if (this.f37318c != null) {
            c8668t1.m17839f();
        }
        this.f37326k.mo15556g(c8668t1, enumC9131x, metadata);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo18258c(boolean z9);

    /* JADX INFO: renamed from: d */
    public final void m18259d(Metadata metadata) {
        C8633i c8633i = C8633i.f36378b;
        AbstractC12580pf.m22117n("Received headers on closed stream", !this.f37331p);
        for (AbstractC8630h abstractC8630h : this.f37324i.f37596a) {
            abstractC8630h.mo17750c(metadata);
        }
        String str = (String) metadata.m13226c(AbstractC9023h1.f37428d);
        if (str != null) {
            C8663s c8663s = (C8663s) this.f37327l.f36446a.get(str);
            InterfaceC8636j interfaceC8636j = c8663s != null ? c8663s.f36438a : null;
            if (interfaceC8636j == null) {
                ((C9493k) this).m18639n(C8668t1.f36456l.m17841h("Can't find decompressor for ".concat(str)).m17837a());
                return;
            } else if (interfaceC8636j != c8633i) {
                C9025h3 c9025h3 = this.f37316a;
                c9025h3.getClass();
                AbstractC12580pf.m22117n("Already set full stream decompressor", true);
                c9025h3.f37457e = interfaceC8636j;
            }
        }
        this.f37326k.mo15553b(metadata);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m18260e() {
        boolean z9;
        synchronized (this.f37317b) {
            try {
                z9 = this.f37321f && this.f37320e < this.f37323h && !this.f37322g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: f */
    public final void m18261f() {
        boolean zM18260e;
        synchronized (this.f37317b) {
            try {
                zM18260e = m18260e();
                if (!zM18260e) {
                    Logger logger = AbstractC9000e.f37382a;
                    Level level = Level.FINEST;
                    if (logger.isLoggable(level)) {
                        logger.log(level, "Stream not ready so skip notifying listener.\ndetails: allocated/deallocated:{0}/{3}, sent queued: {1}, ready thresh: {2}", new Object[]{Boolean.valueOf(this.f37321f), Integer.valueOf(this.f37320e), Integer.valueOf(this.f37323h), Boolean.valueOf(this.f37322g)});
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zM18260e) {
            this.f37326k.mo15554d();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m18262g(C8668t1 c8668t1, EnumC9131x enumC9131x, boolean z9, Metadata metadata) {
        AbstractC12580pf.m22112i(c8668t1, IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS);
        if (!this.f37331p || z9) {
            this.f37331p = true;
            this.f37332q = c8668t1.m17839f();
            synchronized (this.f37317b) {
                this.f37322g = true;
            }
            if (this.f37328m) {
                this.f37329n = null;
                m18257b(c8668t1, enumC9131x, metadata);
                return;
            }
            this.f37329n = new RunnableC8972a(this, c8668t1, enumC9131x, metadata, 0);
            if (z9) {
                this.f37316a.close();
                return;
            }
            C9025h3 c9025h3 = this.f37316a;
            if (c9025h3.isClosed()) {
                return;
            }
            if (c9025h3.f37450X.f37364c == 0) {
                c9025h3.close();
            } else {
                c9025h3.f37460i2 = true;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m18263h(C8668t1 c8668t1, boolean z9, Metadata metadata) {
        m18262g(c8668t1, EnumC9131x.PROCESSED, z9, metadata);
    }
}
