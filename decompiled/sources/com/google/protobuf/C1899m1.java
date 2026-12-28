package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.m1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1899m1 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public int f7813H;

    /* JADX INFO: renamed from: e */
    public int f7814e;

    /* JADX INFO: renamed from: f */
    public List f7815f;

    /* JADX INFO: renamed from: s */
    public int f7816s;

    public C1899m1() {
        super(null);
        this.f7815f = Collections.EMPTY_LIST;
        this.f7816s = 0;
        this.f7813H = 0;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1947q1) {
            m4303d0((C1947q1) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4304e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4304e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1947q1) {
            m4303d0((C1947q1) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8283b0;
        c1856i6.mo4132c(C1947q1.class, C1899m1.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1947q1.f7971H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        for (int i11 = 0; i11 < this.f7815f.size(); i11++) {
            if (!((C1935p1) this.f7815f.get(i11)).mo3882b()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1947q1 c1947q1Mo3894t = mo3894t();
        if (c1947q1Mo3894t.mo3882b()) {
            return c1947q1Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1947q1Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1947q1 mo3894t() {
        C1947q1 c1947q1 = new C1947q1(this);
        int i11 = 0;
        c1947q1.f7975e = 0;
        c1947q1.f7976f = 0;
        c1947q1.f7977s = (byte) -1;
        if ((this.f7814e & 1) != 0) {
            this.f7815f = Collections.unmodifiableList(this.f7815f);
            this.f7814e &= -2;
        }
        c1947q1.f7974d = this.f7815f;
        int i12 = this.f7814e;
        if (i12 != 0) {
            if ((i12 & 2) != 0) {
                c1947q1.f7975e = this.f7816s;
                i11 = 1;
            }
            if ((i12 & 4) != 0) {
                c1947q1.f7976f = this.f7813H;
                i11 |= 2;
            }
            c1947q1.f7973c = i11 | c1947q1.f7973c;
        }
        m4633Y();
        return c1947q1;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4303d0(C1947q1 c1947q1) {
        if (c1947q1 == C1947q1.f7971H) {
            return;
        }
        if (!c1947q1.f7974d.isEmpty()) {
            if (this.f7815f.isEmpty()) {
                this.f7815f = c1947q1.f7974d;
                this.f7814e &= -2;
            } else {
                if ((this.f7814e & 1) == 0) {
                    this.f7815f = new ArrayList(this.f7815f);
                    this.f7814e |= 1;
                }
                this.f7815f.addAll(c1947q1.f7974d);
            }
            m4634Z();
        }
        if ((c1947q1.f7973c & 1) != 0) {
            EnumC1814f0 enumC1814f0M4026b = EnumC1814f0.m4026b(c1947q1.f7975e);
            if (enumC1814f0M4026b == null) {
                enumC1814f0M4026b = EnumC1814f0.EDITION_UNKNOWN;
            }
            enumC1814f0M4026b.getClass();
            this.f7814e |= 2;
            this.f7816s = enumC1814f0M4026b.mo3888a();
            m4634Z();
        }
        if (c1947q1.m4482N()) {
            EnumC1814f0 enumC1814f0M4026b2 = EnumC1814f0.m4026b(c1947q1.f7976f);
            if (enumC1814f0M4026b2 == null) {
                enumC1814f0M4026b2 = EnumC1814f0.EDITION_UNKNOWN;
            }
            enumC1814f0M4026b2.getClass();
            this.f7814e |= 4;
            this.f7813H = enumC1814f0M4026b2.mo3888a();
            m4634Z();
        }
        mo3865L(c1947q1.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4304e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 10) {
                            C1935p1 c1935p1 = (C1935p1) abstractC1957r.mo4384u(C1935p1.f7916L, c1795d5);
                            if ((this.f7814e & 1) == 0) {
                                this.f7815f = new ArrayList(this.f7815f);
                                this.f7814e = 1 | this.f7814e;
                            }
                            this.f7815f.add(c1935p1);
                        } else if (iMo4358D == 32) {
                            int iMo4377n = abstractC1957r.mo4377n();
                            if (EnumC1814f0.m4026b(iMo4377n) == null) {
                                m4632X(4, iMo4377n);
                            } else {
                                this.f7816s = iMo4377n;
                                this.f7814e |= 2;
                            }
                        } else if (iMo4358D == 40) {
                            int iMo4377n2 = abstractC1957r.mo4377n();
                            if (EnumC1814f0.m4026b(iMo4377n2) == null) {
                                m4632X(5, iMo4377n2);
                            } else {
                                this.f7813H = iMo4377n2;
                                this.f7814e |= 4;
                            }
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
        return AbstractC2045y3.f8281a0;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4304e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1947q1 c1947q1Mo3894t = mo3894t();
        if (c1947q1Mo3894t.mo3882b()) {
            return c1947q1Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1947q1Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1947q1.f7971H;
    }
}
