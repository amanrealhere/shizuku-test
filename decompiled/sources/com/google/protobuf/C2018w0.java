package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2018w0 extends AbstractC1999u5 {

    /* JADX INFO: renamed from: H */
    public List f8179H;

    /* JADX INFO: renamed from: L */
    public C1875k1 f8180L;

    /* JADX INFO: renamed from: M */
    public C1859i9 f8181M;

    /* JADX INFO: renamed from: Q */
    public int f8182Q;

    /* JADX INFO: renamed from: f */
    public int f8183f;

    /* JADX INFO: renamed from: s */
    public List f8184s;

    public C2018w0() {
        super(null);
        List list = Collections.EMPTY_LIST;
        this.f8184s = list;
        this.f8179H = list;
        this.f8182Q = 1;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1767b1) {
            m4715k0((C1767b1) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4716l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4716l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1767b1) {
            m4715k0((C1767b1) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8298j;
        c1856i6.mo4132c(C1767b1.class, C2018w0.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1767b1.f7426M;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041 A[RETURN] */
    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        C1875k1 c1875k1;
        for (int i11 = 0; i11 < this.f8184s.size(); i11++) {
            if (!((C2033x3) this.f8184s.get(i11)).mo3882b()) {
                return false;
            }
        }
        if ((this.f8183f & 4) != 0) {
            C1859i9 c1859i9 = this.f8181M;
            if (c1859i9 == null) {
                c1875k1 = this.f8180L;
                if (c1875k1 == null) {
                    c1875k1 = C1875k1.f7694X;
                }
            } else {
                c1875k1 = (C1875k1) c1859i9.m4138g();
            }
            if (c1875k1.mo3882b()) {
                if (!m4665e0()) {
                    return true;
                }
            }
        } else if (!m4665e0()) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1767b1 c1767b1Mo3894t = mo3894t();
        if (c1767b1Mo3894t.mo3882b()) {
            return c1767b1Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1767b1Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8296i;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final C1767b1 mo3894t() {
        C1767b1 c1767b1 = new C1767b1(this);
        int i11 = 1;
        c1767b1.f7428H = 1;
        c1767b1.f7429L = (byte) -1;
        if ((this.f8183f & 1) != 0) {
            this.f8184s = Collections.unmodifiableList(this.f8184s);
            this.f8183f &= -2;
        }
        c1767b1.f7431e = this.f8184s;
        if ((this.f8183f & 2) != 0) {
            this.f8179H = Collections.unmodifiableList(this.f8179H);
            this.f8183f &= -3;
        }
        c1767b1.f7432f = this.f8179H;
        int i12 = this.f8183f;
        if (i12 != 0) {
            if ((i12 & 4) != 0) {
                C1859i9 c1859i9 = this.f8181M;
                c1767b1.f7433s = c1859i9 == null ? this.f8180L : (C1875k1) c1859i9.m4134c();
            } else {
                i11 = 0;
            }
            if ((i12 & 8) != 0) {
                c1767b1.f7428H = this.f8182Q;
                i11 |= 2;
            }
            c1767b1.f7430d = i11 | c1767b1.f7430d;
        }
        m4633Y();
        return c1767b1;
    }

    /* JADX INFO: renamed from: k0 */
    public final C2018w0 m4715k0(C1767b1 c1767b1) {
        C1875k1 c1875k1;
        C1875k1 c1875k2;
        if (c1767b1 == C1767b1.f7426M) {
            return this;
        }
        if (!c1767b1.f7431e.isEmpty()) {
            if (this.f8184s.isEmpty()) {
                this.f8184s = c1767b1.f7431e;
                this.f8183f &= -2;
            } else {
                if ((this.f8183f & 1) == 0) {
                    this.f8184s = new ArrayList(this.f8184s);
                    this.f8183f |= 1;
                }
                this.f8184s.addAll(c1767b1.f7431e);
            }
            m4634Z();
        }
        if (!c1767b1.f7432f.isEmpty()) {
            if (this.f8179H.isEmpty()) {
                this.f8179H = c1767b1.f7432f;
                this.f8183f &= -3;
            } else {
                if ((this.f8183f & 2) == 0) {
                    this.f8179H = new ArrayList(this.f8179H);
                    this.f8183f |= 2;
                }
                this.f8179H.addAll(c1767b1.f7432f);
            }
            m4634Z();
        }
        EnumC1754a1 enumC1754a1 = null;
        if (c1767b1.m3926Q()) {
            C1875k1 c1875k1M3925P = c1767b1.m3925P();
            C1859i9 c1859i9 = this.f8181M;
            if (c1859i9 == null) {
                int i11 = this.f8183f;
                if ((i11 & 4) == 0 || (c1875k1 = this.f8180L) == null || c1875k1 == (c1875k2 = C1875k1.f7694X)) {
                    this.f8180L = c1875k1M3925P;
                } else {
                    this.f8183f = i11 | 4;
                    m4634Z();
                    C1859i9 c1859i10 = this.f8181M;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1875k1 c1875k3 = this.f8180L;
                            if (c1875k3 != null) {
                                c1875k2 = c1875k3;
                            }
                        } else {
                            c1875k2 = (C1875k1) c1859i10.m4138g();
                        }
                        this.f8181M = new C1859i9((AbstractC1880k6) c1875k2, m4631U(), this.f8108c);
                        this.f8180L = null;
                    }
                    ((C1791d1) this.f8181M.m4136e()).m3982l0(c1875k1M3925P);
                }
            } else {
                c1859i9.m4140i(c1875k1M3925P);
            }
            if (this.f8180L != null) {
                this.f8183f |= 4;
                m4634Z();
            }
        }
        if (c1767b1.m3927R()) {
            int i12 = c1767b1.f7428H;
            if (i12 == 0) {
                enumC1754a1 = EnumC1754a1.DECLARATION;
            } else if (i12 != 1) {
                EnumC1754a1 enumC1754a2 = EnumC1754a1.DECLARATION;
            } else {
                enumC1754a1 = EnumC1754a1.UNVERIFIED;
            }
            if (enumC1754a1 == null) {
                enumC1754a1 = EnumC1754a1.UNVERIFIED;
            }
            enumC1754a1.getClass();
            this.f8183f |= 8;
            this.f8182Q = enumC1754a1.mo3888a();
            m4634Z();
        }
        m4666f0(c1767b1);
        mo3865L(c1767b1.f7740b);
        m4634Z();
        return this;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m4716l0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1875k1 c1875k1;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D != 18) {
                            EnumC1754a1 enumC1754a1 = null;
                            if (iMo4358D == 24) {
                                int iMo4377n = abstractC1957r.mo4377n();
                                if (iMo4377n == 0) {
                                    enumC1754a1 = EnumC1754a1.DECLARATION;
                                } else if (iMo4377n != 1) {
                                    EnumC1754a1 enumC1754a2 = EnumC1754a1.DECLARATION;
                                } else {
                                    enumC1754a1 = EnumC1754a1.UNVERIFIED;
                                }
                                if (enumC1754a1 == null) {
                                    m4632X(3, iMo4377n);
                                } else {
                                    this.f8182Q = iMo4377n;
                                    this.f8183f |= 8;
                                }
                            } else if (iMo4358D == 402) {
                                C1859i9 c1859i9 = this.f8181M;
                                if (c1859i9 == null) {
                                    if (c1859i9 == null) {
                                        c1875k1 = this.f8180L;
                                        if (c1875k1 == null) {
                                            c1875k1 = C1875k1.f7694X;
                                        }
                                    } else {
                                        c1875k1 = (C1875k1) c1859i9.m4138g();
                                    }
                                    this.f8181M = new C1859i9((AbstractC1880k6) c1875k1, m4631U(), this.f8108c);
                                    this.f8180L = null;
                                }
                                abstractC1957r.mo4385v(this.f8181M.m4136e(), c1795d5);
                                this.f8183f |= 4;
                            } else if (iMo4358D == 7994) {
                                C2033x3 c2033x3 = (C2033x3) abstractC1957r.mo4384u(C2033x3.f8232Y, c1795d5);
                                if ((this.f8183f & 1) == 0) {
                                    this.f8184s = new ArrayList(this.f8184s);
                                    this.f8183f = 1 | this.f8183f;
                                }
                                this.f8184s.add(c2033x3);
                            } else if (!m4667g0(abstractC1957r, c1795d5, iMo4358D)) {
                            }
                        } else {
                            C2054z0 c2054z0 = (C2054z0) abstractC1957r.mo4384u(C2054z0.f8331Q, c1795d5);
                            if ((this.f8183f & 2) == 0) {
                                this.f8179H = new ArrayList(this.f8179H);
                                this.f8183f |= 2;
                            }
                            this.f8179H.add(c2054z0);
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
        m4716l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1767b1 c1767b1Mo3894t = mo3894t();
        if (c1767b1Mo3894t.mo3882b()) {
            return c1767b1Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1767b1Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1767b1.f7426M;
    }
}
