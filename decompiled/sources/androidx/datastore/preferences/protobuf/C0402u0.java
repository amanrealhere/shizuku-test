package androidx.datastore.preferences.protobuf;

import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0402u0 implements InterfaceC0352d1 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0340a f1744a;

    /* JADX INFO: renamed from: b */
    public final C0376l1 f1745b;

    /* JADX INFO: renamed from: c */
    public final C0386p f1746c;

    public C0402u0(C0376l1 c0376l1, C0386p c0386p, AbstractC0340a abstractC0340a) {
        this.f1745b = c0376l1;
        c0386p.getClass();
        this.f1746c = c0386p;
        this.f1744a = abstractC0340a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: a */
    public final void mo905a(Object obj, Object obj2) {
        AbstractC0355e1.m937k(this.f1745b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: b */
    public final void mo906b(Object obj) {
        this.f1745b.getClass();
        C0373k1 c0373k1 = ((AbstractC0341a0) obj).unknownFields;
        if (c0373k1.f1685e) {
            c0373k1.f1685e = false;
        }
        this.f1746c.getClass();
        AbstractC2834b.m8509z(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: c */
    public final boolean mo907c(Object obj) {
        this.f1746c.getClass();
        AbstractC2834b.m8509z(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: d */
    public final AbstractC0341a0 mo908d() {
        AbstractC0340a abstractC0340a = this.f1744a;
        return abstractC0340a instanceof AbstractC0341a0 ? ((AbstractC0341a0) abstractC0340a).m895i() : ((AbstractC0410x) ((AbstractC0341a0) abstractC0340a).mo892c(EnumC0416z.NEW_BUILDER)).m1229b();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: e */
    public final void mo909e(Object obj, C0375l0 c0375l0) {
        this.f1746c.getClass();
        AbstractC2834b.m8509z(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: f */
    public final int mo910f(AbstractC0341a0 abstractC0341a0) {
        this.f1745b.getClass();
        C0373k1 c0373k1 = abstractC0341a0.unknownFields;
        int i11 = c0373k1.f1684d;
        if (i11 != -1) {
            return i11;
        }
        int iM1116h = 0;
        for (int i12 = 0; i12 < c0373k1.f1681a; i12++) {
            int i13 = c0373k1.f1682b[i12] >>> 3;
            iM1116h += C0377m.m1116h(3, (C0356f) c0373k1.f1683c[i12]) + C0377m.m1119k(i13) + C0377m.m1118j(2) + (C0377m.m1118j(1) * 2);
        }
        c0373k1.f1684d = iM1116h;
        return iM1116h;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: g */
    public final int mo911g(AbstractC0341a0 abstractC0341a0) {
        this.f1745b.getClass();
        return abstractC0341a0.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: h */
    public final boolean mo912h(AbstractC0341a0 abstractC0341a0, AbstractC0341a0 abstractC0341a1) {
        this.f1745b.getClass();
        return abstractC0341a0.unknownFields.equals(abstractC0341a1.unknownFields);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: i */
    public final void mo913i(Object obj, C0371k c0371k, C0383o c0383o) {
        this.f1745b.getClass();
        C0376l1.m1114a(obj);
        this.f1746c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
