package com.google.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.protobuf.b3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1769b3 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public C1859i9 f7440H;

    /* JADX INFO: renamed from: e */
    public int f7441e;

    /* JADX INFO: renamed from: f */
    public Serializable f7442f;

    /* JADX INFO: renamed from: s */
    public C1817f3 f7443s;

    public C1769b3() {
        super(null);
        this.f7442f = "";
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1781c3) {
            m3933d0((C1781c3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3934e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3934e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1781c3) {
            m3933d0((C1781c3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8304p;
        c1856i6.mo4132c(C1781c3.class, C1769b3.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1781c3.f7473s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        C1817f3 c1817f3;
        if ((this.f7441e & 2) == 0) {
            return true;
        }
        C1859i9 c1859i9 = this.f7440H;
        if (c1859i9 == null) {
            c1817f3 = this.f7443s;
            if (c1817f3 == null) {
                c1817f3 = C1817f3.f7554H;
            }
        } else {
            c1817f3 = (C1817f3) c1859i9.m4138g();
        }
        return c1817f3.mo3882b();
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1781c3 c1781c3Mo3894t = mo3894t();
        if (c1781c3Mo3894t.mo3882b()) {
            return c1781c3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1781c3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1781c3 mo3894t() {
        int i11;
        C1781c3 c1781c3 = new C1781c3(this);
        c1781c3.f7475d = "";
        c1781c3.f7477f = (byte) -1;
        int i12 = this.f7441e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1781c3.f7475d = this.f7442f;
                i11 = 1;
            } else {
                i11 = 0;
            }
            if ((i12 & 2) != 0) {
                C1859i9 c1859i9 = this.f7440H;
                c1781c3.f7476e = c1859i9 == null ? this.f7443s : (C1817f3) c1859i9.m4134c();
                i11 |= 2;
            }
            c1781c3.f7474c |= i11;
        }
        m4633Y();
        return c1781c3;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m3933d0(C1781c3 c1781c3) {
        C1817f3 c1817f3;
        C1817f3 c1817f4;
        if (c1781c3 == C1781c3.f7473s) {
            return;
        }
        if ((c1781c3.f7474c & 1) != 0) {
            this.f7442f = c1781c3.f7475d;
            this.f7441e |= 1;
            m4634Z();
        }
        if (c1781c3.m3962P()) {
            C1817f3 c1817f3M3961O = c1781c3.m3961O();
            C1859i9 c1859i9 = this.f7440H;
            if (c1859i9 == null) {
                int i11 = this.f7441e;
                if ((i11 & 2) == 0 || (c1817f3 = this.f7443s) == null || c1817f3 == (c1817f4 = C1817f3.f7554H)) {
                    this.f7443s = c1817f3M3961O;
                } else {
                    this.f7441e = i11 | 2;
                    m4634Z();
                    C1859i9 c1859i10 = this.f7440H;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1817f3 c1817f5 = this.f7443s;
                            if (c1817f5 != null) {
                                c1817f4 = c1817f5;
                            }
                        } else {
                            c1817f4 = (C1817f3) c1859i10.m4138g();
                        }
                        this.f7440H = new C1859i9((AbstractC1880k6) c1817f4, m4631U(), this.f8108c);
                        this.f7443s = null;
                    }
                    ((C1805e3) this.f7440H.m4136e()).m4008k0(c1817f3M3961O);
                }
            } else {
                c1859i9.m4140i(c1817f3M3961O);
            }
            if (this.f7443s != null) {
                this.f7441e |= 2;
                m4634Z();
            }
        }
        mo3865L(c1781c3.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m3934e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1817f3 c1817f3;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 10) {
                            this.f7442f = abstractC1957r.mo4375l();
                            this.f7441e |= 1;
                        } else if (iMo4358D == 18) {
                            C1859i9 c1859i9 = this.f7440H;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1817f3 = this.f7443s;
                                    if (c1817f3 == null) {
                                        c1817f3 = C1817f3.f7554H;
                                    }
                                } else {
                                    c1817f3 = (C1817f3) c1859i9.m4138g();
                                }
                                this.f7440H = new C1859i9((AbstractC1880k6) c1817f3, m4631U(), this.f8108c);
                                this.f7443s = null;
                            }
                            abstractC1957r.mo4385v(this.f7440H.m4136e(), c1795d5);
                            this.f7441e |= 2;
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
        return AbstractC2045y3.f8303o;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3934e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1781c3 c1781c3Mo3894t = mo3894t();
        if (c1781c3Mo3894t.mo3882b()) {
            return c1781c3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1781c3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1781c3.f7473s;
    }
}
