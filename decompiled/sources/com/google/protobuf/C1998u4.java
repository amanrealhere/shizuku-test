package com.google.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: com.google.protobuf.u4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1998u4 extends AbstractC1752a {

    /* JADX INFO: renamed from: a */
    public final C1757a4 f8132a;

    /* JADX INFO: renamed from: b */
    public final C1891l5 f8133b;

    /* JADX INFO: renamed from: c */
    public final C1878k4[] f8134c;

    /* JADX INFO: renamed from: d */
    public C1776ba f8135d;

    public C1998u4(C1757a4 c1757a4) {
        this.f8132a = c1757a4;
        C1915n5 c1915n5 = C1915n5.f7864d;
        C1871j9 c1871j9M4166g = C1871j9.m4166g();
        C1891l5 c1891l5 = new C1891l5();
        c1891l5.f7794a = c1871j9M4166g;
        c1891l5.f7796c = true;
        this.f8133b = c1891l5;
        this.f8135d = C1776ba.f7465b;
        this.f8134c = new C1878k4[c1757a4.f7409c.f7529M.size()];
    }

    /* JADX INFO: renamed from: V */
    public static void m4659V(C1878k4 c1878k4, Object obj) {
        int i11 = AbstractC1986t4.f8105a[c1878k4.m4207s().ordinal()];
        if (i11 != 1) {
            if (i11 == 2 && (obj instanceof AbstractC1752a)) {
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(c1878k4.f7734d.f8154e), c1878k4.m4205q().m4678a(), obj.getClass().getName()));
            }
        } else {
            obj.getClass();
            if (!(obj instanceof C1842h4)) {
                throw new IllegalArgumentException("DynamicMessage should use EnumValueDescriptor to set Enum Value.");
            }
        }
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: C */
    public final AbstractC1752a mo3857C(C1878k4 c1878k4) {
        AbstractC1752a abstractC1752aMo3883d;
        m4663U(c1878k4);
        if (c1878k4.m4209u()) {
            throw new UnsupportedOperationException("Nested builder not supported for map fields.");
        }
        if (c1878k4.m4203o() != EnumC1854i4.MESSAGE) {
            throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
        }
        C1891l5 c1891l5 = this.f8133b;
        Object objM4274f = c1891l5.m4274f(c1878k4);
        if (objM4274f == null) {
            abstractC1752aMo3883d = new C1998u4(c1878k4.m4206r());
        } else if (objM4274f instanceof AbstractC1752a) {
            abstractC1752aMo3883d = (AbstractC1752a) objM4274f;
        } else {
            if (objM4274f instanceof C1881k7) {
                objM4274f = ((C1881k7) objM4274f).m4228a();
            }
            if (!(objM4274f instanceof AbstractC1777c)) {
                throw new IllegalArgumentException(AbstractC0073a.m161m("Cannot convert ", objM4274f.getClass(), " to Message.Builder"));
            }
            abstractC1752aMo3883d = ((AbstractC1777c) objM4274f).mo3883d();
        }
        c1891l5.m4279m(c1878k4, abstractC1752aMo3883d);
        return abstractC1752aMo3883d;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        m4662T(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        m4662T(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: L */
    public final AbstractC1752a mo3865L(C1776ba c1776ba) {
        C1776ba c1776ba2 = this.f8135d;
        C2039x9 c2039x9M3946j = C1776ba.m3946j();
        c2039x9M3946j.m4748B(c1776ba2);
        c2039x9M3946j.m4748B(c1776ba);
        this.f8135d = c2039x9M3946j.mo3874z();
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: M */
    public final AbstractC1752a mo3866M(C1878k4 c1878k4) {
        m4663U(c1878k4);
        if (c1878k4.m4203o() == EnumC1854i4.MESSAGE) {
            return new C1998u4(c1878k4.m4206r());
        }
        throw new IllegalArgumentException("newBuilderForField is only valid for fields with message type.");
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: O */
    public final AbstractC1752a mo4498h0(C1878k4 c1878k4, Object obj) {
        m4663U(c1878k4);
        if (c1878k4.m4213y()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m4659V(c1878k4, it.next());
            }
        } else {
            m4659V(c1878k4, obj);
        }
        C1926o4 c1926o4 = c1878k4.f7730X;
        C1891l5 c1891l5 = this.f8133b;
        if (c1926o4 != null) {
            int i11 = c1926o4.f7894c;
            C1878k4[] c1878k4Arr = this.f8134c;
            C1878k4 c1878k5 = c1878k4Arr[i11];
            if (c1878k5 != null && c1878k5 != c1878k4) {
                c1891l5.m4271c(c1878k5);
            }
            c1878k4Arr[i11] = c1878k4;
        } else if (!c1878k4.m4208t() && !c1878k4.m4213y() && obj.equals(c1878k4.m4200l())) {
            c1891l5.m4271c(c1878k4);
            return this;
        }
        c1891l5.m4279m(c1878k4, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3869Q(C1776ba c1776ba) {
        this.f8135d = c1776ba;
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final C2010v4 mo3874z() {
        if (mo3882b()) {
            return mo3894t();
        }
        C1915n5 c1915n5M4270b = this.f8133b.m4270b(false);
        C1878k4[] c1878k4Arr = this.f8134c;
        throw AbstractC1752a.m3854N(new C2010v4(this.f8132a, c1915n5M4270b, (C1878k4[]) Arrays.copyOf(c1878k4Arr, c1878k4Arr.length), this.f8135d));
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final C2010v4 mo3894t() {
        C1757a4 c1757a4 = this.f8132a;
        boolean z9 = c1757a4.m3908q().f8069H;
        C1891l5 c1891l5 = this.f8133b;
        if (z9) {
            for (C1878k4 c1878k4 : c1757a4.m3905n()) {
                if (c1878k4.m4210v() && !c1891l5.m4275g(c1878k4)) {
                    if (c1878k4.m4203o() == EnumC1854i4.MESSAGE) {
                        c1891l5.m4279m(c1878k4, C2010v4.m4710D(c1878k4.m4206r()));
                    } else {
                        c1891l5.m4279m(c1878k4, c1878k4.m4200l());
                    }
                }
            }
        }
        C1915n5 c1915n5M4270b = c1891l5.m4270b(true);
        C1878k4[] c1878k4Arr = this.f8134c;
        return new C2010v4(c1757a4, c1915n5M4270b, (C1878k4[]) Arrays.copyOf(c1878k4Arr, c1878k4Arr.length), this.f8135d);
    }

    /* JADX INFO: renamed from: T */
    public final C1998u4 m4662T(AbstractC1777c abstractC1777c) {
        if (!(abstractC1777c instanceof C2010v4)) {
            super.mo3863J(abstractC1777c);
            return this;
        }
        C2010v4 c2010v4 = (C2010v4) abstractC1777c;
        C1878k4[] c1878k4Arr = c2010v4.f8172d;
        if (c2010v4.f8170b != this.f8132a) {
            throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
        }
        C1915n5 c1915n5 = c2010v4.f8171c;
        C1891l5 c1891l5 = this.f8133b;
        c1891l5.m4277i(c1915n5);
        C1776ba c1776ba = c2010v4.f8173e;
        C1776ba c1776ba2 = this.f8135d;
        C2039x9 c2039x9M3946j = C1776ba.m3946j();
        c2039x9M3946j.m4748B(c1776ba2);
        c2039x9M3946j.m4748B(c1776ba);
        this.f8135d = c2039x9M3946j.mo3874z();
        int i11 = 0;
        while (true) {
            C1878k4[] c1878k4Arr2 = this.f8134c;
            if (i11 >= c1878k4Arr2.length) {
                return this;
            }
            C1878k4 c1878k4 = c1878k4Arr2[i11];
            if (c1878k4 == null) {
                c1878k4Arr2[i11] = c1878k4Arr[i11];
            } else {
                C1878k4 c1878k5 = c1878k4Arr[i11];
                if (c1878k5 != null && c1878k4 != c1878k5) {
                    c1891l5.m4271c(c1878k4);
                    c1878k4Arr2[i11] = c1878k4Arr[i11];
                }
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m4663U(C1878k4 c1878k4) {
        if (c1878k4.f7728M != this.f8132a) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C2010v4.m4710D(this.f8132a);
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        Iterator it = this.f8132a.m3905n().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            C1891l5 c1891l5 = this.f8133b;
            if (!zHasNext) {
                return c1891l5.m4276h();
            }
            C1878k4 c1878k4 = (C1878k4) it.next();
            if (c1878k4.m4214z() && !c1891l5.m4275g(c1878k4)) {
                return false;
            }
        }
    }

    public final Object clone() {
        C1998u4 c1998u4 = new C1998u4(this.f8132a);
        c1998u4.f8133b.m4277i(this.f8133b.m4270b(false));
        C1776ba c1776ba = this.f8135d;
        C1776ba c1776ba2 = c1998u4.f8135d;
        C2039x9 c2039x9M3946j = C1776ba.m3946j();
        c2039x9M3946j.m4748B(c1776ba2);
        c2039x9M3946j.m4748B(c1776ba);
        c1998u4.f8135d = c2039x9M3946j.mo3874z();
        C1878k4[] c1878k4Arr = c1998u4.f8134c;
        C1878k4[] c1878k4Arr2 = this.f8134c;
        System.arraycopy(c1878k4Arr2, 0, c1878k4Arr, 0, c1878k4Arr2.length);
        return c1998u4;
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: e */
    public final boolean mo4224e(C1878k4 c1878k4) {
        m4663U(c1878k4);
        return this.f8133b.m4275g(c1878k4);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return this.f8132a;
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: n */
    public final C1776ba mo4225n() {
        return this.f8135d;
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: o */
    public final Object mo4226o(C1878k4 c1878k4) {
        m4663U(c1878k4);
        Object objM4266k = C1891l5.m4266k(c1878k4, this.f8133b.m4274f(c1878k4), true);
        if (objM4266k != null) {
            return objM4266k;
        }
        if (c1878k4.m4213y()) {
            return Collections.EMPTY_LIST;
        }
        return c1878k4.m4203o() == EnumC1854i4.MESSAGE ? C2010v4.m4710D(c1878k4.m4206r()) : c1878k4.m4200l();
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: u */
    public final Map mo4227u() {
        return this.f8133b.m4273e();
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: w */
    public final AbstractC1752a mo3873w(C1878k4 c1878k4, Object obj) {
        m4663U(c1878k4);
        m4659V(c1878k4, obj);
        this.f8133b.m4269a(c1878k4, obj);
        return this;
    }
}
