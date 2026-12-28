package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.r2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1960r2 extends AbstractC1999u5 {

    /* JADX INFO: renamed from: H */
    public boolean f8031H;

    /* JADX INFO: renamed from: L */
    public boolean f8032L;

    /* JADX INFO: renamed from: M */
    public boolean f8033M;

    /* JADX INFO: renamed from: Q */
    public boolean f8034Q;

    /* JADX INFO: renamed from: X */
    public C1875k1 f8035X;

    /* JADX INFO: renamed from: Y */
    public C1859i9 f8036Y;

    /* JADX INFO: renamed from: Z */
    public List f8037Z;

    /* JADX INFO: renamed from: f */
    public int f8038f;

    /* JADX INFO: renamed from: s */
    public boolean f8039s;

    public C1960r2() {
        super(null);
        this.f8037Z = Collections.EMPTY_LIST;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1972s2) {
            m4553k0((C1972s2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4554l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4554l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1972s2) {
            m4553k0((C1972s2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8257D;
        c1856i6.mo4132c(C1972s2.class, C1960r2.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1972s2.f8067Y;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:0x0037 A[LOOP:0: B:14:0x0020->B:19:0x0037, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0040 A[SYNTHETIC] */
    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        int i11;
        C1875k1 c1875k1;
        if ((this.f8038f & 32) == 0) {
            for (i11 = 0; i11 < this.f8037Z.size(); i11++) {
                if (!((C2033x3) this.f8037Z.get(i11)).mo3882b()) {
                }
            }
            if (!m4665e0()) {
                return true;
            }
        } else {
            C1859i9 c1859i9 = this.f8036Y;
            if (c1859i9 == null) {
                c1875k1 = this.f8035X;
                if (c1875k1 == null) {
                    c1875k1 = C1875k1.f7694X;
                }
            } else {
                c1875k1 = (C1875k1) c1859i9.m4138g();
            }
            if (c1875k1.mo3882b()) {
                while (i11 < this.f8037Z.size()) {
                    if (!((C2033x3) this.f8037Z.get(i11)).mo3882b()) {
                    }
                }
                if (!m4665e0()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1972s2 c1972s2Mo3894t = mo3894t();
        if (c1972s2Mo3894t.mo3882b()) {
            return c1972s2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1972s2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8256C;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final C1972s2 mo3894t() {
        C1972s2 c1972s2 = new C1972s2(this);
        int i11 = 0;
        c1972s2.f8075e = false;
        c1972s2.f8076f = false;
        c1972s2.f8077s = false;
        c1972s2.f8069H = false;
        c1972s2.f8070L = false;
        c1972s2.f8073X = (byte) -1;
        if ((this.f8038f & 64) != 0) {
            this.f8037Z = Collections.unmodifiableList(this.f8037Z);
            this.f8038f &= -65;
        }
        c1972s2.f8072Q = this.f8037Z;
        int i12 = this.f8038f;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1972s2.f8075e = this.f8039s;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c1972s2.f8076f = this.f8031H;
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                c1972s2.f8077s = this.f8032L;
                i11 |= 4;
            }
            if ((i12 & 8) != 0) {
                c1972s2.f8069H = this.f8033M;
                i11 |= 8;
            }
            if ((i12 & 16) != 0) {
                c1972s2.f8070L = this.f8034Q;
                i11 |= 16;
            }
            if ((i12 & 32) != 0) {
                C1859i9 c1859i9 = this.f8036Y;
                c1972s2.f8071M = c1859i9 == null ? this.f8035X : (C1875k1) c1859i9.m4134c();
                i11 |= 32;
            }
            c1972s2.f8074d = i11 | c1972s2.f8074d;
        }
        m4633Y();
        return c1972s2;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m4553k0(C1972s2 c1972s2) {
        C1875k1 c1875k1;
        C1875k1 c1875k2;
        if (c1972s2 == C1972s2.f8067Y) {
            return;
        }
        if ((c1972s2.f8074d & 1) != 0) {
            this.f8039s = c1972s2.f8075e;
            this.f8038f |= 1;
            m4634Z();
        }
        if (c1972s2.m4604U()) {
            this.f8031H = c1972s2.f8076f;
            this.f8038f |= 2;
            m4634Z();
        }
        if (c1972s2.m4600Q()) {
            this.f8032L = c1972s2.f8077s;
            this.f8038f |= 4;
            m4634Z();
        }
        if (c1972s2.m4603T()) {
            this.f8033M = c1972s2.f8069H;
            this.f8038f |= 8;
            m4634Z();
        }
        if (c1972s2.m4601R()) {
            this.f8034Q = c1972s2.f8070L;
            this.f8038f |= 16;
            m4634Z();
        }
        if (c1972s2.m4602S()) {
            C1875k1 c1875k1M4599P = c1972s2.m4599P();
            C1859i9 c1859i9 = this.f8036Y;
            if (c1859i9 == null) {
                int i11 = this.f8038f;
                if ((i11 & 32) == 0 || (c1875k1 = this.f8035X) == null || c1875k1 == (c1875k2 = C1875k1.f7694X)) {
                    this.f8035X = c1875k1M4599P;
                } else {
                    this.f8038f = i11 | 32;
                    m4634Z();
                    C1859i9 c1859i10 = this.f8036Y;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1875k1 c1875k3 = this.f8035X;
                            if (c1875k3 != null) {
                                c1875k2 = c1875k3;
                            }
                        } else {
                            c1875k2 = (C1875k1) c1859i10.m4138g();
                        }
                        this.f8036Y = new C1859i9((AbstractC1880k6) c1875k2, m4631U(), this.f8108c);
                        this.f8035X = null;
                    }
                    ((C1791d1) this.f8036Y.m4136e()).m3982l0(c1875k1M4599P);
                }
            } else {
                c1859i9.m4140i(c1875k1M4599P);
            }
            if (this.f8035X != null) {
                this.f8038f |= 32;
                m4634Z();
            }
        }
        if (!c1972s2.f8072Q.isEmpty()) {
            if (this.f8037Z.isEmpty()) {
                this.f8037Z = c1972s2.f8072Q;
                this.f8038f &= -65;
            } else {
                if ((this.f8038f & 64) == 0) {
                    this.f8037Z = new ArrayList(this.f8037Z);
                    this.f8038f |= 64;
                }
                this.f8037Z.addAll(c1972s2.f8072Q);
            }
            m4634Z();
        }
        m4666f0(c1972s2);
        mo3865L(c1972s2.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m4554l0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1875k1 c1875k1;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 8) {
                            this.f8039s = abstractC1957r.mo4374k();
                            this.f8038f |= 1;
                        } else if (iMo4358D == 16) {
                            this.f8031H = abstractC1957r.mo4374k();
                            this.f8038f |= 2;
                        } else if (iMo4358D == 24) {
                            this.f8032L = abstractC1957r.mo4374k();
                            this.f8038f |= 4;
                        } else if (iMo4358D == 56) {
                            this.f8033M = abstractC1957r.mo4374k();
                            this.f8038f |= 8;
                        } else if (iMo4358D == 88) {
                            this.f8034Q = abstractC1957r.mo4374k();
                            this.f8038f |= 16;
                        } else if (iMo4358D == 98) {
                            C1859i9 c1859i9 = this.f8036Y;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1875k1 = this.f8035X;
                                    if (c1875k1 == null) {
                                        c1875k1 = C1875k1.f7694X;
                                    }
                                } else {
                                    c1875k1 = (C1875k1) c1859i9.m4138g();
                                }
                                this.f8036Y = new C1859i9((AbstractC1880k6) c1875k1, m4631U(), this.f8108c);
                                this.f8035X = null;
                            }
                            abstractC1957r.mo4385v(this.f8036Y.m4136e(), c1795d5);
                            this.f8038f |= 32;
                        } else if (iMo4358D == 7994) {
                            C2033x3 c2033x3 = (C2033x3) abstractC1957r.mo4384u(C2033x3.f8232Y, c1795d5);
                            if ((this.f8038f & 64) == 0) {
                                this.f8037Z = new ArrayList(this.f8037Z);
                                this.f8038f |= 64;
                            }
                            this.f8037Z.add(c2033x3);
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

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4554l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1972s2 c1972s2Mo3894t = mo3894t();
        if (c1972s2Mo3894t.mo3882b()) {
            return c1972s2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1972s2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1972s2.f8067Y;
    }
}
