package com.google.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.protobuf.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1755a2 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: e */
    public int f7398e;

    /* JADX INFO: renamed from: f */
    public int f7399f;

    /* JADX INFO: renamed from: s */
    public Serializable f7400s;

    public C1755a2() {
        super(null);
        this.f7399f = 0;
        this.f7400s = "";
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1768b2) {
            m3891d0((C1768b2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3892e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3892e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1768b2) {
            m3891d0((C1768b2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8261H;
        c1856i6.mo4132c(C1768b2.class, C1755a2.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1768b2.f7435s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return true;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1768b2 c1768b2Mo3894t = mo3894t();
        if (c1768b2Mo3894t.mo3882b()) {
            return c1768b2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1768b2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1768b2 mo3894t() {
        C1768b2 c1768b2 = new C1768b2(this);
        int i11 = 0;
        c1768b2.f7437d = 0;
        c1768b2.f7438e = "";
        c1768b2.f7439f = (byte) -1;
        int i12 = this.f7398e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1768b2.f7437d = this.f7399f;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c1768b2.f7438e = this.f7400s;
                i11 |= 2;
            }
            c1768b2.f7436c = i11 | c1768b2.f7436c;
        }
        m4633Y();
        return c1768b2;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m3891d0(C1768b2 c1768b2) {
        if (c1768b2 == C1768b2.f7435s) {
            return;
        }
        if ((c1768b2.f7436c & 1) != 0) {
            EnumC1814f0 enumC1814f0M4026b = EnumC1814f0.m4026b(c1768b2.f7437d);
            if (enumC1814f0M4026b == null) {
                enumC1814f0M4026b = EnumC1814f0.EDITION_UNKNOWN;
            }
            enumC1814f0M4026b.getClass();
            this.f7398e |= 1;
            this.f7399f = enumC1814f0M4026b.mo3888a();
            m4634Z();
        }
        if (c1768b2.m3930O()) {
            this.f7400s = c1768b2.f7438e;
            this.f7398e |= 2;
            m4634Z();
        }
        mo3865L(c1768b2.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m3892e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 18) {
                            this.f7400s = abstractC1957r.mo4375l();
                            this.f7398e |= 2;
                        } else if (iMo4358D == 24) {
                            int iMo4377n = abstractC1957r.mo4377n();
                            if (EnumC1814f0.m4026b(iMo4377n) == null) {
                                m4632X(3, iMo4377n);
                            } else {
                                this.f7399f = iMo4377n;
                                this.f7398e |= 1;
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
        return AbstractC2045y3.f8260G;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3892e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1768b2 c1768b2Mo3894t = mo3894t();
        if (c1768b2Mo3894t.mo3882b()) {
            return c1768b2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1768b2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1768b2.f7435s;
    }
}
