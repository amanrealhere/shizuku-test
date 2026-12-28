package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0371k;
import java.util.Iterator;
import java.util.Map;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: com.google.protobuf.r8 */
/* JADX INFO: loaded from: classes.dex */
public final class C1966r8 implements InterfaceC1835g9 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 f8044a;

    /* JADX INFO: renamed from: b */
    public final AbstractC2027w9 f8045b;

    /* JADX INFO: renamed from: c */
    public final boolean f8046c;

    /* JADX INFO: renamed from: d */
    public final AbstractC1807e5 f8047d;

    public C1966r8(AbstractC2027w9 abstractC2027w9, AbstractC1807e5 abstractC1807e5, InterfaceC1870j8 interfaceC1870j8) {
        this.f8045b = abstractC2027w9;
        this.f8046c = abstractC1807e5.mo4014e(interfaceC1870j8);
        this.f8047d = abstractC1807e5;
        this.f8044a = interfaceC1870j8;
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: a */
    public final void mo4051a(Object obj, Object obj2) {
        AbstractC1847h9.m4095l(this.f8045b, obj, obj2);
        if (this.f8046c) {
            AbstractC1847h9.m4094k(this.f8047d, obj, obj2);
        }
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: b */
    public final void mo4052b(Object obj) {
        ((C1800da) this.f8045b).getClass();
        C1788ca c1788ca = ((AbstractC1940p6) obj).unknownFields;
        if (c1788ca.f7487e) {
            c1788ca.f7487e = false;
        }
        this.f8047d.mo4015f(obj);
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: c */
    public final boolean mo4053c(Object obj) {
        return this.f8047d.mo4012c(obj).m4347m();
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: d */
    public final Object mo4054d() {
        InterfaceC1870j8 interfaceC1870j8 = this.f8044a;
        return interfaceC1870j8 instanceof AbstractC1940p6 ? ((AbstractC1940p6) interfaceC1870j8).m4465F() : interfaceC1870j8.mo3886q().mo3894t();
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: e */
    public final void mo4055e(Object obj, C2001u7 c2001u7) {
        Iterator itM4348p = this.f8047d.mo4012c(obj).m4348p();
        while (itM4348p.hasNext()) {
            Map.Entry entry = (Map.Entry) itM4348p.next();
            C1878k4 c1878k4 = (C1878k4) ((InterfaceC1903m5) entry.getKey());
            EnumC2016va enumC2016vaM4204p = c1878k4.m4204p();
            C2007v1 c2007v1 = c1878k4.f7734d;
            if (enumC2016vaM4204p != EnumC2016va.MESSAGE || c1878k4.m4213y() || c1878k4.m4212x()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof C1857i7) {
                c2001u7.m4677s(c2007v1.f8154e, ((C1881k7) ((C1857i7) entry).f7659a.getValue()).m4229b());
            } else {
                c2001u7.m4677s(c2007v1.f8154e, entry.getValue());
            }
        }
        ((C1800da) this.f8045b).getClass();
        C1788ca c1788ca = ((AbstractC1940p6) obj).unknownFields;
        c1788ca.getClass();
        c2001u7.getClass();
        if (EnumC1764ab.ASCENDING == EnumC1764ab.DESCENDING) {
            for (int i11 = c1788ca.f7483a - 1; i11 >= 0; i11--) {
                c2001u7.m4677s(c1788ca.f7484b[i11] >>> 3, c1788ca.f7485c[i11]);
            }
            return;
        }
        for (int i12 = 0; i12 < c1788ca.f7483a; i12++) {
            c2001u7.m4677s(c1788ca.f7484b[i12] >>> 3, c1788ca.f7485c[i12]);
        }
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: f */
    public final void mo4056f(Object obj, byte[] bArr, int i11, int i12, C1849i c1849i) {
        AbstractC1940p6 abstractC1940p6 = (AbstractC1940p6) obj;
        if (abstractC1940p6.unknownFields == C1788ca.f7482f) {
            abstractC1940p6.unknownFields = C1788ca.m3973c();
        }
        throw AbstractC0073a.m154f(obj);
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: g */
    public final int mo4057g(AbstractC1940p6 abstractC1940p6) {
        ((C1800da) this.f8045b).getClass();
        int iHashCode = abstractC1940p6.unknownFields.hashCode();
        if (!this.f8046c) {
            return iHashCode;
        }
        return this.f8047d.mo4012c(abstractC1940p6).f7865a.hashCode() + (iHashCode * 53);
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: h */
    public final void mo4058h(Object obj, C0371k c0371k, C1795d5 c1795d5) {
        AbstractC2027w9 abstractC2027w9 = this.f8045b;
        C1788ca c1788caMo3993a = abstractC2027w9.mo3993a(obj);
        AbstractC1807e5 abstractC1807e5 = this.f8047d;
        C1915n5 c1915n5Mo4013d = abstractC1807e5.mo4013d(obj);
        while (c0371k.m1058c() != Integer.MAX_VALUE) {
            try {
                C1966r8 c1966r8 = this;
                C0371k c0371k2 = c0371k;
                C1795d5 c1795d6 = c1795d5;
                if (!c1966r8.m4563k(c0371k2, c1795d6, abstractC1807e5, c1915n5Mo4013d, abstractC2027w9, c1788caMo3993a)) {
                    break;
                }
                this = c1966r8;
                c0371k = c0371k2;
                c1795d5 = c1795d6;
            } finally {
                ((AbstractC1940p6) obj).unknownFields = c1788caMo3993a;
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: i */
    public final boolean mo4059i(AbstractC1940p6 abstractC1940p6, AbstractC1940p6 abstractC1940p7) {
        C1800da c1800da = (C1800da) this.f8045b;
        c1800da.getClass();
        C1788ca c1788ca = abstractC1940p6.unknownFields;
        c1800da.getClass();
        if (!c1788ca.equals(abstractC1940p7.unknownFields)) {
            return false;
        }
        if (!this.f8046c) {
            return true;
        }
        AbstractC1807e5 abstractC1807e5 = this.f8047d;
        return abstractC1807e5.mo4012c(abstractC1940p6).equals(abstractC1807e5.mo4012c(abstractC1940p7));
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: j */
    public final int mo4060j(AbstractC1801e abstractC1801e) {
        ((C1800da) this.f8045b).getClass();
        C1788ca c1788ca = ((AbstractC1940p6) abstractC1801e).unknownFields;
        int i11 = c1788ca.f7486d;
        if (i11 == -1) {
            int iM4636d = 0;
            for (int i12 = 0; i12 < c1788ca.f7483a; i12++) {
                iM4636d += AbstractC1993u.m4636d(3, (ByteString) c1788ca.f7485c[i12]) + AbstractC1993u.m4645m(c1788ca.f7484b[i12] >>> 3) + AbstractC1993u.m4644l(2) + (AbstractC1993u.m4644l(1) * 2);
            }
            c1788ca.f7486d = iM4636d;
            i11 = iM4636d;
        }
        return this.f8046c ? this.f8047d.mo4012c(abstractC1801e).m4344i() + i11 : i11;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4563k(C0371k c0371k, C1795d5 c1795d5, AbstractC1807e5 abstractC1807e5, C1915n5 c1915n5, AbstractC2027w9 abstractC2027w9, C1788ca c1788ca) throws C1760a7 {
        int iM1064f = c0371k.m1064f();
        int iM1105z0 = 0;
        InterfaceC1870j8 interfaceC1870j8 = this.f8044a;
        if (iM1064f != 11) {
            if ((iM1064f & 7) != 2) {
                return c0371k.m1040M0();
            }
            Object objMo4011b = abstractC1807e5.mo4011b(c1795d5, interfaceC1870j8, iM1064f >>> 3);
            if (objMo4011b == null) {
                return abstractC2027w9.m4724b(0, c0371k, c1788ca);
            }
            abstractC1807e5.mo4017h(c0371k, objMo4011b, c1795d5, c1915n5);
            return true;
        }
        Object objMo4011b2 = null;
        ByteString byteStringM1092t = null;
        while (c0371k.m1058c() != Integer.MAX_VALUE) {
            int iM1064f2 = c0371k.m1064f();
            if (iM1064f2 == 16) {
                iM1105z0 = c0371k.m1105z0();
                objMo4011b2 = abstractC1807e5.mo4011b(c1795d5, interfaceC1870j8, iM1105z0);
            } else if (iM1064f2 == 26) {
                if (objMo4011b2 != null) {
                    abstractC1807e5.mo4017h(c0371k, objMo4011b2, c1795d5, c1915n5);
                } else {
                    byteStringM1092t = c0371k.m1092t();
                }
            } else if (!c0371k.m1040M0()) {
                break;
            }
        }
        if (c0371k.m1064f() != 12) {
            throw C1760a7.m3911a();
        }
        if (byteStringM1092t != null) {
            if (objMo4011b2 != null) {
                abstractC1807e5.mo4018i(byteStringM1092t, objMo4011b2, c1795d5, c1915n5);
                return true;
            }
            ((C1800da) abstractC2027w9).getClass();
            c1788ca.m3976d((iM1105z0 << 3) | 2, byteStringM1092t);
        }
        return true;
    }
}
