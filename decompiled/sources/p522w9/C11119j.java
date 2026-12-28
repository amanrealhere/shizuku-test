package p522w9;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import p578y9.C12295a;
import p578y9.C12313b;
import p578y9.C12331c;
import p578y9.C12385f;
import p578y9.C12456j;

/* JADX INFO: renamed from: w9.j */
/* JADX INFO: loaded from: classes.dex */
public final class C11119j extends AbstractMap {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43940a;

    /* JADX INFO: renamed from: b */
    public final transient Map f43941b;

    /* JADX INFO: renamed from: c */
    public transient AbstractSet f43942c;

    /* JADX INFO: renamed from: d */
    public transient AbstractCollection f43943d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Serializable f43944e;

    public /* synthetic */ C11119j(Serializable serializable, Map map, int i11) {
        this.f43940a = i11;
        this.f43944e = serializable;
        this.f43941b = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        switch (this.f43940a) {
            case 0:
                C11252q c11252q = (C11252q) this.f43944e;
                if (this.f43941b != c11252q.f44102c) {
                    C11101i c11101i = new C11101i(this);
                    while (c11101i.hasNext()) {
                        c11101i.next();
                        c11101i.remove();
                    }
                } else {
                    C11380x c11380x = c11252q.f44102c;
                    Iterator it = c11380x.values().iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).clear();
                    }
                    c11380x.clear();
                }
                break;
            default:
                C12456j c12456j = ((C12385f) this.f43944e).f46669c;
                if (this.f43941b != c12456j) {
                    C12313b c12313b = new C12313b(this);
                    while (c12313b.hasNext()) {
                        c12313b.next();
                        c12313b.remove();
                    }
                } else {
                    Iterator it2 = c12456j.values().iterator();
                    while (it2.hasNext()) {
                        ((Collection) it2.next()).clear();
                    }
                    c12456j.clear();
                }
                break;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.f43940a) {
            case 0:
                Map map = this.f43941b;
                map.getClass();
                try {
                    return map.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                Map map2 = this.f43941b;
                map2.getClass();
                try {
                    return map2.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    return false;
                }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        switch (this.f43940a) {
            case 0:
                C11082h c11082h = (C11082h) this.f43942c;
                if (c11082h != null) {
                    return c11082h;
                }
                C11082h c11082h2 = new C11082h(this);
                this.f43942c = c11082h2;
                return c11082h2;
            default:
                C12295a c12295a = (C12295a) this.f43942c;
                if (c12295a != null) {
                    return c12295a;
                }
                C12295a c12295a2 = new C12295a(this);
                this.f43942c = c12295a2;
                return c12295a2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        switch (this.f43940a) {
            case 0:
                return this == obj || this.f43941b.equals(obj);
            default:
                return this == obj || this.f43941b.equals(obj);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f43940a) {
            case 0:
                Map map = this.f43941b;
                map.getClass();
                try {
                    obj2 = map.get(obj);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    obj2 = null;
                }
                Collection collection = (Collection) obj2;
                if (collection == null) {
                    return null;
                }
                C11252q c11252q = (C11252q) this.f43944e;
                c11252q.getClass();
                List list = (List) collection;
                return list instanceof RandomAccess ? new C11157l(c11252q, obj, list, null) : new C11195n(c11252q, obj, list, (C11195n) null);
            default:
                Map map2 = this.f43941b;
                map2.getClass();
                try {
                    obj3 = map2.get(obj);
                    break;
                } catch (ClassCastException | NullPointerException unused2) {
                    obj3 = null;
                }
                Collection collection2 = (Collection) obj3;
                if (collection2 == null) {
                    return null;
                }
                C12385f c12385f = (C12385f) this.f43944e;
                c12385f.getClass();
                List list2 = (List) collection2;
                return list2 instanceof RandomAccess ? new C12331c(c12385f, obj, list2, null) : new C11195n(c12385f, obj, list2, (C11195n) null);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        switch (this.f43940a) {
            case 0:
                break;
        }
        return this.f43941b.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        switch (this.f43940a) {
            case 0:
                return ((C11252q) this.f43944e).m20521b();
            default:
                C12385f c12385f = (C12385f) this.f43944e;
                C12295a c12295a = c12385f.f46658a;
                if (c12295a != null) {
                    return c12295a;
                }
                C12295a c12295a2 = new C12295a(c12385f, c12385f.f46669c);
                c12385f.f46658a = c12295a2;
                return c12295a2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        switch (this.f43940a) {
            case 0:
                C11252q c11252q = (C11252q) this.f43944e;
                Collection collection = (Collection) this.f43941b.remove(obj);
                if (collection == null) {
                    return null;
                }
                c11252q.getClass();
                ArrayList arrayList = new ArrayList(3);
                arrayList.addAll(collection);
                collection.size();
                collection.clear();
                return arrayList;
            default:
                C12385f c12385f = (C12385f) this.f43944e;
                Collection collection2 = (Collection) this.f43941b.remove(obj);
                if (collection2 == null) {
                    return null;
                }
                c12385f.getClass();
                ArrayList arrayList2 = new ArrayList(3);
                arrayList2.addAll(collection2);
                collection2.size();
                collection2.clear();
                return arrayList2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        switch (this.f43940a) {
            case 0:
                break;
        }
        return this.f43941b.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        switch (this.f43940a) {
            case 0:
                break;
        }
        return this.f43941b.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        switch (this.f43940a) {
            case 0:
                C11362w c11362w = (C11362w) this.f43943d;
                if (c11362w != null) {
                    return c11362w;
                }
                C11362w c11362w2 = new C11362w(this, 1, false);
                this.f43943d = c11362w2;
                return c11362w2;
            default:
                C11362w c11362w3 = (C11362w) this.f43943d;
                if (c11362w3 != null) {
                    return c11362w3;
                }
                C11362w c11362w4 = new C11362w(this, 3, false);
                this.f43943d = c11362w4;
                return c11362w4;
        }
    }
}
