package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.r3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1961r3 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: e */
    public static final C1961r3 f8040e;

    /* JADX INFO: renamed from: f */
    public static final C1901m3 f8041f;

    /* JADX INFO: renamed from: c */
    public List f8042c;

    /* JADX INFO: renamed from: d */
    public byte f8043d;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1961r3.class.getName());
        C1961r3 c1961r3 = new C1961r3();
        c1961r3.f8043d = (byte) -1;
        c1961r3.f8042c = Collections.EMPTY_LIST;
        f8040e = c1961r3;
        f8041f = new C1901m3();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f8040e.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1913n3 c1913n3 = new C1913n3(interfaceC1765b);
        c1913n3.f7860f = Collections.EMPTY_LIST;
        return c1913n3;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8291f0;
        c1856i6.mo4132c(C1961r3.class, C1913n3.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final C1913n3 mo3883d() {
        if (this == f8040e) {
            return new C1913n3();
        }
        C1913n3 c1913n3 = new C1913n3();
        c1913n3.m4326d0(this);
        return c1913n3;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f8040e;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f8043d;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f8043d = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1961r3)) {
            return super.equals(obj);
        }
        C1961r3 c1961r3 = (C1961r3) obj;
        return this.f8042c.equals(c1961r3.f8042c) && this.f7740b.equals(c1961r3.f7740b);
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        for (int i11 = 0; i11 < this.f8042c.size(); i11++) {
            abstractC1993u.mo4571B(1, (InterfaceC1870j8) this.f8042c.get(i11));
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8289e0.hashCode() + 779;
        if (this.f8042c.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + this.f8042c.hashCode();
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
        int iM4640h = 0;
        for (int i12 = 0; i12 < this.f8042c.size(); i12++) {
            iM4640h += AbstractC1993u.m4640h(1, (InterfaceC1870j8) this.f8042c.get(i12));
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f8040e.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f8041f;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f8040e;
    }
}
