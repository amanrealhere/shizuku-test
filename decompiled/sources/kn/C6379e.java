package kn;

import com.google.protobuf.AbstractC1752a;
import com.google.protobuf.AbstractC1777c;
import com.google.protobuf.AbstractC1789d;
import com.google.protobuf.AbstractC1952q6;
import com.google.protobuf.AbstractC1957r;
import com.google.protobuf.C1757a4;
import com.google.protobuf.C1760a7;
import com.google.protobuf.C1776ba;
import com.google.protobuf.C1795d5;
import com.google.protobuf.C1964r6;
import com.google.protobuf.InterfaceC1858i8;
import com.google.protobuf.InterfaceC1870j8;

/* JADX INFO: renamed from: kn.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6379e extends AbstractC1952q6 {

    /* JADX INFO: renamed from: H */
    public String f28110H;

    /* JADX INFO: renamed from: L */
    public String f28111L;

    /* JADX INFO: renamed from: M */
    public String f28112M;

    /* JADX INFO: renamed from: Q */
    public String f28113Q;

    /* JADX INFO: renamed from: s */
    public int f28114s;

    public C6379e() {
        super(null);
        this.f28110H = "";
        this.f28111L = "";
        this.f28112M = "";
        this.f28113Q = "";
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C6380f) {
            m14234r0((C6380f) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m14235s0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m14235s0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C6380f) {
            m14234r0((C6380f) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5, com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: L */
    public final AbstractC1752a mo3865L(C1776ba c1776ba) {
        super.mo3865L(c1776ba);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5, com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3869Q(C1776ba c1776ba) {
        this.f8109d = c1776ba;
        m4634Z();
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C6380f.f28115L;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return true;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C6380f c6380fMo3894t = mo3894t();
        if (c6380fMo3894t.mo3882b()) {
            return c6380fMo3894t;
        }
        throw AbstractC1752a.m3854N(c6380fMo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC6382h.f28125c;
    }

    @Override // com.google.protobuf.AbstractC1952q6
    /* JADX INFO: renamed from: m0 */
    public final C1964r6 mo3889V() {
        C1964r6 c1964r6 = AbstractC6382h.f28126d;
        c1964r6.m4560d(C6380f.class, C6379e.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.AbstractC1952q6
    /* JADX INFO: renamed from: n0 */
    public final AbstractC1952q6 mo3865L(C1776ba c1776ba) {
        super.mo3865L(c1776ba);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1952q6
    /* JADX INFO: renamed from: p0 */
    public final AbstractC1952q6 mo3869Q(C1776ba c1776ba) {
        this.f8109d = c1776ba;
        m4634Z();
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public final C6380f mo3894t() {
        C6380f c6380f = new C6380f(this);
        c6380f.f28118d = "";
        c6380f.f28119e = "";
        c6380f.f28120f = "";
        c6380f.f28121s = "";
        c6380f.f28117H = (byte) -1;
        int i11 = this.f28114s;
        if (i11 != 0) {
            if ((i11 & 1) != 0) {
                c6380f.f28118d = this.f28110H;
            }
            if ((i11 & 2) != 0) {
                c6380f.f28119e = this.f28111L;
            }
            if ((i11 & 4) != 0) {
                c6380f.f28120f = this.f28112M;
            }
            if ((i11 & 8) != 0) {
                c6380f.f28121s = this.f28113Q;
            }
        }
        m4633Y();
        return c6380f;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m14234r0(C6380f c6380f) {
        if (c6380f == C6380f.f28115L) {
            return;
        }
        if (!c6380f.m14236R().isEmpty()) {
            this.f28110H = c6380f.f28118d;
            this.f28114s |= 1;
            m4634Z();
        }
        if (!c6380f.m14237S().isEmpty()) {
            this.f28111L = c6380f.f28119e;
            this.f28114s |= 2;
            m4634Z();
        }
        if (!c6380f.m14238T().isEmpty()) {
            this.f28112M = c6380f.f28120f;
            this.f28114s |= 4;
            m4634Z();
        }
        if (!c6380f.m14239U().isEmpty()) {
            this.f28113Q = c6380f.f28121s;
            this.f28114s |= 8;
            m4634Z();
        }
        super.mo3865L(c6380f.f7740b);
        m4634Z();
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m14235s0(abstractC1957r, c1795d5);
        return this;
    }

    /* JADX INFO: renamed from: s0 */
    public final void m14235s0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 10) {
                            this.f28110H = abstractC1957r.mo4357C();
                            this.f28114s |= 1;
                        } else if (iMo4358D == 18) {
                            this.f28111L = abstractC1957r.mo4357C();
                            this.f28114s |= 2;
                        } else if (iMo4358D == 26) {
                            this.f28112M = abstractC1957r.mo4357C();
                            this.f28114s |= 4;
                        } else if (iMo4358D == 34) {
                            this.f28113Q = abstractC1957r.mo4357C();
                            this.f28114s |= 8;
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

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C6380f c6380fMo3894t = mo3894t();
        if (c6380fMo3894t.mo3882b()) {
            return c6380fMo3894t;
        }
        throw AbstractC1752a.m3854N(c6380fMo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C6380f.f28115L;
    }
}
