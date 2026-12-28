package com.google.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.v4 */
/* JADX INFO: loaded from: classes.dex */
public final class C2010v4 extends AbstractC1777c {

    /* JADX INFO: renamed from: b */
    public final C1757a4 f8170b;

    /* JADX INFO: renamed from: c */
    public final C1915n5 f8171c;

    /* JADX INFO: renamed from: d */
    public final C1878k4[] f8172d;

    /* JADX INFO: renamed from: e */
    public final C1776ba f8173e;

    /* JADX INFO: renamed from: f */
    public int f8174f = -1;

    public C2010v4(C1757a4 c1757a4, C1915n5 c1915n5, C1878k4[] c1878k4Arr, C1776ba c1776ba) {
        this.f8170b = c1757a4;
        this.f8171c = c1915n5;
        this.f8172d = c1878k4Arr;
        this.f8173e = c1776ba;
    }

    /* JADX INFO: renamed from: D */
    public static C2010v4 m4710D(C1757a4 c1757a4) {
        return new C2010v4(c1757a4, C1915n5.f7864d, new C1878k4[c1757a4.f7409c.f7529M.size()], C1776ba.f7465b);
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return new C1998u4(this.f8170b);
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: C */
    public final AbstractC1752a mo3883d() {
        C1998u4 c1998u4 = new C1998u4(this.f8170b);
        c1998u4.m4662T(this);
        return c1998u4;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return m4710D(this.f8170b);
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        Iterator it = this.f8170b.m3905n().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            C1915n5 c1915n5 = this.f8171c;
            if (!zHasNext) {
                return c1915n5.m4347m();
            }
            C1878k4 c1878k4 = (C1878k4) it.next();
            if (c1878k4.m4214z() && !c1915n5.m4346l(c1878k4)) {
                return false;
            }
        }
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: d */
    public final InterfaceC1858i8 mo3883d() {
        C1998u4 c1998u4 = new C1998u4(this.f8170b);
        c1998u4.m4662T(this);
        return c1998u4;
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: e */
    public final boolean mo4224e(C1878k4 c1878k4) {
        if (c1878k4.f7728M == this.f8170b) {
            return this.f8171c.m4346l(c1878k4);
        }
        throw new IllegalArgumentException("FieldDescriptor does not match message type.");
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        boolean z9 = this.f8170b.m3908q().f8075e;
        C1776ba c1776ba = this.f8173e;
        int i11 = 0;
        C1915n5 c1915n5 = this.f8171c;
        if (z9) {
            C1871j9 c1871j9 = c1915n5.f7865a;
            int size = c1871j9.f7679a.size();
            while (i11 < size) {
                C1915n5.m4340x(c1871j9.m4169c(i11), abstractC1993u);
                i11++;
            }
            Iterator it = c1871j9.m4170d().iterator();
            while (it.hasNext()) {
                C1915n5.m4340x((Map.Entry) it.next(), abstractC1993u);
            }
            c1776ba.m3950l(abstractC1993u);
            return;
        }
        C1871j9 c1871j10 = c1915n5.f7865a;
        int size2 = c1871j10.f7679a.size();
        while (i11 < size2) {
            Map.Entry entryM4169c = c1871j10.m4169c(i11);
            C1915n5.m4339w((InterfaceC1903m5) entryM4169c.getKey(), entryM4169c.getValue(), abstractC1993u);
            i11++;
        }
        for (Map.Entry entry : c1871j10.m4170d()) {
            C1915n5.m4339w((InterfaceC1903m5) entry.getKey(), entry.getValue(), abstractC1993u);
        }
        c1776ba.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return this.f8170b;
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public final int mo3885k() {
        int iM4345k;
        int iMo3885k;
        int i11 = this.f8174f;
        if (i11 != -1) {
            return i11;
        }
        boolean z9 = this.f8170b.m3908q().f8075e;
        C1776ba c1776ba = this.f8173e;
        C1915n5 c1915n5 = this.f8171c;
        if (z9) {
            iM4345k = c1915n5.m4344i();
            iMo3885k = c1776ba.m3948h();
        } else {
            iM4345k = c1915n5.m4345k();
            iMo3885k = c1776ba.mo3885k();
        }
        int i12 = iMo3885k + iM4345k;
        this.f8174f = i12;
        return i12;
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: n */
    public final C1776ba mo4225n() {
        return this.f8173e;
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: o */
    public final Object mo4226o(C1878k4 c1878k4) {
        if (c1878k4.f7728M != this.f8170b) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
        Object objM4343h = this.f8171c.m4343h(c1878k4);
        if (objM4343h != null) {
            return objM4343h;
        }
        if (c1878k4.m4213y()) {
            return Collections.EMPTY_LIST;
        }
        return c1878k4.m4203o() == EnumC1854i4.MESSAGE ? m4710D(c1878k4.m4206r()) : c1878k4.m4200l();
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return new C1998u4(this.f8170b);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: u */
    public final Map mo4227u() {
        return this.f8171c.m4342g();
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return new C1974s4(this);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return m4710D(this.f8170b);
    }
}
