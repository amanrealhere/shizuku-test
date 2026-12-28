package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1923o1 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public C1859i9 f7886H;

    /* JADX INFO: renamed from: L */
    public C1875k1 f7887L;

    /* JADX INFO: renamed from: M */
    public C1859i9 f7888M;

    /* JADX INFO: renamed from: e */
    public int f7889e;

    /* JADX INFO: renamed from: f */
    public int f7890f;

    /* JADX INFO: renamed from: s */
    public C1875k1 f7891s;

    public C1923o1() {
        super(null);
        this.f7890f = 0;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1935p1) {
            m4396d0((C1935p1) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4397e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4397e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1935p1) {
            m4396d0((C1935p1) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8287d0;
        c1856i6.mo4132c(C1935p1.class, C1923o1.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1935p1.f7915H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        C1875k1 c1875k1;
        C1875k1 c1875k2;
        if ((this.f7889e & 2) != 0) {
            C1859i9 c1859i9 = this.f7886H;
            if (c1859i9 == null) {
                c1875k2 = this.f7891s;
                if (c1875k2 == null) {
                    c1875k2 = C1875k1.f7694X;
                }
            } else {
                c1875k2 = (C1875k1) c1859i9.m4138g();
            }
            if (!c1875k2.mo3882b()) {
                return false;
            }
        }
        if ((this.f7889e & 4) == 0) {
            return true;
        }
        C1859i9 c1859i10 = this.f7888M;
        if (c1859i10 == null) {
            c1875k1 = this.f7887L;
            if (c1875k1 == null) {
                c1875k1 = C1875k1.f7694X;
            }
        } else {
            c1875k1 = (C1875k1) c1859i10.m4138g();
        }
        return c1875k1.mo3882b();
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1935p1 c1935p1Mo3894t = mo3894t();
        if (c1935p1Mo3894t.mo3882b()) {
            return c1935p1Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1935p1Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1935p1 mo3894t() {
        C1935p1 c1935p1 = new C1935p1(this);
        int i11 = 0;
        c1935p1.f7918d = 0;
        c1935p1.f7921s = (byte) -1;
        int i12 = this.f7889e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1935p1.f7918d = this.f7890f;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                C1859i9 c1859i9 = this.f7886H;
                c1935p1.f7919e = c1859i9 == null ? this.f7891s : (C1875k1) c1859i9.m4134c();
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                C1859i9 c1859i10 = this.f7888M;
                c1935p1.f7920f = c1859i10 == null ? this.f7887L : (C1875k1) c1859i10.m4134c();
                i11 |= 4;
            }
            c1935p1.f7917c = i11 | c1935p1.f7917c;
        }
        m4633Y();
        return c1935p1;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4396d0(C1935p1 c1935p1) {
        C1875k1 c1875k1;
        C1875k1 c1875k2;
        C1875k1 c1875k3;
        C1875k1 c1875k4;
        if (c1935p1 == C1935p1.f7915H) {
            return;
        }
        if ((c1935p1.f7917c & 1) != 0) {
            EnumC1814f0 enumC1814f0M4026b = EnumC1814f0.m4026b(c1935p1.f7918d);
            if (enumC1814f0M4026b == null) {
                enumC1814f0M4026b = EnumC1814f0.EDITION_UNKNOWN;
            }
            enumC1814f0M4026b.getClass();
            this.f7889e |= 1;
            this.f7890f = enumC1814f0M4026b.mo3888a();
            m4634Z();
        }
        if (c1935p1.m4418Q()) {
            C1875k1 c1875k1M4416O = c1935p1.m4416O();
            C1859i9 c1859i9 = this.f7886H;
            if (c1859i9 == null) {
                int i11 = this.f7889e;
                if ((i11 & 2) == 0 || (c1875k3 = this.f7891s) == null || c1875k3 == (c1875k4 = C1875k1.f7694X)) {
                    this.f7891s = c1875k1M4416O;
                } else {
                    this.f7889e = i11 | 2;
                    m4634Z();
                    C1859i9 c1859i10 = this.f7886H;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1875k1 c1875k5 = this.f7891s;
                            if (c1875k5 != null) {
                                c1875k4 = c1875k5;
                            }
                        } else {
                            c1875k4 = (C1875k1) c1859i10.m4138g();
                        }
                        this.f7886H = new C1859i9((AbstractC1880k6) c1875k4, m4631U(), this.f8108c);
                        this.f7891s = null;
                    }
                    ((C1791d1) this.f7886H.m4136e()).m3982l0(c1875k1M4416O);
                }
            } else {
                c1859i9.m4140i(c1875k1M4416O);
            }
            if (this.f7891s != null) {
                this.f7889e |= 2;
                m4634Z();
            }
        }
        if (c1935p1.m4417P()) {
            C1875k1 c1875k1M4415N = c1935p1.m4415N();
            C1859i9 c1859i11 = this.f7888M;
            if (c1859i11 == null) {
                int i12 = this.f7889e;
                if ((i12 & 4) == 0 || (c1875k1 = this.f7887L) == null || c1875k1 == (c1875k2 = C1875k1.f7694X)) {
                    this.f7887L = c1875k1M4415N;
                } else {
                    this.f7889e = i12 | 4;
                    m4634Z();
                    C1859i9 c1859i12 = this.f7888M;
                    if (c1859i12 == null) {
                        if (c1859i12 == null) {
                            C1875k1 c1875k6 = this.f7887L;
                            if (c1875k6 != null) {
                                c1875k2 = c1875k6;
                            }
                        } else {
                            c1875k2 = (C1875k1) c1859i12.m4138g();
                        }
                        this.f7888M = new C1859i9((AbstractC1880k6) c1875k2, m4631U(), this.f8108c);
                        this.f7887L = null;
                    }
                    ((C1791d1) this.f7888M.m4136e()).m3982l0(c1875k1M4415N);
                }
            } else {
                c1859i11.m4140i(c1875k1M4415N);
            }
            if (this.f7887L != null) {
                this.f7889e |= 4;
                m4634Z();
            }
        }
        mo3865L(c1935p1.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4397e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1875k1 c1875k1;
        C1875k1 c1875k2;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 24) {
                            int iMo4377n = abstractC1957r.mo4377n();
                            if (EnumC1814f0.m4026b(iMo4377n) == null) {
                                m4632X(3, iMo4377n);
                            } else {
                                this.f7890f = iMo4377n;
                                this.f7889e |= 1;
                            }
                        } else if (iMo4358D == 34) {
                            C1859i9 c1859i9 = this.f7886H;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1875k2 = this.f7891s;
                                    if (c1875k2 == null) {
                                        c1875k2 = C1875k1.f7694X;
                                    }
                                } else {
                                    c1875k2 = (C1875k1) c1859i9.m4138g();
                                }
                                this.f7886H = new C1859i9((AbstractC1880k6) c1875k2, m4631U(), this.f8108c);
                                this.f7891s = null;
                            }
                            abstractC1957r.mo4385v(this.f7886H.m4136e(), c1795d5);
                            this.f7889e |= 2;
                        } else if (iMo4358D == 42) {
                            C1859i9 c1859i10 = this.f7888M;
                            if (c1859i10 == null) {
                                if (c1859i10 == null) {
                                    c1875k1 = this.f7887L;
                                    if (c1875k1 == null) {
                                        c1875k1 = C1875k1.f7694X;
                                    }
                                } else {
                                    c1875k1 = (C1875k1) c1859i10.m4138g();
                                }
                                this.f7888M = new C1859i9((AbstractC1880k6) c1875k1, m4631U(), this.f8108c);
                                this.f7887L = null;
                            }
                            abstractC1957r.mo4385v(this.f7888M.m4136e(), c1795d5);
                            this.f7889e |= 4;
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
        return AbstractC2045y3.f8285c0;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4397e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1935p1 c1935p1Mo3894t = mo3894t();
        if (c1935p1Mo3894t.mo3882b()) {
            return c1935p1Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1935p1Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1935p1.f7915H;
    }
}
