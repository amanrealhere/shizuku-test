package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.k3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1877k3 extends AbstractC1999u5 {

    /* JADX INFO: renamed from: H */
    public C1859i9 f7720H;

    /* JADX INFO: renamed from: L */
    public boolean f7721L;

    /* JADX INFO: renamed from: M */
    public List f7722M;

    /* JADX INFO: renamed from: f */
    public int f7723f;

    /* JADX INFO: renamed from: s */
    public C1875k1 f7724s;

    public C1877k3() {
        super(null);
        this.f7722M = Collections.EMPTY_LIST;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1889l3) {
            m4192k0((C1889l3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4193l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4193l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1889l3) {
            m4192k0((C1889l3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8271R;
        c1856i6.mo4132c(C1889l3.class, C1877k3.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1889l3.f7779L;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:0x0037 A[LOOP:0: B:14:0x0020->B:19:0x0037, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0040 A[SYNTHETIC] */
    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        int i11;
        C1875k1 c1875k1;
        if ((this.f7723f & 1) == 0) {
            for (i11 = 0; i11 < this.f7722M.size(); i11++) {
                if (!((C2033x3) this.f7722M.get(i11)).mo3882b()) {
                }
            }
            if (!m4665e0()) {
                return true;
            }
        } else {
            C1859i9 c1859i9 = this.f7720H;
            if (c1859i9 == null) {
                c1875k1 = this.f7724s;
                if (c1875k1 == null) {
                    c1875k1 = C1875k1.f7694X;
                }
            } else {
                c1875k1 = (C1875k1) c1859i9.m4138g();
            }
            if (c1875k1.mo3882b()) {
                while (i11 < this.f7722M.size()) {
                    if (!((C2033x3) this.f7722M.get(i11)).mo3882b()) {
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
        C1889l3 c1889l3Mo3894t = mo3894t();
        if (c1889l3Mo3894t.mo3882b()) {
            return c1889l3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1889l3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8270Q;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final C1889l3 mo3894t() {
        C1889l3 c1889l3 = new C1889l3(this);
        int i11 = 0;
        c1889l3.f7784f = false;
        c1889l3.f7781H = (byte) -1;
        if ((this.f7723f & 4) != 0) {
            this.f7722M = Collections.unmodifiableList(this.f7722M);
            this.f7723f &= -5;
        }
        c1889l3.f7785s = this.f7722M;
        int i12 = this.f7723f;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                C1859i9 c1859i9 = this.f7720H;
                c1889l3.f7783e = c1859i9 == null ? this.f7724s : (C1875k1) c1859i9.m4134c();
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c1889l3.f7784f = this.f7721L;
                i11 |= 2;
            }
            c1889l3.f7782d = i11 | c1889l3.f7782d;
        }
        m4633Y();
        return c1889l3;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m4192k0(C1889l3 c1889l3) {
        C1875k1 c1875k1;
        C1875k1 c1875k2;
        if (c1889l3 == C1889l3.f7779L) {
            return;
        }
        if (c1889l3.m4258R()) {
            C1875k1 c1875k1M4256P = c1889l3.m4256P();
            C1859i9 c1859i9 = this.f7720H;
            if (c1859i9 == null) {
                int i11 = this.f7723f;
                if ((i11 & 1) == 0 || (c1875k1 = this.f7724s) == null || c1875k1 == (c1875k2 = C1875k1.f7694X)) {
                    this.f7724s = c1875k1M4256P;
                } else {
                    this.f7723f = i11 | 1;
                    m4634Z();
                    C1859i9 c1859i10 = this.f7720H;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1875k1 c1875k3 = this.f7724s;
                            if (c1875k3 != null) {
                                c1875k2 = c1875k3;
                            }
                        } else {
                            c1875k2 = (C1875k1) c1859i10.m4138g();
                        }
                        this.f7720H = new C1859i9((AbstractC1880k6) c1875k2, m4631U(), this.f8108c);
                        this.f7724s = null;
                    }
                    ((C1791d1) this.f7720H.m4136e()).m3982l0(c1875k1M4256P);
                }
            } else {
                c1859i9.m4140i(c1875k1M4256P);
            }
            if (this.f7724s != null) {
                this.f7723f |= 1;
                m4634Z();
            }
        }
        if (c1889l3.m4257Q()) {
            this.f7721L = c1889l3.f7784f;
            this.f7723f |= 2;
            m4634Z();
        }
        if (!c1889l3.f7785s.isEmpty()) {
            if (this.f7722M.isEmpty()) {
                this.f7722M = c1889l3.f7785s;
                this.f7723f &= -5;
            } else {
                if ((this.f7723f & 4) == 0) {
                    this.f7722M = new ArrayList(this.f7722M);
                    this.f7723f |= 4;
                }
                this.f7722M.addAll(c1889l3.f7785s);
            }
            m4634Z();
        }
        m4666f0(c1889l3);
        mo3865L(c1889l3.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m4193l0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1875k1 c1875k1;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 264) {
                            this.f7721L = abstractC1957r.mo4374k();
                            this.f7723f |= 2;
                        } else if (iMo4358D == 274) {
                            C1859i9 c1859i9 = this.f7720H;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1875k1 = this.f7724s;
                                    if (c1875k1 == null) {
                                        c1875k1 = C1875k1.f7694X;
                                    }
                                } else {
                                    c1875k1 = (C1875k1) c1859i9.m4138g();
                                }
                                this.f7720H = new C1859i9((AbstractC1880k6) c1875k1, m4631U(), this.f8108c);
                                this.f7724s = null;
                            }
                            abstractC1957r.mo4385v(this.f7720H.m4136e(), c1795d5);
                            this.f7723f |= 1;
                        } else if (iMo4358D == 7994) {
                            C2033x3 c2033x3 = (C2033x3) abstractC1957r.mo4384u(C2033x3.f8232Y, c1795d5);
                            if ((this.f7723f & 4) == 0) {
                                this.f7722M = new ArrayList(this.f7722M);
                                this.f7723f |= 4;
                            }
                            this.f7722M.add(c2033x3);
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
        m4193l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1889l3 c1889l3Mo3894t = mo3894t();
        if (c1889l3Mo3894t.mo3882b()) {
            return c1889l3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1889l3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1889l3.f7779L;
    }
}
