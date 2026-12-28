package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.x2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2032x2 extends AbstractC1999u5 {

    /* JADX INFO: renamed from: H */
    public int f8225H;

    /* JADX INFO: renamed from: L */
    public C1875k1 f8226L;

    /* JADX INFO: renamed from: M */
    public C1859i9 f8227M;

    /* JADX INFO: renamed from: Q */
    public List f8228Q;

    /* JADX INFO: renamed from: f */
    public int f8229f;

    /* JADX INFO: renamed from: s */
    public boolean f8230s;

    public C2032x2() {
        super(null);
        this.f8225H = 0;
        this.f8228Q = Collections.EMPTY_LIST;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C2056z2) {
            m4737k0((C2056z2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4738l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4738l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C2056z2) {
            m4737k0((C2056z2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8273T;
        c1856i6.mo4132c(C2056z2.class, C2032x2.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C2056z2.f8339M;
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
        if ((this.f8229f & 4) == 0) {
            for (i11 = 0; i11 < this.f8228Q.size(); i11++) {
                if (!((C2033x3) this.f8228Q.get(i11)).mo3882b()) {
                }
            }
            if (!m4665e0()) {
                return true;
            }
        } else {
            C1859i9 c1859i9 = this.f8227M;
            if (c1859i9 == null) {
                c1875k1 = this.f8226L;
                if (c1875k1 == null) {
                    c1875k1 = C1875k1.f7694X;
                }
            } else {
                c1875k1 = (C1875k1) c1859i9.m4138g();
            }
            if (c1875k1.mo3882b()) {
                while (i11 < this.f8228Q.size()) {
                    if (!((C2033x3) this.f8228Q.get(i11)).mo3882b()) {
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
        C2056z2 c2056z2Mo3894t = mo3894t();
        if (c2056z2Mo3894t.mo3882b()) {
            return c2056z2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c2056z2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8272S;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final C2056z2 mo3894t() {
        C2056z2 c2056z2 = new C2056z2(this);
        int i11 = 0;
        c2056z2.f8344e = false;
        c2056z2.f8345f = 0;
        c2056z2.f8342L = (byte) -1;
        if ((this.f8229f & 8) != 0) {
            this.f8228Q = Collections.unmodifiableList(this.f8228Q);
            this.f8229f &= -9;
        }
        c2056z2.f8341H = this.f8228Q;
        int i12 = this.f8229f;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c2056z2.f8344e = this.f8230s;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c2056z2.f8345f = this.f8225H;
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                C1859i9 c1859i9 = this.f8227M;
                c2056z2.f8346s = c1859i9 == null ? this.f8226L : (C1875k1) c1859i9.m4134c();
                i11 |= 4;
            }
            c2056z2.f8343d = i11 | c2056z2.f8343d;
        }
        m4633Y();
        return c2056z2;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m4737k0(C2056z2 c2056z2) {
        C1875k1 c1875k1;
        C1875k1 c1875k2;
        if (c2056z2 == C2056z2.f8339M) {
            return;
        }
        if ((c2056z2.f8343d & 1) != 0) {
            this.f8230s = c2056z2.f8344e;
            this.f8229f |= 1;
            m4634Z();
        }
        if (c2056z2.m4779R()) {
            EnumC2044y2 enumC2044y2M4757b = EnumC2044y2.m4757b(c2056z2.f8345f);
            if (enumC2044y2M4757b == null) {
                enumC2044y2M4757b = EnumC2044y2.IDEMPOTENCY_UNKNOWN;
            }
            enumC2044y2M4757b.getClass();
            this.f8229f |= 2;
            this.f8225H = enumC2044y2M4757b.mo3888a();
            m4634Z();
        }
        if (c2056z2.m4778Q()) {
            C1875k1 c1875k1M4777P = c2056z2.m4777P();
            C1859i9 c1859i9 = this.f8227M;
            if (c1859i9 == null) {
                int i11 = this.f8229f;
                if ((i11 & 4) == 0 || (c1875k1 = this.f8226L) == null || c1875k1 == (c1875k2 = C1875k1.f7694X)) {
                    this.f8226L = c1875k1M4777P;
                } else {
                    this.f8229f = i11 | 4;
                    m4634Z();
                    C1859i9 c1859i10 = this.f8227M;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1875k1 c1875k3 = this.f8226L;
                            if (c1875k3 != null) {
                                c1875k2 = c1875k3;
                            }
                        } else {
                            c1875k2 = (C1875k1) c1859i10.m4138g();
                        }
                        this.f8227M = new C1859i9((AbstractC1880k6) c1875k2, m4631U(), this.f8108c);
                        this.f8226L = null;
                    }
                    ((C1791d1) this.f8227M.m4136e()).m3982l0(c1875k1M4777P);
                }
            } else {
                c1859i9.m4140i(c1875k1M4777P);
            }
            if (this.f8226L != null) {
                this.f8229f |= 4;
                m4634Z();
            }
        }
        if (!c2056z2.f8341H.isEmpty()) {
            if (this.f8228Q.isEmpty()) {
                this.f8228Q = c2056z2.f8341H;
                this.f8229f &= -9;
            } else {
                if ((this.f8229f & 8) == 0) {
                    this.f8228Q = new ArrayList(this.f8228Q);
                    this.f8229f |= 8;
                }
                this.f8228Q.addAll(c2056z2.f8341H);
            }
            m4634Z();
        }
        m4666f0(c2056z2);
        mo3865L(c2056z2.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m4738l0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1875k1 c1875k1;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 264) {
                            this.f8230s = abstractC1957r.mo4374k();
                            this.f8229f |= 1;
                        } else if (iMo4358D == 272) {
                            int iMo4377n = abstractC1957r.mo4377n();
                            if (EnumC2044y2.m4757b(iMo4377n) == null) {
                                m4632X(34, iMo4377n);
                            } else {
                                this.f8225H = iMo4377n;
                                this.f8229f |= 2;
                            }
                        } else if (iMo4358D == 282) {
                            C1859i9 c1859i9 = this.f8227M;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1875k1 = this.f8226L;
                                    if (c1875k1 == null) {
                                        c1875k1 = C1875k1.f7694X;
                                    }
                                } else {
                                    c1875k1 = (C1875k1) c1859i9.m4138g();
                                }
                                this.f8227M = new C1859i9((AbstractC1880k6) c1875k1, m4631U(), this.f8108c);
                                this.f8226L = null;
                            }
                            abstractC1957r.mo4385v(this.f8227M.m4136e(), c1795d5);
                            this.f8229f |= 4;
                        } else if (iMo4358D == 7994) {
                            C2033x3 c2033x3 = (C2033x3) abstractC1957r.mo4384u(C2033x3.f8232Y, c1795d5);
                            if ((this.f8229f & 8) == 0) {
                                this.f8228Q = new ArrayList(this.f8228Q);
                                this.f8229f |= 8;
                            }
                            this.f8228Q.add(c2033x3);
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
        m4738l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C2056z2 c2056z2Mo3894t = mo3894t();
        if (c2056z2Mo3894t.mo3882b()) {
            return c2056z2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c2056z2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C2056z2.f8339M;
    }
}
