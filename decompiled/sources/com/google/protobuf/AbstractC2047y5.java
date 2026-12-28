package com.google.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: com.google.protobuf.y5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2047y5 extends AbstractC1880k6 implements InterfaceC2059z5 {

    /* JADX INFO: renamed from: c */
    public final C1915n5 f8317c;

    public AbstractC2047y5() {
        this.f8317c = new C1915n5();
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: I */
    public final Map mo4223I() {
        TreeMap treeMapM4222H = m4222H(false);
        treeMapM4222H.putAll(this.f8317c.m4342g());
        return Collections.unmodifiableMap(treeMapM4222H);
    }

    /* JADX INFO: renamed from: N */
    public final Object m4758N(C1868j6 c1868j6) {
        c1868j6.getClass();
        if (c1868j6.m4164b().f7728M != mo3851J().f7654a) {
            StringBuilder sb2 = new StringBuilder("Extension is for type \"");
            sb2.append(c1868j6.m4164b().f7728M.f7411e);
            sb2.append("\" which does not match message type \"");
            throw new IllegalArgumentException(AbstractC0073a.m167s(sb2, mo3851J().f7654a.f7411e, "\"."));
        }
        C1878k4 c1878k4M4164b = c1868j6.m4164b();
        Object objM4343h = this.f8317c.m4343h(c1878k4M4164b);
        if (objM4343h != null) {
            return c1868j6.m4163a(objM4343h);
        }
        if (c1878k4M4164b.m4213y()) {
            return Collections.EMPTY_LIST;
        }
        return c1878k4M4164b.m4203o() == EnumC1854i4.MESSAGE ? c1868j6.f7672c : c1868j6.m4163a(c1878k4M4164b.m4200l());
    }

    /* JADX INFO: renamed from: O */
    public final InterfaceC2011v5 m4759O() {
        return this.f8317c.f7865a.isEmpty() ? C2035x5.f8243b : new C2023w5(this);
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public boolean mo3882b() {
        for (C1878k4 c1878k4 : mo3851J().f7654a.m3905n()) {
            if (c1878k4.m4214z() && !mo4224e(c1878k4)) {
                return false;
            }
            if (c1878k4.m4203o() == EnumC1854i4.MESSAGE) {
                if (c1878k4.m4213y()) {
                    Iterator it = ((List) mo4226o(c1878k4)).iterator();
                    while (it.hasNext()) {
                        if (!((AbstractC1777c) it.next()).mo3882b()) {
                            return false;
                        }
                    }
                } else if (mo4224e(c1878k4) && !((AbstractC1777c) mo4226o(c1878k4)).mo3882b()) {
                    return false;
                }
            }
        }
        return this.f8317c.m4347m();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: e */
    public final boolean mo4224e(C1878k4 c1878k4) {
        if (!c1878k4.f7734d.m4687U()) {
            return super.mo4224e(c1878k4);
        }
        if (c1878k4.f7728M == mo3851J().f7654a) {
            return this.f8317c.m4346l(c1878k4);
        }
        throw new IllegalArgumentException("FieldDescriptor does not match message type.");
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: o */
    public final Object mo4226o(C1878k4 c1878k4) {
        if (!c1878k4.f7734d.m4687U()) {
            return super.mo4226o(c1878k4);
        }
        if (c1878k4.f7728M != mo3851J().f7654a) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
        Object objM4343h = this.f8317c.m4343h(c1878k4);
        if (objM4343h != null) {
            return objM4343h;
        }
        if (c1878k4.m4213y()) {
            return Collections.EMPTY_LIST;
        }
        return c1878k4.m4203o() == EnumC1854i4.MESSAGE ? C2010v4.m4710D(c1878k4.m4206r()) : c1878k4.m4200l();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: u */
    public final Map mo4227u() {
        TreeMap treeMapM4222H = m4222H(false);
        treeMapM4222H.putAll(this.f8317c.m4342g());
        return Collections.unmodifiableMap(treeMapM4222H);
    }

    public AbstractC2047y5(AbstractC1999u5 abstractC1999u5) {
        C1915n5 c1915n5M4270b;
        super(abstractC1999u5);
        C1891l5 c1891l5 = abstractC1999u5.f8136e;
        if (c1891l5 == null) {
            c1915n5M4270b = C1915n5.f7864d;
        } else {
            c1915n5M4270b = c1891l5.m4270b(true);
        }
        this.f8317c = c1915n5M4270b;
    }
}
