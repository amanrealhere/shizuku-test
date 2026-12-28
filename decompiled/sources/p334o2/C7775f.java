package p334o2;

import cy.C3583d;
import p021ay.AbstractC0878d0;
import p021ay.C0921r1;
import p077ct.C3542c;
import p077ct.C3549j;
import p088d9.C3977g;
import p271kx.C6455o;
import p313n2.C7460b;
import p405qu.C8703g;
import p413r2.AbstractC8830g;
import p500v9.C10736h;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: o2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7775f implements InterfaceC7773d {

    /* JADX INFO: renamed from: a */
    public final C3977g f32531a;

    /* JADX INFO: renamed from: b */
    public final C7770a f32532b;

    /* JADX INFO: renamed from: c */
    public final C6455o f32533c;

    /* JADX INFO: renamed from: d */
    public final C7777h f32534d;

    /* JADX INFO: renamed from: e */
    public final C7783n f32535e;

    public C7775f(C3977g c3977g, C7770a c7770a) {
        C6455o c6455o = AbstractC7776g.f32536a;
        C6455o c6455o2 = AbstractC7776g.f32536a;
        C7777h c7777h = new C7777h();
        C3549j c3549j = C7777h.f32537a;
        C3583d c3583d = AbstractC8830g.f36839a;
        c3549j.getClass();
        AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(c3583d, c3549j).mo2091j(C8703g.f36530a).mo2091j(new C0921r1(null)));
        C7783n c7783n = new C7783n(0);
        this.f32531a = c3977g;
        this.f32532b = c7770a;
        this.f32533c = c6455o;
        this.f32534d = c7777h;
        this.f32535e = c7783n;
        new C7774e(0, this);
    }

    /* JADX INFO: renamed from: a */
    public final C7788s m16453a(C7787r c7787r) {
        C6455o c6455o = this.f32533c;
        C3542c c3542c = new C3542c(20, this, c7787r);
        synchronized (((C10736h) c6455o.f28242b)) {
            C7788s c7788s = (C7788s) ((C7460b) c6455o.f28243c).m15987f(c7787r);
            if (c7788s != null) {
                if (c7788s.f32556b) {
                    return c7788s;
                }
            }
            try {
                C7788s c7788s2 = (C7788s) c3542c.invoke(new C3542c(21, c6455o, c7787r));
                synchronized (((C10736h) c6455o.f28242b)) {
                    if (((C7460b) c6455o.f28243c).m15987f(c7787r) == null && c7788s2.f32556b) {
                        ((C7460b) c6455o.f28243c).m15989h(c7787r, c7788s2);
                    }
                }
                return c7788s2;
            } catch (Exception e2) {
                throw new IllegalStateException("Could not load font", e2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C7788s m16454b(AbstractC7786q abstractC7786q, C7780k c7780k, int i11, int i12) {
        C7770a c7770a = this.f32532b;
        c7770a.getClass();
        int i13 = c7770a.f32528a;
        C7780k c7780k2 = (i13 == 0 || i13 == Integer.MAX_VALUE) ? c7780k : new C7780k(AbstractC11346v1.m20596c(c7780k.f32544a + i13, 1, 1000));
        this.f32531a.getClass();
        return m16453a(new C7787r(abstractC7786q, c7780k2, i11, i12, null));
    }
}
