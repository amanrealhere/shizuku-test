package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1910n0 extends AbstractC1999u5 {

    /* JADX INFO: renamed from: H */
    public boolean f7829H;

    /* JADX INFO: renamed from: L */
    public boolean f7830L;

    /* JADX INFO: renamed from: M */
    public C1875k1 f7831M;

    /* JADX INFO: renamed from: Q */
    public C1859i9 f7832Q;

    /* JADX INFO: renamed from: X */
    public List f7833X;

    /* JADX INFO: renamed from: f */
    public int f7834f;

    /* JADX INFO: renamed from: s */
    public boolean f7835s;

    public C1910n0() {
        super(null);
        this.f7833X = Collections.EMPTY_LIST;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1922o0) {
            m4320k0((C1922o0) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4321l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4321l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1922o0) {
            m4320k0((C1922o0) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8267N;
        c1856i6.mo4132c(C1922o0.class, C1910n0.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1922o0.f7877Q;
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
        if ((this.f7834f & 8) == 0) {
            for (i11 = 0; i11 < this.f7833X.size(); i11++) {
                if (!((C2033x3) this.f7833X.get(i11)).mo3882b()) {
                }
            }
            if (!m4665e0()) {
                return true;
            }
        } else {
            C1859i9 c1859i9 = this.f7832Q;
            if (c1859i9 == null) {
                c1875k1 = this.f7831M;
                if (c1875k1 == null) {
                    c1875k1 = C1875k1.f7694X;
                }
            } else {
                c1875k1 = (C1875k1) c1859i9.m4138g();
            }
            if (c1875k1.mo3882b()) {
                while (i11 < this.f7833X.size()) {
                    if (!((C2033x3) this.f7833X.get(i11)).mo3882b()) {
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
        C1922o0 c1922o0Mo3894t = mo3894t();
        if (c1922o0Mo3894t.mo3882b()) {
            return c1922o0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1922o0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8266M;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final C1922o0 mo3894t() {
        C1922o0 c1922o0 = new C1922o0(this);
        int i11 = 0;
        c1922o0.f7883e = false;
        c1922o0.f7884f = false;
        c1922o0.f7885s = false;
        c1922o0.f7881M = (byte) -1;
        if ((this.f7834f & 16) != 0) {
            this.f7833X = Collections.unmodifiableList(this.f7833X);
            this.f7834f &= -17;
        }
        c1922o0.f7880L = this.f7833X;
        int i12 = this.f7834f;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1922o0.f7883e = this.f7835s;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c1922o0.f7884f = this.f7829H;
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                c1922o0.f7885s = this.f7830L;
                i11 |= 4;
            }
            if ((i12 & 8) != 0) {
                C1859i9 c1859i9 = this.f7832Q;
                c1922o0.f7879H = c1859i9 == null ? this.f7831M : (C1875k1) c1859i9.m4134c();
                i11 |= 8;
            }
            c1922o0.f7882d = i11 | c1922o0.f7882d;
        }
        m4633Y();
        return c1922o0;
    }

    /* JADX INFO: renamed from: k0 */
    public final C1910n0 m4320k0(C1922o0 c1922o0) {
        C1875k1 c1875k1;
        C1875k1 c1875k2;
        if (c1922o0 == C1922o0.f7877Q) {
            return this;
        }
        if ((c1922o0.f7882d & 1) != 0) {
            this.f7835s = c1922o0.f7883e;
            this.f7834f |= 1;
            m4634Z();
        }
        if (c1922o0.m4391Q()) {
            this.f7829H = c1922o0.f7884f;
            this.f7834f |= 2;
            m4634Z();
        }
        if (c1922o0.m4392R()) {
            this.f7830L = c1922o0.f7885s;
            this.f7834f |= 4;
            m4634Z();
        }
        if (c1922o0.m4393S()) {
            C1875k1 c1875k1M4390P = c1922o0.m4390P();
            C1859i9 c1859i9 = this.f7832Q;
            if (c1859i9 == null) {
                int i11 = this.f7834f;
                if ((i11 & 8) == 0 || (c1875k1 = this.f7831M) == null || c1875k1 == (c1875k2 = C1875k1.f7694X)) {
                    this.f7831M = c1875k1M4390P;
                } else {
                    this.f7834f = i11 | 8;
                    m4634Z();
                    C1859i9 c1859i10 = this.f7832Q;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1875k1 c1875k3 = this.f7831M;
                            if (c1875k3 != null) {
                                c1875k2 = c1875k3;
                            }
                        } else {
                            c1875k2 = (C1875k1) c1859i10.m4138g();
                        }
                        this.f7832Q = new C1859i9((AbstractC1880k6) c1875k2, m4631U(), this.f8108c);
                        this.f7831M = null;
                    }
                    ((C1791d1) this.f7832Q.m4136e()).m3982l0(c1875k1M4390P);
                }
            } else {
                c1859i9.m4140i(c1875k1M4390P);
            }
            if (this.f7831M != null) {
                this.f7834f |= 8;
                m4634Z();
            }
        }
        if (!c1922o0.f7880L.isEmpty()) {
            if (this.f7833X.isEmpty()) {
                this.f7833X = c1922o0.f7880L;
                this.f7834f &= -17;
            } else {
                if ((this.f7834f & 16) == 0) {
                    this.f7833X = new ArrayList(this.f7833X);
                    this.f7834f |= 16;
                }
                this.f7833X.addAll(c1922o0.f7880L);
            }
            m4634Z();
        }
        m4666f0(c1922o0);
        mo3865L(c1922o0.f7740b);
        m4634Z();
        return this;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m4321l0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1875k1 c1875k1;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 16) {
                            this.f7835s = abstractC1957r.mo4374k();
                            this.f7834f |= 1;
                        } else if (iMo4358D == 24) {
                            this.f7829H = abstractC1957r.mo4374k();
                            this.f7834f |= 2;
                        } else if (iMo4358D == 48) {
                            this.f7830L = abstractC1957r.mo4374k();
                            this.f7834f |= 4;
                        } else if (iMo4358D == 58) {
                            C1859i9 c1859i9 = this.f7832Q;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1875k1 = this.f7831M;
                                    if (c1875k1 == null) {
                                        c1875k1 = C1875k1.f7694X;
                                    }
                                } else {
                                    c1875k1 = (C1875k1) c1859i9.m4138g();
                                }
                                this.f7832Q = new C1859i9((AbstractC1880k6) c1875k1, m4631U(), this.f8108c);
                                this.f7831M = null;
                            }
                            abstractC1957r.mo4385v(this.f7832Q.m4136e(), c1795d5);
                            this.f7834f |= 8;
                        } else if (iMo4358D == 7994) {
                            C2033x3 c2033x3 = (C2033x3) abstractC1957r.mo4384u(C2033x3.f8232Y, c1795d5);
                            if ((this.f7834f & 16) == 0) {
                                this.f7833X = new ArrayList(this.f7833X);
                                this.f7834f |= 16;
                            }
                            this.f7833X.add(c2033x3);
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
        m4321l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1922o0 c1922o0Mo3894t = mo3894t();
        if (c1922o0Mo3894t.mo3882b()) {
            return c1922o0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1922o0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1922o0.f7877Q;
    }
}
