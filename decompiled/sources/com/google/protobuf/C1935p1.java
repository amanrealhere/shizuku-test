package com.google.protobuf;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1935p1 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: H */
    public static final C1935p1 f7915H;

    /* JADX INFO: renamed from: L */
    public static final C1911n1 f7916L;

    /* JADX INFO: renamed from: c */
    public int f7917c;

    /* JADX INFO: renamed from: d */
    public int f7918d;

    /* JADX INFO: renamed from: e */
    public C1875k1 f7919e;

    /* JADX INFO: renamed from: f */
    public C1875k1 f7920f;

    /* JADX INFO: renamed from: s */
    public byte f7921s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1935p1.class.getName());
        C1935p1 c1935p1 = new C1935p1();
        c1935p1.f7921s = (byte) -1;
        c1935p1.f7918d = 0;
        f7915H = c1935p1;
        f7916L = new C1911n1();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7915H.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1923o1 c1923o1 = new C1923o1(interfaceC1765b);
        c1923o1.f7890f = 0;
        return c1923o1;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8287d0;
        c1856i6.mo4132c(C1935p1.class, C1923o1.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final C1875k1 m4415N() {
        C1875k1 c1875k1 = this.f7920f;
        return c1875k1 == null ? C1875k1.f7694X : c1875k1;
    }

    /* JADX INFO: renamed from: O */
    public final C1875k1 m4416O() {
        C1875k1 c1875k1 = this.f7919e;
        return c1875k1 == null ? C1875k1.f7694X : c1875k1;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m4417P() {
        return (this.f7917c & 4) != 0;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m4418Q() {
        return (this.f7917c & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final C1923o1 mo3883d() {
        if (this == f7915H) {
            return new C1923o1();
        }
        C1923o1 c1923o1 = new C1923o1();
        c1923o1.m4396d0(this);
        return c1923o1;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7915H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7921s;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (m4418Q() && !m4416O().mo3882b()) {
            this.f7921s = (byte) 0;
            return false;
        }
        if (!m4417P() || m4415N().mo3882b()) {
            this.f7921s = (byte) 1;
            return true;
        }
        this.f7921s = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1935p1)) {
                return super.equals(obj);
            }
            C1935p1 c1935p1 = (C1935p1) obj;
            int i11 = this.f7917c;
            if (((i11 & 1) != 0) != ((c1935p1.f7917c & 1) != 0) || (((i11 & 1) != 0 && this.f7918d != c1935p1.f7918d) || m4418Q() != c1935p1.m4418Q() || ((m4418Q() && !m4416O().equals(c1935p1.m4416O())) || m4417P() != c1935p1.m4417P() || ((m4417P() && !m4415N().equals(c1935p1.m4415N())) || !this.f7740b.equals(c1935p1.f7740b))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f7917c & 1) != 0) {
            abstractC1993u.mo4595z(3, this.f7918d);
        }
        if ((this.f7917c & 2) != 0) {
            abstractC1993u.mo4571B(4, m4416O());
        }
        if ((this.f7917c & 4) != 0) {
            abstractC1993u.mo4571B(5, m4415N());
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8285c0.hashCode() + 779;
        if ((this.f7917c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + this.f7918d;
        }
        if (m4418Q()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + m4416O().hashCode();
        }
        if (m4417P()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 5, 53) + m4415N().hashCode();
        }
        int iHashCode2 = this.f7740b.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public final int mo3885k() {
        int i11 = this.f7468a;
        if (i11 != -1) {
            return i11;
        }
        int iM4637e = (this.f7917c & 1) != 0 ? AbstractC1993u.m4637e(3, this.f7918d) : 0;
        if ((this.f7917c & 2) != 0) {
            iM4637e += AbstractC1993u.m4640h(4, m4416O());
        }
        if ((this.f7917c & 4) != 0) {
            iM4637e += AbstractC1993u.m4640h(5, m4415N());
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4637e;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7915H.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7916L;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7915H;
    }
}
