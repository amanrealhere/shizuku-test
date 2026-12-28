package com.google.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.protobuf.v3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2009v3 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: e */
    public int f8167e;

    /* JADX INFO: renamed from: f */
    public Serializable f8168f;

    /* JADX INFO: renamed from: s */
    public boolean f8169s;

    public C2009v3() {
        super(null);
        this.f8168f = "";
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C2021w3) {
            m4708d0((C2021w3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4709e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4709e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C2021w3) {
            m4708d0((C2021w3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8277X;
        c1856i6.mo4132c(C2021w3.class, C2009v3.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C2021w3.f8186s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        int i11 = this.f8167e;
        return ((i11 & 1) == 0 || (i11 & 2) == 0) ? false : true;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C2021w3 c2021w3Mo3894t = mo3894t();
        if (c2021w3Mo3894t.mo3882b()) {
            return c2021w3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c2021w3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C2021w3 mo3894t() {
        C2021w3 c2021w3 = new C2021w3(this);
        c2021w3.f8188d = "";
        int i11 = 0;
        c2021w3.f8189e = false;
        c2021w3.f8190f = (byte) -1;
        int i12 = this.f8167e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c2021w3.f8188d = this.f8168f;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c2021w3.f8189e = this.f8169s;
                i11 |= 2;
            }
            c2021w3.f8187c = i11 | c2021w3.f8187c;
        }
        m4633Y();
        return c2021w3;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4708d0(C2021w3 c2021w3) {
        if (c2021w3 == C2021w3.f8186s) {
            return;
        }
        if (c2021w3.m4719P()) {
            this.f8168f = c2021w3.f8188d;
            this.f8167e |= 1;
            m4634Z();
        }
        if (c2021w3.m4718O()) {
            this.f8169s = c2021w3.f8189e;
            this.f8167e |= 2;
            m4634Z();
        }
        mo3865L(c2021w3.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4709e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 10) {
                            this.f8168f = abstractC1957r.mo4375l();
                            this.f8167e |= 1;
                        } else if (iMo4358D == 16) {
                            this.f8169s = abstractC1957r.mo4374k();
                            this.f8167e |= 2;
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
        return AbstractC2045y3.f8276W;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4709e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C2021w3 c2021w3Mo3894t = mo3894t();
        if (c2021w3Mo3894t.mo3882b()) {
            return c2021w3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c2021w3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C2021w3.f8186s;
    }
}
