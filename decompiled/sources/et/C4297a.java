package et;

import bv.InterfaceC1209e;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: et.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4297a implements Map, InterfaceC1209e {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f21561a = new ConcurrentHashMap(32);

    @Override // java.util.Map
    public final void clear() {
        this.f21561a.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f21561a.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f21561a.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        Set setEntrySet = this.f21561a.entrySet();
        AbstractC6405j.m14277e(setEntrySet, "delegate.entries");
        return setEntrySet;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj instanceof Map) {
            return obj.equals(this.f21561a);
        }
        return false;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f21561a.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f21561a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f21561a.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        Set setKeySet = this.f21561a.keySet();
        AbstractC6405j.m14277e(setKeySet, "delegate.keys");
        return setKeySet;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f21561a.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map from) {
        AbstractC6405j.m14278f(from, "from");
        this.f21561a.putAll(from);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f21561a.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f21561a.size();
    }

    public final String toString() {
        return "ConcurrentMapJvm by " + this.f21561a;
    }

    @Override // java.util.Map
    public final Collection values() {
        Collection collectionValues = this.f21561a.values();
        AbstractC6405j.m14277e(collectionValues, "delegate.values");
        return collectionValues;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        return this.f21561a.remove(obj, obj2);
    }
}
