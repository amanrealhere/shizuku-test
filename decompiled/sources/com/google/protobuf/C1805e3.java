package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.e3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1805e3 extends AbstractC1999u5 {

    /* JADX INFO: renamed from: H */
    public C1859i9 f7547H;

    /* JADX INFO: renamed from: L */
    public List f7548L;

    /* JADX INFO: renamed from: f */
    public int f7549f;

    /* JADX INFO: renamed from: s */
    public C1875k1 f7550s;

    public C1805e3() {
        super(null);
        this.f7548L = Collections.EMPTY_LIST;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1817f3) {
            m4008k0((C1817f3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4009l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4009l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1817f3) {
            m4008k0((C1817f3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8265L;
        c1856i6.mo4132c(C1817f3.class, C1805e3.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1817f3.f7554H;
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
        if ((this.f7549f & 1) == 0) {
            for (i11 = 0; i11 < this.f7548L.size(); i11++) {
                if (!((C2033x3) this.f7548L.get(i11)).mo3882b()) {
                }
            }
            if (!m4665e0()) {
                return true;
            }
        } else {
            C1859i9 c1859i9 = this.f7547H;
            if (c1859i9 == null) {
                c1875k1 = this.f7550s;
                if (c1875k1 == null) {
                    c1875k1 = C1875k1.f7694X;
                }
            } else {
                c1875k1 = (C1875k1) c1859i9.m4138g();
            }
            if (c1875k1.mo3882b()) {
                while (i11 < this.f7548L.size()) {
                    if (!((C2033x3) this.f7548L.get(i11)).mo3882b()) {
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
        C1817f3 c1817f3Mo3894t = mo3894t();
        if (c1817f3Mo3894t.mo3882b()) {
            return c1817f3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1817f3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8264K;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final C1817f3 mo3894t() {
        C1817f3 c1817f3 = new C1817f3(this);
        c1817f3.f7559s = (byte) -1;
        if ((this.f7549f & 2) != 0) {
            this.f7548L = Collections.unmodifiableList(this.f7548L);
            this.f7549f &= -3;
        }
        c1817f3.f7558f = this.f7548L;
        int i11 = this.f7549f;
        if (i11 != 0) {
            int i12 = 1;
            if ((i11 & 1) != 0) {
                C1859i9 c1859i9 = this.f7547H;
                c1817f3.f7557e = c1859i9 == null ? this.f7550s : (C1875k1) c1859i9.m4134c();
            } else {
                i12 = 0;
            }
            c1817f3.f7556d |= i12;
        }
        m4633Y();
        return c1817f3;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m4008k0(C1817f3 c1817f3) {
        C1875k1 c1875k1;
        C1875k1 c1875k2;
        if (c1817f3 == C1817f3.f7554H) {
            return;
        }
        if (c1817f3.m4030Q()) {
            C1875k1 c1875k1M4029P = c1817f3.m4029P();
            C1859i9 c1859i9 = this.f7547H;
            if (c1859i9 == null) {
                int i11 = this.f7549f;
                if ((i11 & 1) == 0 || (c1875k1 = this.f7550s) == null || c1875k1 == (c1875k2 = C1875k1.f7694X)) {
                    this.f7550s = c1875k1M4029P;
                } else {
                    this.f7549f = i11 | 1;
                    m4634Z();
                    C1859i9 c1859i10 = this.f7547H;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1875k1 c1875k3 = this.f7550s;
                            if (c1875k3 != null) {
                                c1875k2 = c1875k3;
                            }
                        } else {
                            c1875k2 = (C1875k1) c1859i10.m4138g();
                        }
                        this.f7547H = new C1859i9((AbstractC1880k6) c1875k2, m4631U(), this.f8108c);
                        this.f7550s = null;
                    }
                    ((C1791d1) this.f7547H.m4136e()).m3982l0(c1875k1M4029P);
                }
            } else {
                c1859i9.m4140i(c1875k1M4029P);
            }
            if (this.f7550s != null) {
                this.f7549f |= 1;
                m4634Z();
            }
        }
        if (!c1817f3.f7558f.isEmpty()) {
            if (this.f7548L.isEmpty()) {
                this.f7548L = c1817f3.f7558f;
                this.f7549f &= -3;
            } else {
                if ((this.f7549f & 2) == 0) {
                    this.f7548L = new ArrayList(this.f7548L);
                    this.f7549f |= 2;
                }
                this.f7548L.addAll(c1817f3.f7558f);
            }
            m4634Z();
        }
        m4666f0(c1817f3);
        mo3865L(c1817f3.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m4009l0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1875k1 c1875k1;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 10) {
                            C1859i9 c1859i9 = this.f7547H;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1875k1 = this.f7550s;
                                    if (c1875k1 == null) {
                                        c1875k1 = C1875k1.f7694X;
                                    }
                                } else {
                                    c1875k1 = (C1875k1) c1859i9.m4138g();
                                }
                                this.f7547H = new C1859i9((AbstractC1880k6) c1875k1, m4631U(), this.f8108c);
                                this.f7550s = null;
                            }
                            abstractC1957r.mo4385v(this.f7547H.m4136e(), c1795d5);
                            this.f7549f |= 1;
                        } else if (iMo4358D == 7994) {
                            C2033x3 c2033x3 = (C2033x3) abstractC1957r.mo4384u(C2033x3.f8232Y, c1795d5);
                            if ((this.f7549f & 2) == 0) {
                                this.f7548L = new ArrayList(this.f7548L);
                                this.f7549f |= 2;
                            }
                            this.f7548L.add(c2033x3);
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
        m4009l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1817f3 c1817f3Mo3894t = mo3894t();
        if (c1817f3Mo3894t.mo3882b()) {
            return c1817f3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1817f3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1817f3.f7554H;
    }
}
