package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.protobuf.b8 */
/* JADX INFO: loaded from: classes.dex */
public final class C1774b8 extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    public static final C1774b8 f7459b;

    /* JADX INFO: renamed from: a */
    public boolean f7460a = true;

    static {
        C1774b8 c1774b8 = new C1774b8();
        f7459b = c1774b8;
        c1774b8.f7460a = false;
    }

    /* JADX INFO: renamed from: a */
    public static int m3938a(Map map) {
        int iM3939b = 0;
        for (Map.Entry entry : map.entrySet()) {
            iM3939b += m3939b(entry.getValue()) ^ m3939b(entry.getKey());
        }
        return iM3939b;
    }

    /* JADX INFO: renamed from: b */
    public static int m3939b(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof InterfaceC1988t6) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        Charset charset = AbstractC2048y6.f8318a;
        int i11 = length;
        for (byte b9 : bArr) {
            i11 = (i11 * 31) + b9;
        }
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public static LinkedHashMap m3940c(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(((map.size() * 4) / 3) + 1);
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                value = Arrays.copyOf(bArr, bArr.length);
            }
            linkedHashMap.put(key, value);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3941e(Map map, Map map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj = map2.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj) : value.equals(obj))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m3942d();
        super.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m3942d() {
        if (!this.f7460a) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return (obj instanceof Map) && m3941e(this, (Map) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return m3938a(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m3942d();
        Charset charset = AbstractC2048y6.f8318a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m3942d();
        for (Object obj : map.keySet()) {
            Charset charset = AbstractC2048y6.f8318a;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m3942d();
        return super.remove(obj);
    }
}
