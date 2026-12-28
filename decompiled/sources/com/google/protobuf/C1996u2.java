package com.google.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.protobuf.u2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1996u2 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public Serializable f8124H;

    /* JADX INFO: renamed from: L */
    public C2056z2 f8125L;

    /* JADX INFO: renamed from: M */
    public C1859i9 f8126M;

    /* JADX INFO: renamed from: Q */
    public boolean f8127Q;

    /* JADX INFO: renamed from: X */
    public boolean f8128X;

    /* JADX INFO: renamed from: e */
    public int f8129e;

    /* JADX INFO: renamed from: f */
    public Serializable f8130f;

    /* JADX INFO: renamed from: s */
    public Serializable f8131s;

    public C1996u2() {
        super(null);
        this.f8130f = "";
        this.f8131s = "";
        this.f8124H = "";
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C2008v2) {
            m4657d0((C2008v2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4658e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4658e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C2008v2) {
            m4657d0((C2008v2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8314z;
        c1856i6.mo4132c(C2008v2.class, C1996u2.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C2008v2.f8157Q;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        C2056z2 c2056z2;
        if ((this.f8129e & 8) == 0) {
            return true;
        }
        C1859i9 c1859i9 = this.f8126M;
        if (c1859i9 == null) {
            c2056z2 = this.f8125L;
            if (c2056z2 == null) {
                c2056z2 = C2056z2.f8339M;
            }
        } else {
            c2056z2 = (C2056z2) c1859i9.m4138g();
        }
        return c2056z2.mo3882b();
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C2008v2 c2008v2Mo3894t = mo3894t();
        if (c2008v2Mo3894t.mo3882b()) {
            return c2008v2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c2008v2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C2008v2 mo3894t() {
        C2008v2 c2008v2 = new C2008v2(this);
        c2008v2.f8163d = "";
        c2008v2.f8164e = "";
        c2008v2.f8165f = "";
        int i11 = 0;
        c2008v2.f8159H = false;
        c2008v2.f8160L = false;
        c2008v2.f8161M = (byte) -1;
        int i12 = this.f8129e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c2008v2.f8163d = this.f8130f;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c2008v2.f8164e = this.f8131s;
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                c2008v2.f8165f = this.f8124H;
                i11 |= 4;
            }
            if ((i12 & 8) != 0) {
                C1859i9 c1859i9 = this.f8126M;
                c2008v2.f8166s = c1859i9 == null ? this.f8125L : (C2056z2) c1859i9.m4134c();
                i11 |= 8;
            }
            if ((i12 & 16) != 0) {
                c2008v2.f8159H = this.f8127Q;
                i11 |= 16;
            }
            if ((i12 & 32) != 0) {
                c2008v2.f8160L = this.f8128X;
                i11 |= 32;
            }
            c2008v2.f8162c = i11 | c2008v2.f8162c;
        }
        m4633Y();
        return c2008v2;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4657d0(C2008v2 c2008v2) {
        C2056z2 c2056z2;
        C2056z2 c2056z3;
        if (c2008v2 == C2008v2.f8157Q) {
            return;
        }
        if ((c2008v2.f8162c & 1) != 0) {
            this.f8130f = c2008v2.f8163d;
            this.f8129e |= 1;
            m4634Z();
        }
        if (c2008v2.m4702S()) {
            this.f8131s = c2008v2.f8164e;
            this.f8129e |= 2;
            m4634Z();
        }
        if (c2008v2.m4704U()) {
            this.f8124H = c2008v2.f8165f;
            this.f8129e |= 4;
            m4634Z();
        }
        if (c2008v2.m4703T()) {
            C2056z2 c2056z2M4699P = c2008v2.m4699P();
            C1859i9 c1859i9 = this.f8126M;
            if (c1859i9 == null) {
                int i11 = this.f8129e;
                if ((i11 & 8) == 0 || (c2056z2 = this.f8125L) == null || c2056z2 == (c2056z3 = C2056z2.f8339M)) {
                    this.f8125L = c2056z2M4699P;
                } else {
                    this.f8129e = i11 | 8;
                    m4634Z();
                    C1859i9 c1859i10 = this.f8126M;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C2056z2 c2056z4 = this.f8125L;
                            if (c2056z4 != null) {
                                c2056z3 = c2056z4;
                            }
                        } else {
                            c2056z3 = (C2056z2) c1859i10.m4138g();
                        }
                        this.f8126M = new C1859i9((AbstractC1880k6) c2056z3, m4631U(), this.f8108c);
                        this.f8125L = null;
                    }
                    ((C2032x2) this.f8126M.m4136e()).m4737k0(c2056z2M4699P);
                }
            } else {
                c1859i9.m4140i(c2056z2M4699P);
            }
            if (this.f8125L != null) {
                this.f8129e |= 8;
                m4634Z();
            }
        }
        if (c2008v2.m4701R()) {
            this.f8127Q = c2008v2.f8159H;
            this.f8129e |= 16;
            m4634Z();
        }
        if (c2008v2.m4705V()) {
            this.f8128X = c2008v2.f8160L;
            this.f8129e |= 32;
            m4634Z();
        }
        mo3865L(c2008v2.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4658e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C2056z2 c2056z2;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 10) {
                            this.f8130f = abstractC1957r.mo4375l();
                            this.f8129e |= 1;
                        } else if (iMo4358D == 18) {
                            this.f8131s = abstractC1957r.mo4375l();
                            this.f8129e |= 2;
                        } else if (iMo4358D == 26) {
                            this.f8124H = abstractC1957r.mo4375l();
                            this.f8129e |= 4;
                        } else if (iMo4358D == 34) {
                            C1859i9 c1859i9 = this.f8126M;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c2056z2 = this.f8125L;
                                    if (c2056z2 == null) {
                                        c2056z2 = C2056z2.f8339M;
                                    }
                                } else {
                                    c2056z2 = (C2056z2) c1859i9.m4138g();
                                }
                                this.f8126M = new C1859i9((AbstractC1880k6) c2056z2, m4631U(), this.f8108c);
                                this.f8125L = null;
                            }
                            abstractC1957r.mo4385v(this.f8126M.m4136e(), c1795d5);
                            this.f8129e |= 8;
                        } else if (iMo4358D == 40) {
                            this.f8127Q = abstractC1957r.mo4374k();
                            this.f8129e |= 16;
                        } else if (iMo4358D == 48) {
                            this.f8128X = abstractC1957r.mo4374k();
                            this.f8129e |= 32;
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
        return AbstractC2045y3.f8313y;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4658e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C2008v2 c2008v2Mo3894t = mo3894t();
        if (c2008v2Mo3894t.mo3882b()) {
            return c2008v2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c2008v2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C2008v2.f8157Q;
    }
}
