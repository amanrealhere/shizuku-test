package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.q1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1947q1 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: H */
    public static final C1947q1 f7971H;

    /* JADX INFO: renamed from: L */
    public static final C1887l1 f7972L;

    /* JADX INFO: renamed from: c */
    public int f7973c;

    /* JADX INFO: renamed from: d */
    public List f7974d;

    /* JADX INFO: renamed from: e */
    public int f7975e;

    /* JADX INFO: renamed from: f */
    public int f7976f;

    /* JADX INFO: renamed from: s */
    public byte f7977s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1947q1.class.getName());
        C1947q1 c1947q1 = new C1947q1();
        c1947q1.f7975e = 0;
        c1947q1.f7976f = 0;
        c1947q1.f7977s = (byte) -1;
        c1947q1.f7974d = Collections.EMPTY_LIST;
        c1947q1.f7975e = 0;
        c1947q1.f7976f = 0;
        f7971H = c1947q1;
        f7972L = new C1887l1();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7971H.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1899m1 c1899m1 = new C1899m1(interfaceC1765b);
        c1899m1.f7815f = Collections.EMPTY_LIST;
        c1899m1.f7816s = 0;
        c1899m1.f7813H = 0;
        return c1899m1;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8283b0;
        c1856i6.mo4132c(C1947q1.class, C1899m1.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m4482N() {
        return (this.f7973c & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final C1899m1 mo3883d() {
        if (this == f7971H) {
            return new C1899m1();
        }
        C1899m1 c1899m1 = new C1899m1();
        c1899m1.m4303d0(this);
        return c1899m1;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7971H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7977s;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f7974d.size(); i11++) {
            if (!((C1935p1) this.f7974d.get(i11)).mo3882b()) {
                this.f7977s = (byte) 0;
                return false;
            }
        }
        this.f7977s = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1947q1)) {
                return super.equals(obj);
            }
            C1947q1 c1947q1 = (C1947q1) obj;
            if (this.f7974d.equals(c1947q1.f7974d)) {
                int i11 = this.f7973c;
                if (((i11 & 1) != 0) == ((c1947q1.f7973c & 1) != 0) && (((i11 & 1) == 0 || this.f7975e == c1947q1.f7975e) && m4482N() == c1947q1.m4482N() && ((!m4482N() || this.f7976f == c1947q1.f7976f) && this.f7740b.equals(c1947q1.f7740b)))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        for (int i11 = 0; i11 < this.f7974d.size(); i11++) {
            abstractC1993u.mo4571B(1, (InterfaceC1870j8) this.f7974d.get(i11));
        }
        if ((this.f7973c & 1) != 0) {
            abstractC1993u.mo4595z(4, this.f7975e);
        }
        if ((this.f7973c & 2) != 0) {
            abstractC1993u.mo4595z(5, this.f7976f);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8281a0.hashCode() + 779;
        if (this.f7974d.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + this.f7974d.hashCode();
        }
        if ((this.f7973c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + this.f7975e;
        }
        if (m4482N()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 5, 53) + this.f7976f;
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
        int iM4637e = 0;
        for (int i12 = 0; i12 < this.f7974d.size(); i12++) {
            iM4637e += AbstractC1993u.m4640h(1, (InterfaceC1870j8) this.f7974d.get(i12));
        }
        if ((this.f7973c & 1) != 0) {
            iM4637e += AbstractC1993u.m4637e(4, this.f7975e);
        }
        if ((this.f7973c & 2) != 0) {
            iM4637e += AbstractC1993u.m4637e(5, this.f7976f);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4637e;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7971H.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7972L;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7971H;
    }
}
