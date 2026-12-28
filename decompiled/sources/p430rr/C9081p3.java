package p430rr;

import java.util.logging.Level;
import p180h0.C5201a;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8652o0;
import p403qr.C8643l0;
import p403qr.C8646m0;
import p403qr.C8648n;
import p403qr.C8668t1;
import p403qr.EnumC8645m;
import p403qr.InterfaceC8655p0;
import p578y9.AbstractC12580pf;
import p594yr.C12857h;
import p594yr.C12870u;

/* JADX INFO: renamed from: rr.p3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9081p3 implements InterfaceC8655p0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37659a;

    /* JADX INFO: renamed from: b */
    public Object f37660b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f37661c;

    public /* synthetic */ C9081p3(int i11, Object obj, Object obj2) {
        this.f37659a = i11;
        this.f37661c = obj;
        this.f37660b = obj2;
    }

    @Override // p403qr.InterfaceC8655p0
    /* JADX INFO: renamed from: a */
    public final void mo17819a(C8648n c8648n) {
        AbstractC8652o0 c9141y3;
        switch (this.f37659a) {
            case 0:
                C9123v3 c9123v3 = (C9123v3) this.f37661c;
                C5201a c5201a = c9123v3.f37873m;
                if (c9123v3.f37879s) {
                    C9123v3.f37868x.log(Level.WARNING, "Ignoring health status {0} for subchannel {1} as this is not under a petiole policy", new Object[]{c8648n, ((C9109t3) this.f37660b).f37732a});
                    return;
                }
                C9123v3.f37868x.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{c8648n, ((C9109t3) this.f37660b).f37732a});
                ((C9109t3) this.f37660b).f37735d = c8648n;
                if (c5201a.m12668h() && ((C9109t3) this.f37660b) == c9123v3.f37872l.get(c5201a.m12666e())) {
                    c9123v3.m18437S((C9109t3) this.f37660b);
                    return;
                }
                return;
            case 1:
                C9147z3 c9147z3 = (C9147z3) this.f37661c;
                AbstractC8618d abstractC8618d = c9147z3.f38003j;
                AbstractC8618d abstractC8618d2 = (AbstractC8618d) this.f37660b;
                EnumC8645m enumC8645m = c8648n.f36413a;
                if (enumC8645m == EnumC8645m.SHUTDOWN) {
                    return;
                }
                EnumC8645m enumC8645m2 = EnumC8645m.TRANSIENT_FAILURE;
                if (enumC8645m == enumC8645m2 || enumC8645m == EnumC8645m.IDLE) {
                    abstractC8618d.mo17700E();
                }
                if (c9147z3.f38005l == enumC8645m2) {
                    if (enumC8645m == EnumC8645m.CONNECTING) {
                        return;
                    }
                    if (enumC8645m == EnumC8645m.IDLE) {
                        c9147z3.mo17701G();
                        return;
                    }
                }
                int i11 = AbstractC9129w3.f37956a[enumC8645m.ordinal()];
                if (i11 == 1) {
                    c9141y3 = new C9141y3(c9147z3);
                } else if (i11 == 2) {
                    c9141y3 = new C8643l0(C9147z3.f38002m);
                } else if (i11 == 3) {
                    AbstractC12580pf.m22112i(abstractC8618d2, "subchannel");
                    c9141y3 = new C8643l0(new C8646m0(abstractC8618d2, C8668t1.f36449e, false));
                } else {
                    if (i11 != 4) {
                        throw new IllegalArgumentException("Unsupported state:" + enumC8645m);
                    }
                    c9141y3 = new C8643l0(C8646m0.m17812a(c8648n.f36414b));
                }
                c9147z3.f38005l = enumC8645m;
                abstractC8618d.mo17706N(enumC8645m, c9141y3);
                return;
            case 2:
                ((InterfaceC8655p0) this.f37660b).mo17819a(c8648n);
                ((C12857h) this.f37661c).f47578k.mo17819a(c8648n);
                return;
            default:
                C12870u c12870u = (C12870u) this.f37661c;
                c12870u.f47625m = c8648n;
                if (c12870u.f47624l) {
                    return;
                }
                ((InterfaceC8655p0) this.f37660b).mo17819a(c8648n);
                return;
        }
    }

    public C9081p3(C9123v3 c9123v3) {
        this.f37659a = 0;
        this.f37661c = c9123v3;
    }
}
