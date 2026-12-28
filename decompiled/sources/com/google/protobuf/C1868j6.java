package com.google.protobuf;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.j6 */
/* JADX INFO: loaded from: classes.dex */
public final class C1868j6 {

    /* JADX INFO: renamed from: a */
    public C1772b6 f7670a;

    /* JADX INFO: renamed from: b */
    public final Class f7671b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1777c f7672c;

    /* JADX INFO: renamed from: d */
    public final Method f7673d;

    /* JADX INFO: renamed from: e */
    public final Method f7674e;

    /* JADX INFO: renamed from: f */
    public final EnumC2022w4 f7675f;

    public C1868j6(AbstractC1777c abstractC1777c, EnumC2022w4 enumC2022w4) {
        if (AbstractC1777c.class.isAssignableFrom(C1821f7.class) && !C1821f7.class.isInstance(abstractC1777c)) {
            throw new IllegalArgumentException("Bad messageDefaultInstance for ".concat(C1821f7.class.getName()));
        }
        this.f7670a = null;
        this.f7671b = C1821f7.class;
        this.f7672c = abstractC1777c;
        if (InterfaceC1762a9.class.isAssignableFrom(C1821f7.class)) {
            this.f7673d = AbstractC1880k6.m4215D(C1821f7.class, "valueOf", new Class[]{C1842h4.class});
            this.f7674e = AbstractC1880k6.m4215D(C1821f7.class, "getValueDescriptor", new Class[0]);
        } else {
            this.f7673d = null;
            this.f7674e = null;
        }
        this.f7675f = enumC2022w4;
    }

    /* JADX INFO: renamed from: a */
    public final Object m4163a(Object obj) {
        C1878k4 c1878k4M4164b = m4164b();
        if (!c1878k4M4164b.m4213y()) {
            return m4165c(obj);
        }
        if (c1878k4M4164b.m4203o() != EnumC1854i4.MESSAGE && c1878k4M4164b.m4203o() != EnumC1854i4.ENUM) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(m4165c(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final C1878k4 m4164b() {
        C1772b6 c1772b6 = this.f7670a;
        if (c1772b6 != null) {
            return c1772b6.f7449b;
        }
        throw new IllegalStateException("getDescriptor() called before internalInit()");
    }

    /* JADX INFO: renamed from: c */
    public final Object m4165c(Object obj) {
        int i11 = AbstractC1975s5.f8079a[m4164b().m4203o().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return AbstractC1880k6.m4216E(null, this.f7673d, new Object[]{obj});
            }
        } else if (!this.f7671b.isInstance(obj)) {
            return this.f7672c.mo3886q().mo3863J((AbstractC1777c) obj).mo3874z();
        }
        return obj;
    }
}
