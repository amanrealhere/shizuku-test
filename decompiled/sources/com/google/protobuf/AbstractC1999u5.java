package com.google.protobuf;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import p474u9.AbstractC10116f5;

/* JADX INFO: renamed from: com.google.protobuf.u5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1999u5 extends AbstractC1987t5 implements InterfaceC2059z5 {

    /* JADX INFO: renamed from: e */
    public C1891l5 f8136e;

    @Override // com.google.protobuf.AbstractC1987t5, com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: C */
    public final AbstractC1752a mo3857C(C1878k4 c1878k4) {
        if (!c1878k4.f7734d.m4687U()) {
            return super.mo3857C(c1878k4);
        }
        m4668i0(c1878k4);
        if (c1878k4.m4203o() != EnumC1854i4.MESSAGE) {
            throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
        }
        m4664d0();
        Object objM4274f = this.f8136e.m4274f(c1878k4);
        if (objM4274f == null) {
            C1998u4 c1998u4 = new C1998u4(c1878k4.m4206r());
            this.f8136e.m4279m(c1878k4, c1998u4);
            m4634Z();
            return c1998u4;
        }
        if (objM4274f instanceof AbstractC1752a) {
            return (AbstractC1752a) objM4274f;
        }
        if (!(objM4274f instanceof AbstractC1777c)) {
            throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
        }
        AbstractC1752a abstractC1752aMo3883d = ((AbstractC1777c) objM4274f).mo3883d();
        this.f8136e.m4279m(c1878k4, abstractC1752aMo3883d);
        m4634Z();
        return abstractC1752aMo3883d;
    }

    @Override // com.google.protobuf.AbstractC1987t5, com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: M */
    public final AbstractC1752a mo3866M(C1878k4 c1878k4) {
        return c1878k4.f7734d.m4687U() ? new C1998u4(c1878k4.m4206r()) : super.mo3866M(c1878k4);
    }

    @Override // com.google.protobuf.AbstractC1987t5, com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public AbstractC1999u5 mo3873w(C1878k4 c1878k4, Object obj) {
        if (!c1878k4.f7734d.m4687U()) {
            super.mo3873w(c1878k4, obj);
            return this;
        }
        m4668i0(c1878k4);
        m4664d0();
        this.f8136e.m4269a(c1878k4, obj);
        m4634Z();
        return this;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4664d0() {
        if (this.f8136e == null) {
            C1915n5 c1915n5 = C1915n5.f7864d;
            C1871j9 c1871j9M4166g = C1871j9.m4166g();
            C1891l5 c1891l5 = new C1891l5();
            c1891l5.f7794a = c1871j9M4166g;
            c1891l5.f7796c = true;
            this.f8136e = c1891l5;
        }
    }

    @Override // com.google.protobuf.AbstractC1987t5, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: e */
    public final boolean mo4224e(C1878k4 c1878k4) {
        if (!c1878k4.f7734d.m4687U()) {
            return super.mo4224e(c1878k4);
        }
        m4668i0(c1878k4);
        C1891l5 c1891l5 = this.f8136e;
        return c1891l5 != null && c1891l5.m4275g(c1878k4);
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m4665e0() {
        C1891l5 c1891l5 = this.f8136e;
        return c1891l5 == null || c1891l5.m4276h();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m4666f0(AbstractC2047y5 abstractC2047y5) {
        if (abstractC2047y5.f8317c != null) {
            m4664d0();
            this.f8136e.m4277i(abstractC2047y5.f8317c);
            m4634Z();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m4667g0(AbstractC1957r abstractC1957r, C1795d5 c1795d5, int i11) {
        m4664d0();
        abstractC1957r.getClass();
        return AbstractC10116f5.m19355b(abstractC1957r, mo3858E(), c1795d5, mo3893g(), new C2001u7(5, this.f8136e), i11);
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public AbstractC1999u5 mo4498h0(C1878k4 c1878k4, Object obj) {
        if (!c1878k4.f7734d.m4687U()) {
            super.mo4498h0(c1878k4, obj);
            return this;
        }
        m4668i0(c1878k4);
        m4664d0();
        this.f8136e.m4279m(c1878k4, obj);
        m4634Z();
        return this;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m4668i0(C1878k4 c1878k4) {
        if (c1878k4.f7728M != mo3893g()) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
    }

    @Override // com.google.protobuf.AbstractC1987t5, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: o */
    public final Object mo4226o(C1878k4 c1878k4) {
        if (!c1878k4.f7734d.m4687U()) {
            return super.mo4226o(c1878k4);
        }
        m4668i0(c1878k4);
        C1891l5 c1891l5 = this.f8136e;
        Object objM4266k = c1891l5 == null ? null : C1891l5.m4266k(c1878k4, c1891l5.m4274f(c1878k4), true);
        if (objM4266k == null) {
            return c1878k4.m4203o() == EnumC1854i4.MESSAGE ? C2010v4.m4710D(c1878k4.m4206r()) : c1878k4.m4200l();
        }
        return objM4266k;
    }

    @Override // com.google.protobuf.AbstractC1987t5, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: u */
    public final Map mo4227u() {
        TreeMap treeMapM4630T = m4630T();
        C1891l5 c1891l5 = this.f8136e;
        if (c1891l5 != null) {
            treeMapM4630T.putAll(c1891l5.m4273e());
        }
        return Collections.unmodifiableMap(treeMapM4630T);
    }
}
