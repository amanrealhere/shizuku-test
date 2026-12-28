package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1791d1 extends AbstractC1999u5 {

    /* JADX INFO: renamed from: H */
    public int f7494H;

    /* JADX INFO: renamed from: L */
    public int f7495L;

    /* JADX INFO: renamed from: M */
    public int f7496M;

    /* JADX INFO: renamed from: Q */
    public int f7497Q;

    /* JADX INFO: renamed from: X */
    public int f7498X;

    /* JADX INFO: renamed from: f */
    public int f7499f;

    /* JADX INFO: renamed from: s */
    public int f7500s;

    public C1791d1() {
        super(null);
        this.f7500s = 0;
        this.f7494H = 0;
        this.f7495L = 0;
        this.f7496M = 0;
        this.f7497Q = 0;
        this.f7498X = 0;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1875k1) {
            m3982l0((C1875k1) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3983m0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3983m0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1875k1) {
            m3982l0((C1875k1) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8279Z;
        c1856i6.mo4132c(C1875k1.class, C1791d1.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1875k1.f7694X;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return m4665e0();
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8278Y;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final C1875k1 mo3874z() {
        C1875k1 c1875k1Mo3894t = mo3894t();
        if (c1875k1Mo3894t.mo3882b()) {
            return c1875k1Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1875k1Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public final C1875k1 mo3894t() {
        C1875k1 c1875k1 = new C1875k1(this);
        int i11 = 0;
        c1875k1.f7701e = 0;
        c1875k1.f7702f = 0;
        c1875k1.f7703s = 0;
        c1875k1.f7696H = 0;
        c1875k1.f7697L = 0;
        c1875k1.f7698M = 0;
        c1875k1.f7699Q = (byte) -1;
        int i12 = this.f7499f;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1875k1.f7701e = this.f7500s;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c1875k1.f7702f = this.f7494H;
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                c1875k1.f7703s = this.f7495L;
                i11 |= 4;
            }
            if ((i12 & 8) != 0) {
                c1875k1.f7696H = this.f7496M;
                i11 |= 8;
            }
            if ((i12 & 16) != 0) {
                c1875k1.f7697L = this.f7497Q;
                i11 |= 16;
            }
            if ((i12 & 32) != 0) {
                c1875k1.f7698M = this.f7498X;
                i11 |= 32;
            }
            c1875k1.f7700d = i11 | c1875k1.f7700d;
        }
        m4633Y();
        return c1875k1;
    }

    /* JADX INFO: renamed from: l0 */
    public final C1791d1 m3982l0(C1875k1 c1875k1) {
        if (c1875k1 == C1875k1.f7694X) {
            return this;
        }
        if ((c1875k1.f7700d & 1) != 0) {
            EnumC1815f1 enumC1815f1M4027b = EnumC1815f1.m4027b(c1875k1.f7701e);
            if (enumC1815f1M4027b == null) {
                enumC1815f1M4027b = EnumC1815f1.FIELD_PRESENCE_UNKNOWN;
            }
            enumC1815f1M4027b.getClass();
            this.f7499f |= 1;
            this.f7500s = enumC1815f1M4027b.mo3888a();
            m4634Z();
        }
        if (c1875k1.m4178P()) {
            EnumC1803e1 enumC1803e1M4001b = EnumC1803e1.m4001b(c1875k1.f7702f);
            if (enumC1803e1M4001b == null) {
                enumC1803e1M4001b = EnumC1803e1.ENUM_TYPE_UNKNOWN;
            }
            enumC1803e1M4001b.getClass();
            this.f7499f |= 2;
            this.f7494H = enumC1803e1M4001b.mo3888a();
            m4634Z();
        }
        if (c1875k1.m4181S()) {
            EnumC1851i1 enumC1851i1M4111b = EnumC1851i1.m4111b(c1875k1.f7703s);
            if (enumC1851i1M4111b == null) {
                enumC1851i1M4111b = EnumC1851i1.REPEATED_FIELD_ENCODING_UNKNOWN;
            }
            m3984n0(enumC1851i1M4111b);
        }
        if (c1875k1.m4182T()) {
            EnumC1863j1 enumC1863j1M4159b = EnumC1863j1.m4159b(c1875k1.f7696H);
            if (enumC1863j1M4159b == null) {
                enumC1863j1M4159b = EnumC1863j1.UTF8_VALIDATION_UNKNOWN;
            }
            enumC1863j1M4159b.getClass();
            this.f7499f |= 8;
            this.f7496M = enumC1863j1M4159b.mo3888a();
            m4634Z();
        }
        if (c1875k1.m4180R()) {
            EnumC1839h1 enumC1839h1M4070b = EnumC1839h1.m4070b(c1875k1.f7697L);
            if (enumC1839h1M4070b == null) {
                enumC1839h1M4070b = EnumC1839h1.MESSAGE_ENCODING_UNKNOWN;
            }
            enumC1839h1M4070b.getClass();
            this.f7499f |= 16;
            this.f7497Q = enumC1839h1M4070b.mo3888a();
            m4634Z();
        }
        if (c1875k1.m4179Q()) {
            EnumC1827g1 enumC1827g1M4040b = EnumC1827g1.m4040b(c1875k1.f7698M);
            if (enumC1827g1M4040b == null) {
                enumC1827g1M4040b = EnumC1827g1.JSON_FORMAT_UNKNOWN;
            }
            enumC1827g1M4040b.getClass();
            this.f7499f |= 32;
            this.f7498X = enumC1827g1M4040b.mo3888a();
            m4634Z();
        }
        m4666f0(c1875k1);
        mo3865L(c1875k1.f7740b);
        m4634Z();
        return this;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m3983m0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 8) {
                            int iMo4377n = abstractC1957r.mo4377n();
                            if (EnumC1815f1.m4027b(iMo4377n) == null) {
                                m4632X(1, iMo4377n);
                            } else {
                                this.f7500s = iMo4377n;
                                this.f7499f |= 1;
                            }
                        } else if (iMo4358D == 16) {
                            int iMo4377n2 = abstractC1957r.mo4377n();
                            if (EnumC1803e1.m4001b(iMo4377n2) == null) {
                                m4632X(2, iMo4377n2);
                            } else {
                                this.f7494H = iMo4377n2;
                                this.f7499f |= 2;
                            }
                        } else if (iMo4358D == 24) {
                            int iMo4377n3 = abstractC1957r.mo4377n();
                            if (EnumC1851i1.m4111b(iMo4377n3) == null) {
                                m4632X(3, iMo4377n3);
                            } else {
                                this.f7495L = iMo4377n3;
                                this.f7499f |= 4;
                            }
                        } else if (iMo4358D == 32) {
                            int iMo4377n4 = abstractC1957r.mo4377n();
                            if (EnumC1863j1.m4159b(iMo4377n4) == null) {
                                m4632X(4, iMo4377n4);
                            } else {
                                this.f7496M = iMo4377n4;
                                this.f7499f |= 8;
                            }
                        } else if (iMo4358D == 40) {
                            int iMo4377n5 = abstractC1957r.mo4377n();
                            if (EnumC1839h1.m4070b(iMo4377n5) == null) {
                                m4632X(5, iMo4377n5);
                            } else {
                                this.f7497Q = iMo4377n5;
                                this.f7499f |= 16;
                            }
                        } else if (iMo4358D == 48) {
                            int iMo4377n6 = abstractC1957r.mo4377n();
                            if (EnumC1827g1.m4040b(iMo4377n6) == null) {
                                m4632X(6, iMo4377n6);
                            } else {
                                this.f7498X = iMo4377n6;
                                this.f7499f |= 32;
                            }
                        } else if (!m4667g0(abstractC1957r, c1795d5, iMo4358D)) {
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

    /* JADX INFO: renamed from: n0 */
    public final void m3984n0(EnumC1851i1 enumC1851i1) {
        enumC1851i1.getClass();
        this.f7499f |= 4;
        this.f7495L = enumC1851i1.mo3888a();
        m4634Z();
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m3983m0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1875k1.f7694X;
    }
}
