package com.google.protobuf;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.t3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1985t3 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public long f8097H;

    /* JADX INFO: renamed from: L */
    public long f8098L;

    /* JADX INFO: renamed from: M */
    public double f8099M;

    /* JADX INFO: renamed from: Q */
    public ByteString f8100Q;

    /* JADX INFO: renamed from: X */
    public Serializable f8101X;

    /* JADX INFO: renamed from: e */
    public int f8102e;

    /* JADX INFO: renamed from: f */
    public List f8103f;

    /* JADX INFO: renamed from: s */
    public Serializable f8104s;

    public C1985t3() {
        super(null);
        this.f8103f = Collections.EMPTY_LIST;
        this.f8104s = "";
        this.f8100Q = ByteString.f7388b;
        this.f8101X = "";
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C2033x3) {
            m4628d0((C2033x3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4629e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4629e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C2033x3) {
            m4628d0((C2033x3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8275V;
        c1856i6.mo4132c(C2033x3.class, C1985t3.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C2033x3.f8231X;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        for (int i11 = 0; i11 < this.f8103f.size(); i11++) {
            if (!((C2021w3) this.f8103f.get(i11)).mo3882b()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C2033x3 c2033x3Mo3894t = mo3894t();
        if (c2033x3Mo3894t.mo3882b()) {
            return c2033x3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c2033x3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C2033x3 mo3894t() {
        C2033x3 c2033x3 = new C2033x3(this);
        c2033x3.f8239e = "";
        c2033x3.f8240f = 0L;
        c2033x3.f8241s = 0L;
        c2033x3.f8233H = 0.0d;
        c2033x3.f8234L = ByteString.f7388b;
        c2033x3.f8235M = "";
        c2033x3.f8236Q = (byte) -1;
        int i11 = 1;
        if ((this.f8102e & 1) != 0) {
            this.f8103f = Collections.unmodifiableList(this.f8103f);
            this.f8102e &= -2;
        }
        c2033x3.f8238d = this.f8103f;
        int i12 = this.f8102e;
        if (i12 != 0) {
            if ((i12 & 2) != 0) {
                c2033x3.f8239e = this.f8104s;
            } else {
                i11 = 0;
            }
            if ((i12 & 4) != 0) {
                c2033x3.f8240f = this.f8097H;
                i11 |= 2;
            }
            if ((i12 & 8) != 0) {
                c2033x3.f8241s = this.f8098L;
                i11 |= 4;
            }
            if ((i12 & 16) != 0) {
                c2033x3.f8233H = this.f8099M;
                i11 |= 8;
            }
            if ((i12 & 32) != 0) {
                c2033x3.f8234L = this.f8100Q;
                i11 |= 16;
            }
            if ((i12 & 64) != 0) {
                c2033x3.f8235M = this.f8101X;
                i11 |= 32;
            }
            c2033x3.f8237c |= i11;
        }
        m4633Y();
        return c2033x3;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4628d0(C2033x3 c2033x3) {
        if (c2033x3 == C2033x3.f8231X) {
            return;
        }
        if (!c2033x3.f8238d.isEmpty()) {
            if (this.f8103f.isEmpty()) {
                this.f8103f = c2033x3.f8238d;
                this.f8102e &= -2;
            } else {
                if ((this.f8102e & 1) == 0) {
                    this.f8103f = new ArrayList(this.f8103f);
                    this.f8102e |= 1;
                }
                this.f8103f.addAll(c2033x3.f8238d);
            }
            m4634Z();
        }
        if ((c2033x3.f8237c & 1) != 0) {
            this.f8104s = c2033x3.f8239e;
            this.f8102e |= 2;
            m4634Z();
        }
        if (c2033x3.m4744S()) {
            this.f8097H = c2033x3.f8240f;
            this.f8102e |= 4;
            m4634Z();
        }
        if (c2033x3.m4743R()) {
            this.f8098L = c2033x3.f8241s;
            this.f8102e |= 8;
            m4634Z();
        }
        if (c2033x3.m4742Q()) {
            this.f8099M = c2033x3.f8233H;
            this.f8102e |= 16;
            m4634Z();
        }
        if (c2033x3.m4745T()) {
            ByteString byteString = c2033x3.f8234L;
            byteString.getClass();
            this.f8100Q = byteString;
            this.f8102e |= 32;
            m4634Z();
        }
        if (c2033x3.m4741P()) {
            this.f8101X = c2033x3.f8235M;
            this.f8102e |= 64;
            m4634Z();
        }
        mo3865L(c2033x3.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4629e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 18) {
                            C2021w3 c2021w3 = (C2021w3) abstractC1957r.mo4384u(C2021w3.f8185H, c1795d5);
                            if ((this.f8102e & 1) == 0) {
                                this.f8103f = new ArrayList(this.f8103f);
                                this.f8102e = 1 | this.f8102e;
                            }
                            this.f8103f.add(c2021w3);
                        } else if (iMo4358D == 26) {
                            this.f8104s = abstractC1957r.mo4375l();
                            this.f8102e |= 2;
                        } else if (iMo4358D == 32) {
                            this.f8097H = abstractC1957r.mo4360F();
                            this.f8102e |= 4;
                        } else if (iMo4358D == 40) {
                            this.f8098L = abstractC1957r.mo4383t();
                            this.f8102e |= 8;
                        } else if (iMo4358D == 49) {
                            this.f8099M = abstractC1957r.mo4376m();
                            this.f8102e |= 16;
                        } else if (iMo4358D == 58) {
                            this.f8100Q = abstractC1957r.mo4375l();
                            this.f8102e |= 32;
                        } else if (iMo4358D == 66) {
                            this.f8101X = abstractC1957r.mo4375l();
                            this.f8102e |= 64;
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
        return AbstractC2045y3.f8274U;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4629e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C2033x3 c2033x3Mo3894t = mo3894t();
        if (c2033x3Mo3894t.mo3882b()) {
            return c2033x3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c2033x3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C2033x3.f8231X;
    }
}
