package p522w9;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import p578y9.AbstractC12558ob;
import p578y9.AbstractC12612rb;

/* JADX INFO: renamed from: w9.t */
/* JADX INFO: loaded from: classes.dex */
public final class C11308t extends AbstractSet {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44169a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11380x f44170b;

    public /* synthetic */ C11308t(C11380x c11380x, int i11) {
        this.f44169a = i11;
        this.f44170b = c11380x;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f44169a) {
            case 0:
                this.f44170b.clear();
                break;
            default:
                this.f44170b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f44169a) {
            case 0:
                C11380x c11380x = this.f44170b;
                Map mapM20643d = c11380x.m20643d();
                if (mapM20643d != null) {
                    return mapM20643d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iM20647h = c11380x.m20647h(entry.getKey());
                    if (iM20647h != -1 && AbstractC12558ob.m22080a(c11380x.m20642c()[iM20647h], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f44170b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f44169a) {
            case 0:
                C11380x c11380x = this.f44170b;
                Map mapM20643d = c11380x.m20643d();
                return mapM20643d != null ? mapM20643d.entrySet().iterator() : new C11271r(c11380x, 1);
            default:
                C11380x c11380x2 = this.f44170b;
                Map mapM20643d2 = c11380x2.m20643d();
                return mapM20643d2 != null ? mapM20643d2.keySet().iterator() : new C11271r(c11380x2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f44169a) {
            case 0:
                C11380x c11380x = this.f44170b;
                Map mapM20643d = c11380x.m20643d();
                if (mapM20643d != null) {
                    return mapM20643d.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c11380x.m20645f()) {
                        int iM20646g = c11380x.m20646g();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c11380x.f44256a;
                        Objects.requireNonNull(obj2);
                        int iM22138a = AbstractC12612rb.m22138a(key, value, iM20646g, obj2, c11380x.m20640a(), c11380x.m20641b(), c11380x.m20642c());
                        if (iM22138a != -1) {
                            c11380x.m20644e(iM22138a, iM20646g);
                            c11380x.f44261f--;
                            c11380x.f44260e += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                C11380x c11380x2 = this.f44170b;
                Map mapM20643d2 = c11380x2.m20643d();
                if (mapM20643d2 != null) {
                    return mapM20643d2.keySet().remove(obj);
                }
                return c11380x2.m20649j(obj) != C11380x.f44253M;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f44169a) {
            case 0:
                break;
        }
        return this.f44170b.size();
    }
}
