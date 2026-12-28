package com.google.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.protobuf.d2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1792d2 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public Serializable f7501H;

    /* JADX INFO: renamed from: L */
    public int f7502L;

    /* JADX INFO: renamed from: e */
    public int f7503e;

    /* JADX INFO: renamed from: f */
    public int f7504f;

    /* JADX INFO: renamed from: s */
    public int f7505s;

    public C1792d2() {
        super(null);
        this.f7504f = 0;
        this.f7505s = 0;
        this.f7501H = "";
        this.f7502L = 0;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1804e2) {
            m3986d0((C1804e2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3987e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3987e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1804e2) {
            m3986d0((C1804e2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8263J;
        c1856i6.mo4132c(C1804e2.class, C1792d2.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1804e2.f7539L;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return true;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1804e2 c1804e2Mo3894t = mo3894t();
        if (c1804e2Mo3894t.mo3882b()) {
            return c1804e2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1804e2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1804e2 mo3894t() {
        C1804e2 c1804e2 = new C1804e2(this);
        int i11 = 0;
        c1804e2.f7543d = 0;
        c1804e2.f7544e = 0;
        c1804e2.f7545f = "";
        c1804e2.f7546s = 0;
        c1804e2.f7541H = (byte) -1;
        int i12 = this.f7503e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1804e2.f7543d = this.f7504f;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c1804e2.f7544e = this.f7505s;
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                c1804e2.f7545f = this.f7501H;
                i11 |= 4;
            }
            if ((i12 & 8) != 0) {
                c1804e2.f7546s = this.f7502L;
                i11 |= 8;
            }
            c1804e2.f7542c = i11 | c1804e2.f7542c;
        }
        m4633Y();
        return c1804e2;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m3986d0(C1804e2 c1804e2) {
        if (c1804e2 == C1804e2.f7539L) {
            return;
        }
        if ((c1804e2.f7542c & 1) != 0) {
            EnumC1814f0 enumC1814f0M4026b = EnumC1814f0.m4026b(c1804e2.f7543d);
            if (enumC1814f0M4026b == null) {
                enumC1814f0M4026b = EnumC1814f0.EDITION_UNKNOWN;
            }
            enumC1814f0M4026b.getClass();
            this.f7503e |= 1;
            this.f7504f = enumC1814f0M4026b.mo3888a();
            m4634Z();
        }
        if (c1804e2.m4004P()) {
            EnumC1814f0 enumC1814f0M4026b2 = EnumC1814f0.m4026b(c1804e2.f7544e);
            if (enumC1814f0M4026b2 == null) {
                enumC1814f0M4026b2 = EnumC1814f0.EDITION_UNKNOWN;
            }
            enumC1814f0M4026b2.getClass();
            this.f7503e |= 2;
            this.f7505s = enumC1814f0M4026b2.mo3888a();
            m4634Z();
        }
        if (c1804e2.m4003O()) {
            this.f7501H = c1804e2.f7545f;
            this.f7503e |= 4;
            m4634Z();
        }
        if (c1804e2.m4005Q()) {
            EnumC1814f0 enumC1814f0M4026b3 = EnumC1814f0.m4026b(c1804e2.f7546s);
            if (enumC1814f0M4026b3 == null) {
                enumC1814f0M4026b3 = EnumC1814f0.EDITION_UNKNOWN;
            }
            enumC1814f0M4026b3.getClass();
            this.f7503e |= 8;
            this.f7502L = enumC1814f0M4026b3.mo3888a();
            m4634Z();
        }
        mo3865L(c1804e2.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m3987e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 8) {
                            int iMo4377n = abstractC1957r.mo4377n();
                            if (EnumC1814f0.m4026b(iMo4377n) == null) {
                                m4632X(1, iMo4377n);
                            } else {
                                this.f7504f = iMo4377n;
                                this.f7503e |= 1;
                            }
                        } else if (iMo4358D == 16) {
                            int iMo4377n2 = abstractC1957r.mo4377n();
                            if (EnumC1814f0.m4026b(iMo4377n2) == null) {
                                m4632X(2, iMo4377n2);
                            } else {
                                this.f7505s = iMo4377n2;
                                this.f7503e |= 2;
                            }
                        } else if (iMo4358D == 26) {
                            this.f7501H = abstractC1957r.mo4375l();
                            this.f7503e |= 4;
                        } else if (iMo4358D == 32) {
                            int iMo4377n3 = abstractC1957r.mo4377n();
                            if (EnumC1814f0.m4026b(iMo4377n3) == null) {
                                m4632X(4, iMo4377n3);
                            } else {
                                this.f7502L = iMo4377n3;
                                this.f7503e |= 8;
                            }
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
        return AbstractC2045y3.f8262I;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3987e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1804e2 c1804e2Mo3894t = mo3894t();
        if (c1804e2Mo3894t.mo3882b()) {
            return c1804e2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1804e2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1804e2.f7539L;
    }
}
