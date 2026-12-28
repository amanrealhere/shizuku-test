package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.l5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1891l5 {

    /* JADX INFO: renamed from: a */
    public C1871j9 f7794a;

    /* JADX INFO: renamed from: b */
    public boolean f7795b;

    /* JADX INFO: renamed from: c */
    public boolean f7796c;

    /* JADX INFO: renamed from: d */
    public boolean f7797d;

    /* JADX INFO: renamed from: k */
    public static Object m4266k(InterfaceC1903m5 interfaceC1903m5, Object obj, boolean z9) {
        Object objMo3894t;
        if (obj == null) {
            return obj;
        }
        C1878k4 c1878k4 = (C1878k4) interfaceC1903m5;
        if (c1878k4.m4204p() == EnumC2016va.MESSAGE) {
            if (c1878k4.m4213y()) {
                if (!(obj instanceof List)) {
                    throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
                }
                List arrayList = (List) obj;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    Object obj2 = arrayList.get(i11);
                    if (obj2 instanceof InterfaceC1858i8) {
                        InterfaceC1858i8 interfaceC1858i8 = (InterfaceC1858i8) obj2;
                        objMo3894t = z9 ? interfaceC1858i8.mo3894t() : interfaceC1858i8.mo3874z();
                    } else {
                        objMo3894t = obj2;
                    }
                    if (objMo3894t != obj2) {
                        if (arrayList == obj) {
                            arrayList = new ArrayList(arrayList);
                        }
                        arrayList.set(i11, objMo3894t);
                    }
                }
                return arrayList;
            }
            if (obj instanceof InterfaceC1858i8) {
                InterfaceC1858i8 interfaceC1858i9 = (InterfaceC1858i8) obj;
                return z9 ? interfaceC1858i9.mo3894t() : interfaceC1858i9.mo3874z();
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: l */
    public static void m4267l(C1871j9 c1871j9, boolean z9) {
        int size = c1871j9.f7679a.size();
        for (int i11 = 0; i11 < size; i11++) {
            Map.Entry entryM4169c = c1871j9.m4169c(i11);
            entryM4169c.setValue(m4266k((InterfaceC1903m5) entryM4169c.getKey(), entryM4169c.getValue(), z9));
        }
        for (Map.Entry entry : c1871j9.m4170d()) {
            entry.setValue(m4266k((InterfaceC1903m5) entry.getKey(), entry.getValue(), z9));
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m4268n(C1878k4 c1878k4, Object obj) {
        if (C1915n5.m4335o(c1878k4.m4205q(), obj)) {
            return;
        }
        if (c1878k4.m4205q().m4678a() != EnumC2016va.MESSAGE || !(obj instanceof InterfaceC1858i8)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(c1878k4.f7734d.f8154e), c1878k4.m4205q().m4678a(), obj.getClass().getName()));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4269a(C1878k4 c1878k4, Object obj) {
        List arrayList;
        m4272d();
        if (!c1878k4.m4213y()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        this.f7797d = this.f7797d || (obj instanceof InterfaceC1858i8);
        m4268n(c1878k4, obj);
        Object objM4274f = m4274f(c1878k4);
        if (objM4274f == null) {
            arrayList = new ArrayList();
            this.f7794a.put(c1878k4, arrayList);
        } else {
            arrayList = (List) objM4274f;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b */
    public final C1915n5 m4270b(boolean z9) {
        if (this.f7794a.isEmpty()) {
            return C1915n5.f7864d;
        }
        this.f7796c = false;
        C1871j9 c1871j9M4328b = this.f7794a;
        if (this.f7797d) {
            c1871j9M4328b = C1915n5.m4328b(c1871j9M4328b, false, false);
            m4267l(c1871j9M4328b, z9);
        }
        C1915n5 c1915n5 = new C1915n5(c1871j9M4328b);
        c1915n5.f7867c = this.f7795b;
        return c1915n5;
    }

    /* JADX INFO: renamed from: c */
    public final void m4271c(C1878k4 c1878k4) {
        m4272d();
        this.f7794a.remove(c1878k4);
        if (this.f7794a.isEmpty()) {
            this.f7795b = false;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4272d() {
        if (this.f7796c) {
            return;
        }
        this.f7794a = C1915n5.m4328b(this.f7794a, true, false);
        this.f7796c = true;
    }

    /* JADX INFO: renamed from: e */
    public final Map m4273e() {
        if (!this.f7795b) {
            C1871j9 c1871j9 = this.f7794a;
            return c1871j9.f7681c ? c1871j9 : Collections.unmodifiableMap(c1871j9);
        }
        C1871j9 c1871j9M4328b = C1915n5.m4328b(this.f7794a, false, true);
        if (this.f7794a.f7681c) {
            c1871j9M4328b.m4172f();
            return c1871j9M4328b;
        }
        m4267l(c1871j9M4328b, true);
        return c1871j9M4328b;
    }

    /* JADX INFO: renamed from: f */
    public final Object m4274f(InterfaceC1903m5 interfaceC1903m5) {
        Object obj = this.f7794a.get(interfaceC1903m5);
        return obj instanceof C1881k7 ? ((C1881k7) obj).m4228a() : obj;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m4275g(C1878k4 c1878k4) {
        if (c1878k4.m4213y()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f7794a.get(c1878k4) != null;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m4276h() {
        int size = this.f7794a.f7679a.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!C1915n5.m4334n(this.f7794a.m4169c(i11))) {
                return false;
            }
        }
        Iterator it = this.f7794a.m4170d().iterator();
        while (it.hasNext()) {
            if (!C1915n5.m4334n((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m4277i(C1915n5 c1915n5) {
        m4272d();
        C1871j9 c1871j9 = c1915n5.f7865a;
        int size = c1871j9.f7679a.size();
        for (int i11 = 0; i11 < size; i11++) {
            m4278j(c1871j9.m4169c(i11));
        }
        Iterator it = c1871j9.m4170d().iterator();
        while (it.hasNext()) {
            m4278j((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m4278j(Map.Entry entry) {
        InterfaceC1903m5 interfaceC1903m5 = (InterfaceC1903m5) entry.getKey();
        Object value = entry.getValue();
        boolean z9 = value instanceof C1881k7;
        C1878k4 c1878k4 = (C1878k4) interfaceC1903m5;
        if (c1878k4.m4213y()) {
            if (z9) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            List arrayList = (List) m4274f(c1878k4);
            List list = (List) value;
            int size = list.size();
            if (arrayList == null) {
                arrayList = new ArrayList(size);
                this.f7794a.put(c1878k4, arrayList);
            }
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(C1915n5.m4330d(list.get(i11)));
            }
            return;
        }
        if (c1878k4.m4204p() != EnumC2016va.MESSAGE) {
            if (z9) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.f7794a.put(c1878k4, C1915n5.m4330d(value));
            return;
        }
        Object objM4274f = m4274f(c1878k4);
        if (objM4274f == null) {
            this.f7794a.put(c1878k4, C1915n5.m4330d(value));
            if (z9) {
                this.f7795b = true;
                return;
            }
            return;
        }
        if (z9) {
            value = ((C1881k7) value).m4228a();
        }
        if (objM4274f instanceof InterfaceC1858i8) {
            ((AbstractC1752a) ((InterfaceC1858i8) objM4274f)).mo3863J((AbstractC1777c) ((InterfaceC1870j8) value));
        } else {
            this.f7794a.put(c1878k4, ((AbstractC1752a) ((InterfaceC1870j8) objM4274f).mo3883d()).mo3863J((AbstractC1777c) ((InterfaceC1870j8) value)).mo3874z());
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m4279m(C1878k4 c1878k4, Object obj) {
        m4272d();
        if (!c1878k4.m4213y()) {
            m4268n(c1878k4, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList((List) obj);
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj2 = arrayList.get(i11);
                m4268n(c1878k4, obj2);
                this.f7797d = this.f7797d || (obj2 instanceof InterfaceC1858i8);
            }
            obj = arrayList;
        }
        if (obj instanceof C1881k7) {
            this.f7795b = true;
        }
        this.f7797d = this.f7797d || (obj instanceof InterfaceC1858i8);
        this.f7794a.put(c1878k4, obj);
    }
}
