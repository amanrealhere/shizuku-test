package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.d7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1797d7 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: e */
    public int f7516e;

    /* JADX INFO: renamed from: f */
    public boolean f7517f;

    /* JADX INFO: renamed from: s */
    public int f7518s;

    public C1797d7() {
        super(null);
        this.f7518s = 0;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1821f7) {
            m3990d0((C1821f7) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3991e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3991e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1821f7) {
            m3990d0((C1821f7) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC1833g7.f7596c;
        c1856i6.mo4132c(C1821f7.class, C1797d7.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1821f7.f7577s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return true;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1821f7 c1821f7Mo3894t = mo3894t();
        if (c1821f7Mo3894t.mo3882b()) {
            return c1821f7Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1821f7Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1821f7 mo3894t() {
        C1821f7 c1821f7 = new C1821f7(this);
        int i11 = 0;
        c1821f7.f7579d = false;
        c1821f7.f7580e = 0;
        c1821f7.f7581f = (byte) -1;
        int i12 = this.f7516e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1821f7.f7579d = this.f7517f;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c1821f7.f7580e = this.f7518s;
                i11 |= 2;
            }
            c1821f7.f7578c = i11 | c1821f7.f7578c;
        }
        m4633Y();
        return c1821f7;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m3990d0(C1821f7 c1821f7) {
        if (c1821f7 == C1821f7.f7577s) {
            return;
        }
        if ((c1821f7.f7578c & 1) != 0) {
            this.f7517f = c1821f7.f7579d;
            this.f7516e |= 1;
            m4634Z();
        }
        if (c1821f7.m4035N()) {
            EnumC1809e7 enumC1809e7M4020b = EnumC1809e7.m4020b(c1821f7.f7580e);
            if (enumC1809e7M4020b == null) {
                enumC1809e7M4020b = EnumC1809e7.UTF8_VALIDATION_UNKNOWN;
            }
            enumC1809e7M4020b.getClass();
            this.f7516e |= 2;
            this.f7518s = enumC1809e7M4020b.mo3888a();
            m4634Z();
        }
        mo3865L(c1821f7.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m3991e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 8) {
                            this.f7517f = abstractC1957r.mo4374k();
                            this.f7516e |= 1;
                        } else if (iMo4358D == 16) {
                            int iMo4377n = abstractC1957r.mo4377n();
                            if (EnumC1809e7.m4020b(iMo4377n) == null) {
                                m4632X(2, iMo4377n);
                            } else {
                                this.f7518s = iMo4377n;
                                this.f7516e |= 2;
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
        return AbstractC1833g7.f7595b;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3991e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1821f7 c1821f7Mo3894t = mo3894t();
        if (c1821f7Mo3894t.mo3882b()) {
            return c1821f7Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1821f7Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1821f7.f7577s;
    }
}
