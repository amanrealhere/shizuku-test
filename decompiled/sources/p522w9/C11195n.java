package p522w9;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p578y9.C12313b;
import p578y9.C12331c;
import p578y9.C12349d;
import p578y9.C12385f;

/* JADX INFO: renamed from: w9.n */
/* JADX INFO: loaded from: classes.dex */
public class C11195n extends AbstractCollection implements List {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44029a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f44030b;

    /* JADX INFO: renamed from: c */
    public Collection f44031c;

    /* JADX INFO: renamed from: d */
    public final Collection f44032d;

    /* JADX INFO: renamed from: e */
    public final AbstractCollection f44033e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Serializable f44034f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Serializable f44035s;

    public C11195n(C11252q c11252q, Object obj, List list, C11195n c11195n) {
        this.f44035s = c11252q;
        this.f44034f = c11252q;
        this.f44030b = obj;
        this.f44031c = list;
        this.f44033e = c11195n;
        this.f44032d = c11195n == null ? null : c11195n.f44031c;
    }

    @Override // java.util.List
    public final void add(int i11, Object obj) {
        switch (this.f44029a) {
            case 0:
                m20495f();
                boolean zIsEmpty = this.f44031c.isEmpty();
                ((List) this.f44031c).add(i11, obj);
                if (zIsEmpty) {
                    m20494e();
                }
                break;
            default:
                m20495f();
                boolean zIsEmpty2 = this.f44031c.isEmpty();
                ((List) this.f44031c).add(i11, obj);
                if (zIsEmpty2) {
                    m20494e();
                }
                break;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i11, Collection collection) {
        switch (this.f44029a) {
            case 0:
                if (collection.isEmpty()) {
                    return false;
                }
                int size = size();
                boolean zAddAll = ((List) this.f44031c).addAll(i11, collection);
                if (zAddAll) {
                    this.f44031c.size();
                    if (size == 0) {
                        m20494e();
                        return true;
                    }
                }
                return zAddAll;
            default:
                if (collection.isEmpty()) {
                    return false;
                }
                int size2 = size();
                boolean zAddAll2 = ((List) this.f44031c).addAll(i11, collection);
                if (zAddAll2) {
                    this.f44031c.size();
                    if (size2 == 0) {
                        m20494e();
                        return true;
                    }
                }
                return zAddAll2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        switch (this.f44029a) {
            case 0:
                if (size() != 0) {
                    this.f44031c.clear();
                    m20496h();
                    break;
                }
                break;
            default:
                if (size() != 0) {
                    this.f44031c.clear();
                    m20496h();
                    break;
                }
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.f44029a) {
            case 0:
                m20495f();
                break;
            default:
                m20495f();
                break;
        }
        return this.f44031c.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        switch (this.f44029a) {
            case 0:
                m20495f();
                break;
            default:
                m20495f();
                break;
        }
        return this.f44031c.containsAll(collection);
    }

    /* JADX INFO: renamed from: e */
    public final void m20494e() {
        switch (this.f44029a) {
            case 0:
                C11195n c11195n = (C11195n) this.f44033e;
                if (c11195n == null) {
                    ((C11252q) this.f44034f).f44102c.put(this.f44030b, this.f44031c);
                } else {
                    c11195n.m20494e();
                }
                break;
            default:
                C11195n c11195n2 = (C11195n) this.f44033e;
                if (c11195n2 == null) {
                    ((C12385f) this.f44034f).f46669c.put(this.f44030b, this.f44031c);
                } else {
                    c11195n2.m20494e();
                }
                break;
        }
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        switch (this.f44029a) {
            case 0:
                if (obj == this) {
                    return true;
                }
                m20495f();
                return this.f44031c.equals(obj);
            default:
                if (obj == this) {
                    return true;
                }
                m20495f();
                return this.f44031c.equals(obj);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m20495f() {
        switch (this.f44029a) {
            case 0:
                C11195n c11195n = (C11195n) this.f44033e;
                if (c11195n != null) {
                    c11195n.m20495f();
                    if (c11195n.f44031c != this.f44032d) {
                        throw new ConcurrentModificationException();
                    }
                    return;
                }
                if (this.f44031c.isEmpty()) {
                    C11252q c11252q = (C11252q) this.f44034f;
                    Collection collection = (Collection) c11252q.f44102c.get(this.f44030b);
                    if (collection != null) {
                        this.f44031c = collection;
                        return;
                    }
                    return;
                }
                return;
            default:
                C11195n c11195n2 = (C11195n) this.f44033e;
                if (c11195n2 != null) {
                    c11195n2.m20495f();
                    if (c11195n2.f44031c != this.f44032d) {
                        throw new ConcurrentModificationException();
                    }
                    return;
                }
                if (this.f44031c.isEmpty()) {
                    C12385f c12385f = (C12385f) this.f44034f;
                    Collection collection2 = (Collection) c12385f.f46669c.get(this.f44030b);
                    if (collection2 != null) {
                        this.f44031c = collection2;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // java.util.List
    public final Object get(int i11) {
        switch (this.f44029a) {
            case 0:
                m20495f();
                break;
            default:
                m20495f();
                break;
        }
        return ((List) this.f44031c).get(i11);
    }

    /* JADX INFO: renamed from: h */
    public final void m20496h() {
        switch (this.f44029a) {
            case 0:
                C11195n c11195n = (C11195n) this.f44033e;
                if (c11195n != null) {
                    c11195n.m20496h();
                } else if (this.f44031c.isEmpty()) {
                    C11252q c11252q = (C11252q) this.f44034f;
                    c11252q.f44102c.remove(this.f44030b);
                }
                break;
            default:
                C11195n c11195n2 = (C11195n) this.f44033e;
                if (c11195n2 != null) {
                    c11195n2.m20496h();
                } else if (this.f44031c.isEmpty()) {
                    C12385f c12385f = (C12385f) this.f44034f;
                    c12385f.f46669c.remove(this.f44030b);
                }
                break;
        }
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        switch (this.f44029a) {
            case 0:
                m20495f();
                break;
            default:
                m20495f();
                break;
        }
        return this.f44031c.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        switch (this.f44029a) {
            case 0:
                m20495f();
                break;
            default:
                m20495f();
                break;
        }
        return ((List) this.f44031c).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        switch (this.f44029a) {
            case 0:
                m20495f();
                return new C11101i(this);
            default:
                m20495f();
                return new C12313b(this);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        switch (this.f44029a) {
            case 0:
                m20495f();
                break;
            default:
                m20495f();
                break;
        }
        return ((List) this.f44031c).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.f44029a) {
            case 0:
                m20495f();
                return new C11176m(this);
            default:
                m20495f();
                return new C12349d(this);
        }
    }

    @Override // java.util.List
    public final Object remove(int i11) {
        switch (this.f44029a) {
            case 0:
                m20495f();
                Object objRemove = ((List) this.f44031c).remove(i11);
                m20496h();
                return objRemove;
            default:
                m20495f();
                Object objRemove2 = ((List) this.f44031c).remove(i11);
                m20496h();
                return objRemove2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        switch (this.f44029a) {
            case 0:
                if (collection.isEmpty()) {
                    return false;
                }
                size();
                boolean zRemoveAll = this.f44031c.removeAll(collection);
                if (zRemoveAll) {
                    this.f44031c.size();
                    m20496h();
                }
                return zRemoveAll;
            default:
                if (collection.isEmpty()) {
                    return false;
                }
                size();
                boolean zRemoveAll2 = this.f44031c.removeAll(collection);
                if (zRemoveAll2) {
                    this.f44031c.size();
                    m20496h();
                }
                return zRemoveAll2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        switch (this.f44029a) {
            case 0:
                collection.getClass();
                size();
                boolean zRetainAll = this.f44031c.retainAll(collection);
                if (zRetainAll) {
                    this.f44031c.size();
                    m20496h();
                }
                return zRetainAll;
            default:
                collection.getClass();
                size();
                boolean zRetainAll2 = this.f44031c.retainAll(collection);
                if (zRetainAll2) {
                    this.f44031c.size();
                    m20496h();
                }
                return zRetainAll2;
        }
    }

    @Override // java.util.List
    public final Object set(int i11, Object obj) {
        switch (this.f44029a) {
            case 0:
                m20495f();
                break;
            default:
                m20495f();
                break;
        }
        return ((List) this.f44031c).set(i11, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.f44029a) {
            case 0:
                m20495f();
                break;
            default:
                m20495f();
                break;
        }
        return this.f44031c.size();
    }

    @Override // java.util.List
    public final List subList(int i11, int i12) {
        switch (this.f44029a) {
            case 0:
                m20495f();
                List listSubList = ((List) this.f44031c).subList(i11, i12);
                C11195n c11195n = (C11195n) this.f44033e;
                if (c11195n == null) {
                    c11195n = this;
                }
                C11252q c11252q = (C11252q) this.f44035s;
                boolean z9 = listSubList instanceof RandomAccess;
                Object obj = this.f44030b;
                return z9 ? new C11157l(c11252q, obj, listSubList, c11195n) : new C11195n(c11252q, obj, listSubList, c11195n);
            default:
                m20495f();
                List listSubList2 = ((List) this.f44031c).subList(i11, i12);
                C11195n c11195n2 = (C11195n) this.f44033e;
                if (c11195n2 == null) {
                    c11195n2 = this;
                }
                C12385f c12385f = (C12385f) this.f44035s;
                boolean z11 = listSubList2 instanceof RandomAccess;
                Object obj2 = this.f44030b;
                return z11 ? new C12331c(c12385f, obj2, listSubList2, c11195n2) : new C11195n(c12385f, obj2, listSubList2, c11195n2);
        }
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        switch (this.f44029a) {
            case 0:
                m20495f();
                break;
            default:
                m20495f();
                break;
        }
        return this.f44031c.toString();
    }

    public C11195n(C12385f c12385f, Object obj, List list, C11195n c11195n) {
        this.f44035s = c12385f;
        this.f44034f = c12385f;
        this.f44030b = obj;
        this.f44031c = list;
        this.f44033e = c11195n;
        this.f44032d = c11195n == null ? null : c11195n.f44031c;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i11) {
        switch (this.f44029a) {
            case 0:
                m20495f();
                return new C11176m(this, i11);
            default:
                m20495f();
                return new C12349d(this, i11);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        switch (this.f44029a) {
            case 0:
                m20495f();
                boolean zRemove = this.f44031c.remove(obj);
                if (zRemove) {
                    m20496h();
                }
                return zRemove;
            default:
                m20495f();
                boolean zRemove2 = this.f44031c.remove(obj);
                if (zRemove2) {
                    m20496h();
                }
                return zRemove2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        switch (this.f44029a) {
            case 0:
                m20495f();
                boolean zIsEmpty = this.f44031c.isEmpty();
                boolean zAdd = this.f44031c.add(obj);
                if (!zAdd || !zIsEmpty) {
                    return zAdd;
                }
                m20494e();
                return true;
            default:
                m20495f();
                boolean zIsEmpty2 = this.f44031c.isEmpty();
                boolean zAdd2 = this.f44031c.add(obj);
                if (!zAdd2 || !zIsEmpty2) {
                    return zAdd2;
                }
                m20494e();
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        switch (this.f44029a) {
            case 0:
                if (collection.isEmpty()) {
                    return false;
                }
                int size = size();
                boolean zAddAll = this.f44031c.addAll(collection);
                if (zAddAll) {
                    this.f44031c.size();
                    if (size == 0) {
                        m20494e();
                        return true;
                    }
                }
                return zAddAll;
            default:
                if (collection.isEmpty()) {
                    return false;
                }
                int size2 = size();
                boolean zAddAll2 = this.f44031c.addAll(collection);
                if (zAddAll2) {
                    this.f44031c.size();
                    if (size2 == 0) {
                        m20494e();
                        return true;
                    }
                }
                return zAddAll2;
        }
    }
}
