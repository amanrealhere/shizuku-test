package com.google.protobuf;

import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import p004a3.C0080h;
import p008a7.C0138j0;

/* JADX INFO: renamed from: com.google.protobuf.d6 */
/* JADX INFO: loaded from: classes.dex */
public final class C1796d6 extends C0080h {

    /* JADX INFO: renamed from: H */
    public final Method f7509H;

    /* JADX INFO: renamed from: L */
    public final Method f7510L;

    /* JADX INFO: renamed from: M */
    public final Method f7511M;

    /* JADX INFO: renamed from: d */
    public final C1818f4 f7512d;

    /* JADX INFO: renamed from: e */
    public final Method f7513e;

    /* JADX INFO: renamed from: f */
    public final Method f7514f;

    /* JADX INFO: renamed from: s */
    public final boolean f7515s;

    public C1796d6(C1878k4 c1878k4, String str, Class cls, Class cls2) {
        super(str, cls, cls2);
        this.f7512d = c1878k4.m4201m();
        this.f7513e = AbstractC1880k6.m4215D((Class) this.f202b, "valueOf", new Class[]{C1842h4.class});
        this.f7514f = AbstractC1880k6.m4215D((Class) this.f202b, "getValueDescriptor", new Class[0]);
        boolean zM4195A = c1878k4.m4195A();
        this.f7515s = !zM4195A;
        if (zM4195A) {
            return;
        }
        String strM8493j = AbstractC2834b.m8493j("get", str, "Value");
        Class cls3 = Integer.TYPE;
        this.f7509H = AbstractC1880k6.m4215D(cls, strM8493j, new Class[]{cls3});
        this.f7510L = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8493j("get", str, "Value"), new Class[]{cls3});
        AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8493j("set", str, "Value"), new Class[]{cls3, cls3});
        this.f7511M = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8493j("add", str, "Value"), new Class[]{cls3});
    }

    @Override // p004a3.C0080h, com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: b */
    public final Object mo268b(AbstractC1880k6 abstractC1880k6) {
        ArrayList arrayList = new ArrayList();
        C0138j0 c0138j0 = (C0138j0) this.f203c;
        int iIntValue = ((Integer) AbstractC1880k6.m4216E(abstractC1880k6, (Method) c0138j0.f390g, new Object[0])).intValue();
        for (int i11 = 0; i11 < iIntValue; i11++) {
            arrayList.add(this.f7515s ? this.f7512d.m4034m(((Integer) AbstractC1880k6.m4216E(abstractC1880k6, this.f7509H, new Object[]{Integer.valueOf(i11)})).intValue()) : AbstractC1880k6.m4216E(AbstractC1880k6.m4216E(abstractC1880k6, (Method) c0138j0.f387d, new Object[]{Integer.valueOf(i11)}), this.f7514f, new Object[0]));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // p004a3.C0080h, com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: d */
    public final Object mo270d(AbstractC1987t5 abstractC1987t5) {
        ArrayList arrayList = new ArrayList();
        C0138j0 c0138j0 = (C0138j0) this.f203c;
        int iIntValue = ((Integer) AbstractC1880k6.m4216E(abstractC1987t5, (Method) c0138j0.f391h, new Object[0])).intValue();
        for (int i11 = 0; i11 < iIntValue; i11++) {
            arrayList.add(this.f7515s ? this.f7512d.m4034m(((Integer) AbstractC1880k6.m4216E(abstractC1987t5, this.f7510L, new Object[]{Integer.valueOf(i11)})).intValue()) : AbstractC1880k6.m4216E(AbstractC1880k6.m4216E(abstractC1987t5, (Method) c0138j0.f388e, new Object[]{Integer.valueOf(i11)}), this.f7514f, new Object[0]));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // p004a3.C0080h, com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: k */
    public final void mo277k(AbstractC1987t5 abstractC1987t5, Object obj) {
        if (this.f7515s) {
            AbstractC1880k6.m4216E(abstractC1987t5, this.f7511M, new Object[]{Integer.valueOf(((C1842h4) obj).f7613c.f8028e)});
        } else {
            super.mo277k(abstractC1987t5, AbstractC1880k6.m4216E(null, this.f7513e, new Object[]{obj}));
        }
    }
}
