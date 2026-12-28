package com.sec.spac.shaded.google.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.b1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3432b1 extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    public static final C3432b1 f19166b;

    /* JADX INFO: renamed from: a */
    public boolean f19167a = true;

    static {
        C3432b1 c3432b1 = new C3432b1();
        f19166b = c3432b1;
        c3432b1.f19167a = false;
    }

    /* JADX INFO: renamed from: a */
    public static int m10442a(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof InterfaceC3463j0) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        int iM10716b = AbstractC3487p0.m10716b(bArr, length, 0, length);
        if (iM10716b == 0) {
            return 1;
        }
        return iM10716b;
    }

    /* JADX INFO: renamed from: b */
    public final void m10443b() {
        if (!this.f19167a) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final C3432b1 m10444c() {
        if (isEmpty()) {
            return new C3432b1();
        }
        C3432b1 c3432b1 = new C3432b1(this);
        c3432b1.f19167a = true;
        return c3432b1;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m10443b();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        boolean z9;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this != map) {
                if (size() == map.size()) {
                    Iterator it = entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            if (map.containsKey(entry.getKey())) {
                                Object value = entry.getValue();
                                Object obj2 = map.get(entry.getKey());
                                if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                                }
                            }
                        } else {
                            z9 = true;
                        }
                    }
                }
                z9 = false;
            } else {
                z9 = true;
            }
            if (z9) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iM10442a = 0;
        for (Map.Entry entry : entrySet()) {
            iM10442a += m10442a(entry.getValue()) ^ m10442a(entry.getKey());
        }
        return iM10442a;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m10443b();
        byte[] bArr = AbstractC3487p0.f19263a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m10443b();
        for (Object obj : map.keySet()) {
            byte[] bArr = AbstractC3487p0.f19263a;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m10443b();
        return super.remove(obj);
    }
}
