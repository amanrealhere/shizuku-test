package p522w9;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import p442s7.C9421h;
import p578y9.AbstractC12364de;
import p578y9.AbstractC12558ob;
import p578y9.C12385f;
import p578y9.C12403g;
import p578y9.C12456j;
import p578y9.C12618s;

/* JADX INFO: renamed from: w9.w */
/* JADX INFO: loaded from: classes.dex */
public final class C11362w extends AbstractCollection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44231a;

    /* JADX INFO: renamed from: b */
    public final AbstractMap f44232b;

    public /* synthetic */ C11362w(AbstractMap abstractMap, int i11) {
        this.f44231a = i11;
        this.f44232b = abstractMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f44231a) {
            case 0:
                ((C11380x) this.f44232b).clear();
                break;
            case 1:
                ((C11119j) this.f44232b).clear();
                break;
            case 2:
                ((C12456j) this.f44232b).clear();
                break;
            default:
                ((C11119j) this.f44232b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f44231a) {
            case 1:
                return ((C11119j) this.f44232b).containsValue(obj);
            case 2:
            default:
                return super.contains(obj);
            case 3:
                return ((C11119j) this.f44232b).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f44231a) {
            case 1:
                return ((C11119j) this.f44232b).isEmpty();
            case 2:
            default:
                return super.isEmpty();
            case 3:
                return ((C11119j) this.f44232b).isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f44231a) {
            case 0:
                C11380x c11380x = (C11380x) this.f44232b;
                Map mapM20643d = c11380x.m20643d();
                return mapM20643d != null ? mapM20643d.values().iterator() : new C11271r(c11380x, 2);
            case 1:
                return new C9421h(2, ((C11119j) this.f44232b).entrySet().iterator());
            case 2:
                C12456j c12456j = (C12456j) this.f44232b;
                Map mapM21971d = c12456j.m21971d();
                return mapM21971d != null ? mapM21971d.values().iterator() : new C12403g(c12456j, 2);
            default:
                return new C12618s(((C11119j) this.f44232b).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f44231a) {
            case 1:
                C11119j c11119j = (C11119j) this.f44232b;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry : c11119j.entrySet()) {
                        if (AbstractC12558ob.m22080a(obj, entry.getValue())) {
                            c11119j.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            case 2:
            default:
                return super.remove(obj);
            case 3:
                C11119j c11119j2 = (C11119j) this.f44232b;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused2) {
                    for (Map.Entry entry2 : c11119j2.entrySet()) {
                        if (AbstractC12364de.m21889a(obj, entry2.getValue())) {
                            c11119j2.remove(entry2.getKey());
                            return true;
                        }
                    }
                    return false;
                }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f44231a) {
            case 1:
                C11119j c11119j = (C11119j) this.f44232b;
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : c11119j.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return ((C11252q) c11119j.f43944e).m20521b().removeAll(hashSet);
                }
            case 2:
            default:
                return super.removeAll(collection);
            case 3:
                C11119j c11119j2 = (C11119j) this.f44232b;
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused2) {
                    HashSet hashSet2 = new HashSet();
                    for (Map.Entry entry2 : c11119j2.entrySet()) {
                        if (collection.contains(entry2.getValue())) {
                            hashSet2.add(entry2.getKey());
                        }
                    }
                    return ((C12385f) c11119j2.f43944e).m21895b().removeAll(hashSet2);
                }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f44231a) {
            case 1:
                C11119j c11119j = (C11119j) this.f44232b;
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : c11119j.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return ((C11252q) c11119j.f43944e).m20521b().retainAll(hashSet);
                }
            case 2:
            default:
                return super.retainAll(collection);
            case 3:
                C11119j c11119j2 = (C11119j) this.f44232b;
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused2) {
                    HashSet hashSet2 = new HashSet();
                    for (Map.Entry entry2 : c11119j2.entrySet()) {
                        if (collection.contains(entry2.getValue())) {
                            hashSet2.add(entry2.getKey());
                        }
                    }
                    return ((C12385f) c11119j2.f43944e).m21895b().retainAll(hashSet2);
                }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f44231a) {
            case 0:
                return ((C11380x) this.f44232b).size();
            case 1:
                return ((C11119j) this.f44232b).f43941b.size();
            case 2:
                return ((C12456j) this.f44232b).size();
            default:
                return ((C11119j) this.f44232b).f43941b.size();
        }
    }

    public /* synthetic */ C11362w(AbstractMap abstractMap, int i11, boolean z9) {
        this.f44231a = i11;
        this.f44232b = abstractMap;
    }
}
