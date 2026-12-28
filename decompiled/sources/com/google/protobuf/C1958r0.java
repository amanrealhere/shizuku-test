package com.google.protobuf;

import java.io.Serializable;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1958r0 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: H */
    public static final C1958r0 f8024H;

    /* JADX INFO: renamed from: L */
    public static final C1934p0 f8025L;

    /* JADX INFO: renamed from: c */
    public int f8026c;

    /* JADX INFO: renamed from: d */
    public volatile Serializable f8027d;

    /* JADX INFO: renamed from: e */
    public int f8028e;

    /* JADX INFO: renamed from: f */
    public C1994u0 f8029f;

    /* JADX INFO: renamed from: s */
    public byte f8030s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1958r0.class.getName());
        C1958r0 c1958r0 = new C1958r0();
        c1958r0.f8027d = "";
        c1958r0.f8028e = 0;
        c1958r0.f8030s = (byte) -1;
        c1958r0.f8027d = "";
        f8024H = c1958r0;
        f8025L = new C1934p0();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f8024H.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1946q0 c1946q0 = new C1946q0(interfaceC1765b);
        c1946q0.f7969f = "";
        return c1946q0;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8310v;
        c1856i6.mo4132c(C1958r0.class, C1946q0.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m4547N() {
        Serializable serializable = this.f8027d;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8027d = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final C1994u0 m4548O() {
        C1994u0 c1994u0 = this.f8029f;
        return c1994u0 == null ? C1994u0.f8115Q : c1994u0;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m4549P() {
        return (this.f8026c & 2) != 0;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m4550Q() {
        return (this.f8026c & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final C1946q0 mo3883d() {
        if (this == f8024H) {
            return new C1946q0();
        }
        C1946q0 c1946q0 = new C1946q0();
        c1946q0.m4480d0(this);
        return c1946q0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f8024H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f8030s;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (!m4550Q() || m4548O().mo3882b()) {
            this.f8030s = (byte) 1;
            return true;
        }
        this.f8030s = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1958r0)) {
                return super.equals(obj);
            }
            C1958r0 c1958r0 = (C1958r0) obj;
            int i11 = this.f8026c;
            if (((i11 & 1) != 0) != ((c1958r0.f8026c & 1) != 0) || (((i11 & 1) != 0 && !m4547N().equals(c1958r0.m4547N())) || m4549P() != c1958r0.m4549P() || ((m4549P() && this.f8028e != c1958r0.f8028e) || m4550Q() != c1958r0.m4550Q() || ((m4550Q() && !m4548O().equals(c1958r0.m4548O())) || !this.f7740b.equals(c1958r0.f7740b))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f8026c & 1) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f8027d);
        }
        if ((this.f8026c & 2) != 0) {
            abstractC1993u.mo4595z(2, this.f8028e);
        }
        if ((this.f8026c & 4) != 0) {
            abstractC1993u.mo4571B(3, m4548O());
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8309u.hashCode() + 779;
        if ((this.f8026c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m4547N().hashCode();
        }
        if (m4549P()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + this.f8028e;
        }
        if (m4550Q()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + m4548O().hashCode();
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
        int iM4217F = (this.f8026c & 1) != 0 ? AbstractC1880k6.m4217F(1, this.f8027d) : 0;
        if ((this.f8026c & 2) != 0) {
            iM4217F += AbstractC1993u.m4638f(2, this.f8028e);
        }
        if ((this.f8026c & 4) != 0) {
            iM4217F += AbstractC1993u.m4640h(3, m4548O());
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4217F;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f8024H.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f8025L;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f8024H;
    }
}
