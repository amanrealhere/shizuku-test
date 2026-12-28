package nu;

import bv.InterfaceC1208d;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: nu.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C7656f implements Map.Entry, InterfaceC1208d {

    /* JADX INFO: renamed from: a */
    public final C7657g f32084a;

    /* JADX INFO: renamed from: b */
    public final int f32085b;

    /* JADX INFO: renamed from: c */
    public final int f32086c;

    public C7656f(C7657g map, int i11) {
        AbstractC6405j.m14278f(map, "map");
        this.f32084a = map;
        this.f32085b = i11;
        this.f32086c = map.f32088H;
    }

    /* JADX INFO: renamed from: a */
    public final void m16184a() {
        if (this.f32084a.f32088H != this.f32086c) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return AbstractC6405j.m14274b(entry.getKey(), getKey()) && AbstractC6405j.m14274b(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        m16184a();
        return this.f32084a.f32094a[this.f32085b];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        m16184a();
        Object[] objArr = this.f32084a.f32095b;
        AbstractC6405j.m14275c(objArr);
        return objArr[this.f32085b];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        m16184a();
        C7657g c7657g = this.f32084a;
        c7657g.m16187c();
        Object[] objArr = c7657g.f32095b;
        if (objArr == null) {
            int length = c7657g.f32094a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            c7657g.f32095b = objArr;
        }
        int i11 = this.f32085b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getKey());
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}
