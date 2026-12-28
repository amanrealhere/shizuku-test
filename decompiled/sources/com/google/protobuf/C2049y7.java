package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.protobuf.y7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2049y7 implements Map {

    /* JADX INFO: renamed from: a */
    public final C1761a8 f8322a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f8323b;

    public C2049y7(C1761a8 c1761a8, LinkedHashMap linkedHashMap) {
        this.f8322a = c1761a8;
        this.f8323b = linkedHashMap;
    }

    @Override // java.util.Map
    public final void clear() {
        this.f8322a.m3921b();
        this.f8323b.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f8323b.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f8323b.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return new C2037x7(this.f8322a, this.f8323b.entrySet());
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return this.f8323b.equals(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f8323b.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f8323b.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f8323b.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return new C2037x7(this.f8322a, this.f8323b.keySet());
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f8322a.m3921b();
        Charset charset = AbstractC2048y6.f8318a;
        obj.getClass();
        obj2.getClass();
        return this.f8323b.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.f8322a.m3921b();
        for (Object obj : map.keySet()) {
            Charset charset = AbstractC2048y6.f8318a;
            obj.getClass();
            map.get(obj).getClass();
        }
        this.f8323b.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        this.f8322a.m3921b();
        return this.f8323b.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f8323b.size();
    }

    public final String toString() {
        return this.f8323b.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        return new C2013v7(this.f8322a, this.f8323b.values());
    }
}
