package com.google.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.protobuf.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2042y0 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public Serializable f8248H;

    /* JADX INFO: renamed from: L */
    public boolean f8249L;

    /* JADX INFO: renamed from: M */
    public boolean f8250M;

    /* JADX INFO: renamed from: e */
    public int f8251e;

    /* JADX INFO: renamed from: f */
    public int f8252f;

    /* JADX INFO: renamed from: s */
    public Serializable f8253s;

    public C2042y0() {
        super(null);
        this.f8253s = "";
        this.f8248H = "";
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C2054z0) {
            m4754d0((C2054z0) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4755e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4755e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C2054z0) {
            m4754d0((C2054z0) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8300l;
        c1856i6.mo4132c(C2054z0.class, C2042y0.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C2054z0.f8330M;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return true;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C2054z0 c2054z0Mo3894t = mo3894t();
        if (c2054z0Mo3894t.mo3882b()) {
            return c2054z0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c2054z0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C2054z0 mo3894t() {
        C2054z0 c2054z0 = new C2054z0(this);
        int i11 = 0;
        c2054z0.f8335d = 0;
        c2054z0.f8336e = "";
        c2054z0.f8337f = "";
        c2054z0.f8338s = false;
        c2054z0.f8332H = false;
        c2054z0.f8333L = (byte) -1;
        int i12 = this.f8251e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c2054z0.f8335d = this.f8252f;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c2054z0.f8336e = this.f8253s;
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                c2054z0.f8337f = this.f8248H;
                i11 |= 4;
            }
            if ((i12 & 8) != 0) {
                c2054z0.f8338s = this.f8249L;
                i11 |= 8;
            }
            if ((i12 & 16) != 0) {
                c2054z0.f8332H = this.f8250M;
                i11 |= 16;
            }
            c2054z0.f8334c = i11 | c2054z0.f8334c;
        }
        m4633Y();
        return c2054z0;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4754d0(C2054z0 c2054z0) {
        if (c2054z0 == C2054z0.f8330M) {
            return;
        }
        if ((c2054z0.f8334c & 1) != 0) {
            this.f8252f = c2054z0.f8335d;
            this.f8251e |= 1;
            m4634Z();
        }
        if (c2054z0.m4772P()) {
            this.f8253s = c2054z0.f8336e;
            this.f8251e |= 2;
            m4634Z();
        }
        if (c2054z0.m4775S()) {
            this.f8248H = c2054z0.f8337f;
            this.f8251e |= 4;
            m4634Z();
        }
        if (c2054z0.m4774R()) {
            this.f8249L = c2054z0.f8338s;
            this.f8251e |= 8;
            m4634Z();
        }
        if (c2054z0.m4773Q()) {
            this.f8250M = c2054z0.f8332H;
            this.f8251e |= 16;
            m4634Z();
        }
        mo3865L(c2054z0.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4755e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 8) {
                            this.f8252f = abstractC1957r.mo4382s();
                            this.f8251e |= 1;
                        } else if (iMo4358D == 18) {
                            this.f8253s = abstractC1957r.mo4375l();
                            this.f8251e |= 2;
                        } else if (iMo4358D == 26) {
                            this.f8248H = abstractC1957r.mo4375l();
                            this.f8251e |= 4;
                        } else if (iMo4358D == 40) {
                            this.f8249L = abstractC1957r.mo4374k();
                            this.f8251e |= 8;
                        } else if (iMo4358D == 48) {
                            this.f8250M = abstractC1957r.mo4374k();
                            this.f8251e |= 16;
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
        return AbstractC2045y3.f8299k;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4755e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C2054z0 c2054z0Mo3894t = mo3894t();
        if (c2054z0Mo3894t.mo3882b()) {
            return c2054z0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c2054z0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C2054z0.f8330M;
    }
}
