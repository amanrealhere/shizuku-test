package p522w9;

import com.google.protobuf.EnumC1814f0;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p578y9.AbstractC12720xb;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: w9.h */
/* JADX INFO: loaded from: classes.dex */
public final class C11082h extends AbstractC11139k0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f43881b = 0;

    /* JADX INFO: renamed from: c */
    public final Map f43882c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11082h(C11119j c11119j) {
        super(0);
        this.f43882c = c11119j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f43881b) {
            case 0:
                ((C11119j) this.f43882c).clear();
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
        switch (this.f43881b) {
            case 0:
                Set setEntrySet = ((C11119j) this.f43882c).f43941b.entrySet();
                setEntrySet.getClass();
                try {
                    return setEntrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                return this.f43882c.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f43881b) {
            case 1:
                return this.f43882c.keySet().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        switch (this.f43881b) {
            case 1:
                return this == obj || this.f43882c.keySet().equals(obj);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.f43881b) {
            case 1:
                return this.f43882c.keySet().hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f43881b) {
            case 0:
                return ((C11119j) this.f43882c).isEmpty();
            default:
                return this.f43882c.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f43881b) {
            case 0:
                return new C11101i((C11119j) this.f43882c);
            default:
                return new C11138k(this, this.f43882c.entrySet().iterator(), 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Object objRemove;
        switch (this.f43881b) {
            case 0:
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                C11119j c11119j = (C11119j) this.f43882c;
                try {
                    objRemove = ((C11252q) c11119j.f43944e).f44102c.remove(entry.getKey());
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
                Collection collection2 = (Collection) this.f43882c.remove(obj);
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
        switch (this.f43881b) {
            case 0:
                try {
                    if (collection != null) {
                        return AbstractC12720xb.m22236b(this, collection);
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
        switch (this.f43881b) {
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
                    return ((AbstractC11139k0) ((C11252q) ((C11119j) this.f43882c).f43944e).m20521b()).retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f43881b) {
            case 0:
                return ((C11119j) this.f43882c).f43941b.size();
            default:
                return this.f43882c.size();
        }
    }

    public C11082h(C11252q c11252q, Map map) {
        super(0);
        this.f43882c = map;
    }
}
