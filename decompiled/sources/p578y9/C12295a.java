package p578y9;

import com.google.protobuf.EnumC1814f0;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p522w9.AbstractC11139k0;
import p522w9.C11119j;
import p522w9.C11138k;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: y9.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12295a extends AbstractC11139k0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f46597b = 0;

    /* JADX INFO: renamed from: c */
    public final Map f46598c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12295a(C11119j c11119j) {
        super(1);
        this.f46598c = c11119j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f46597b) {
            case 0:
                ((C11119j) this.f46598c).clear();
                break;
            default:
                Iterator it = iterator();
                while (true) {
                    C11138k c11138k = (C11138k) it;
                    if (c11138k.hasNext()) {
                        c11138k.next();
                        c11138k.remove();
                    }
                    break;
                }
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f46597b) {
            case 0:
                Set setEntrySet = ((C11119j) this.f46598c).f43941b.entrySet();
                setEntrySet.getClass();
                try {
                    return setEntrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                return this.f46598c.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f46597b) {
            case 1:
                return this.f46598c.keySet().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        switch (this.f46597b) {
            case 1:
                return this == obj || this.f46598c.keySet().equals(obj);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.f46597b) {
            case 1:
                return this.f46598c.keySet().hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f46597b) {
            case 0:
                return ((C11119j) this.f46598c).isEmpty();
            default:
                return this.f46598c.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f46597b) {
            case 0:
                return new C12313b((C11119j) this.f46598c);
            default:
                return new C11138k(this, this.f46598c.entrySet().iterator(), 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Object objRemove;
        switch (this.f46597b) {
            case 0:
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                C11119j c11119j = (C11119j) this.f46598c;
                Object key = entry.getKey();
                C12456j c12456j = ((C12385f) c11119j.f43944e).f46669c;
                c12456j.getClass();
                try {
                    objRemove = c12456j.remove(key);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    objRemove = null;
                }
                Collection collection = (Collection) objRemove;
                if (collection != null) {
                    collection.size();
                    collection.clear();
                }
                return true;
            default:
                Collection collection2 = (Collection) this.f46598c.remove(obj);
                if (collection2 != null) {
                    int size = collection2.size();
                    collection2.clear();
                    if (size > 0) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // p522w9.AbstractC11139k0, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.f46597b) {
            case 0:
                try {
                    if (collection != null) {
                        return AbstractC12328be.m21858a(this, collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    Iterator it = collection.iterator();
                    boolean zRemove = false;
                    while (it.hasNext()) {
                        zRemove |= remove(it.next());
                    }
                    return zRemove;
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // p522w9.AbstractC11139k0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        int iCeil;
        switch (this.f46597b) {
            case 0:
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    int size = collection.size();
                    if (size >= 3) {
                        iCeil = size < 1073741824 ? (int) Math.ceil(((double) size) / 0.75d) : EnumC1814f0.EDITION_MAX_VALUE;
                    } else {
                        if (size < 0) {
                            throw new IllegalArgumentException(AbstractC8471a.m17545f(size, "expectedSize cannot be negative but was: "));
                        }
                        iCeil = size + 1;
                    }
                    HashSet hashSet = new HashSet(iCeil);
                    for (Object obj : collection) {
                        if (contains(obj) && (obj instanceof Map.Entry)) {
                            hashSet.add(((Map.Entry) obj).getKey());
                        }
                    }
                    C12385f c12385f = (C12385f) ((C11119j) this.f46598c).f43944e;
                    C12295a c12295a = c12385f.f46658a;
                    if (c12295a == null) {
                        c12295a = new C12295a(c12385f, c12385f.f46669c);
                        c12385f.f46658a = c12295a;
                    }
                    return c12295a.retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f46597b) {
            case 0:
                return ((C11119j) this.f46598c).f43941b.size();
            default:
                return this.f46598c.size();
        }
    }

    public C12295a(C12385f c12385f, Map map) {
        super(1);
        map.getClass();
        this.f46598c = map;
    }
}
