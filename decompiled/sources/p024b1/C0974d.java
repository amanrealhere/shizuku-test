package p024b1;

import bv.InterfaceC1209e;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import nu.C7659i;
import p002a1.C0006a;
import p002a1.C0007b;
import p450t0.AbstractC9635e1;
import p450t0.InterfaceC9628c2;
import p570y0.C12190c;
import p570y0.C12193f;
import p570y0.C12198k;

/* JADX INFO: renamed from: b1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0974d extends AbstractMap implements Map, InterfaceC1209e {

    /* JADX INFO: renamed from: a */
    public C0007b f4102a = new C0007b();

    /* JADX INFO: renamed from: b */
    public C12198k f4103b;

    /* JADX INFO: renamed from: c */
    public Object f4104c;

    /* JADX INFO: renamed from: d */
    public int f4105d;

    /* JADX INFO: renamed from: e */
    public int f4106e;

    /* JADX INFO: renamed from: f */
    public C0975e f4107f;

    public C0974d(C0975e c0975e) {
        this.f4103b = c0975e.f46163a;
        this.f4106e = c0975e.f46164b;
        this.f4107f = c0975e;
    }

    /* JADX INFO: renamed from: a */
    public final C0975e m2512a() {
        C12198k c12198k = this.f4103b;
        C0975e c0975e = this.f4107f;
        if (c12198k != c0975e.f46163a) {
            this.f4102a = new C0007b();
            c0975e = new C0975e(this.f4103b, this.f4106e);
        }
        this.f4107f = c0975e;
        return c0975e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2513b(Object obj) {
        return this.f4103b.m21714d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    /* JADX INFO: renamed from: c */
    public final Object m2514c(Object obj) {
        return this.f4103b.m21717g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f4103b = C12198k.f46177e;
        m2516e(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC9635e1) {
            return m2513b((AbstractC9635e1) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof InterfaceC9628c2) {
            return super.containsValue((InterfaceC9628c2) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final Object m2515d(Object obj) {
        this.f4104c = null;
        C12198k c12198kM21723n = this.f4103b.m21723n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (c12198kM21723n == null) {
            c12198kM21723n = C12198k.f46177e;
        }
        this.f4103b = c12198kM21723n;
        return this.f4104c;
    }

    /* JADX INFO: renamed from: e */
    public final void m2516e(int i11) {
        this.f4106e = i11;
        this.f4105d++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new C12193f(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC9635e1) {
            return (InterfaceC9628c2) m2514c((AbstractC9635e1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC9635e1) ? obj2 : (InterfaceC9628c2) super.getOrDefault((AbstractC9635e1) obj, (InterfaceC9628c2) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new C12193f(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f4104c = null;
        this.f4103b = this.f4103b.m21721l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f4104c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        C12190c c12190cM2512a = null;
        C12190c c12190c = map instanceof C12190c ? (C12190c) map : null;
        if (c12190c == null) {
            C0974d c0974d = map instanceof C0974d ? (C0974d) map : null;
            if (c0974d != null) {
                c12190cM2512a = c0974d.m2512a();
            }
        } else {
            c12190cM2512a = c12190c;
        }
        if (c12190cM2512a == null) {
            super.putAll(map);
            return;
        }
        C0006a c0006a = new C0006a();
        c0006a.f30a = 0;
        int i11 = this.f4106e;
        C12198k c12198k = this.f4103b;
        C12198k c12198k2 = c12190cM2512a.f46163a;
        AbstractC6405j.m14276d(c12198k2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f4103b = c12198k.m21722m(c12198k2, 0, c0006a, this);
        int i12 = (c12190cM2512a.f46164b + i11) - c0006a.f30a;
        if (i11 != i12) {
            m2516e(i12);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i11 = this.f4106e;
        C12198k c12198kM21724o = this.f4103b.m21724o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (c12198kM21724o == null) {
            c12198kM21724o = C12198k.f46177e;
        }
        this.f4103b = c12198kM21724o;
        return i11 != this.f4106e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f4106e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new C7659i(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof AbstractC9635e1) {
            return (InterfaceC9628c2) m2515d((AbstractC9635e1) obj);
        }
        return null;
    }
}
