package com.google.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.protobuf.p3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1937p3 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public Serializable f7947H;

    /* JADX INFO: renamed from: L */
    public Serializable f7948L;

    /* JADX INFO: renamed from: M */
    public C1893l7 f7949M;

    /* JADX INFO: renamed from: e */
    public int f7950e;

    /* JADX INFO: renamed from: f */
    public InterfaceC2024w6 f7951f;

    /* JADX INFO: renamed from: s */
    public InterfaceC2024w6 f7952s;

    public C1937p3() {
        super(null);
        C1976s6 c1976s6 = C1976s6.f8080d;
        this.f7951f = c1976s6;
        this.f7952s = c1976s6;
        this.f7947H = "";
        this.f7948L = "";
        this.f7949M = C1893l7.f7800c;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1949q3) {
            m4454f0((C1949q3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4455g0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4455g0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1949q3) {
            m4454f0((C1949q3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8295h0;
        c1856i6.mo4132c(C1949q3.class, C1937p3.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1949q3.f7978X;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return true;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1949q3 c1949q3Mo3894t = mo3894t();
        if (c1949q3Mo3894t.mo3882b()) {
            return c1949q3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1949q3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1949q3 mo3894t() {
        int i11;
        C1949q3 c1949q3 = new C1949q3(this);
        C1976s6 c1976s6 = C1976s6.f8080d;
        c1949q3.f7985d = c1976s6;
        c1949q3.f7986e = -1;
        c1949q3.f7987f = c1976s6;
        c1949q3.f7988s = -1;
        c1949q3.f7980H = "";
        c1949q3.f7981L = "";
        c1949q3.f7982M = C1893l7.f7800c;
        c1949q3.f7983Q = (byte) -1;
        int i12 = this.f7950e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                ((AbstractC1825g) this.f7951f).m4039f();
                c1949q3.f7985d = this.f7951f;
            }
            if ((i12 & 2) != 0) {
                ((AbstractC1825g) this.f7952s).m4039f();
                c1949q3.f7987f = this.f7952s;
            }
            if ((i12 & 4) != 0) {
                c1949q3.f7980H = this.f7947H;
                i11 = 1;
            } else {
                i11 = 0;
            }
            if ((i12 & 8) != 0) {
                c1949q3.f7981L = this.f7948L;
                i11 |= 2;
            }
            if ((i12 & 16) != 0) {
                this.f7949M.m4039f();
                c1949q3.f7982M = this.f7949M;
            }
            c1949q3.f7984c |= i11;
        }
        m4633Y();
        return c1949q3;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4452d0() {
        InterfaceC2036x6 interfaceC2036x6 = this.f7951f;
        if (!((AbstractC1825g) interfaceC2036x6).f7586a) {
            this.f7951f = (InterfaceC2024w6) AbstractC1880k6.m4220L(interfaceC2036x6);
        }
        this.f7950e |= 1;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4453e0() {
        InterfaceC2036x6 interfaceC2036x6 = this.f7952s;
        if (!((AbstractC1825g) interfaceC2036x6).f7586a) {
            this.f7952s = (InterfaceC2024w6) AbstractC1880k6.m4220L(interfaceC2036x6);
        }
        this.f7950e |= 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f0 */
    public final void m4454f0(C1949q3 c1949q3) {
        if (c1949q3 == C1949q3.f7978X) {
            return;
        }
        if (!c1949q3.f7985d.isEmpty()) {
            if (this.f7951f.isEmpty()) {
                InterfaceC2024w6 interfaceC2024w6 = c1949q3.f7985d;
                this.f7951f = interfaceC2024w6;
                ((AbstractC1825g) interfaceC2024w6).m4039f();
                this.f7950e |= 1;
            } else {
                m4452d0();
                ((C1976s6) this.f7951f).addAll(c1949q3.f7985d);
            }
            m4634Z();
        }
        if (!c1949q3.f7987f.isEmpty()) {
            if (this.f7952s.isEmpty()) {
                InterfaceC2024w6 interfaceC2024w7 = c1949q3.f7987f;
                this.f7952s = interfaceC2024w7;
                ((AbstractC1825g) interfaceC2024w7).m4039f();
                this.f7950e |= 2;
            } else {
                m4453e0();
                ((C1976s6) this.f7952s).addAll(c1949q3.f7987f);
            }
            m4634Z();
        }
        if ((c1949q3.f7984c & 1) != 0) {
            this.f7947H = c1949q3.f7980H;
            this.f7950e |= 4;
            m4634Z();
        }
        if (c1949q3.m4486P()) {
            this.f7948L = c1949q3.f7981L;
            this.f7950e |= 8;
            m4634Z();
        }
        if (!c1949q3.f7982M.isEmpty()) {
            if (this.f7949M.isEmpty()) {
                this.f7949M = c1949q3.f7982M;
                this.f7950e |= 16;
            } else {
                if (!this.f7949M.f7586a) {
                    this.f7949M = new C1893l7(this.f7949M);
                }
                this.f7950e |= 16;
                this.f7949M.addAll(c1949q3.f7982M);
            }
            m4634Z();
        }
        mo3865L(c1949q3.f7740b);
        m4634Z();
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8293g0;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m4455g0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 8) {
                            int iMo4382s = abstractC1957r.mo4382s();
                            m4452d0();
                            ((C1976s6) this.f7951f).m4606h(iMo4382s);
                        } else if (iMo4358D == 10) {
                            int iMo4373j = abstractC1957r.mo4373j(abstractC1957r.mo4386w());
                            m4452d0();
                            while (abstractC1957r.mo4369e() > 0) {
                                ((C1976s6) this.f7951f).m4606h(abstractC1957r.mo4382s());
                            }
                            abstractC1957r.mo4372i(iMo4373j);
                        } else if (iMo4358D == 16) {
                            int iMo4382s2 = abstractC1957r.mo4382s();
                            m4453e0();
                            ((C1976s6) this.f7952s).m4606h(iMo4382s2);
                        } else if (iMo4358D == 18) {
                            int iMo4373j2 = abstractC1957r.mo4373j(abstractC1957r.mo4386w());
                            m4453e0();
                            while (abstractC1957r.mo4369e() > 0) {
                                ((C1976s6) this.f7952s).m4606h(abstractC1957r.mo4382s());
                            }
                            abstractC1957r.mo4372i(iMo4373j2);
                        } else if (iMo4358D == 26) {
                            this.f7947H = abstractC1957r.mo4375l();
                            this.f7950e |= 4;
                        } else if (iMo4358D == 34) {
                            this.f7948L = abstractC1957r.mo4375l();
                            this.f7950e |= 8;
                        } else if (iMo4358D == 50) {
                            C1897m c1897mMo4375l = abstractC1957r.mo4375l();
                            if (!this.f7949M.f7586a) {
                                this.f7949M = new C1893l7(this.f7949M);
                            }
                            this.f7950e |= 16;
                            this.f7949M.mo4063g(c1897mMo4375l);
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

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4455g0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1949q3 c1949q3Mo3894t = mo3894t();
        if (c1949q3Mo3894t.mo3882b()) {
            return c1949q3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1949q3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1949q3.f7978X;
    }
}
