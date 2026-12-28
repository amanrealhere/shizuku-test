package pr;

import ac.C0235u;
import ac.C0236v;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: pr.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8253b implements Map {

    /* JADX INFO: renamed from: a */
    public final C0236v f34779a;

    public C8253b(C0236v c0236v) {
        this.f34779a = c0236v;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof Class)) {
            throw new IllegalArgumentException("Key must be a class");
        }
        return this.f34779a.containsKey(((Class) obj).getName());
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f34779a.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of entrySet(). Consider @ClassKey instead.");
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof Class)) {
            throw new IllegalArgumentException("Key must be a class");
        }
        return this.f34779a.get(((Class) obj).getName());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f34779a.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of keySet(). Consider @ClassKey instead.");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f34779a.f719f;
    }

    @Override // java.util.Map
    public final Collection values() {
        C0236v c0236v = this.f34779a;
        C0235u c0235u = c0236v.f716c;
        if (c0235u != null) {
            return c0235u;
        }
        C0235u c0235u2 = new C0235u(1, c0236v.f719f, c0236v.f718e);
        c0236v.f716c = c0235u2;
        return c0235u2;
    }
}
