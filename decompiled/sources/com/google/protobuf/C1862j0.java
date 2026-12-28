package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1862j0 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: e */
    public int f7666e;

    /* JADX INFO: renamed from: f */
    public int f7667f;

    /* JADX INFO: renamed from: s */
    public int f7668s;

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1874k0) {
            m4157d0((C1874k0) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4158e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4158e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1874k0) {
            m4157d0((C1874k0) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8308t;
        c1856i6.mo4132c(C1874k0.class, C1862j0.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1874k0.f7689s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return true;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1874k0 c1874k0Mo3894t = mo3894t();
        if (c1874k0Mo3894t.mo3882b()) {
            return c1874k0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1874k0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1874k0 mo3894t() {
        C1874k0 c1874k0 = new C1874k0(this);
        int i11 = 0;
        c1874k0.f7691d = 0;
        c1874k0.f7692e = 0;
        c1874k0.f7693f = (byte) -1;
        int i12 = this.f7666e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1874k0.f7691d = this.f7667f;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c1874k0.f7692e = this.f7668s;
                i11 |= 2;
            }
            c1874k0.f7690c = i11 | c1874k0.f7690c;
        }
        m4633Y();
        return c1874k0;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4157d0(C1874k0 c1874k0) {
        if (c1874k0 == C1874k0.f7689s) {
            return;
        }
        if ((c1874k0.f7690c & 1) != 0) {
            this.f7667f = c1874k0.f7691d;
            this.f7666e |= 1;
            m4634Z();
        }
        if (c1874k0.m4176N()) {
            this.f7668s = c1874k0.f7692e;
            this.f7666e |= 2;
            m4634Z();
        }
        mo3865L(c1874k0.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4158e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 8) {
                            this.f7667f = abstractC1957r.mo4382s();
                            this.f7666e |= 1;
                        } else if (iMo4358D == 16) {
                            this.f7668s = abstractC1957r.mo4382s();
                            this.f7666e |= 2;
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
        return AbstractC2045y3.f8307s;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4158e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1874k0 c1874k0Mo3894t = mo3894t();
        if (c1874k0Mo3894t.mo3882b()) {
            return c1874k0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1874k0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1874k0.f7689s;
    }
}
