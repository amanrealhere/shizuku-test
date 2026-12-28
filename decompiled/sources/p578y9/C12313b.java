package p578y9;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;
import p522w9.C11119j;
import p522w9.C11195n;

/* JADX INFO: renamed from: y9.b */
/* JADX INFO: loaded from: classes.dex */
public class C12313b implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46618a = 0;

    /* JADX INFO: renamed from: b */
    public final Iterator f46619b;

    /* JADX INFO: renamed from: c */
    public Collection f46620c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f46621d;

    public C12313b(C11195n c11195n, ListIterator listIterator) {
        this.f46621d = c11195n;
        this.f46620c = c11195n.f44031c;
        this.f46619b = listIterator;
    }

    /* JADX INFO: renamed from: a */
    public void m21844a() {
        C11195n c11195n = (C11195n) this.f46621d;
        c11195n.m20495f();
        if (c11195n.f44031c != this.f46620c) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f46618a) {
            case 0:
                break;
            default:
                m21844a();
                break;
        }
        return this.f46619b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f46618a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f46619b.next();
                this.f46620c = (Collection) entry.getValue();
                Object key = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                C12385f c12385f = (C12385f) ((C11119j) this.f46621d).f43944e;
                c12385f.getClass();
                List list = (List) collection;
                return new C12492l(key, list instanceof RandomAccess ? new C12331c(c12385f, key, list, null) : new C11195n(c12385f, key, list, (C11195n) null));
            default:
                m21844a();
                return this.f46619b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f46618a) {
            case 0:
                if (!(this.f46620c != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                this.f46619b.remove();
                ((C12385f) ((C11119j) this.f46621d).f43944e).getClass();
                this.f46620c.size();
                this.f46620c.clear();
                this.f46620c = null;
                return;
            default:
                this.f46619b.remove();
                ((C11195n) this.f46621d).m20496h();
                return;
        }
    }

    public C12313b(C11119j c11119j) {
        this.f46621d = c11119j;
        this.f46619b = c11119j.f43941b.entrySet().iterator();
    }

    public C12313b(C11195n c11195n) {
        Iterator it;
        this.f46621d = c11195n;
        Collection collection = c11195n.f44031c;
        this.f46620c = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.f46619b = it;
    }
}
