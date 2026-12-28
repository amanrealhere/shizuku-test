package p077ct;

import bv.InterfaceC1209e;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10305x5;

/* JADX INFO: renamed from: ct.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C3546g implements Map, InterfaceC1209e {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f19359a = new LinkedHashMap();

    @Override // java.util.Map
    public final void clear() {
        this.f19359a.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.f19359a.containsKey(new C3547h((String) obj));
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.f19359a.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return new C3553n(this.f19359a.entrySet(), C3545f.f19354c, C3545f.f19355d);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C3546g)) {
            return false;
        }
        return AbstractC6405j.m14274b(((C3546g) obj).f19359a, this.f19359a);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj instanceof String) {
            return this.f19359a.get(AbstractC10305x5.m19559a((String) obj));
        }
        return null;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f19359a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f19359a.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return new C3553n(this.f19359a.keySet(), C3545f.f19356e, C3545f.f19357f);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object value) {
        String key = (String) obj;
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(value, "value");
        return this.f19359a.put(AbstractC10305x5.m19559a(key), value);
    }

    @Override // java.util.Map
    public final void putAll(Map from) {
        AbstractC6405j.m14278f(from, "from");
        for (Map.Entry entry : from.entrySet()) {
            String key = (String) entry.getKey();
            Object value = entry.getValue();
            AbstractC6405j.m14278f(key, "key");
            AbstractC6405j.m14278f(value, "value");
            this.f19359a.put(AbstractC10305x5.m19559a(key), value);
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        if (obj instanceof String) {
            return this.f19359a.remove(AbstractC10305x5.m19559a((String) obj));
        }
        return null;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f19359a.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f19359a.values();
    }
}
