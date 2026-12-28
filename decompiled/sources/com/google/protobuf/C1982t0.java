package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1982t0 extends AbstractC1999u5 {

    /* JADX INFO: renamed from: H */
    public C1875k1 f8089H;

    /* JADX INFO: renamed from: L */
    public C1859i9 f8090L;

    /* JADX INFO: renamed from: M */
    public boolean f8091M;

    /* JADX INFO: renamed from: Q */
    public C1804e2 f8092Q;

    /* JADX INFO: renamed from: X */
    public C1859i9 f8093X;

    /* JADX INFO: renamed from: Y */
    public List f8094Y;

    /* JADX INFO: renamed from: f */
    public int f8095f;

    /* JADX INFO: renamed from: s */
    public boolean f8096s;

    public C1982t0() {
        super(null);
        this.f8094Y = Collections.EMPTY_LIST;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1994u0) {
            m4624l0((C1994u0) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4625m0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4625m0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1994u0) {
            m4624l0((C1994u0) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8269P;
        c1856i6.mo4132c(C1994u0.class, C1982t0.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1994u0.f8115Q;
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
        if ((this.f8095f & 2) == 0) {
            for (i11 = 0; i11 < this.f8094Y.size(); i11++) {
                if (!((C2033x3) this.f8094Y.get(i11)).mo3882b()) {
                }
            }
            if (!m4665e0()) {
                return true;
            }
        } else {
            C1859i9 c1859i9 = this.f8090L;
            if (c1859i9 == null) {
                c1875k1 = this.f8089H;
                if (c1875k1 == null) {
                    c1875k1 = C1875k1.f7694X;
                }
            } else {
                c1875k1 = (C1875k1) c1859i9.m4138g();
            }
            if (c1875k1.mo3882b()) {
                while (i11 < this.f8094Y.size()) {
                    if (!((C2033x3) this.f8094Y.get(i11)).mo3882b()) {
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
        C1994u0 c1994u0Mo3894t = mo3894t();
        if (c1994u0Mo3894t.mo3882b()) {
            return c1994u0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1994u0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8268O;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final C1994u0 mo3894t() {
        C1994u0 c1994u0 = new C1994u0(this);
        int i11 = 0;
        c1994u0.f8121e = false;
        c1994u0.f8123s = false;
        c1994u0.f8119M = (byte) -1;
        if ((this.f8095f & 16) != 0) {
            this.f8094Y = Collections.unmodifiableList(this.f8094Y);
            this.f8095f &= -17;
        }
        c1994u0.f8118L = this.f8094Y;
        int i12 = this.f8095f;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1994u0.f8121e = this.f8096s;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                C1859i9 c1859i9 = this.f8090L;
                c1994u0.f8122f = c1859i9 == null ? this.f8089H : (C1875k1) c1859i9.m4134c();
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                c1994u0.f8123s = this.f8091M;
                i11 |= 4;
            }
            if ((i12 & 8) != 0) {
                C1859i9 c1859i10 = this.f8093X;
                c1994u0.f8117H = c1859i10 == null ? this.f8092Q : (C1804e2) c1859i10.m4134c();
                i11 |= 8;
            }
            c1994u0.f8120d = i11 | c1994u0.f8120d;
        }
        m4633Y();
        return c1994u0;
    }

    /* JADX INFO: renamed from: k0 */
    public final C1859i9 m4623k0() {
        C1804e2 c1804e2;
        C1859i9 c1859i9 = this.f8093X;
        if (c1859i9 == null) {
            if (c1859i9 == null) {
                c1804e2 = this.f8092Q;
                if (c1804e2 == null) {
                    c1804e2 = C1804e2.f7539L;
                }
            } else {
                c1804e2 = (C1804e2) c1859i9.m4138g();
            }
            this.f8093X = new C1859i9((AbstractC1880k6) c1804e2, m4631U(), this.f8108c);
            this.f8092Q = null;
        }
        return this.f8093X;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m4624l0(C1994u0 c1994u0) {
        C1804e2 c1804e2;
        C1875k1 c1875k1;
        C1875k1 c1875k2;
        if (c1994u0 == C1994u0.f8115Q) {
            return;
        }
        if ((c1994u0.f8120d & 1) != 0) {
            this.f8096s = c1994u0.f8121e;
            this.f8095f |= 1;
            m4634Z();
        }
        if (c1994u0.m4653T()) {
            C1875k1 c1875k1M4650Q = c1994u0.m4650Q();
            C1859i9 c1859i9 = this.f8090L;
            if (c1859i9 == null) {
                int i11 = this.f8095f;
                if ((i11 & 2) == 0 || (c1875k1 = this.f8089H) == null || c1875k1 == (c1875k2 = C1875k1.f7694X)) {
                    this.f8089H = c1875k1M4650Q;
                } else {
                    this.f8095f = i11 | 2;
                    m4634Z();
                    C1859i9 c1859i10 = this.f8090L;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1875k1 c1875k3 = this.f8089H;
                            if (c1875k3 != null) {
                                c1875k2 = c1875k3;
                            }
                        } else {
                            c1875k2 = (C1875k1) c1859i10.m4138g();
                        }
                        this.f8090L = new C1859i9((AbstractC1880k6) c1875k2, m4631U(), this.f8108c);
                        this.f8089H = null;
                    }
                    ((C1791d1) this.f8090L.m4136e()).m3982l0(c1875k1M4650Q);
                }
            } else {
                c1859i9.m4140i(c1875k1M4650Q);
            }
            if (this.f8089H != null) {
                this.f8095f |= 2;
                m4634Z();
            }
        }
        if (c1994u0.m4651R()) {
            this.f8091M = c1994u0.f8123s;
            this.f8095f |= 4;
            m4634Z();
        }
        if (c1994u0.m4652S()) {
            C1804e2 c1804e2M4649P = c1994u0.m4649P();
            C1859i9 c1859i11 = this.f8093X;
            if (c1859i11 == null) {
                int i12 = this.f8095f;
                if ((i12 & 8) == 0 || (c1804e2 = this.f8092Q) == null || c1804e2 == C1804e2.f7539L) {
                    this.f8092Q = c1804e2M4649P;
                } else {
                    this.f8095f = i12 | 8;
                    m4634Z();
                    ((C1792d2) m4623k0().m4136e()).m3986d0(c1804e2M4649P);
                }
            } else {
                c1859i11.m4140i(c1804e2M4649P);
            }
            if (this.f8092Q != null) {
                this.f8095f |= 8;
                m4634Z();
            }
        }
        if (!c1994u0.f8118L.isEmpty()) {
            if (this.f8094Y.isEmpty()) {
                this.f8094Y = c1994u0.f8118L;
                this.f8095f &= -17;
            } else {
                if ((this.f8095f & 16) == 0) {
                    this.f8094Y = new ArrayList(this.f8094Y);
                    this.f8095f |= 16;
                }
                this.f8094Y.addAll(c1994u0.f8118L);
            }
            m4634Z();
        }
        m4666f0(c1994u0);
        mo3865L(c1994u0.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: m0 */
    public final void m4625m0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1875k1 c1875k1;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 8) {
                            this.f8096s = abstractC1957r.mo4374k();
                            this.f8095f |= 1;
                        } else if (iMo4358D == 18) {
                            C1859i9 c1859i9 = this.f8090L;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1875k1 = this.f8089H;
                                    if (c1875k1 == null) {
                                        c1875k1 = C1875k1.f7694X;
                                    }
                                } else {
                                    c1875k1 = (C1875k1) c1859i9.m4138g();
                                }
                                this.f8090L = new C1859i9((AbstractC1880k6) c1875k1, m4631U(), this.f8108c);
                                this.f8089H = null;
                            }
                            abstractC1957r.mo4385v(this.f8090L.m4136e(), c1795d5);
                            this.f8095f |= 2;
                        } else if (iMo4358D == 24) {
                            this.f8091M = abstractC1957r.mo4374k();
                            this.f8095f |= 4;
                        } else if (iMo4358D == 34) {
                            abstractC1957r.mo4385v(m4623k0().m4136e(), c1795d5);
                            this.f8095f |= 8;
                        } else if (iMo4358D == 7994) {
                            C2033x3 c2033x3 = (C2033x3) abstractC1957r.mo4384u(C2033x3.f8232Y, c1795d5);
                            if ((this.f8095f & 16) == 0) {
                                this.f8094Y = new ArrayList(this.f8094Y);
                                this.f8095f |= 16;
                            }
                            this.f8094Y.add(c2033x3);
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
        m4625m0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1994u0 c1994u0Mo3894t = mo3894t();
        if (c1994u0Mo3894t.mo3882b()) {
            return c1994u0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1994u0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1994u0.f8115Q;
    }
}
