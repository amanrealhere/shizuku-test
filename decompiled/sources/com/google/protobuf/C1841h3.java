package com.google.protobuf;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.h3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1841h3 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public C1889l3 f7607H;

    /* JADX INFO: renamed from: L */
    public C1859i9 f7608L;

    /* JADX INFO: renamed from: e */
    public int f7609e;

    /* JADX INFO: renamed from: f */
    public Serializable f7610f;

    /* JADX INFO: renamed from: s */
    public List f7611s;

    public C1841h3() {
        super(null);
        this.f7610f = "";
        this.f7611s = Collections.EMPTY_LIST;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1853i3) {
            m4073d0((C1853i3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4074e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4074e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1853i3) {
            m4073d0((C1853i3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8312x;
        c1856i6.mo4132c(C1853i3.class, C1841h3.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1853i3.f7645H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        C1889l3 c1889l3;
        for (int i11 = 0; i11 < this.f7611s.size(); i11++) {
            if (((C2008v2) this.f7611s.get(i11)).mo3882b()) {
            }
        }
        if ((this.f7609e & 4) == 0) {
            return true;
        }
        C1859i9 c1859i9 = this.f7608L;
        if (c1859i9 == null) {
            c1889l3 = this.f7607H;
            if (c1889l3 == null) {
                c1889l3 = C1889l3.f7779L;
            }
        } else {
            c1889l3 = (C1889l3) c1859i9.m4138g();
        }
        return c1889l3.mo3882b();
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1853i3 c1853i3Mo3894t = mo3894t();
        if (c1853i3Mo3894t.mo3882b()) {
            return c1853i3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1853i3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1853i3 mo3894t() {
        int i11;
        C1853i3 c1853i3 = new C1853i3(this);
        c1853i3.f7648d = "";
        c1853i3.f7651s = (byte) -1;
        if ((this.f7609e & 2) != 0) {
            this.f7611s = Collections.unmodifiableList(this.f7611s);
            this.f7609e &= -3;
        }
        c1853i3.f7649e = this.f7611s;
        int i12 = this.f7609e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1853i3.f7648d = this.f7610f;
                i11 = 1;
            } else {
                i11 = 0;
            }
            if ((i12 & 4) != 0) {
                C1859i9 c1859i9 = this.f7608L;
                c1853i3.f7650f = c1859i9 == null ? this.f7607H : (C1889l3) c1859i9.m4134c();
                i11 |= 2;
            }
            c1853i3.f7647c |= i11;
        }
        m4633Y();
        return c1853i3;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4073d0(C1853i3 c1853i3) {
        C1889l3 c1889l3;
        C1889l3 c1889l4;
        if (c1853i3 == C1853i3.f7645H) {
            return;
        }
        if ((c1853i3.f7647c & 1) != 0) {
            this.f7610f = c1853i3.f7648d;
            this.f7609e |= 1;
            m4634Z();
        }
        if (!c1853i3.f7649e.isEmpty()) {
            if (this.f7611s.isEmpty()) {
                this.f7611s = c1853i3.f7649e;
                this.f7609e &= -3;
            } else {
                if ((this.f7609e & 2) == 0) {
                    this.f7611s = new ArrayList(this.f7611s);
                    this.f7609e |= 2;
                }
                this.f7611s.addAll(c1853i3.f7649e);
            }
            m4634Z();
        }
        if (c1853i3.m4127P()) {
            C1889l3 c1889l3M4126O = c1853i3.m4126O();
            C1859i9 c1859i9 = this.f7608L;
            if (c1859i9 == null) {
                int i11 = this.f7609e;
                if ((i11 & 4) == 0 || (c1889l3 = this.f7607H) == null || c1889l3 == (c1889l4 = C1889l3.f7779L)) {
                    this.f7607H = c1889l3M4126O;
                } else {
                    this.f7609e = i11 | 4;
                    m4634Z();
                    C1859i9 c1859i10 = this.f7608L;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1889l3 c1889l5 = this.f7607H;
                            if (c1889l5 != null) {
                                c1889l4 = c1889l5;
                            }
                        } else {
                            c1889l4 = (C1889l3) c1859i10.m4138g();
                        }
                        this.f7608L = new C1859i9((AbstractC1880k6) c1889l4, m4631U(), this.f8108c);
                        this.f7607H = null;
                    }
                    ((C1877k3) this.f7608L.m4136e()).m4192k0(c1889l3M4126O);
                }
            } else {
                c1859i9.m4140i(c1889l3M4126O);
            }
            if (this.f7607H != null) {
                this.f7609e |= 4;
                m4634Z();
            }
        }
        mo3865L(c1853i3.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4074e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1889l3 c1889l3;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 10) {
                            this.f7610f = abstractC1957r.mo4375l();
                            this.f7609e |= 1;
                        } else if (iMo4358D == 18) {
                            C2008v2 c2008v2 = (C2008v2) abstractC1957r.mo4384u(C2008v2.f8158X, c1795d5);
                            if ((this.f7609e & 2) == 0) {
                                this.f7611s = new ArrayList(this.f7611s);
                                this.f7609e |= 2;
                            }
                            this.f7611s.add(c2008v2);
                        } else if (iMo4358D == 26) {
                            C1859i9 c1859i9 = this.f7608L;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1889l3 = this.f7607H;
                                    if (c1889l3 == null) {
                                        c1889l3 = C1889l3.f7779L;
                                    }
                                } else {
                                    c1889l3 = (C1889l3) c1859i9.m4138g();
                                }
                                this.f7608L = new C1859i9((AbstractC1880k6) c1889l3, m4631U(), this.f8108c);
                                this.f7607H = null;
                            }
                            abstractC1957r.mo4385v(this.f7608L.m4136e(), c1795d5);
                            this.f7609e |= 4;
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
        return AbstractC2045y3.f8311w;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4074e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1853i3 c1853i3Mo3894t = mo3894t();
        if (c1853i3Mo3894t.mo3882b()) {
            return c1853i3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1853i3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1853i3.f7645H;
    }
}
