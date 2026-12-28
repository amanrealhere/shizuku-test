package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.z */
/* JADX INFO: loaded from: classes.dex */
public final class C2053z extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public C1767b1 f8325H;

    /* JADX INFO: renamed from: L */
    public C1859i9 f8326L;

    /* JADX INFO: renamed from: e */
    public int f8327e;

    /* JADX INFO: renamed from: f */
    public int f8328f;

    /* JADX INFO: renamed from: s */
    public int f8329s;

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        m4767d0(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4769f0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4769f0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        m4767d0(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8290f;
        c1856i6.mo4132c(C1753a0.class, C2053z.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1753a0.f7391H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        C1767b1 c1767b1;
        if ((this.f8327e & 4) == 0) {
            return true;
        }
        C1859i9 c1859i9 = this.f8326L;
        if (c1859i9 == null) {
            c1767b1 = this.f8325H;
            if (c1767b1 == null) {
                c1767b1 = C1767b1.f7426M;
            }
        } else {
            c1767b1 = (C1767b1) c1859i9.m4138g();
        }
        return c1767b1.mo3882b();
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1753a0 c1753a0Mo3894t = mo3894t();
        if (c1753a0Mo3894t.mo3882b()) {
            return c1753a0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1753a0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1753a0 mo3894t() {
        C1753a0 c1753a0 = new C1753a0(this);
        int i11 = 0;
        c1753a0.f7394d = 0;
        c1753a0.f7395e = 0;
        c1753a0.f7397s = (byte) -1;
        int i12 = this.f8327e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1753a0.f7394d = this.f8328f;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c1753a0.f7395e = this.f8329s;
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                C1859i9 c1859i9 = this.f8326L;
                c1753a0.f7396f = c1859i9 == null ? this.f8325H : (C1767b1) c1859i9.m4134c();
                i11 |= 4;
            }
            c1753a0.f7393c = i11 | c1753a0.f7393c;
        }
        m4633Y();
        return c1753a0;
    }

    /* JADX INFO: renamed from: d0 */
    public final C2053z m4767d0(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1753a0) {
            m4768e0((C1753a0) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4768e0(C1753a0 c1753a0) {
        C1767b1 c1767b1;
        C1767b1 c1767b2;
        if (c1753a0 == C1753a0.f7391H) {
            return;
        }
        if ((c1753a0.f7393c & 1) != 0) {
            this.f8328f = c1753a0.f7394d;
            this.f8327e |= 1;
            m4634Z();
        }
        if (c1753a0.m3878O()) {
            this.f8329s = c1753a0.f7395e;
            this.f8327e |= 2;
            m4634Z();
        }
        if (c1753a0.m3879P()) {
            C1767b1 c1767b1M3877N = c1753a0.m3877N();
            C1859i9 c1859i9 = this.f8326L;
            if (c1859i9 == null) {
                int i11 = this.f8327e;
                if ((i11 & 4) == 0 || (c1767b1 = this.f8325H) == null || c1767b1 == (c1767b2 = C1767b1.f7426M)) {
                    this.f8325H = c1767b1M3877N;
                } else {
                    this.f8327e = i11 | 4;
                    m4634Z();
                    C1859i9 c1859i10 = this.f8326L;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1767b1 c1767b3 = this.f8325H;
                            if (c1767b3 != null) {
                                c1767b2 = c1767b3;
                            }
                        } else {
                            c1767b2 = (C1767b1) c1859i10.m4138g();
                        }
                        this.f8326L = new C1859i9((AbstractC1880k6) c1767b2, m4631U(), this.f8108c);
                        this.f8325H = null;
                    }
                    ((C2018w0) this.f8326L.m4136e()).m4715k0(c1767b1M3877N);
                }
            } else {
                c1859i9.m4140i(c1767b1M3877N);
            }
            if (this.f8325H != null) {
                this.f8327e |= 4;
                m4634Z();
            }
        }
        mo3865L(c1753a0.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m4769f0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1767b1 c1767b1;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 8) {
                            this.f8328f = abstractC1957r.mo4382s();
                            this.f8327e |= 1;
                        } else if (iMo4358D == 16) {
                            this.f8329s = abstractC1957r.mo4382s();
                            this.f8327e |= 2;
                        } else if (iMo4358D == 26) {
                            C1859i9 c1859i9 = this.f8326L;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1767b1 = this.f8325H;
                                    if (c1767b1 == null) {
                                        c1767b1 = C1767b1.f7426M;
                                    }
                                } else {
                                    c1767b1 = (C1767b1) c1859i9.m4138g();
                                }
                                this.f8326L = new C1859i9((AbstractC1880k6) c1767b1, m4631U(), this.f8108c);
                                this.f8325H = null;
                            }
                            abstractC1957r.mo4385v(this.f8326L.m4136e(), c1795d5);
                            this.f8327e |= 4;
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
        return AbstractC2045y3.f8288e;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4769f0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1753a0 c1753a0Mo3894t = mo3894t();
        if (c1753a0Mo3894t.mo3882b()) {
            return c1753a0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1753a0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1753a0.f7391H;
    }
}
