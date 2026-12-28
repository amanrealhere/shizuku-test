package p430rr;

import gt.C5165g;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8622e0;
import p403qr.C8606a;
import p403qr.C8635i1;
import p403qr.C8638j1;
import p403qr.C8649n0;
import p403qr.C8668t1;
import p403qr.C8674v1;
import p403qr.EnumC8614c;
import p578y9.AbstractC12580pf;
import q00.C8473c;

/* JADX INFO: renamed from: rr.n2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9066n2 extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final C9059m2 f37624j;

    /* JADX INFO: renamed from: k */
    public final AbstractC8618d f37625k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C9122v2 f37626l;

    public C9066n2(C9122v2 c9122v2, C9059m2 c9059m2, C9148z4 c9148z4) {
        this.f37626l = c9122v2;
        this.f37624j = c9059m2;
        AbstractC12580pf.m22112i(c9148z4, "resolver");
        this.f37625k = c9148z4;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: C */
    public final C8668t1 mo17698C(C8638j1 c8638j1) {
        C8983b3 c8983b3;
        Object obj;
        C5165g c5165g = AbstractC8622e0.f36351a;
        this.f37626l.f37865x.m17848d();
        if (this.f37626l.f37817G != this.f37625k) {
            return C8668t1.f36449e;
        }
        C8674v1 c8674v1 = c8638j1.f36385a;
        if (!c8674v1.m17842a()) {
            C8668t1 c8668t1 = c8674v1.f36476a;
            if (c8668t1 == null) {
                c8668t1 = C8668t1.f36449e;
            }
            m18389O(c8668t1);
            C8668t1 c8668t2 = c8674v1.f36476a;
            return c8668t2 == null ? C8668t1.f36449e : c8668t2;
        }
        if (c8674v1.f36476a != null) {
            throw new IllegalStateException("No value present.");
        }
        List list = (List) c8674v1.f36477b;
        C9063n c9063n = this.f37626l.f37834X;
        EnumC8614c enumC8614c = EnumC8614c.DEBUG;
        c9063n.mo17718v(enumC8614c, "Resolved address: {0}, config={1}", list, c8638j1.f36386b);
        C9122v2 c9122v2 = this.f37626l;
        EnumC9101s2 enumC9101s2 = c9122v2.f37837a0;
        EnumC9101s2 enumC9101s3 = EnumC9101s2.SUCCESS;
        if (enumC9101s2 != enumC9101s3) {
            c9122v2.f37834X.mo17718v(EnumC8614c.INFO, "Address resolved: {0}", list);
            this.f37626l.f37837a0 = enumC9101s3;
        }
        C8635i1 c8635i1 = c8638j1.f36387c;
        AbstractC8622e0 abstractC8622e0 = (AbstractC8622e0) c8638j1.f36386b.f36291a.get(c5165g);
        C8983b3 c8983b4 = (c8635i1 == null || (obj = c8635i1.f36384b) == null) ? null : (C8983b3) obj;
        C8668t1 c8668t3 = c8635i1 != null ? c8635i1.f36383a : null;
        C9122v2 c9122v3 = this.f37626l;
        if (c9122v3.f37841e0) {
            if (c8983b4 == null) {
                c8983b4 = c9122v3.f37839c0;
                if (c8983b4 != null) {
                    c9122v3.f37836Z.m18405P(c8983b4.m18271b());
                    this.f37626l.f37834X.mo17717u(EnumC8614c.INFO, "Received no service config, using default service config");
                } else if (c8668t3 == null) {
                    c8983b4 = C9122v2.f37807s0;
                    c9122v3.f37836Z.m18405P(null);
                } else {
                    if (!c9122v3.f37840d0) {
                        c9122v3.f37834X.mo17717u(EnumC8614c.INFO, "Fallback to error due to invalid first service config without default config");
                        C8668t1 c8668t4 = c8635i1.f36383a;
                        AbstractC12580pf.m22108e(!c8668t4.m17839f(), "the error status must not be OK");
                        this.f37626l.f37865x.execute(new RunnableC9043k0(11, this, c8668t4));
                        return c8635i1.f36383a;
                    }
                    c8983b4 = c9122v3.f37838b0;
                }
            } else if (abstractC8622e0 != null) {
                c9122v3.f37836Z.m18405P(abstractC8622e0);
                if (c8983b4.m18271b() != null) {
                    this.f37626l.f37834X.mo17717u(enumC8614c, "Method configs in service config will be discarded due to presence ofconfig-selector");
                }
            } else {
                c9122v3.f37836Z.m18405P(c8983b4.m18271b());
            }
            if (!c8983b4.equals(this.f37626l.f37838b0)) {
                this.f37626l.f37834X.mo17718v(EnumC8614c.INFO, "Service config changed{0}", c8983b4 == C9122v2.f37807s0 ? " to empty" : "");
                C9122v2 c9122v4 = this.f37626l;
                c9122v4.f37838b0 = c8983b4;
                c9122v4.f37851l0.f20989b = c8983b4.f37337d;
            }
            try {
                this.f37626l.f37840d0 = true;
            } catch (RuntimeException e2) {
                C9122v2.f37803o0.log(Level.WARNING, "[" + this.f37626l.f37846j + "] Unexpected exception from parsing service config", (Throwable) e2);
            }
            c8983b3 = c8983b4;
        } else {
            if (c8983b4 != null) {
                c9122v3.f37834X.mo17717u(EnumC8614c.INFO, "Service config from name resolver discarded by channel settings");
            }
            C9122v2 c9122v5 = this.f37626l;
            c8983b3 = c9122v5.f37839c0;
            if (c8983b3 == null) {
                c8983b3 = C9122v2.f37807s0;
            }
            if (abstractC8622e0 != null) {
                c9122v5.f37834X.mo17717u(EnumC8614c.INFO, "Config selector from name resolver discarded by channel settings");
            }
            this.f37626l.f37836Z.m18405P(c8983b3.m18271b());
        }
        C8606a c8606a = c8638j1.f36386b;
        if (this.f37624j != this.f37626l.f37819I) {
            return C8668t1.f36449e;
        }
        c8606a.getClass();
        C8473c c8473c = new C8473c(c8606a);
        if (c8606a.f36291a.containsKey(c5165g)) {
            c8473c.m17575j(0).remove(c5165g);
        }
        Map map = c8983b3.f37339f;
        if (map != null) {
            c8473c.m17587y(AbstractC8618d.f36338d, map);
            c8473c.m17573h();
        }
        C8606a c8606aM17573h = c8473c.m17573h();
        C8606a c8606a2 = C8606a.f36290b;
        if (c8674v1.f36476a == null) {
            return this.f37624j.f37591j.mo17707f(new C8649n0((List) c8674v1.f36477b, c8606aM17573h, c8983b3.f37338e));
        }
        throw new IllegalStateException("No value present.");
    }

    /* JADX INFO: renamed from: O */
    public final void m18389O(C8668t1 c8668t1) {
        Logger logger = C9122v2.f37803o0;
        Level level = Level.WARNING;
        C9122v2 c9122v2 = this.f37626l;
        logger.log(level, "[{0}] Failed to resolve name. status={1}", new Object[]{c9122v2.f37846j, c8668t1});
        C9094r2 c9094r2 = c9122v2.f37836Z;
        C9122v2 c9122v3 = c9094r2.f37708m;
        C8983b3 c8983b3 = c9122v3.f37839c0;
        if (c9094r2.f37705j.get() == C9122v2.f37808t0) {
            if (c8983b3 != null) {
                c9094r2.m18405P(c8983b3.m18271b());
                c9122v3.f37838b0 = c8983b3;
                c9122v3.f37834X.mo17717u(EnumC8614c.ERROR, "Initial Name Resolution error, using default service config");
            } else {
                c9094r2.m18405P(null);
            }
        }
        EnumC9101s2 enumC9101s2 = c9122v2.f37837a0;
        EnumC9101s2 enumC9101s3 = EnumC9101s2.ERROR;
        if (enumC9101s2 != enumC9101s3) {
            c9122v2.f37834X.mo17718v(EnumC8614c.WARNING, "Failed to resolve name: {0}", c8668t1);
            c9122v2.f37837a0 = enumC9101s3;
        }
        C9059m2 c9059m2 = c9122v2.f37819I;
        C9059m2 c9059m3 = this.f37624j;
        if (c9059m3 != c9059m2) {
            return;
        }
        c9059m3.f37591j.mo17716r(c8668t1);
    }
}
