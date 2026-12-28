package p594yr;

import com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3294c;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: yr.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C12862m extends AbstractC3294c implements Map {

    /* JADX INFO: renamed from: c */
    public final HashMap f47595c = new HashMap();

    @Override // com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3294c
    /* JADX INFO: renamed from: a */
    public final Object mo3813a() {
        return this.f47595c;
    }

    /* JADX INFO: renamed from: c */
    public final double m22362c() {
        HashMap map = this.f47595c;
        if (map.isEmpty()) {
            return 0.0d;
        }
        Iterator it = map.values().iterator();
        int i11 = 0;
        int i12 = 0;
        while (it.hasNext()) {
            i12++;
            if (((C12861l) it.next()).m22360d()) {
                i11++;
            }
        }
        return (((double) i11) / ((double) i12)) * 100.0d;
    }

    @Override // java.util.Map
    public final void clear() {
        this.f47595c.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f47595c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f47595c.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f47595c.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj == this || this.f47595c.equals(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f47595c.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f47595c.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f47595c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f47595c.keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f47595c.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.f47595c.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f47595c.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f47595c.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f47595c.values();
    }
}
