package p594yr;

import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import p403qr.C8648n;
import p403qr.EnumC8614c;
import p578y9.AbstractC12580pf;
import t00.C9699a;

/* JADX INFO: renamed from: yr.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C12861l {

    /* JADX INFO: renamed from: a */
    public C12866q f47589a;

    /* JADX INFO: renamed from: d */
    public Long f47592d;

    /* JADX INFO: renamed from: e */
    public int f47593e;

    /* JADX INFO: renamed from: b */
    public volatile C9699a f47590b = new C9699a((byte) 0, 23);

    /* JADX INFO: renamed from: c */
    public C9699a f47591c = new C9699a((byte) 0, 23);

    /* JADX INFO: renamed from: f */
    public final HashSet f47594f = new HashSet();

    public C12861l(C12866q c12866q) {
        this.f47589a = c12866q;
    }

    /* JADX INFO: renamed from: a */
    public final void m22357a(C12870u c12870u) {
        if (m22360d() && !c12870u.f47624l) {
            c12870u.m22363P();
        } else if (!m22360d() && c12870u.f47624l) {
            c12870u.f47624l = false;
            C8648n c8648n = c12870u.f47625m;
            if (c8648n != null) {
                c12870u.f47626n.mo17819a(c8648n);
                c12870u.f47627o.mo17718v(EnumC8614c.INFO, "Subchannel unejected: {0}", c12870u);
            }
        }
        c12870u.f47623k = this;
        this.f47594f.add(c12870u);
    }

    /* JADX INFO: renamed from: b */
    public final void m22358b(long j11) {
        this.f47592d = Long.valueOf(j11);
        this.f47593e++;
        Iterator it = this.f47594f.iterator();
        while (it.hasNext()) {
            ((C12870u) it.next()).m22363P();
        }
    }

    /* JADX INFO: renamed from: c */
    public final long m22359c() {
        return ((AtomicLong) this.f47591c.f40027c).get() + ((AtomicLong) this.f47591c.f40026b).get();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m22360d() {
        return this.f47592d != null;
    }

    /* JADX INFO: renamed from: e */
    public final void m22361e() {
        AbstractC12580pf.m22117n("not currently ejected", this.f47592d != null);
        this.f47592d = null;
        for (C12870u c12870u : this.f47594f) {
            c12870u.f47624l = false;
            C8648n c8648n = c12870u.f47625m;
            if (c8648n != null) {
                c12870u.f47626n.mo17819a(c8648n);
                c12870u.f47627o.mo17718v(EnumC8614c.INFO, "Subchannel unejected: {0}", c12870u);
            }
        }
    }

    public final String toString() {
        return "EndpointTracker{subchannels=" + this.f47594f + '}';
    }
}
