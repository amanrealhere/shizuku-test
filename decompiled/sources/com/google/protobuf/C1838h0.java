package com.google.protobuf;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1838h0 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public C1922o0 f7600H;

    /* JADX INFO: renamed from: L */
    public C1859i9 f7601L;

    /* JADX INFO: renamed from: M */
    public List f7602M;

    /* JADX INFO: renamed from: Q */
    public C1893l7 f7603Q;

    /* JADX INFO: renamed from: e */
    public int f7604e;

    /* JADX INFO: renamed from: f */
    public Serializable f7605f;

    /* JADX INFO: renamed from: s */
    public List f7606s;

    public C1838h0() {
        super(null);
        this.f7605f = "";
        List list = Collections.EMPTY_LIST;
        this.f7606s = list;
        this.f7602M = list;
        this.f7603Q = C1893l7.f7800c;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        m4067d0(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4069f0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4069f0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        m4067d0(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8306r;
        c1856i6.mo4132c(C1886l0.class, C1838h0.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1886l0.f7753M;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        C1922o0 c1922o0;
        for (int i11 = 0; i11 < this.f7606s.size(); i11++) {
            if (((C1958r0) this.f7606s.get(i11)).mo3882b()) {
            }
        }
        if ((this.f7604e & 4) == 0) {
            return true;
        }
        C1859i9 c1859i9 = this.f7601L;
        if (c1859i9 == null) {
            c1922o0 = this.f7600H;
            if (c1922o0 == null) {
                c1922o0 = C1922o0.f7877Q;
            }
        } else {
            c1922o0 = (C1922o0) c1859i9.m4138g();
        }
        return c1922o0.mo3882b();
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1886l0 c1886l0Mo3894t = mo3894t();
        if (c1886l0Mo3894t.mo3882b()) {
            return c1886l0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1886l0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1886l0 mo3894t() {
        int i11;
        C1886l0 c1886l0 = new C1886l0(this);
        c1886l0.f7758d = "";
        c1886l0.f7755H = C1893l7.f7800c;
        c1886l0.f7756L = (byte) -1;
        if ((this.f7604e & 2) != 0) {
            this.f7606s = Collections.unmodifiableList(this.f7606s);
            this.f7604e &= -3;
        }
        c1886l0.f7759e = this.f7606s;
        if ((this.f7604e & 8) != 0) {
            this.f7602M = Collections.unmodifiableList(this.f7602M);
            this.f7604e &= -9;
        }
        c1886l0.f7761s = this.f7602M;
        int i12 = this.f7604e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1886l0.f7758d = this.f7605f;
                i11 = 1;
            } else {
                i11 = 0;
            }
            if ((i12 & 4) != 0) {
                C1859i9 c1859i9 = this.f7601L;
                c1886l0.f7760f = c1859i9 == null ? this.f7600H : (C1922o0) c1859i9.m4134c();
                i11 |= 2;
            }
            if ((i12 & 16) != 0) {
                this.f7603Q.m4039f();
                c1886l0.f7755H = this.f7603Q;
            }
            c1886l0.f7757c |= i11;
        }
        m4633Y();
        return c1886l0;
    }

    /* JADX INFO: renamed from: d0 */
    public final C1838h0 m4067d0(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1886l0) {
            m4068e0((C1886l0) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4068e0(C1886l0 c1886l0) {
        C1922o0 c1922o0;
        C1922o0 c1922o1;
        if (c1886l0 == C1886l0.f7753M) {
            return;
        }
        if ((c1886l0.f7757c & 1) != 0) {
            this.f7605f = c1886l0.f7758d;
            this.f7604e |= 1;
            m4634Z();
        }
        if (!c1886l0.f7759e.isEmpty()) {
            if (this.f7606s.isEmpty()) {
                this.f7606s = c1886l0.f7759e;
                this.f7604e &= -3;
            } else {
                if ((this.f7604e & 2) == 0) {
                    this.f7606s = new ArrayList(this.f7606s);
                    this.f7604e |= 2;
                }
                this.f7606s.addAll(c1886l0.f7759e);
            }
            m4634Z();
        }
        if (c1886l0.m4243P()) {
            C1922o0 c1922o0M4242O = c1886l0.m4242O();
            C1859i9 c1859i9 = this.f7601L;
            if (c1859i9 == null) {
                int i11 = this.f7604e;
                if ((i11 & 4) == 0 || (c1922o0 = this.f7600H) == null || c1922o0 == (c1922o1 = C1922o0.f7877Q)) {
                    this.f7600H = c1922o0M4242O;
                } else {
                    this.f7604e = i11 | 4;
                    m4634Z();
                    C1859i9 c1859i10 = this.f7601L;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1922o0 c1922o2 = this.f7600H;
                            if (c1922o2 != null) {
                                c1922o1 = c1922o2;
                            }
                        } else {
                            c1922o1 = (C1922o0) c1859i10.m4138g();
                        }
                        this.f7601L = new C1859i9((AbstractC1880k6) c1922o1, m4631U(), this.f8108c);
                        this.f7600H = null;
                    }
                    ((C1910n0) this.f7601L.m4136e()).m4320k0(c1922o0M4242O);
                }
            } else {
                c1859i9.m4140i(c1922o0M4242O);
            }
            if (this.f7600H != null) {
                this.f7604e |= 4;
                m4634Z();
            }
        }
        if (!c1886l0.f7761s.isEmpty()) {
            if (this.f7602M.isEmpty()) {
                this.f7602M = c1886l0.f7761s;
                this.f7604e &= -9;
            } else {
                if ((this.f7604e & 8) == 0) {
                    this.f7602M = new ArrayList(this.f7602M);
                    this.f7604e |= 8;
                }
                this.f7602M.addAll(c1886l0.f7761s);
            }
            m4634Z();
        }
        if (!c1886l0.f7755H.isEmpty()) {
            if (this.f7603Q.isEmpty()) {
                this.f7603Q = c1886l0.f7755H;
                this.f7604e |= 16;
            } else {
                if (!this.f7603Q.f7586a) {
                    this.f7603Q = new C1893l7(this.f7603Q);
                }
                this.f7604e |= 16;
                this.f7603Q.addAll(c1886l0.f7755H);
            }
            m4634Z();
        }
        mo3865L(c1886l0.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m4069f0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1922o0 c1922o0;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 10) {
                            this.f7605f = abstractC1957r.mo4375l();
                            this.f7604e |= 1;
                        } else if (iMo4358D == 18) {
                            C1958r0 c1958r0 = (C1958r0) abstractC1957r.mo4384u(C1958r0.f8025L, c1795d5);
                            if ((this.f7604e & 2) == 0) {
                                this.f7606s = new ArrayList(this.f7606s);
                                this.f7604e |= 2;
                            }
                            this.f7606s.add(c1958r0);
                        } else if (iMo4358D == 26) {
                            C1859i9 c1859i9 = this.f7601L;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1922o0 = this.f7600H;
                                    if (c1922o0 == null) {
                                        c1922o0 = C1922o0.f7877Q;
                                    }
                                } else {
                                    c1922o0 = (C1922o0) c1859i9.m4138g();
                                }
                                this.f7601L = new C1859i9((AbstractC1880k6) c1922o0, m4631U(), this.f8108c);
                                this.f7600H = null;
                            }
                            abstractC1957r.mo4385v(this.f7601L.m4136e(), c1795d5);
                            this.f7604e |= 4;
                        } else if (iMo4358D == 34) {
                            C1874k0 c1874k0 = (C1874k0) abstractC1957r.mo4384u(C1874k0.f7688H, c1795d5);
                            if ((this.f7604e & 8) == 0) {
                                this.f7602M = new ArrayList(this.f7602M);
                                this.f7604e |= 8;
                            }
                            this.f7602M.add(c1874k0);
                        } else if (iMo4358D == 42) {
                            C1897m c1897mMo4375l = abstractC1957r.mo4375l();
                            if (!this.f7603Q.f7586a) {
                                this.f7603Q = new C1893l7(this.f7603Q);
                            }
                            this.f7604e |= 16;
                            this.f7603Q.mo4063g(c1897mMo4375l);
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
        return AbstractC2045y3.f8305q;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4069f0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1886l0 c1886l0Mo3894t = mo3894t();
        if (c1886l0Mo3894t.mo3882b()) {
            return c1886l0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1886l0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1886l0.f7753M;
    }
}
