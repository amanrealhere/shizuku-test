package p522w9;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;
import p578y9.AbstractC12576pb;

/* JADX INFO: renamed from: w9.i */
/* JADX INFO: loaded from: classes.dex */
public class C11101i implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43908a = 0;

    /* JADX INFO: renamed from: b */
    public final Iterator f43909b;

    /* JADX INFO: renamed from: c */
    public Collection f43910c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f43911d;

    public C11101i(C11195n c11195n, ListIterator listIterator) {
        this.f43911d = c11195n;
        this.f43910c = c11195n.f44031c;
        this.f43909b = listIterator;
    }

    /* JADX INFO: renamed from: a */
    public void m20406a() {
        C11195n c11195n = (C11195n) this.f43911d;
        c11195n.m20495f();
        if (c11195n.f44031c != this.f43910c) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f43908a) {
            case 0:
                break;
            default:
                m20406a();
                break;
        }
        return this.f43909b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f43908a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f43909b.next();
                this.f43910c = (Collection) entry.getValue();
                Object key = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                C11252q c11252q = (C11252q) ((C11119j) this.f43911d).f43944e;
                c11252q.getClass();
                List list = (List) collection;
                return new C11416z(key, list instanceof RandomAccess ? new C11157l(c11252q, key, list, null) : new C11195n(c11252q, key, list, (C11195n) null));
            default:
                m20406a();
                return this.f43909b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f43908a) {
            case 0:
                AbstractC12576pb.m22091c("no calls to next() since the last call to remove()", this.f43910c != null);
                this.f43909b.remove();
                ((C11252q) ((C11119j) this.f43911d).f43944e).getClass();
                this.f43910c.size();
                this.f43910c.clear();
                this.f43910c = null;
                break;
            default:
                this.f43909b.remove();
                ((C11195n) this.f43911d).m20496h();
                break;
        }
    }

    public C11101i(C11119j c11119j) {
        this.f43911d = c11119j;
        this.f43909b = c11119j.f43941b.entrySet().iterator();
    }

    public C11101i(C11195n c11195n) {
        Iterator it;
        this.f43911d = c11195n;
        Collection collection = c11195n.f44031c;
        this.f43910c = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.f43909b = it;
    }
}
