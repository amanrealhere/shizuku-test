package com.google.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.protobuf.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1946q0 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public C1994u0 f7966H;

    /* JADX INFO: renamed from: L */
    public C1859i9 f7967L;

    /* JADX INFO: renamed from: e */
    public int f7968e;

    /* JADX INFO: renamed from: f */
    public Serializable f7969f;

    /* JADX INFO: renamed from: s */
    public int f7970s;

    public C1946q0() {
        super(null);
        this.f7969f = "";
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1958r0) {
            m4480d0((C1958r0) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4481e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4481e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1958r0) {
            m4480d0((C1958r0) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8310v;
        c1856i6.mo4132c(C1958r0.class, C1946q0.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1958r0.f8024H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        C1994u0 c1994u0;
        if ((this.f7968e & 4) == 0) {
            return true;
        }
        C1859i9 c1859i9 = this.f7967L;
        if (c1859i9 == null) {
            c1994u0 = this.f7966H;
            if (c1994u0 == null) {
                c1994u0 = C1994u0.f8115Q;
            }
        } else {
            c1994u0 = (C1994u0) c1859i9.m4138g();
        }
        return c1994u0.mo3882b();
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1958r0 c1958r0Mo3855A = mo3855A();
        if (c1958r0Mo3855A.mo3882b()) {
            return c1958r0Mo3855A;
        }
        throw AbstractC1752a.m3854N(c1958r0Mo3855A);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C1958r0 mo3894t() {
        C1958r0 c1958r0 = new C1958r0(this);
        c1958r0.f8027d = "";
        int i11 = 0;
        c1958r0.f8028e = 0;
        c1958r0.f8030s = (byte) -1;
        int i12 = this.f7968e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1958r0.f8027d = this.f7969f;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c1958r0.f8028e = this.f7970s;
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                C1859i9 c1859i9 = this.f7967L;
                c1958r0.f8029f = c1859i9 == null ? this.f7966H : (C1994u0) c1859i9.m4134c();
                i11 |= 4;
            }
            c1958r0.f8026c = i11 | c1958r0.f8026c;
        }
        m4633Y();
        return c1958r0;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4480d0(C1958r0 c1958r0) {
        C1994u0 c1994u0;
        C1994u0 c1994u1;
        if (c1958r0 == C1958r0.f8024H) {
            return;
        }
        if ((c1958r0.f8026c & 1) != 0) {
            this.f7969f = c1958r0.f8027d;
            this.f7968e |= 1;
            m4634Z();
        }
        if (c1958r0.m4549P()) {
            this.f7970s = c1958r0.f8028e;
            this.f7968e |= 2;
            m4634Z();
        }
        if (c1958r0.m4550Q()) {
            C1994u0 c1994u0M4548O = c1958r0.m4548O();
            C1859i9 c1859i9 = this.f7967L;
            if (c1859i9 == null) {
                int i11 = this.f7968e;
                if ((i11 & 4) == 0 || (c1994u0 = this.f7966H) == null || c1994u0 == (c1994u1 = C1994u0.f8115Q)) {
                    this.f7966H = c1994u0M4548O;
                } else {
                    this.f7968e = i11 | 4;
                    m4634Z();
                    C1859i9 c1859i10 = this.f7967L;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1994u0 c1994u2 = this.f7966H;
                            if (c1994u2 != null) {
                                c1994u1 = c1994u2;
                            }
                        } else {
                            c1994u1 = (C1994u0) c1859i10.m4138g();
                        }
                        this.f7967L = new C1859i9((AbstractC1880k6) c1994u1, m4631U(), this.f8108c);
                        this.f7966H = null;
                    }
                    ((C1982t0) this.f7967L.m4136e()).m4624l0(c1994u0M4548O);
                }
            } else {
                c1859i9.m4140i(c1994u0M4548O);
            }
            if (this.f7966H != null) {
                this.f7968e |= 4;
                m4634Z();
            }
        }
        mo3865L(c1958r0.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4481e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1994u0 c1994u0;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 10) {
                            this.f7969f = abstractC1957r.mo4375l();
                            this.f7968e |= 1;
                        } else if (iMo4358D == 16) {
                            this.f7970s = abstractC1957r.mo4382s();
                            this.f7968e |= 2;
                        } else if (iMo4358D == 26) {
                            C1859i9 c1859i9 = this.f7967L;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1994u0 = this.f7966H;
                                    if (c1994u0 == null) {
                                        c1994u0 = C1994u0.f8115Q;
                                    }
                                } else {
                                    c1994u0 = (C1994u0) c1859i9.m4138g();
                                }
                                this.f7967L = new C1859i9((AbstractC1880k6) c1994u0, m4631U(), this.f8108c);
                                this.f7966H = null;
                            }
                            abstractC1957r.mo4385v(this.f7967L.m4136e(), c1795d5);
                            this.f7968e |= 4;
                        } else if (!mo3858E().m4747A(iMo4358D, abstractC1957r)) {
                        }
                    }
                    z9 = true;
                } catch (C1760a7 e2) {
                    throw e2.m3919i();
                }
            } catch (Throwable th2) {
                m4634Z();
                throw th2;
            }
        }
        m4634Z();
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8309u;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4481e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1958r0 c1958r0Mo3855A = mo3855A();
        if (c1958r0Mo3855A.mo3882b()) {
            return c1958r0Mo3855A;
        }
        throw AbstractC1752a.m3854N(c1958r0Mo3855A);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1958r0.f8024H;
    }
}
